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
public abstract class LayoutRobotCustomTaskBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f37886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f37887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f37888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected RobotTabDetailViewModel f37889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37890e;

    protected LayoutRobotCustomTaskBinding(Object obj, View view, int i11, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView) {
        super(obj, view, i11);
        this.f37886a = appCompatImageView;
        this.f37887b = constraintLayout;
        this.f37888c = appCompatTextView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable RobotTabDetailViewModel robotTabDetailViewModel);
}
