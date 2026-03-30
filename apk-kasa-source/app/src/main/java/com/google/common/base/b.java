package com.google.common.base;

/* JADX INFO: compiled from: CharMatcher.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements m<Character> {

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class a extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final a f7123b = new a();

        a() {
            super("CharMatcher.ascii()");
        }

        @Override // com.google.common.base.b
        public boolean g(char c11) {
            return c11 <= 127;
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CharMatcher.java */
    static abstract class AbstractC0147b extends b {
        AbstractC0147b() {
        }

        @Override // com.google.common.base.m
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character character) {
            return super.b(character);
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class c extends AbstractC0147b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f7124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char f7125b;

        c(char startInclusive, char endInclusive) {
            l.d(endInclusive >= startInclusive);
            this.f7124a = startInclusive;
            this.f7125b = endInclusive;
        }

        @Override // com.google.common.base.b
        public boolean g(char c11) {
            return this.f7124a <= c11 && c11 <= this.f7125b;
        }

        public String toString() {
            return "CharMatcher.inRange('" + b.j(this.f7124a) + "', '" + b.j(this.f7125b) + "')";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class d extends AbstractC0147b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f7126a;

        d(char match) {
            this.f7126a = match;
        }

        @Override // com.google.common.base.b
        public boolean g(char c11) {
            return c11 == this.f7126a;
        }

        public String toString() {
            return "CharMatcher.is('" + b.j(this.f7126a) + "')";
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    static abstract class e extends AbstractC0147b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f7127a;

        e(String description) {
            this.f7127a = (String) l.r(description);
        }

        public final String toString() {
            return this.f7127a;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class f extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final f f7128b = new f();

        private f() {
            super("CharMatcher.none()");
        }

        @Override // com.google.common.base.b
        public int e(CharSequence sequence, int start) {
            l.t(start, sequence.length());
            return -1;
        }

        @Override // com.google.common.base.b
        public boolean g(char c11) {
            return false;
        }

        @Override // com.google.common.base.b
        public boolean h(CharSequence sequence) {
            return sequence.length() == 0;
        }
    }

    protected b() {
    }

    public static b c() {
        return a.f7123b;
    }

    public static b d(final char startInclusive, final char endInclusive) {
        return new c(startInclusive, endInclusive);
    }

    public static b f(final char match) {
        return new d(match);
    }

    public static b i() {
        return f.f7128b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String j(char c11) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i11 = 0; i11 < 4; i11++) {
            cArr[5 - i11] = "0123456789ABCDEF".charAt(c11 & 15);
            c11 = (char) (c11 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Deprecated
    public boolean b(Character character) {
        return g(character.charValue());
    }

    public int e(CharSequence sequence, int start) {
        int length = sequence.length();
        l.t(start, length);
        while (start < length) {
            if (g(sequence.charAt(start))) {
                return start;
            }
            start++;
        }
        return -1;
    }

    public abstract boolean g(char c11);

    public boolean h(CharSequence sequence) {
        for (int length = sequence.length() - 1; length >= 0; length--) {
            if (!g(sequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }
}
