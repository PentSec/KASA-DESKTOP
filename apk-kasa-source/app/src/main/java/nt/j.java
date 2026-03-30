package nt;

import com.tplink.iot.cloud.bean.smart.common.SmartInfo;

/* JADX INFO: compiled from: HomeShortcutAdapterBean.java */
/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f83636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SmartInfo f83637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f83638c;

    public j() {
    }

    public int a() {
        return this.f83636a;
    }

    public SmartInfo b() {
        return this.f83637b;
    }

    public boolean c() {
        return this.f83638c;
    }

    public void d(boolean z11) {
        this.f83638c = z11;
    }

    public void e(int i11) {
        this.f83636a = i11;
    }

    public void f(SmartInfo smartInfo) {
        this.f83637b = smartInfo;
    }

    public j(int i11, SmartInfo smartInfo, boolean z11) {
        this.f83636a = i11;
        this.f83637b = smartInfo;
        this.f83638c = z11;
    }
}
