package com.tplink.iot.adapter.camera;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.viewmodel.ipcamera.setting.DoorBellRingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.CommonSoundConfig;
import g80.i;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RingSoundAdapter extends RecyclerView.Adapter<RingSoundViewHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DoorBellRingViewModel f23732b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f23731a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23733c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f23734d = false;

    public static class RingSoundViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImageView f23735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f23736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ImageView f23737c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final LottieAnimationView f23738d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final FrameLayout f23739e;

        public RingSoundViewHolder(@NonNull View view) {
            super(view);
            this.f23735a = (ImageView) view.findViewById(R.id.iv_select_icon);
            this.f23736b = (TextView) view.findViewById(R.id.tv_sound_name);
            this.f23737c = (ImageView) view.findViewById(R.id.iv_play);
            this.f23738d = (LottieAnimationView) view.findViewById(R.id.lav_play_anim);
            this.f23739e = (FrameLayout) view.findViewById(R.id.fl_play_container);
        }
    }

    public RingSoundAdapter(DoorBellRingViewModel doorBellRingViewModel) {
        this.f23732b = doorBellRingViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(String str, View view) {
        this.f23732b.w0(new CommonSoundConfig(((CommonSoundConfig) i.f(this.f23732b.f60009o, new CommonSoundConfig((Integer) 0, ""))).getVolume(), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(String str, View view) {
        this.f23732b.x0(str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f23731a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull RingSoundViewHolder ringSoundViewHolder, int i11) {
        final String str = this.f23731a.get(i11);
        ringSoundViewHolder.f23736b.setText(str);
        ringSoundViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: ep.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f75332a.o(str, view);
            }
        });
        ringSoundViewHolder.f23739e.setOnClickListener(new View.OnClickListener() { // from class: ep.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f75334a.p(str, view);
            }
        });
        if (this.f23733c != i11) {
            ringSoundViewHolder.f23735a.setVisibility(4);
            ringSoundViewHolder.f23739e.setVisibility(4);
            return;
        }
        ringSoundViewHolder.f23735a.setVisibility(0);
        ringSoundViewHolder.f23739e.setVisibility(0);
        if (this.f23734d) {
            ringSoundViewHolder.f23737c.setVisibility(8);
            ringSoundViewHolder.f23738d.setVisibility(0);
            ringSoundViewHolder.f23738d.q();
        } else {
            ringSoundViewHolder.f23737c.setVisibility(0);
            ringSoundViewHolder.f23738d.p();
            ringSoundViewHolder.f23738d.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public RingSoundViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new RingSoundViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ring_sound_type, viewGroup, false));
    }

    public void s(ArrayList<String> arrayList) {
        this.f23731a.clear();
        this.f23731a.addAll(arrayList);
        notifyDataSetChanged();
    }

    public void t(int i11, boolean z11) {
        this.f23733c = i11;
        this.f23734d = z11;
        notifyDataSetChanged();
    }
}
