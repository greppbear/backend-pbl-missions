public final class StringUtils {

    private StringUtils() {
    }

    public static String normalizeSpaces(String input) {
        if (input == null) {
            throw new IllegalArgumentException("input must not be null");
        }

        String trimmed = input.trim();
        if (trimmed.isEmpty()) {
            return "";
        }

        return trimmed.replaceAll("\\s+", " ");
    }

    public static String reverse(String input) {
        if (input == null) {
            throw new IllegalArgumentException("input must not be null");
        }
        return new StringBuilder(input).reverse().toString();
    }

    public static boolean isPalindrome(String input) {
        if (input == null) {
            throw new IllegalArgumentException("input must not be null");
        }

        String compact = input.replaceAll("\\s", "").toLowerCase();
        String reversed = new StringBuilder(compact).reverse().toString();
        return compact.equals(reversed);
    }

    public static int countWords(String input) {
        if (input == null) {
            throw new IllegalArgumentException("input must not be null");
        }

        String normalized = normalizeSpaces(input);
        if (normalized.isEmpty()) {
            return 0;
        }

        return normalized.split(" ").length;
    }
}
