package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutCameraMenuButtonWhiteLampBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f36951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36956g;

    protected LayoutCameraMenuButtonWhiteLampBinding(Object obj, View view, int i11, ImageView imageView) {
        super(obj, view, i11);
        this.f36950a = imageView;
    }
}
