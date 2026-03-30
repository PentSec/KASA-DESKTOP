package com.tplink.iot.adapter.camera;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.ResolutionType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class VideoQualityAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f23740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ResolutionType> f23741b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ResolutionType f23742c = ResolutionType.HD_720P;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f23743d;

    public interface a {
        void a(ResolutionType resolutionType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f23744a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f23745b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CheckBox f23746c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        View f23747d;

        b(View view) {
            super(view);
            this.f23744a = (TextView) view.findViewById(R.id.tv_title);
            this.f23745b = (TextView) view.findViewById(R.id.tv_subtitle);
            this.f23746c = (CheckBox) view.findViewById(R.id.f64065cb);
            this.f23747d = view;
        }

        private String l(ResolutionType resolutionType) {
            String string = VideoQualityAdapter.this.f23740a.getString(R.string.video_quality_720p);
            ResolutionType resolutionType2 = ResolutionType.HD_2_5K;
            if (resolutionType == resolutionType2) {
                return resolutionType2.toString() + " px";
            }
            ResolutionType resolutionType3 = ResolutionType.HD_5M;
            if (resolutionType == resolutionType3) {
                return resolutionType3.toString() + " px";
            }
            ResolutionType resolutionType4 = ResolutionType.HD_4M;
            if (resolutionType == resolutionType4) {
                return resolutionType4.toString() + " px";
            }
            ResolutionType resolutionType5 = ResolutionType.HD_3M;
            if (resolutionType == resolutionType5) {
                return resolutionType5.toString() + " px";
            }
            if (resolutionType == ResolutionType.HD_1080P) {
                return VideoQualityAdapter.this.f23740a.getString(R.string.video_quality_full_hd);
            }
            ResolutionType resolutionType6 = ResolutionType.HD_960P;
            if (resolutionType != resolutionType6) {
                return resolutionType == ResolutionType.HD_720P ? VideoQualityAdapter.this.f23740a.getString(R.string.video_quality_hd) : resolutionType == ResolutionType.VGA_360P ? "" : string;
            }
            return resolutionType6.toString() + " px";
        }

        private String m(ResolutionType resolutionType) {
            String str = VideoQualityAdapter.this.f23740a.getString(R.string.video_quality_720p) + "(" + VideoQualityAdapter.this.f23740a.getString(R.string.video_quality_720p_tag) + ")";
            if (resolutionType == ResolutionType.HD_2_5K) {
                return VideoQualityAdapter.this.f23740a.getString(R.string.video_quality_2_5k_qhd);
            }
            if (resolutionType == ResolutionType.HD_5M) {
                return VideoQualityAdapter.this.f23740a.getString(R.string.video_quality_4mp_2k_qhd);
            }
            if (resolutionType == ResolutionType.HD_4M) {
                return VideoQualityAdapter.this.f23740a.getString(R.string.video_quality_4mp_2k_qhd);
            }
            if (resolutionType == ResolutionType.HD_3M) {
                return VideoQualityAdapter.this.f23740a.getString(R.string.video_quality_3mp_2k);
            }
            if (resolutionType == ResolutionType.HD_1080P) {
                return VideoQualityAdapter.this.f23740a.getString(R.string.video_quality_1080p);
            }
            if (resolutionType == ResolutionType.HD_960P) {
                return VideoQualityAdapter.this.f23740a.getString(R.string.video_quality_960p);
            }
            if (resolutionType == ResolutionType.HD_720P) {
                return VideoQualityAdapter.this.f23740a.getString(R.string.video_quality_720p) + "(" + VideoQualityAdapter.this.f23740a.getString(R.string.video_quality_720p_tag) + ")";
            }
            if (resolutionType != ResolutionType.VGA_360P) {
                return resolutionType == ResolutionType.AUTO ? VideoQualityAdapter.this.f23740a.getString(R.string.video_play_mode_auto) : str;
            }
            return VideoQualityAdapter.this.f23740a.getString(R.string.video_quality_360p) + "(" + VideoQualityAdapter.this.f23740a.getString(R.string.video_quality_360p_tag) + ")";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void o(ResolutionType resolutionType, View view) {
            VideoQualityAdapter.this.f23742c = resolutionType;
            if (VideoQualityAdapter.this.f23743d != null) {
                VideoQualityAdapter.this.f23743d.a(resolutionType);
            }
            VideoQualityAdapter.this.notifyDataSetChanged();
        }

        public void n(final ResolutionType resolutionType) {
            this.f23746c.setChecked(VideoQualityAdapter.this.f23742c == resolutionType);
            this.f23744a.setText(m(resolutionType));
            this.f23745b.setText(l(resolutionType));
            this.f23747d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.adapter.camera.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f23751a.o(resolutionType, view);
                }
            });
        }
    }

    public VideoQualityAdapter(Activity activity, a aVar) {
        this.f23740a = activity;
        this.f23743d = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<ResolutionType> list = this.f23741b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        b bVar = (b) viewHolder;
        bVar.n(this.f23741b.get(i11));
        if (this.f23741b.get(i11) == ResolutionType.AUTO) {
            bVar.f23745b.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(this.f23740a).inflate(R.layout.item_video_quality, viewGroup, false));
    }

    public ResolutionType q() {
        return this.f23742c;
    }

    public void r(ResolutionType resolutionType) {
        this.f23742c = resolutionType;
        if (this.f23741b.isEmpty()) {
            return;
        }
        notifyDataSetChanged();
    }

    public void s(List<ResolutionType> list) {
        this.f23741b.clear();
        this.f23741b.addAll(list);
        notifyDataSetChanged();
    }
}
