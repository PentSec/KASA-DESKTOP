package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySensorNotificationsBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f29693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LayoutMeNotificationSwitchCloseTipsBinding f29694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f29695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f29696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RadioButton f29697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RadioButton f29698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RadioButton f29699g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RadioButton f29700i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RadioGroup f29701k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f29702o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final Toolbar f29703p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f29704q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f29705r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f29706s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f29707v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f29708w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29709x;

    protected ActivitySensorNotificationsBinding(Object obj, View view, int i11, View view2, LayoutMeNotificationSwitchCloseTipsBinding layoutMeNotificationSwitchCloseTipsBinding, ItemSettingLayout itemSettingLayout, TextView textView, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, RadioGroup radioGroup, TPSwitchCompat tPSwitchCompat, Toolbar toolbar, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i11);
        this.f29693a = view2;
        this.f29694b = layoutMeNotificationSwitchCloseTipsBinding;
        this.f29695c = itemSettingLayout;
        this.f29696d = textView;
        this.f29697e = radioButton;
        this.f29698f = radioButton2;
        this.f29699g = radioButton3;
        this.f29700i = radioButton4;
        this.f29701k = radioGroup;
        this.f29702o = tPSwitchCompat;
        this.f29703p = toolbar;
        this.f29704q = textView2;
        this.f29705r = textView3;
        this.f29706s = textView4;
        this.f29707v = textView5;
        this.f29708w = textView6;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
