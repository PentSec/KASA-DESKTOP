package com.tplink.hellotp.features.device.picker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.ui.picker.list.AbstractListRowPickerViewHolder;
import com.tplink.hellotp.ui.picker.list.AbstractPickerListAdapter;
import com.tplink.smarthome.model.PortraitManager;
import je.a;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class DevicePickerListAdapter extends AbstractPickerListAdapter<a, ViewHolder> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected DeviceImageResolver f15400g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15401i;

    public static class ViewHolder extends AbstractListRowPickerViewHolder<a> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final DeviceImageResolver f15402k;

        public ViewHolder(View view, wn.a aVar, DeviceImageResolver deviceImageResolver) {
            super(view, aVar);
            this.f15402k = deviceImageResolver;
        }

        private void o(a aVar) {
            this.f22651f.setActivated(c());
            this.f22651f.setImageDrawable(this.f15402k.a(aVar.j()));
        }

        @Override // com.tplink.hellotp.ui.picker.list.AbstractListRowPickerViewHolder, com.tplink.hellotp.ui.picker.list.AbstractPickerViewHolder, un.d
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void g(a aVar) {
            super.g(aVar);
            o(aVar);
            this.itemView.setEnabled(aVar.getIsSelectable());
            this.itemView.setAlpha(aVar.getIsSelectable() ? 1.0f : 0.5f);
        }
    }

    public DevicePickerListAdapter(Context context, boolean z11, int i11) {
        super(context, z11);
        this.f15401i = 0;
        this.f15400g = new DeviceImageResolver(PortraitManager.D(context), context.getResources(), context);
        this.f15401i = i11;
    }

    private int x() {
        int i11 = this.f15401i;
        return i11 == 0 ? j.layout_common_picker_item : i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(x(), viewGroup, false), this.f22663b, this.f15400g);
    }
}
