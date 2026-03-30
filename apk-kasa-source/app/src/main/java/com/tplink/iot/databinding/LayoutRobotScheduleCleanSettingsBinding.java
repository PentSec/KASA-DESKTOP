package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutRobotScheduleCleanSettingsBinding extends ViewDataBinding {

    @Bindable
    protected Integer A;

    @Bindable
    protected Integer B;

    @Bindable
    protected Boolean H;

    @Bindable
    protected Integer I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f37951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f37952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f37953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f37954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f37956f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemRadioListWithExplainBinding f37957g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37958i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ItemRadioListWithExplainBinding f37959k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RecyclerView f37960o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f37961p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f37962q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f37963r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f37964s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f37965v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f37966w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final RobotMapCleanConfigView f37967x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final ViewStubProxy f37968y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37969z;

    protected LayoutRobotScheduleCleanSettingsBinding(Object obj, View view, int i11, View view2, FrameLayout frameLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, LinearLayout linearLayout, ConstraintLayout constraintLayout, ItemRadioListWithExplainBinding itemRadioListWithExplainBinding, LinearLayout linearLayout2, ItemRadioListWithExplainBinding itemRadioListWithExplainBinding2, RecyclerView recyclerView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, TextView textView, TextView textView2, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4, RobotMapCleanConfigView robotMapCleanConfigView, ViewStubProxy viewStubProxy) {
        super(obj, view, i11);
        this.f37951a = view2;
        this.f37952b = frameLayout;
        this.f37953c = appCompatImageView;
        this.f37954d = appCompatImageView2;
        this.f37955e = linearLayout;
        this.f37956f = constraintLayout;
        this.f37957g = itemRadioListWithExplainBinding;
        this.f37958i = linearLayout2;
        this.f37959k = itemRadioListWithExplainBinding2;
        this.f37960o = recyclerView;
        this.f37961p = appCompatTextView;
        this.f37962q = appCompatTextView2;
        this.f37963r = textView;
        this.f37964s = textView2;
        this.f37965v = appCompatTextView3;
        this.f37966w = appCompatTextView4;
        this.f37967x = robotMapCleanConfigView;
        this.f37968y = viewStubProxy;
    }

    public abstract void d(@Nullable Integer num);

    public abstract void e(@Nullable Integer num);

    public abstract void f(@Nullable View.OnClickListener onClickListener);

    public abstract void h(@Nullable Boolean bool);

    public abstract void i(@Nullable Integer num);
}
