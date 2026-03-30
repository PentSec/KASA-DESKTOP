package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetRoomViewModel;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libtpcontrols.tprefreshablebutton.TPRefreshableButton;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotRoomCustomBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton f34468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f34469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FlowTagLayout f34470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f34471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f34472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected RobotSetRoomViewModel f34474g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f34475i;

    protected FragmentRobotRoomCustomBinding(Object obj, View view, int i11, TPRefreshableButton tPRefreshableButton, DrawableEditText drawableEditText, FlowTagLayout flowTagLayout, ImageView imageView, TextView textView) {
        super(obj, view, i11);
        this.f34468a = tPRefreshableButton;
        this.f34469b = drawableEditText;
        this.f34470c = flowTagLayout;
        this.f34471d = imageView;
        this.f34472e = textView;
    }
}
