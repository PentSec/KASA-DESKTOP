package com.tplink.iot.adapter.quicksetup;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.iot.view.quicksetup.base.d;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import x7.i;

/* JADX INFO: loaded from: classes4.dex */
public class SelectCategoryNewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f24596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private KasaUserFormFactors f24597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected List<DeviceCategoryBean> f24598c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24599d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c f24600e;

    public class CategoryViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f24601a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f24602b;

        public CategoryViewHolder(@NonNull View view) {
            super(view);
            this.f24601a = (TextView) view.findViewById(R.id.tv_category_name);
            this.f24602b = view.findViewById(R.id.divider_line);
        }
    }

    public class ItemViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ImageView f24604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final TextView f24605b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TextView f24606c;

        public ItemViewHolder(View view) {
            super(view);
            this.f24604a = (ImageView) view.findViewById(R.id.image_device);
            this.f24605b = (TextView) view.findViewById(R.id.tv_device);
            this.f24606c = (TextView) view.findViewById(R.id.tv_coming);
            this.itemView.setEnabled(SelectCategoryNewAdapter.this.f24599d);
        }
    }

    class a extends com.tplink.iot.view.quicksetup.base.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeviceCategoryBean f24608b;

        a(DeviceCategoryBean deviceCategoryBean) {
            this.f24608b = deviceCategoryBean;
        }

        @Override // com.tplink.iot.view.quicksetup.base.b
        public void a(View view) {
            if (SelectCategoryNewAdapter.this.f24600e != null) {
                SelectCategoryNewAdapter.this.f24600e.a(this.f24608b);
            }
        }
    }

    class b extends GridLayoutManager.SpanSizeLookup {
        b() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i11) {
            return SelectCategoryNewAdapter.this.f24598c.get(i11).isCategory() ? 2 : 1;
        }
    }

    public interface c {
        void a(DeviceCategoryBean deviceCategoryBean);
    }

    public SelectCategoryNewAdapter(Context context, List<DeviceCategoryBean> list) {
        this.f24596a = context;
        KasaUserFormFactors kasaUserFormFactors = (KasaUserFormFactors) i.u().h().get(KasaUserFormFactors.class);
        this.f24597b = kasaUserFormFactors;
        kasaUserFormFactors.init();
        this.f24598c.addAll(list);
    }

    private static void o(@NonNull List<DeviceCategoryBean> list, @NonNull List<String> list2, @NonNull List<String> list3, @NonNull String str) {
        boolean z11 = false;
        for (String str2 : list2) {
            if (list3.remove(str2)) {
                if (!z11) {
                    list.add(new DeviceCategoryBean(true, str));
                    z11 = true;
                }
                list.add(new DeviceCategoryBean(str2));
            }
        }
    }

    @NonNull
    public static List<DeviceCategoryBean> p(@NonNull Context context, @Nullable List<String> list) {
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        o(arrayList, d.b(), list, context.getString(R.string.iot_cameras));
        o(arrayList, d.c(), list, context.getString(R.string.iot_doorbells));
        o(arrayList, d.g(), list, context.getString(R.string.iot_plugs));
        o(arrayList, d.a(), list, context.getString(R.string.iot_bulbs));
        o(arrayList, d.f(), list, context.getString(R.string.iot_light_strips));
        o(arrayList, d.d(), list, context.getString(R.string.iot_hubs));
        o(arrayList, d.i(), list, context.getString(R.string.iot_sensors));
        o(arrayList, d.j(), list, context.getString(R.string.iot_switches));
        o(arrayList, d.o(), list, context.getString(R.string.iot_thermostats));
        o(arrayList, d.h(), list, context.getString(R.string.iot_robot_vacuums));
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<DeviceCategoryBean> list = this.f24598c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f24598c.get(i11).isCategory() ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new b());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        DeviceCategoryBean deviceCategoryBean = this.f24598c.get(i11);
        if (deviceCategoryBean.isCategory()) {
            ((CategoryViewHolder) viewHolder).f24601a.setText(deviceCategoryBean.getCategoryName());
            return;
        }
        ItemViewHolder itemViewHolder = (ItemViewHolder) viewHolder;
        itemViewHolder.f24604a.setImageResource(qp.a.a(deviceCategoryBean.getDevice(), this.f24597b));
        itemViewHolder.f24605b.setText(qp.a.b(deviceCategoryBean.getDevice(), this.f24596a));
        if (deviceCategoryBean.isEnable()) {
            itemViewHolder.f24604a.setAlpha(1.0f);
            itemViewHolder.f24605b.setTextColor(this.f24596a.getResources().getColor(R.color.common_iot_dark_black));
            itemViewHolder.f24606c.setVisibility(4);
        } else {
            itemViewHolder.f24604a.setAlpha(0.3f);
            itemViewHolder.f24605b.setTextColor(this.f24596a.getResources().getColor(R.color.common_gray_black_color_transparent_50));
            itemViewHolder.f24606c.setVisibility(0);
        }
        itemViewHolder.itemView.setOnClickListener(new a(deviceCategoryBean));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return i11 == 0 ? new CategoryViewHolder(LayoutInflater.from(this.f24596a).inflate(R.layout.layout_item_select_category_name, viewGroup, false)) : new ItemViewHolder(LayoutInflater.from(this.f24596a).inflate(R.layout.layout_item_select_category_new, viewGroup, false));
    }

    public void q(c cVar) {
        this.f24600e = cVar;
    }

    public void r(List<DeviceCategoryBean> list) {
        this.f24598c.clear();
        this.f24598c.addAll(list);
        notifyDataSetChanged();
    }
}
