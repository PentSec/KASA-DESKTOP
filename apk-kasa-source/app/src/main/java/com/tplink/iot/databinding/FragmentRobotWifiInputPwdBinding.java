package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotWifiInputPwdViewModel;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotWifiInputPwdBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CheckBox f34585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f34586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ScrollView f34588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Toolbar f34589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f34590g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f34591i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f34592k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f34593o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f34594p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34595q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected RobotWifiInputPwdViewModel f34596r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected f f34597s;

    protected FragmentRobotWifiInputPwdBinding(Object obj, View view, int i11, Button button, CheckBox checkBox, DrawableEditText drawableEditText, LinearLayout linearLayout, ScrollView scrollView, Toolbar toolbar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f34584a = button;
        this.f34585b = checkBox;
        this.f34586c = drawableEditText;
        this.f34587d = linearLayout;
        this.f34588e = scrollView;
        this.f34589f = toolbar;
        this.f34590g = textView;
        this.f34591i = textView2;
        this.f34592k = textView3;
        this.f34593o = textView4;
        this.f34594p = textView5;
    }
}
