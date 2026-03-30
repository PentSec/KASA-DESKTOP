package hd0;

import android.content.Context;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libkasanetwork.bean.KasaDeviceContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libwidgetui.common.SimpleSectionedRecyclerViewAdapter;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import zc0.g;

/* JADX INFO: compiled from: WidgetOnOffHandleUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    private static DeviceContext a(String str) {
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

    public static List<SimpleSectionedRecyclerViewAdapter.c> b(List<BaseALIoTDevice> list, Context context) {
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (list.get(i12).isBulb() && !list.get(i12).isDeviceOffLine()) {
                i11++;
                z11 = true;
            }
        }
        if (z11) {
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(0, context.getString(g.iot_bulbs)));
        }
        boolean z12 = false;
        int i13 = 0;
        for (int i14 = 0; i14 < list.size(); i14++) {
            if ((list.get(i14) instanceof ALIoTDevice) && ((ALIoTDevice) list.get(i14)).isTapoProtocolEnergy() && !list.get(i14).isDeviceOffLine()) {
                i13++;
                z12 = true;
            }
        }
        if (z12) {
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(i11, context.getString(g.iot_thermostats)));
        }
        boolean z13 = false;
        int i15 = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            if ((((list.get(i16) instanceof ALKasaDevice) && ((ALKasaDevice) list.get(i16)).isKasaSwitchDimmer()) || ((list.get(i16) instanceof ALIoTDevice) && ((ALIoTDevice) list.get(i16)).isTapoProtocolSwitch())) && !list.get(i16).isDeviceOffLine()) {
                i15++;
                z13 = true;
            }
        }
        if (z13) {
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(i11 + i13, context.getString(g.iot_switches)));
        }
        boolean z14 = false;
        int i17 = 0;
        for (int i18 = 0; i18 < list.size(); i18++) {
            if (list.get(i18).isPlug() && !list.get(i18).isDeviceOffLine() && !c(list.get(i18).getDeviceId()) && (!(list.get(i18) instanceof ALKasaDevice) || !((ALKasaDevice) list.get(i18)).isKasaSwitchDimmer())) {
                i17++;
                z14 = true;
            }
        }
        if (z14) {
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(i11 + i15 + i13, context.getString(g.iot_plugs)));
        }
        boolean z15 = false;
        for (int i19 = 0; i19 < list.size(); i19++) {
            if ((list.get(i19).isBulb() || list.get(i19).isPlug() || list.get(i19).isTapoProtocolEnergy() || list.get(i19).isTapoProtocolSwitch()) && list.get(i19).isDeviceOffLine()) {
                z15 = true;
            }
        }
        if (z15) {
            arrayList.add(new SimpleSectionedRecyclerViewAdapter.c(i17 + i11 + i15 + i13, context.getString(g.subg_qs_offline_device)));
        }
        return arrayList;
    }

    public static boolean c(String str) {
        DeviceContext deviceContextA = a(str);
        return deviceContextA != null && x10.a.e(deviceContextA) && deviceContextA.getParentDeviceContext() == null;
    }

    public static List<BaseALIoTDevice> d(List<BaseALIoTDevice> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        qb0.a.d("WidgetOnOffHandleUtils", "devices size=" + list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (list.get(i11).isBulb() && !list.get(i11).isDeviceOffLine()) {
                arrayList2.add(list.get(i11));
            }
        }
        qb0.a.d("WidgetOnOffHandleUtils", "bulb size=" + arrayList2.size());
        ed0.b.k(arrayList2);
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        for (int i12 = 0; i12 < list.size(); i12++) {
            if ((list.get(i12) instanceof ALIoTDevice) && ((ALIoTDevice) list.get(i12)).isTapoProtocolEnergy() && !list.get(i12).isDeviceOffLine()) {
                arrayList2.add(list.get(i12));
            }
        }
        ed0.b.k(arrayList2);
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        for (int i13 = 0; i13 < list.size(); i13++) {
            if ((((list.get(i13) instanceof ALKasaDevice) && ((ALKasaDevice) list.get(i13)).isKasaSwitchDimmer()) || ((list.get(i13) instanceof ALIoTDevice) && ((ALIoTDevice) list.get(i13)).isTapoProtocolSwitch())) && !list.get(i13).isDeviceOffLine()) {
                arrayList2.add(list.get(i13));
            }
        }
        ed0.b.k(arrayList2);
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        for (int i14 = 0; i14 < list.size(); i14++) {
            if (list.get(i14).isPlug() && !list.get(i14).isDeviceOffLine() && !c(list.get(i14).getDeviceId()) && (!(list.get(i14) instanceof ALKasaDevice) || !((ALKasaDevice) list.get(i14)).isKasaSwitchDimmer())) {
                arrayList2.add(list.get(i14));
            }
        }
        qb0.a.d("WidgetOnOffHandleUtils", "plug size=" + arrayList2.size());
        ed0.b.k(arrayList2);
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        qb0.a.d("WidgetOnOffHandleUtils", "kasa dimmer size=" + arrayList2.size());
        for (int i15 = 0; i15 < list.size(); i15++) {
            if ((list.get(i15).isBulb() || list.get(i15).isPlug() || list.get(i15).isTapoProtocolEnergy()) && list.get(i15).isDeviceOffLine()) {
                arrayList2.add(list.get(i15));
            }
        }
        qb0.a.d("WidgetOnOffHandleUtils", "offline size=" + arrayList2.size());
        ed0.b.k(arrayList2);
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        return arrayList;
    }
}
