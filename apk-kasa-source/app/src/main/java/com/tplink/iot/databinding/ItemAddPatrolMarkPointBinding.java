package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemAddPatrolMarkPointBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f36125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36126c;

    protected ItemAddPatrolMarkPointBinding(Object obj, View view, int i11, ImageView imageView) {
        super(obj, view, i11);
        this.f36124a = imageView;
    }
}
