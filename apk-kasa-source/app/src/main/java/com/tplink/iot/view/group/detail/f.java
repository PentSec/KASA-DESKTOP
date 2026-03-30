package com.tplink.iot.view.group.detail;

import android.content.Context;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: GroupTraitUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int[] f50412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<EnumIoTComponent> f50413b = Arrays.asList(EnumIoTComponent.BRIGHTNESS, EnumIoTComponent.COLOR_TEMPERATURE, EnumIoTComponent.COLOR, EnumIoTComponent.TEMPERATURE);

    public static List<a> a(Context context, GroupInfo groupInfo) {
        List<EnumIoTComponent> listB;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a(context.getString(R.string.trv_power), PowerControlFragment.cd(groupInfo == null ? null : groupInfo.getId())));
        if (groupInfo == null || (listB = b(groupInfo.getThingNames())) == null) {
            return arrayList;
        }
        for (EnumIoTComponent enumIoTComponent : listB) {
            if (enumIoTComponent == EnumIoTComponent.BRIGHTNESS) {
                arrayList.add(new a(context.getString(R.string.brightness), BulbBrightnessFragment.cd(groupInfo.getId())));
            } else if (enumIoTComponent == EnumIoTComponent.COLOR_TEMPERATURE) {
                arrayList.add(new a(context.getString(R.string.color_temperature_white), ColorTempEditFragment.cd(groupInfo.getId(), f50412a)));
            } else if (enumIoTComponent == EnumIoTComponent.COLOR) {
                arrayList.add(new a(context.getString(R.string.color), BulbColorEditFragment.cd(groupInfo.getId())));
            } else if (enumIoTComponent == EnumIoTComponent.TEMPERATURE) {
                arrayList.add(new a(context.getString(R.string.temperature), TemperatureEditFragment.INSTANCE.a(groupInfo.getId())));
            }
        }
        return arrayList;
    }

    public static List<EnumIoTComponent> b(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(f50413b);
        if (!d(list)) {
            arrayList.remove(EnumIoTComponent.BRIGHTNESS);
        }
        if (!f(list)) {
            arrayList.remove(EnumIoTComponent.COLOR_TEMPERATURE);
        }
        if (!e(list)) {
            arrayList.remove(EnumIoTComponent.COLOR);
        }
        if (!i(list)) {
            arrayList.remove(EnumIoTComponent.TEMPERATURE);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0050 A[EDGE_INSN: B:29:0x0050->B:25:0x0050 BREAK  A[LOOP:0: B:11:0x001a->B:30:0x001a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x001a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(com.tplink.iot.cloud.bean.group.common.GroupInfo r3) {
        /*
            boolean r0 = g(r3)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            java.util.List r3 = r3.getThingNames()
            if (r3 == 0) goto L51
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L15
            goto L51
        L15:
            java.util.Iterator r3 = r3.iterator()
            r0 = r1
        L1a:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L50
            java.lang.Object r2 = r3.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = ac0.a.h(r2)
            com.tplink.libbasenetwork.base.BaseALIoTDevice r2 = com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager.W0(r2)
            if (r2 != 0) goto L31
            goto L1a
        L31:
            boolean r0 = r2 instanceof com.tplink.libkasanetwork.bean.ALKasaDevice
            if (r0 == 0) goto L4d
            com.tplink.libkasanetwork.bean.ALKasaDevice r2 = (com.tplink.libkasanetwork.bean.ALKasaDevice) r2
            com.tplinkra.iot.context.DeviceContextImpl r0 = r2.getDeviceContext()
            boolean r0 = td0.b.X(r0)
            if (r0 == 0) goto L4d
            com.tplinkra.iot.context.DeviceContextImpl r0 = r2.getDeviceContext()
            boolean r0 = td0.b.O(r0)
            if (r0 != 0) goto L4d
            r0 = 1
            goto L4e
        L4d:
            r0 = r1
        L4e:
            if (r0 == 0) goto L1a
        L50:
            return r0
        L51:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.group.detail.f.c(com.tplink.iot.cloud.bean.group.common.GroupInfo):boolean");
    }

    private static boolean d(List<String> list) {
        for (String str : list) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(str));
            if (baseALIoTDeviceW0 != null) {
                if (baseALIoTDeviceW0.isTapoBulb() || baseALIoTDeviceW0.isTapoRemodelKasaDimmer()) {
                    return true;
                }
                if (baseALIoTDeviceW0.isKasa() && td0.b.m(t7.a.d(str), "traits.devices.Brightness")) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean e(List<String> list) {
        for (String str : list) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(str));
            if (baseALIoTDeviceW0 != null) {
                if (baseALIoTDeviceW0.isTapoBulb()) {
                    if (so.a.e(ac0.a.h(str))) {
                        return true;
                    }
                } else if (baseALIoTDeviceW0.isKasa() && td0.b.m(t7.a.d(str), "traits.devices.ColorSpectrum")) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean f(List<String> list) {
        IoTLightStripDevice ioTLightStripDevice;
        f50412a = null;
        for (String str : list) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(str));
            if (baseALIoTDeviceW0 != null) {
                if (baseALIoTDeviceW0.isTapoBulb()) {
                    if (so.a.h(ac0.a.h(str), EnumIoTComponent.COLOR_TEMPERATURE) && (!baseALIoTDeviceW0.isTapoLightStrip() || (ioTLightStripDevice = (IoTLightStripDevice) baseALIoTDeviceW0.getLocalIoTDevice()) == null || ioTLightStripDevice.getColorTempRange() == null || !jr.b.l(ioTLightStripDevice.getColorTempRange(), true))) {
                        int[] iArr = f50412a;
                        if (iArr == null) {
                            f50412a = new int[]{2500, 6500};
                        } else {
                            if (2500 < iArr[0]) {
                                iArr[0] = 2500;
                            }
                            if (6500 > iArr[1]) {
                                iArr[1] = 6500;
                            }
                        }
                    }
                } else if (baseALIoTDeviceW0.isKasa()) {
                    DeviceContext deviceContextD = t7.a.d(str);
                    if (td0.b.m(deviceContextD, "traits.devices.ColorTemperature")) {
                        if (f50412a == null) {
                            f50412a = new int[]{2500, 6500};
                        }
                        Integer[] numArrB = com.tplink.hellotp.features.device.detail.light.picker.circle.a.b(ae.a.r(deviceContextD));
                        if (numArrB != null) {
                            if (f50412a[0] > numArrB[0].intValue()) {
                                f50412a[0] = numArrB[0].intValue();
                            }
                            if (f50412a[1] < numArrB[numArrB.length - 1].intValue()) {
                                f50412a[1] = numArrB[numArrB.length - 1].intValue();
                            }
                        }
                    }
                }
            }
        }
        return f50412a != null;
    }

    public static boolean g(GroupInfo groupInfo) {
        List<String> thingNames;
        if (groupInfo != null && (thingNames = groupInfo.getThingNames()) != null && !thingNames.isEmpty()) {
            Iterator<String> it = thingNames.iterator();
            while (it.hasNext()) {
                BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(it.next()));
                if (baseALIoTDeviceW0 != null) {
                    boolean zIsTapoLightStrip = baseALIoTDeviceW0.isTapoLightStrip();
                    boolean z11 = (baseALIoTDeviceW0 instanceof ALKasaDevice) && td0.b.X(((ALKasaDevice) baseALIoTDeviceW0).getDeviceContext());
                    if (zIsTapoLightStrip || z11) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean h(GroupInfo groupInfo) {
        List<String> thingNames;
        if (groupInfo == null || (thingNames = groupInfo.getThingNames()) == null || thingNames.isEmpty()) {
            return false;
        }
        return i(thingNames);
    }

    public static boolean i(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(ac0.a.h(it.next()));
            if (baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isEnergy()) {
                return true;
            }
        }
        return false;
    }
}
