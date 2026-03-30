package com.tplink.hellotp.features.device.detail.camera.activitylist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.util.r;
import fa.b;
import java.util.List;
import u7.j;
import ub.c;

/* JADX INFO: loaded from: classes3.dex */
public class CameraActivityListAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<b> f12769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ub.b f12770b;

    class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }
    }

    public CameraActivityListAdapter(ub.b bVar) {
        this.f12770b = bVar;
    }

    private View o(ViewGroup viewGroup, int i11) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i11, viewGroup, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<b> list = this.f12769a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        try {
            return this.f12769a.get(i11) instanceof c ? j.view_camera_detail_activity_item : j.view_camera_activity_view_more_item;
        } catch (IndexOutOfBoundsException e11) {
            r.c(CameraActivityListAdapter.class.getSimpleName(), "bind view failed, ", e11);
            return j.view_camera_detail_activity_item;
        }
    }

    @Nullable
    public b m() {
        List<b> list = this.f12769a;
        if (list == null || list.size() == 0) {
            return null;
        }
        return this.f12769a.get(0);
    }

    @Nullable
    public b n() {
        List<b> list = this.f12769a;
        if (list == null || list.size() == 0) {
            return null;
        }
        return this.f12769a.get(r0.size() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, int i11) {
        try {
            ((ub.a) aVar.itemView).c(this.f12769a.get(i11));
            ((ub.a) aVar.itemView).setItemViewDelegate(this.f12770b);
        } catch (ClassCastException | IndexOutOfBoundsException e11) {
            r.c(CameraActivityListAdapter.class.getSimpleName(), "bind view failed, ", e11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new a(o(viewGroup, i11));
    }

    public void r(List<b> list) {
        this.f12769a = list;
    }
}
