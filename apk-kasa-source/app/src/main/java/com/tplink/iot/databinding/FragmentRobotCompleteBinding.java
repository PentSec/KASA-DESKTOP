package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotCompleteBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f34078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f34080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f34081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f34082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f34083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected RobotSetupFirmwareViewModel f34084g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34085i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected f f34086k;

    protected FragmentRobotCompleteBinding(Object obj, View view, int i11, ImageView imageView, LinearLayout linearLayout, TPRefreshableButton2 tPRefreshableButton2, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f34078a = imageView;
        this.f34079b = linearLayout;
        this.f34080c = tPRefreshableButton2;
        this.f34081d = textView;
        this.f34082e = textView2;
        this.f34083f = textView3;
    }
}
