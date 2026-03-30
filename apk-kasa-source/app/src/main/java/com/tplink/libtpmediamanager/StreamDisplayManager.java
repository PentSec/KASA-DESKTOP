package com.tplink.libtpmediamanager;

import ab0.x;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpcommonstream.stream.control.notification.StreamNotificationCallback;
import com.tplink.libtpstreamconnectionsocket.http.EncryptException;
import com.tplink.libtpstreamconnectionsocket.http.UserEncryptException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import s70.v;

/* JADX INFO: loaded from: classes6.dex */
public class StreamDisplayManager implements u70.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile StreamDisplayManager f69911f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f69912a = "StreamDisplayManager";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f69916e = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f69913b = Executors.newCachedThreadPool(new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ClientMap<v> f69914c = new ClientMap<>(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<String> f69915d = new HashSet();

    private static class ClientMap<V> extends ConcurrentHashMap<String, V> {
        private ClientMap() {
        }

        @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
        @Nullable
        public V get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (V) super.get(obj);
        }

        /* synthetic */ ClientMap(a aVar) {
            this();
        }

        @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
        @Nullable
        public V put(String str, V v11) {
            if (str == null) {
                return null;
            }
            return (V) super.put(str, (Object) v11);
        }
    }

    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f69917a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r11) {
            Thread thread = new Thread(r11);
            thread.setName("StreamDisplay-" + this.f69917a.incrementAndGet());
            return thread;
        }
    }

    private StreamDisplayManager() {
    }

    public static StreamDisplayManager l() {
        if (f69911f == null) {
            synchronized (StreamDisplayManager.class) {
                f69911f = new StreamDisplayManager();
            }
        }
        return f69911f;
    }

    private v v(String deviceIdMD5, ViewGroup container) {
        this.f69915d.add(deviceIdMD5);
        v vVar = this.f69914c.get(deviceIdMD5);
        if (vVar == null) {
            vVar = new v(deviceIdMD5);
        }
        vVar.v0(container);
        if (vVar.S()) {
            vVar.I();
        } else {
            vVar.o0(true);
            this.f69913b.submit(vVar);
            this.f69914c.put(deviceIdMD5, vVar);
        }
        vVar.k0();
        return vVar;
    }

    @Override // u70.a
    public void a(String deviceIdMD5, int connectType) {
        if (deviceIdMD5 == null) {
            return;
        }
        v vVar = this.f69914c.get(deviceIdMD5);
        v70.d.c("StreamDisplayManager", "ConnectType: " + connectType);
        if (vVar != null) {
            if (vVar.P() < connectType) {
                vVar.p0(connectType);
            }
            vVar.U().set(true);
        }
        ConnectionTypeManager.INSTANCE.set(deviceIdMD5, connectType);
        RelayTimerManager relayTimerManager = RelayTimerManager.INSTANCE;
        relayTimerManager.refreshRelayTimer();
        relayTimerManager.subscribePlayStatusLive(deviceIdMD5);
    }

    @Override // u70.a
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
        x.P0().C1(deviceIdMD5);
        v vVar = this.f69914c.get(deviceIdMD5);
        if (vVar != null) {
            v70.d.c("StreamDisplayManager", "设备： " + deviceIdMD5 + " 视频播放发生严重异常！");
            vVar.G0(e11);
        }
    }

    @Override // u70.a
    public void c(String deviceIdMD5, BitStreamType bitStreamType) {
        v vVar;
        if (deviceIdMD5 == null || (vVar = this.f69914c.get(deviceIdMD5)) == null) {
            return;
        }
        vVar.m0(bitStreamType);
    }

    @Override // u70.a
    public void d(String deviceIdMD5, boolean isRunning) {
        v vVar;
        if (deviceIdMD5 == null || (vVar = this.f69914c.get(deviceIdMD5)) == null) {
            return;
        }
        vVar.b0(isRunning);
    }

    @Override // u70.a
    public void e(String deviceIdMD5, BitStreamType bitStreamType, boolean success, int errorCode) {
        v vVar;
        if (deviceIdMD5 == null || (vVar = this.f69914c.get(deviceIdMD5)) == null) {
            return;
        }
        if (success && vVar.S()) {
            vVar.I();
            vVar.M();
        }
        vVar.G(bitStreamType, success, errorCode);
    }

    @Override // u70.a
    public void f(String deviceIdMD5, byte[] rawData, int connectionType) {
        v vVar = this.f69914c.get(deviceIdMD5);
        if (vVar != null) {
            vVar.c0(rawData, connectionType);
        }
    }

    @Override // u70.a
    public void g(String deviceIdMD5) {
        v vVar = this.f69914c.get(deviceIdMD5);
        if (vVar != null) {
            vVar.d0();
        }
    }

    @Override // u70.a
    public void h(String deviceIdMD5, BitStreamType bitStreamType) {
        v vVar;
        if (deviceIdMD5 == null || (vVar = this.f69914c.get(deviceIdMD5)) == null) {
            return;
        }
        vVar.m0(bitStreamType);
    }

    @Override // u70.a
    public void i(String deviceIdMD5, boolean inLensMask) {
        v vVar;
        if (deviceIdMD5 == null || (vVar = this.f69914c.get(deviceIdMD5)) == null) {
            return;
        }
        vVar.a0(inLensMask);
    }

    public void j() {
        Iterator<v> it = this.f69914c.values().iterator();
        while (it.hasNext()) {
            it.next().h0();
        }
    }

    public void k(String deviceIdMD5, BitStreamType resolution, String audio) {
        v vVar = this.f69914c.get(deviceIdMD5);
        if (vVar != null) {
            vVar.A0();
        }
        x.P0().h0(deviceIdMD5, this, resolution, audio);
    }

    public List<String> m() {
        return new ArrayList(this.f69914c.keySet());
    }

    @Nullable
    public v n(@Nullable String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return null;
        }
        v vVar = this.f69914c.get(deviceIdMD5);
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(deviceIdMD5);
        this.f69914c.put(deviceIdMD5, vVar2);
        return vVar2;
    }

    Set<Map.Entry<String, v>> o() {
        return this.f69914c.entrySet();
    }

    public boolean p() {
        Iterator<v> it = this.f69914c.values().iterator();
        while (it.hasNext()) {
            if (it.next().U().get()) {
                return true;
            }
        }
        return false;
    }

    public boolean q(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return false;
        }
        return this.f69915d.contains(deviceIdMD5);
    }

    public boolean r() {
        if (this.f69916e) {
            return false;
        }
        this.f69916e = true;
        v70.d.c("StreamDisplayManager", "lockLiveStreamAudio,强制静音");
        return true;
    }

    public void s(String deviceIdMD5, boolean mute) {
        if (deviceIdMD5 == null) {
            return;
        }
        if (this.f69916e && !mute) {
            v70.d.c("StreamDisplayManager", "Live stream audio is locked.解除静音失败");
            return;
        }
        v vVar = this.f69914c.get(deviceIdMD5);
        if (vVar != null) {
            v70.d.c("StreamDisplayManager", "设备:" + deviceIdMD5 + ",静音:" + mute);
            vVar.s0(mute);
        }
    }

    public void t(String deviceIdMD5, boolean mute) {
        v vVar = this.f69914c.get(deviceIdMD5);
        if (vVar != null) {
            v70.d.c("StreamDisplayManager", "设备:" + deviceIdMD5 + ",静音:" + mute);
            vVar.Y(mute);
        }
    }

    public void u(String deviceIdMD5, StreamNotificationCallback notificationCallback) {
        if (deviceIdMD5 == null) {
            return;
        }
        x.P0().R0(deviceIdMD5).T(notificationCallback);
    }

    public void w(String deviceIdMD5, ViewGroup container, BitStreamType resolutionType, boolean reuseStream) {
        if (deviceIdMD5 == null) {
            return;
        }
        v vVarV = v(deviceIdMD5, container);
        if (!reuseStream) {
            x.P0().F1(deviceIdMD5);
        }
        vVarV.M();
        x.P0().H0(deviceIdMD5, this, resolutionType);
    }

    public void x(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return;
        }
        this.f69915d.remove(deviceIdMD5);
        v vVarRemove = this.f69914c.remove(deviceIdMD5);
        if (vVarRemove != null) {
            v70.d.c("StreamDisplayManager", "设备： " + deviceIdMD5 + " 视频播放客户端被销毁！");
            vVarRemove.K();
            vVarRemove.J();
        }
        x.P0().D1(deviceIdMD5);
    }

    public void y() {
        RelayTimerManager.INSTANCE.switchRelayTimer(false);
    }

    public boolean z() {
        if (!this.f69916e) {
            return false;
        }
        this.f69916e = false;
        v70.d.c("StreamDisplayManager", "unlockLiveStreamAudio,解除强制静音");
        return true;
    }
}
