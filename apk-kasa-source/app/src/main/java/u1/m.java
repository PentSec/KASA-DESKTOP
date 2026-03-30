package u1;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SafeLoggingExecutor.java */
/* JADX INFO: loaded from: classes.dex */
class m implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f90381a;

    /* JADX INFO: compiled from: SafeLoggingExecutor.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f90382a;

        a(Runnable runnable) {
            this.f90382a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f90382a.run();
            } catch (Exception e11) {
                z1.a.c("Executor", "Background execution failure.", e11);
            }
        }
    }

    m(Executor executor) {
        this.f90381a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f90381a.execute(new a(runnable));
    }
}
