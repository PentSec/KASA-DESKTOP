package com.tplink.iot.view.ipcamera.memories.filter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.c;
import com.bumptech.glide.request.g;
import com.tplink.iot.view.ipcamera.setting.i3;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class MemoriesFilterAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<y70.a> f51872a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Set<String> f51873b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f51874c;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f51875a;

        a(b bVar) {
            this.f51875a = bVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str = "" + view.getTag();
            boolean zContains = MemoriesFilterAdapter.this.f51873b.contains(str);
            this.f51875a.f51880d.setImageResource(!zContains ? R.mipmap.home_radio_on : R.mipmap.home_radio_off);
            if (zContains) {
                MemoriesFilterAdapter.this.f51873b.remove(str);
            } else {
                MemoriesFilterAdapter.this.f51873b.add(str);
            }
        }
    }

    private class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f51877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        TextView f51878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        TextView f51879c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ImageView f51880d;

        public b(View view) {
            super(view);
            this.f51877a = (ImageView) view.findViewById(R.id.device_icon);
            this.f51878b = (TextView) view.findViewById(R.id.device_name);
            this.f51879c = (TextView) view.findViewById(R.id.device_location_name);
            this.f51880d = (ImageView) view.findViewById(R.id.item_select);
        }
    }

    public MemoriesFilterAdapter() {
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<y70.a> list = this.f51872a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    void n() {
        this.f51873b.clear();
        notifyDataSetChanged();
    }

    List<String> o() {
        return new ArrayList(this.f51873b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        y70.a aVar = this.f51872a.get(i11);
        b bVar = (b) viewHolder;
        bVar.itemView.setTag(aVar.a());
        bVar.itemView.setOnClickListener(new a(bVar));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append(aVar.a());
        bVar.f51880d.setImageResource(this.f51873b.contains(sb2.toString()) ? R.mipmap.home_radio_on : R.mipmap.home_radio_off);
        bVar.f51878b.setText(aVar.a());
        if (TextUtils.isEmpty(aVar.b())) {
            bVar.f51877a.setImageResource(R.mipmap.iot_house_36);
            bVar.f51879c.setText(R.string.onBoarding_set_location_home);
        } else {
            if (TextUtils.isEmpty(aVar.c())) {
                bVar.f51879c.setText(i3.c(this.f51874c, aVar.b(), true));
                bVar.f51877a.setImageResource(i3.a(this.f51874c, aVar.b()));
                return;
            }
            String strC = aVar.c();
            g gVar = new g();
            gVar.s0(new g00.a());
            c.u(this.f51874c).v(strC).d(gVar).I0(bVar.f51877a);
            bVar.f51879c.setText(aVar.b());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        this.f51874c = viewGroup.getContext();
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_memories_filter, viewGroup, false));
    }

    void p(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f51873b.clear();
        this.f51873b.addAll(list);
        notifyDataSetChanged();
    }

    public void q(List<y70.a> list) {
        this.f51872a.addAll(list);
        notifyDataSetChanged();
    }
}
