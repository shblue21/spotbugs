package edu.umd.cs.findbugs.detect;

import org.junit.jupiter.api.Test;

import edu.umd.cs.findbugs.AbstractIntegrationTest;

class BooleanNullGuardTest extends AbstractIntegrationTest {
    @Test
    void onlySuppressUsesProtectedByTheSameNullCheck() {
        performAnalysis("ghIssues/BooleanNullGuard.class");
        String bug = "NP_NULL_ON_SOME_PATH";
        assertNoBugInMethod(bug, "BooleanNullGuard", "savedCondition");
        assertBugInMethod(bug, "BooleanNullGuard", "optionalGuard");
        assertBugInMethod(bug, "BooleanNullGuard", "inverted");
        assertBugInMethod(bug, "BooleanNullGuard", "reassigned");
        assertBugInMethod(bug, "BooleanNullGuard", "recovered");
        assertBugInMethod(bug, "BooleanNullGuard", "conditionalIndex");
    }
}
