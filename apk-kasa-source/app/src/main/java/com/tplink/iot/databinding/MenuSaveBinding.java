package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MenuSaveBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f38551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f38552b;

    protected MenuSaveBinding(Object obj, View view, int i11, TextView textView) {
        super(obj, view, i11);
        this.f38551a = textView;
    }

    public abstract void d(@Nullable MutableLiveData<Boolean> mutableLiveData);
}
