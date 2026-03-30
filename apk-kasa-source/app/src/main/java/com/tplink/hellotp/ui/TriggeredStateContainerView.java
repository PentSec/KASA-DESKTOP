package com.tplink.hellotp.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public class TriggeredStateContainerView extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f22219b = {u7.e.state_triggered};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f22220a;

    public TriggeredStateContainerView(Context context) {
        super(context);
        this.f22220a = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 1);
        if (this.f22220a) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f22219b);
        }
        return iArrOnCreateDrawableState;
    }

    public void setTriggered(boolean z11) {
        this.f22220a = z11;
        refreshDrawableState();
    }

    public TriggeredStateContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22220a = false;
    }

    public TriggeredStateContainerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22220a = false;
    }
}
