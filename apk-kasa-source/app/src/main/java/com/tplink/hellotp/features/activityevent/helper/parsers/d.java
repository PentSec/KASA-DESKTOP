package com.tplink.hellotp.features.activityevent.helper.parsers;

import com.tplink.hellotp.features.activitycenterold.list.items.camerabatteryitem.CameraBatteryItemViewModel;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.events.SimpleEvent;
import com.tplinkra.iot.events.data.CameraEventData;
import com.tplinkra.iot.events.data.EventData;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraBatteryParser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/activityevent/helper/parsers/d;", "Lcom/tplink/hellotp/features/activityevent/helper/parsers/a;", "Lcom/tplinkra/iot/activities/Activity;", "activity", "Lfa/b;", "X", "", "Y", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends a {
    @Override // com.tplink.hellotp.features.activityevent.helper.parsers.b
    public fa.b X(Activity activity) {
        if (!Y(activity) || activity == null) {
            return null;
        }
        DeviceContextImpl device = activity.getDevice();
        Long timestamp = activity.getEvent().getTimestamp();
        EventData data = activity.getEvent().getData();
        kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.events.data.CameraEventData");
        CameraEventData cameraEventData = (CameraEventData) data;
        Boolean isLowBattery = cameraEventData.getLowBattery();
        if (!isLowBattery.booleanValue()) {
            return null;
        }
        Integer batteryLevel = cameraEventData.getBattery();
        String id2 = activity.getId();
        kotlin.jvm.internal.j.g(id2, "activity.id");
        String id3 = activity.getEvent().getId();
        kotlin.jvm.internal.j.g(id3, "activity.event.id");
        kotlin.jvm.internal.j.g(batteryLevel, "batteryLevel");
        int iIntValue = batteryLevel.intValue();
        kotlin.jvm.internal.j.g(device, "device");
        kotlin.jvm.internal.j.g(isLowBattery, "isLowBattery");
        boolean zBooleanValue = isLowBattery.booleanValue();
        kotlin.jvm.internal.j.g(timestamp, "timestamp");
        return new CameraBatteryItemViewModel(id2, id3, iIntValue, device, zBooleanValue, timestamp.longValue());
    }

    @Override // com.tplink.hellotp.features.activityevent.helper.parsers.a, com.tplink.hellotp.features.activityevent.helper.parsers.b
    public boolean Y(Activity activity) {
        if (!super.Y(activity) || activity == null || activity.getDevice() == null) {
            return false;
        }
        SimpleEvent event = activity.getEvent();
        return (event != null ? event.getData() : null) instanceof CameraEventData;
    }
}
