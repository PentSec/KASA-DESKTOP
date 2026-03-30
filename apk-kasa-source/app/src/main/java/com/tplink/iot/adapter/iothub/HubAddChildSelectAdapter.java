package com.tplink.iot.adapter.iothub;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.quicksetup.DeviceCategoryBean;
import com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter;
import com.tplink.kasa_android.R;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class HubAddChildSelectAdapter extends SelectCategoryNewAdapter {
    public HubAddChildSelectAdapter(Context context, List<DeviceCategoryBean> list) {
        super(context, list);
    }

    @Override // com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        super.onBindViewHolder(viewHolder, i11);
        if (this.f24598c.get(i11).isCategory()) {
            ((SelectCategoryNewAdapter.CategoryViewHolder) viewHolder).f24602b.setVisibility(8);
        }
    }

    @Override // com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == 0 ? new SelectCategoryNewAdapter.CategoryViewHolder(LayoutInflater.from(this.f24596a).inflate(R.layout.layout_item_select_category_name, viewGroup, false)) : new SelectCategoryNewAdapter.ItemViewHolder(LayoutInflater.from(this.f24596a).inflate(R.layout.layout_hub_add_child_select_item, viewGroup, false));
    }
}
