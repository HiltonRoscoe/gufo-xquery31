package com.hiltonroscoe.gufo.xquery31;

import com.hiltonroscoe.gufo.harness.eventb.CamilleProject;
import com.hiltonroscoe.gufo.harness.eventb.EventBText;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Optional-feature guards refine query processing. Try/catch is its own
 * development. Obligation rows stay classifications. Later transitions are
 * checked by {@link EventBClauseTest}.
 */
class EventBBehaviorTest {

    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Pattern CLAUSE = Pattern.compile("(?:cov|ebcov):clauseNumber \"([^\"]+)\"");
    private static final Pattern STATUS = Pattern.compile("ebcov:status \"([^\"]+)\"");
    private static final Set<String> ENCOUNTERS = Set.of(
            "allowed", "schemaMissing", "moduleMissing", "higherOrderMissing");

    private static Path processing;
    private static Path tryCatch;

    @BeforeAll
    static void translate() throws Exception {
        processing = CamilleProject.generate(ROOT.resolve("eventb/query-processing"));
        tryCatch = CamilleProject.generate(ROOT.resolve("eventb/try-catch"));
    }

    @Test
    void everyManifestLeafIsInAnEventBRegistry() throws Exception {
        Set<String> leaves = clauses(Files.readString(ROOT.resolve("ontology/coverage.ttl"), StandardCharsets.UTF_8));
        String obligations = Files.readString(ROOT.resolve("eventb/obligations-coverage.ttl"), StandardCharsets.UTF_8);
        String processingRegistry = Files.readString(
                ROOT.resolve("eventb/query-processing-coverage.ttl"), StandardCharsets.UTF_8);
        String tryCatchRegistry = Files.readString(
                ROOT.resolve("eventb/try-catch-coverage.ttl"), StandardCharsets.UTF_8);
        assertFalse(obligations.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xquery#"));
        assertFalse(tryCatchRegistry.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xquery#"));
        assertTrue(obligations.contains("https://hiltonroscoe.com/ns/gufo/eventb-coverage#"));
        Set<String> covered = new LinkedHashSet<>();
        covered.addAll(clauses(obligations));
        covered.addAll(clauses(processingRegistry));
        covered.addAll(clauses(tryCatchRegistry));
        Set<String> missing = new LinkedHashSet<>(leaves);
        missing.removeAll(covered);
        assertEquals(Set.of(), missing);
        assertEquals(145, clauses(obligations).size());
        Matcher statuses = STATUS.matcher(obligations);
        while (statuses.find()) {
            assertEquals("left-in-owl", statuses.group(1));
        }
    }

    @Test
    void featureGuardDisablesSuccessfulAnalysis() throws Exception {
        String registry = Files.readString(
                ROOT.resolve("eventb/query-processing-coverage.ttl"), StandardCharsets.UTF_8);
        EventBText.check(processing, registry, "xquery31:EventB-");
        Map<String, EventSpec> concrete = events(processing.resolve("QueryProcessing_features.bum"));
        assertEquals("phase=failed\u21d4staticError=TRUE", concrete.get("glue").predicate);
        assertEquals("analyze_ok", concrete.get("analyze_ok").refines);
        assertEquals("analyze_fail", concrete.get("analyze_fail").refines);

        State start = apply(new State(null, null), concrete.get("INITIALISATION").actions);
        assertEquals(new State("idle", false), start);
        for (String encounter : ENCOUNTERS) {
            assertEquals(encounter.equals("allowed"),
                    enabled(concrete.get("analyze_ok"), start, encounter), encounter);
            assertTrue(enabled(concrete.get("analyze_fail"), start, encounter), encounter);
        }
        assertFalse(enabled(concrete.get("run"), start, "allowed"));

        Set<State> seen = new LinkedHashSet<>();
        ArrayDeque<State> pending = new ArrayDeque<>();
        pending.add(start);
        while (!pending.isEmpty()) {
            State state = pending.remove();
            if (!seen.add(state)) {
                continue;
            }
            assertTrue(state.phase.equals("failed") == state.flag, state.toString());
            for (String encounter : ENCOUNTERS) {
                for (String event : List.of("analyze_ok", "analyze_fail", "run")) {
                    if (!enabled(concrete.get(event), state, encounter)) {
                        continue;
                    }
                    pending.add(apply(state, concrete.get(event).actions));
                }
            }
        }
        assertEquals(Set.of(
                new State("idle", false),
                new State("analyzed", false),
                new State("failed", true),
                new State("done", false)), seen);
        assertFalse(enabled(concrete.get("run"), new State("failed", true), "allowed"));
        assertTrue(enabled(concrete.get("run"), new State("analyzed", false), "schemaMissing"));
    }

    @Test
    void catchIsEnabledOnlyAfterAListedError() throws Exception {
        String registry = Files.readString(
                ROOT.resolve("eventb/try-catch-coverage.ttl"), StandardCharsets.UTF_8);
        Set<String> ids = EventBText.check(tryCatch, registry, "xquery31:EventB-");
        for (String id : List.of(
                "xquery31:EventB-try",
                "xquery31:EventB-catch",
                "xquery31:EventB-try-match",
                "xquery31:EventB-try-miss",
                "xquery31:EventB-try-static",
                "xquery31:EventB-try-order",
                "xquery31:EventB-try-type")) {
            assertTrue(ids.contains(id), id);
        }
        Map<String, EventSpec> concrete = events(tryCatch.resolve("TryCatch_match.bum"));
        assertEquals("phase=caught\u21d4matched=TRUE", concrete.get("glue").predicate);
        State start = apply(new State(null, null), concrete.get("INITIALISATION").actions);
        assertEquals(new State("pending", false), start);

        Set<State> seen = new LinkedHashSet<>();
        ArrayDeque<State> pending = new ArrayDeque<>();
        pending.add(start);
        while (!pending.isEmpty()) {
            State state = pending.remove();
            if (!seen.add(state)) {
                continue;
            }
            assertTrue(state.phase.equals("caught") == state.flag, state.toString());
            for (String event : List.of("try_value", "try_match", "try_miss", "evaluate_catch")) {
                if (!enabled(concrete.get(event), state, "")) {
                    continue;
                }
                pending.add(apply(state, concrete.get(event).actions));
            }
        }
        assertEquals(Set.of(
                new State("pending", false),
                new State("done", false),
                new State("caught", true),
                new State("uncaught", false)), seen);
        assertTrue(enabled(concrete.get("evaluate_catch"), new State("caught", true), ""));
        assertFalse(enabled(concrete.get("evaluate_catch"), new State("uncaught", false), ""));
        assertFalse(enabled(concrete.get("evaluate_catch"), new State("pending", false), ""));
        assertFalse(enabled(concrete.get("evaluate_catch"), new State("done", false), ""));

        Map<String, EventSpec> abs = events(tryCatch.resolve("TryCatchEval.bum"));
        Set<String> after = new LinkedHashSet<>();
        for (State next : applyNondeterministic(new State("pending", false), abs.get("evaluate_try").actions)) {
            after.add(next.phase);
        }
        assertEquals(Set.of("done", "caught", "uncaught"), after);
    }

    private static Set<String> clauses(String turtle) {
        Set<String> found = new LinkedHashSet<>();
        Matcher matcher = CLAUSE.matcher(turtle);
        while (matcher.find()) {
            found.add(matcher.group(1));
        }
        return found;
    }

    private static boolean enabled(EventSpec event, State state, String encounter) {
        for (String guard : event.guards) {
            if (guard.startsWith("phase=")) {
                if (!state.phase.equals(guard.substring("phase=".length()))) {
                    return false;
                }
            } else if (guard.startsWith("encounter=")) {
                if (!encounter.equals(guard.substring("encounter=".length()))) {
                    return false;
                }
            } else if (guard.contains("\u2208")) {
                continue;
            } else {
                throw new AssertionError("unparsed guard " + guard);
            }
        }
        return true;
    }

    private static State apply(State state, List<String> actions) {
        List<State> next = applyNondeterministic(state, actions);
        assertEquals(1, next.size(), actions.toString());
        return next.get(0);
    }

    private static List<State> applyNondeterministic(State state, List<String> actions) {
        List<State> states = List.of(state);
        for (String action : actions) {
            List<State> next = new ArrayList<>();
            for (State current : states) {
                next.addAll(assign(current, action));
            }
            states = next;
        }
        return states;
    }

    private static List<State> assign(State state, String action) {
        if (action.startsWith("phase \u2254 ")) {
            return List.of(new State(action.substring("phase \u2254 ".length()), state.flag));
        }
        if (action.startsWith("phase:\u2208{") && action.endsWith("}")) {
            String inner = action.substring("phase:\u2208{".length(), action.length() - 1);
            List<State> next = new ArrayList<>();
            for (String phase : inner.split(",")) {
                next.add(new State(phase, state.flag));
            }
            return next;
        }
        if (action.endsWith(" \u2254 FALSE")) {
            return List.of(new State(state.phase, false));
        }
        if (action.endsWith(" \u2254 TRUE")) {
            return List.of(new State(state.phase, true));
        }
        throw new AssertionError("unparsed action " + action);
    }

    private static Map<String, EventSpec> events(Path file) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(false);
        Document document = factory.newDocumentBuilder().parse(file.toFile());
        Map<String, EventSpec> specs = new LinkedHashMap<>();
        collect(document.getDocumentElement(), specs);
        return specs;
    }

    private static void collect(Element element, Map<String, EventSpec> specs) {
        String label = element.getAttribute("org.eventb.core.label");
        String identifier = element.getAttribute("org.eventb.core.identifier");
        String name = !label.isBlank() ? label : identifier;
        if (!name.isBlank() && element.hasAttribute("org.eventb.core.predicate")) {
            specs.put(name, new EventSpec(
                    element.getAttribute("org.eventb.core.predicate"), List.of(), List.of(), ""));
        } else if (!name.isBlank() && element.getTagName().endsWith(".event")) {
            specs.put(name, eventSpec(element));
        }
        NodeList children = element.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (child instanceof Element nested) {
                collect(nested, specs);
            }
        }
    }

    private static EventSpec eventSpec(Element event) {
        List<String> guards = new ArrayList<>();
        List<String> actions = new ArrayList<>();
        String refines = "";
        NodeList children = event.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (!(child instanceof Element nested)) {
                continue;
            }
            if (nested.getTagName().endsWith(".guard")) {
                guards.add(nested.getAttribute("org.eventb.core.predicate"));
            } else if (nested.getTagName().endsWith(".action")) {
                actions.add(nested.getAttribute("org.eventb.core.assignment"));
            } else if (nested.getTagName().endsWith(".refinesEvent")) {
                refines = nested.getAttribute("org.eventb.core.target");
            }
        }
        return new EventSpec("", guards, actions, refines);
    }

    private record State(String phase, Boolean flag) {
    }

    private record EventSpec(String predicate, List<String> guards, List<String> actions, String refines) {
    }
}
