package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanListViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotCustomCleanListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Barrier f29040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f29041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f29042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f29043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f29044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29046g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29047i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f29048k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f29049o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f29050p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f29051q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f29052r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f29053s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29054v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected RobotCustomCleanListViewModel f29055w;

    protected ActivityRobotCustomCleanListBinding(Object obj, View view, int i11, Barrier barrier, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RecyclerView recyclerView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i11);
        this.f29040a = barrier;
        this.f29041b = imageView;
        this.f29042c = imageView2;
        this.f29043d = imageView3;
        this.f29044e = imageView4;
        this.f29045f = constraintLayout;
        this.f29046g = constraintLayout2;
        this.f29047i = recyclerView;
        this.f29048k = textView;
        this.f29049o = textView2;
        this.f29050p = textView3;
        this.f29051q = textView4;
        this.f29052r = textView5;
        this.f29053s = textView6;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable RobotCustomCleanListViewModel robotCustomCleanListViewModel);
}
