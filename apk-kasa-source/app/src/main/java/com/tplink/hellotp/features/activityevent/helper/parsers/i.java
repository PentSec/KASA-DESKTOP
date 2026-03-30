package com.tplink.hellotp.features.activityevent.helper.parsers;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.activitycenterold.list.items.sensoractivityitems.SensorActivityItemViewModel;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.events.SimpleEvent;

/* JADX INFO: compiled from: SensorNotificationParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends a {
    @Override // com.tplink.hellotp.features.activityevent.helper.parsers.b
    @Nullable
    public fa.b X(Activity activity) {
        SimpleEvent event = activity.getEvent();
        SensorActivityItemViewModel sensorActivityItemViewModel = new SensorActivityItemViewModel(activity.getId(), event.getId(), event.getTimestamp().longValue());
        DeviceContextImpl device = activity.getDevice();
        sensorActivityItemViewModel.m(device.getDeviceId());
        sensorActivityItemViewModel.l(device.getDeviceAlias());
        sensorActivityItemViewModel.n(device.getDeviceType());
        sensorActivityItemViewModel.o(SensorActivityItemViewModel.k(event.getName()));
        return sensorActivityItemViewModel;
    }

    @Override // com.tplink.hellotp.features.activityevent.helper.parsers.a, com.tplink.hellotp.features.activityevent.helper.parsers.b
    public boolean Y(Activity activity) {
        return (!super.Y(activity) || activity.getDevice() == null || TextUtils.isEmpty(activity.getDevice().getDeviceType()) || TextUtils.isEmpty(activity.getDevice().getDeviceId()) || activity.getEvent() == null || SensorActivityItemViewModel.k(activity.getEvent().getName()) == null) ? false : true;
    }
}
