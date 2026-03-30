package com.tplink.libtpmediamanager;

import ab0.x;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback;
import com.tplink.libtpstreamconnectionsocket.http.EncryptException;
import com.tplink.libtpstreamconnectionsocket.http.UserEncryptException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import md0.l;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: PlaybackDisplayManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class d implements vc0.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile d f69933d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<l> f69934a = new AtomicReference<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x.g f69936c = new x.g() { // from class: com.tplink.libtpmediamanager.c
        @Override // ab0.x.g
        public final long a(String str) {
            return this.f69932a.r(str);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f69935b = Executors.newCachedThreadPool(new a());

    /* JADX INFO: compiled from: PlaybackDisplayManager.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f69937a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r11) {
            Thread thread = new Thread(r11);
            thread.setName("VodDisplay-" + this.f69937a.incrementAndGet());
            return thread;
        }
    }

    private d() {
    }

    public static d o() {
        if (f69933d == null) {
            synchronized (d.class) {
                f69933d = new d();
            }
        }
        return f69933d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ long r(String deviceIdMD5) {
        l lVar;
        if (deviceIdMD5 == null || (lVar = this.f69934a.get()) == null) {
            return 0L;
        }
        return lVar.O();
    }

    private l v(String deviceIdMD5, ViewGroup container) {
        l lVar = this.f69934a.get();
        if (lVar == null) {
            lVar = new l(deviceIdMD5);
        }
        lVar.h0(container);
        if (lVar.P()) {
            lVar.E();
        } else {
            lVar.c0(true);
            this.f69935b.submit(lVar);
            this.f69934a.set(lVar);
        }
        lVar.Z();
        return lVar;
    }

    @Override // vc0.d
    public void a(String deviceIdMD5, int connectType) {
        if (deviceIdMD5 == null) {
            return;
        }
        l lVar = this.f69934a.get();
        v70.d.c("PlaybackDisplayManager", "ConnectType: " + connectType);
        if (lVar != null) {
            if (lVar.N() < connectType) {
                lVar.d0(connectType);
            }
            lVar.R().set(true);
        }
        ConnectionTypeManager.INSTANCE.set(deviceIdMD5, connectType);
        RelayTimerManager relayTimerManager = RelayTimerManager.INSTANCE;
        relayTimerManager.refreshRelayTimer();
        relayTimerManager.subscribePlayStatusVod(deviceIdMD5);
    }

    @Override // vc0.d
    public void b(String deviceIdMD5, Exception e11) {
        if (deviceIdMD5 == null) {
            return;
        }
        if (e11 != null) {
            "401".equals(e11.getMessage());
        }
        if (e11 instanceof EncryptException) {
            s40.a.b(deviceIdMD5);
        }
        if (e11 instanceof UserEncryptException) {
            s40.a.a(deviceIdMD5);
        }
        l lVar = this.f69934a.get();
        if (lVar != null) {
            v70.d.c("PlaybackDisplayManager", "设备： " + deviceIdMD5 + " 视频播放发生严重异常！");
            lVar.r0(e11);
        }
    }

    @Override // vc0.d
    public void c(String deviceIdMD5, boolean success, float rate) {
        l lVar;
        if (deviceIdMD5 == null || (lVar = this.f69934a.get()) == null) {
            return;
        }
        lVar.E();
        lVar.J();
        lVar.Z();
        lVar.s0(success, rate);
    }

    @Override // vc0.d
    public void d(String deviceIdMD5, long startTime) {
        l lVar;
        if (deviceIdMD5 == null || (lVar = this.f69934a.get()) == null) {
            return;
        }
        lVar.E();
        lVar.J();
        lVar.Z();
        lVar.u0(startTime);
    }

    @Override // vc0.d
    public void e(String deviceIdMd5, byte[] rawData) {
        l lVar = this.f69934a.get();
        if (lVar != null) {
            lVar.T(rawData);
        }
    }

    @Override // vc0.d
    public void f(String deviceIdMD5, boolean success) {
        l lVar;
        if (deviceIdMD5 == null || (lVar = this.f69934a.get()) == null) {
            return;
        }
        lVar.E();
        lVar.J();
        lVar.Z();
        lVar.v0(success);
    }

    @Override // vc0.d
    public void g(String deviceIdMD5, boolean success) {
        l lVar;
        if (deviceIdMD5 == null || (lVar = this.f69934a.get()) == null) {
            return;
        }
        lVar.E();
        lVar.J();
        lVar.Z();
        lVar.v0(success);
    }

    @Override // vc0.d
    public void h(String deviceIdMD5) {
        l lVar;
        if (deviceIdMD5 == null || (lVar = this.f69934a.get()) == null) {
            return;
        }
        lVar.E();
        lVar.J();
        lVar.Z();
        lVar.t0();
    }

    @Override // vc0.d
    public void i(String deviceIdMd5) {
        l lVar = this.f69934a.get();
        if (lVar != null) {
            lVar.U();
        }
    }

    public void k(String deviceIdMD5, String scale) {
        l lVar;
        float f11;
        if (deviceIdMD5 == null || (lVar = this.f69934a.get()) == null) {
            return;
        }
        String[] strArrSplit = scale.split(MqttTopic.TOPIC_LEVEL_SEPARATOR);
        if (strArrSplit.length == 2) {
            try {
                f11 = Float.parseFloat(strArrSplit[0]) / Float.parseFloat(strArrSplit[1]);
            } catch (Exception e11) {
                e11.printStackTrace();
                f11 = 1.0f;
            }
        } else {
            f11 = 1.0f;
        }
        lVar.g0(f11);
    }

    public void l(String deviceIdMD5, String scale, long currentPlayTime) {
        if (deviceIdMD5 == null) {
            return;
        }
        l lVar = this.f69934a.get();
        if (lVar != null) {
            lVar.E();
            lVar.n0();
        }
        x.P0().T1(deviceIdMD5, scale, currentPlayTime, 0L, this);
    }

    public void m(String deviceIdMD5) {
        l lVar;
        if (deviceIdMD5 == null || (lVar = this.f69934a.get()) == null || !lVar.P()) {
            return;
        }
        lVar.E();
    }

    public void n(String deviceIdMD5, int userId, long playTimestamp, String scale, @NonNull int[] eventType) {
        l lVar = this.f69934a.get();
        if (lVar == null) {
            return;
        }
        lVar.E();
        lVar.n0();
        x.P0().N0(deviceIdMD5, userId, scale, playTimestamp, 0L, eventType, this);
    }

    public l p(String deviceIdMD5) {
        l lVar = this.f69934a.get();
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l(deviceIdMD5);
        this.f69934a.set(lVar2);
        return lVar2;
    }

    @Nullable
    public l q() {
        return this.f69934a.get();
    }

    public void s(String deviceIdMD5) {
        l lVar;
        if (deviceIdMD5 == null || (lVar = this.f69934a.get()) == null) {
            return;
        }
        lVar.Y();
    }

    public void t(String deviceIdMD5, int userId, long playTimestamp, String scale) {
        l lVar = this.f69934a.get();
        if (lVar == null) {
            return;
        }
        lVar.E();
        lVar.n0();
        x.P0().P1(deviceIdMD5, userId, scale, playTimestamp, 0L, this);
    }

    public void u(String deviceIdMD5, StreamNotificationCallback notificationCallback) {
        if (deviceIdMD5 == null) {
            return;
        }
        x.P0().W0(deviceIdMD5).T(notificationCallback);
    }

    public void w(String deviceIdMD5, ViewGroup container, long playTimestamp, int userId, int[] eventType, String scale) {
        x(deviceIdMD5, container, playTimestamp, userId, eventType, scale, false);
    }

    public void x(String deviceIdMD5, ViewGroup container, long playTimestamp, int userId, int[] eventType, String scale, boolean supportFilter) {
        if (deviceIdMD5 == null) {
            return;
        }
        l lVarV = v(deviceIdMD5, container);
        s(deviceIdMD5);
        lVarV.Z();
        k(deviceIdMD5, scale);
        x.P0().F1(deviceIdMD5);
        lVarV.J();
        x.P0().M0(deviceIdMD5, userId, scale, eventType, playTimestamp, 0L, supportFilter, this);
        x.P0().S1(this.f69936c);
    }

    public void y(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return;
        }
        l andSet = this.f69934a.getAndSet(null);
        if (andSet != null) {
            v70.d.c("PlaybackDisplayManager", "设备： " + deviceIdMD5 + " 视频播放客户端被销毁！");
            andSet.H();
            andSet.i0(null);
            andSet.F();
        }
        x.P0().M1(deviceIdMD5);
    }
}
