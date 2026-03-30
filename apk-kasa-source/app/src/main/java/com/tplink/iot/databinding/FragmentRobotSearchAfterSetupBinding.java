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
public abstract class FragmentRobotSearchAfterSetupBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f34504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f34506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TPRippleBackground f34507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f34508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected f f34510g;

    protected FragmentRobotSearchAfterSetupBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, TPRippleBackground tPRippleBackground, TextView textView) {
        super(obj, view, i11);
        this.f34504a = imageView;
        this.f34505b = imageView2;
        this.f34506c = imageView3;
        this.f34507d = tPRippleBackground;
        this.f34508e = textView;
    }
}
