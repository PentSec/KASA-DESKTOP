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
public abstract class FragmentRobotPrepareBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f34451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f34453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected f f34455g;

    protected FragmentRobotPrepareBinding(Object obj, View view, int i11, Button button, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i11);
        this.f34449a = button;
        this.f34450b = imageView;
        this.f34451c = imageView2;
        this.f34452d = linearLayout;
        this.f34453e = textView;
    }
}
