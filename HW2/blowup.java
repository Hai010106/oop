String blowup(String str) {
    if (str == null || str.isEmpty()) {
        return str;
    }
    StringBuilder sb = new StringBuilder();
    int n = str.length();
    for (int i = 0; i < n; i++) {
        if (i == n - 1) {
            continue;
        }
        char c = str.charAt(i);
        if (Character.isDigit(c)) {
            int k = c - '0';
            char next = str.charAt(i + 1);
            for (int j = 0; j < k; j++) {
                sb.append(next);
            }
        } else {
            sb.append(c);
        }
    }
    return sb.toString();
}