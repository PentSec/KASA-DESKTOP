package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutCameraMenuButtonBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f36911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f36912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f36913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36917g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36918i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36919k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36920o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36921p;

    protected LayoutCameraMenuButtonBinding(Object obj, View view, int i11, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f36911a = textView;
        this.f36912b = textView2;
    }
}
