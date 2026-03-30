package com.tplink.hellotp.features.devicesettings.camera.patrolsettings.adapter;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.c;
import com.tplink.hellotp.features.devicesettings.camera.patrolsettings.KCPatrolModeSettingFragment;
import com.tplink.hellotp.ui.ImageTransformation.RoundedCornersTransformation;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.r;
import java.util.ArrayList;
import java.util.List;
import u7.h;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class PresetListAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f16507c = "PresetListAdapter";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static List<sf.a> f16508d = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    gh.a f16509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Resources f16510b;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private TextView f16511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private TextView f16512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private ImageView f16513c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private ImageView f16514d;

        public a(View view) {
            super(view);
            this.f16511a = (TextView) view.findViewById(i.preset_name_text);
            this.f16512b = (TextView) view.findViewById(i.layover_duration_text);
            this.f16514d = (ImageView) view.findViewById(i.image_navigation_arrow);
            this.f16513c = (ImageView) view.findViewById(i.preset_preview_image);
        }

        public void k(sf.a aVar) {
            if (!aVar.b()) {
                this.f16513c.setImageResource(h.preset_patrol_setting_empty_snashopt_circular_holder);
                this.f16514d.setVisibility(4);
                this.f16512b.setVisibility(4);
                this.f16511a.setText(aVar.c());
                return;
            }
            this.f16511a.setText(aVar.c());
            this.f16512b.setText(tf.a.a(PresetListAdapter.this.f16510b, aVar.e().intValue()));
            this.f16514d.setVisibility(0);
            this.f16512b.setVisibility(0);
            r.a(PresetListAdapter.f16507c, "Preset index = " + aVar.a() + " ,snapshotURL= " + aVar.d());
            new RoundedCornersTransformation(this.itemView.getContext(), a0.e(2), 0);
            c.u(this.itemView.getContext()).v(aVar.d()).j(com.bumptech.glide.load.engine.h.f2865b).p0(true).n(h.camera_preset_placeholder).I0(this.f16513c);
        }
    }

    public PresetListAdapter(List<sf.a> list, Resources resources) {
        this.f16510b = resources;
        f16508d = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return KCPatrolModeSettingFragment.f16472z;
    }

    public sf.a n(int i11) {
        return f16508d.get(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, int i11) {
        aVar.k(f16508d.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(j.patrol_mode_user_defined_preset_list_row_view, viewGroup, false);
        a aVar = new a(viewInflate);
        this.f16509a = new gh.a(viewInflate);
        return aVar;
    }
}
