package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.activitycenterold.list.ActivityItemViewTypeResolver;
import com.tplink.hellotp.features.activitycenterold.list.ActivityListAdapter;
import com.tplink.hellotp.util.r;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class FilterPickerAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<e> f11695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r9.c f11696b;

    class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }
    }

    public FilterPickerAdapter(List<e> list, r9.c cVar) {
        this.f11695a = list;
        this.f11696b = cVar;
    }

    private View m(ViewGroup viewGroup, int i11) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i11, viewGroup, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f11695a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        try {
            return FilterPickerHelper.h(this.f11695a.get(i11).getClass());
        } catch (IndexOutOfBoundsException e11) {
            r.c(ActivityListAdapter.class.getSimpleName(), "bind view failed, ", e11);
            return ActivityItemViewTypeResolver.a(this.f11695a.get(0).getClass());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i11) {
        try {
            e eVar = this.f11695a.get(i11);
            ((com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.a) aVar.itemView).setActivityFilterDelegate(this.f11696b);
            ((com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.a) aVar.itemView).d(eVar);
        } catch (ClassCastException | IndexOutOfBoundsException e11) {
            r.c(ActivityListAdapter.class.getSimpleName(), "bind view failed, ", e11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new a(m(viewGroup, i11));
    }

    public void p(List<e> list) {
        this.f11695a = list;
    }
}
