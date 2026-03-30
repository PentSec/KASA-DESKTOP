package qp;

import androidx.annotation.Nullable;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;

/* JADX INFO: compiled from: DiscoveryDeviceBean.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f87253a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private TPDiscoverDevice f87254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private String f87255c;

    public c(@Nullable TPDiscoverDevice tPDiscoverDevice) {
        this.f87254b = tPDiscoverDevice;
    }

    @Nullable
    public TPDiscoverDevice a() {
        return this.f87254b;
    }

    @Nullable
    public String b() {
        return this.f87255c;
    }

    public int c() {
        return this.f87253a;
    }
}
