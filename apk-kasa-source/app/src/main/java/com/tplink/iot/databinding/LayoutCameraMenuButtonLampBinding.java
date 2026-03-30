package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutCameraMenuButtonLampBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f36939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36944g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36945i;

    protected LayoutCameraMenuButtonLampBinding(Object obj, View view, int i11, ImageView imageView) {
        super(obj, view, i11);
        this.f36938a = imageView;
    }

    public abstract void d(@Nullable ObservableBoolean observableBoolean);
}
