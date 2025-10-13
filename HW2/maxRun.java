public static int maxRun(String str) {
    if (str == null || str.isEmpty()) {
        return 0;
    }
    int maxLength = 1;
    int currentLength = 1;
    for (int i = (int) str.length() - 1; i > 0; i--) {
        if (str.charAt(i) == str.charAt(i - 1)) {
            currentLength++;
            if (currentLength > maxLength) {
                maxLength = currentLength;
            }
        } else {
            currentLength = 1;
        }
    }
    return maxLength;
}
