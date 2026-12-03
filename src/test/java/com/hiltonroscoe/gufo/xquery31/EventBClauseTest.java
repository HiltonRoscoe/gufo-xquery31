package com.hiltonroscoe.gufo.xquery31;

import com.hiltonroscoe.gufo.harness.eventb.CamilleProject;
import com.hiltonroscoe.gufo.harness.eventb.EventBText;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Setters, ordering expressions, constructors, validate, and default
 * namespaces. Each development is one context, one abstract machine, and
 * one flag refinement. A formula EventBText rejects stays in the registry.
 */
class EventBClauseTest {

    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final Set<String> EARLIER = Set.of("query-processing", "try-catch");

    @Test
    void behaviorDevelopmentsMatchTheRegistry() throws Exception {
        Path eventb = ROOT.resolve("eventb");
        Path merged = Files.createTempDirectory("xquery-behavior");
        List<Path> developments = new ArrayList<>();
        try (var dirs = Files.list(eventb)) {
            dirs.filter(Files::isDirectory)
                    .filter(dir -> !EARLIER.contains(dir.getFileName().toString()))
                    .sorted(Comparator.comparing(dir -> dir.getFileName().toString()))
                    .forEach(developments::add);
        }
        assertEquals(21, developments.size());
        for (Path development : developments) {
            assertFalse(hasRodinSave(development), development.toString());
            Path generated = CamilleProject.generate(development);
            try (var files = Files.list(generated)) {
                for (Path file : files.toList()) {
                    String name = file.getFileName().toString();
                    if (!name.endsWith(".buc") && !name.endsWith(".bum")) {
                        continue;
                    }
                    Path dest = merged.resolve(name);
                    assertFalse(Files.exists(dest), "duplicate component " + name);
                    Files.copy(file, dest);
                }
            }
        }
        String registry = Files.readString(eventb.resolve("behavior-coverage.ttl"), StandardCharsets.UTF_8);
        assertTrue(registry.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/eventb-coverage#>"));
        assertFalse(registry.contains("owl:imports <https://hiltonroscoe.com/ns/gufo/xquery#"));
        assertTrue(registry.contains("It is not a flag and it is not an action of a machine."));
        Set<String> ids = EventBText.check(merged, registry, "xquery31:Behavior-");
        assertTrue(ids.contains("xquery31:Behavior-boundary-space-apply"));
        assertTrue(ids.contains("xquery31:Behavior-direct-element-construct"));
        assertTrue(ids.contains("xquery31:Behavior-element-namespace-apply"));
        assertTrue(ids.contains("xquery31:Behavior-validate-expr-validate"));
        assertTrue(ids.contains("xquery31:Behavior-reject-boundary-card"));
        String boundary = Files.readString(merged.resolve("BoundarySpaceApply_flag.bum"), StandardCharsets.UTF_8);
        assertTrue(boundary.contains("phase=chosen\u21d4applied=TRUE"));
        String element = Files.readString(merged.resolve("DirectElementBuild.bum"), StandardCharsets.UTF_8);
        assertTrue(element.contains("phase:\u2208{built,failed}"));
        try (var walk = Files.walk(eventb)) {
            for (Path file : walk.filter(path -> path.getFileName().toString().endsWith(".camille")).toList()) {
                String text = Files.readString(file, StandardCharsets.UTF_8);
                assertFalse(text.indexOf('\u2322') >= 0, file.toString());
                assertFalse(text.indexOf('\u222a') >= 0, file.toString());
                assertFalse(text.indexOf('\u2200') >= 0, file.toString());
            }
        }
    }

    private static boolean hasRodinSave(Path directory) throws Exception {
        try (var files = Files.list(directory)) {
            return files.anyMatch(file -> {
                String name = file.getFileName().toString();
                return name.endsWith(".buc") || name.endsWith(".bum") || name.endsWith(".bpr")
                        || name.endsWith(".bps") || name.endsWith(".bpo");
            });
        }
    }
}
