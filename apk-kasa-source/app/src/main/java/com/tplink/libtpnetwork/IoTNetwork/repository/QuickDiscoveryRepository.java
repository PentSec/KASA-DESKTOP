package com.tplink.libtpnetwork.IoTNetwork.repository;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.iot.devices.hub.AbstractHub;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class QuickDiscoveryRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b f70441j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Map<String, TPDiscoverDevice> f70442k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Set<String> f70443l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Set<String> f70444m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Set<String> f70445n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final MutableLiveData<List<TPDiscoverDevice>> f70446o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final MutableLiveData<List<TPDiscoverDevice>> f70447p;

    private class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            Object arrayList;
            if (((s7.a) QuickDiscoveryRepository.this).f88749b.e() == null || TextUtils.isEmpty(((s7.a) QuickDiscoveryRepository.this).f88749b.e().getCloudUserName())) {
                return;
            }
            try {
                arrayList = w10.d.e(ac0.a.h(((s7.a) QuickDiscoveryRepository.this).f88749b.e().getCloudUserName()), "consumed_discovery_device_id_list", "consumed_discovery_device_id_list", String.class);
            } catch (Exception unused) {
                arrayList = new ArrayList();
            }
            QuickDiscoveryRepository.this.f70444m.clear();
            QuickDiscoveryRepository.this.f70444m.addAll(arrayList);
            qb0.a.f("QuickDiscovery", "CacheManager#restoreConsumedDiscoveryDeviceListCache: " + arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d() throws Throwable {
            if (((s7.a) QuickDiscoveryRepository.this).f88749b.e() == null || TextUtils.isEmpty(((s7.a) QuickDiscoveryRepository.this).f88749b.e().getCloudUserName())) {
                return;
            }
            ArrayList arrayList = new ArrayList(QuickDiscoveryRepository.this.f70444m);
            w10.d.m(ac0.a.h(((s7.a) QuickDiscoveryRepository.this).f88749b.e().getCloudUserName()), arrayList, "consumed_discovery_device_id_list", "consumed_discovery_device_id_list");
            qb0.a.f("QuickDiscovery", "CacheManager#saveConsumedDiscoveryDeviceIdListCache: " + arrayList);
        }
    }

    public QuickDiscoveryRepository(zp.a aVar) {
        super(aVar);
        b bVar = new b();
        this.f70441j = bVar;
        this.f70442k = new ConcurrentHashMap();
        this.f70443l = new HashSet();
        this.f70444m = new HashSet();
        this.f70445n = new HashSet();
        this.f70446o = new MutableLiveData<>();
        this.f70447p = new MutableLiveData<>();
        bVar.c();
    }

    private void A(Map<String, TPDiscoverDevice> map) {
        Iterator<Map.Entry<String, TPDiscoverDevice>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            TPDiscoverDevice value = it.next().getValue();
            if (com.tplink.libtpnetwork.IoTNetwork.util.d.a(value.getKasaUdpDevice()) && y(value)) {
                this.f70445n.remove(value.getDeviceIdMd5());
            }
        }
    }

    private void C(Map<String, TPDiscoverDevice> map) {
        Iterator<Map.Entry<String, TPDiscoverDevice>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            TPDiscoverDevice value = it.next().getValue();
            if (!TextUtils.isEmpty(value.getObdSrc()) && z(value)) {
                this.f70445n.remove(value.getDeviceIdMd5());
            }
        }
    }

    private boolean r(@NonNull TPDiscoverDevice tPDiscoverDevice) {
        return this.f70444m.contains(tPDiscoverDevice.getDeviceIdMd5());
    }

    private boolean s(TPDiscoverDevice tPDiscoverDevice) {
        List<ALKasaDevice> listE1 = ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).E1();
        return (listE1 == null || listE1.isEmpty() || !listE1.contains(new ALKasaDevice(tPDiscoverDevice.getKasaUdpDevice()))) ? false : true;
    }

    private static void t(String str) {
        qb0.a.q("QuickDiscovery", str);
    }

    private void w() throws Throwable {
        if (this.f70442k.isEmpty()) {
            this.f70446o.postValue(new ArrayList());
            this.f70447p.postValue(new ArrayList());
            k80.a.f80702k.X(0);
            t("sendDiscoveryDevicesData empty data");
            return;
        }
        HashMap map = new HashMap();
        for (Map.Entry<String, TPDiscoverDevice> entry : this.f70442k.entrySet()) {
            if (!r(entry.getValue())) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        this.f70443l.clear();
        this.f70443l.addAll(map.keySet());
        u();
        ArrayList arrayList = new ArrayList(this.f70442k.values());
        ArrayList arrayList2 = new ArrayList(map.values());
        this.f70446o.postValue(arrayList);
        this.f70447p.postValue(arrayList2);
        k80.a.f80702k.X(arrayList.size());
        t("sendDiscoveryDevicesData consumed: " + xc0.b.k(this.f70444m));
        t("sendDiscoveryDevicesData new: " + xc0.b.k(map));
        t("sendDiscoveryDevicesData all discovery devices: " + xc0.b.k(this.f70442k.keySet()));
    }

    private boolean y(TPDiscoverDevice tPDiscoverDevice) {
        boolean z11 = !TextUtils.isEmpty(tPDiscoverDevice.getDeviceIdMd5());
        boolean zIsEmpty = TextUtils.isEmpty(tPDiscoverDevice.getOwner());
        if (!z11 || !zIsEmpty || com.tplink.libtpnetwork.IoTNetwork.util.d.c(tPDiscoverDevice) || s(tPDiscoverDevice)) {
            return false;
        }
        this.f70442k.put(tPDiscoverDevice.getDeviceIdMd5(), tPDiscoverDevice);
        return true;
    }

    private boolean z(TPDiscoverDevice tPDiscoverDevice) {
        if (com.tplink.libtpnetwork.IoTNetwork.util.d.c(tPDiscoverDevice) || !com.tplink.libtpnetwork.IoTNetwork.util.d.e(tPDiscoverDevice) || s(tPDiscoverDevice)) {
            return false;
        }
        this.f70442k.put(tPDiscoverDevice.getDeviceIdMd5(), tPDiscoverDevice);
        return true;
    }

    public void B(Map<String, TPDiscoverDevice> map) {
        t("storePreconfiguredDevices " + xc0.b.g(map));
        C(map);
        A(map);
    }

    public void m() {
        t("completeDiscovery");
        t("completeDiscovery mLastDiscoveredDeviceIdMD5s: " + xc0.b.k(this.f70445n));
        for (String str : this.f70445n) {
            if (!TextUtils.isEmpty(str)) {
                this.f70442k.remove(str);
            }
        }
        this.f70445n.clear();
        w();
    }

    public boolean n() {
        return !this.f70442k.isEmpty();
    }

    public LiveData<List<TPDiscoverDevice>> o() {
        return this.f70446o;
    }

    @NonNull
    public List<TPDiscoverDevice> p() {
        return new ArrayList(this.f70442k.values());
    }

    public LiveData<List<TPDiscoverDevice>> q() {
        return this.f70447p;
    }

    public void u() throws Throwable {
        t("markConsumedDevices");
        this.f70444m.addAll(this.f70443l);
        this.f70443l.clear();
        this.f70441j.d();
    }

    public void v(String str) {
        t("removeDiscoveryDevice deviceIdMD5: " + str);
        if (this.f70442k.remove(str) != null) {
            this.f70444m.remove(str);
            w();
            this.f70441j.d();
        }
    }

    public void x() {
        t(AbstractHub.startDiscovery);
        this.f70445n.clear();
        this.f70445n.addAll(this.f70442k.keySet());
    }
}
