package com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers;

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
    private List<c> f11571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j9.c f11572b;

    class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }
    }

    public FilterPickerAdapter(List<c> list, j9.c cVar) {
        this.f11571a = list;
        this.f11572b = cVar;
    }

    private View m(ViewGroup viewGroup, int i11) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i11, viewGroup, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f11571a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        try {
            return FilterPickerHelper.h(this.f11571a.get(i11).getClass());
        } catch (IndexOutOfBoundsException e11) {
            r.c(ActivityListAdapter.class.getSimpleName(), "bind view failed, ", e11);
            return ActivityItemViewTypeResolver.a(this.f11571a.get(0).getClass());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i11) {
        try {
            c cVar = this.f11571a.get(i11);
            ((com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a) aVar.itemView).setActivityFilterDelegate(this.f11572b);
            ((com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.a) aVar.itemView).f(cVar);
        } catch (ClassCastException | IndexOutOfBoundsException e11) {
            r.c(ActivityListAdapter.class.getSimpleName(), "bind view failed, ", e11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new a(m(viewGroup, i11));
    }
}
