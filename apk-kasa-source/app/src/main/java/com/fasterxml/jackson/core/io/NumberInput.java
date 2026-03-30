package com.fasterxml.jackson.core.io;

import androidx.core.location.LocationRequestCompat;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes.dex */
public final class NumberInput {
    static final String MIN_LONG_STR_NO_SIGN = String.valueOf(Long.MIN_VALUE).substring(1);
    static final String MAX_LONG_STR = String.valueOf(LocationRequestCompat.PASSIVE_INTERVAL);

    private static NumberFormatException _badBD(String str) {
        return new NumberFormatException("Value \"" + str + "\" can not be represented as BigDecimal");
    }

    public static boolean inLongRange(char[] cArr, int i11, int i12, boolean z11) {
        String str = z11 ? MIN_LONG_STR_NO_SIGN : MAX_LONG_STR;
        int length = str.length();
        if (i12 < length) {
            return true;
        }
        if (i12 > length) {
            return false;
        }
        for (int i13 = 0; i13 < length; i13++) {
            int iCharAt = cArr[i11 + i13] - str.charAt(i13);
            if (iCharAt != 0) {
                return iCharAt < 0;
            }
        }
        return true;
    }

    public static int parseAsInt(String str, int i11) {
        String strTrim;
        int length;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return i11;
        }
        int i12 = 0;
        if (length > 0) {
            char cCharAt = strTrim.charAt(0);
            if (cCharAt == '+') {
                strTrim = strTrim.substring(1);
                length = strTrim.length();
            } else if (cCharAt == '-') {
                i12 = 1;
            }
        }
        while (i12 < length) {
            char cCharAt2 = strTrim.charAt(i12);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                try {
                    return (int) parseDouble(strTrim);
                } catch (NumberFormatException unused) {
                    return i11;
                }
            }
            i12++;
        }
        try {
            return Integer.parseInt(strTrim);
        } catch (NumberFormatException unused2) {
            return i11;
        }
    }

    public static long parseAsLong(String str, long j11) {
        String strTrim;
        int length;
        if (str == null || (length = (strTrim = str.trim()).length()) == 0) {
            return j11;
        }
        int i11 = 0;
        if (length > 0) {
            char cCharAt = strTrim.charAt(0);
            if (cCharAt == '+') {
                strTrim = strTrim.substring(1);
                length = strTrim.length();
            } else if (cCharAt == '-') {
                i11 = 1;
            }
        }
        while (i11 < length) {
            char cCharAt2 = strTrim.charAt(i11);
            if (cCharAt2 > '9' || cCharAt2 < '0') {
                try {
                    return (long) parseDouble(strTrim);
                } catch (NumberFormatException unused) {
                    return j11;
                }
            }
            i11++;
        }
        try {
            return Long.parseLong(strTrim);
        } catch (NumberFormatException unused2) {
            return j11;
        }
    }

    public static BigDecimal parseBigDecimal(String str) throws NumberFormatException {
        try {
            return new BigDecimal(str);
        } catch (NumberFormatException unused) {
            throw _badBD(str);
        }
    }

    public static double parseDouble(String str) throws NumberFormatException {
        if ("2.2250738585072012e-308".equals(str)) {
            return Double.MIN_VALUE;
        }
        return Double.parseDouble(str);
    }

    public static int parseInt(char[] cArr, int i11, int i12) {
        int i13 = cArr[i11] - '0';
        if (i12 > 4) {
            int i14 = ((i13 * 10) + (cArr[r5] - '0')) * 10;
            int i15 = (i14 + (cArr[r5] - '0')) * 10;
            int i16 = (i15 + (cArr[r5] - '0')) * 10;
            i11 = i11 + 1 + 1 + 1 + 1;
            i13 = i16 + (cArr[i11] - '0');
            i12 -= 4;
            if (i12 > 4) {
                int i17 = ((i13 * 10) + (cArr[r5] - '0')) * 10;
                int i18 = (i17 + (cArr[r5] - '0')) * 10;
                int i19 = i11 + 1 + 1 + 1;
                return ((i18 + (cArr[i19] - '0')) * 10) + (cArr[i19 + 1] - '0');
            }
        }
        if (i12 <= 1) {
            return i13;
        }
        int i21 = i11 + 1;
        int i22 = (i13 * 10) + (cArr[i21] - '0');
        if (i12 <= 2) {
            return i22;
        }
        int i23 = i21 + 1;
        int i24 = (i22 * 10) + (cArr[i23] - '0');
        return i12 > 3 ? (i24 * 10) + (cArr[i23 + 1] - '0') : i24;
    }

    public static long parseLong(char[] cArr, int i11, int i12) {
        int i13 = i12 - 9;
        return (((long) parseInt(cArr, i11, i13)) * 1000000000) + ((long) parseInt(cArr, i11 + i13, 9));
    }

    public static BigDecimal parseBigDecimal(char[] cArr) throws NumberFormatException {
        return parseBigDecimal(cArr, 0, cArr.length);
    }

    public static long parseLong(String str) {
        if (str.length() <= 9) {
            return parseInt(str);
        }
        return Long.parseLong(str);
    }

    public static boolean inLongRange(String str, boolean z11) {
        String str2 = z11 ? MIN_LONG_STR_NO_SIGN : MAX_LONG_STR;
        int length = str2.length();
        int length2 = str.length();
        if (length2 < length) {
            return true;
        }
        if (length2 > length) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11++) {
            int iCharAt = str.charAt(i11) - str2.charAt(i11);
            if (iCharAt != 0) {
                return iCharAt < 0;
            }
        }
        return true;
    }

    public static BigDecimal parseBigDecimal(char[] cArr, int i11, int i12) throws NumberFormatException {
        try {
            return new BigDecimal(cArr, i11, i12);
        } catch (NumberFormatException unused) {
            throw _badBD(new String(cArr, i11, i12));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0072, code lost:
    
        return java.lang.Integer.parseInt(r8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int parseInt(java.lang.String r8) {
        /*
            r0 = 0
            char r1 = r8.charAt(r0)
            int r2 = r8.length()
            r3 = 45
            r4 = 1
            if (r1 != r3) goto Lf
            r0 = r4
        Lf:
            r3 = 10
            if (r0 == 0) goto L23
            if (r2 == r4) goto L1e
            if (r2 <= r3) goto L18
            goto L1e
        L18:
            char r1 = r8.charAt(r4)
            r4 = 2
            goto L2c
        L1e:
            int r8 = java.lang.Integer.parseInt(r8)
            return r8
        L23:
            r5 = 9
            if (r2 <= r5) goto L2c
            int r8 = java.lang.Integer.parseInt(r8)
            return r8
        L2c:
            r5 = 57
            if (r1 > r5) goto L81
            r6 = 48
            if (r1 >= r6) goto L35
            goto L81
        L35:
            int r1 = r1 - r6
            if (r4 >= r2) goto L7d
            int r7 = r4 + 1
            char r4 = r8.charAt(r4)
            if (r4 > r5) goto L78
            if (r4 >= r6) goto L43
            goto L78
        L43:
            int r1 = r1 * 10
            int r4 = r4 - r6
            int r1 = r1 + r4
            if (r7 >= r2) goto L7d
            int r4 = r7 + 1
            char r7 = r8.charAt(r7)
            if (r7 > r5) goto L73
            if (r7 >= r6) goto L54
            goto L73
        L54:
            int r1 = r1 * 10
            int r7 = r7 - r6
            int r1 = r1 + r7
            if (r4 >= r2) goto L7d
        L5a:
            int r7 = r4 + 1
            char r4 = r8.charAt(r4)
            if (r4 > r5) goto L6e
            if (r4 >= r6) goto L65
            goto L6e
        L65:
            int r1 = r1 * r3
            int r4 = r4 + (-48)
            int r1 = r1 + r4
            if (r7 < r2) goto L6c
            goto L7d
        L6c:
            r4 = r7
            goto L5a
        L6e:
            int r8 = java.lang.Integer.parseInt(r8)
            return r8
        L73:
            int r8 = java.lang.Integer.parseInt(r8)
            return r8
        L78:
            int r8 = java.lang.Integer.parseInt(r8)
            return r8
        L7d:
            if (r0 == 0) goto L80
            int r1 = -r1
        L80:
            return r1
        L81:
            int r8 = java.lang.Integer.parseInt(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.NumberInput.parseInt(java.lang.String):int");
    }
}
