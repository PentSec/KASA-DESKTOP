package s0;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: StateVerifier.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: compiled from: StateVerifier.java */
    private static class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile boolean f88526a;

        b() {
            super();
        }

        @Override // s0.c
        public void b(boolean z11) {
            this.f88526a = z11;
        }

        @Override // s0.c
        public void c() {
            if (this.f88526a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    @NonNull
    public static c a() {
        return new b();
    }

    abstract void b(boolean z11);

    public abstract void c();

    private c() {
    }
}
