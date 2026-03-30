package com.tplink.hellotp.features.cloudlocalesetting.editlocalesetting;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.hellotp.ui.CheckableImageView;
import com.tplink.hellotp.ui.adapter.SimpleSwappingHolder;
import com.tplink.hellotp.ui.picker.list.AbstractPickerListAdapter;
import qa.d;
import u7.i;
import u7.j;
import wn.a;

/* JADX INFO: loaded from: classes3.dex */
public class LocalePickerListAdapter extends AbstractPickerListAdapter<d, ViewHolder> {

    public static class ViewHolder extends SimpleSwappingHolder implements un.d<d> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private TextView f12459f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private CheckableImageView f12460g;

        public ViewHolder(View view, a aVar) {
            super(view, aVar);
            this.f12459f = (TextView) view.findViewById(i.item_title);
            this.f12460g = (CheckableImageView) view.findViewById(i.checkbox);
        }

        @Override // un.d
        public void b(boolean z11) {
            this.f12460g.setChecked(z11);
        }

        @Override // un.d
        public boolean c() {
            return this.f12460g.isSelected();
        }

        @Override // un.d
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void g(d dVar) {
            this.f12459f.setText(dVar.getName());
            this.f12460g.setChecked(dVar.getIsSelected());
        }
    }

    protected LocalePickerListAdapter(Context context, boolean z11) {
        super(context, z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(j.view_settings_cell_with_radio_button, viewGroup, false), this.f22663b);
    }
}
