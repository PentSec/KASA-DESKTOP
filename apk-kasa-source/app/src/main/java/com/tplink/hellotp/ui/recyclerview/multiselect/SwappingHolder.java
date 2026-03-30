package com.tplink.hellotp.ui.recyclerview.multiselect;

import android.animation.StateListAnimator;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes3.dex */
public class SwappingHolder extends MultiSelectorBindingHolder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f22687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f22688d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private StateListAnimator f22689e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private StateListAnimator f22690f;

    private void k() {
        Drawable drawable = this.f22686b ? this.f22687c : this.f22688d;
        this.itemView.setBackgroundDrawable(drawable);
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        StateListAnimator stateListAnimator = this.f22686b ? this.f22689e : this.f22690f;
        this.itemView.setStateListAnimator(stateListAnimator);
        if (stateListAnimator != null) {
            stateListAnimator.jumpToCurrentState();
        }
    }

    @Override // wn.b
    public void e(boolean z11) {
        boolean z12 = z11 != this.f22686b;
        this.f22686b = z11;
        if (z12) {
            k();
        }
    }

    @Override // wn.b
    public void j(boolean z11) {
        this.itemView.setActivated(z11);
    }
}
