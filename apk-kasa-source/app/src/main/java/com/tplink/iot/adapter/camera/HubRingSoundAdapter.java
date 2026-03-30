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

/* JADX INFO: loaded from: classes4.dex */
public class HubRingSoundAdapter extends RecyclerView.Adapter<RingSoundViewHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DoorBellRingViewModel f23691b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<String> f23690a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23692c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f23693d = false;

    public static class RingSoundViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImageView f23694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f23695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ImageView f23696c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final LottieAnimationView f23697d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final FrameLayout f23698e;

        public RingSoundViewHolder(@NonNull View view) {
            super(view);
            this.f23694a = (ImageView) view.findViewById(R.id.iv_select_icon);
            this.f23695b = (TextView) view.findViewById(R.id.tv_sound_name);
            this.f23696c = (ImageView) view.findViewById(R.id.iv_play);
            this.f23697d = (LottieAnimationView) view.findViewById(R.id.lav_play_anim);
            this.f23698e = (FrameLayout) view.findViewById(R.id.fl_play_container);
        }
    }

    public HubRingSoundAdapter(DoorBellRingViewModel doorBellRingViewModel) {
        this.f23691b = doorBellRingViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(String str, View view) {
        this.f23691b.s0(new CommonSoundConfig(((CommonSoundConfig) i.f(this.f23691b.f60010p, new CommonSoundConfig((Integer) 0, ""))).getVolume(), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(String str, View view) {
        this.f23691b.u0(str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f23690a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull RingSoundViewHolder ringSoundViewHolder, int i11) {
        final String str = this.f23690a.get(i11);
        ringSoundViewHolder.f23695b.setText(str);
        ringSoundViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: ep.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f75310a.o(str, view);
            }
        });
        ringSoundViewHolder.f23698e.setOnClickListener(new View.OnClickListener() { // from class: ep.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f75312a.p(str, view);
            }
        });
        if (this.f23692c != i11) {
            ringSoundViewHolder.f23694a.setVisibility(4);
            ringSoundViewHolder.f23698e.setVisibility(4);
            return;
        }
        ringSoundViewHolder.f23694a.setVisibility(0);
        ringSoundViewHolder.f23698e.setVisibility(0);
        if (this.f23693d) {
            ringSoundViewHolder.f23696c.setVisibility(8);
            ringSoundViewHolder.f23697d.setVisibility(0);
            ringSoundViewHolder.f23697d.q();
        } else {
            ringSoundViewHolder.f23696c.setVisibility(0);
            ringSoundViewHolder.f23697d.p();
            ringSoundViewHolder.f23697d.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public RingSoundViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new RingSoundViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ring_sound_type, viewGroup, false));
    }

    public void s(ArrayList<String> arrayList) {
        this.f23690a.clear();
        this.f23690a.addAll(arrayList);
        notifyDataSetChanged();
    }

    public void t(int i11, boolean z11) {
        this.f23692c = i11;
        this.f23693d = z11;
        notifyDataSetChanged();
    }
}
