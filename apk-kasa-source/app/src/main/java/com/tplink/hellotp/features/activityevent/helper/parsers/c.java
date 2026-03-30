package com.tplink.hellotp.features.activityevent.helper.parsers;

import com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel;
import com.tplinkra.common.media.Image;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.events.SimpleEvent;
import com.tplinkra.iot.events.data.CameraEventData;
import com.tplinkra.iot.events.data.EventData;
import com.tplinkra.iot.events.data.VideoSummaryEventData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraAbstractActivityParser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0014J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014J \u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000bH\u0014J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/activityevent/helper/parsers/c;", "Lcom/tplink/hellotp/features/activityevent/helper/parsers/a;", "Lcom/tplink/hellotp/features/activityevent/list/items/CameraClipItemViewModel;", "cameraClipItemViewModel", "Lpf0/j;", "e", "Lcom/tplinkra/iot/activities/Activity;", "activity", "d", "", "a", "", "childActivities", "c", "Lcom/tplinkra/iot/events/data/EventData;", "eventData", "Lcom/tplinkra/common/media/Image;", "b", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class c extends a {
    protected boolean a(Activity activity) {
        kotlin.jvm.internal.j.h(activity, "activity");
        return (activity.getEvent() == null || activity.getEvent().getData() == null) ? false : true;
    }

    protected Image b(EventData eventData) {
        kotlin.jvm.internal.j.h(eventData, "eventData");
        if (eventData instanceof CameraEventData) {
            return ((CameraEventData) eventData).getSnapshot();
        }
        if (eventData instanceof VideoSummaryEventData) {
            return ((VideoSummaryEventData) eventData).getSnapshot();
        }
        return null;
    }

    protected List<CameraClipItemViewModel> c(List<? extends Activity> childActivities) {
        if (childActivities == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<? extends Activity> it = childActivities.iterator();
        while (it.hasNext()) {
            CameraClipItemViewModel cameraClipItemViewModelD = d(it.next());
            if (cameraClipItemViewModelD != null) {
                arrayList.add(cameraClipItemViewModelD);
            }
        }
        return arrayList;
    }

    protected CameraClipItemViewModel d(Activity activity) {
        kotlin.jvm.internal.j.h(activity, "activity");
        if (!a(activity)) {
            return null;
        }
        SimpleEvent event = activity.getEvent();
        String id2 = activity.getId();
        String id3 = event.getId();
        Long timestamp = event.getTimestamp();
        kotlin.jvm.internal.j.g(timestamp, "event.timestamp");
        CameraClipItemViewModel cameraClipItemViewModel = new CameraClipItemViewModel(id2, id3, timestamp.longValue());
        EventData data = event.getData();
        kotlin.jvm.internal.j.g(data, "event.data");
        Image imageB = b(data);
        if (imageB != null) {
            cameraClipItemViewModel.z(imageB.getStatus());
            cameraClipItemViewModel.B(imageB.getUrl());
        }
        CameraClipItemViewModel.TriggerType triggerTypeT = CameraClipItemViewModel.t(activity.getEvent().getName());
        if (triggerTypeT == null) {
            triggerTypeT = CameraClipItemViewModel.TriggerType.MOTION;
        }
        cameraClipItemViewModel.D(triggerTypeT);
        return cameraClipItemViewModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void e(com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel r12) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.activityevent.helper.parsers.c.e(com.tplink.hellotp.features.activityevent.list.items.CameraClipItemViewModel):void");
    }
}
