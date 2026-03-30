package com.tplink.hellotp.ui;

import android.R;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes3.dex */
public class CheckableImageView extends AppCompatImageView implements Checkable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f21985g = {R.attr.state_checked};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f21986i = {u7.e.state_progress};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f21987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f21988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f21989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f21991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i f21992f;

    public CheckableImageView(Context context) {
        super(context);
        this.f21990d = true;
    }

    private void c() {
        Animatable animatableB = com.tplink.hellotp.util.l.b(this);
        if (animatableB != null) {
            animatableB.start();
        }
    }

    private void d(boolean z11) {
        setOnCheckedChangeListener(z11 ? this.f21991e : null);
    }

    public boolean a() {
        return this.f21989c;
    }

    public void b(boolean z11) {
        d(false);
        setChecked(z11);
        d(true);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        c();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f21987a;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f21985g);
        }
        if (a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f21986i);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f21990d) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z11) {
        if (this.f21987a == z11) {
            return;
        }
        this.f21987a = z11;
        refreshDrawableState();
        this.f21988b = true;
        i iVar = this.f21992f;
        if (iVar != null) {
            iVar.v9(this, this.f21987a);
        }
        this.f21988b = false;
    }

    public void setOnCheckedChangeListener(i iVar) {
        if (iVar != null) {
            this.f21991e = iVar;
        }
        this.f21992f = iVar;
    }

    public void setProgress(boolean z11) {
        if (this.f21989c != z11) {
            this.f21989c = z11;
            refreshDrawableState();
        }
    }

    public void setShouldChangeStateImmediatelyOnClick(boolean z11) {
        this.f21990d = z11;
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f21987a);
    }

    public CheckableImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21990d = true;
    }

    public CheckableImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f21990d = true;
    }
}
