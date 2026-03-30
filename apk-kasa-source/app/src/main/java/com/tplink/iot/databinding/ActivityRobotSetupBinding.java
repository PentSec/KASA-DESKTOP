package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotSetupBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f29488b;

    protected ActivityRobotSetupBinding(Object obj, View view, int i11, FrameLayout frameLayout) {
        super(obj, view, i11);
        this.f29487a = frameLayout;
    }

    public abstract void d(@Nullable RobotSetupViewModel robotSetupViewModel);
}
