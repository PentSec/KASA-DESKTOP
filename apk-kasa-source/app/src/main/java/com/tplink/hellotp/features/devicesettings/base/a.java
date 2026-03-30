package com.tplink.hellotp.features.devicesettings.base;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.devicesettings.camera.CameraDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.camera.SDCardCapableCameraDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.hub.CameraHubDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.smartbulb.SmartBulbDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.smartdimmer.SmartDimmerSettingFragment;
import com.tplink.hellotp.features.devicesettings.smartdimmer.SmartDimmerWithSensorSettingFragment;
import com.tplink.hellotp.features.devicesettings.smartdimmer.SmartPlugDimmerSettingFragment;
import com.tplink.hellotp.features.devicesettings.smartiotrouter.SRDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.smartplug.SmartPlugDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.smartplug.SmartPlugDeviceWithSensorSettingFragment;
import com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.MultiOutletPlugDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.smartre.SmartREDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.zdevice.ZDeviceSettingFragment;
import com.tplink.hellotp.features.devicesettings.zdevice.motion.TPMSMotionSensorDeviceSettingFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import td0.b;

/* JADX INFO: compiled from: DeviceSettingFragmentFactory.java */
/* JADX INFO: loaded from: classes3.dex */
class a {
    private static Fragment a(DeviceContext deviceContext, Bundle bundle) {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        if (DeviceType.SMART_DIMMER.equals(deviceTypeFrom)) {
            return (DeviceRegistry.SmartPlug.KS220M.equals(deviceContext.getModel()) || DeviceRegistry.SmartPlug.ES20M.equals(deviceContext.getModel())) ? SmartDimmerWithSensorSettingFragment.Wf(bundle) : SmartDimmerSettingFragment.tf(bundle);
        }
        if ("IOT.ROUTER".equals(deviceContext.getDeviceType())) {
            return SRDeviceSettingFragment.Ld(bundle);
        }
        if (DeviceRegistry.IOT_CAMERA.equals(deviceContext.getDeviceType())) {
            return b.m(deviceContext, "traits.devices.ContinuousVideoRecording") ? SDCardCapableCameraDeviceSettingFragment.INSTANCE.a(bundle) : CameraDeviceSettingFragment.INSTANCE.a(bundle);
        }
        if ("IOT.RANGEEXTENDER.SMARTPLUG".equals(deviceContext.getDeviceType())) {
            return SmartREDeviceSettingFragment.ne(bundle);
        }
        if (DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR.equals(deviceContext.getDeviceType()) && (DeviceRegistry.Sensor.MS100.equals(deviceContext.getDeviceModel()) || DeviceRegistry.Sensor.MS100.equals(deviceContext.getModel()))) {
            return TPMSMotionSensorDeviceSettingFragment.re(bundle);
        }
        if (DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR.equals(deviceContext.getDeviceType()) || DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR.equals(deviceContext.getDeviceType()) || DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK.equals(deviceContext.getDeviceType()) || DeviceRegistry.IOTROUTER_DEVICE_TEMPERATURE_DIMMABLE_LIGHT.equals(deviceContext.getDeviceType()) || DeviceRegistry.IOTROUTER_DEVICE_DIMMABLE_LIGHT.equals(deviceContext.getDeviceType()) || DeviceRegistry.IOTROUTER_DEVICE_COLORED_DIMMABLE_LIGHT.equals(deviceContext.getDeviceType())) {
            return ZDeviceSettingFragment.de(bundle);
        }
        if ("IOT.SMARTPLUGSWITCH".equals(deviceContext.getDeviceType())) {
            return b.y(deviceContext) ? MultiOutletPlugDeviceSettingFragment.xe(bundle) : DeviceRegistry.SmartPlug.KP405.equals(deviceContext.getModel()) ? SmartPlugDimmerSettingFragment.nf(bundle) : DeviceRegistry.SmartPlug.KS200M.equals(deviceContext.getModel()) ? SmartPlugDeviceWithSensorSettingFragment.Xf(bundle) : SmartPlugDeviceSettingFragment.re(bundle);
        }
        if (DeviceType.SMART_BULB.equals(deviceTypeFrom)) {
            return SmartBulbDeviceSettingFragment.INSTANCE.a(bundle);
        }
        if (DeviceRegistry.IOT_HUB.equals(deviceContext.getDeviceType())) {
            return CameraHubDeviceSettingFragment.le(bundle);
        }
        return null;
    }

    @Nullable
    public static Fragment b(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        Fragment fragmentA = a(deviceContext, bundle);
        if (fragmentA != null) {
            fragmentA.setArguments(bundle);
        }
        return fragmentA;
    }
}
