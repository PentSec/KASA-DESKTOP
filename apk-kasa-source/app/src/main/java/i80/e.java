package i80;

import androidx.annotation.NonNull;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libkasanetwork.kasaudp.KasaUDPHelper;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import df0.l;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import ze0.q;

/* JADX INFO: compiled from: TPDiscoverService.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f77915a = "e";

    /* JADX INFO: compiled from: TPDiscoverService.java */
    class a implements df0.h<Map<String, TPDiscoverDevice>, Map<String, TPDiscoverDevice>, Map<String, TPDiscoverDevice>, Map<String, TPDiscoverDevice>> {
        a() {
        }

        @Override // df0.h
        @NonNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map<String, TPDiscoverDevice> a(Map<String, TPDiscoverDevice> map, Map<String, TPDiscoverDevice> map2, Map<String, TPDiscoverDevice> map3) throws Exception {
            HashMap map4 = new HashMap();
            map4.putAll(map);
            map4.putAll(map2);
            map4.putAll(map3);
            xc0.c.r(map4.size());
            return map4;
        }
    }

    /* JADX INFO: compiled from: TPDiscoverService.java */
    class b implements l<Map<String, ? extends TDPIoTDevice>, Map<String, TPDiscoverDevice>> {
        b() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, TPDiscoverDevice> apply(Map<String, ? extends TDPIoTDevice> map) throws Exception {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, ? extends TDPIoTDevice> entry : map.entrySet()) {
                map2.put(entry.getKey(), new TPDiscoverDevice(entry.getValue()));
            }
            xc0.c.s(map2.size());
            return map2;
        }
    }

    /* JADX INFO: compiled from: TPDiscoverService.java */
    class c implements l<List<DeviceContextImpl>, Map<String, TPDiscoverDevice>> {
        c() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, TPDiscoverDevice> apply(List<DeviceContextImpl> list) throws Exception {
            HashMap map = new HashMap();
            HashSet hashSet = new HashSet();
            for (DeviceContextImpl deviceContextImpl : list) {
                if (!hashSet.contains(deviceContextImpl.getDeviceId()) && (deviceContextImpl.getLnkOn() == null || deviceContextImpl.getLnkOn().intValue() != 1)) {
                    hashSet.add(deviceContextImpl.getDeviceId());
                    map.put(ac0.a.h(deviceContextImpl.getDeviceId()), new TPDiscoverDevice(deviceContextImpl));
                }
            }
            xc0.c.E(map.size());
            return map;
        }
    }

    /* JADX INFO: compiled from: TPDiscoverService.java */
    class d implements l<List<DeviceContextImpl>, Map<String, TPDiscoverDevice>> {
        d() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, TPDiscoverDevice> apply(List<DeviceContextImpl> list) throws Exception {
            HashMap map = new HashMap();
            HashSet hashSet = new HashSet();
            for (DeviceContextImpl deviceContextImpl : list) {
                if (!hashSet.contains(deviceContextImpl.getDeviceId())) {
                    hashSet.add(deviceContextImpl.getDeviceId());
                    map.put(ac0.a.h(deviceContextImpl.getDeviceId()), new TPDiscoverDevice(deviceContextImpl));
                }
            }
            xc0.c.D(map.size());
            return map;
        }
    }

    /* JADX INFO: renamed from: i80.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TPDiscoverService.java */
    class C0527e implements df0.h<Map<String, TPDiscoverDevice>, Map<String, TPDiscoverDevice>, Map<String, TPDiscoverDevice>, Map<String, TPDiscoverDevice>> {
        C0527e() {
        }

        @Override // df0.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map<String, TPDiscoverDevice> a(Map<String, TPDiscoverDevice> map, Map<String, TPDiscoverDevice> map2, Map<String, TPDiscoverDevice> map3) throws Exception {
            HashMap map4 = new HashMap();
            map4.putAll(map);
            map4.putAll(map2);
            map4.putAll(map3);
            qb0.a.d(e.f77915a, "startAllBroadcast: \tTDPMap Details: " + g80.l.k(map.values()) + "\nUDPMap Details: " + g80.l.k(map2.values()));
            return map4;
        }
    }

    /* JADX INFO: compiled from: TPDiscoverService.java */
    class f implements l<Map<String, ? extends TDPIoTDevice>, Map<String, TPDiscoverDevice>> {
        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, TPDiscoverDevice> apply(Map<String, ? extends TDPIoTDevice> map) throws Exception {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, ? extends TDPIoTDevice> entry : map.entrySet()) {
                map2.put(entry.getKey(), new TPDiscoverDevice(entry.getValue()));
            }
            xc0.c.s(map2.size());
            return map2;
        }
    }

    /* JADX INFO: compiled from: TPDiscoverService.java */
    class g implements l<List<DeviceContextImpl>, Map<String, TPDiscoverDevice>> {
        g() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, TPDiscoverDevice> apply(List<DeviceContextImpl> list) throws Exception {
            HashMap map = new HashMap();
            HashSet hashSet = new HashSet();
            for (DeviceContextImpl deviceContextImpl : list) {
                if (!hashSet.contains(deviceContextImpl.getDeviceId())) {
                    hashSet.add(deviceContextImpl.getDeviceId());
                    if (deviceContextImpl.getLnkOn() == null || deviceContextImpl.getLnkOn().intValue() != 1) {
                        map.put(ac0.a.h(deviceContextImpl.getDeviceId()), new TPDiscoverDevice(deviceContextImpl));
                    }
                }
            }
            xc0.c.E(map.size());
            return map;
        }
    }

    /* JADX INFO: compiled from: TPDiscoverService.java */
    class h implements l<List<DeviceContextImpl>, Map<String, TPDiscoverDevice>> {
        h() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, TPDiscoverDevice> apply(List<DeviceContextImpl> list) throws Exception {
            HashMap map = new HashMap();
            HashSet hashSet = new HashSet();
            for (DeviceContextImpl deviceContextImpl : list) {
                if (!hashSet.contains(deviceContextImpl.getDeviceId())) {
                    hashSet.add(deviceContextImpl.getDeviceId());
                    if (deviceContextImpl.getLnkOn() == null || deviceContextImpl.getLnkOn().intValue() != 1) {
                        map.put(ac0.a.h(deviceContextImpl.getDeviceId()), new TPDiscoverDevice(deviceContextImpl));
                    }
                }
            }
            xc0.c.D(map.size());
            return map;
        }
    }

    /* JADX INFO: compiled from: TPDiscoverService.java */
    class i implements l<Map<String, ? extends TDPIoTDevice>, Map<String, TPDiscoverDevice>> {
        i() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, TPDiscoverDevice> apply(Map<String, ? extends TDPIoTDevice> map) throws Exception {
            HashMap map2 = new HashMap();
            for (Map.Entry<String, ? extends TDPIoTDevice> entry : map.entrySet()) {
                map2.put(entry.getKey(), new TPDiscoverDevice(entry.getValue()));
            }
            return map2;
        }
    }

    /* JADX INFO: compiled from: TPDiscoverService.java */
    private static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final e f77925a = new e(null);
    }

    /* synthetic */ e(a aVar) {
        this();
    }

    public static e b() {
        return j.f77925a;
    }

    private q<Map<String, TPDiscoverDevice>> e() {
        xc0.c.N();
        return r30.a.q().u(8, 300, TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS).i0(new b()).K0(new HashMap());
    }

    private q<Map<String, TPDiscoverDevice>> f() {
        xc0.c.N();
        return r30.a.q().t(8, 300, 1800).i0(new f());
    }

    private q<Map<String, TPDiscoverDevice>> g(boolean z11) {
        if (!z11) {
            return q.h0(new HashMap());
        }
        xc0.c.P();
        return KasaUDPHelper.INSTANCE.startKasaREUDPBroadcastOnce(3, 1000).i0(new h());
    }

    private q<Map<String, TPDiscoverDevice>> h(boolean z11) {
        if (!z11) {
            return q.h0(new HashMap());
        }
        xc0.c.Q();
        return KasaUDPHelper.INSTANCE.startKasaUDPBroadcastInTime(3, 1000, false).i0(new c()).K0(new HashMap());
    }

    private q<Map<String, TPDiscoverDevice>> i(boolean z11) {
        if (!z11) {
            return q.h0(new HashMap());
        }
        xc0.c.Q();
        return KasaUDPHelper.INSTANCE.startKasaUDPBroadcastOnce(3, 1000).i0(new g());
    }

    private q<Map<String, TPDiscoverDevice>> j(boolean z11) {
        if (!z11) {
            return q.h0(new HashMap());
        }
        xc0.c.P();
        return KasaUDPHelper.INSTANCE.startKasaUDPBroadcastInTime(3, 1000, true).i0(new d()).K0(new HashMap());
    }

    public q<Map<String, TPDiscoverDevice>> c(boolean z11) {
        return q.n1(f(), i(z11), g(z11), new C0527e());
    }

    public q<Map<String, TPDiscoverDevice>> d(boolean z11) {
        xc0.c.M();
        return q.i(e(), h(z11), j(z11), new a());
    }

    public q<Map<String, TPDiscoverDevice>> k(int i11, int i12, int i13) {
        return r30.a.q().v(i11, i12, i13).i0(new i()).K0(new HashMap());
    }

    private e() {
    }
}
