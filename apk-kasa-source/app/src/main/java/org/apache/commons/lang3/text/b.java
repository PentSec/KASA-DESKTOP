package org.apache.commons.lang3.text;

import io.netty.util.internal.StringUtil;
import java.util.Arrays;

/* JADX INFO: compiled from: StrMatcher.java */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f84779a = new a(StringUtil.COMMA);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f84780b = new a('\t');

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f84781c = new a(' ');

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b f84782d = new C0656b(" \t\n\r\f".toCharArray());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f84783e = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final b f84784f = new a('\'');

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final b f84785g = new a(StringUtil.DOUBLE_QUOTE);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f84786h = new C0656b("'\"".toCharArray());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final b f84787i = new c();

    /* JADX INFO: compiled from: StrMatcher.java */
    static final class a extends b {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final char f84788j;

        a(char c11) {
            this.f84788j = c11;
        }

        @Override // org.apache.commons.lang3.text.b
        public int d(char[] cArr, int i11, int i12, int i13) {
            return this.f84788j == cArr[i11] ? 1 : 0;
        }
    }

    /* JADX INFO: renamed from: org.apache.commons.lang3.text.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: StrMatcher.java */
    static final class C0656b extends b {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final char[] f84789j;

        C0656b(char[] cArr) {
            char[] cArr2 = (char[]) cArr.clone();
            this.f84789j = cArr2;
            Arrays.sort(cArr2);
        }

        @Override // org.apache.commons.lang3.text.b
        public int d(char[] cArr, int i11, int i12, int i13) {
            return Arrays.binarySearch(this.f84789j, cArr[i11]) >= 0 ? 1 : 0;
        }
    }

    /* JADX INFO: compiled from: StrMatcher.java */
    static final class c extends b {
        c() {
        }

        @Override // org.apache.commons.lang3.text.b
        public int d(char[] cArr, int i11, int i12, int i13) {
            return 0;
        }
    }

    /* JADX INFO: compiled from: StrMatcher.java */
    static final class d extends b {
        d() {
        }

        @Override // org.apache.commons.lang3.text.b
        public int d(char[] cArr, int i11, int i12, int i13) {
            return cArr[i11] <= ' ' ? 1 : 0;
        }
    }

    protected b() {
    }

    public static b a() {
        return f84779a;
    }

    public static b b() {
        return f84785g;
    }

    public static b e() {
        return f84787i;
    }

    public static b f() {
        return f84782d;
    }

    public static b g() {
        return f84780b;
    }

    public static b h() {
        return f84783e;
    }

    public int c(char[] cArr, int i11) {
        return d(cArr, i11, 0, cArr.length);
    }

    public abstract int d(char[] cArr, int i11, int i12, int i13);
}
