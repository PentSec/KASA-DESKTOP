package com.tplink.iot.adapter.quicksetup;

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
import com.tplink.libbaseui.base.utils.q;
import java.util.List;
import qp.e;

/* JADX INFO: loaded from: classes4.dex */
public class RoomLocationAdapter extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<RoomInfo> f24587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e f24589d;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f24590a;

        a(int i11) {
            this.f24590a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f24590a != RoomLocationAdapter.this.f24588c && this.f24590a != RoomLocationAdapter.this.getItemCount() - 1) {
                RoomLocationAdapter.this.f24588c = this.f24590a;
                RoomLocationAdapter.this.notifyDataSetChanged();
            }
            if (RoomLocationAdapter.this.f24589d != null) {
                RoomLocationAdapter.this.f24589d.c(view, this.f24590a);
            }
        }
    }

    private class b extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TextView f24592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ImageView f24593b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ImageView f24594c;

        b(View view) {
            super(view);
            this.f24592a = (TextView) view.findViewById(R.id.tv_device_place);
            this.f24593b = (ImageView) view.findViewById(R.id.image_check);
            this.f24594c = (ImageView) view.findViewById(R.id.img_right_arrow);
        }
    }

    public RoomLocationAdapter(Activity activity, List<RoomInfo> list, int i11) {
        this.f24586a = activity;
        this.f24587b = list;
        this.f24588c = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<RoomInfo> list = this.f24587b;
        if (list == null) {
            return 1;
        }
        return 1 + list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        b bVar = (b) viewHolder;
        bVar.f24592a.setText(i11 < p() ? this.f24587b.get(i11).getName() : q.b(R.string.location_custom));
        if (i11 != getItemCount() - 1) {
            bVar.f24593b.setVisibility(0);
            bVar.f24594c.setVisibility(8);
        } else {
            bVar.f24593b.setVisibility(8);
            bVar.f24594c.setVisibility(0);
        }
        bVar.f24593b.setSelected(i11 == this.f24588c);
        bVar.itemView.setOnClickListener(new a(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new b(LayoutInflater.from(this.f24586a).inflate(R.layout.item_qs_room_location, viewGroup, false));
    }

    public int p() {
        List<RoomInfo> list = this.f24587b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void q(e eVar) {
        this.f24589d = eVar;
    }

    public void r(int i11) {
        if (i11 == this.f24588c || i11 >= p()) {
            return;
        }
        this.f24588c = i11;
        notifyDataSetChanged();
    }
}
