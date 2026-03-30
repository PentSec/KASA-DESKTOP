package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupFirmwareViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.libtpcontrols.tprefreshablebutton.TPRefreshableButton;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotAutoUpdateBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f33991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton f33992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f33993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected RobotSetupFirmwareViewModel f33995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f33996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected f f33997g;

    protected FragmentRobotAutoUpdateBinding(Object obj, View view, int i11, TextView textView, TPRefreshableButton tPRefreshableButton, RelativeLayout relativeLayout, LinearLayout linearLayout) {
        super(obj, view, i11);
        this.f33991a = textView;
        this.f33992b = tPRefreshableButton;
        this.f33993c = relativeLayout;
        this.f33994d = linearLayout;
    }
}
