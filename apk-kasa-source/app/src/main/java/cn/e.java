package cn;

import com.tplink.hellotp.shared.ConnectionStatusEnum;

/* JADX INFO: compiled from: ConnectionStatusEvent.java */
/* JADX INFO: loaded from: classes3.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConnectionStatusEnum f2087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2089c;

    @Deprecated
    public e(ConnectionStatusEnum connectionStatusEnum) {
        this.f2087a = connectionStatusEnum;
    }

    public String a() {
        return this.f2089c;
    }

    public String b() {
        return this.f2088b;
    }

    public void c(String str) {
        this.f2088b = str;
    }

    public e(ConnectionStatusEnum connectionStatusEnum, String str) {
        this.f2087a = connectionStatusEnum;
        this.f2089c = str;
    }
}
