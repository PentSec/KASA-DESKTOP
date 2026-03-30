package fh0;

import io.netty.util.internal.StringUtil;
import java.util.Arrays;

/* JADX INFO: compiled from: StrMatcher.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f76025a = new a(StringUtil.COMMA);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f76026b = new a('\t');

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f76027c = new a(' ');

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f76028d = new b(" \t\n\r\f".toCharArray());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f76029e = new d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final c f76030f = new a('\'');

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final c f76031g = new a(StringUtil.DOUBLE_QUOTE);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c f76032h = new b("'\"".toCharArray());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final c f76033i = new C0487c();

    /* JADX INFO: compiled from: StrMatcher.java */
    static final class a extends c {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final char f76034j;

        a(char c11) {
            this.f76034j = c11;
        }

        @Override // fh0.c
        public int b(char[] cArr, int i11, int i12, int i13) {
            return this.f76034j == cArr[i11] ? 1 : 0;
        }
    }

    /* JADX INFO: compiled from: StrMatcher.java */
    static final class b extends c {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final char[] f76035j;

        b(char[] cArr) {
            char[] cArr2 = (char[]) cArr.clone();
            this.f76035j = cArr2;
            Arrays.sort(cArr2);
        }

        @Override // fh0.c
        public int b(char[] cArr, int i11, int i12, int i13) {
            return Arrays.binarySearch(this.f76035j, cArr[i11]) >= 0 ? 1 : 0;
        }
    }

    /* JADX INFO: renamed from: fh0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: StrMatcher.java */
    static final class C0487c extends c {
        C0487c() {
        }

        @Override // fh0.c
        public int b(char[] cArr, int i11, int i12, int i13) {
            return 0;
        }
    }

    /* JADX INFO: compiled from: StrMatcher.java */
    static final class d extends c {
        d() {
        }

        @Override // fh0.c
        public int b(char[] cArr, int i11, int i12, int i13) {
            return cArr[i11] <= ' ' ? 1 : 0;
        }
    }

    protected c() {
    }

    public static c c() {
        return f76028d;
    }

    public int a(char[] cArr, int i11) {
        return b(cArr, i11, 0, cArr.length);
    }

    public abstract int b(char[] cArr, int i11, int i12, int i13);
}
