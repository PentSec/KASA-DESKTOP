package com.tplink.hellotp.features.device.devicedeleter.hub;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubDeleteListAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<rd.a> f14920a;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TextView f14921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f14922b;

        public a(View view) {
            super(view);
            this.f14921a = (TextView) view.findViewById(i.text_title);
            this.f14922b = (TextView) view.findViewById(i.text_subtitle);
        }

        public void k(rd.a aVar) {
            this.f14921a.setText(aVar.a());
            this.f14922b.setText(this.itemView.getContext().getString(p.text_camera_num, Integer.valueOf(aVar.b())));
        }
    }

    public CameraHubDeleteListAdapter(List<rd.a> list) {
        this.f14920a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f14920a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, int i11) {
        aVar.k(this.f14920a.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(j.item_delete_camera_hub_child_list, viewGroup, false));
    }
}
