package com.tplink.iot.adapter.group;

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
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.q;
import java.util.List;
import qp.e;

/* JADX INFO: loaded from: classes4.dex */
public class GroupRoomLocationAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<RoomInfo> f24186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e f24188d;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24189a;

        a(int i11) {
            this.f24189a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f24189a != GroupRoomLocationAdapter.this.f24187c && this.f24189a != GroupRoomLocationAdapter.this.getItemCount() - 1) {
                GroupRoomLocationAdapter.this.f24187c = this.f24189a;
                GroupRoomLocationAdapter.this.notifyDataSetChanged();
            }
            if (GroupRoomLocationAdapter.this.f24188d != null) {
                GroupRoomLocationAdapter.this.f24188d.c(view, this.f24189a);
            }
        }
    }

    private class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f24191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f24192b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f24193c;

        b(View view) {
            super(view);
            this.f24191a = (TextView) view.findViewById(R.id.tv_device_place);
            this.f24192b = (ImageView) view.findViewById(R.id.image_check);
            this.f24193c = (ImageView) view.findViewById(R.id.img_right_arrow);
        }
    }

    public GroupRoomLocationAdapter(Activity activity, List<RoomInfo> list, int i11) {
        this.f24185a = activity;
        this.f24186b = list;
        this.f24187c = i11;
    }

    private int p() {
        return m.i() ? R.layout.item_group_room_location_kasaui : R.layout.item_group_room_location;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RoomInfo> list = this.f24186b;
        if (list == null) {
            return 1;
        }
        return 1 + list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        b bVar = (b) viewHolder;
        bVar.f24191a.setText(i11 < q() ? this.f24186b.get(i11).getName() : q.b(R.string.location_custom));
        if (i11 != getItemCount() - 1) {
            bVar.f24192b.setVisibility(0);
            bVar.f24193c.setVisibility(8);
        } else {
            bVar.f24192b.setVisibility(8);
            bVar.f24193c.setVisibility(0);
        }
        bVar.f24192b.setSelected(i11 == this.f24187c);
        bVar.itemView.setOnClickListener(new a(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(this.f24185a).inflate(p(), viewGroup, false));
    }

    public int q() {
        List<RoomInfo> list = this.f24186b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void r(e eVar) {
        this.f24188d = eVar;
    }

    public void s(int i11) {
        if (i11 == this.f24187c || i11 >= q()) {
            return;
        }
        this.f24187c = i11;
        notifyDataSetChanged();
    }
}
