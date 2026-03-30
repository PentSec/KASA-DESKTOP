package com.tplink.hellotp.ui.adapter.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class PaddingItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22330b;

    public PaddingItemDecoration(int i11) {
        this.f22329a = i11;
        this.f22330b = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i11 = this.f22329a;
        int i12 = this.f22330b;
        rect.set(i11, i12, i11, i12);
    }

    public PaddingItemDecoration(int i11, int i12) {
        this.f22329a = i11;
        this.f22330b = i12;
    }
}
