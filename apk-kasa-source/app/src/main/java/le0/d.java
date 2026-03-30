package le0;

import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import javax.net.SocketFactory;

/* JADX INFO: compiled from: TMPSSH2ClientParams.java */
/* JADX INFO: loaded from: classes4.dex */
public class d extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f81838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f81839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f81840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SocketFactory f81841i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f81842j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f81843k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f81844l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f81845m;

    @Override // le0.c
    public ne0.b f() {
        return ac0.b.d(this.f81838f) ? new ne0.b(FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL) : ac0.b.d(this.f81842j) ? new ne0.b(FirmwareDownloadState.UPGRADE_STATE_CHECK_FAIL) : ac0.b.d(this.f81843k) ? new ne0.b(FirmwareDownloadState.UPGRADE_STATE_TRANSFER_FAIL) : new ne0.b();
    }

    public String l() {
        return this.f81843k;
    }

    public SocketFactory m() {
        return this.f81841i;
    }

    public int n() {
        return this.f81840h;
    }

    public String o() {
        return this.f81838f;
    }

    public int p() {
        return this.f81839g;
    }

    public String q() {
        return this.f81844l;
    }

    public int r() {
        return this.f81845m;
    }

    public String s() {
        return this.f81842j;
    }
}
