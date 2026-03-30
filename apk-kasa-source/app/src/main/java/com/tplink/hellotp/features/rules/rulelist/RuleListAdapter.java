package com.tplink.hellotp.features.rules.rulelist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import cm.b;
import cm.d;
import com.tplink.hellotp.features.rules.rulelist.item.AbstractRuleItemView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RuleListAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<b> f20460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f20461b;

    class a extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f20462a;

        public a(View view) {
            super(view);
        }

        public long l() {
            return this.f20462a;
        }
    }

    public RuleListAdapter(List<b> list, d dVar) {
        this.f20460a = list;
        this.f20461b = dVar;
    }

    private View n(ViewGroup viewGroup, int i11) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i11, viewGroup, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f20460a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return cm.a.b(this.f20460a.get(i11).b());
    }

    public List<b> m() {
        return this.f20460a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i11) {
        b bVar = this.f20460a.get(i11);
        aVar.f20462a = bVar.f();
        ((AbstractRuleItemView) aVar.itemView).setRuleListContainerDelegate(this.f20461b);
        ((AbstractRuleItemView) aVar.itemView).b(bVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new a(n(viewGroup, i11));
    }

    public void q(List<b> list) {
        this.f20460a = list;
    }
}
