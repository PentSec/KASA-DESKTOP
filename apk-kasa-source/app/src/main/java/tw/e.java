package tw;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.lzf.easyfloat.enums.ShowPattern;
import com.lzf.easyfloat.enums.SidePattern;
import com.tplink.iot.firebase.CloudMessageBean;
import com.tplink.iot.view.ipcamera.play.doorbell.DoorbellFloatActivity;
import com.tplink.iot.view.welcome.StartupActivity;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.l;
import com.tplink.libtapocameranetwork.model.NotificationEvent;
import com.tplink.libtapocameranetwork.model.RingNotificationStatus;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: FloatWindowManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class e implements l.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f90227g = "e";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicInteger f90228h = new AtomicInteger(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final e f90229i = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f90230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f90231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Runnable> f90232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<Runnable> f90233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<Runnable> f90234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Handler f90235f;

    private e() {
        h hVar = new h();
        this.f90230a = hVar;
        this.f90231b = new i(hVar);
        this.f90232c = new ArrayList();
        this.f90233d = new ArrayList();
        this.f90234e = new ArrayList();
        this.f90235f = new Handler(Looper.getMainLooper());
    }

    public static e m() {
        return f90229i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        i.n((this.f90230a.a() == null || this.f90230a.a().getDeviceId() == null) ? "" : ac0.a.h(this.f90230a.a().getDeviceId()), NotificationEvent.RING_EVENT_TIMEOUT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(CloudMessageBean cloudMessageBean, Bitmap bitmap) throws Exception {
        x(cloudMessageBean, bitmap);
        v(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(CloudMessageBean cloudMessageBean, Bitmap bitmap) {
        x(cloudMessageBean, bitmap);
        this.f90231b.q();
    }

    private void s(long j11) {
        for (int i11 = 0; i11 < this.f90233d.size(); i11++) {
            this.f90235f.removeCallbacks(this.f90233d.get(i11));
        }
        this.f90233d.clear();
        Runnable runnable = new Runnable() { // from class: tw.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f90226a.o();
            }
        };
        this.f90233d.add(runnable);
        this.f90235f.postDelayed(runnable, j11);
    }

    private void t(final CloudMessageBean cloudMessageBean, final Bitmap bitmap) {
        for (int i11 = 0; i11 < this.f90232c.size(); i11++) {
            this.f90235f.removeCallbacks(this.f90232c.get(i11));
        }
        this.f90232c.clear();
        Runnable runnable = new Runnable() { // from class: tw.b
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                this.f90220a.p(cloudMessageBean, bitmap);
            }
        };
        this.f90232c.add(runnable);
        this.f90235f.post(runnable);
    }

    private void u(final CloudMessageBean cloudMessageBean, final Bitmap bitmap) {
        for (int i11 = 0; i11 < this.f90234e.size(); i11++) {
            this.f90235f.removeCallbacks(this.f90234e.get(i11));
        }
        this.f90234e.clear();
        Runnable runnable = new Runnable() { // from class: tw.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f90223a.q(cloudMessageBean, bitmap);
            }
        };
        this.f90234e.add(runnable);
        this.f90235f.post(runnable);
    }

    private void x(CloudMessageBean cloudMessageBean, Bitmap bitmap) {
        this.f90230a.e(cloudMessageBean);
        this.f90230a.f(bitmap);
        if (cloudMessageBean.isRepeated()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis() + 60000;
        this.f90230a.d(jCurrentTimeMillis);
        this.f90230a.g(jCurrentTimeMillis2);
    }

    @Override // com.tplink.libbaseui.base.core.l.b
    public void d(BaseActivity baseActivity) {
        qb0.a.d(f90227g, "onActivityPaused: " + baseActivity.getClass().getSimpleName());
        n5.a.b(i.m(), true);
        g.a().d();
    }

    public boolean n() {
        return this.f90230a.a() != null && this.f90230a.a().getDeviceId() != null && i.l(ac0.a.h(this.f90230a.a().getDeviceId())) == RingNotificationStatus.DOORBELL_RINGING && System.currentTimeMillis() < this.f90230a.c();
    }

    public void v(boolean z11) throws Exception {
        if (this.f90230a.a() == null || this.f90230a.a().getDeviceId() == null) {
            return;
        }
        long jC = this.f90230a.c() - System.currentTimeMillis();
        String strH = ac0.a.h(this.f90230a.a().getDeviceId());
        if (jC < 0 || TextUtils.isEmpty(strH) || i.l(strH) == RingNotificationStatus.DOORBELL_SILENCE) {
            n5.a.a(i.m());
            return;
        }
        Activity activityC = l.c();
        if (activityC == null) {
            return;
        }
        n5.a.d(activityC).j(this.f90231b.k()).o(ShowPattern.CURRENT_ACTIVITY).p(SidePattern.DEFAULT).q(i.m()).g(false).i(48, 0, 40).m(48).n(true, false).h(StartupActivity.class, DoorbellFloatActivity.class).d(this.f90231b).f(z11 ? this.f90231b : null).r();
        qb0.a.d(f90227g, "showRingCallView");
        s(jC);
    }

    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void r(CloudMessageBean cloudMessageBean, Bitmap bitmap) {
        Activity activityC;
        NotificationManager notificationManager;
        if (Build.VERSION.SDK_INT < 26 || (activityC = l.c()) == null || (notificationManager = (NotificationManager) activityC.getSystemService(StreamControlType.NOTIFICATION)) == null) {
            return;
        }
        Intent intent = new Intent(activityC, (Class<?>) DoorbellFloatActivity.class);
        intent.putExtra("device_id_md5", ac0.a.h(cloudMessageBean.getDeviceId()));
        PendingIntent activity = PendingIntent.getActivity(activityC, 0, intent, z70.b.d() ? 167772160 : 134217728);
        notificationManager.createNotificationChannel(new NotificationChannel("ring_channel", "doorbell", 2));
        notificationManager.notify(f90228h.getAndIncrement(), new NotificationCompat.Builder(activityC, "ring_channel").setContentTitle(cloudMessageBean.getTitle()).setContentText(cloudMessageBean.getContent()).setWhen(System.currentTimeMillis()).setShowWhen(true).setSmallIcon(2131233663).setAutoCancel(true).setContentIntent(activity).build());
    }

    public void y(final CloudMessageBean cloudMessageBean, final Bitmap bitmap) {
        if (!n5.a.c(i.m())) {
            if (cloudMessageBean.isRepeated()) {
                return;
            }
            t(cloudMessageBean, bitmap);
        } else if (this.f90230a.a() != null) {
            if (TextUtils.equals(cloudMessageBean.getDeviceId(), this.f90230a.a().getDeviceId())) {
                u(cloudMessageBean, bitmap);
            } else {
                this.f90235f.post(new Runnable() { // from class: tw.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f90217a.r(cloudMessageBean, bitmap);
                    }
                });
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.l.b
    public void f(BaseActivity baseActivity) {
    }

    @Override // com.tplink.libbaseui.base.core.l.b
    public void h(BaseActivity baseActivity) {
    }

    @Override // com.tplink.libbaseui.base.core.l.c
    public void a() {
    }

    @Override // com.tplink.libbaseui.base.core.l.b
    public void b() {
    }

    @Override // com.tplink.libbaseui.base.core.l.c
    public void c() {
    }

    @Override // com.tplink.libbaseui.base.core.l.b
    public void e() {
    }

    @Override // com.tplink.libbaseui.base.core.l.b
    public void g(BaseActivity baseActivity, Bundle bundle) {
    }
}
