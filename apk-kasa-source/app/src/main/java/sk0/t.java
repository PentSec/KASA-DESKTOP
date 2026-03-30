package sk0;

import androidx.core.view.ViewCompat;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes8.dex */
public class t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f89258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t f89259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t f89260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t f89261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final t f89262i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final t f89263j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final t f89264k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final t f89265l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final t f89266m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f89267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f89268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f89269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f89270d;

    static {
        a();
        f89258e = new t(0, null, 1443168256, 1);
        f89259f = new t(1, null, 1509950721, 1);
        f89260g = new t(2, null, 1124075009, 1);
        f89261h = new t(3, null, 1107297537, 1);
        f89262i = new t(4, null, 1392510721, 1);
        f89263j = new t(5, null, 1224736769, 1);
        f89264k = new t(6, null, 1174536705, 1);
        f89265l = new t(7, null, 1241579778, 1);
        f89266m = new t(8, null, 1141048066, 1);
    }

    private t(int i11, char[] cArr, int i12, int i13) {
        this.f89267a = i11;
        this.f89268b = cArr;
        this.f89269c = i12;
        this.f89270d = i13;
    }

    private static t b(char[] cArr, int i11) {
        char c11;
        char c12 = cArr[i11];
        if (c12 == 'F') {
            return f89264k;
        }
        if (c12 == 'L') {
            int i12 = 1;
            while (cArr[i11 + i12] != ';') {
                i12++;
            }
            return new t(10, cArr, i11 + 1, i12 - 1);
        }
        if (c12 == 'S') {
            return f89262i;
        }
        if (c12 == 'V') {
            return f89258e;
        }
        if (c12 == 'I') {
            return f89263j;
        }
        if (c12 == 'J') {
            return f89265l;
        }
        if (c12 == 'Z') {
            return f89259f;
        }
        if (c12 != '[') {
            switch (c12) {
                case 'B':
                    return f89261h;
                case 'C':
                    return f89260g;
                case 'D':
                    return f89266m;
                default:
                    return new t(11, cArr, i11, cArr.length - i11);
            }
        }
        int i13 = 1;
        while (true) {
            c11 = cArr[i11 + i13];
            if (c11 != '[') {
                break;
            }
            i13++;
        }
        if (c11 == 'L') {
            do {
                i13++;
            } while (cArr[i11 + i13] != ';');
        }
        return new t(9, cArr, i11, i13 + 1);
    }

    private void c(StringBuffer stringBuffer) {
        char c11;
        char[] cArr = this.f89268b;
        if (cArr == null) {
            c11 = (char) ((this.f89269c & ViewCompat.MEASURED_STATE_MASK) >>> 24);
        } else if (this.f89267a != 10) {
            stringBuffer.append(cArr, this.f89269c, this.f89270d);
            return;
        } else {
            stringBuffer.append('L');
            stringBuffer.append(this.f89268b, this.f89269c, this.f89270d);
            c11 = ';';
        }
        stringBuffer.append(c11);
    }

    private static void d(StringBuffer stringBuffer, Class cls) {
        while (!cls.isPrimitive()) {
            if (!cls.isArray()) {
                stringBuffer.append('L');
                String name = cls.getName();
                int length = name.length();
                for (int i11 = 0; i11 < length; i11++) {
                    char cCharAt = name.charAt(i11);
                    if (cCharAt == '.') {
                        cCharAt = '/';
                    }
                    stringBuffer.append(cCharAt);
                }
                stringBuffer.append(';');
                return;
            }
            stringBuffer.append('[');
            cls = cls.getComponentType();
        }
        stringBuffer.append(cls == Integer.TYPE ? 'I' : cls == Void.TYPE ? 'V' : cls == Boolean.TYPE ? 'Z' : cls == Byte.TYPE ? 'B' : cls == Character.TYPE ? 'C' : cls == Short.TYPE ? 'S' : cls == Double.TYPE ? 'D' : cls == Float.TYPE ? 'F' : 'J');
    }

    public static t[] e(String str) {
        char[] charArray = str.toCharArray();
        int i11 = 1;
        int i12 = 1;
        int i13 = 0;
        while (true) {
            int i14 = i12 + 1;
            char c11 = charArray[i12];
            if (c11 == ')') {
                break;
            }
            if (c11 == 'L') {
                while (true) {
                    i12 = i14 + 1;
                    if (charArray[i14] == ';') {
                        break;
                    }
                    i14 = i12;
                }
                i13++;
            } else {
                if (c11 != '[') {
                    i13++;
                }
                i12 = i14;
            }
        }
        t[] tVarArr = new t[i13];
        int i15 = 0;
        while (charArray[i11] != ')') {
            t tVarB = b(charArray, i11);
            tVarArr[i15] = tVarB;
            i11 += tVarB.f89270d + (tVarB.f89267a == 10 ? 2 : 0);
            i15++;
        }
        return tVarArr;
    }

    public static int f(String str) {
        int i11;
        char cCharAt;
        int i12 = 1;
        int i13 = 1;
        int i14 = 1;
        while (true) {
            i11 = i13 + 1;
            char cCharAt2 = str.charAt(i13);
            if (cCharAt2 == ')') {
                break;
            }
            if (cCharAt2 == 'L') {
                while (true) {
                    i13 = i11 + 1;
                    if (str.charAt(i11) == ';') {
                        break;
                    }
                    i11 = i13;
                }
                i14++;
            } else {
                if (cCharAt2 == '[') {
                    while (true) {
                        cCharAt = str.charAt(i11);
                        if (cCharAt != '[') {
                            break;
                        }
                        i11++;
                    }
                    if (cCharAt == 'D' || cCharAt == 'J') {
                        i14--;
                    }
                } else {
                    i14 = (cCharAt2 == 'D' || cCharAt2 == 'J') ? i14 + 2 : i14 + 1;
                }
                i13 = i11;
            }
        }
        char cCharAt3 = str.charAt(i11);
        int i15 = i14 << 2;
        if (cCharAt3 == 'V') {
            i12 = 0;
        } else if (cCharAt3 == 'D' || cCharAt3 == 'J') {
            i12 = 2;
        }
        return i15 | i12;
    }

    public static String h(Class cls) {
        StringBuffer stringBuffer = new StringBuffer();
        d(stringBuffer, cls);
        return stringBuffer.toString();
    }

    public static String j(Class cls) {
        return cls.getName().replace('.', '/');
    }

    public static String k(Method method) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('(');
        for (Class<?> cls : parameterTypes) {
            d(stringBuffer, cls);
        }
        stringBuffer.append(')');
        d(stringBuffer, method.getReturnType());
        return stringBuffer.toString();
    }

    public static t l(String str) {
        return b(str.toCharArray(), 0);
    }

    public static t m(String str) {
        char[] charArray = str.toCharArray();
        return new t(charArray[0] == '[' ? 9 : 10, charArray, 0, charArray.length);
    }

    public static t o(Class cls) {
        return cls.isPrimitive() ? cls == Integer.TYPE ? f89263j : cls == Void.TYPE ? f89258e : cls == Boolean.TYPE ? f89259f : cls == Byte.TYPE ? f89261h : cls == Character.TYPE ? f89260g : cls == Short.TYPE ? f89262i : cls == Double.TYPE ? f89266m : cls == Float.TYPE ? f89264k : f89265l : p(h(cls));
    }

    public static t p(String str) {
        return b(str.toCharArray(), 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        int i11 = this.f89267a;
        if (i11 != tVar.f89267a) {
            return false;
        }
        if (i11 >= 9) {
            int i12 = this.f89270d;
            if (i12 != tVar.f89270d) {
                return false;
            }
            int i13 = this.f89269c;
            int i14 = tVar.f89269c;
            int i15 = i12 + i13;
            while (i13 < i15) {
                if (this.f89268b[i13] != tVar.f89268b[i14]) {
                    return false;
                }
                i13++;
                i14++;
            }
        }
        return true;
    }

    public String g() {
        StringBuffer stringBuffer = new StringBuffer();
        c(stringBuffer);
        return stringBuffer.toString();
    }

    public int hashCode() {
        int i11 = this.f89267a;
        int i12 = i11 * 13;
        if (i11 >= 9) {
            int i13 = this.f89269c;
            int i14 = this.f89270d + i13;
            while (i13 < i14) {
                i12 = (i12 + this.f89268b[i13]) * 17;
                i13++;
            }
        }
        return i12;
    }

    public String i() {
        return new String(this.f89268b, this.f89269c, this.f89270d);
    }

    public int n() {
        return this.f89267a;
    }

    public String toString() {
        return g();
    }

    static /* synthetic */ void a() {
    }
}
