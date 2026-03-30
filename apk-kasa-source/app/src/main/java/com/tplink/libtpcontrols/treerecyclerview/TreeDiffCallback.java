package com.tplink.libtpcontrols.treerecyclerview;

import androidx.recyclerview.widget.DiffUtil;
import java.util.List;
import k60.a;

/* JADX INFO: loaded from: classes6.dex */
public class TreeDiffCallback extends DiffUtil.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<a> f69397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<a> f69398b;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areContentsTheSame(int i11, int i12) {
        return this.f69397a.get(i11).equals(this.f69398b.get(i12));
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public boolean areItemsTheSame(int i11, int i12) {
        a aVar = this.f69397a.get(i11);
        a aVar2 = this.f69398b.get(i12);
        if (aVar.b() != aVar2.b() || ((aVar.a() == null && aVar2.a() == null) || aVar.a() == null || aVar2.a() == null)) {
            return false;
        }
        return aVar.a().equals(aVar2.a());
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getNewListSize() {
        return this.f69398b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public int getOldListSize() {
        return this.f69397a.size();
    }
}
