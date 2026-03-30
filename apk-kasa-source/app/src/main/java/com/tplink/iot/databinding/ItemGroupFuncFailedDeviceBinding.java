package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemGroupFuncFailedDeviceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final PointTextView f36348a;

    protected ItemGroupFuncFailedDeviceBinding(Object obj, View view, int i11, PointTextView pointTextView) {
        super(obj, view, i11);
        this.f36348a = pointTextView;
    }

    @NonNull
    public static ItemGroupFuncFailedDeviceBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemGroupFuncFailedDeviceBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (ItemGroupFuncFailedDeviceBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_group_func_failed_device, viewGroup, z11, obj);
    }
}
