package com.tplink.iot.kasadevices.common.adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.kasa_android.R;
import java.util.List;
import qp.e;

/* JADX INFO: loaded from: classes4.dex */
public class RoomLocationKasaStyleAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f42159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<RoomInfo> f42160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e f42162d;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f42163a;

        a(int i11) {
            this.f42163a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f42163a != RoomLocationKasaStyleAdapter.this.f42161c) {
                RoomLocationKasaStyleAdapter.this.f42161c = this.f42163a;
                RoomLocationKasaStyleAdapter.this.notifyDataSetChanged();
            }
            if (RoomLocationKasaStyleAdapter.this.f42162d != null) {
                RoomLocationKasaStyleAdapter.this.f42162d.c(view, this.f42163a);
            }
        }
    }

    private class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f42165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f42166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f42167c;

        b(View view) {
            super(view);
            this.f42165a = (TextView) view.findViewById(R.id.tv_device_place);
            this.f42166b = (ImageView) view.findViewById(R.id.image_check);
            this.f42167c = (ImageView) view.findViewById(R.id.img_right_arrow);
        }
    }

    public RoomLocationKasaStyleAdapter(Activity activity, List<RoomInfo> list, int i11) {
        this.f42159a = activity;
        this.f42160b = list;
        this.f42161c = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RoomInfo> list = this.f42160b;
        if (list == null) {
            return 1;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) int i11) {
        b bVar = (b) viewHolder;
        bVar.f42165a.setText(this.f42160b.get(i11).getName());
        bVar.f42167c.setVisibility(8);
        bVar.f42166b.setSelected(i11 == this.f42161c);
        bVar.f42166b.setVisibility(i11 == this.f42161c ? 0 : 8);
        bVar.itemView.setOnClickListener(new a(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(this.f42159a).inflate(R.layout.item_qs_room_location_kasa_style, viewGroup, false));
    }

    public int p() {
        List<RoomInfo> list = this.f42160b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void q(e eVar) {
        this.f42162d = eVar;
    }

    public void r(int i11) {
        if (i11 == this.f42161c || i11 >= p()) {
            return;
        }
        this.f42161c = i11;
        notifyDataSetChanged();
    }
}
