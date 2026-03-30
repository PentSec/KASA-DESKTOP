package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySensorNotificationsKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f29712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LayoutMeNotificationSwitchCloseTipsBinding f29713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f29714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f29715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f29716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f29717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f29718g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f29719i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RadioGroup f29720k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f29721o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final Toolbar f29722p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f29723q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f29724r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f29725s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f29726v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f29727w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29728x;

    protected ActivitySensorNotificationsKasaStyleBinding(Object obj, View view, int i11, View view2, LayoutMeNotificationSwitchCloseTipsBinding layoutMeNotificationSwitchCloseTipsBinding, ItemSettingLayout itemSettingLayout, TextView textView, TPRadioButton tPRadioButton, TPRadioButton tPRadioButton2, TPRadioButton tPRadioButton3, TPRadioButton tPRadioButton4, RadioGroup radioGroup, TPSwitchCompat tPSwitchCompat, Toolbar toolbar, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i11);
        this.f29712a = view2;
        this.f29713b = layoutMeNotificationSwitchCloseTipsBinding;
        this.f29714c = itemSettingLayout;
        this.f29715d = textView;
        this.f29716e = tPRadioButton;
        this.f29717f = tPRadioButton2;
        this.f29718g = tPRadioButton3;
        this.f29719i = tPRadioButton4;
        this.f29720k = radioGroup;
        this.f29721o = tPSwitchCompat;
        this.f29722p = toolbar;
        this.f29723q = textView2;
        this.f29724r = textView3;
        this.f29725s = textView4;
        this.f29726v = textView5;
        this.f29727w = textView6;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
