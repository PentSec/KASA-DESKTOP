package ve0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import de.greenrobot.event.EventBusException;

/* JADX INFO: compiled from: HandlerPoster.java */
/* JADX INFO: loaded from: classes7.dex */
final class e extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f91441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f91442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f91443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f91444d;

    e(c cVar, Looper looper, int i11) {
        super(looper);
        this.f91443c = cVar;
        this.f91442b = i11;
        this.f91441a = new h();
    }

    void a(l lVar, Object obj) {
        g gVarA = g.a(lVar, obj);
        synchronized (this) {
            this.f91441a.a(gVarA);
            if (!this.f91444d) {
                this.f91444d = true;
                if (!sendMessage(obtainMessage())) {
                    throw new EventBusException("Could not send handler message");
                }
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                g gVarB = this.f91441a.b();
                if (gVarB == null) {
                    synchronized (this) {
                        gVarB = this.f91441a.b();
                        if (gVarB == null) {
                            return;
                        }
                    }
                }
                this.f91443c.e(gVarB);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f91442b);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.f91444d = true;
        } finally {
            this.f91444d = false;
        }
    }
}
