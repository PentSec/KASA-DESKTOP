package com.tplink.hellotp.features.activityevent.helper.parsers;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.activitycenterold.list.items.onlineofflineitem.OnlineOfflineEventViewModel;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.events.SimpleEvent;

/* JADX INFO: compiled from: OnlineOfflineParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class h extends a {
    private OnlineOfflineEventViewModel a(Activity activity) {
        if (!Y(activity)) {
            return null;
        }
        SimpleEvent event = activity.getEvent();
        OnlineOfflineEventViewModel onlineOfflineEventViewModel = new OnlineOfflineEventViewModel(activity.getId(), event.getId(), event.getTimestamp().longValue());
        onlineOfflineEventViewModel.k(OnlineOfflineEventViewModel.i(event.getName()));
        onlineOfflineEventViewModel.j(activity.getDevice());
        return onlineOfflineEventViewModel;
    }

    @Override // com.tplink.hellotp.features.activityevent.helper.parsers.b
    @Nullable
    public fa.b X(Activity activity) {
        return a(activity);
    }

    @Override // com.tplink.hellotp.features.activityevent.helper.parsers.a, com.tplink.hellotp.features.activityevent.helper.parsers.b
    public boolean Y(Activity activity) {
        return (!super.Y(activity) || activity.getDevice() == null || TextUtils.isEmpty(activity.getDevice().getDeviceAlias())) ? false : true;
    }
}
