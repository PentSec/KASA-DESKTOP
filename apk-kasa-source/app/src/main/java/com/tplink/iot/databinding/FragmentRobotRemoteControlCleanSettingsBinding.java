package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotRemoteControlCleanSettingsBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f34460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f34461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f34462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RobotMapCleanConfigView f34463d;

    protected FragmentRobotRemoteControlCleanSettingsBinding(Object obj, View view, int i11, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatTextView appCompatTextView, RobotMapCleanConfigView robotMapCleanConfigView) {
        super(obj, view, i11);
        this.f34460a = appCompatImageView;
        this.f34461b = appCompatImageView2;
        this.f34462c = appCompatTextView;
        this.f34463d = robotMapCleanConfigView;
    }
}
