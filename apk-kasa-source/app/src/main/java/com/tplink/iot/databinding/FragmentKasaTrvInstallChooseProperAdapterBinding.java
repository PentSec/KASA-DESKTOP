package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaTrvInstallChooseProperAdapterBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f33303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected f f33306d;

    protected FragmentKasaTrvInstallChooseProperAdapterBinding(Object obj, View view, int i11, ImageView imageView, TextViewPlus textViewPlus, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f33303a = imageView;
        this.f33304b = textViewPlus;
        this.f33305c = textViewPlus2;
    }
}
