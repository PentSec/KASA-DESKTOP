package com.tplink.hellotp.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes3.dex */
public class ErrorStateCheckBox extends CheckBox {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f22063c = {u7.e.state_error};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f22064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22065b;

    public ErrorStateCheckBox(Context context) {
        super(context);
        this.f22064a = null;
        this.f22065b = false;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 1);
        if (this.f22065b) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f22063c);
        }
        return iArrOnCreateDrawableState;
    }

    public void setError(boolean z11) {
        this.f22065b = z11;
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        if (this.f22064a == null) {
            this.f22064a = onCheckedChangeListener;
        }
        super.setOnCheckedChangeListener(onCheckedChangeListener);
    }

    public ErrorStateCheckBox(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22064a = null;
        this.f22065b = false;
    }

    public ErrorStateCheckBox(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f22064a = null;
        this.f22065b = false;
    }
}
