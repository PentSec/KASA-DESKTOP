package com.tplink.hellotp.features.activityevent.helper.parsers;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.events.SimpleEvent;

/* JADX INFO: compiled from: DeviceOverheatParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends a {
    private com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a a(Activity activity) {
        if (!Y(activity)) {
            return null;
        }
        SimpleEvent event = activity.getEvent();
        a.b bVar = new a.b();
        bVar.j(activity.getId()).i(event.getId()).k(event.getTimestamp().longValue()).h(activity.getDevice()).g(EventConstants.Device.TEMP_OVERHEAT.name().equalsIgnoreCase(event.getName()) ? com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a.f11916h : com.tplink.hellotp.features.activitycenterold.list.items.deviceoverheatitem.a.f11917i);
        return bVar.f();
    }

    @Override // com.tplink.hellotp.features.activityevent.helper.parsers.b
    @Nullable
    public fa.b X(Activity activity) {
        return a(activity);
    }

    @Override // com.tplink.hellotp.features.activityevent.helper.parsers.a, com.tplink.hellotp.features.activityevent.helper.parsers.b
    public boolean Y(Activity activity) {
        return (!super.Y(activity) || activity.getDevice() == null || TextUtils.isEmpty(activity.getDevice().getDeviceAlias()) || activity.getEvent() == null || activity.getEvent().getTimestamp() == null) ? false : true;
    }
}
