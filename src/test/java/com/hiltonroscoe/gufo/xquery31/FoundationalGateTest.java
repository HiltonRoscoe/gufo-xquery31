package com.hiltonroscoe.gufo.xquery31;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.ResIterator;
import org.apache.jena.vocabulary.OWL;
import org.apache.jena.vocabulary.RDF;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Scaffold gate. The spine declares no domain class.
 * The catalog {@code cq/foundational-cq.ttl} is the question list the gate runs.
 */
class FoundationalGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xquery#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final String XDM = "https://hiltonroscoe.com/ns/gufo/xdm#";
    private static final String XDM_DATA = XDM + "data-model";
    private static final String XPATH = "https://hiltonroscoe.com/ns/gufo/xpath31#";
    private static final String XPATH_LANGUAGE = XPATH + "language";
    private static final String INFOSET = "https://hiltonroscoe.com/ns/gufo/infoset#";
    private static final String INFOSET_ITEMS = INFOSET + "information-items";
    private static final String XSDDT = "https://hiltonroscoe.com/ns/gufo/xsddt#";
    private static final String XSDDT_VALUES = XSDDT + "values";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    @Test
    void spinePassesTheGlobalGate() throws Exception {
        var spine = List.of(
                ROOT.resolve("ontology/foundational.ttl"),
                ROOT.resolve("ontology/foundational-abox.ttl"));
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", spine));
        assertEquals(0, domainClassCount(spine));

        for (Path file : spine) {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            for (String iri : List.of(
                    "https://hiltonroscoe.com/ns/gufo/xml#",
                    "https://hiltonroscoe.com/ns/gufo/xmlns#",
                    "https://hiltonroscoe.com/ns/gufo/xpath10#")) {
                assertFalse(importsExact(text, iri), file + " imports " + iri);
            }
            assertFalse(text.contains("owl:sameAs"), file + " uses owl:sameAs");
            assertFalse(text.contains("w3id.org"), file + " uses a w3id.org IRI");
        }
        String spineText = Files.readString(ROOT.resolve("ontology/foundational.ttl"), StandardCharsets.UTF_8);
        assertTrue(importsExact(spineText, "http://purl.org/nemo/gufo#"), spineText);
        assertTrue(importsExact(spineText, MARKUP), spineText);
        assertTrue(importsExact(spineText, XDM), spineText);
        assertTrue(importsExact(spineText, XPATH), spineText);

        var catalog = ROOT.resolve("cq/foundational-cq.ttl");
        var cqs = CqCatalog.read(catalog);
        var ids = cqs.stream().map(CqSpec::id).toList();
        for (String id : List.of("imports-gufo", "imports-markup", "imports-xdm", "imports-xpath31")) {
            assertTrue(ids.contains(id), ids.toString());
        }
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        var support = List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, sibling("gufo-markup", "ontology/foundational.ttl")),
                new SupportOntology(XDM, sibling("gufo-xdm31", "ontology/data-model.ttl")),
                new SupportOntology(XDM_DATA, sibling("gufo-xdm31", "ontology/data-model.ttl")),
                new SupportOntology(XPATH, sibling("gufo-xpath31", "ontology/language.ttl")),
                new SupportOntology(XPATH_LANGUAGE, sibling("gufo-xpath31", "ontology/language.ttl")),
                new SupportOntology(INFOSET, sibling("gufo-infoset", "ontology/foundational.ttl")),
                new SupportOntology(INFOSET_ITEMS, sibling("gufo-infoset", "ontology/information-items.ttl")),
                new SupportOntology(XSDDT, sibling("gufo-xsd11-datatypes", "ontology/foundational.ttl")),
                new SupportOntology(XSDDT_VALUES, sibling("gufo-xsd11-datatypes", "ontology/values.ttl")));
        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null, null);
        var gate = new Gate(NS, spine, support, List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static boolean importsExact(String turtle, String iri) {
        String token = "owl:imports";
        int from = 0;
        while (from < turtle.length()) {
            int at = turtle.indexOf(token, from);
            if (at < 0) {
                return false;
            }
            int i = at + token.length();
            while (i < turtle.length()) {
                char c = turtle.charAt(i);
                if (c == '<') {
                    int end = turtle.indexOf('>', i);
                    if (end < 0) {
                        return false;
                    }
                    if (turtle.substring(i + 1, end).equals(iri)) {
                        return true;
                    }
                    i = end + 1;
                    continue;
                }
                if (c == ';' || c == '.') {
                    break;
                }
                i++;
            }
            from = Math.max(i, at + token.length()) + 1;
        }
        return false;
    }

    private static Path sibling(String name, String relative) {
        String configured = System.getProperty("gufo.sibling.root", "..");
        Path path = Path.of(configured).resolve(name).resolve(relative);
        if (!path.isAbsolute()) {
            path = ROOT.resolve(path);
        }
        path = path.normalize();
        assertTrue(Files.isRegularFile(path), "sibling ontology is required and was not found: " + path);
        return path;
    }

    private static int domainClassCount(List<Path> files) {
        int count = 0;
        for (Path file : files) {
            Model model = ModelFactory.createDefaultModel();
            model.read(file.toUri().toString(), "TTL");
            ResIterator classes = model.listSubjectsWithProperty(RDF.type, OWL.Class);
            while (classes.hasNext()) {
                var resource = classes.next();
                if (resource.isURIResource() && resource.getURI().startsWith(NS)) {
                    count++;
                }
            }
        }
        return count;
    }
}
