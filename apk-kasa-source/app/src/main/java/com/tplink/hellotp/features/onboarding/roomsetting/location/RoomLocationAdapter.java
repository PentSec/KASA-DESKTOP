package com.tplink.hellotp.features.onboarding.roomsetting.location;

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
import com.tplink.libbaseui.base.utils.q;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RoomLocationAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f19353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<RoomInfo> f19354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private pk.a f19356d;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f19357a;

        a(int i11) {
            this.f19357a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f19357a != RoomLocationAdapter.this.f19355c && this.f19357a != RoomLocationAdapter.this.getItemCount() - 1) {
                RoomLocationAdapter.this.f19355c = this.f19357a;
                RoomLocationAdapter.this.notifyDataSetChanged();
            }
            if (RoomLocationAdapter.this.f19356d != null) {
                RoomLocationAdapter.this.f19356d.c(view, this.f19357a);
            }
        }
    }

    private class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f19359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f19360b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f19361c;

        b(View view) {
            super(view);
            this.f19359a = (TextView) view.findViewById(i.tv_device_place);
            this.f19360b = (ImageView) view.findViewById(i.image_check);
            this.f19361c = (ImageView) view.findViewById(i.img_right_arrow);
        }
    }

    public RoomLocationAdapter(Activity activity, List<RoomInfo> list, int i11) {
        this.f19353a = activity;
        this.f19354b = list;
        this.f19355c = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RoomInfo> list = this.f19354b;
        if (list == null) {
            return 1;
        }
        return 1 + list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) int i11) {
        b bVar = (b) viewHolder;
        bVar.f19359a.setText(i11 < p() ? this.f19354b.get(i11).getName() : q.b(p.location_custom));
        if (i11 != getItemCount() - 1) {
            bVar.f19360b.setVisibility(0);
            bVar.f19361c.setVisibility(8);
        } else {
            bVar.f19360b.setVisibility(8);
            bVar.f19361c.setVisibility(0);
        }
        bVar.f19360b.setSelected(i11 == this.f19355c);
        bVar.itemView.setOnClickListener(new a(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(this.f19353a).inflate(j.item_room_setting, viewGroup, false));
    }

    public int p() {
        List<RoomInfo> list = this.f19354b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void q(pk.a aVar) {
        this.f19356d = aVar;
    }
}
