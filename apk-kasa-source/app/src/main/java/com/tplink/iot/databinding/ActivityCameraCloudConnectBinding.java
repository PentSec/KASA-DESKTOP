package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityCameraCloudConnectBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f26021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f26022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f26024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected MutableLiveData<Boolean> f26025e;

    protected ActivityCameraCloudConnectBinding(Object obj, View view, int i11, TPRefreshableButton2 tPRefreshableButton2, ImageView imageView, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i11);
        this.f26021a = tPRefreshableButton2;
        this.f26022b = imageView;
        this.f26023c = linearLayout;
        this.f26024d = textView;
    }

    public abstract void d(@Nullable MutableLiveData<Boolean> mutableLiveData);
}
