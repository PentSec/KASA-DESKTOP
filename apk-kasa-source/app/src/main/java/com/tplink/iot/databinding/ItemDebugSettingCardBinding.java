package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemDebugSettingCardBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f36299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f36300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected boolean f36301c;

    protected ItemDebugSettingCardBinding(Object obj, View view, int i11, SwitchCompat switchCompat, TextView textView) {
        super(obj, view, i11);
        this.f36299a = switchCompat;
        this.f36300b = textView;
    }

    @NonNull
    public static ItemDebugSettingCardBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ItemDebugSettingCardBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (ItemDebugSettingCardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.item_debug_setting_card, viewGroup, z11, obj);
    }

    public abstract void f(boolean z11);
}
