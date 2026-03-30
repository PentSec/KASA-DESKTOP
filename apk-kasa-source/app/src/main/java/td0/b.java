package td0;

import ae.f;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.d;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.region.DeviceRegionResolver;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.common.ClassADeviceState;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.NetworkType;
import com.tplinkra.iot.devices.common.OnboardingSource;
import com.tplinkra.iot.devices.common.OnboardingStatus;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import com.tplinkra.iot.devices.slot.impl.SlotInfo;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.router.iotrouter.IOTRouterDeviceHelper;
import java.security.AccessController;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import x7.i;

/* JADX INFO: compiled from: DeviceUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f90087a = "b";

    /* JADX INFO: compiled from: DeviceUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f90088a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f90088a = iArr;
            try {
                iArr[DeviceType.SMART_BULB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90088a[DeviceType.SMART_SWITCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90088a[DeviceType.SMART_PLUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f90088a[DeviceType.SMART_PLUG_MINI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f90088a[DeviceType.SMART_DIMMER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f90088a[DeviceType.IP_CAMERA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static boolean A(DeviceContext deviceContext) {
        return deviceContext.getOnboardingStatus() != null && deviceContext.getOnboardingStatus() == OnboardingStatus.CONFIGURED;
    }

    public static boolean B(DeviceContext deviceContext) {
        if (deviceContext == null || org.apache.commons.lang.b.d(deviceContext.isBoundToCloud())) {
            return true;
        }
        if (y(deviceContext)) {
            List<DeviceContext> childDevices = deviceContext.getChildDevices();
            if (childDevices == null || childDevices.isEmpty()) {
                return d0(deviceContext);
            }
            Iterator<DeviceContext> it = childDevices.iterator();
            while (it.hasNext()) {
                if (d0(it.next())) {
                    return true;
                }
            }
        }
        return d0(deviceContext);
    }

    public static boolean C(DeviceContext deviceContext) {
        return "IOT.SMARTBULB".equals(deviceContext.getDeviceType()) || "IOT.SMARTPLUGSWITCH".equals(deviceContext.getDeviceType()) || "KC200(EU)".equals(deviceContext.getDeviceModel()) || DeviceRegistry.IPCamera.KC100.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC115.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KD110.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.EC70.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.EC71.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC410S.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC411S.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC105.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.EC60.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC400.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC401.equals(deviceContext.getModel());
    }

    public static boolean D(DeviceContext deviceContext) {
        if (deviceContext == null || !DeviceRegistry.SmartPlug.KS230.equals(deviceContext.getModel()) || deviceContext.getDeviceCheckState() == null) {
            return false;
        }
        return deviceContext.getDeviceCheckState().intValue() == 1 || deviceContext.getDeviceCheckState().intValue() == 2;
    }

    public static boolean E(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return DeviceType.getDeviceTypeFrom(deviceContext) == DeviceType.SMART_DIMMER || DeviceRegistry.SmartPlug.KP405.equalsIgnoreCase(deviceContext.getModel());
    }

    public static boolean F(DeviceContext deviceContext) {
        return (deviceContext == null || deviceContext.getOnboardingSource() == null || deviceContext.getOnboardingSource() != OnboardingSource.GOOGLE) ? false : true;
    }

    public static boolean G(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return T(deviceContext) || S(deviceContext);
    }

    private static boolean H(DeviceContext deviceContext) {
        return (deviceContext != null && "IOT.RANGEEXTENDER.SMARTPLUG".equals(deviceContext.getDeviceType())) || (deviceContext != null && deviceContext.getVirtualDevices() != null && !deviceContext.getVirtualDevices().isEmpty());
    }

    public static boolean I(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return DeviceRegistry.SmartPlug.HS300.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.KP303.equals(deviceContext.getModel());
    }

    public static boolean J(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return Utils.O(deviceContext.getKlap(), false);
    }

    public static boolean K(DeviceContext deviceContext) {
        return deviceContext != null && DeviceRegistry.SmartPlug.KP115.equals(deviceContext.getModel()) && (DeviceRegionResolver.isRegionMatch(deviceContext, "UK") || DeviceRegionResolver.isRegionMatch(deviceContext, "EU") || DeviceRegionResolver.isRegionMatch(deviceContext, "AU"));
    }

    private static boolean L(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                if (str.startsWith(str2.substring(0, 15)) && Math.abs(Long.parseLong(str.substring(15, 17), 16) - Long.parseLong(str2.substring(15, 17), 16)) <= 5) {
                    r.e(f90087a, str + " and " + str2 + "'s hex value is within 5");
                    return true;
                }
            } catch (Exception unused) {
                r.b(f90087a, "isMacAddressWithinRange exception...");
            }
        }
        return false;
    }

    public static boolean M(DeviceContext deviceContext) {
        LightDeviceState lightDeviceState;
        return deviceContext != null && N(deviceContext) && (deviceContext.getDeviceState() instanceof LightDeviceState) && (lightDeviceState = (LightDeviceState) e(deviceContext, LightDeviceState.class)) != null && lightDeviceState.getIsVariableColorTemp() != null && lightDeviceState.getIsVariableColorTemp().intValue() >= 1;
    }

    public static boolean N(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return DeviceRegistry.Light.KL400L5.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.Light.KL400L10.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.Light.KL400L20.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.Light.KL420L5.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.Light.KL420L10.equalsIgnoreCase(deviceContext.getModel());
    }

    public static boolean O(DeviceContext deviceContext) {
        return deviceContext != null && m(deviceContext, "traits.devices.LightStripLightingEffects") && (DeviceRegistry.Light.KL400L5.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.Light.KL400L10.equalsIgnoreCase(deviceContext.getModel()));
    }

    public static boolean P(DeviceContext deviceContext) {
        LightDeviceState lightDeviceState;
        if (deviceContext == null || !N(deviceContext) || !(deviceContext.getDeviceState() instanceof LightDeviceState) || (lightDeviceState = (LightDeviceState) e(deviceContext, LightDeviceState.class)) == null) {
            return false;
        }
        return lightDeviceState.getIsVariableColorTemp() == null || lightDeviceState.getIsVariableColorTemp().intValue() < 1;
    }

    public static boolean Q(@Nullable DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        if (deviceContext.isParent() != null) {
            return deviceContext.isParent().booleanValue();
        }
        List<DeviceContext> childDevices = deviceContext.getChildDevices();
        return (childDevices == null || childDevices.isEmpty()) ? false : true;
    }

    public static boolean R(Context context) {
        DeviceContext routerDevice = i.u().c().getRouterDevice();
        return routerDevice != null && new d(routerDevice).a();
    }

    public static boolean S(DeviceContext deviceContext) {
        if (deviceContext != null && deviceContext.getModel() != null) {
            if (DeviceRegistry.IPCamera.KC105.equalsIgnoreCase(deviceContext.getModel())) {
                if (DeviceRegionResolver.isRegionMatch(deviceContext, "US")) {
                    return false;
                }
                return nb.d.c(deviceContext, "2.0");
            }
            if (DeviceRegistry.IPCamera.KC115.equalsIgnoreCase(deviceContext.getModel())) {
                if (DeviceRegionResolver.isRegionMatch(deviceContext, "US")) {
                    return false;
                }
                return nb.d.c(deviceContext, "3.0");
            }
            if (DeviceRegistry.IPCamera.KD110.equalsIgnoreCase(deviceContext.getModel())) {
                return nb.d.c(deviceContext, "2.0");
            }
            if (DeviceRegistry.IPCamera.EC60.equalsIgnoreCase(deviceContext.getModel())) {
                return nb.d.b(deviceContext, "3.0");
            }
            if (DeviceRegistry.IPCamera.EC70.equalsIgnoreCase(deviceContext.getModel())) {
                return nb.d.b(deviceContext, "3.0");
            }
            if (DeviceRegistry.IPCamera.EC71.equalsIgnoreCase(deviceContext.getModel())) {
                return nb.d.b(deviceContext, "3.0");
            }
        }
        return false;
    }

    public static boolean T(DeviceContext deviceContext) {
        if (deviceContext == null || deviceContext.getModel() == null) {
            return false;
        }
        return DeviceRegistry.IPCamera.KC400.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC401.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC410S.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC411S.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC420WS.equalsIgnoreCase(deviceContext.getModel());
    }

    public static boolean U(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return DeviceRegistry.IPCamera.KC400.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC401.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC410S.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC411S.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.KC420WS.equals(deviceContext.getModel()) || ((DeviceRegistry.IPCamera.EC60.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.EC70.equals(deviceContext.getModel()) || DeviceRegistry.IPCamera.EC71.equals(deviceContext.getModel())) && nb.d.c(deviceContext, "4.0"));
    }

    public static boolean V(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return DeviceRegistry.IPCamera.KD110.equalsIgnoreCase(deviceContext.getModel());
    }

    public static boolean W(DeviceContext deviceContext) {
        return (deviceContext == null || deviceContext.getDeviceNewFeature() == null || !org.apache.commons.lang.b.d(deviceContext.getDeviceNewFeature().getSupportDetectionActivityZone())) ? false : true;
    }

    public static boolean X(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return m(deviceContext, "traits.devices.LightStripLightingEffects") || f.l(deviceContext);
    }

    public static boolean Y(DeviceContext deviceContext) {
        return (deviceContext == null || deviceContext.getDeviceNewFeature() == null || !org.apache.commons.lang.b.d(deviceContext.getDeviceNewFeature().getSupportMotorRectify())) ? false : true;
    }

    public static boolean Z(DeviceContext deviceContext) {
        return (deviceContext == null || deviceContext.getModel() == null || !DeviceRegistry.IPCamera.KC420WS.equalsIgnoreCase(deviceContext.getModel())) ? false : true;
    }

    public static boolean a(DeviceContext deviceContext) {
        if ("IOT.ROUTER".equalsIgnoreCase(deviceContext.getDeviceType()) || DeviceRegistry.IOT_CAMERA.equalsIgnoreCase(deviceContext.getDeviceType()) || DeviceRegistry.IOT_HUB.equalsIgnoreCase(deviceContext.getDeviceType()) || g0(deviceContext)) {
            return false;
        }
        if ("IOT.SMARTBULB".equalsIgnoreCase(deviceContext.getDeviceType())) {
            return (DeviceRegistry.Light.KL430.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.Light.KL400L5.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.Light.KL400L10.equalsIgnoreCase(deviceContext.getModel()) || DeviceRegistry.Light.KL420L5.equalsIgnoreCase(deviceContext.getModel())) ? false : true;
        }
        return true;
    }

    public static boolean a0(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return DeviceRegistry.SmartPlug.KS220M.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.ES20M.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.KS200M.equals(deviceContext.getModel());
    }

    public static boolean b(DeviceContext deviceContext) {
        if (c(deviceContext)) {
            return TextUtils.isEmpty(deviceContext.getPassword());
        }
        return false;
    }

    public static boolean b0(DeviceContext deviceContext) {
        return (deviceContext == null || deviceContext.getDeviceNewFeature() == null || !Utils.O(deviceContext.getDeviceNewFeature().getSupportUpnp(), false)) ? false : true;
    }

    public static boolean c(DeviceContext deviceContext) {
        return "IOT.RANGEEXTENDER.SMARTPLUG".equalsIgnoreCase(deviceContext.getDeviceType()) || DeviceRegistry.IOT_CAMERA.equalsIgnoreCase(deviceContext.getDeviceType()) || DeviceRegistry.IOT_HUB.equalsIgnoreCase(deviceContext.getDeviceType());
    }

    public static boolean c0(DeviceContext deviceContext) {
        return (deviceContext == null || deviceContext.getOnboardingSource() == null || (deviceContext.getOnboardingSource() != OnboardingSource.APPLE && deviceContext.getOnboardingSource() != OnboardingSource.AMAZON && deviceContext.getOnboardingSource() != OnboardingSource.GOOGLE && deviceContext.getOnboardingSource() != OnboardingSource.TP_LINK)) ? false : true;
    }

    @Nullable
    public static DeviceContext d(@Nullable DeviceContext deviceContext, String str) {
        if (deviceContext == null) {
            return null;
        }
        if (H(deviceContext) && deviceContext.getVirtualDevices() != null) {
            Iterator<Map.Entry<String, ? extends DeviceContext>> it = deviceContext.getVirtualDevices().entrySet().iterator();
            while (it.hasNext()) {
                DeviceContext value = it.next().getValue();
                if (m(value, str)) {
                    return value;
                }
            }
        } else if (m(deviceContext, str)) {
            return deviceContext;
        }
        return null;
    }

    private static boolean d0(DeviceContext deviceContext) {
        String deviceAlias = deviceContext.getDeviceAlias();
        if (deviceAlias.length() == 0) {
            return false;
        }
        switch (a.f90088a[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()]) {
            case 1:
                if (deviceAlias.toLowerCase().startsWith("TP-LINK_Smart Bulb_".toLowerCase()) || deviceAlias.toLowerCase().startsWith("TP-LINK_Light Strip_".toLowerCase())) {
                }
                break;
            case 2:
                if (deviceAlias.toLowerCase().startsWith("TP-LINK_Smart Switch_".toLowerCase()) || deviceAlias.toLowerCase().startsWith("TP-LINK_HS210_".toLowerCase())) {
                }
                break;
            case 3:
                if (deviceAlias.toLowerCase().startsWith("Kasa_Smart Plug_".toLowerCase()) || deviceAlias.toLowerCase().startsWith("TP-LINK_Smart Plug_".toLowerCase()) || deviceAlias.toLowerCase().startsWith("TP-LINK_Power Strip_".toLowerCase()) || deviceAlias.toLowerCase().startsWith("TP-LINK_Smart Dimmer_".toLowerCase())) {
                }
                break;
            case 4:
                if (deviceAlias.toLowerCase().startsWith("TP-LINK_Smart Plug_".toLowerCase()) || deviceAlias.toLowerCase().startsWith("TP-LINK_Power Strip_".toLowerCase())) {
                }
                break;
            case 5:
                if (deviceAlias.toLowerCase().startsWith("TP-LINK_Smart Dimmer_".toLowerCase())) {
                }
                break;
            case 6:
                if (deviceAlias.toLowerCase().startsWith("Kasa_Cam_".toLowerCase())) {
                }
                break;
        }
        return false;
    }

    @Nullable
    public static <T extends DeviceState> T e(@Nullable DeviceContext deviceContext, Class<T> cls) {
        if (deviceContext == null || deviceContext.getDeviceState() == null) {
            return null;
        }
        try {
            T t11 = (T) deviceContext.getDeviceState();
            if (cls.isInstance(t11)) {
                return t11;
            }
            return null;
        } catch (ClassCastException e11) {
            r.b(f90087a, Log.getStackTraceString(e11));
            return null;
        }
    }

    public static boolean e0(DeviceContext deviceContext) {
        return deviceContext != null && (NetworkType.ZIGBEE.equals(deviceContext.getNetworkType()) || NetworkType.ZIGBEE_GENERIC.equals(deviceContext.getNetworkType()) || NetworkType.ZWAVE_IP.equals(deviceContext.getNetworkType()) || NetworkType.ZWAVE_OPEN.equals(deviceContext.getNetworkType()));
    }

    @Nullable
    public static <T extends DeviceState> T f(@Nullable DeviceContext deviceContext, Class<T> cls, String str) {
        T t11 = (T) e(deviceContext, cls);
        return t11 == null ? (T) k(deviceContext, cls, str) : t11;
    }

    public static boolean f0(DeviceContext deviceContext) {
        return (deviceContext == null || deviceContext.getHardwareVersion() == null || !deviceContext.getHardwareVersion().startsWith("1.")) ? false : true;
    }

    @Nullable
    public static <T extends DeviceState> T g(@Nullable DeviceContext deviceContext, String str) {
        DeviceState deviceState;
        DeviceState deviceState2;
        if (deviceContext == null) {
            return null;
        }
        if (H(deviceContext) && deviceContext.getVirtualDevices() != null) {
            Iterator<Map.Entry<String, ? extends DeviceContext>> it = deviceContext.getVirtualDevices().entrySet().iterator();
            while (it.hasNext()) {
                DeviceContext value = it.next().getValue();
                if (m(value, str) && (deviceState2 = value.getDeviceState()) != null) {
                    return (T) e(value, deviceState2.getClass());
                }
            }
        } else if (m(deviceContext, str) && (deviceState = deviceContext.getDeviceState()) != null) {
            return (T) e(deviceContext, deviceState.getClass());
        }
        return null;
    }

    public static boolean g0(DeviceContext deviceContext) {
        return (deviceContext == null || deviceContext.getParentDeviceContext() == null || !"IOT.ROUTER".equals(deviceContext.getParentDeviceContext().getDeviceType())) ? false : true;
    }

    public static String h(String str) {
        if (com.tplink.common.i.j(str)) {
            return "";
        }
        String[] strArrSplit = str.split(SSLClient.WHITE_SPACE);
        return (strArrSplit == null || strArrSplit.length <= 0) ? str : strArrSplit[0];
    }

    public static boolean h0(String str, String str2) {
        return L(c.s(str), c.s(str2));
    }

    @Nullable
    public static DeviceContext i(DeviceContext deviceContext) {
        if (deviceContext == null || deviceContext.getParentDeviceContext() == null) {
            return null;
        }
        return deviceContext.getParentDeviceContext();
    }

    public static boolean i0(DeviceContext deviceContext) {
        return deviceContext != null && (DeviceRegistry.SmartPlug.HS107.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.HS300.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.KP303.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.KP200.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.KP400.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.EP40.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.EP40A.equals(deviceContext.getModel()));
    }

    @Nullable
    public static String j(DeviceContext deviceContext) {
        DeviceContext deviceContextI = i(deviceContext);
        if (deviceContextI == null) {
            return null;
        }
        return deviceContextI.getDeviceId();
    }

    public static boolean j0(DeviceContext deviceContext) {
        return "KC200(EU)".equals(deviceContext.getDeviceModel());
    }

    @Nullable
    public static <T extends DeviceState> T k(@Nullable DeviceContext deviceContext, Class<T> cls, String str) {
        if (deviceContext == null || deviceContext.getVirtualDevices() == null) {
            return null;
        }
        try {
            return (T) e(deviceContext.getVirtualDevices().get(str), cls);
        } catch (ClassCastException e11) {
            r.b(f90087a, Log.getStackTraceString(e11));
            return null;
        }
    }

    public static boolean k0(DeviceContext deviceContext) {
        if (!DeviceRegistry.IOT_CAMERA.equals(deviceContext.getDeviceType()) || TextUtils.isEmpty(deviceContext.getSoftwareVersion())) {
            return false;
        }
        if (DeviceRegistry.IPCamera.KC110.equals(deviceContext.getModel())) {
            return nb.c.b(deviceContext, "2.2.26");
        }
        return true;
    }

    public static boolean l(DeviceContext deviceContext, List<String> list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        Iterator<String> it = list.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (m(deviceContext, it.next())) {
                i11++;
            }
        }
        return list.size() == i11;
    }

    public static boolean l0(DeviceContext deviceContext) {
        if (!DeviceRegistry.IOT_CAMERA.equals(deviceContext.getDeviceType()) || TextUtils.isEmpty(deviceContext.getSoftwareVersion())) {
            return false;
        }
        if (DeviceRegistry.IPCamera.KC200.equals(deviceContext.getModel())) {
            return nb.c.b(deviceContext, "2.2.6");
        }
        if (DeviceRegistry.IPCamera.KC120.equals(deviceContext.getModel())) {
            return nb.c.b(deviceContext, "2.2.8");
        }
        return true;
    }

    public static boolean m(DeviceContext deviceContext, String str) {
        if (deviceContext == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String strA = DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion());
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        return lb.a.INSTANCE.b(strA, deviceContext.getDeviceType(), str);
    }

    public static DeviceContext m0(@NonNull List<SlotInfo> list, @NonNull DeviceContext deviceContext) {
        ClassADeviceState classADeviceState = (ClassADeviceState) e(deviceContext, ClassADeviceState.class);
        if (classADeviceState != null) {
            Map<String, Integer> childSlotsInfo = classADeviceState.getChildSlotsInfo();
            if (childSlotsInfo == null) {
                childSlotsInfo = new HashMap<>();
            }
            for (SlotInfo slotInfo : list) {
                childSlotsInfo.put(slotInfo.getDeviceId(), slotInfo.getHwSlotIndex());
            }
            classADeviceState.setChildSlotsInfo(childSlotsInfo);
        }
        return deviceContext;
    }

    public static boolean n(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR);
        arrayList.add(DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK);
        arrayList.add(DeviceRegistry.IOT_CAMERA);
        return !i.u().c().A(arrayList).isEmpty();
    }

    public static void n0(DeviceContext deviceContext) {
        if (c(deviceContext)) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
            deviceContextImpl.setUsername("admin");
            deviceContextImpl.setPassword("admin");
        }
    }

    public static boolean o(Context context) {
        if (AccessController.getContext() == null) {
            return false;
        }
        Iterator<DeviceContext> it = i.u().c().getSavedDevices().iterator();
        while (it.hasNext()) {
            if ("IOT.ROUTER".equals(it.next().getDeviceType())) {
                return true;
            }
        }
        return false;
    }

    public static boolean p(DeviceContext deviceContext) {
        return deviceContext.getOnboardingSource() != null && deviceContext.getOnboardingSource() == OnboardingSource.AMAZON;
    }

    public static boolean q(DeviceContext deviceContext) {
        if (deviceContext == null || deviceContext.getDeviceState() == null) {
            return false;
        }
        new IOTRouterDeviceHelper().isAnyDeviceControlInProgress(deviceContext.getDeviceState());
        return false;
    }

    public static boolean r(DeviceContext deviceContext) {
        if (deviceContext == null || deviceContext.getDeviceState() == null) {
            return false;
        }
        new IOTRouterDeviceHelper().isAnyDeviceControlTimeout(deviceContext.getDeviceState());
        return false;
    }

    public static boolean s(@Nullable DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        if (deviceContext.getModel() == null || !(deviceContext.getModel().equalsIgnoreCase(DeviceRegistry.SmartPlug.HS220) || deviceContext.getModel().equalsIgnoreCase(DeviceRegistry.SmartPlug.KP405) || deviceContext.getModel().equalsIgnoreCase(DeviceRegistry.SmartPlug.KS220M) || deviceContext.getModel().equalsIgnoreCase(DeviceRegistry.SmartPlug.ES20M) || deviceContext.getModel().equalsIgnoreCase(DeviceRegistry.SmartPlug.KS230) || deviceContext.getModel().equalsIgnoreCase(DeviceRegistry.SmartPlug.KS220))) {
            return nb.b.a(deviceContext).a(deviceContext, "SUPPORTS_AUTO_WHITE_MODE");
        }
        return false;
    }

    public static boolean t(DeviceContext deviceContext) {
        return (deviceContext != null && (DeviceRegistry.SmartPlug.KS200.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.KS220.equals(deviceContext.getModel()))) || DeviceRegistry.SmartPlug.EP40A.equals(deviceContext.getModel());
    }

    public static boolean u(AddDeviceViewType addDeviceViewType) {
        return AddDeviceViewType.DEViCE_SMART_SWITCH_KS200 == addDeviceViewType || AddDeviceViewType.DEViCE_SMART_DIMMER_KS220 == addDeviceViewType || AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A == addDeviceViewType;
    }

    public static boolean v(DeviceContext deviceContext) {
        return (deviceContext == null || deviceContext.getDeviceNewFeature() == null || deviceContext.getDeviceNewFeature().getSupportMicrophoneAdjustment() == null || !deviceContext.getDeviceNewFeature().getSupportMicrophoneAdjustment().booleanValue()) ? false : true;
    }

    public static boolean w(DeviceContext deviceContext) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) e(deviceContext, CameraDeviceState.class);
        if (cameraDeviceState != null) {
            return org.apache.commons.lang.b.d(cameraDeviceState.getUpdating());
        }
        return false;
    }

    public static boolean x(DeviceContext deviceContext) {
        return DeviceFactory.isChildDevice(deviceContext);
    }

    public static boolean y(@Nullable DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        if (Q(deviceContext) || (TextUtils.isEmpty(j(deviceContext)) ^ true)) {
            return DeviceFactory.isClassAParentDevice(deviceContext) || DeviceFactory.isClassAChildDevice(deviceContext);
        }
        return false;
    }

    public static boolean z(@Nullable DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return DeviceFactory.isClassBParentDevice(deviceContext) || DeviceFactory.isClassBChildDevice(deviceContext);
    }
}
