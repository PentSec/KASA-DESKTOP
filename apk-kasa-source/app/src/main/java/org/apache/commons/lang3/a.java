package org.apache.commons.lang3;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: compiled from: ArrayUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object[] f84713a = new Object[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?>[] f84714b = new Class[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f84715c = new String[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f84716d = new long[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Long[] f84717e = new Long[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f84718f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Integer[] f84719g = new Integer[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final short[] f84720h = new short[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Short[] f84721i = new Short[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f84722j = new byte[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Byte[] f84723k = new Byte[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final double[] f84724l = new double[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Double[] f84725m = new Double[0];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final float[] f84726n = new float[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Float[] f84727o = new Float[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final boolean[] f84728p = new boolean[0];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Boolean[] f84729q = new Boolean[0];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final char[] f84730r = new char[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Character[] f84731s = new Character[0];

    public static int[] a(int[] iArr, int i11) {
        int[] iArr2 = (int[]) f(iArr, Integer.TYPE);
        iArr2[iArr2.length - 1] = i11;
        return iArr2;
    }

    public static <T> T[] b(T[] tArr, T t11) {
        Class<?> componentType;
        if (tArr != null) {
            componentType = tArr.getClass().getComponentType();
        } else {
            if (t11 == null) {
                throw new IllegalArgumentException("Arguments cannot both be null");
            }
            componentType = t11.getClass();
        }
        T[] tArr2 = (T[]) ((Object[]) f(tArr, componentType));
        tArr2[tArr2.length - 1] = t11;
        return tArr2;
    }

    public static int[] c(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        return (int[]) iArr.clone();
    }

    public static <T> T[] d(T[] tArr) {
        if (tArr == null) {
            return null;
        }
        return (T[]) ((Object[]) tArr.clone());
    }

    public static boolean e(Object[] objArr, Object obj) {
        return h(objArr, obj) != -1;
    }

    private static Object f(Object obj, Class<?> cls) {
        if (obj == null) {
            return Array.newInstance(cls, 1);
        }
        int length = Array.getLength(obj);
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), length + 1);
        System.arraycopy(obj, 0, objNewInstance, 0, length);
        return objNewInstance;
    }

    public static int g(Object obj) {
        if (obj == null) {
            return 0;
        }
        return Array.getLength(obj);
    }

    public static int h(Object[] objArr, Object obj) {
        return i(objArr, obj, 0);
    }

    public static int i(Object[] objArr, Object obj, int i11) {
        if (objArr == null) {
            return -1;
        }
        if (i11 < 0) {
            i11 = 0;
        }
        if (obj == null) {
            while (i11 < objArr.length) {
                if (objArr[i11] == null) {
                    return i11;
                }
                i11++;
            }
        } else {
            while (i11 < objArr.length) {
                if (obj.equals(objArr[i11])) {
                    return i11;
                }
                i11++;
            }
        }
        return -1;
    }

    public static boolean j(char[] cArr) {
        return g(cArr) == 0;
    }

    public static boolean k(int[] iArr) {
        return g(iArr) == 0;
    }

    public static boolean l(int[] iArr) {
        return !k(iArr);
    }

    static Object m(Object obj, int... iArr) {
        int i11;
        int i12;
        int iG = g(obj);
        int[] iArrC = c(iArr);
        Arrays.sort(iArrC);
        if (l(iArrC)) {
            int length = iArrC.length;
            int i13 = iG;
            i11 = 0;
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                i12 = iArrC[length];
                if (i12 < 0 || i12 >= iG) {
                    break;
                }
                if (i12 < i13) {
                    i11++;
                    i13 = i12;
                }
            }
            throw new IndexOutOfBoundsException("Index: " + i12 + ", Length: " + iG);
        }
        i11 = 0;
        int i14 = iG - i11;
        Object objNewInstance = Array.newInstance(obj.getClass().getComponentType(), i14);
        if (i11 < iG) {
            int length2 = iArrC.length - 1;
            while (length2 >= 0) {
                int i15 = iArrC[length2];
                int i16 = iG - i15;
                if (i16 > 1) {
                    int i17 = i16 - 1;
                    i14 -= i17;
                    System.arraycopy(obj, i15 + 1, objNewInstance, i14, i17);
                }
                length2--;
                iG = i15;
            }
            if (iG > 0) {
                System.arraycopy(obj, 0, objNewInstance, 0, iG);
            }
        }
        return objNewInstance;
    }

    public static <T> T[] n(T[] tArr, int... iArr) {
        return (T[]) ((Object[]) m(tArr, iArr));
    }
}
