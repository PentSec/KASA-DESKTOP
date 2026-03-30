package za;

import androidx.annotation.WorkerThread;
import com.tplink.hellotp.util.r;
import com.tplinkra.camera.network.MediaStreamResponse;

/* JADX INFO: compiled from: LiveStreamBackOffReconnector.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f93748c = "g";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long[] f93749d = {0, 3, 6, 12};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f93750a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f93751b;

    /* JADX INFO: compiled from: LiveStreamBackOffReconnector.java */
    public interface a {
        boolean a();

        void b();

        void c(MediaStreamResponse mediaStreamResponse);
    }

    public g(a aVar) {
        this.f93751b = aVar;
    }

    void a() {
        this.f93750a = 0;
    }

    @WorkerThread
    public void b(MediaStreamResponse mediaStreamResponse) {
        a aVar = this.f93751b;
        if (aVar == null) {
            return;
        }
        try {
            int i11 = this.f93750a;
            if (i11 >= 20) {
                aVar.b();
                return;
            }
            long j11 = f93749d[i11 % 4] * 1000;
            r.a(f93748c, "Wait for " + j11 + " mill seconds");
            if (j11 != 0 || this.f93750a == 0 || this.f93751b.a()) {
                if (j11 > 0) {
                    Thread.sleep(j11);
                }
                this.f93751b.c(mediaStreamResponse);
                this.f93750a++;
            }
        } catch (InterruptedException e11) {
            r.c(f93748c, "Wait failed ", e11);
        }
    }
}
