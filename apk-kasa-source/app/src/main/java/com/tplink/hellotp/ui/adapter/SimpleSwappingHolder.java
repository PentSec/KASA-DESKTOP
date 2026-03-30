package com.tplink.hellotp.ui.adapter;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.tplink.hellotp.ui.recyclerview.multiselect.MultiSelectorBindingHolder;
import wn.a;

/* JADX INFO: loaded from: classes3.dex */
public class SimpleSwappingHolder extends MultiSelectorBindingHolder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f22294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f22296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f22297e;

    public SimpleSwappingHolder(View view, a aVar) {
        super(view, aVar);
        this.f22295c = false;
        this.f22294b = aVar;
        m(view.getBackground());
        l(view.getBackground());
    }

    private void k() {
        Drawable drawable = this.f22295c ? this.f22296d : this.f22297e;
        this.itemView.setBackgroundDrawable(drawable);
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // wn.b
    public void e(boolean z11) {
        boolean z12 = z11 != this.f22295c;
        this.f22295c = z11;
        if (z12) {
            k();
        }
    }

    public void j(boolean z11) {
        this.itemView.setActivated(z11);
    }

    public void l(Drawable drawable) {
        this.f22297e = drawable;
        if (this.f22295c) {
            return;
        }
        this.itemView.setBackgroundDrawable(drawable);
    }

    public void m(Drawable drawable) {
        this.f22296d = drawable;
        if (this.f22295c) {
            this.itemView.setBackgroundDrawable(drawable);
        }
    }

    public SimpleSwappingHolder(View view) {
        this(view, null);
    }
}
