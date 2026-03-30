package po;

import com.google.firebase.analytics.FirebaseAnalytics;
import z3.c;

/* JADX INFO: compiled from: EventDeviceInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c("type")
    private String f86741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @c("model")
    private String f86742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @c("device_id")
    private String f86743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @c("fw_ver")
    private String f86744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @c("hw_ver")
    private String f86745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @c(FirebaseAnalytics.Param.LOCATION)
    private String f86746f;

    public b(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f86741a = str;
        this.f86742b = str2;
        this.f86743c = str3;
        this.f86744d = str4;
        this.f86745e = str5;
        this.f86746f = str6;
    }
}
