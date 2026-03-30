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
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotConnectApBleFailBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f34105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f34106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f34107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f34110g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34111i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final PointTextView f34112k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34113o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected f f34114p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected View f34115q;

    protected FragmentRobotConnectApBleFailBinding(Object obj, View view, int i11, Button button, TextView textView, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, TextView textView2, TextView textView3, LinearLayout linearLayout2, PointTextView pointTextView) {
        super(obj, view, i11);
        this.f34104a = button;
        this.f34105b = textView;
        this.f34106c = imageView;
        this.f34107d = imageView2;
        this.f34108e = linearLayout;
        this.f34109f = textView2;
        this.f34110g = textView3;
        this.f34111i = linearLayout2;
        this.f34112k = pointTextView;
    }
}
