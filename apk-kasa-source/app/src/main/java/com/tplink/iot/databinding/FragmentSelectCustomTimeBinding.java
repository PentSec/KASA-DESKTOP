package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.ItemSunriseSunsetSetting;
import com.tplink.libbaseui.base.widget.InnerTimePicker;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSelectCustomTimeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final InnerTimePicker f34676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSunriseSunsetSetting f34677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSunriseSunsetSetting f34678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemSunriseSunsetSetting f34679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f34680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f34681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34682g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f34683i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f34684k;

    protected FragmentSelectCustomTimeBinding(Object obj, View view, int i11, InnerTimePicker innerTimePicker, ItemSunriseSunsetSetting itemSunriseSunsetSetting, ItemSunriseSunsetSetting itemSunriseSunsetSetting2, ItemSunriseSunsetSetting itemSunriseSunsetSetting3, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i11);
        this.f34676a = innerTimePicker;
        this.f34677b = itemSunriseSunsetSetting;
        this.f34678c = itemSunriseSunsetSetting2;
        this.f34679d = itemSunriseSunsetSetting3;
        this.f34680e = imageView;
        this.f34681f = imageView2;
        this.f34682g = linearLayout;
        this.f34683i = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
