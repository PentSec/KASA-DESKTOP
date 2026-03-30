package com.tplink.hellotp.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public class ErrorStateCheckableImageView extends CheckableImageView {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f22066p = {u7.e.state_error};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i f22067k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f22068o;

    public ErrorStateCheckableImageView(Context context) {
        super(context);
        this.f22067k = null;
        this.f22068o = false;
    }

    private void d(boolean z11) {
        setOnCheckedChangeListener(z11 ? this.f22067k : null);
    }

    @Override // com.tplink.hellotp.ui.CheckableImageView
    public void b(boolean z11) {
        d(false);
        setChecked(z11);
        d(true);
    }

    @Override // com.tplink.hellotp.ui.CheckableImageView, android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 1);
        if (this.f22068o) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f22066p);
        }
        return iArrOnCreateDrawableState;
    }

    public void setError(boolean z11) {
        this.f22068o = z11;
        refreshDrawableState();
    }

    @Override // com.tplink.hellotp.ui.CheckableImageView
    public void setOnCheckedChangeListener(i iVar) {
        if (this.f22067k == null) {
            this.f22067k = iVar;
        }
        super.setOnCheckedChangeListener(iVar);
    }

    public ErrorStateCheckableImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22067k = null;
        this.f22068o = false;
    }

    public ErrorStateCheckableImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22067k = null;
        this.f22068o = false;
    }
}
