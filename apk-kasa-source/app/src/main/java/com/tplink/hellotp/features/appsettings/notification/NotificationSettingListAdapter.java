package com.tplink.hellotp.features.appsettings.notification;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplinkra.common.utils.Utils;
import java.util.List;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class NotificationSettingListAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<com.tplink.hellotp.features.appsettings.notification.a> f12238a;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TextView f12239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ImageView f12240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private SwitchWithProgressView f12241c;

        public a(View view) {
            super(view);
            this.f12239a = (TextView) view.findViewById(i.text_control_name);
            this.f12240b = (ImageView) view.findViewById(i.image_row_start);
            this.f12241c = (SwitchWithProgressView) view.findViewById(i.switch_with_progress_view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (Utils.i0(this.f12238a)) {
            return 0;
        }
        return this.f12238a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        com.tplink.hellotp.features.appsettings.notification.a aVar = this.f12238a.get(i11);
        return (aVar == null || !b.c(aVar.e())) ? j.layout_setting_control_row_view_template : j.layout_setting_control_row_view_with_switch_template;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, int i11) {
        com.tplink.hellotp.features.appsettings.notification.a aVar2 = this.f12238a.get(i11);
        if (aVar.f12240b != null) {
            aVar.f12240b.setVisibility(0);
            aVar.f12240b.setActivated(true);
            aVar.f12240b.setImageDrawable(aVar2.c());
        }
        if (aVar.f12239a != null) {
            aVar.f12239a.setText(aVar2.d());
        }
        if (aVar.f12241c != null) {
            aVar.f12241c.setEnableState(aVar2.b(), true);
        }
        o(aVar, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(i11, viewGroup, false));
    }

    private void o(a aVar, int i11) {
    }
}
