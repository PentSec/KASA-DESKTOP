package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutCameraMenuButtonDayNightModeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f36927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f36928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36932g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36933i;

    protected LayoutCameraMenuButtonDayNightModeBinding(Object obj, View view, int i11, ImageView imageView, TextView textView) {
        super(obj, view, i11);
        this.f36926a = imageView;
        this.f36927b = textView;
    }
}
