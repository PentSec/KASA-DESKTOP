package com.tplink.iot.core;

import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.os.Trace;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.core.TapoAppContext;
import com.tplink.iot.debug.floatingwindow.DebugFloatingWindow;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.FragmentStateReceiver;
import com.tplink.libbaseui.base.core.h;
import com.tplink.libbaseui.base.core.l;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import pf0.j;

/* JADX INFO: loaded from: classes4.dex */
public class TapoAppContext extends AppContext implements l.d, FragmentStateReceiver.c {

    private class b extends g7.c {
        private b() {
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.b
        public void run() {
            xr.a.b(TapoAppContext.this);
        }
    }

    private class c extends g7.c {
        private c() {
        }

        @Override // g7.c
        @Nullable
        public List<Class<? extends g7.c>> a() {
            return Collections.singletonList(AppContext.k.class);
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.b
        public void run() {
            a80.d.J(TapoAppContext.this);
            a80.d.K(h.e());
        }
    }

    private class d extends g7.c {
        private d() {
        }

        @Override // g7.c
        public boolean c() {
            return false;
        }

        @Override // g7.b
        public void run() {
            f00.e.a().c(dq.a.a(TapoAppContext.this));
        }
    }

    private class e extends g7.c {
        private e() {
        }

        private void p() {
            if (Build.VERSION.SDK_INT < 26) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new NotificationChannel("VERIFICATION_CHANNEL_ID", "Verification", 4));
            NotificationChannel notificationChannel = new NotificationChannel("GEOFENCING_LOCATION_CHANNEL_ID", "Geofencing Location", 4);
            notificationChannel.setSound(null, null);
            arrayList.add(notificationChannel);
            NotificationManager notificationManager = (NotificationManager) TapoAppContext.this.getSystemService(StreamControlType.NOTIFICATION);
            if (notificationManager == null) {
                return;
            }
            notificationManager.createNotificationChannels(arrayList);
        }

        @Override // g7.b
        public void run() {
            qe0.b.a(TapoAppContext.this);
            p();
            l.n(TapoAppContext.this);
            FragmentStateReceiver.f64108a.m(TapoAppContext.this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ j l(Activity activity, DebugFloatingWindow debugFloatingWindow) {
        String str = null;
        if ((activity instanceof FragmentActivity) && ((FragmentActivity) activity).getSupportFragmentManager().getFragments().isEmpty()) {
            str = MqttTopic.TOPIC_LEVEL_SEPARATOR;
        }
        debugFloatingWindow.getMDebugInfoItemManager().e(activity.getClass().getSimpleName(), str);
        return j.f86523a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ j m(Fragment fragment, DebugFloatingWindow debugFloatingWindow) {
        debugFloatingWindow.getMDebugInfoItemManager().e(null, fragment.getClass().getSimpleName());
        return j.f86523a;
    }

    @Override // com.tplink.libbaseui.base.core.FragmentStateReceiver.c
    public void a(@Nullable final Fragment fragment) {
        if (fragment == null) {
            return;
        }
        DebugFloatingWindow.v(new yf0.l() { // from class: dq.b
            @Override // yf0.l
            public final Object invoke(Object obj) {
                return TapoAppContext.m(fragment, (DebugFloatingWindow) obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.l.d
    public void b() {
        l.l(tw.e.m());
    }

    @Override // com.tplink.libbaseui.base.core.l.d
    public boolean c(Activity activity) {
        return activity instanceof MainActivity;
    }

    @Override // com.tplink.libbaseui.base.core.l.d
    public void d() {
        l.p(tw.e.m());
    }

    @Override // com.tplink.libbaseui.base.core.l.d
    public void onActivityResumed(final Activity activity) {
        if (activity == null) {
            return;
        }
        DebugFloatingWindow.v(new yf0.l() { // from class: dq.c
            @Override // yf0.l
            public final Object invoke(Object obj) {
                return TapoAppContext.l(activity, (DebugFloatingWindow) obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.AppContext, android.app.Application
    public void onCreate() {
        Trace.beginSection("TapoAppContext#onCreate");
        super.onCreate();
        j7.b.c(this, this.f64086b);
        this.f64086b.a(new c()).a(new e()).a(new d()).a(new b());
        this.f64086b.m();
        this.f64086b.b();
        Trace.endSection();
    }
}
