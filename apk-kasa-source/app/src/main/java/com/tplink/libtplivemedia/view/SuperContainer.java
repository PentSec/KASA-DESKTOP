package com.tplink.libtplivemedia.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public class SuperContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FrameLayout f69888a;

    public SuperContainer(@NonNull Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        b(context);
    }

    private void b(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.f69888a = frameLayout;
        addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
    }

    private void c() {
        FrameLayout frameLayout = this.f69888a;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
    }

    public final void setRenderView(View view) {
        c();
        this.f69888a.addView(view, new FrameLayout.LayoutParams(-2, -2, 17));
    }
}
