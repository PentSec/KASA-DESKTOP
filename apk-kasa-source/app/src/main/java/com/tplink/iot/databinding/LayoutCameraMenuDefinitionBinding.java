package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutCameraMenuDefinitionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f36961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f36962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f36963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f36966f;

    protected LayoutCameraMenuDefinitionBinding(Object obj, View view, int i11, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f36961a = textView;
        this.f36962b = textView2;
        this.f36963c = textView3;
    }

    @Nullable
    public ObservableBoolean d() {
        return this.f36965e;
    }

    public abstract void e(@Nullable ObservableBoolean observableBoolean);

    public abstract void f(@Nullable ObservableBoolean observableBoolean);

    public abstract void h(@Nullable ObservableBoolean observableBoolean);
}
