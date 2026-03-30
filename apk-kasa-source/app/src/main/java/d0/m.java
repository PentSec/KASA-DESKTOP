package d0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Queue;

/* JADX INFO: compiled from: ModelCache.java */
/* JADX INFO: loaded from: classes.dex */
public class m<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0.f<b<A>, B> f74150a;

    /* JADX INFO: compiled from: ModelCache.java */
    class a extends r0.f<b<A>, B> {
        a(long j11) {
            super(j11);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // r0.f
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void j(@NonNull b<A> bVar, @Nullable B b11) {
            bVar.c();
        }
    }

    /* JADX INFO: compiled from: ModelCache.java */
    @VisibleForTesting
    static final class b<A> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Queue<b<?>> f74152d = r0.j.f(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f74153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f74154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private A f74155c;

        private b() {
        }

        static <A> b<A> a(A a11, int i11, int i12) {
            b<A> bVar;
            Queue<b<?>> queue = f74152d;
            synchronized (queue) {
                bVar = (b) queue.poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.b(a11, i11, i12);
            return bVar;
        }

        private void b(A a11, int i11, int i12) {
            this.f74155c = a11;
            this.f74154b = i11;
            this.f74153a = i12;
        }

        public void c() {
            Queue<b<?>> queue = f74152d;
            synchronized (queue) {
                queue.offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f74154b == bVar.f74154b && this.f74153a == bVar.f74153a && this.f74155c.equals(bVar.f74155c);
        }

        public int hashCode() {
            return (((this.f74153a * 31) + this.f74154b) * 31) + this.f74155c.hashCode();
        }
    }

    public m(long j11) {
        this.f74150a = new a(j11);
    }

    @Nullable
    public B a(A a11, int i11, int i12) {
        b<A> bVarA = b.a(a11, i11, i12);
        B bG = this.f74150a.g(bVarA);
        bVarA.c();
        return bG;
    }

    public void b(A a11, int i11, int i12, B b11) {
        this.f74150a.k(b.a(a11, i11, i12), b11);
    }
}
