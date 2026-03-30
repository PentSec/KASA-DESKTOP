package com.tplink.hellotp.ui.mvp;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import q4.i;
import q4.j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractMvpLinearLayout<V extends c, P extends b<V>> extends LinearLayout implements q4.e<V, P>, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected P f22616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected i<V, P> f22617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected f f22618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f22619d;

    public interface a {
        void a(boolean z11);
    }

    public AbstractMvpLinearLayout(Context context) {
        super(context);
    }

    @Override // q4.e
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public abstract P i1();

    @NonNull
    protected i<V, P> getMvpDelegate() {
        if (this.f22617b == null) {
            this.f22617b = new j(this);
        }
        return this.f22617b;
    }

    @Override // q4.e
    public V getMvpView() {
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
        getMvpDelegate().onAttachedToWindow();
        f fVar = this.f22618c;
        if (fVar != null) {
            fVar.onAttachedToWindow();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMvpDelegate().onDetachedFromWindow();
        f fVar = this.f22618c;
        if (fVar != null) {
            fVar.onDetachedFromWindow();
        }
    }

    public void setRetainInstance(boolean z11) {
        throw new UnsupportedOperationException("Retainining Instance is not supported / implemented yet");
    }

    public void setStateChangeListener(a aVar) {
        this.f22619d = aVar;
    }

    public void setViewGroupMvpDelegateListener(f fVar) {
        this.f22618c = fVar;
    }

    @Override // q4.e
    public boolean ug() {
        return false;
    }

    public AbstractMvpLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // q4.e
    public P getPresenter() {
        return this.f22616a;
    }

    @Override // q4.e
    public void setPresenter(P p11) {
        this.f22616a = p11;
    }

    public AbstractMvpLinearLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
