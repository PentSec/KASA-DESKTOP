package org.apache.commons.io;

import java.io.File;
import java.util.ArrayList;
import java.util.Stack;

/* JADX INFO: compiled from: FilenameUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f84570a = Character.toString('.');

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char f84571b = File.separatorChar;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final char f84572c;

    static {
        if (e()) {
            f84572c = '/';
        } else {
            f84572c = '\\';
        }
    }

    private static void a(String str) {
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) == 0) {
                throw new IllegalArgumentException("Null byte present in file/path name. There are no known legitimate use cases for such data, but several injection attacks may use it");
            }
        }
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        int iC = c(str);
        return iC == -1 ? "" : str.substring(iC + 1);
    }

    public static int c(String str) {
        int iLastIndexOf;
        if (str != null && d(str) <= (iLastIndexOf = str.lastIndexOf(46))) {
            return iLastIndexOf;
        }
        return -1;
    }

    public static int d(String str) {
        if (str == null) {
            return -1;
        }
        return Math.max(str.lastIndexOf(47), str.lastIndexOf(92));
    }

    static boolean e() {
        return f84571b == '\\';
    }

    public static String f(String str) {
        if (str == null) {
            return null;
        }
        a(str);
        int iC = c(str);
        return iC == -1 ? str : str.substring(0, iC);
    }

    static String[] g(String str) {
        if (str.indexOf(63) == -1 && str.indexOf(42) == -1) {
            return new String[]{str};
        }
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        int length = charArray.length;
        int i11 = 0;
        char c11 = 0;
        while (i11 < length) {
            char c12 = charArray[i11];
            if (c12 == '?' || c12 == '*') {
                if (sb2.length() != 0) {
                    arrayList.add(sb2.toString());
                    sb2.setLength(0);
                }
                if (c12 == '?') {
                    arrayList.add("?");
                } else if (c11 != '*') {
                    arrayList.add("*");
                }
            } else {
                sb2.append(c12);
            }
            i11++;
            c11 = c12;
        }
        if (sb2.length() != 0) {
            arrayList.add(sb2.toString());
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean h(String str, String str2) {
        return i(str, str2, IOCase.SENSITIVE);
    }

    public static boolean i(String str, String str2, IOCase iOCase) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str != null && str2 != null) {
            if (iOCase == null) {
                iOCase = IOCase.SENSITIVE;
            }
            String[] strArrG = g(str2);
            Stack stack = new Stack();
            boolean z11 = false;
            int length = 0;
            int i11 = 0;
            do {
                if (stack.size() > 0) {
                    int[] iArr = (int[]) stack.pop();
                    i11 = iArr[0];
                    length = iArr[1];
                    z11 = true;
                }
                while (i11 < strArrG.length) {
                    if (strArrG[i11].equals("?")) {
                        length++;
                        if (length > str.length()) {
                            break;
                        }
                        z11 = false;
                        i11++;
                    } else if (strArrG[i11].equals("*")) {
                        if (i11 == strArrG.length - 1) {
                            length = str.length();
                        }
                        z11 = true;
                        i11++;
                    } else {
                        if (z11) {
                            length = iOCase.checkIndexOf(str, length, strArrG[i11]);
                            if (length == -1) {
                                break;
                            }
                            int iCheckIndexOf = iOCase.checkIndexOf(str, length + 1, strArrG[i11]);
                            if (iCheckIndexOf >= 0) {
                                stack.push(new int[]{i11, iCheckIndexOf});
                            }
                            length += strArrG[i11].length();
                            z11 = false;
                        } else {
                            if (!iOCase.checkRegionMatches(str, length, strArrG[i11])) {
                                break;
                            }
                            length += strArrG[i11].length();
                            z11 = false;
                        }
                        i11++;
                    }
                }
                if (i11 == strArrG.length && length == str.length()) {
                    return true;
                }
            } while (stack.size() > 0);
        }
        return false;
    }
}
