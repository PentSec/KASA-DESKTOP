package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ItemRobotScheduleAlarmBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f36668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f36669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f36670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f36671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected RobotDetailViewModel f36672e;

    protected ItemRobotScheduleAlarmBinding(Object obj, View view, int i11, AppCompatImageView appCompatImageView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(obj, view, i11);
        this.f36668a = appCompatImageView;
        this.f36669b = appCompatTextView;
        this.f36670c = appCompatTextView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable RobotDetailViewModel robotDetailViewModel);
}
