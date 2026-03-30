package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraHubSirenSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f31699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f31700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f31701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected String f31702d;

    protected FragmentCameraHubSirenSettingBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2) {
        super(obj, view, i11);
        this.f31699a = itemSettingLayout;
        this.f31700b = itemSettingLayout2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable String str);
}
