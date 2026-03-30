package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.libtpcontrols.TPRippleBackground;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotConnectApBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f34091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f34093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f34094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TPRippleBackground f34095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34097g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f34098i;

    protected FragmentRobotConnectApBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, TPRippleBackground tPRippleBackground, TextView textView) {
        super(obj, view, i11);
        this.f34091a = imageView;
        this.f34092b = imageView2;
        this.f34093c = imageView3;
        this.f34094d = imageView4;
        this.f34095e = tPRippleBackground;
        this.f34096f = textView;
    }
}
