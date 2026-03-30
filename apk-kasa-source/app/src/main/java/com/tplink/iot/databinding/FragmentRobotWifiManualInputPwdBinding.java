package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotWifiManualInputPwdViewModel;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotWifiManualInputPwdBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f34625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f34626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f34627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Toolbar f34628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f34630g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f34631i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f34632k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34633o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected RobotWifiManualInputPwdViewModel f34634p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected f f34635q;

    protected FragmentRobotWifiManualInputPwdBinding(Object obj, View view, int i11, Button button, DrawableEditText drawableEditText, DrawableEditText drawableEditText2, RelativeLayout relativeLayout, Toolbar toolbar, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f34624a = button;
        this.f34625b = drawableEditText;
        this.f34626c = drawableEditText2;
        this.f34627d = relativeLayout;
        this.f34628e = toolbar;
        this.f34629f = textView;
        this.f34630g = textView2;
        this.f34631i = textView3;
        this.f34632k = textView4;
    }
}
