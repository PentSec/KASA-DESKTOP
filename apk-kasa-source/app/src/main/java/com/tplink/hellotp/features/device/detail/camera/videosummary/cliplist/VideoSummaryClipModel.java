package com.tplink.hellotp.features.device.detail.camera.videosummary.cliplist;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.activityevent.helper.ActivityEventHelper;
import com.tplinkra.common.media.Video;
import com.tplinkra.common.media.VideoClassification;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.events.data.CameraEventData;
import com.tplinkra.iot.events.data.EventData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class VideoSummaryClipModel implements Serializable {

    @Nullable
    private Activity activityEvent;
    private String eventId;
    private boolean isSelected;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Activity f13421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f13422b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f13423c;

        public static b f() {
            return new b();
        }

        public b d(Activity activity) {
            this.f13421a = activity;
            return this;
        }

        public VideoSummaryClipModel e() {
            return new VideoSummaryClipModel(this);
        }

        public b g(String str) {
            this.f13422b = str;
            return this;
        }

        public b h(boolean z11) {
            this.f13423c = z11;
            return this;
        }

        private b() {
        }
    }

    public static List<VideoSummaryClipModel> createViewModelsForEmptyView() {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < 5) {
            arrayList.add(i11 == 0 ? new b().h(true).e() : new b().e());
            i11++;
        }
        return arrayList;
    }

    public static List<VideoSummaryClipModel> createViewModelsWithData(List<String> list, List<Activity> list2) {
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            arrayList.add(i11 < list2.size() ? b.f().d(list2.get(i11)).g(list.get(i11)).e() : b.f().d(null).g(list.get(i11)).e());
        }
        return arrayList;
    }

    private Video getVideo() {
        EventData data = this.activityEvent.getEvent().getData();
        if (data instanceof CameraEventData) {
            return ((CameraEventData) data).getVideo();
        }
        return null;
    }

    public static boolean isViewModelListInEmptyState(@NonNull List<VideoSummaryClipModel> list) {
        if (list.isEmpty()) {
            return true;
        }
        for (VideoSummaryClipModel videoSummaryClipModel : list) {
            if (videoSummaryClipModel.getActivityEvent() != null || !TextUtils.isEmpty(videoSummaryClipModel.getEventId())) {
                return false;
            }
        }
        return true;
    }

    public Activity getActivityEvent() {
        return this.activityEvent;
    }

    public String getClipImageBaseUrl() {
        EventData data = this.activityEvent.getEvent().getData();
        if (data instanceof CameraEventData) {
            return ((CameraEventData) data).getSnapshot().getUrl();
        }
        return null;
    }

    public Long getDuration() {
        Video video = getVideo();
        if (video != null) {
            return video.getDuration();
        }
        return null;
    }

    public String getEventId() {
        return this.eventId;
    }

    public String getEventName() {
        return ActivityEventHelper.b(this.activityEvent);
    }

    public long getTimestamp() {
        return ActivityEventHelper.c(this.activityEvent).longValue();
    }

    public List<VideoClassification> getVideoClassification() {
        Video video = getVideo();
        if (video != null) {
            return video.getClassifications();
        }
        return null;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setActivityEvent(@Nullable Activity activity) {
        this.activityEvent = activity;
    }

    public void setSelected(boolean z11) {
        this.isSelected = z11;
    }

    private VideoSummaryClipModel(b bVar) {
        setActivityEvent(bVar.f13421a);
        this.eventId = bVar.f13422b;
        setSelected(bVar.f13423c);
    }
}
