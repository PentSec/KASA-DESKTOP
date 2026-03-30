package d2;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.Closeable;

/* JADX INFO: compiled from: EventStore.java */
/* JADX INFO: loaded from: classes.dex */
@WorkerThread
public interface d extends Closeable {
    void B(Iterable<k> iterable);

    Iterable<u1.o> F();

    void O(Iterable<k> iterable);

    void S(u1.o oVar, long j11);

    @Nullable
    k Y(u1.o oVar, u1.i iVar);

    int cleanUp();

    boolean f(u1.o oVar);

    Iterable<k> h(u1.o oVar);

    long v(u1.o oVar);
}
