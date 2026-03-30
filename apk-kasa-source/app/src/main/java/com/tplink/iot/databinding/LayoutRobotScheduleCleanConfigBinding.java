package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.AutoWrapLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutRobotScheduleCleanConfigBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f37940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f37941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f37942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AutoWrapLayout f37943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f37944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f37945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected Boolean f37946g;

    protected LayoutRobotScheduleCleanConfigBinding(Object obj, View view, int i11, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, AppCompatImageView appCompatImageView3, AutoWrapLayout autoWrapLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(obj, view, i11);
        this.f37940a = appCompatImageView;
        this.f37941b = appCompatImageView2;
        this.f37942c = appCompatImageView3;
        this.f37943d = autoWrapLayout;
        this.f37944e = appCompatTextView;
        this.f37945f = appCompatTextView2;
    }

    public abstract void d(@Nullable Boolean bool);
}
