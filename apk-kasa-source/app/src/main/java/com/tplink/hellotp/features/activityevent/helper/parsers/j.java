package com.tplink.hellotp.features.activityevent.helper.parsers;

import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.events.SimpleEvent;
import com.tplinkra.iot.events.data.EventData;
import com.tplinkra.iot.events.data.SmartActionEventData;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartActionParser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/activityevent/helper/parsers/j;", "Lcom/tplink/hellotp/features/activityevent/helper/parsers/a;", "Lcom/tplinkra/iot/activities/Activity;", "activity", "Lfa/b;", "X", "", "Y", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class j extends a {
    @Override // com.tplink.hellotp.features.activityevent.helper.parsers.b
    public fa.b X(Activity activity) {
        SimpleEvent event;
        EventData data = (activity == null || (event = activity.getEvent()) == null) ? null : event.getData();
        SmartActionEventData smartActionEventData = data instanceof SmartActionEventData ? (SmartActionEventData) data : null;
        if (smartActionEventData == null) {
            return null;
        }
        String friendlyDesc = smartActionEventData.getFriendlyDesc();
        SimpleEvent event2 = activity.getEvent();
        Long timestamp = event2 != null ? event2.getTimestamp() : null;
        return new fa.a(friendlyDesc, timestamp == null ? System.currentTimeMillis() : timestamp.longValue());
    }

    @Override // com.tplink.hellotp.features.activityevent.helper.parsers.a, com.tplink.hellotp.features.activityevent.helper.parsers.b
    public boolean Y(Activity activity) {
        SimpleEvent event;
        if (((activity == null || (event = activity.getEvent()) == null) ? null : event.getData()) instanceof SmartActionEventData) {
            return super.Y(activity);
        }
        return false;
    }
}
