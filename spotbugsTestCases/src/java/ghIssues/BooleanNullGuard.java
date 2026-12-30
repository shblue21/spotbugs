package ghIssues;

public class BooleanNullGuard {
    static void require(boolean valid, String message) {
        if (!valid) {
            throw new IllegalArgumentException(message);
        }
    }

    static void requireIfStrict(boolean valid, boolean strict) {
        if (!valid && strict) {
            throw new IllegalArgumentException();
        }
    }

    static int checkedIndex(boolean valid) {
        if (!valid) {
            throw new IllegalArgumentException();
        }
        return 0;
    }

    public int savedCondition(boolean present, String input, boolean verbose) {
        String value = present ? input : null;
        boolean valid = value != null;
        require(valid, "missing");
        String prefix = verbose ? "value: " : "";
        return prefix.length() + value.length();
    }

    public int optionalGuard(boolean present, String input, boolean strict) {
        String value = present ? input : null;
        requireIfStrict(value != null, strict);
        return value.length();
    }

    public int inverted(boolean present, String input) {
        String value = present ? input : null;
        require(value == null, "expected null");
        return value.length();
    }

    public int reassigned(boolean present, String input) {
        String value = present ? input : null;
        boolean valid = value != null;
        value = present ? null : input;
        require(valid, "missing");
        return value.length();
    }

    public int recovered(boolean present, String input) {
        String value = present ? input : null;
        try {
            require(value != null, "missing");
        } catch (IllegalArgumentException ignored) {
            // Execution continues without a valid value.
        }
        return value.length();
    }

    public char conditionalIndex(boolean present, String input, boolean bypass) {
        String value = present ? input : null;
        return value.charAt(bypass ? 0 : checkedIndex(value != null));
    }
}
