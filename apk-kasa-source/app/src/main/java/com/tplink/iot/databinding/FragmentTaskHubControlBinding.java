package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentTaskHubControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f35740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f35741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f35742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RadioGroup f35744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RadioButton f35745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RadioButton f35746g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f35747i;

    protected FragmentTaskHubControlBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2, FrameLayout frameLayout, LinearLayout linearLayout, RadioGroup radioGroup, RadioButton radioButton, RadioButton radioButton2) {
        super(obj, view, i11);
        this.f35740a = itemSettingLayout;
        this.f35741b = itemSettingLayout2;
        this.f35742c = frameLayout;
        this.f35743d = linearLayout;
        this.f35744e = radioGroup;
        this.f35745f = radioButton;
        this.f35746g = radioButton2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
