package com.tplink.libtpmediamanager;

import ab0.x;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import s70.v;

/* JADX INFO: loaded from: classes6.dex */
public class DummyDisplayManager implements u70.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile DummyDisplayManager f69893e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f69897d = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ExecutorService f69896c = Executors.newCachedThreadPool(new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ClientMap<v> f69894a = new ClientMap<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<String> f69895b = new HashSet();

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
        private final AtomicInteger f69898a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r11) {
            Thread thread = new Thread(r11);
            thread.setName("Doorbell-" + this.f69898a.incrementAndGet());
            return thread;
        }
    }

    private DummyDisplayManager() {
    }

    public static DummyDisplayManager j() {
        if (f69893e == null) {
            synchronized (DummyDisplayManager.class) {
                f69893e = new DummyDisplayManager();
            }
        }
        return f69893e;
    }

    private v p(String deviceIdMD5, ViewGroup container) {
        this.f69895b.add(deviceIdMD5);
        v vVar = this.f69894a.get(deviceIdMD5);
        if (vVar == null) {
            vVar = new v(deviceIdMD5);
        }
        vVar.v0(container);
        if (vVar.S()) {
            vVar.I();
        } else {
            vVar.o0(true);
            this.f69896c.submit(vVar);
            this.f69894a.put(deviceIdMD5, vVar);
        }
        vVar.k0();
        return vVar;
    }

    @Override // u70.a
    public void a(String deviceIdMD5, int connectType) {
        if (deviceIdMD5 == null) {
            return;
        }
        v vVar = this.f69894a.get(deviceIdMD5);
        v70.d.c("DummyDisplayManager", "ConnectType: " + connectType);
        if (vVar == null || vVar.P() >= connectType) {
            return;
        }
        vVar.p0(connectType);
    }

    @Override // u70.a
    public void b(String deviceIdMD5, Exception e11) {
        if (deviceIdMD5 == null) {
            return;
        }
        x.P0().C1(deviceIdMD5);
        v vVar = this.f69894a.get(deviceIdMD5);
        if (vVar != null) {
            v70.d.c("DummyDisplayManager", "设备： " + deviceIdMD5 + " 视频播放发生严重异常！");
            vVar.G0(e11);
        }
    }

    @Override // u70.a
    public void c(String deviceIdMD5, BitStreamType bitStreamType) {
        v vVar;
        if (deviceIdMD5 == null || (vVar = this.f69894a.get(deviceIdMD5)) == null) {
            return;
        }
        vVar.m0(bitStreamType);
    }

    @Override // u70.a
    public void d(String deviceIdMD5, boolean isRunning) {
        v vVar;
        if (deviceIdMD5 == null || (vVar = this.f69894a.get(deviceIdMD5)) == null) {
            return;
        }
        vVar.b0(isRunning);
    }

    @Override // u70.a
    public void e(String deviceIdMD5, BitStreamType bitStreamType, boolean success, int errorCode) {
        v vVar;
        if (deviceIdMD5 == null || (vVar = this.f69894a.get(deviceIdMD5)) == null) {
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
        v vVar = this.f69894a.get(deviceIdMD5);
        if (vVar == null || rawData == null) {
            return;
        }
        vVar.c0(rawData, connectionType);
    }

    @Override // u70.a
    public void g(String deviceIdMD5) {
        v vVar = this.f69894a.get(deviceIdMD5);
        if (vVar != null) {
            vVar.d0();
        }
    }

    @Override // u70.a
    public void h(String deviceIdMD5, BitStreamType bitStreamType) {
        v vVar;
        if (deviceIdMD5 == null || (vVar = this.f69894a.get(deviceIdMD5)) == null) {
            return;
        }
        vVar.m0(bitStreamType);
    }

    @Override // u70.a
    public void i(String deviceIdMD5, boolean inLensMask) {
        v vVar;
        if (deviceIdMD5 == null || (vVar = this.f69894a.get(deviceIdMD5)) == null) {
            return;
        }
        vVar.a0(inLensMask);
    }

    @Nullable
    public v k(@Nullable String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return null;
        }
        v vVar = this.f69894a.get(deviceIdMD5);
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = new v(deviceIdMD5);
        this.f69894a.put(deviceIdMD5, vVar2);
        return vVar2;
    }

    public boolean l(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return false;
        }
        return this.f69895b.contains(deviceIdMD5);
    }

    public boolean m() {
        if (this.f69897d) {
            return false;
        }
        this.f69897d = true;
        v70.d.c("DummyDisplayManager", "lockLiveStreamAudio, 强制静音");
        return true;
    }

    public void n(String deviceIdMD5, boolean mute) {
        if (deviceIdMD5 == null) {
            return;
        }
        if (this.f69897d && !mute) {
            v70.d.c("DummyDisplayManager", "Live stream audio is locked.解除静音失败");
            return;
        }
        v vVar = this.f69894a.get(deviceIdMD5);
        if (vVar != null) {
            v70.d.c("DummyDisplayManager", "设备:" + deviceIdMD5 + ",静音:" + mute);
            vVar.s0(mute);
        }
    }

    public void o(String deviceIdMD5, boolean mute) {
        v vVar = this.f69894a.get(deviceIdMD5);
        if (vVar != null) {
            v70.d.c("DummyDisplayManager", "设备:" + deviceIdMD5 + ",静音:" + mute);
            vVar.Y(mute);
        }
    }

    public void q(String deviceIdMD5, ViewGroup container, BitStreamType resolutionType, boolean reuseStream) {
        if (deviceIdMD5 == null) {
            return;
        }
        v vVarP = p(deviceIdMD5, container);
        if (!reuseStream) {
            x.P0().F1(deviceIdMD5);
        }
        vVarP.M();
        x.P0().H0(deviceIdMD5, this, resolutionType);
    }

    public void r(String deviceIdMD5) {
        if (deviceIdMD5 == null) {
            return;
        }
        this.f69895b.remove(deviceIdMD5);
        v vVarRemove = this.f69894a.remove(deviceIdMD5);
        if (vVarRemove != null) {
            v70.d.c("DummyDisplayManager", "设备： " + deviceIdMD5 + " 视频播放客户端被销毁！");
            vVarRemove.K();
            vVarRemove.J();
        }
    }

    public boolean s() {
        if (!this.f69897d) {
            return false;
        }
        this.f69897d = false;
        v70.d.c("DummyDisplayManager", "unlockLiveStreamAudio, 解除强制静音");
        return true;
    }
}
