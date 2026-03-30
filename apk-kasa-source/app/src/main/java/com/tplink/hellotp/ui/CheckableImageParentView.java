package com.tplink.hellotp.ui;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes3.dex */
public class CheckableImageParentView extends ConstraintLayout implements Checkable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f21977g = {R.attr.state_checked};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f21978i = {u7.e.state_progress};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f21979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f21980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f21981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f21983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i f21984f;

    public CheckableImageParentView(Context context) {
        super(context);
        this.f21982d = true;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f21979a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f21977g);
        }
        if (w()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f21978i);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f21982d) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z11) {
        if (this.f21979a == z11) {
            return;
        }
        this.f21979a = z11;
        refreshDrawableState();
        this.f21980b = true;
        i iVar = this.f21984f;
        if (iVar != null) {
            iVar.v9(this, this.f21979a);
        }
        this.f21980b = false;
    }

    public void setOnCheckedChangeListener(i iVar) {
        if (iVar != null) {
            this.f21983e = iVar;
        }
        this.f21984f = iVar;
    }

    public void setProgress(boolean z11) {
        if (this.f21981c != z11) {
            this.f21981c = z11;
            refreshDrawableState();
        }
    }

    public void setShouldChangeStateImmediatelyOnClick(boolean z11) {
        this.f21982d = z11;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f21979a);
    }

    public boolean w() {
        return this.f21981c;
    }

    public CheckableImageParentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21982d = true;
    }

    public CheckableImageParentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f21982d = true;
    }
}
