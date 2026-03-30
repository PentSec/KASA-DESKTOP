package t20;

import java.util.concurrent.TimeUnit;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: DecelerateRetryHandler.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements df0.l<q<? extends Throwable>, t<?>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f89861c = {5, 10, 30, 60};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f89862d = {30, 60, 60, 60, 60};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f89863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f89864b;

    public b() {
        this.f89863a = -1;
        this.f89864b = f89861c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ q c(Throwable th2) throws Exception {
        int i11 = this.f89863a + 1;
        this.f89863a = i11;
        if (i11 >= this.f89864b.length) {
            return q.L(th2);
        }
        qb0.a.d("FirmwareUpdate", "CameraFirmware: DecelerateRetryHandler index = " + this.f89863a);
        return q.f1(this.f89864b[this.f89863a], TimeUnit.SECONDS);
    }

    @Override // df0.l
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t<?> apply(q<? extends Throwable> qVar) throws Exception {
        return qVar.P(new df0.l() { // from class: t20.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f89860a.c((Throwable) obj);
            }
        });
    }

    public b(int[] iArr) {
        this.f89863a = -1;
        if (iArr != null && iArr.length > 0) {
            this.f89864b = iArr;
        } else {
            this.f89864b = f89861c;
        }
    }
}
