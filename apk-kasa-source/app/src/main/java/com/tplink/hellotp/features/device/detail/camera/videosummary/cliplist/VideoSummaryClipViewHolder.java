package com.tplink.hellotp.features.device.detail.camera.videosummary.cliplist;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.activityevent.helper.ActivityEventHelper;
import com.tplink.hellotp.ui.ImageTransformation.RoundedCornersTransformation;
import com.tplink.hellotp.util.a0;
import com.tplinkra.common.media.Media;
import com.tplinkra.common.media.Video;
import com.tplinkra.common.media.VideoClassification;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.activities.Activity;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.events.SimpleEvent;
import com.tplinkra.iot.events.data.CameraEventData;
import com.tplinkra.notifications.model.VideoAnalyticsClassification;
import java.util.Date;
import java.util.List;
import u7.f;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class VideoSummaryClipViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f13424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f13425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f13426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f13427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f13428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f13429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f13430g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private b f13431i;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ VideoSummaryClipModel f13432a;

        a(VideoSummaryClipModel videoSummaryClipModel) {
            this.f13432a = videoSummaryClipModel;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (VideoSummaryClipViewHolder.this.f13431i != null) {
                VideoSummaryClipViewHolder.this.f13431i.a(this.f13432a.getActivityEvent());
            }
        }
    }

    public interface b {
        void a(Activity activity);
    }

    public VideoSummaryClipViewHolder(View view) {
        super(view);
        this.f13429f = view.findViewById(i.view_empty_clip);
        this.f13430g = view.findViewById(i.view_clip);
        this.f13424a = (TextView) view.findViewById(i.tv_clip_duration);
        this.f13426c = (TextView) view.findViewById(i.tv_time_stamp);
        this.f13427d = (TextView) view.findViewById(i.tv_view_clip);
        this.f13425b = (TextView) view.findViewById(i.tv_event_type);
        this.f13428e = (ImageView) view.findViewById(i.iv_snapshot);
    }

    private String m(Long l11) {
        long jL = Utils.L(l11, 0L);
        return String.format("%d:%02d", Integer.valueOf((int) (jL / 60)), Integer.valueOf((int) (jL % 60)));
    }

    private String n(VideoSummaryClipModel videoSummaryClipModel) {
        List<VideoClassification> videoClassification = videoSummaryClipModel.getVideoClassification();
        if (videoClassification != null && !videoClassification.isEmpty()) {
            for (VideoClassification videoClassification2 : videoClassification) {
                if (!TextUtils.isEmpty(videoClassification2.getClassification()) && videoClassification2.getClassification().equals(VideoAnalyticsClassification.person.toString())) {
                    return this.itemView.getResources().getString(p.summary_person_detected_text);
                }
            }
        }
        String eventName = videoSummaryClipModel.getEventName();
        eventName.hashCode();
        return !eventName.equals(EventConstants.Device.NAME_MOTION_TRIGGERED) ? !eventName.equals(EventConstants.Device.NAME_SOUND_TRIGGERED) ? "" : this.itemView.getResources().getString(p.summary_sound_detected_text) : this.itemView.getResources().getString(p.summary_motion_detected_text);
    }

    private String o(Long l11) {
        return DateFormat.getTimeFormat(this.itemView.getContext()).format(new Date(l11.longValue()));
    }

    private void p(VideoSummaryClipModel videoSummaryClipModel) {
        if (this.f13424a != null) {
            this.f13424a.setText(m(videoSummaryClipModel.getDuration()));
        }
    }

    private void q(VideoSummaryClipModel videoSummaryClipModel) {
        if (this.f13425b != null) {
            this.f13425b.setText(n(videoSummaryClipModel));
        }
    }

    private void r(VideoSummaryClipModel videoSummaryClipModel) {
        if (this.f13428e != null) {
            SimpleEvent event = videoSummaryClipModel.getActivityEvent().getEvent();
            if (event.getData() instanceof CameraEventData) {
                Video video = ((CameraEventData) event.getData()).getVideo();
                if (video == null || Media.Status.ready != video.getStatus()) {
                    if (video == null || Media.Status.deleted != video.getStatus()) {
                        return;
                    }
                    this.f13428e.setImageDrawable(this.itemView.getResources().getDrawable(h.ic_video_summary_empty_clip_placeholder));
                    return;
                }
                String clipImageBaseUrl = videoSummaryClipModel.getClipImageBaseUrl();
                Context context = this.itemView.getContext();
                if (TextUtils.isEmpty(clipImageBaseUrl) || context == null) {
                    return;
                }
                ActivityEventHelper.a(clipImageBaseUrl, zd0.a.s(context).Y());
                new RoundedCornersTransformation(context, a0.e(2), 0);
            }
        }
    }

    private void s(VideoSummaryClipModel videoSummaryClipModel) {
        if (this.f13426c != null) {
            this.f13426c.setText(o(Long.valueOf(videoSummaryClipModel.getTimestamp())));
        }
    }

    private void t(VideoSummaryClipModel videoSummaryClipModel) {
        if (this.f13427d != null) {
            if (!videoSummaryClipModel.isSelected()) {
                this.f13427d.setVisibility(4);
                this.itemView.setBackgroundColor(0);
                return;
            }
            Resources resources = this.f13427d.getResources();
            this.itemView.setBackgroundColor(resources.getColor(f.video_summary_clip_selected_background));
            this.f13427d.setVisibility(0);
            SimpleEvent event = videoSummaryClipModel.getActivityEvent().getEvent();
            if (event.getData() instanceof CameraEventData) {
                Video video = ((CameraEventData) event.getData()).getVideo();
                if (video != null && Media.Status.ready == video.getStatus()) {
                    this.f13427d.setText(p.summary_view_clip_text);
                    this.f13427d.setTextColor(resources.getColor(f.video_summary_clip_view_clip));
                    this.f13427d.setOnClickListener(new a(videoSummaryClipModel));
                } else {
                    if (video == null || Media.Status.deleted != video.getStatus()) {
                        return;
                    }
                    this.f13427d.setText(p.summary_removed_text);
                    this.f13427d.setTextColor(resources.getColor(f.video_summary_clip_deleted));
                    this.f13427d.setOnClickListener(null);
                }
            }
        }
    }

    public void l(VideoSummaryClipModel videoSummaryClipModel) {
        if (videoSummaryClipModel.getActivityEvent() == null) {
            this.f13429f.setVisibility(0);
            this.f13430g.setVisibility(8);
            this.itemView.setBackgroundColor(videoSummaryClipModel.isSelected() ? this.itemView.getResources().getColor(f.video_summary_empty_clip_selected_background) : 0);
            return;
        }
        this.f13429f.setVisibility(8);
        this.f13430g.setVisibility(0);
        s(videoSummaryClipModel);
        p(videoSummaryClipModel);
        r(videoSummaryClipModel);
        q(videoSummaryClipModel);
        t(videoSummaryClipModel);
    }

    public void u(b bVar) {
        this.f13431i = bVar;
    }
}
