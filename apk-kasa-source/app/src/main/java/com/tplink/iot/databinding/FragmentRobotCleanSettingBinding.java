package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotCleanSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f34070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f34071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RobotMapCleanConfigView f34072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f34073d;

    protected FragmentRobotCleanSettingBinding(Object obj, View view, int i11, TextView textView, TextView textView2, RobotMapCleanConfigView robotMapCleanConfigView) {
        super(obj, view, i11);
        this.f34070a = textView;
        this.f34071b = textView2;
        this.f34072c = robotMapCleanConfigView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
