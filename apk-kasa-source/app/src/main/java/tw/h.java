package tw;

import android.graphics.Bitmap;
import com.tplink.iot.firebase.CloudMessageBean;

/* JADX INFO: compiled from: RingEventRecord.java */
/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CloudMessageBean f90239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f90240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f90241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f90242d;

    public CloudMessageBean a() {
        return this.f90239a;
    }

    public Bitmap b() {
        return this.f90240b;
    }

    public long c() {
        return this.f90242d;
    }

    public void d(long j11) {
        this.f90241c = j11;
    }

    public void e(CloudMessageBean cloudMessageBean) {
        this.f90239a = cloudMessageBean;
    }

    public void f(Bitmap bitmap) {
        this.f90240b = bitmap;
    }

    public void g(long j11) {
        this.f90242d = j11;
    }
}
