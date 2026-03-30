package com.tplink.hellotp.features.activityevent.helper.parsers;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.activitycenterold.list.items.devicewiringabnormal.a;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.events.SimpleEvent;

/* JADX INFO: compiled from: DeviceAbnormalParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends a {
    private com.tplink.hellotp.features.activitycenterold.list.items.devicewiringabnormal.a a(Activity activity) {
        if (!Y(activity)) {
            return null;
        }
        SimpleEvent event = activity.getEvent();
        a.b bVar = new a.b();
        bVar.h(activity.getId()).g(event.getId()).i(event.getTimestamp().longValue()).f(activity.getDevice());
        return bVar.e();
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
