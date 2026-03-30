package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.onboarding.viewmodel.RobotSetupViewModel;
import com.tplink.libbaseui.base.widget.PointTextView;
import org.libpag.PAGView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotGuideResetBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PAGView f34281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final PointTextView f34282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Toolbar f34283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f34284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected RobotSetupViewModel f34285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected f f34286g;

    protected FragmentRobotGuideResetBinding(Object obj, View view, int i11, LinearLayout linearLayout, PAGView pAGView, PointTextView pointTextView, Toolbar toolbar, TextView textView) {
        super(obj, view, i11);
        this.f34280a = linearLayout;
        this.f34281b = pAGView;
        this.f34282c = pointTextView;
        this.f34283d = toolbar;
        this.f34284e = textView;
    }
}
