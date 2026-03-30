package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraTriggerTypeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f31874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f31875b;

    protected FragmentCameraTriggerTypeBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout) {
        super(obj, view, i11);
        this.f31874a = itemSettingLayout;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
