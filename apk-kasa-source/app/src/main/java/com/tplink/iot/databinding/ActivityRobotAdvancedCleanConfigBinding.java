package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotAdvancedCleanConfigBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f28960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f28964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f28965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f28966g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f28967i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RobotMapCleanConfigView f28968k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28969o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected RobotAdvancedCleanConfigViewModel f28970p;

    protected ActivityRobotAdvancedCleanConfigBinding(Object obj, View view, int i11, ImageView imageView, ConstraintLayout constraintLayout, FrameLayout frameLayout, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, RobotMapCleanConfigView robotMapCleanConfigView) {
        super(obj, view, i11);
        this.f28960a = imageView;
        this.f28961b = constraintLayout;
        this.f28962c = frameLayout;
        this.f28963d = recyclerView;
        this.f28964e = textView;
        this.f28965f = textView2;
        this.f28966g = textView3;
        this.f28967i = textView4;
        this.f28968k = robotMapCleanConfigView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable RobotAdvancedCleanConfigViewModel robotAdvancedCleanConfigViewModel);
}
