package i80;

import com.tplink.libtapoiotnetwork.ThingContext;

/* JADX INFO: compiled from: TDPConnectResult.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f77892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ThingContext f77893b;

    public a() {
        this.f77892a = -1;
    }

    public String a() {
        ThingContext thingContext = this.f77893b;
        if (thingContext == null) {
            return null;
        }
        return thingContext.getDeviceIdMD5();
    }

    public int b() {
        return this.f77892a;
    }

    public ThingContext c() {
        return this.f77893b;
    }

    public boolean d() {
        return this.f77892a == 0;
    }

    public a(int i11, ThingContext thingContext) {
        this.f77892a = i11;
        this.f77893b = thingContext;
    }

    public a(boolean z11, ThingContext thingContext) {
        this.f77892a = -1;
        this.f77892a = z11 ? 0 : -1;
        this.f77893b = thingContext;
    }
}
