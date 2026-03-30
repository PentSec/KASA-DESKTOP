package com.tplink.hellotp.features.device.detail.camera.activitylist.items;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.adapter.decoration.PaddingItemDecoration;
import ub.a;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityPaddingItemDecoration extends PaddingItemDecoration {
    public ActivityPaddingItemDecoration(int i11) {
        super(i11);
    }

    private boolean a(View view) {
        return view instanceof a;
    }

    @Override // com.tplink.hellotp.ui.adapter.decoration.PaddingItemDecoration, androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (a(view)) {
            super.getItemOffsets(rect, view, recyclerView, state);
        }
    }
}
