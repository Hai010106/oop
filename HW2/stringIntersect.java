import java.util.HashSet;

public static Boolean stringIntersect(String a, String b, int len) {
  if (a == null || b == null || len <= 0 || a.length() < len || b.length() < len) {
    return false;
  }
  HashSet<String> hs = new HashSet<>();
  for (int i = 0; i <= a.length() - len; i++) {
    hs.add(a.substring(i, i + len));
  }
  for (int i = 0; i <= b.length() - len; i++) {
    String s = b.substring(i, i + len);
    if (hs.contains(s)) {
        return true;
    }
  }
  return false;
} 
