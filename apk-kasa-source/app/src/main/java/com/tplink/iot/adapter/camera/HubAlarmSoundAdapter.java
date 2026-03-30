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
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.HubAlarmSoundConfig;
import g80.i;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class HubAlarmSoundAdapter extends RecyclerView.Adapter<RingSoundViewHolder> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BatteryCamAlarmSettingsViewModel f23682b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<String> f23681a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23683c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f23684d = false;

    public static class RingSoundViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ImageView f23685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextView f23686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ImageView f23687c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final LottieAnimationView f23688d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final FrameLayout f23689e;

        public RingSoundViewHolder(@NonNull View view) {
            super(view);
            this.f23685a = (ImageView) view.findViewById(R.id.iv_select_icon);
            this.f23686b = (TextView) view.findViewById(R.id.tv_sound_name);
            this.f23687c = (ImageView) view.findViewById(R.id.iv_play);
            this.f23688d = (LottieAnimationView) view.findViewById(R.id.lav_play_anim);
            this.f23689e = (FrameLayout) view.findViewById(R.id.fl_play_container);
        }
    }

    public HubAlarmSoundAdapter(BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel) {
        this.f23682b = batteryCamAlarmSettingsViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(String str, View view) {
        this.f23682b.P1(new HubAlarmSoundConfig(((HubAlarmSoundConfig) i.f(this.f23682b.f60776w, new HubAlarmSoundConfig((Integer) 0, ""))).getSirenVolume(), str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(String str, View view) {
        this.f23682b.o0(str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f23681a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull RingSoundViewHolder ringSoundViewHolder, int i11) {
        final String str = this.f23681a.get(i11);
        ringSoundViewHolder.f23686b.setText(str);
        ringSoundViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: ep.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f75306a.o(str, view);
            }
        });
        ringSoundViewHolder.f23689e.setOnClickListener(new View.OnClickListener() { // from class: ep.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f75308a.p(str, view);
            }
        });
        if (this.f23683c != i11) {
            ringSoundViewHolder.f23685a.setVisibility(4);
            ringSoundViewHolder.f23689e.setVisibility(4);
            return;
        }
        ringSoundViewHolder.f23685a.setVisibility(0);
        ringSoundViewHolder.f23689e.setVisibility(0);
        if (this.f23684d) {
            ringSoundViewHolder.f23687c.setVisibility(8);
            ringSoundViewHolder.f23688d.setVisibility(0);
            ringSoundViewHolder.f23688d.q();
        } else {
            ringSoundViewHolder.f23687c.setVisibility(0);
            ringSoundViewHolder.f23688d.p();
            ringSoundViewHolder.f23688d.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public RingSoundViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new RingSoundViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ring_sound_type, viewGroup, false));
    }

    public void s(ArrayList<String> arrayList) {
        this.f23681a.clear();
        this.f23681a.addAll(arrayList);
        notifyDataSetChanged();
    }

    public void t(int i11, boolean z11) {
        this.f23683c = i11;
        this.f23684d = z11;
        notifyDataSetChanged();
    }
}
