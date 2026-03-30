package com.google.common.base;

/* JADX INFO: compiled from: Ascii.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static boolean a(CharSequence s12, CharSequence s22) {
        int iB;
        int length = s12.length();
        if (s12 == s22) {
            return true;
        }
        if (length != s22.length()) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = s12.charAt(i11);
            char cCharAt2 = s22.charAt(i11);
            if (cCharAt != cCharAt2 && ((iB = b(cCharAt)) >= 26 || iB != b(cCharAt2))) {
                return false;
            }
        }
        return true;
    }

    private static int b(char c11) {
        return (char) ((c11 | ' ') - 97);
    }

    public static boolean c(char c11) {
        return c11 >= 'a' && c11 <= 'z';
    }

    public static boolean d(char c11) {
        return c11 >= 'A' && c11 <= 'Z';
    }

    public static String e(String string) {
        int length = string.length();
        int i11 = 0;
        while (i11 < length) {
            if (d(string.charAt(i11))) {
                char[] charArray = string.toCharArray();
                while (i11 < length) {
                    char c11 = charArray[i11];
                    if (d(c11)) {
                        charArray[i11] = (char) (c11 ^ ' ');
                    }
                    i11++;
                }
                return String.valueOf(charArray);
            }
            i11++;
        }
        return string;
    }

    public static char f(char c11) {
        return c(c11) ? (char) (c11 ^ ' ') : c11;
    }

    public static String g(String string) {
        int length = string.length();
        int i11 = 0;
        while (i11 < length) {
            if (c(string.charAt(i11))) {
                char[] charArray = string.toCharArray();
                while (i11 < length) {
                    char c11 = charArray[i11];
                    if (c(c11)) {
                        charArray[i11] = (char) (c11 ^ ' ');
                    }
                    i11++;
                }
                return String.valueOf(charArray);
            }
            i11++;
        }
        return string;
    }
}
