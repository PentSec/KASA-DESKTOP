package le0;

import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;

/* JADX INFO: compiled from: TMPATAClientParams.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f81825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f81826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private n7.b f81827h;

    @Override // le0.c
    public ne0.b f() {
        return ac0.b.d(this.f81825f) ? new ne0.b(FirmwareDownloadState.UPGRADE_STATE_LOW_BATTERY) : ac0.b.d(this.f81826g) ? new ne0.b(-1005) : new ne0.b();
    }

    public n7.b l() {
        return this.f81827h;
    }

    public String m() {
        return this.f81825f;
    }

    public String n() {
        return this.f81826g;
    }
}
