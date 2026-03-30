package org.apache.commons.lang;

import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;

/* JADX INFO: compiled from: StringUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class e {
    public static String a(String str) {
        int length;
        return (str == null || (length = str.length()) == 0) ? str : new fh0.b(length).d(Character.toTitleCase(str.charAt(0))).j(str.substring(1)).toString();
    }

    public static String b(String str, String str2) {
        return d(str) ? str2 : str;
    }

    public static boolean c(String str) {
        if (str == null || d(str)) {
            return false;
        }
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (!Character.isUpperCase(str.charAt(i11))) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(String str) {
        return str == null || str.length() == 0;
    }

    public static String e(Object[] objArr, String str) {
        if (objArr == null) {
            return null;
        }
        return f(objArr, str, 0, objArr.length);
    }

    public static String f(Object[] objArr, String str, int i11, int i12) {
        if (objArr == null) {
            return null;
        }
        if (str == null) {
            str = "";
        }
        int i13 = i12 - i11;
        if (i13 <= 0) {
            return "";
        }
        Object obj = objArr[i11];
        fh0.b bVar = new fh0.b(i13 * ((obj == null ? 16 : obj.toString().length()) + str.length()));
        for (int i14 = i11; i14 < i12; i14++) {
            if (i14 > i11) {
                bVar.j(str);
            }
            Object obj2 = objArr[i14];
            if (obj2 != null) {
                bVar.h(obj2);
            }
        }
        return bVar.toString();
    }

    public static String g(String str, int i11, char c11) {
        if (str == null) {
            return null;
        }
        int length = i11 - str.length();
        return length <= 0 ? str : length > 8192 ? h(str, i11, String.valueOf(c11)) : i(length, c11).concat(str);
    }

    public static String h(String str, int i11, String str2) {
        if (str == null) {
            return null;
        }
        if (d(str2)) {
            str2 = SSLClient.WHITE_SPACE;
        }
        int length = str2.length();
        int length2 = i11 - str.length();
        if (length2 <= 0) {
            return str;
        }
        if (length == 1 && length2 <= 8192) {
            return g(str, i11, str2.charAt(0));
        }
        if (length2 == length) {
            return str2.concat(str);
        }
        if (length2 < length) {
            return str2.substring(0, length2).concat(str);
        }
        char[] cArr = new char[length2];
        char[] charArray = str2.toCharArray();
        for (int i12 = 0; i12 < length2; i12++) {
            cArr[i12] = charArray[i12 % length];
        }
        return new String(cArr).concat(str);
    }

    private static String i(int i11, char c11) throws IndexOutOfBoundsException {
        if (i11 < 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Cannot pad a negative amount: ");
            stringBuffer.append(i11);
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        char[] cArr = new char[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            cArr[i12] = c11;
        }
        return new String(cArr);
    }

    public static String[] j(String str, String str2) {
        return k(str, str2, -1, false);
    }

    private static String[] k(String str, String str2, int i11, boolean z11) {
        int i12;
        boolean z12;
        boolean z13;
        int i13;
        int i14;
        boolean z14;
        boolean z15;
        int i15;
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length == 0) {
            return a.f84581c;
        }
        ArrayList arrayList = new ArrayList();
        if (str2 == null) {
            i14 = 0;
            z14 = false;
            z15 = false;
            i15 = 0;
            int i16 = 1;
            while (i14 < length) {
                if (Character.isWhitespace(str.charAt(i14))) {
                    if (z14 || z11) {
                        int i17 = i16 + 1;
                        if (i16 == i11) {
                            i14 = length;
                            z15 = false;
                        } else {
                            z15 = true;
                        }
                        arrayList.add(str.substring(i15, i14));
                        i16 = i17;
                        z14 = false;
                    }
                    i15 = i14 + 1;
                    i14 = i15;
                } else {
                    i14++;
                    z15 = false;
                    z14 = true;
                }
            }
        } else {
            if (str2.length() == 1) {
                char cCharAt = str2.charAt(0);
                i12 = 0;
                z12 = false;
                z13 = false;
                i13 = 0;
                int i18 = 1;
                while (i12 < length) {
                    if (str.charAt(i12) == cCharAt) {
                        if (z12 || z11) {
                            int i19 = i18 + 1;
                            if (i18 == i11) {
                                i12 = length;
                                z13 = false;
                            } else {
                                z13 = true;
                            }
                            arrayList.add(str.substring(i13, i12));
                            i18 = i19;
                            z12 = false;
                        }
                        i13 = i12 + 1;
                        i12 = i13;
                    } else {
                        i12++;
                        z13 = false;
                        z12 = true;
                    }
                }
            } else {
                i12 = 0;
                z12 = false;
                z13 = false;
                i13 = 0;
                int i21 = 1;
                while (i12 < length) {
                    if (str2.indexOf(str.charAt(i12)) >= 0) {
                        if (z12 || z11) {
                            int i22 = i21 + 1;
                            if (i21 == i11) {
                                i12 = length;
                                z13 = false;
                            } else {
                                z13 = true;
                            }
                            arrayList.add(str.substring(i13, i12));
                            i21 = i22;
                            z12 = false;
                        }
                        i13 = i12 + 1;
                        i12 = i13;
                    } else {
                        i12++;
                        z13 = false;
                        z12 = true;
                    }
                }
            }
            i14 = i12;
            z14 = z12;
            z15 = z13;
            i15 = i13;
        }
        if (z14 || (z11 && z15)) {
            arrayList.add(str.substring(i15, i14));
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}
