package org.apache.commons.cli;

/* JADX INFO: compiled from: OptionValidator.java */
/* JADX INFO: loaded from: classes8.dex */
final class a {
    private static boolean a(char c11) {
        return Character.isJavaIdentifierPart(c11);
    }

    private static boolean b(char c11) {
        return a(c11) || c11 == '?' || c11 == '@';
    }

    static void c(String str) throws IllegalArgumentException {
        if (str == null) {
            return;
        }
        if (str.length() == 1) {
            char cCharAt = str.charAt(0);
            if (b(cCharAt)) {
                return;
            }
            throw new IllegalArgumentException("Illegal option name '" + cCharAt + "'");
        }
        for (char c11 : str.toCharArray()) {
            if (!a(c11)) {
                throw new IllegalArgumentException("The option '" + str + "' contains an illegal character : '" + c11 + "'");
            }
        }
    }
}
