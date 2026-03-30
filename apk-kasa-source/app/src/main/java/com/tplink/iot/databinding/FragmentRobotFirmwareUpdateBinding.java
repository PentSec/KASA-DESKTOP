package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.widget.ProgressBarButton;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotFirmwareUpdateBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f34228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f34229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ProgressBarButton f34231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Toolbar f34232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f34234g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f34235i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected RobotSetupFirmwareViewModel f34236k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34237o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected f f34238p;

    protected FragmentRobotFirmwareUpdateBinding(Object obj, View view, int i11, TPRefreshableButton2 tPRefreshableButton2, ImageView imageView, LinearLayout linearLayout, ProgressBarButton progressBarButton, Toolbar toolbar, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f34228a = tPRefreshableButton2;
        this.f34229b = imageView;
        this.f34230c = linearLayout;
        this.f34231d = progressBarButton;
        this.f34232e = toolbar;
        this.f34233f = textView;
        this.f34234g = textView2;
        this.f34235i = textView3;
    }
}
