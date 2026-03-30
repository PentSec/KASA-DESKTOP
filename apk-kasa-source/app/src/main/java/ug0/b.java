package ug0;

import androidx.databinding.library.baseAdapters.BR;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import net.minidev.json.parser.ParseException;
import wg0.e;
import wg0.f;

/* JADX INFO: compiled from: JSONParserBase.java */
/* JADX INFO: loaded from: classes8.dex */
abstract class b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected static boolean[] f90789r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected static boolean[] f90790s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected static boolean[] f90791t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected static boolean[] f90792u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected static boolean[] f90793v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected char f90794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e f90795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f90796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final a f90797d = new a(15);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Object f90798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String f90799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f90800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final boolean f90801h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final boolean f90802i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final boolean f90803j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final boolean f90804k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected final boolean f90805l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final boolean f90806m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected final boolean f90807n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final boolean f90808o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final boolean f90809p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final boolean f90810q;

    /* JADX INFO: compiled from: JSONParserBase.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        char[] f90811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f90812b = -1;

        public a(int i11) {
            this.f90811a = new char[i11];
        }

        public void a(char c11) {
            int i11 = this.f90812b + 1;
            this.f90812b = i11;
            char[] cArr = this.f90811a;
            if (cArr.length <= i11) {
                char[] cArr2 = new char[(cArr.length * 2) + 1];
                System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                this.f90811a = cArr2;
            }
            this.f90811a[this.f90812b] = c11;
        }

        public void b() {
            this.f90812b = -1;
        }

        public String toString() {
            return new String(this.f90811a, 0, this.f90812b + 1);
        }
    }

    static {
        boolean[] zArr = new boolean[BR.liveTagLiveData];
        f90789r = zArr;
        boolean[] zArr2 = new boolean[BR.liveTagLiveData];
        f90790s = zArr2;
        boolean[] zArr3 = new boolean[BR.liveTagLiveData];
        f90791t = zArr3;
        boolean[] zArr4 = new boolean[BR.liveTagLiveData];
        f90792u = zArr4;
        boolean[] zArr5 = new boolean[BR.liveTagLiveData];
        f90793v = zArr5;
        zArr3[26] = true;
        zArr3[58] = true;
        zArr4[26] = true;
        zArr4[125] = true;
        zArr4[44] = true;
        zArr2[26] = true;
        zArr2[93] = true;
        zArr2[44] = true;
        zArr5[26] = true;
        zArr[58] = true;
        zArr[44] = true;
        zArr[26] = true;
        zArr[125] = true;
        zArr[93] = true;
    }

    public b(int i11) {
        this.f90802i = (i11 & 4) > 0;
        this.f90803j = (i11 & 2) > 0;
        this.f90804k = (i11 & 1) > 0;
        this.f90808o = (i11 & 8) > 0;
        this.f90810q = (i11 & 16) > 0;
        this.f90801h = (i11 & 32) > 0;
        this.f90805l = (i11 & 64) > 0;
        this.f90809p = (i11 & 128) > 0;
        this.f90806m = (i11 & 768) != 768;
        this.f90807n = (i11 & 512) == 0;
    }

    public void a() throws ParseException {
        if (this.f90808o) {
            return;
        }
        int length = this.f90799f.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = this.f90799f.charAt(i11);
            if (cCharAt >= 0) {
                if (cCharAt <= 31) {
                    throw new ParseException(this.f90800g + i11, 0, Character.valueOf(cCharAt));
                }
                if (cCharAt == 127) {
                    throw new ParseException(this.f90800g + i11, 0, Character.valueOf(cCharAt));
                }
            }
        }
    }

    public void b() throws ParseException {
        int length = this.f90799f.length();
        if (length == 1) {
            return;
        }
        if (length == 2) {
            if (this.f90799f.equals("00")) {
                throw new ParseException(this.f90800g, 6, this.f90799f);
            }
            return;
        }
        char cCharAt = this.f90799f.charAt(0);
        char cCharAt2 = this.f90799f.charAt(1);
        if (cCharAt != '-') {
            if (cCharAt == '0' && cCharAt2 >= '0' && cCharAt2 <= '9') {
                throw new ParseException(this.f90800g, 6, this.f90799f);
            }
            return;
        }
        char cCharAt3 = this.f90799f.charAt(2);
        if (cCharAt2 == '0' && cCharAt3 >= '0' && cCharAt3 <= '9') {
            throw new ParseException(this.f90800g, 6, this.f90799f);
        }
    }

    protected Number c() throws ParseException {
        if (!this.f90801h) {
            b();
        }
        return !this.f90809p ? Float.valueOf(Float.parseFloat(this.f90799f)) : this.f90799f.length() > 18 ? new BigDecimal(this.f90799f) : Double.valueOf(Double.parseDouble(this.f90799f));
    }

    protected <T> T d(f<T> fVar) throws ParseException {
        this.f90800g = -1;
        try {
            f();
            T t11 = (T) h(fVar);
            if (this.f90806m) {
                if (!this.f90807n) {
                    t();
                }
                if (this.f90794a != 26) {
                    throw new ParseException(this.f90800g - 1, 1, Character.valueOf(this.f90794a));
                }
            }
            this.f90799f = null;
            this.f90798e = null;
            return t11;
        } catch (IOException e11) {
            throw new ParseException(this.f90800g, e11);
        }
    }

    protected Number e(String str) throws ParseException {
        int i11;
        int i12;
        boolean z11;
        int length = str.length();
        boolean z12 = false;
        if (str.charAt(0) == '-') {
            if (!this.f90801h && length >= 3 && str.charAt(1) == '0') {
                throw new ParseException(this.f90800g, 6, str);
            }
            i11 = 20;
            i12 = 1;
        } else {
            if (!this.f90801h && length >= 2 && str.charAt(0) == '0') {
                throw new ParseException(this.f90800g, 6, str);
            }
            i11 = 19;
            i12 = 0;
        }
        int i13 = i12;
        if (length < i11) {
            z11 = false;
        } else {
            if (length > i11) {
                return new BigInteger(str, 10);
            }
            length--;
            z11 = true;
        }
        long jCharAt = 0;
        while (i12 < length) {
            jCharAt = (jCharAt * 10) + ((long) ('0' - str.charAt(i12)));
            i12++;
        }
        if (z11) {
            if (jCharAt <= -922337203685477580L) {
                if (jCharAt >= -922337203685477580L) {
                    z12 = i13 != 0 ? true : true;
                }
            }
            if (z12) {
                return new BigInteger(str, 10);
            }
            jCharAt = (jCharAt * 10) + ((long) ('0' - str.charAt(i12)));
        }
        if (i13 != 0) {
            return (!this.f90810q || jCharAt < -2147483648L) ? Long.valueOf(jCharAt) : Integer.valueOf((int) jCharAt);
        }
        long j11 = -jCharAt;
        return (!this.f90810q || j11 > 2147483647L) ? Long.valueOf(j11) : Integer.valueOf((int) j11);
    }

    protected abstract void f() throws IOException;

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0043, code lost:
    
        if (r4 == ':') goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0047, code lost:
    
        if (r4 == ']') goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004b, code lost:
    
        if (r4 == '}') goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
    
        if (r1 == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005b, code lost:
    
        if (r7.f90805l == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006b, code lost:
    
        throw new net.minidev.json.parser.ParseException(r7.f90800g, 0, java.lang.Character.valueOf(r7.f90794a));
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006c, code lost:
    
        f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0073, code lost:
    
        return r8.b(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0081, code lost:
    
        throw new net.minidev.json.parser.ParseException(r7.f90800g, 0, java.lang.Character.valueOf(r7.f90794a));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected <T> T g(wg0.f<T> r8) throws net.minidev.json.parser.ParseException, java.io.IOException {
        /*
            r7 = this;
            java.lang.Object r0 = r8.c()
            char r1 = r7.f90794a
            r2 = 91
            if (r1 != r2) goto Lad
            r7.f()
            char r1 = r7.f90794a
            r2 = 44
            r3 = 0
            if (r1 != r2) goto L27
            boolean r1 = r7.f90805l
            if (r1 == 0) goto L19
            goto L27
        L19:
            net.minidev.json.parser.ParseException r8 = new net.minidev.json.parser.ParseException
            int r0 = r7.f90800g
            char r1 = r7.f90794a
            java.lang.Character r1 = java.lang.Character.valueOf(r1)
            r8.<init>(r0, r3, r1)
            throw r8
        L27:
            r1 = r3
        L28:
            char r4 = r7.f90794a
            r5 = 9
            if (r4 == r5) goto La8
            r5 = 10
            if (r4 == r5) goto La8
            r5 = 13
            if (r4 == r5) goto La8
            r5 = 26
            r6 = 1
            if (r4 == r5) goto L9c
            r5 = 32
            if (r4 == r5) goto La8
            if (r4 == r2) goto L82
            r5 = 58
            if (r4 == r5) goto L74
            r5 = 93
            if (r4 == r5) goto L57
            r1 = 125(0x7d, float:1.75E-43)
            if (r4 == r1) goto L74
            boolean[] r1 = ug0.b.f90790s
            java.lang.Object r1 = r7.i(r8, r1)
            r8.a(r0, r1)
            goto L27
        L57:
            if (r1 == 0) goto L6c
            boolean r1 = r7.f90805l
            if (r1 == 0) goto L5e
            goto L6c
        L5e:
            net.minidev.json.parser.ParseException r8 = new net.minidev.json.parser.ParseException
            int r0 = r7.f90800g
            char r1 = r7.f90794a
            java.lang.Character r1 = java.lang.Character.valueOf(r1)
            r8.<init>(r0, r3, r1)
            throw r8
        L6c:
            r7.f()
            java.lang.Object r8 = r8.b(r0)
            return r8
        L74:
            net.minidev.json.parser.ParseException r8 = new net.minidev.json.parser.ParseException
            int r0 = r7.f90800g
            char r1 = r7.f90794a
            java.lang.Character r1 = java.lang.Character.valueOf(r1)
            r8.<init>(r0, r3, r1)
            throw r8
        L82:
            if (r1 == 0) goto L97
            boolean r1 = r7.f90805l
            if (r1 == 0) goto L89
            goto L97
        L89:
            net.minidev.json.parser.ParseException r8 = new net.minidev.json.parser.ParseException
            int r0 = r7.f90800g
            char r1 = r7.f90794a
            java.lang.Character r1 = java.lang.Character.valueOf(r1)
            r8.<init>(r0, r3, r1)
            throw r8
        L97:
            r7.f()
            r1 = r6
            goto L28
        L9c:
            net.minidev.json.parser.ParseException r8 = new net.minidev.json.parser.ParseException
            int r0 = r7.f90800g
            int r0 = r0 - r6
            r1 = 3
            java.lang.String r2 = "EOF"
            r8.<init>(r0, r1, r2)
            throw r8
        La8:
            r7.f()
            goto L28
        Lad:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            java.lang.String r0 = "Internal Error"
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ug0.b.g(wg0.f):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ba, code lost:
    
        throw new net.minidev.json.parser.ParseException(r3.f90800g, 0, java.lang.Character.valueOf(r3.f90794a));
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00fd, code lost:
    
        r0 = l(ug0.b.f90793v);
        r3.f90798e = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0109, code lost:
    
        return r4.b(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected <T> T h(wg0.f<T> r4) throws net.minidev.json.parser.ParseException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ug0.b.h(wg0.f):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a0, code lost:
    
        throw new net.minidev.json.parser.ParseException(r2.f90800g, 0, java.lang.Character.valueOf(r2.f90794a));
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e3, code lost:
    
        return l(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.Object i(wg0.f<?> r3, boolean[] r4) throws net.minidev.json.parser.ParseException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ug0.b.i(wg0.f, boolean[]):java.lang.Object");
    }

    protected abstract void j(boolean[] zArr) throws IOException;

    protected abstract void k() throws ParseException, IOException;

    protected abstract Object l(boolean[] zArr) throws ParseException, IOException;

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e5, code lost:
    
        throw new net.minidev.json.parser.ParseException(r12.f90800g, 0, java.lang.Character.valueOf(r12.f90794a));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected <T> T m(wg0.f<T> r13) throws net.minidev.json.parser.ParseException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ug0.b.m(wg0.f):java.lang.Object");
    }

    abstract void n() throws IOException;

    protected abstract void o() throws ParseException, IOException;

    protected void p() throws ParseException, IOException {
        char c11 = this.f90794a;
        while (true) {
            f();
            char c12 = this.f90794a;
            if (c12 == '\"' || c12 == '\'') {
                if (c11 == c12) {
                    f();
                    this.f90799f = this.f90797d.toString();
                    return;
                }
                this.f90797d.a(c12);
            } else if (c12 != '\\') {
                if (c12 != 127) {
                    switch (c12) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case '\b':
                        case '\t':
                        case '\n':
                        case 11:
                        case '\f':
                        case '\r':
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                            break;
                        case 26:
                            throw new ParseException(this.f90800g - 1, 3, null);
                        default:
                            this.f90797d.a(c12);
                            continue;
                    }
                }
                if (!this.f90808o) {
                    throw new ParseException(this.f90800g, 0, Character.valueOf(this.f90794a));
                }
            } else {
                f();
                char c13 = this.f90794a;
                if (c13 == '\"') {
                    this.f90797d.a(StringUtil.DOUBLE_QUOTE);
                } else if (c13 == '\'') {
                    this.f90797d.a('\'');
                } else if (c13 == '/') {
                    this.f90797d.a('/');
                } else if (c13 == '\\') {
                    this.f90797d.a('\\');
                } else if (c13 == 'b') {
                    this.f90797d.a('\b');
                } else if (c13 == 'f') {
                    this.f90797d.a('\f');
                } else if (c13 == 'n') {
                    this.f90797d.a('\n');
                } else if (c13 == 'r') {
                    this.f90797d.a(StringUtil.CARRIAGE_RETURN);
                } else if (c13 == 'x') {
                    this.f90797d.a(q(2));
                } else if (c13 == 't') {
                    this.f90797d.a('\t');
                } else if (c13 == 'u') {
                    this.f90797d.a(q(4));
                }
            }
        }
    }

    protected char q(int i11) throws ParseException, IOException {
        int i12;
        int i13;
        int i14 = 0;
        for (int i15 = 0; i15 < i11; i15++) {
            int i16 = i14 * 16;
            f();
            char c11 = this.f90794a;
            if (c11 > '9' || c11 < '0') {
                if (c11 <= 'F' && c11 >= 'A') {
                    i12 = c11 - 'A';
                } else {
                    if (c11 < 'a' || c11 > 'f') {
                        if (c11 == 26) {
                            throw new ParseException(this.f90800g, 3, "EOF");
                        }
                        throw new ParseException(this.f90800g, 4, Character.valueOf(this.f90794a));
                    }
                    i12 = c11 - 'a';
                }
                i13 = i12 + 10;
            } else {
                i13 = c11 - '0';
            }
            i14 = i16 + i13;
        }
        return (char) i14;
    }

    protected void r() throws IOException {
        while (true) {
            char c11 = this.f90794a;
            if (c11 < '0' || c11 > '9') {
                return;
            } else {
                n();
            }
        }
    }

    protected void s(boolean[] zArr) throws IOException {
        while (true) {
            char c11 = this.f90794a;
            if (c11 == 26) {
                return;
            }
            if (c11 >= 0 && c11 < '~' && zArr[c11]) {
                return;
            } else {
                n();
            }
        }
    }

    protected void t() throws IOException {
        while (true) {
            char c11 = this.f90794a;
            if (c11 > ' ' || c11 == 26) {
                return;
            } else {
                n();
            }
        }
    }
}
