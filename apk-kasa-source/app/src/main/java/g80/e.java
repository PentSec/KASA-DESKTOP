package g80;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.enumerate.EnumIoTDeviceState;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.BulbPresetDefine;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.group.GroupPresetBean;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import com.tplink.libtpnetwork.enumerate.EnumGroupState;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: GroupInfoUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {
    public static boolean A(GroupInfo groupInfo, String str) {
        if (!D(groupInfo)) {
            return false;
        }
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        Iterator<String> it = groupInfo.getThingNames().iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(ac0.a.h(it.next()));
            if (baseALIoTDeviceS1 != null && TextUtils.equals(baseALIoTDeviceS1.getParentDeviceIDMD5(), str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean B(GroupInfo groupInfo) {
        return k(groupInfo) == EnumGroupState.PART_OFFLINE;
    }

    public static boolean C(String str) {
        return B(((GroupRepository) s7.b.a(u10.a.g(), GroupRepository.class)).H(str));
    }

    public static boolean D(GroupInfo groupInfo) {
        if (groupInfo == null || groupInfo.getThingNames() == null) {
            return false;
        }
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        Iterator<String> it = groupInfo.getThingNames().iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(ac0.a.h(it.next()));
            if (baseALIoTDeviceS1 != null && baseALIoTDeviceS1.isEnergy()) {
                return true;
            }
        }
        return false;
    }

    public static boolean E(String str) {
        zp.a aVarG = u10.a.g();
        GroupInfo groupInfoH = ((GroupRepository) s7.b.a(aVarG, GroupRepository.class)).H(str);
        if (groupInfoH == null || groupInfoH.getThingNames() == null) {
            return false;
        }
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(aVarG, TPIoTClientManager.class);
        Iterator<String> it = groupInfoH.getThingNames().iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(ac0.a.h(it.next()));
            if (baseALIoTDeviceS1 != null && baseALIoTDeviceS1.isEnergy()) {
                return true;
            }
        }
        return false;
    }

    private static int F(@Nullable int[] iArr, int i11) {
        int i12;
        int i13;
        if (iArr == null) {
            iArr = new int[]{2500, 6500};
        }
        if (iArr.length != 2 || (i12 = iArr[0]) == (i13 = iArr[1]) || i12 > i13) {
            return -657931;
        }
        int[] iArr2 = {255, 245, 116};
        int[] iArr3 = {BR.ssid, 245, BR.step};
        int[] iArr4 = {51, 245, 255};
        float f11 = Float.parseFloat(String.format(Locale.ENGLISH, "%.2f", Float.valueOf((i11 - i12) / ((i13 - i12) + 0.0f))));
        if (f11 == 0.5f) {
            return -657931;
        }
        if (f11 < 0.5f) {
            float f12 = f11 * 2.0f;
            float f13 = 1.0f - f12;
            return Color.rgb((int) ((iArr2[1] * f12) + (iArr2[0] * f13)), (int) ((iArr3[1] * f12) + (iArr3[0] * f13)), (int) ((iArr4[1] * f12) + (iArr4[0] * f13)));
        }
        float f14 = (f11 - 0.5f) * 2.0f;
        float f15 = 1.0f - f14;
        return Color.rgb((int) ((iArr2[2] * f14) + (iArr2[1] * f15)), (int) ((iArr3[2] * f14) + (iArr3[1] * f15)), (int) ((iArr4[2] * f14) + (iArr4[1] * f15)));
    }

    public static int a(int i11, int i12) {
        return Color.HSVToColor(new float[]{(float) (((double) i11) * 1.0d), (float) ((((double) i12) * 1.0d) / 100.0d), 1.0f});
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int b(com.tplink.iot.cloud.bean.group.common.GroupInfo r2) {
        /*
            r0 = 1
            if (r2 != 0) goto L4
            return r0
        L4:
            java.util.Map r2 = r2.getStateDesired()
            if (r2 == 0) goto L1b
            java.lang.String r1 = "brightness"
            java.lang.Object r2 = r2.get(r1)
            boolean r1 = r2 instanceof java.lang.Number
            if (r1 == 0) goto L1b
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            goto L1c
        L1b:
            r2 = r0
        L1c:
            if (r2 >= r0) goto L1f
            goto L20
        L1f:
            r0 = r2
        L20:
            r2 = 100
            if (r0 <= r2) goto L25
            r0 = r2
        L25:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g80.e.b(com.tplink.iot.cloud.bean.group.common.GroupInfo):int");
    }

    public static List<Integer> c(GroupInfo groupInfo) {
        GroupPresetBean groupPresetBean;
        com.google.gson.h presets = groupInfo.getPresets();
        if (presets != null) {
            try {
                groupPresetBean = (GroupPresetBean) xc0.b.a(presets, GroupPresetBean.class);
            } catch (Exception unused) {
                qb0.a.b("BrightnessPresets Exception");
                groupPresetBean = null;
            }
        } else {
            groupPresetBean = null;
        }
        return d(groupPresetBean);
    }

    private static List<Integer> d(GroupPresetBean groupPresetBean) {
        List<Integer> brightness;
        return (groupPresetBean == null || (brightness = groupPresetBean.getBrightness()) == null || brightness.isEmpty()) ? Arrays.asList(BulbPresetDefine.DEFAULT_BRIGHTNESS_PRESETS) : new ArrayList(brightness);
    }

    public static int e(GroupInfo groupInfo, boolean z11) {
        int iIntValue;
        int iIntValue2;
        if (groupInfo == null) {
            return -1;
        }
        Map<String, Object> stateDesired = groupInfo.getStateDesired();
        if (stateDesired != null) {
            Object obj = stateDesired.get("color_temp");
            int iIntValue3 = obj instanceof Number ? ((Number) obj).intValue() : 0;
            Object obj2 = stateDesired.get("hue");
            iIntValue2 = obj2 instanceof Number ? ((Number) obj2).intValue() : 0;
            Object obj3 = stateDesired.get("saturation");
            iIntValue = obj3 instanceof Number ? ((Number) obj3).intValue() : 0;
            i = iIntValue3;
        } else {
            iIntValue = 0;
            iIntValue2 = 0;
        }
        if (i == 0) {
            return a(iIntValue2, iIntValue);
        }
        return z11 ? F(null, i) : -1;
    }

    public static List<LightStateBean> f(GroupInfo groupInfo) {
        GroupPresetBean groupPresetBean;
        com.google.gson.h presets = groupInfo.getPresets();
        if (presets != null) {
            try {
                groupPresetBean = (GroupPresetBean) xc0.b.a(presets, GroupPresetBean.class);
            } catch (Exception unused) {
                qb0.a.b("ColorPresets Exception");
                groupPresetBean = null;
            }
        } else {
            groupPresetBean = null;
        }
        return g(groupPresetBean);
    }

    private static List<LightStateBean> g(GroupPresetBean groupPresetBean) {
        List<LightStateBean> states;
        return (groupPresetBean == null || (states = groupPresetBean.getStates()) == null || states.isEmpty()) ? Arrays.asList(BulbPresetDefine.DEFAULT_LIGHT_STATE_PRESETS) : new ArrayList(states);
    }

    public static int h(GroupInfo groupInfo) {
        Map<String, Object> stateDesired;
        if (groupInfo != null && (stateDesired = groupInfo.getStateDesired()) != null) {
            Object obj = stateDesired.get("color_temp");
            if (obj instanceof Number) {
                return ((Number) obj).intValue();
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String i(com.tplink.iot.cloud.bean.group.common.GroupInfo r2) {
        /*
            java.lang.String r0 = "light_track"
            if (r2 != 0) goto L5
            return r0
        L5:
            java.util.Map r2 = r2.getStateDesired()
            if (r2 == 0) goto L18
            java.lang.String r1 = "auto_mode"
            java.lang.Object r2 = r2.get(r1)
            boolean r1 = r2 instanceof java.lang.String
            if (r1 == 0) goto L18
            java.lang.String r2 = (java.lang.String) r2
            goto L19
        L18:
            r2 = 0
        L19:
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            if (r1 == 0) goto L20
            goto L21
        L20:
            r0 = r2
        L21:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: g80.e.i(com.tplink.iot.cloud.bean.group.common.GroupInfo):java.lang.String");
    }

    public static GroupInfo j(String str) {
        return ((GroupRepository) s7.b.a(u10.a.g(), GroupRepository.class)).H(str);
    }

    private static EnumGroupState k(GroupInfo groupInfo) {
        if (groupInfo == null) {
            return EnumGroupState.OFFLINE;
        }
        List<String> thingNames = groupInfo.getThingNames();
        if (thingNames == null || thingNames.isEmpty()) {
            return EnumGroupState.EMPTY;
        }
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        Iterator<String> it = thingNames.iterator();
        boolean z11 = false;
        boolean z12 = false;
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(ac0.a.h(it.next()));
            if (baseALIoTDeviceS1 != null) {
                if (baseALIoTDeviceS1.getDeviceState() == EnumIoTDeviceState.LOADING) {
                    return EnumGroupState.LOADING;
                }
                if (baseALIoTDeviceS1.isOnline()) {
                    z11 = true;
                } else {
                    z12 = true;
                }
            }
        }
        return z11 ? z12 ? EnumGroupState.PART_OFFLINE : EnumGroupState.ONLINE : z12 ? EnumGroupState.OFFLINE : EnumGroupState.EMPTY;
    }

    public static EnumGroupState l(GroupBean groupBean) {
        return groupBean == null ? EnumGroupState.OFFLINE : k(groupBean.getGroupInfo());
    }

    public static int m(GroupInfo groupInfo) {
        if (groupInfo == null) {
            return -1;
        }
        Map<String, Object> stateDesired = groupInfo.getStateDesired();
        if (stateDesired != null) {
            Object obj = stateDesired.get("hue");
            if (obj instanceof Number) {
                return ((Number) obj).intValue();
            }
        }
        return 0;
    }

    public static int n(GroupInfo groupInfo) {
        if (groupInfo == null) {
            return -1;
        }
        Map<String, Object> stateDesired = groupInfo.getStateDesired();
        if (stateDesired != null) {
            Object obj = stateDesired.get("saturation");
            if (obj instanceof Number) {
                return ((Number) obj).intValue();
            }
        }
        return 0;
    }

    public static List<String> o(GroupInfo groupInfo) {
        ArrayList arrayList = new ArrayList();
        if (groupInfo != null && groupInfo.getThingNames() != null) {
            TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
            for (String str : groupInfo.getThingNames()) {
                BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(ac0.a.h(str));
                if (baseALIoTDeviceS1 != null && baseALIoTDeviceS1.isEnergy()) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public static List<BaseALIoTDevice> p(GroupInfo groupInfo) {
        ArrayList arrayList = new ArrayList();
        if (groupInfo == null) {
            return arrayList;
        }
        List<String> thingNames = groupInfo.getThingNames();
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        Iterator<String> it = thingNames.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(ac0.a.h(it.next()));
            if (baseALIoTDeviceS1 != null && baseALIoTDeviceS1.isEnergy()) {
                arrayList.add(baseALIoTDeviceS1);
            }
        }
        return arrayList;
    }

    public static boolean q(GroupInfo groupInfo) {
        List<String> thingNames;
        if (groupInfo != null && (thingNames = groupInfo.getThingNames()) != null && !thingNames.isEmpty()) {
            TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
            Iterator<String> it = thingNames.iterator();
            while (it.hasNext()) {
                BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(ac0.a.h(it.next()));
                if (baseALIoTDeviceS1 instanceof ALKasaDevice) {
                    if (y(((ALKasaDevice) baseALIoTDeviceS1).getDeviceContext()) && baseALIoTDeviceS1.isOnline()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean r(GroupInfo groupInfo) {
        IoTSubDevice ioTSubDevice;
        List<EnumTRVState> trvStates;
        if (groupInfo == null) {
            return false;
        }
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        Iterator<String> it = groupInfo.getThingNames().iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(ac0.a.h(it.next()));
            if (baseALIoTDeviceS1 == null || !baseALIoTDeviceS1.isEnergy() || baseALIoTDeviceS1.getLocalIoTDevice() == null || (ioTSubDevice = (IoTSubDevice) baseALIoTDeviceS1.getLocalIoTDevice()) == null || (trvStates = ioTSubDevice.getTrvStates()) == null || !trvStates.contains(EnumTRVState.DEVICE_ERROR)) {
                return false;
            }
        }
        return true;
    }

    public static boolean s(String str) {
        return r(((GroupRepository) s7.b.a(u10.a.g(), GroupRepository.class)).H(str));
    }

    public static boolean t(GroupInfo groupInfo) {
        return k(groupInfo) == EnumGroupState.OFFLINE;
    }

    public static boolean u(String str) {
        return t(((GroupRepository) s7.b.a(u10.a.g(), GroupRepository.class)).H(str));
    }

    public static boolean v(GroupInfo groupInfo) {
        IoTSubDevice ioTSubDevice;
        List<EnumTRVState> trvStates;
        if (groupInfo == null) {
            return false;
        }
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        Iterator<String> it = groupInfo.getThingNames().iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(ac0.a.h(it.next()));
            if (baseALIoTDeviceS1 == null || !baseALIoTDeviceS1.isEnergy() || baseALIoTDeviceS1.getLocalIoTDevice() == null || (ioTSubDevice = (IoTSubDevice) baseALIoTDeviceS1.getLocalIoTDevice()) == null || (trvStates = ioTSubDevice.getTrvStates()) == null || !trvStates.contains(EnumTRVState.SHUTDOWN)) {
                return false;
            }
        }
        return true;
    }

    public static boolean w(String str) {
        return v(((GroupRepository) s7.b.a(u10.a.g(), GroupRepository.class)).H(str));
    }

    public static boolean x(GroupInfo groupInfo) {
        Map<String, Object> stateDesired;
        if (groupInfo == null || (stateDesired = groupInfo.getStateDesired()) == null) {
            return false;
        }
        Object obj = stateDesired.get("on");
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    public static boolean y(DeviceContext deviceContext) {
        if (deviceContext == null || !DeviceRegistry.SmartPlug.KS230.equals(deviceContext.getModel()) || deviceContext.getDeviceCheckState() == null) {
            return false;
        }
        return deviceContext.getDeviceCheckState().intValue() == 1 || deviceContext.getDeviceCheckState().intValue() == 2;
    }

    public static boolean z(String str) {
        return k(((GroupRepository) s7.b.a(u10.a.g(), GroupRepository.class)).H(str)) == EnumGroupState.EMPTY;
    }
}
