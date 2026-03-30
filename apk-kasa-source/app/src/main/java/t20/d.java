package t20;

import com.tplink.libtapocameranetwork.common.CameraErrorCode;
import com.tplink.libtapocameranetwork.net.CameraException;
import java.util.concurrent.TimeUnit;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: RetryWithDelay.java */
/* JADX INFO: loaded from: classes6.dex */
public class d implements df0.l<q<? extends Throwable>, t<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f89866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f89867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f89868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f89869d;

    public d(int i11, int i12) {
        this.f89866a = i11;
        this.f89867b = i12;
        this.f89869d = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ q c(Throwable th2) throws Exception {
        if (this.f89869d && (th2 instanceof CameraException)) {
            if (CameraErrorCode.SESSION_EXPIRED.isEqual(((CameraException) th2).getErrorCode())) {
                return q.L(th2);
            }
        }
        int i11 = this.f89868c + 1;
        this.f89868c = i11;
        if (i11 > this.f89866a) {
            return q.L(th2);
        }
        qb0.a.d("RetryWithDelay", "get error, it will try after " + this.f89867b + " millisecond, retry count " + this.f89868c);
        return q.f1(this.f89867b, TimeUnit.MILLISECONDS);
    }

    @Override // df0.l
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q<?> apply(q<? extends Throwable> qVar) throws Exception {
        return qVar.P(new df0.l() { // from class: t20.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f89865a.c((Throwable) obj);
            }
        });
    }

    public d(int i11, int i12, boolean z11) {
        this.f89866a = i11;
        this.f89867b = i12;
        this.f89869d = z11;
    }
}
