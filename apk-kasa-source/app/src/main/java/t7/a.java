package t7;

import android.text.TextUtils;
import com.tplink.hellotp.discovery.k;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libkasanetwork.bean.KasaDeviceContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.ClassADeviceState;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import s7.b;

/* JADX INFO: compiled from: AppDeviceUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static List<DeviceContext> a() {
        ArrayList arrayList = new ArrayList();
        Iterator<ALKasaDevice> it = b().iterator();
        while (it.hasNext()) {
            DeviceContextImpl localIoTDevice = it.next().getLocalIoTDevice();
            if (localIoTDevice != null) {
                arrayList.add(localIoTDevice);
            }
        }
        return arrayList;
    }

    public static List<ALKasaDevice> b() {
        List<ALKasaDevice> value = ((TPIoTClientManager) b.a(u10.a.g(), TPIoTClientManager.class)).D1().getValue();
        return value == null ? new ArrayList() : value;
    }

    public static List<DeviceContext> c(DeviceContext deviceContext) {
        if (deviceContext == null || TextUtils.isEmpty(deviceContext.getDeviceId())) {
            return Collections.emptyList();
        }
        List<ALKasaDevice> listB = b();
        ArrayList arrayList = new ArrayList();
        Iterator<ALKasaDevice> it = listB.iterator();
        while (it.hasNext()) {
            DeviceContextImpl localIoTDevice = it.next().getLocalIoTDevice();
            String strJ = td0.b.j(localIoTDevice);
            if (!TextUtils.isEmpty(strJ) && deviceContext.getDeviceId().equalsIgnoreCase(strJ)) {
                arrayList.add(localIoTDevice);
            }
        }
        if (td0.b.y(deviceContext)) {
            DeviceContext deviceContextD = d(deviceContext.getDeviceId());
            ClassADeviceState classADeviceState = deviceContextD != null ? (ClassADeviceState) td0.b.e(deviceContextD, ClassADeviceState.class) : (ClassADeviceState) td0.b.e(deviceContext, ClassADeviceState.class);
            if (classADeviceState != null) {
                try {
                    Map<String, Integer> childSlotsInfo = classADeviceState.getChildSlotsInfo();
                    if (childSlotsInfo != null) {
                        Collections.sort(arrayList, new k(childSlotsInfo));
                    } else {
                        HashMap map = new HashMap();
                        for (int i11 = 0; i11 < arrayList.size(); i11++) {
                            DeviceContext deviceContext2 = (DeviceContext) arrayList.get(i11);
                            String deviceId = deviceContext2.getDeviceId();
                            if (deviceId != null) {
                                int i12 = Integer.parseInt(deviceId.substring(deviceId.length() - 1));
                                qb0.a.d("AppDeviceUtils: getChildDevices", "wwww: slotPosition = " + i12);
                                map.put(deviceContext2.getDeviceId(), Integer.valueOf(i12));
                            }
                        }
                        Collections.sort(arrayList, new k(map));
                    }
                } catch (Exception unused) {
                    qb0.a.d("AppDeviceUtils: getChildDevices", "sort children exception");
                }
            }
        }
        return arrayList;
    }

    public static DeviceContext d(String str) {
        KasaDeviceContext kasaDeviceContextC1 = TPIoTClientManager.C1(ac0.a.h(str));
        if (kasaDeviceContextC1 == null) {
            qb0.a.b("getDeviceContext : kasaDeviceContext is null ; deviceId=" + str);
            return null;
        }
        ALKasaDevice ioTDevice = kasaDeviceContextC1.getIoTDevice();
        if (ioTDevice == null) {
            qb0.a.b("getDeviceContext : kasaDevice is null ; deviceId=" + str);
            return null;
        }
        DeviceContextImpl localIoTDevice = ioTDevice.getLocalIoTDevice();
        if (localIoTDevice != null) {
            qb0.a.b("getDeviceContext : deviceContext is not null");
            return localIoTDevice;
        }
        qb0.a.b("getDeviceContext : deviceContext is null ; deviceId=" + str);
        return null;
    }

    public static List<DeviceContext> e(String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        return f(arrayList);
    }

    public static List<DeviceContext> f(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<ALKasaDevice> it = b().iterator();
        while (it.hasNext()) {
            DeviceContextImpl localIoTDevice = it.next().getLocalIoTDevice();
            if (localIoTDevice != null) {
                Iterator<String> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (it2.next().equals(localIoTDevice.getDeviceType())) {
                        arrayList.add(localIoTDevice);
                    }
                }
            }
        }
        return arrayList;
    }

    public static List<DeviceContext> g() {
        ArrayList arrayList = new ArrayList();
        Iterator<ALKasaDevice> it = b().iterator();
        while (it.hasNext()) {
            DeviceContextImpl localIoTDevice = it.next().getLocalIoTDevice();
            if (td0.b.g0(localIoTDevice)) {
                arrayList.add(localIoTDevice);
            }
        }
        return arrayList;
    }

    public static List<DeviceContext> h(String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator<ALKasaDevice> it = b().iterator();
        while (it.hasNext()) {
            DeviceContextImpl localIoTDevice = it.next().getLocalIoTDevice();
            if (localIoTDevice != null && localIoTDevice.getDeviceAddress() != null && str.equals(localIoTDevice.getModel()) && !hashSet.contains(localIoTDevice.getDeviceAddress())) {
                hashSet.add(localIoTDevice.getDeviceAddress());
                arrayList.add(localIoTDevice);
            }
        }
        return arrayList;
    }

    public static void i() {
        for (DeviceContext deviceContext : a()) {
            if ("IOT.ROUTER".equals(deviceContext.getDeviceType()) || DeviceRegistry.IOT_CAMERA.equals(deviceContext.getDeviceType()) || DeviceRegistry.IOT_HUB.equals(deviceContext.getDeviceType())) {
                DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
                deviceContextImpl.setUsername(u10.a.f());
                deviceContextImpl.setPassword(u10.a.j());
            }
        }
    }
}
