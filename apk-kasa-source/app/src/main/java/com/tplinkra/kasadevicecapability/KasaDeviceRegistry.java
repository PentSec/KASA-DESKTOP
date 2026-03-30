package com.tplinkra.kasadevicecapability;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.devicecapability.actions.Action;
import com.tplinkra.devicecapability.traits.Trait;
import com.tplinkra.devicecapability.triggers.Trigger;
import com.tplinkra.devicecapability.triggers.Triggers;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.kasadevicecapability.exceptions.KasaDeviceException;
import com.tplinkra.kasadevicecapability.exceptions.KasaDeviceGeneralException;
import com.tplinkra.kasadevicecapability.model.KasaDevice;
import com.tplinkra.kasadevicecapability.model.internal.Attributes;
import com.tplinkra.kasadevicecapability.model.internal.DeviceMeta;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class KasaDeviceRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SDKLogger f73160a = SDKLogger.v(KasaDeviceRegistry.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Set<KasaDevice> f73161b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Set<KasaDevice> f73162c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map<String, List<KasaDevice>> f73163d = new HashMap();

    static {
        d();
    }

    public static Boolean a(String str, String str2, String str3) {
        boolean zH0 = Utils.h0(str);
        Integer numValueOf = Integer.valueOf(ErrorConstants.IOT_FAILED_TO_INITIALIZE_CAPABILITIES);
        if (zH0 || Utils.h0(str2)) {
            throw new KasaDeviceException(numValueOf, "Failed to initialize capabilities : device model/type is empty.");
        }
        Map<String, List<KasaDevice>> capabilityToDevicesMap = getCapabilityToDevicesMap();
        if (capabilityToDevicesMap == null || capabilityToDevicesMap.isEmpty()) {
            throw new KasaDeviceException(numValueOf, "KasaDevice capability map not initialized.");
        }
        Iterator<KasaDevice> it = capabilityToDevicesMap.get(str3).iterator();
        while (it.hasNext()) {
            DeviceMeta meta = it.next().getMeta();
            if (meta != null && Utils.k0(meta.getModel()) && Utils.k0(meta.getDeviceType())) {
                String model = meta.getModel();
                String deviceType = meta.getDeviceType();
                if (str.equals(model) && str2.equals(deviceType)) {
                    return Boolean.TRUE;
                }
            }
        }
        return Boolean.FALSE;
    }

    public static List<DeviceContextImpl> b(List<DeviceContextImpl> list, String str) {
        SmartDevice smartDeviceResolve;
        if (str == null || Utils.h0(str) || list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DeviceContextImpl deviceContextImpl : list) {
            try {
                smartDeviceResolve = DeviceFactory.resolve(deviceContextImpl);
            } catch (Exception e11) {
                if (!(e11 instanceof UnknownDeviceException)) {
                    throw new KasaDeviceGeneralException(e11.getMessage());
                }
                f73160a.k("Device " + deviceContextImpl.getModel() + " not supported by client. Please add to device config if required.");
                smartDeviceResolve = null;
            }
            if (smartDeviceResolve != null) {
                List<DeviceContext> listResolveVirtualDevices = DeviceFactory.resolve(deviceContextImpl).resolveVirtualDevices(deviceContextImpl);
                if (listResolveVirtualDevices != null && listResolveVirtualDevices.size() > 0) {
                    for (DeviceContext deviceContext : listResolveVirtualDevices) {
                        if (a(DeviceFactory.getModel(deviceContext), deviceContext.getDeviceType(), str).booleanValue()) {
                            arrayList.add((DeviceContextImpl) deviceContext.m129clone());
                        }
                    }
                } else if (a(DeviceFactory.getModel(deviceContextImpl), deviceContextImpl.getDeviceType(), str).booleanValue()) {
                    arrayList.add(deviceContextImpl);
                }
            }
        }
        return arrayList;
    }

    public static KasaDevice c(String str, String str2, String str3) {
        if (str.equals("devices.types.Scene")) {
            for (KasaDevice kasaDevice : f73161b) {
                if (kasaDevice.getType().equals("devices.types.Scene")) {
                    return kasaDevice;
                }
            }
            return null;
        }
        if (Utils.h0(str) || Utils.h0(str2) || Utils.h0(str3)) {
            f73160a.m("Failed to retrieve Kasa Device since one of deviceType/model/hardwareVersion is null.");
            return null;
        }
        for (KasaDevice kasaDevice2 : getKasaDevices()) {
            DeviceMeta meta = kasaDevice2.getMeta();
            if (meta != null && meta.getDeviceType().equals(str) && meta.getModel().equals(str2) && meta.getHardwareVersion().equals(str3)) {
                return kasaDevice2;
            }
        }
        return null;
    }

    private static void d() {
        KasaDevice kasaDeviceB = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS100).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73172d, KasaDeviceTraits.f73171c)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB2 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS100_V2).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB3 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS100_V2).e("4.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB4 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS103).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB5 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS103).e("2.1").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB6 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS103).e("3.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB7 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS103).e("5.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB8 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS105).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB9 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS105).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB10 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS105).e("2.1").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB11 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS105).e("3.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB12 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS105).e("3.3").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB13 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS105).e("4.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB14 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS105).e("5.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB15 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS105).e("6.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice.Builder builderF = KasaDevice.a().f("devices.types.Outlet");
        DeviceMeta.Builder builderE = DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS110).e("1.0");
        Attributes.Builder builderA = Attributes.a();
        Boolean bool = Boolean.TRUE;
        KasaDevice kasaDeviceB16 = builderF.c(builderE.b(builderA.c(bool).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73170b, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB17 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS110_V2).e("2.0").b(Attributes.a().c(bool).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73170b, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB18 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS110_V2).e("4.0").b(Attributes.a().c(bool).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73170b, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB19 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS107).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB20 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS300).e("1.0").b(Attributes.a().c(bool).b(">=1.0.19").a()).c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73170b, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB21 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS300).e("2.0").b(Attributes.a().c(bool).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73170b, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB22 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS100_V2).e("2.1").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB23 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS110_V2).e("2.1").b(Attributes.a().c(bool).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73170b, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB24 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KP100).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB25 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KP100).e("3.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB26 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KP200).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB27 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KP200).e("3.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB28 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KP400).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB29 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KP400).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB30 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KP400).e("3.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB31 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.EP40A).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB32 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KP401).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB33 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KP405).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73176h, KasaDeviceTraits.f73177i, KasaDeviceTraits.f73178j)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB34 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KP303).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB35 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KP303).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB36 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS100_V2).e("4.1").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB37 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS110_V2).e("4.1").b(Attributes.a().c(bool).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73170b, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB38 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KP105).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB39 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KP105).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB40 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KP115).e("1.0").b(Attributes.a().c(bool).b(">=1.0.3").a()).c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73170b, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB41 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KP125).e("1.0").b(Attributes.a().c(bool).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73170b, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB42 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.EP25).e("1.0").b(Attributes.a().c(bool).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73170b, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB43 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.EP10).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73173e, KasaDeviceTraits.f73172d, KasaDeviceTraits.f73174f)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB44 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.EP40).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73171c, KasaDeviceTraits.f73172d)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB45 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS200).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73173e, KasaDeviceTraits.f73175g, KasaDeviceTraits.f73174f)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB46 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS200_V2).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73173e, KasaDeviceTraits.f73174f)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB47 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS200_V2).e("3.0").c()).d(Arrays.asList(KasaDeviceTraits.f73173e, KasaDeviceTraits.f73174f)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB48 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS200_V2).e("4.0").c()).d(Arrays.asList(KasaDeviceTraits.f73173e, KasaDeviceTraits.f73174f)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB49 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS200_V2).e("5.0").c()).d(Arrays.asList(KasaDeviceTraits.f73173e, KasaDeviceTraits.f73174f)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB50 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.ES10).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73173e, KasaDeviceTraits.f73175g, KasaDeviceTraits.f73174f)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB51 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.ES10).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73173e, KasaDeviceTraits.f73175g, KasaDeviceTraits.f73174f)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB52 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS210).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73173e, KasaDeviceTraits.f73174f)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB53 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS210).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73173e, KasaDeviceTraits.f73174f)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB54 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS210).e("3.0").c()).d(Arrays.asList(KasaDeviceTraits.f73173e, KasaDeviceTraits.f73174f)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB55 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS220).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73176h, KasaDeviceTraits.f73177i, KasaDeviceTraits.f73178j)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB56 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS220).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73176h, KasaDeviceTraits.f73177i, KasaDeviceTraits.f73178j)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB57 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.HS220).e("3.0").c()).d(Arrays.asList(KasaDeviceTraits.f73176h, KasaDeviceTraits.f73177i, KasaDeviceTraits.f73178j)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB58 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KS200M).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73173e, KasaDeviceTraits.f73174f)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB59 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KS220M).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73176h, KasaDeviceTraits.f73177i, KasaDeviceTraits.f73178j)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB60 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.ES20M).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73176h, KasaDeviceTraits.f73177i, KasaDeviceTraits.f73178j)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB61 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KS230).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73176h, KasaDeviceTraits.f73177i, KasaDeviceTraits.f73178j)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB62 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KS230).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73176h, KasaDeviceTraits.f73177i, KasaDeviceTraits.f73178j)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB63 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KS220).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73176h, KasaDeviceTraits.f73177i, KasaDeviceTraits.f73178j)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB64 = KasaDevice.a().f("devices.types.Switch").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.SmartPlug.KS200).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73173e, KasaDeviceTraits.f73174f)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72601y)).b();
        KasaDevice.Builder builderF2 = KasaDevice.a().f("devices.types.Light");
        DeviceMeta.Builder builderE2 = DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.LB100).e("1.0");
        Attributes.Builder builderA2 = Attributes.a();
        Boolean bool2 = Boolean.FALSE;
        Attributes.Builder builderE3 = builderA2.c(bool2).e(Double.valueOf(8.0d));
        Double dValueOf = Double.valueOf(0.5d);
        KasaDevice kasaDeviceB65 = builderF2.c(builderE2.b(builderE3.g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73184p)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB66 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.LB110).e("1.0").b(Attributes.a().c(bool2).e(Double.valueOf(10.0d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB67 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.LB120).e("1.0").b(Attributes.a().d(6500).f(2700).c(bool2).e(Double.valueOf(10.0d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f)).b();
        KasaDevice kasaDeviceB68 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.LB130).e("1.0").b(Attributes.a().d(9000).f(2500).c(bool2).e(Double.valueOf(11.0d)).g(Double.valueOf(0.6d)).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB69 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.LB200).e("1.0").b(Attributes.a().c(bool2).e(Double.valueOf(12.0d)).g(Double.valueOf(0.4d)).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB70 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.LB230).e("1.0").b(Attributes.a().d(9000).f(2500).c(bool2).e(Double.valueOf(13.0d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB71 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL50).e("1.0").b(Attributes.a().c(bool2).e(Double.valueOf(7.0d)).g(Double.valueOf(0.2d)).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB72 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL60).e("1.0").b(Attributes.a().c(bool2).e(Double.valueOf(5.5d)).g(Double.valueOf(0.2d)).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB73 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL50B).e("1.0").b(Attributes.a().c(bool2).e(Double.valueOf(5.0d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB74 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL60B).e("1.0").b(Attributes.a().c(bool2).e(Double.valueOf(7.0d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB75 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL110).e("1.0").b(Attributes.a().c(bool2).e(Double.valueOf(10.0d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB76 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL110).e("2.0").b(Attributes.a().c(bool2).e(Double.valueOf(10.0d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB77 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL110).e("3.0").b(Attributes.a().c(bool2).e(Double.valueOf(10.0d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB78 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL110B).e("1.0").b(Attributes.a().c(bool2).e(Double.valueOf(10.0d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB79 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL110B).e("2.0").b(Attributes.a().c(bool2).e(Double.valueOf(10.0d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g)).b();
        KasaDevice kasaDeviceB80 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL120).e("1.0").b(Attributes.a().d(5000).f(2700).c(bool2).e(Double.valueOf(10.0d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f)).b();
        KasaDevice kasaDeviceB81 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL125).e("1.20").b(Attributes.a().d(6500).f(2500).c(bool2).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73186r)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB82 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL125).e("2.0").b(Attributes.a().d(6500).f(2500).c(bool2).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73186r)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB83 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL125).e("3.0").b(Attributes.a().d(6500).f(2500).c(bool2).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73186r)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB84 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL125).e("4.0").b(Attributes.a().d(6500).f(2500).c(bool2).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73186r)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB85 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL130).e("1.0").b(Attributes.a().d(9000).f(2500).c(bool2).e(Double.valueOf(10.5d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73186r)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB86 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL130).e("2.0").b(Attributes.a().d(9000).f(2500).c(bool2).e(Double.valueOf(10.5d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73186r)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB87 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL130).e("3.0").b(Attributes.a().d(9000).f(2500).c(bool2).e(Double.valueOf(10.5d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73186r)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB88 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL135).e("1.0").b(Attributes.a().d(9000).f(2500).c(bool2).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73186r)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB89 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL400L5).e("1.0").b(Attributes.a().d(9000).f(2500).c(bool2).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73186r)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB90 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL400L10).e("1.0").b(Attributes.a().d(9000).f(2500).c(bool2).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73186r)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB91 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL400L20).e("1.0").b(Attributes.a().d(9000).f(2500).c(bool2).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73186r)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB92 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL420L5).e("1.0").b(Attributes.a().d(9000).f(2500).c(bool2).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73186r)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB93 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL420L10).e("1.0").b(Attributes.a().d(9000).f(2500).c(bool2).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73186r)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB94 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL430).e("1.0").b(Attributes.a().d(9000).f(2500).c(bool2).e(Double.valueOf(25.0d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73186r)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB95 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL430).e("2.0").b(Attributes.a().d(9000).f(2500).c(bool2).e(Double.valueOf(25.0d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73185q, KasaDeviceTraits.f73186r)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB96 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL130B).e("1.0").b(Attributes.a().d(9000).f(2500).c(bool2).e(Double.valueOf(10.0d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB97 = KasaDevice.a().f("devices.types.Light").c(DeviceMeta.a().d("IOT.SMARTBULB").f(DeviceRegistry.Light.KL130B).e("2.0").b(Attributes.a().d(9000).f(2500).c(bool2).e(Double.valueOf(10.0d)).g(dValueOf).a()).c()).d(Arrays.asList(KasaDeviceTraits.f73179k, KasaDeviceTraits.f73180l, KasaDeviceTraits.f73181m, KasaDeviceTraits.f73182n, KasaDeviceTraits.f73183o, KasaDeviceTraits.f73184p, KasaDeviceTraits.f73185q)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.f72583g, Triggers.f72582f, Triggers.f72581e)).b();
        KasaDevice kasaDeviceB98 = KasaDevice.a().f("devices.types.RangeExtender").c(DeviceMeta.a().d("IOT.RANGEEXTENDER.SMARTPLUG").f(DeviceRegistry.RangeExtender.RE270K).e("1.0.0").c()).b();
        KasaDevice kasaDeviceB99 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.RangeExtender.RE270K).e("1.0.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73172d, KasaDeviceTraits.f73171c)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB100 = KasaDevice.a().f("devices.types.RangeExtender").c(DeviceMeta.a().d("IOT.RANGEEXTENDER.SMARTPLUG").f(DeviceRegistry.RangeExtender.RE370K).e("1.0.0").c()).b();
        KasaDevice kasaDeviceB101 = KasaDevice.a().f("devices.types.Outlet").c(DeviceMeta.a().d("IOT.SMARTPLUGSWITCH").f(DeviceRegistry.RangeExtender.RE370K).e("1.0.0").c()).d(Arrays.asList(KasaDeviceTraits.f73169a, KasaDeviceTraits.f73172d, KasaDeviceTraits.f73171c)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b)).b();
        KasaDevice kasaDeviceB102 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC120).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB103 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC200).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB104 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC100).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB105 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC105).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB106 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC105).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB107 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC105).e("4.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB108 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC110).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB109 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f("KC300").e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB110 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC310).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB111 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f("KC300").e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB112 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC115).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB113 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC100).e("3.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB114 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC120).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB115 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC200).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB116 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC115).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB117 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC115).e("3.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB118 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC125).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB119 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KD110).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t, KasaDeviceTraits.f73191w)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB120 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KD110).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t, KasaDeviceTraits.f73191w)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB121 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KD110).e("3.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t, KasaDeviceTraits.f73191w)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB122 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KD110).e("4.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t, KasaDeviceTraits.f73191w)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB123 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KD310).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t, KasaDeviceTraits.f73191w)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB124 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.EC60).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB125 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.EC60).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB126 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.EC60).e("3.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB127 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.EC60).e("4.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB128 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.EC70).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB129 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.EC70).e("2.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB130 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.EC70).e("3.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB131 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.EC70).e("4.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB132 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.EC71).e("4.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB133 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.EC80).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB134 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC400).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB135 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC401).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB136 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC405).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB137 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC410S).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB138 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC411S).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB139 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC420WS).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB140 = KasaDevice.a().f("devices.types.Camera").c(DeviceMeta.a().d(DeviceRegistry.IOT_CAMERA).f(DeviceRegistry.IPCamera.KC460).e("1.0").c()).d(Arrays.asList(KasaDeviceTraits.f73187s, KasaDeviceTraits.f73188t)).e(Arrays.asList(Triggers.f72577a, Triggers.f72578b, Triggers.A, Triggers.f72601y)).b();
        KasaDevice kasaDeviceB141 = KasaDevice.a().f("devices.types.Hub").c(DeviceMeta.a().d(DeviceRegistry.IOT_HUB).f(DeviceRegistry.Hub.KH300).e("1.0").c()).d(null).e(null).b();
        KasaDevice kasaDeviceB142 = KasaDevice.a().f("devices.types.Hub").c(DeviceMeta.a().d(DeviceRegistry.IOT_HUB).f(DeviceRegistry.Hub.KH310).e("1.0").c()).d(null).e(null).b();
        KasaDevice kasaDeviceB143 = KasaDevice.a().f("devices.types.Hub").c(DeviceMeta.a().d(DeviceRegistry.IOT_HUB).f(DeviceRegistry.Hub.KH330).e("1.0").c()).d(null).e(null).b();
        KasaDevice kasaDeviceB144 = KasaDevice.a().f("devices.types.Scene").d(Arrays.asList(KasaDeviceTraits.f73190v)).e(Arrays.asList(Triggers.f72577a)).b();
        g(kasaDeviceB);
        g(kasaDeviceB2);
        g(kasaDeviceB3);
        g(kasaDeviceB4);
        g(kasaDeviceB5);
        g(kasaDeviceB6);
        g(kasaDeviceB7);
        g(kasaDeviceB8);
        g(kasaDeviceB9);
        g(kasaDeviceB10);
        g(kasaDeviceB11);
        g(kasaDeviceB12);
        g(kasaDeviceB13);
        g(kasaDeviceB14);
        g(kasaDeviceB15);
        g(kasaDeviceB16);
        g(kasaDeviceB17);
        g(kasaDeviceB19);
        g(kasaDeviceB20);
        g(kasaDeviceB21);
        g(kasaDeviceB22);
        g(kasaDeviceB23);
        g(kasaDeviceB18);
        g(kasaDeviceB24);
        g(kasaDeviceB25);
        g(kasaDeviceB26);
        g(kasaDeviceB27);
        g(kasaDeviceB28);
        g(kasaDeviceB29);
        g(kasaDeviceB30);
        g(kasaDeviceB31);
        g(kasaDeviceB32);
        g(kasaDeviceB33);
        g(kasaDeviceB34);
        g(kasaDeviceB35);
        g(kasaDeviceB36);
        g(kasaDeviceB37);
        g(kasaDeviceB38);
        g(kasaDeviceB39);
        g(kasaDeviceB107);
        g(kasaDeviceB40);
        g(kasaDeviceB41);
        g(kasaDeviceB42);
        g(kasaDeviceB43);
        g(kasaDeviceB44);
        g(kasaDeviceB45);
        g(kasaDeviceB46);
        g(kasaDeviceB47);
        g(kasaDeviceB48);
        g(kasaDeviceB49);
        g(kasaDeviceB52);
        g(kasaDeviceB53);
        g(kasaDeviceB54);
        g(kasaDeviceB55);
        g(kasaDeviceB56);
        g(kasaDeviceB57);
        g(kasaDeviceB58);
        g(kasaDeviceB59);
        g(kasaDeviceB60);
        g(kasaDeviceB61);
        g(kasaDeviceB62);
        g(kasaDeviceB50);
        g(kasaDeviceB51);
        g(kasaDeviceB63);
        g(kasaDeviceB64);
        g(kasaDeviceB65);
        g(kasaDeviceB66);
        g(kasaDeviceB67);
        g(kasaDeviceB68);
        g(kasaDeviceB69);
        g(kasaDeviceB70);
        g(kasaDeviceB71);
        g(kasaDeviceB72);
        g(kasaDeviceB75);
        g(kasaDeviceB76);
        g(kasaDeviceB77);
        g(kasaDeviceB78);
        g(kasaDeviceB79);
        g(kasaDeviceB80);
        g(kasaDeviceB81);
        g(kasaDeviceB82);
        g(kasaDeviceB83);
        g(kasaDeviceB84);
        g(kasaDeviceB85);
        g(kasaDeviceB86);
        g(kasaDeviceB87);
        g(kasaDeviceB96);
        g(kasaDeviceB97);
        g(kasaDeviceB88);
        g(kasaDeviceB89);
        g(kasaDeviceB90);
        g(kasaDeviceB91);
        g(kasaDeviceB92);
        g(kasaDeviceB93);
        g(kasaDeviceB94);
        g(kasaDeviceB95);
        g(kasaDeviceB73);
        g(kasaDeviceB74);
        g(kasaDeviceB98);
        g(kasaDeviceB99);
        g(kasaDeviceB100);
        g(kasaDeviceB101);
        g(kasaDeviceB102);
        g(kasaDeviceB103);
        g(kasaDeviceB104);
        g(kasaDeviceB105);
        g(kasaDeviceB106);
        g(kasaDeviceB108);
        g(kasaDeviceB109);
        g(kasaDeviceB110);
        g(kasaDeviceB111);
        g(kasaDeviceB112);
        g(kasaDeviceB113);
        g(kasaDeviceB114);
        g(kasaDeviceB115);
        g(kasaDeviceB116);
        g(kasaDeviceB117);
        g(kasaDeviceB118);
        g(kasaDeviceB119);
        g(kasaDeviceB120);
        g(kasaDeviceB121);
        g(kasaDeviceB122);
        g(kasaDeviceB123);
        g(kasaDeviceB124);
        g(kasaDeviceB125);
        g(kasaDeviceB126);
        g(kasaDeviceB127);
        g(kasaDeviceB128);
        g(kasaDeviceB129);
        g(kasaDeviceB130);
        g(kasaDeviceB131);
        g(kasaDeviceB132);
        g(kasaDeviceB133);
        g(kasaDeviceB134);
        g(kasaDeviceB135);
        g(kasaDeviceB136);
        g(kasaDeviceB137);
        g(kasaDeviceB138);
        g(kasaDeviceB139);
        g(kasaDeviceB140);
        g(kasaDeviceB141);
        g(kasaDeviceB142);
        g(kasaDeviceB143);
        g(kasaDeviceB144);
    }

    public static boolean e(DeviceContextImpl deviceContextImpl) {
        if (deviceContextImpl == null) {
            return false;
        }
        String model = DeviceFactory.getModel(deviceContextImpl);
        if (Utils.h0(model) || Utils.h0(deviceContextImpl.getDeviceType()) || Utils.h0(deviceContextImpl.getHardwareVersion())) {
            throw new KasaDeviceGeneralException("The model, type or hardware version is empty for device : " + deviceContextImpl.getDeviceModel());
        }
        KasaDevice kasaDeviceC = c(deviceContextImpl.getDeviceType(), model, deviceContextImpl.getHardwareVersion());
        if (kasaDeviceC == null) {
            return false;
        }
        return Boolean.valueOf(f73162c.contains(kasaDeviceC)).booleanValue();
    }

    public static void f(String str, KasaDevice kasaDevice) {
        List<KasaDevice> arrayList = f73163d.containsKey(str) ? f73163d.get(str) : new ArrayList<>();
        arrayList.add(kasaDevice);
        f73163d.put(str, arrayList);
    }

    private static void g(KasaDevice kasaDevice) {
        if (kasaDevice == null) {
            return;
        }
        f73161b.add(kasaDevice);
        f73162c.add(kasaDevice);
        List<Trait> traits = kasaDevice.getTraits();
        if (!Utils.i0(traits)) {
            for (Trait trait : traits) {
                f(trait.getId(), kasaDevice);
                List<Action> actions = trait.getActions();
                if (!Utils.i0(actions)) {
                    Iterator<Action> it = actions.iterator();
                    while (it.hasNext()) {
                        f(it.next().getId(), kasaDevice);
                    }
                }
            }
        }
        List<Trigger> triggers = kasaDevice.getTriggers();
        if (Utils.i0(triggers)) {
            return;
        }
        Iterator<Trigger> it2 = triggers.iterator();
        while (it2.hasNext()) {
            f(it2.next().getId(), kasaDevice);
        }
    }

    public static Map<String, List<KasaDevice>> getCapabilityToDevicesMap() {
        return f73163d;
    }

    public static Set<KasaDevice> getFilteredKasaDevices() {
        return f73162c;
    }

    public static Set<KasaDevice> getKasaDevices() {
        return f73161b;
    }
}
