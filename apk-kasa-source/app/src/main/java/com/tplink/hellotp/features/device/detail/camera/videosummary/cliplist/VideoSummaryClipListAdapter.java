package com.tplink.hellotp.features.device.detail.camera.videosummary.cliplist;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.detail.camera.videosummary.cliplist.VideoSummaryClipViewHolder;
import com.tplinkra.common.media.Media;
import com.tplinkra.iot.events.SimpleEvent;
import com.tplinkra.iot.events.data.CameraEventData;
import java.util.List;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class VideoSummaryClipListAdapter extends RecyclerView.Adapter<VideoSummaryClipViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<VideoSummaryClipModel> f13418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private VideoSummaryClipViewHolder.b f13419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13420c = -1;

    public VideoSummaryClipListAdapter(List<VideoSummaryClipModel> list) {
        this.f13418a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f13418a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return super.getItemViewType(i11);
    }

    public int m() {
        return this.f13420c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull VideoSummaryClipViewHolder videoSummaryClipViewHolder, int i11) {
        videoSummaryClipViewHolder.l(this.f13418a.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public VideoSummaryClipViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        VideoSummaryClipViewHolder videoSummaryClipViewHolder = new VideoSummaryClipViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(j.video_summary_clip_item_view, viewGroup, false));
        videoSummaryClipViewHolder.u(this.f13419b);
        return videoSummaryClipViewHolder;
    }

    public void p(List<VideoSummaryClipModel> list) {
        this.f13420c = -1;
        int size = this.f13418a.size();
        this.f13418a.clear();
        this.f13418a.addAll(list);
        notifyItemRangeRemoved(0, size);
        notifyItemRangeInserted(0, list.size());
    }

    public void q(int i11) {
        if (i11 >= this.f13418a.size() || this.f13420c >= this.f13418a.size()) {
            return;
        }
        int i12 = this.f13420c;
        if (i12 >= 0) {
            this.f13418a.get(i12).setSelected(false);
        }
        this.f13418a.get(i11).setSelected(true);
        notifyDataSetChanged();
        this.f13420c = i11;
    }

    public void r(VideoSummaryClipViewHolder.b bVar) {
        this.f13419b = bVar;
    }

    public void s(String str) {
        for (VideoSummaryClipModel videoSummaryClipModel : this.f13418a) {
            if (str.equals(videoSummaryClipModel.getEventId())) {
                SimpleEvent event = videoSummaryClipModel.getActivityEvent().getEvent();
                if (event.getData() instanceof CameraEventData) {
                    ((CameraEventData) event.getData()).getVideo().setStatus(Media.Status.deleted);
                }
            }
        }
    }
}
