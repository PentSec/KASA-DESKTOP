package com.google.common.collect;

import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import java.util.Comparator;

/* JADX INFO: compiled from: ComparisonChain.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o f7831a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final o f7832b = new b(-1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final o f7833c = new b(1);

    /* JADX INFO: compiled from: ComparisonChain.java */
    class a extends o {
        a() {
            super(null);
        }

        @Override // com.google.common.collect.o
        public o d(int left, int right) {
            return l(Ints.d(left, right));
        }

        @Override // com.google.common.collect.o
        public o e(long left, long right) {
            return l(Longs.c(left, right));
        }

        @Override // com.google.common.collect.o
        public o f(Comparable<?> left, Comparable<?> right) {
            return l(left.compareTo(right));
        }

        @Override // com.google.common.collect.o
        public <T> o g(T left, T right, Comparator<T> comparator) {
            return l(comparator.compare(left, right));
        }

        @Override // com.google.common.collect.o
        public o h(boolean left, boolean right) {
            return l(com.google.common.primitives.a.a(left, right));
        }

        @Override // com.google.common.collect.o
        public o i(boolean left, boolean right) {
            return l(com.google.common.primitives.a.a(right, left));
        }

        @Override // com.google.common.collect.o
        public int j() {
            return 0;
        }

        o l(int result) {
            return result < 0 ? o.f7832b : result > 0 ? o.f7833c : o.f7831a;
        }
    }

    /* synthetic */ o(a aVar) {
        this();
    }

    public static o k() {
        return f7831a;
    }

    public abstract o d(int left, int right);

    public abstract o e(long left, long right);

    public abstract o f(Comparable<?> left, Comparable<?> right);

    public abstract <T> o g(T left, T right, Comparator<T> comparator);

    public abstract o h(boolean left, boolean right);

    public abstract o i(boolean left, boolean right);

    public abstract int j();

    private o() {
    }

    /* JADX INFO: compiled from: ComparisonChain.java */
    private static final class b extends o {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f7834d;

        b(int result) {
            super(null);
            this.f7834d = result;
        }

        @Override // com.google.common.collect.o
        public int j() {
            return this.f7834d;
        }

        @Override // com.google.common.collect.o
        public o d(int left, int right) {
            return this;
        }

        @Override // com.google.common.collect.o
        public o e(long left, long right) {
            return this;
        }

        @Override // com.google.common.collect.o
        public o f(Comparable<?> left, Comparable<?> right) {
            return this;
        }

        @Override // com.google.common.collect.o
        public o h(boolean left, boolean right) {
            return this;
        }

        @Override // com.google.common.collect.o
        public o i(boolean left, boolean right) {
            return this;
        }

        @Override // com.google.common.collect.o
        public <T> o g(T left, T right, Comparator<T> comparator) {
            return this;
        }
    }
}
