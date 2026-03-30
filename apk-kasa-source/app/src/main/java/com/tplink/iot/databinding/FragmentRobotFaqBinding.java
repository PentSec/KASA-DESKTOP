package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.widget.RobotFAQWebView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotFaqBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f34217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ProgressBar f34218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f34219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RobotFAQWebView f34220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f34221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f34223g;

    protected FragmentRobotFaqBinding(Object obj, View view, int i11, ImageView imageView, ProgressBar progressBar, RelativeLayout relativeLayout, RobotFAQWebView robotFAQWebView, ImageView imageView2, LinearLayout linearLayout) {
        super(obj, view, i11);
        this.f34217a = imageView;
        this.f34218b = progressBar;
        this.f34219c = relativeLayout;
        this.f34220d = robotFAQWebView;
        this.f34221e = imageView2;
        this.f34222f = linearLayout;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
