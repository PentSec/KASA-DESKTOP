package com.google.common.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Splitter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.base.b f7148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f7150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7151d;

    /* JADX INFO: compiled from: Splitter.java */
    class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.base.b f7152a;

        /* JADX INFO: renamed from: com.google.common.base.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Splitter.java */
        class C0149a extends b {
            C0149a(n splitter, CharSequence toSplit) {
                super(splitter, toSplit);
            }

            @Override // com.google.common.base.n.b
            int e(int separatorPosition) {
                return separatorPosition + 1;
            }

            @Override // com.google.common.base.n.b
            int f(int start) {
                return a.this.f7152a.e(this.f7154c, start);
            }
        }

        a(final com.google.common.base.b val$separatorMatcher) {
            this.f7152a = val$separatorMatcher;
        }

        @Override // com.google.common.base.n.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(n splitter, final CharSequence toSplit) {
            return new C0149a(splitter, toSplit);
        }
    }

    /* JADX INFO: compiled from: Splitter.java */
    private static abstract class b extends AbstractIterator<String> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final CharSequence f7154c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final com.google.common.base.b f7155d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f7156e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f7157f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f7158g;

        protected b(n splitter, CharSequence toSplit) {
            this.f7155d = splitter.f7148a;
            this.f7156e = splitter.f7149b;
            this.f7158g = splitter.f7151d;
            this.f7154c = toSplit;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.AbstractIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String a() {
            int iF;
            int i11 = this.f7157f;
            while (true) {
                int i12 = this.f7157f;
                if (i12 == -1) {
                    return b();
                }
                iF = f(i12);
                if (iF == -1) {
                    iF = this.f7154c.length();
                    this.f7157f = -1;
                } else {
                    this.f7157f = e(iF);
                }
                int i13 = this.f7157f;
                if (i13 == i11) {
                    int i14 = i13 + 1;
                    this.f7157f = i14;
                    if (i14 > this.f7154c.length()) {
                        this.f7157f = -1;
                    }
                } else {
                    while (i11 < iF && this.f7155d.g(this.f7154c.charAt(i11))) {
                        i11++;
                    }
                    while (iF > i11 && this.f7155d.g(this.f7154c.charAt(iF - 1))) {
                        iF--;
                    }
                    if (!this.f7156e || i11 != iF) {
                        break;
                    }
                    i11 = this.f7157f;
                }
            }
            int i15 = this.f7158g;
            if (i15 == 1) {
                iF = this.f7154c.length();
                this.f7157f = -1;
                while (iF > i11 && this.f7155d.g(this.f7154c.charAt(iF - 1))) {
                    iF--;
                }
            } else {
                this.f7158g = i15 - 1;
            }
            return this.f7154c.subSequence(i11, iF).toString();
        }

        abstract int e(int separatorPosition);

        abstract int f(int start);
    }

    /* JADX INFO: compiled from: Splitter.java */
    private interface c {
        Iterator<String> a(n splitter, CharSequence toSplit);
    }

    private n(c strategy) {
        this(strategy, false, com.google.common.base.b.i(), Integer.MAX_VALUE);
    }

    public static n d(char separator) {
        return e(com.google.common.base.b.f(separator));
    }

    public static n e(final com.google.common.base.b separatorMatcher) {
        l.r(separatorMatcher);
        return new n(new a(separatorMatcher));
    }

    private Iterator<String> g(CharSequence sequence) {
        return this.f7150c.a(this, sequence);
    }

    public List<String> f(CharSequence sequence) {
        l.r(sequence);
        Iterator<String> itG = g(sequence);
        ArrayList arrayList = new ArrayList();
        while (itG.hasNext()) {
            arrayList.add(itG.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    private n(c strategy, boolean omitEmptyStrings, com.google.common.base.b trimmer, int limit) {
        this.f7150c = strategy;
        this.f7149b = omitEmptyStrings;
        this.f7148a = trimmer;
        this.f7151d = limit;
    }
}
