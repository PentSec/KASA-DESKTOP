package com.hannesdorfmann.mosby3.mvi.layout;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import s4.h;
import s4.i;
import s4.j;
import t4.d;
import u4.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MviFrameLayout<V extends b, P extends d<V, ?>> extends FrameLayout implements i<V, P>, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f9599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected h<V, P> f9600b;

    public MviFrameLayout(Context context) {
        super(context);
        this.f9599a = false;
    }

    @NonNull
    protected h<V, P> getMviDelegate() {
        if (this.f9600b == null) {
            this.f9600b = new j(this, this, true);
        }
        return this.f9600b;
    }

    @Override // s4.i
    public final Parcelable o2() {
        return super.onSaveInstanceState();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getMviDelegate().onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMviDelegate().onDetachedFromWindow();
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void onRestoreInstanceState(Parcelable parcelable) {
        getMviDelegate().onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public Parcelable onSaveInstanceState() {
        return getMviDelegate().onSaveInstanceState();
    }

    @Override // s4.i
    public final void qe(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
    }

    @Override // s4.f
    public void setRestoringViewState(boolean z11) {
        this.f9599a = z11;
    }

    public MviFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9599a = false;
    }

    public MviFrameLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f9599a = false;
    }

    @Override // s4.f
    public V getMvpView() {
        return this;
    }
}
