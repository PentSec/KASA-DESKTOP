package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.tab.RobotTabDetailViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutRobotWholeHomeCleanBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f38011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f38012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f38013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected RobotTabDetailViewModel f38014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38015e;

    protected LayoutRobotWholeHomeCleanBinding(Object obj, View view, int i11, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView) {
        super(obj, view, i11);
        this.f38011a = appCompatImageView;
        this.f38012b = constraintLayout;
        this.f38013c = appCompatTextView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable RobotTabDetailViewModel robotTabDetailViewModel);
}
