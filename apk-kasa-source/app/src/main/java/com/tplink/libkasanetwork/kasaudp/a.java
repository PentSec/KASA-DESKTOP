package com.tplink.libkasanetwork.kasaudp;

import android.util.Log;
import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.discovery.DiscoveryAgentFactory;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.network.protocol.SSLUtils;
import com.tplinkra.tpcommon.discovery.TPDeviceUDPBroadcastClient;
import com.tplinkra.tpcommon.discovery.TPDiscoveryUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: KasaUdpDiscovery.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPDeviceUDPBroadcastClient f65761a = new TPDeviceUDPBroadcastClient(DiscoveryUtils.c());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f65762b;

    /* JADX INFO: renamed from: com.tplink.libkasanetwork.kasaudp.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KasaUdpDiscovery.java */
    class C0405a extends TimerTask {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65763a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f65764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f65765c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ byte[] f65766d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f65767e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f65768f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Timer f65769g;

        C0405a(int i11, boolean z11, byte[] bArr, int i12, String str, Timer timer) {
            this.f65764b = i11;
            this.f65765c = z11;
            this.f65766d = bArr;
            this.f65767e = i12;
            this.f65768f = str;
            this.f65769g = timer;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (this.f65763a < this.f65764b) {
                try {
                    qb0.a.d("KasaDiscovery", "TimerTask udpClient.broadcast... isREDiscover" + this.f65765c);
                    if (a.this.f65761a.isOpen()) {
                        a.this.f65761a.broadcast(this.f65766d, this.f65767e, this.f65768f);
                    }
                } catch (IOException e11) {
                    qb0.a.d("KasaDiscovery", "TimerTask" + Log.getStackTraceString(e11));
                }
            } else {
                this.f65769g.cancel();
            }
            this.f65763a++;
        }
    }

    /* JADX INFO: compiled from: KasaUdpDiscovery.java */
    public interface b {
        void a(DeviceContextImpl deviceContextImpl);
    }

    public a(b bVar) {
        this.f65762b = bVar;
    }

    private void b(List<DeviceContextImpl> list, DeviceContextImpl deviceContextImpl) {
        if (list == null || deviceContextImpl == null) {
            return;
        }
        Iterator<DeviceContextImpl> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().getDeviceId().equalsIgnoreCase(deviceContextImpl.getDeviceId())) {
                return;
            }
        }
        list.add(deviceContextImpl);
    }

    private List<DeviceContextImpl> c(int i11, int i12, boolean z11) {
        ArrayList arrayList = new ArrayList();
        qb0.a.k("KasaDiscovery", "broadcastDiscovery threadId = " + Thread.currentThread().getId() + " isREDiscover = " + z11);
        Timer timer = new Timer();
        try {
            try {
                byte[] rELocalSendData = z11 ? TPDiscoveryUtils.getRELocalSendData() : TPDiscoveryUtils.getLocalSendData();
                this.f65761a.open();
                long jCurrentTimeMillis = System.currentTimeMillis();
                timer.schedule(new C0405a(i11, z11, rELocalSendData, z11 ? 5353 : 9999, z11 ? "224.0.0.251" : "255.255.255.255", timer), 0L, 1000L);
                while (true) {
                    byte[] bArrReceive = this.f65761a.receive(500);
                    if (bArrReceive != null && bArrReceive.length > 0) {
                        j jVarS0 = !z11 ? TPDiscoveryUtils.parse(bArrReceive) : Utils.s0(new String(bArrReceive).replaceAll("\t|\n", ""));
                        jVarS0.r(Device.IP_ADDRESS, this.f65761a.getPeerIp());
                        qb0.a.d("KasaDiscovery", "j_device" + xc0.b.i(jVarS0));
                        String deviceType = TPDiscoveryUtils.parseDeviceType(jVarS0);
                        String model = TPDiscoveryUtils.parseModel(jVarS0);
                        String hardwareVersion = TPDiscoveryUtils.parseHardwareVersion(jVarS0);
                        if (deviceType != null) {
                            deviceType = DiscoveryUtils.b(deviceType);
                        }
                        if (model != null) {
                            model = DiscoveryUtils.a(model, hardwareVersion);
                        }
                        String cloudUserName = TPDiscoveryUtils.parseCloudUserName(jVarS0);
                        if (deviceType != null) {
                            try {
                                SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceType, model);
                                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) smartDeviceResolve.getDeviceContext(jVarS0.toString());
                                com.tplinkra.iot.config.Device deviceA = Configuration.getConfig().getFactory().getDevices().a(deviceContextImpl.getDeviceType(), deviceContextImpl.getModel());
                                if (deviceA == null || Utils.h0(deviceA.getDeviceCategory())) {
                                    deviceContextImpl.setDeviceCategory(smartDeviceResolve.getDeviceCategory());
                                } else {
                                    deviceContextImpl.setDeviceCategory(DeviceCategory.fromValue(deviceA.getDeviceCategory()));
                                }
                                if (z11) {
                                    deviceContextImpl.setUsername("admin");
                                }
                                if (cloudUserName != null) {
                                    qb0.a.b("DebugCamera: KasaUdpDiscovery cloudUserName = " + cloudUserName + "  deviceModel = " + model);
                                    deviceContextImpl.setUsername(cloudUserName);
                                }
                                Boolean bool = Boolean.TRUE;
                                deviceContextImpl.setIsLocal(bool);
                                deviceContextImpl.setIPAddress(this.f65761a.getPeerIp());
                                if (DiscoveryAgentFactory.shouldAddDiscoveredIPAddressToHostnameVerifier()) {
                                    SSLUtils.b(this.f65761a.getPeerIp());
                                }
                                List<DeviceContext> childDevices = deviceContextImpl.getChildDevices();
                                if (childDevices != null && !childDevices.isEmpty()) {
                                    deviceContextImpl.setIsParent(bool);
                                    Iterator<DeviceContext> it = childDevices.iterator();
                                    while (it.hasNext()) {
                                        DeviceContextImpl deviceContextImpl2 = (DeviceContextImpl) it.next();
                                        deviceContextImpl2.setDeviceCategory(smartDeviceResolve.getDeviceCategory());
                                        deviceContextImpl2.setIsLocal(Boolean.TRUE);
                                        deviceContextImpl2.setIPAddress(this.f65761a.getPeerIp());
                                        if (deviceContextImpl.getDeviceAddress() != null) {
                                            deviceContextImpl2.setDeviceAddress(deviceContextImpl.getDeviceAddress());
                                        }
                                        if (deviceContextImpl.getUsername() != null) {
                                            deviceContextImpl2.setUsername(deviceContextImpl.getUsername());
                                        } else if (deviceContextImpl.getBoundEmail() != null) {
                                            deviceContextImpl2.setUsername(deviceContextImpl.getBoundEmail());
                                        }
                                        b(arrayList, deviceContextImpl2);
                                        b bVar = this.f65762b;
                                        if (bVar != null) {
                                            bVar.a(deviceContextImpl2);
                                            qb0.a.d("KasaDiscovery", "childDeviceContext" + xc0.b.i(deviceContextImpl2));
                                        }
                                    }
                                }
                                b(arrayList, deviceContextImpl);
                                if (this.f65762b != null && !e20.a.e(deviceContextImpl)) {
                                    this.f65762b.a(deviceContextImpl);
                                    qb0.a.d("KasaDiscovery", "local onDiscoverNewDevice" + xc0.b.i(deviceContextImpl));
                                }
                            } catch (UnknownDeviceException e11) {
                                qb0.a.f("KasaDiscovery", e11.toString());
                            }
                        }
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (bArrReceive == null && jCurrentTimeMillis2 >= 3000 + jCurrentTimeMillis) {
                        break;
                    }
                }
            } catch (Exception e12) {
                qb0.a.f("KasaDiscovery", e12.toString());
            }
            timer.cancel();
            this.f65761a.close();
            b bVar2 = this.f65762b;
            if (bVar2 != null) {
                bVar2.a(null);
            }
            qb0.a.k("KasaDiscovery", "total deviceList: size = " + arrayList.size() + " isREDiscover = " + z11 + "   " + xc0.b.i(arrayList));
            return arrayList;
        } catch (Throwable th2) {
            timer.cancel();
            this.f65761a.close();
            throw th2;
        }
    }

    public List<DeviceContextImpl> d(int i11, int i12) {
        return c(i11, i12, false);
    }

    public List<DeviceContextImpl> e(int i11, int i12, boolean z11) {
        return c(i11, i12, z11);
    }
}
