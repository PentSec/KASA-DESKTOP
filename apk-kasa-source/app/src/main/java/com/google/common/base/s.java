package com.google.common.base;

/* JADX INFO: compiled from: Ticker.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s f7167a = new a();

    /* JADX INFO: compiled from: Ticker.java */
    class a extends s {
        a() {
        }

        @Override // com.google.common.base.s
        public long a() {
            return System.nanoTime();
        }
    }

    protected s() {
    }

    public static s b() {
        return f7167a;
    }

    public abstract long a();
}
