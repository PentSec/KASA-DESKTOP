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
public abstract class FragmentTaskCameraHubControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f35718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f35719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f35720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RadioGroup f35722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RadioButton f35723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RadioButton f35724g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f35725i;

    protected FragmentTaskCameraHubControlBinding(Object obj, View view, int i11, FrameLayout frameLayout, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2, LinearLayout linearLayout, RadioGroup radioGroup, RadioButton radioButton, RadioButton radioButton2) {
        super(obj, view, i11);
        this.f35718a = frameLayout;
        this.f35719b = itemSettingLayout;
        this.f35720c = itemSettingLayout2;
        this.f35721d = linearLayout;
        this.f35722e = radioGroup;
        this.f35723f = radioButton;
        this.f35724g = radioButton2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
