package com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.selecthub;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ChildSelectHubViewHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f18951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f18952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RecyclerView f18953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f18954d;

    class a extends RecyclerView.Adapter<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        List<String> f18955a;

        public a(List<String> list) {
            this.f18955a = list;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f18955a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NonNull b bVar, int i11) {
            bVar.f18957a.setText(this.f18955a.get(i11));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return ChildSelectHubViewHolder.this.new b(LayoutInflater.from(viewGroup.getContext()).inflate(j.item_child_select_hub_subview, viewGroup, false));
        }
    }

    class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f18957a;

        public b(View view) {
            super(view);
            this.f18957a = (TextView) view.findViewById(i.tv_camera_alias);
        }
    }

    public ChildSelectHubViewHolder(View view) {
        super(view);
        this.f18951a = (ImageView) view.findViewById(i.image_device);
        this.f18952b = (TextView) view.findViewById(i.tv_hub_alias);
        this.f18953c = (RecyclerView) view.findViewById(i.camera_list);
        this.f18954d = (ImageView) view.findViewById(i.image_right_arrow);
    }

    private List<String> l(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return Collections.emptyList();
        }
        List<DeviceContext> listX = x7.i.u().c().x(deviceContext);
        if (listX == null || listX.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (DeviceContext deviceContext2 : listX) {
            if (!TextUtils.isEmpty(deviceContext2.getDeviceAlias())) {
                arrayList.add(deviceContext2.getDeviceAlias());
            }
        }
        return arrayList;
    }

    public void k(hj.a aVar, Drawable drawable) {
        this.f18952b.setText(aVar.c());
        this.f18951a.setActivated(true);
        this.f18951a.setImageDrawable(drawable);
        this.itemView.setAlpha(aVar.d() ? 0.5f : 1.0f);
        this.f18954d.setVisibility(aVar.d() ? 4 : 0);
        a aVar2 = new a(l(aVar.b()));
        this.f18953c.setLayoutManager(new LinearLayoutManager(this.itemView.getContext()));
        this.f18953c.setAdapter(aVar2);
        aVar2.notifyDataSetChanged();
    }
}
