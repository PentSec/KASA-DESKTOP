package com.tplink.iot.adapter.home;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.j;

/* JADX INFO: loaded from: classes4.dex */
public class HomeShortcutItemDecoration extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24252a;

    public HomeShortcutItemDecoration(Context context) {
        this.f24252a = j.a(context, 16.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getChildAdapterPosition(view) == 0) {
            if (n00.a.d(view.getContext())) {
                rect.right = this.f24252a;
            } else {
                rect.left = this.f24252a;
            }
        }
    }
}
