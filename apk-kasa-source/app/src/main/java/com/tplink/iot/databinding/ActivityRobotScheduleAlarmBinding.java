package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.ToolBar;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotScheduleAlarmBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f29382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ToolBar f29385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f29387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f29388g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f29389i;

    protected ActivityRobotScheduleAlarmBinding(Object obj, View view, int i11, AppCompatImageView appCompatImageView, LinearLayout linearLayout, ConstraintLayout constraintLayout, ToolBar toolBar, RecyclerView recyclerView, TextView textView, AppCompatTextView appCompatTextView, NumberPickerView numberPickerView) {
        super(obj, view, i11);
        this.f29382a = appCompatImageView;
        this.f29383b = linearLayout;
        this.f29384c = constraintLayout;
        this.f29385d = toolBar;
        this.f29386e = recyclerView;
        this.f29387f = textView;
        this.f29388g = appCompatTextView;
        this.f29389i = numberPickerView;
    }
}
