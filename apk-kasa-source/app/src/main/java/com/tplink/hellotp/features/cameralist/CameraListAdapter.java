package com.tplink.hellotp.features.cameralist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.cameralist.item.CameraListItemView;
import com.tplink.hellotp.util.r;
import java.util.List;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class CameraListAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f12249c = "CameraListAdapter";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ia.a f12250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<com.tplink.hellotp.features.cameralist.a> f12251b;

    static class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }
    }

    public CameraListAdapter(List<com.tplink.hellotp.features.cameralist.a> list, ia.a aVar) {
        this.f12251b = list;
        this.f12250a = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f12251b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i11) {
        com.tplink.hellotp.features.cameralist.a aVar2 = this.f12251b.get(i11);
        ((CameraListItemView) aVar.itemView).setCameraListContainerDelegate(this.f12250a);
        ((CameraListItemView) aVar.itemView).E(aVar2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(j.view_camera_list_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onViewAttachedToWindow(a aVar) {
        super.onViewAttachedToWindow(aVar);
        int adapterPosition = aVar.getAdapterPosition();
        List<com.tplink.hellotp.features.cameralist.a> list = this.f12251b;
        if (list == null || list.size() <= 0) {
            r.b(f12249c, "Unable to handle attach view for: " + adapterPosition + ". Camera list is empty.");
            return;
        }
        if (adapterPosition >= 0 && adapterPosition < this.f12251b.size()) {
            ((CameraListItemView) aVar.itemView).K(this.f12251b.get(adapterPosition), true);
            return;
        }
        r.b(f12249c, "Unable to handle attach view for: " + adapterPosition + ". Position is out of bounds.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onViewDetachedFromWindow(a aVar) {
        super.onViewDetachedFromWindow(aVar);
        ((CameraListItemView) aVar.itemView).M();
    }

    public void q(List<com.tplink.hellotp.features.cameralist.a> list) {
        this.f12251b = list;
    }
}
