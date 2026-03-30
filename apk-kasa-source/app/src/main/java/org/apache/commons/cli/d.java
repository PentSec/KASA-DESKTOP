package org.apache.commons.cli;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes8.dex */
final class d {
    static String a(String str) {
        if (str == null) {
            return null;
        }
        return str.startsWith("--") ? str.substring(2, str.length()) : str.startsWith("-") ? str.substring(1, str.length()) : str;
    }
}
