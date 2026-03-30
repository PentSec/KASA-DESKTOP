package l7;

import androidx.annotation.NonNull;
import com.tplink.cloud.define.CloudException;
import java.util.concurrent.atomic.AtomicBoolean;
import o7.b;
import r7.h;
import r7.r;
import retrofit2.w;

/* JADX INFO: compiled from: CloudClient.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends b implements h.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q7.a f81732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f81733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f81734f;

    public a(@NonNull q7.a aVar) {
        super(aVar.j(), new r(aVar));
        this.f81733e = false;
        this.f81734f = new AtomicBoolean(false);
        ((r) this.f83953c).e(this);
        this.f81732d = aVar;
    }

    @Override // r7.h.b
    public void W() {
        if (this.f81733e) {
            return;
        }
        this.f81733e = true;
    }

    @Override // o7.b, o7.c.a
    public w create() {
        return super.create();
    }

    @Override // r7.h.b
    public void m(Throwable th2) {
        boolean zIsCloudStatusException = CloudException.isCloudStatusException(th2);
        if (this.f81734f.getAndSet(zIsCloudStatusException) && zIsCloudStatusException) {
            this.f81733e = false;
        } else {
            if (this.f81733e || zIsCloudStatusException) {
                return;
            }
            this.f81733e = true;
        }
    }

    public boolean x1() {
        return this.f81733e;
    }

    public void y1(String str) {
        this.f81732d.C(str);
    }
}
