package org.apache.commons.lang3.builder;

import java.util.Comparator;

/* JADX INFO: compiled from: CompareToBuilder.java */
/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f84732a = 0;

    private void t(Object obj, Object obj2, Comparator<?> comparator) {
        if (obj instanceof long[]) {
            p((long[]) obj, (long[]) obj2);
            return;
        }
        if (obj instanceof int[]) {
            o((int[]) obj, (int[]) obj2);
            return;
        }
        if (obj instanceof short[]) {
            r((short[]) obj, (short[]) obj2);
            return;
        }
        if (obj instanceof char[]) {
            l((char[]) obj, (char[]) obj2);
            return;
        }
        if (obj instanceof byte[]) {
            k((byte[]) obj, (byte[]) obj2);
            return;
        }
        if (obj instanceof double[]) {
            m((double[]) obj, (double[]) obj2);
            return;
        }
        if (obj instanceof float[]) {
            n((float[]) obj, (float[]) obj2);
        } else if (obj instanceof boolean[]) {
            s((boolean[]) obj, (boolean[]) obj2);
        } else {
            q((Object[]) obj, (Object[]) obj2, comparator);
        }
    }

    public a a(byte b11, byte b12) {
        if (this.f84732a != 0) {
            return this;
        }
        this.f84732a = Byte.compare(b11, b12);
        return this;
    }

    public a b(char c11, char c12) {
        if (this.f84732a != 0) {
            return this;
        }
        this.f84732a = Character.compare(c11, c12);
        return this;
    }

    public a c(double d11, double d12) {
        if (this.f84732a != 0) {
            return this;
        }
        this.f84732a = Double.compare(d11, d12);
        return this;
    }

    public a d(float f11, float f12) {
        if (this.f84732a != 0) {
            return this;
        }
        this.f84732a = Float.compare(f11, f12);
        return this;
    }

    public a e(int i11, int i12) {
        if (this.f84732a != 0) {
            return this;
        }
        this.f84732a = Integer.compare(i11, i12);
        return this;
    }

    public a f(long j11, long j12) {
        if (this.f84732a != 0) {
            return this;
        }
        this.f84732a = Long.compare(j11, j12);
        return this;
    }

    public a g(Object obj, Object obj2) {
        return h(obj, obj2, null);
    }

    public a h(Object obj, Object obj2, Comparator<?> comparator) {
        if (this.f84732a != 0 || obj == obj2) {
            return this;
        }
        if (obj == null) {
            this.f84732a = -1;
            return this;
        }
        if (obj2 == null) {
            this.f84732a = 1;
            return this;
        }
        if (obj.getClass().isArray()) {
            t(obj, obj2, comparator);
        } else if (comparator == null) {
            this.f84732a = ((Comparable) obj).compareTo(obj2);
        } else {
            this.f84732a = comparator.compare(obj, obj2);
        }
        return this;
    }

    public a i(short s11, short s12) {
        if (this.f84732a != 0) {
            return this;
        }
        this.f84732a = Short.compare(s11, s12);
        return this;
    }

    public a j(boolean z11, boolean z12) {
        if (this.f84732a != 0 || z11 == z12) {
            return this;
        }
        if (z11) {
            this.f84732a = 1;
        } else {
            this.f84732a = -1;
        }
        return this;
    }

    public a k(byte[] bArr, byte[] bArr2) {
        if (this.f84732a != 0 || bArr == bArr2) {
            return this;
        }
        if (bArr == null) {
            this.f84732a = -1;
            return this;
        }
        if (bArr2 == null) {
            this.f84732a = 1;
            return this;
        }
        if (bArr.length != bArr2.length) {
            this.f84732a = bArr.length >= bArr2.length ? 1 : -1;
            return this;
        }
        for (int i11 = 0; i11 < bArr.length && this.f84732a == 0; i11++) {
            a(bArr[i11], bArr2[i11]);
        }
        return this;
    }

    public a l(char[] cArr, char[] cArr2) {
        if (this.f84732a != 0 || cArr == cArr2) {
            return this;
        }
        if (cArr == null) {
            this.f84732a = -1;
            return this;
        }
        if (cArr2 == null) {
            this.f84732a = 1;
            return this;
        }
        if (cArr.length != cArr2.length) {
            this.f84732a = cArr.length >= cArr2.length ? 1 : -1;
            return this;
        }
        for (int i11 = 0; i11 < cArr.length && this.f84732a == 0; i11++) {
            b(cArr[i11], cArr2[i11]);
        }
        return this;
    }

    public a m(double[] dArr, double[] dArr2) {
        if (this.f84732a != 0 || dArr == dArr2) {
            return this;
        }
        if (dArr == null) {
            this.f84732a = -1;
            return this;
        }
        if (dArr2 == null) {
            this.f84732a = 1;
            return this;
        }
        if (dArr.length != dArr2.length) {
            this.f84732a = dArr.length >= dArr2.length ? 1 : -1;
            return this;
        }
        for (int i11 = 0; i11 < dArr.length && this.f84732a == 0; i11++) {
            c(dArr[i11], dArr2[i11]);
        }
        return this;
    }

    public a n(float[] fArr, float[] fArr2) {
        if (this.f84732a != 0 || fArr == fArr2) {
            return this;
        }
        if (fArr == null) {
            this.f84732a = -1;
            return this;
        }
        if (fArr2 == null) {
            this.f84732a = 1;
            return this;
        }
        if (fArr.length != fArr2.length) {
            this.f84732a = fArr.length >= fArr2.length ? 1 : -1;
            return this;
        }
        for (int i11 = 0; i11 < fArr.length && this.f84732a == 0; i11++) {
            d(fArr[i11], fArr2[i11]);
        }
        return this;
    }

    public a o(int[] iArr, int[] iArr2) {
        if (this.f84732a != 0 || iArr == iArr2) {
            return this;
        }
        if (iArr == null) {
            this.f84732a = -1;
            return this;
        }
        if (iArr2 == null) {
            this.f84732a = 1;
            return this;
        }
        if (iArr.length != iArr2.length) {
            this.f84732a = iArr.length >= iArr2.length ? 1 : -1;
            return this;
        }
        for (int i11 = 0; i11 < iArr.length && this.f84732a == 0; i11++) {
            e(iArr[i11], iArr2[i11]);
        }
        return this;
    }

    public a p(long[] jArr, long[] jArr2) {
        if (this.f84732a != 0 || jArr == jArr2) {
            return this;
        }
        if (jArr == null) {
            this.f84732a = -1;
            return this;
        }
        if (jArr2 == null) {
            this.f84732a = 1;
            return this;
        }
        if (jArr.length != jArr2.length) {
            this.f84732a = jArr.length >= jArr2.length ? 1 : -1;
            return this;
        }
        for (int i11 = 0; i11 < jArr.length && this.f84732a == 0; i11++) {
            f(jArr[i11], jArr2[i11]);
        }
        return this;
    }

    public a q(Object[] objArr, Object[] objArr2, Comparator<?> comparator) {
        if (this.f84732a != 0 || objArr == objArr2) {
            return this;
        }
        if (objArr == null) {
            this.f84732a = -1;
            return this;
        }
        if (objArr2 == null) {
            this.f84732a = 1;
            return this;
        }
        if (objArr.length != objArr2.length) {
            this.f84732a = objArr.length >= objArr2.length ? 1 : -1;
            return this;
        }
        for (int i11 = 0; i11 < objArr.length && this.f84732a == 0; i11++) {
            h(objArr[i11], objArr2[i11], comparator);
        }
        return this;
    }

    public a r(short[] sArr, short[] sArr2) {
        if (this.f84732a != 0 || sArr == sArr2) {
            return this;
        }
        if (sArr == null) {
            this.f84732a = -1;
            return this;
        }
        if (sArr2 == null) {
            this.f84732a = 1;
            return this;
        }
        if (sArr.length != sArr2.length) {
            this.f84732a = sArr.length >= sArr2.length ? 1 : -1;
            return this;
        }
        for (int i11 = 0; i11 < sArr.length && this.f84732a == 0; i11++) {
            i(sArr[i11], sArr2[i11]);
        }
        return this;
    }

    public a s(boolean[] zArr, boolean[] zArr2) {
        if (this.f84732a != 0 || zArr == zArr2) {
            return this;
        }
        if (zArr == null) {
            this.f84732a = -1;
            return this;
        }
        if (zArr2 == null) {
            this.f84732a = 1;
            return this;
        }
        if (zArr.length != zArr2.length) {
            this.f84732a = zArr.length >= zArr2.length ? 1 : -1;
            return this;
        }
        for (int i11 = 0; i11 < zArr.length && this.f84732a == 0; i11++) {
            j(zArr[i11], zArr2[i11]);
        }
        return this;
    }

    public int u() {
        return this.f84732a;
    }
}
