package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityFragmentContainerHostBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FragmentContainerView f26888a;

    protected ActivityFragmentContainerHostBinding(Object obj, View view, int i11, FragmentContainerView fragmentContainerView) {
        super(obj, view, i11);
        this.f26888a = fragmentContainerView;
    }
}
