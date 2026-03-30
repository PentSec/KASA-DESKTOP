package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotCustomCleanDetailBinding extends ViewDataBinding {

    @Bindable
    protected View.OnClickListener A;

    @Bindable
    protected RobotCustomCleanDetailViewModel B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Barrier f29021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Group f29022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f29023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f29024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29027g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29028i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29029k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29030o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29031p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f29032q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f29033r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f29034s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f29035v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f29036w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f29037x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f29038y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final RobotMapCleanConfigView f29039z;

    protected ActivityRobotCustomCleanDetailBinding(Object obj, View view, int i11, Barrier barrier, Group group, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, LinearLayout linearLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, FrameLayout frameLayout, RecyclerView recyclerView, NestedScrollView nestedScrollView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, RobotMapCleanConfigView robotMapCleanConfigView) {
        super(obj, view, i11);
        this.f29021a = barrier;
        this.f29022b = group;
        this.f29023c = imageView;
        this.f29024d = imageView2;
        this.f29025e = constraintLayout;
        this.f29026f = linearLayout;
        this.f29027g = constraintLayout2;
        this.f29028i = constraintLayout3;
        this.f29029k = constraintLayout4;
        this.f29030o = frameLayout;
        this.f29031p = recyclerView;
        this.f29032q = nestedScrollView;
        this.f29033r = textView;
        this.f29034s = textView2;
        this.f29035v = textView3;
        this.f29036w = textView4;
        this.f29037x = textView5;
        this.f29038y = textView6;
        this.f29039z = robotMapCleanConfigView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable RobotCustomCleanDetailViewModel robotCustomCleanDetailViewModel);
}
