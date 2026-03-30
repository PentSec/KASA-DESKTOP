package com.hannesdorfmann.mosby3.mvi.layout;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import s4.h;
import s4.i;
import s4.j;
import t4.d;
import u4.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MviRelativeLayout<V extends b, P extends d<V, ?>> extends RelativeLayout implements b, i<V, P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f9603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected h<V, P> f9604b;

    public MviRelativeLayout(Context context) {
        super(context);
        this.f9603a = false;
    }

    @NonNull
    protected h<V, P> getMvpDelegate() {
        if (this.f9604b == null) {
            this.f9604b = new j(this, this, true);
        }
        return this.f9604b;
    }

    @Override // s4.i
    public final Parcelable o2() {
        return super.onSaveInstanceState();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getMvpDelegate().onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMvpDelegate().onDetachedFromWindow();
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    protected void onRestoreInstanceState(Parcelable parcelable) {
        getMvpDelegate().onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    protected Parcelable onSaveInstanceState() {
        return getMvpDelegate().onSaveInstanceState();
    }

    @Override // s4.i
    public final void qe(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
    }

    @Override // s4.f
    public void setRestoringViewState(boolean z11) {
        this.f9603a = z11;
    }

    public MviRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9603a = false;
    }

    public MviRelativeLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f9603a = false;
    }

    @Override // s4.f
    public V getMvpView() {
        return this;
    }
}
