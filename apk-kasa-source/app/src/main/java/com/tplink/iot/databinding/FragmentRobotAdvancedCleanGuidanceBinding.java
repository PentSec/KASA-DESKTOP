package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.widget.RobotAdvancedCleanGuidanceBottomFragment;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRobotAdvancedCleanGuidanceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f33972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Group f33973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Group f33974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f33975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f33976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f33977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f33978g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RecyclerView f33979i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f33980k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f33981o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f33982p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f33983q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f33984r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f33985s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final AppCompatTextView f33986v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final RobotMapCleanConfigView f33987w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33988x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected RobotAdvancedCleanGuidanceBottomFragment f33989y;

    protected FragmentRobotAdvancedCleanGuidanceBinding(Object obj, View view, int i11, TextView textView, Group group, Group group2, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, FrameLayout frameLayout, RecyclerView recyclerView, NestedScrollView nestedScrollView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, AppCompatTextView appCompatTextView, RobotMapCleanConfigView robotMapCleanConfigView) {
        super(obj, view, i11);
        this.f33972a = textView;
        this.f33973b = group;
        this.f33974c = group2;
        this.f33975d = imageView;
        this.f33976e = imageView2;
        this.f33977f = constraintLayout;
        this.f33978g = frameLayout;
        this.f33979i = recyclerView;
        this.f33980k = nestedScrollView;
        this.f33981o = textView2;
        this.f33982p = textView3;
        this.f33983q = textView4;
        this.f33984r = textView5;
        this.f33985s = textView6;
        this.f33986v = appCompatTextView;
        this.f33987w = robotMapCleanConfigView;
    }

    public abstract void d(@Nullable RobotAdvancedCleanGuidanceBottomFragment robotAdvancedCleanGuidanceBottomFragment);

    public abstract void e(@Nullable View.OnClickListener onClickListener);
}
