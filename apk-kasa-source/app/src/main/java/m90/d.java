package m90;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;

/* JADX INFO: compiled from: Notification.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @z3.c("type")
    private String f82626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z3.c(HitTask.PushType.MESSAGE)
    private String f82627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @z3.c("error_code")
    private int f82628c;

    public d(String type, String message) {
        this.f82626a = type;
        this.f82627b = message;
    }

    public void a(int errorCode) {
        this.f82628c = errorCode;
    }
}
