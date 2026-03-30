package l70;

import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserInfo;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Event;
import java.text.SimpleDateFormat;

/* JADX INFO: compiled from: IAMEventLog.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static f f81743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final SimpleDateFormat f81744g = new SimpleDateFormat("yyyy-MM-dd");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final SimpleDateFormat f81745h = new SimpleDateFormat("HH");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j70.h f81746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f81747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f81748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j70.f f81749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f81750e;

    private f() {
    }

    private Event a(String str, String str2) {
        Event event = new Event();
        event.setAccountId(this.f81747b);
        event.setAppType(this.f81748c);
        event.setMaterialId(str2);
        event.setOs(AppPlatform.ANDROID);
        event.setTaskId(str);
        event.setUnixTimestampUtc(System.currentTimeMillis());
        return event;
    }

    private Event b(String str, String str2, String str3, String str4) {
        Event event = new Event();
        event.setAccountId(this.f81747b);
        event.setAppType(this.f81748c);
        event.setOs(AppPlatform.ANDROID);
        event.setType(str4);
        event.setTaskId(str);
        event.setUnixTimestampUtc(System.currentTimeMillis());
        return event;
    }

    private Event c(String str, String str2, String str3, String str4, String str5) {
        Event event = new Event();
        event.setAccountId(this.f81747b);
        event.setAppType(this.f81748c);
        event.setOs(AppPlatform.ANDROID);
        event.setType(str5);
        event.setTaskId(str);
        event.setUnixTimestampUtc(System.currentTimeMillis());
        event.setMaterialId(str2);
        return event;
    }

    public static f f() {
        if (f81743f == null) {
            synchronized (f.class) {
                if (f81743f == null) {
                    f81743f = new f();
                }
            }
        }
        return f81743f;
    }

    public void d() {
        this.f81747b = null;
    }

    public int e() {
        return this.f81750e;
    }

    public void g(String str, String str2) {
        this.f81749d.f(b(str, "", "", str2));
    }

    public void h(String str, String str2, String str3) {
        this.f81749d.f(b(str, str2, str3, CanaryUserInfo.EventType.ACTION_CLICK));
    }

    public void i(String str, String str2, String str3, String str4) {
        this.f81749d.f(c(str, str2, str3, str4, CanaryUserInfo.EventType.ACTION_CLICK));
    }

    public void j(String str, String str2) {
        this.f81749d.i(a(str, str2), this.f81750e);
    }

    public void k(String str, String str2, String str3) {
        this.f81749d.f(b(str, str2, str3, CanaryUserInfo.EventType.ACTION_SHOW));
    }

    public void l(String str) {
        this.f81747b = str;
    }

    public void m(String str) {
        this.f81748c = str;
    }

    public void n(j70.f fVar) {
        this.f81749d = fVar;
    }

    public void o(j70.h hVar) {
        this.f81746a = hVar;
    }
}
