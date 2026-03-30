package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotNotFoundBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f34421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final View f34423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34425g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f34426i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View f34427k;

    protected FragmentRobotNotFoundBinding(Object obj, View view, int i11, Button button, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, View view2, TextView textView) {
        super(obj, view, i11);
        this.f34419a = button;
        this.f34420b = imageView;
        this.f34421c = imageView2;
        this.f34422d = linearLayout;
        this.f34423e = view2;
        this.f34424f = textView;
    }
}
