package com.tplink.iot.adapter.home;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.j;

/* JADX INFO: loaded from: classes4.dex */
public class HomeSpaceItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24253a;

    public HomeSpaceItemDecoration(Context context) {
        this.f24253a = j.a(context, 5.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i11 = this.f24253a;
        rect.left = i11;
        rect.right = i11;
    }
}
