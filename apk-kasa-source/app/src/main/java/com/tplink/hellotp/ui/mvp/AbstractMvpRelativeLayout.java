package com.tplink.hellotp.ui.mvp;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.tplink.hellotp.ui.mvp.b;
import com.tplink.hellotp.ui.mvp.c;
import q4.i;
import q4.j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractMvpRelativeLayout<V extends c, P extends b<V>> extends RelativeLayout implements q4.e<V, P>, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected P f22620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected i<V, P> f22621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected f f22622c;

    public AbstractMvpRelativeLayout(Context context) {
        super(context);
    }

    @Override // q4.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public abstract P i1();

    @NonNull
    protected i<V, P> getMvpDelegate() {
        if (this.f22621b == null) {
            this.f22621b = new j(this);
        }
        return this.f22621b;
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
        f fVar = this.f22622c;
        if (fVar != null) {
            fVar.onAttachedToWindow();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getMvpDelegate().onDetachedFromWindow();
        f fVar = this.f22622c;
        if (fVar != null) {
            fVar.onDetachedFromWindow();
        }
    }

    public void setRetainInstance(boolean z11) {
        throw new UnsupportedOperationException("Retainining Instance is not supported / implemented yet");
    }

    public void setViewGroupMvpDelegateListener(f fVar) {
        this.f22622c = fVar;
    }

    @Override // q4.e
    public boolean ug() {
        return false;
    }

    public AbstractMvpRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // q4.e
    public P getPresenter() {
        return this.f22620a;
    }

    @Override // q4.e
    public void setPresenter(P p11) {
        this.f22620a = p11;
    }

    public AbstractMvpRelativeLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
