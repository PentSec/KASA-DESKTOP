package e2;

import androidx.annotation.WorkerThread;

/* JADX INFO: compiled from: SynchronizationGuard.java */
/* JADX INFO: loaded from: classes.dex */
@WorkerThread
public interface a {

    /* JADX INFO: renamed from: e2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SynchronizationGuard.java */
    public interface InterfaceC0460a<T> {
        T execute();
    }

    <T> T a(InterfaceC0460a<T> interfaceC0460a);
}
