package org.apache.commons.lang3;

/* JADX INFO: compiled from: StringUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class e {
    public static boolean a(CharSequence charSequence, char... cArr) {
        if (!d(charSequence) && !a.j(cArr)) {
            int length = charSequence.length();
            int length2 = cArr.length;
            int i11 = length - 1;
            int i12 = length2 - 1;
            for (int i13 = 0; i13 < length; i13++) {
                char cCharAt = charSequence.charAt(i13);
                for (int i14 = 0; i14 < length2; i14++) {
                    if (cArr[i14] == cCharAt) {
                        if (!Character.isHighSurrogate(cCharAt) || i14 == i12) {
                            return true;
                        }
                        if (i13 < i11 && cArr[i14 + 1] == charSequence.charAt(i13 + 1)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static boolean b(CharSequence charSequence, char... cArr) {
        if (charSequence != null && cArr != null) {
            int length = charSequence.length();
            int i11 = length - 1;
            int length2 = cArr.length;
            int i12 = length2 - 1;
            for (int i13 = 0; i13 < length; i13++) {
                char cCharAt = charSequence.charAt(i13);
                for (int i14 = 0; i14 < length2; i14++) {
                    if (cArr[i14] == cCharAt) {
                        if (!Character.isHighSurrogate(cCharAt) || i14 == i12) {
                            return false;
                        }
                        if (i13 < i11 && cArr[i14 + 1] == charSequence.charAt(i13 + 1)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static boolean c(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return charSequence.equals(charSequence2);
        }
        int length = charSequence.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (charSequence.charAt(i11) != charSequence2.charAt(i11)) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static String e(String str, String str2, String str3) {
        return f(str, str2, str3, -1);
    }

    public static String f(String str, String str2, String str3, int i11) {
        return g(str, str2, str3, i11, false);
    }

    private static String g(String str, String str2, String str3, int i11, boolean z11) {
        String lowerCase;
        int i12;
        if (d(str) || d(str2) || str3 == null || i11 == 0) {
            return str;
        }
        if (z11) {
            lowerCase = str.toLowerCase();
            str2 = str2.toLowerCase();
        } else {
            lowerCase = str;
        }
        int i13 = 0;
        int iIndexOf = lowerCase.indexOf(str2, 0);
        if (iIndexOf == -1) {
            return str;
        }
        int length = str2.length();
        int length2 = str3.length() - length;
        if (length2 < 0) {
            length2 = 0;
        }
        if (i11 < 0) {
            i12 = 16;
        } else {
            i12 = 64;
            if (i11 <= 64) {
                i12 = i11;
            }
        }
        StringBuilder sb2 = new StringBuilder(str.length() + (length2 * i12));
        while (iIndexOf != -1) {
            sb2.append((CharSequence) str, i13, iIndexOf);
            sb2.append(str3);
            i13 = iIndexOf + length;
            i11--;
            if (i11 == 0) {
                break;
            }
            iIndexOf = lowerCase.indexOf(str2, i13);
        }
        sb2.append((CharSequence) str, i13, str.length());
        return sb2.toString();
    }
}
