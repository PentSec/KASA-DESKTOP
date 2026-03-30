package b40;

import df0.g;
import i40.i;
import java.util.concurrent.TimeUnit;
import ze0.q;

/* JADX INFO: compiled from: RxTimerImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private io.reactivex.disposables.b f1007a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f1008b;

    public e(long j11, long j12) {
        this.f1008b = j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(Long l11) throws Exception {
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(Throwable th2) throws Exception {
        i.b(th2.getMessage());
    }

    public void h() {
        io.reactivex.disposables.b bVar = this.f1007a;
        if (bVar == null || bVar.isDisposed()) {
            return;
        }
        this.f1007a.dispose();
        this.f1007a = null;
    }

    public void k() {
        throw null;
    }

    public void l() {
        io.reactivex.disposables.b bVar = this.f1007a;
        if (bVar != null && !bVar.isDisposed()) {
            this.f1007a.dispose();
        }
        this.f1007a = q.f1(this.f1008b, TimeUnit.MILLISECONDS).G(new g() { // from class: b40.c
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1006a.i((Long) obj);
            }
        }).u0().E(new g() { // from class: b40.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                e.j((Throwable) obj);
            }
        }).L0();
    }
}
