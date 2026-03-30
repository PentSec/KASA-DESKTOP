package com.tplink.iot.adapter.quicksetup;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.List;
import qp.DeviceCategoryV2Bean;

/* JADX INFO: loaded from: classes4.dex */
public class SelectCategoryV2Adapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<DeviceCategoryV2Bean> f24612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f24613c;

    class a extends com.tplink.iot.view.quicksetup.base.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeviceCategoryV2Bean f24614b;

        a(DeviceCategoryV2Bean deviceCategoryV2Bean) {
            this.f24614b = deviceCategoryV2Bean;
        }

        @Override // com.tplink.iot.view.quicksetup.base.b
        public void a(View view) {
            if (SelectCategoryV2Adapter.this.f24613c != null) {
                SelectCategoryV2Adapter.this.f24613c.a(this.f24614b);
            }
        }
    }

    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ImageView f24616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final TextView f24617b;

        public b(View view) {
            super(view);
            this.f24616a = (ImageView) view.findViewById(R.id.iv_device);
            this.f24617b = (TextView) view.findViewById(R.id.tv_device);
        }
    }

    public interface c {
        void a(DeviceCategoryV2Bean deviceCategoryV2Bean);
    }

    public SelectCategoryV2Adapter(Context context, List<DeviceCategoryV2Bean> list) {
        ArrayList arrayList = new ArrayList();
        this.f24612b = arrayList;
        this.f24611a = context;
        arrayList.addAll(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<DeviceCategoryV2Bean> list = this.f24612b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void n(c cVar) {
        this.f24613c = cVar;
    }

    public void o(List<DeviceCategoryV2Bean> list) {
        this.f24612b.clear();
        this.f24612b.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        DeviceCategoryV2Bean deviceCategoryV2Bean = this.f24612b.get(i11);
        b bVar = (b) viewHolder;
        bVar.f24616a.setImageResource(deviceCategoryV2Bean.getAvatarResId());
        bVar.f24617b.setText(deviceCategoryV2Bean.getCategoryName());
        bVar.itemView.setOnClickListener(new a(deviceCategoryV2Bean));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(this.f24611a).inflate(R.layout.layout_item_select_category_v2, viewGroup, false));
    }
}
