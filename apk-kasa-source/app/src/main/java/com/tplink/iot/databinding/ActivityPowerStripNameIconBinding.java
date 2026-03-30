package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPowerStripNameIconBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f28835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f28836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f28837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f28838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28839f;

    protected ActivityPowerStripNameIconBinding(Object obj, View view, int i11, ConstraintLayout constraintLayout, TextView textView, ItemSettingLayout itemSettingLayout, ImageView imageView, ImageView imageView2) {
        super(obj, view, i11);
        this.f28834a = constraintLayout;
        this.f28835b = textView;
        this.f28836c = itemSettingLayout;
        this.f28837d = imageView;
        this.f28838e = imageView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
