package i80;

import com.tplink.libbasenetwork.base.TPBaseDeviceContext;

/* JADX INFO: compiled from: TDPConnectResultV2.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f77894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPBaseDeviceContext f77895b;

    public b() {
        this.f77894a = -1;
    }

    public String a() {
        TPBaseDeviceContext tPBaseDeviceContext = this.f77895b;
        if (tPBaseDeviceContext == null) {
            return null;
        }
        return tPBaseDeviceContext.getDeviceIdMD5();
    }

    public int b() {
        return this.f77894a;
    }

    public TPBaseDeviceContext c() {
        return this.f77895b;
    }

    public boolean d() {
        return this.f77894a == 0;
    }

    public b(int i11, TPBaseDeviceContext tPBaseDeviceContext) {
        this.f77894a = i11;
        this.f77895b = tPBaseDeviceContext;
    }

    public b(boolean z11, TPBaseDeviceContext tPBaseDeviceContext) {
        this.f77894a = -1;
        this.f77894a = z11 ? 0 : -1;
        this.f77895b = tPBaseDeviceContext;
    }
}
