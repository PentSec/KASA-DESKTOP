package com.mchange.v1.util;

import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: ArrayUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static int a(int[] iArr) {
        int length = iArr.length;
        int i11 = length;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            int i14 = i12 % 32;
            i11 ^= (i13 << (32 - i14)) | (i13 >>> i14);
        }
        return i11;
    }

    public static int b(Object[] objArr) {
        int length = objArr.length;
        int i11 = length;
        for (int i12 = 0; i12 < length; i12++) {
            int iB = h6.b.b(objArr[i12]);
            int i13 = i12 % 32;
            i11 ^= (iB << (32 - i13)) | (iB >>> i13);
        }
        return i11;
    }

    public static int c(int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        return a(iArr);
    }

    public static int d(Object[] objArr) {
        if (objArr == null) {
            return 0;
        }
        return b(objArr);
    }

    public static String e(byte[] bArr) {
        String[] strArr = new String[bArr.length];
        int length = bArr.length;
        int length2 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            String strValueOf = String.valueOf((int) bArr[i11]);
            length2 += strValueOf.length();
            strArr[i11] = strValueOf;
        }
        return l(strArr, length2 + bArr.length + 1);
    }

    public static String f(char[] cArr) {
        String[] strArr = new String[cArr.length];
        int length = cArr.length;
        int length2 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            String strValueOf = String.valueOf(cArr[i11]);
            length2 += strValueOf.length();
            strArr[i11] = strValueOf;
        }
        return l(strArr, length2 + cArr.length + 1);
    }

    public static String g(double[] dArr) {
        String[] strArr = new String[dArr.length];
        int length = dArr.length;
        int length2 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            String strValueOf = String.valueOf(dArr[i11]);
            length2 += strValueOf.length();
            strArr[i11] = strValueOf;
        }
        return l(strArr, length2 + dArr.length + 1);
    }

    public static String h(float[] fArr) {
        String[] strArr = new String[fArr.length];
        int length = fArr.length;
        int length2 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            String strValueOf = String.valueOf(fArr[i11]);
            length2 += strValueOf.length();
            strArr[i11] = strValueOf;
        }
        return l(strArr, length2 + fArr.length + 1);
    }

    public static String i(int[] iArr) {
        String[] strArr = new String[iArr.length];
        int length = iArr.length;
        int length2 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            String strValueOf = String.valueOf(iArr[i11]);
            length2 += strValueOf.length();
            strArr[i11] = strValueOf;
        }
        return l(strArr, length2 + iArr.length + 1);
    }

    public static String j(long[] jArr) {
        String[] strArr = new String[jArr.length];
        int length = jArr.length;
        int length2 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            String strValueOf = String.valueOf(jArr[i11]);
            length2 += strValueOf.length();
            strArr[i11] = strValueOf;
        }
        return l(strArr, length2 + jArr.length + 1);
    }

    public static String k(Object[] objArr) {
        String[] strArr = new String[objArr.length];
        int length = objArr.length;
        int length2 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            Object obj = objArr[i11];
            String strK = obj instanceof Object[] ? k((Object[]) obj) : obj instanceof double[] ? g((double[]) obj) : obj instanceof float[] ? h((float[]) obj) : obj instanceof long[] ? j((long[]) obj) : obj instanceof int[] ? i((int[]) obj) : obj instanceof short[] ? m((short[]) obj) : obj instanceof char[] ? f((char[]) obj) : obj instanceof byte[] ? e((byte[]) obj) : obj instanceof boolean[] ? n((boolean[]) obj) : String.valueOf(obj);
            length2 += strK.length();
            strArr[i11] = strK;
        }
        return l(strArr, length2 + objArr.length + 1);
    }

    private static String l(String[] strArr, int i11) {
        StringBuffer stringBuffer = new StringBuffer(i11);
        stringBuffer.append('[');
        boolean z11 = true;
        for (String str : strArr) {
            if (z11) {
                z11 = false;
            } else {
                stringBuffer.append(StringUtil.COMMA);
            }
            stringBuffer.append(str);
        }
        stringBuffer.append(']');
        return stringBuffer.toString();
    }

    public static String m(short[] sArr) {
        String[] strArr = new String[sArr.length];
        int length = sArr.length;
        int length2 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            String strValueOf = String.valueOf((int) sArr[i11]);
            length2 += strValueOf.length();
            strArr[i11] = strValueOf;
        }
        return l(strArr, length2 + sArr.length + 1);
    }

    public static String n(boolean[] zArr) {
        String[] strArr = new String[zArr.length];
        int length = zArr.length;
        int length2 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            String strValueOf = String.valueOf(zArr[i11]);
            length2 += strValueOf.length();
            strArr[i11] = strValueOf;
        }
        return l(strArr, length2 + zArr.length + 1);
    }
}
