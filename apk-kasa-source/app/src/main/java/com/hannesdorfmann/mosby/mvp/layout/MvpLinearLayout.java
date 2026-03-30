package com.hannesdorfmann.mosby.mvp.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import p4.a;
import p4.b;
import q4.e;
import q4.i;
import q4.j;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MvpLinearLayout<V extends b, P extends a<V>> extends LinearLayout implements b, e<V, P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected P f9580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected i<V, P> f9581b;

    public MvpLinearLayout(Context context) {
        super(context);
    }

    @NonNull
    protected i<V, P> getMvpDelegate() {
        if (this.f9581b == null) {
            this.f9581b = new j(this);
        }
        return this.f9581b;
    }

    @Override // q4.e
    public P getPresenter() {
        return this.f9580a;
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

    @Override // q4.e
    public void setPresenter(P p11) {
        this.f9580a = p11;
    }

    public void setRetainInstance(boolean z11) {
        throw new UnsupportedOperationException("Retainining Instance is not supported / implemented yet");
    }

    @Override // q4.e
    public boolean ug() {
        return false;
    }

    public MvpLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MvpLinearLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    @Override // q4.e
    public V getMvpView() {
        return this;
    }
}
