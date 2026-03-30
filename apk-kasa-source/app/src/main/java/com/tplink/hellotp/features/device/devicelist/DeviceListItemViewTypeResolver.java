package com.tplink.hellotp.features.device.devicelist;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.devicelist.item.groups.MixGroupsListItemViewModel;
import com.tplink.hellotp.features.device.devicelisttapo.TapoDeviceListItemViewModel;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
class DeviceListItemViewTypeResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<com.tplink.hellotp.features.device.a, Integer> f14978a = new HashMap<com.tplink.hellotp.features.device.a, Integer>() { // from class: com.tplink.hellotp.features.device.devicelist.DeviceListItemViewTypeResolver.1
        {
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", null), Integer.valueOf(j.view_device_sp_item));
            com.tplink.hellotp.features.device.a aVar = new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", null);
            int i11 = j.view_device_lb_item;
            put(aVar, Integer.valueOf(i11));
            com.tplink.hellotp.features.device.a aVar2 = new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL430);
            int i12 = j.view_device_ls_item;
            put(aVar2, Integer.valueOf(i12));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL400L5), Integer.valueOf(i12));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL400L10), Integer.valueOf(i12));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTBULB", DeviceRegistry.Light.KL420L5), Integer.valueOf(i12));
            put(new com.tplink.hellotp.features.device.a("IOT.RANGEEXTENDER", null), Integer.valueOf(j.view_device_re_item));
            put(new com.tplink.hellotp.features.device.a("IOT.ROUTER", null), Integer.valueOf(j.view_device_sr_item));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOTROUTER_DEVICE_COLORED_DIMMABLE_LIGHT, null), Integer.valueOf(i11));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOTROUTER_DEVICE_TEMPERATURE_DIMMABLE_LIGHT, null), Integer.valueOf(i11));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOTROUTER_DEVICE_DIMMABLE_LIGHT, null), Integer.valueOf(i11));
            com.tplink.hellotp.features.device.a aVar3 = new com.tplink.hellotp.features.device.a(DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR, null);
            int i13 = j.view_device_sensor_item;
            put(aVar3, Integer.valueOf(i13));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR, null), Integer.valueOf(i13));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK, null), Integer.valueOf(j.view_device_lock_item));
            put(new com.tplink.hellotp.features.device.a("IOT.RANGEEXTENDER.SMARTPLUG", null), Integer.valueOf(j.view_device_smartre_item));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, null), Integer.valueOf(j.view_device_camera_item));
            com.tplink.hellotp.features.device.a aVar4 = new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, "KC300");
            int i14 = j.view_device_camera_hub_child_item;
            put(aVar4, Integer.valueOf(i14));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_CAMERA, DeviceRegistry.IPCamera.KC310), Integer.valueOf(i14));
            com.tplink.hellotp.features.device.a aVar5 = new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KP405);
            int i15 = j.view_device_sd_item;
            put(aVar5, Integer.valueOf(i15));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.HS220), Integer.valueOf(i15));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS220M), Integer.valueOf(i15));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.ES20M), Integer.valueOf(i15));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS230), Integer.valueOf(i15));
            put(new com.tplink.hellotp.features.device.a("IOT.SMARTPLUGSWITCH", DeviceRegistry.SmartPlug.KS220), Integer.valueOf(i15));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.IOT_HUB, null), Integer.valueOf(j.view_device_camera_hub_item));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.TAPO_REMODEL_KASA_HUB, null), Integer.valueOf(j.view_device_tapo_hub_item));
            put(new com.tplink.hellotp.features.device.a(DeviceRegistry.TAPO_REMODEL_KASA_ENERGY, null), Integer.valueOf(j.view_device_tapo_thermostat_item));
            com.tplink.hellotp.features.device.a aVar6 = new com.tplink.hellotp.features.device.a(DeviceRegistry.TAPO_REMODEL_KASA_PLUG, null);
            int i16 = j.view_device_tapo_common_plug_switch_item;
            put(aVar6, Integer.valueOf(i16));
            String str = DeviceRegistry.TAPO_REMODEL_KASA_SWITCH;
            put(new com.tplink.hellotp.features.device.a(str, null), Integer.valueOf(i16));
            com.tplink.hellotp.features.device.a aVar7 = new com.tplink.hellotp.features.device.a(str, DeviceRegistry.SmartPlug.KS225);
            int i17 = j.view_device_tapo_sd_item;
            put(aVar7, Integer.valueOf(i17));
            put(new com.tplink.hellotp.features.device.a(str, DeviceRegistry.SmartPlug.HS220), Integer.valueOf(i17));
            String str2 = DeviceRegistry.TAPO_SENSOR;
            put(new com.tplink.hellotp.features.device.a(str2, null), Integer.valueOf(j.view_device_tapo_sensor_item));
            put(new com.tplink.hellotp.features.device.a(str2, "T110"), Integer.valueOf(j.view_device_tapo_contact_sensor_item));
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<String> f14979b = new HashSet<String>() { // from class: com.tplink.hellotp.features.device.devicelist.DeviceListItemViewTypeResolver.2
        {
            add(DeviceRegistry.SmartPlug.HS220);
            add(DeviceRegistry.SmartPlug.KP405);
            add(DeviceRegistry.SmartPlug.KS220M);
            add(DeviceRegistry.SmartPlug.ES20M);
            add(DeviceRegistry.SmartPlug.KS230);
            add(DeviceRegistry.SmartPlug.KS220);
            add(DeviceRegistry.SmartPlug.KS225);
            add("KC300");
            add(DeviceRegistry.IPCamera.KC310);
            add(DeviceRegistry.Light.KL430);
            add(DeviceRegistry.Light.KL400L5);
            add(DeviceRegistry.Light.KL400L10);
            add(DeviceRegistry.Light.KL420L5);
            add("T110");
        }
    };

    private static String a(String str) {
        if (!TextUtils.isEmpty(str) && f14979b.contains(str)) {
            return str;
        }
        return null;
    }

    @Nullable
    private static com.tplink.hellotp.features.device.a b(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return null;
        }
        String deviceType = baseALIoTDevice.getDeviceType();
        String deviceModel = baseALIoTDevice.getDeviceModel();
        return new com.tplink.hellotp.features.device.a(deviceType, TextUtils.isEmpty(deviceModel) ? null : a(deviceModel));
    }

    @Nullable
    private static com.tplink.hellotp.features.device.a c(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        String deviceType = deviceContext.getDeviceType();
        String model = deviceContext.getModel();
        return new com.tplink.hellotp.features.device.a(deviceType, TextUtils.isEmpty(model) ? null : a(model));
    }

    private static int d(BaseALIoTDevice baseALIoTDevice) {
        if (!(baseALIoTDevice.getLocalIoTDevice() instanceof LocalIoTBaseDevice)) {
            return 0;
        }
        if (((LocalIoTBaseDevice) baseALIoTDevice.getLocalIoTDevice()).isSupportFan()) {
            return j.view_device_tapo_fan_item;
        }
        if (((LocalIoTBaseDevice) baseALIoTDevice.getLocalIoTDevice()).isSupportDimmer()) {
            return j.view_device_tapo_sd_item;
        }
        return 0;
    }

    static int e(xa.a aVar) {
        int iD;
        if (DeviceListItemViewModel.class.isInstance(aVar)) {
            com.tplink.hellotp.features.device.a aVarC = c(((DeviceListItemViewModel) aVar).c());
            if (aVarC == null) {
                return j.view_device_unknown_item;
            }
            Integer num = f14978a.get(aVarC);
            return num != null ? num.intValue() : j.view_device_unknown_item;
        }
        if (!(aVar instanceof TapoDeviceListItemViewModel)) {
            return MixGroupsListItemViewModel.class.isInstance(aVar) ? j.view_device_groups_item : j.view_device_unknown_item;
        }
        BaseALIoTDevice baseALIoTDevice = ((TapoDeviceListItemViewModel) aVar).getBaseALIoTDevice();
        if (DeviceRegistry.SmartPlug.KS240.equals(baseALIoTDevice.getDeviceModel()) && (iD = d(baseALIoTDevice)) != 0) {
            return iD;
        }
        com.tplink.hellotp.features.device.a aVarB = b(baseALIoTDevice);
        if (aVarB == null) {
            return j.view_device_unknown_item;
        }
        Integer num2 = f14978a.get(aVarB);
        return num2 != null ? num2.intValue() : j.view_device_unknown_item;
    }
}
