package com.tplink.hellotp.features.device.schedule.builder.base;

import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.tplink.hellotp.features.device.schedule.builder.camera.CameraPatrolScheduleBuilderFragment;
import com.tplink.hellotp.features.device.schedule.builder.camera.CameraScheduleBuilderFragment;
import com.tplink.hellotp.features.device.schedule.builder.common.DefaultDeviceScheduleBuilderFragment;
import com.tplink.hellotp.features.device.schedule.builder.dimmer.SmartDimmerScheduleBuilderFragment;
import com.tplink.hellotp.features.device.schedule.builder.light.SmartBulbScheduleBuilderFragment;
import com.tplink.hellotp.features.device.schedule.builder.lightstrip.LightStripScheduleBuilderFragment;
import com.tplink.hellotp.features.device.schedule.builder.plug.SmartPlugScheduleBuilderFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.Schedule;
import td0.b;

/* JADX INFO: compiled from: DeviceScheduleBuilderFragmentFactory.java */
/* JADX INFO: loaded from: classes3.dex */
class a {
    private static Fragment a(DeviceContext deviceContext, Bundle bundle, Action action) {
        if (deviceContext == null) {
            return DefaultDeviceScheduleBuilderFragment.ff(bundle);
        }
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        return (DeviceType.SMART_DIMMER.equals(deviceTypeFrom) || DeviceRegistry.SmartPlug.KP405.equals(deviceContext.getModel())) ? SmartDimmerScheduleBuilderFragment.INSTANCE.a(bundle) : DeviceType.IP_CAMERA.equals(deviceTypeFrom) ? b(action) ? CameraPatrolScheduleBuilderFragment.INSTANCE.a(bundle) : CameraScheduleBuilderFragment.INSTANCE.a(bundle) : DeviceType.SMART_BULB.equals(deviceTypeFrom) ? !d(deviceContext) ? SmartBulbScheduleBuilderFragment.INSTANCE.a(bundle) : LightStripScheduleBuilderFragment.INSTANCE.a(bundle) : (DeviceType.SMART_PLUG.equals(deviceTypeFrom) || DeviceType.SMART_PLUG_MINI.equals(deviceTypeFrom) || DeviceType.SMART_SWITCH.equals(deviceTypeFrom)) ? SmartPlugScheduleBuilderFragment.INSTANCE.a(bundle) : DefaultDeviceScheduleBuilderFragment.ff(bundle);
    }

    private static boolean b(Action action) {
        return action == Action.PATROL_OFF || action == Action.PATROL_ON;
    }

    @Nullable
    public static Fragment c(DeviceContext deviceContext, @Nullable Schedule schedule, Action action, Integer num) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_ID", deviceContext.getDeviceId());
        if (schedule != null) {
            bundle.putSerializable("EXTRA_KEY_SCHEDULE_RULE", schedule);
        }
        if (num != null) {
            bundle.putInt("EXTRA_KEY_FW_VERSION", num.intValue());
        }
        return a(deviceContext, bundle, action);
    }

    private static boolean d(DeviceContext deviceContext) {
        return b.m(deviceContext, "traits.devices.LightStripLightingEffects");
    }
}
