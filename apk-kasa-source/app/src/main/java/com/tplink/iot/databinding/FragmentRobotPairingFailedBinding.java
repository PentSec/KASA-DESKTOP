package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupEmptyViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import org.libpag.PAGView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotPairingFailedBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f34433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f34434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f34435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f34436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f34437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final PAGView f34439g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f34440i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected RobotSetupEmptyViewModel f34441k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34442o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected f f34443p;

    protected FragmentRobotPairingFailedBinding(Object obj, View view, int i11, TPRefreshableButton2 tPRefreshableButton2, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, PAGView pAGView, TextView textView3) {
        super(obj, view, i11);
        this.f34433a = tPRefreshableButton2;
        this.f34434b = textView;
        this.f34435c = textView2;
        this.f34436d = imageView;
        this.f34437e = imageView2;
        this.f34438f = linearLayout;
        this.f34439g = pAGView;
        this.f34440i = textView3;
    }
}
