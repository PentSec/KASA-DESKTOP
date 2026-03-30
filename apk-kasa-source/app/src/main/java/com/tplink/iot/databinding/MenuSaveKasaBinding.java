package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.tplink.hellotp.ui.TextViewPlus;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MenuSaveKasaBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f38557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f38558b;

    protected MenuSaveKasaBinding(Object obj, View view, int i11, TextViewPlus textViewPlus) {
        super(obj, view, i11);
        this.f38557a = textViewPlus;
    }
}
