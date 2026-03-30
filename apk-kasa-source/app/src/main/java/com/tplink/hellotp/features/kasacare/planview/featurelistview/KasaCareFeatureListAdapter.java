package com.tplink.hellotp.features.kasacare.planview.featurelistview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.util.r;
import java.util.List;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class KasaCareFeatureListAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<oh.a> f17908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17909b;

    class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }
    }

    public KasaCareFeatureListAdapter(List<oh.a> list, boolean z11) {
        this.f17908a = list;
        this.f17909b = z11;
    }

    private View m(ViewGroup viewGroup, int i11) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i11, viewGroup, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.f17909b) {
            return this.f17908a.size();
        }
        if (this.f17908a.isEmpty()) {
            return 0;
        }
        return this.f17908a.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f17909b ? j.view_kasa_care_free_trial_feature_item : i11 == 0 ? j.view_kasa_care_feature_header : j.view_kasa_care_feature_item;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull a aVar, int i11) {
        oh.a aVar2;
        try {
            View view = aVar.itemView;
            if (this.f17909b) {
                aVar2 = this.f17908a.get(i11);
            } else if (i11 == 0) {
                return;
            } else {
                aVar2 = this.f17908a.get(i11 - 1);
            }
            ((KasaCareFeatureItemView) view).w(aVar2, this.f17909b);
        } catch (ClassCastException | IndexOutOfBoundsException unused) {
            r.b(KasaCareFeatureListAdapter.class.getSimpleName(), "Failed to bind");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new a(m(viewGroup, i11));
    }
}
