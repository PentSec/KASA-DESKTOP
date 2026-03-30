package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.dailysummary.viewmodel.SummaryClipListViewModel;
import com.tplink.iot.widget.playerview.TPExoPlayerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySummaryClipListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LottieAnimationView f29893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final ImageView f29895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final ImageView f29896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final ImageView f29897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final ImageView f29898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f29899g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29900i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final ConstraintLayout f29901k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final LinearLayout f29902o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TPExoPlayerView f29903p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final RecyclerView f29904q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final TextView f29905r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f29906s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected SummaryClipListViewModel f29907v;

    protected ActivitySummaryClipListBinding(Object obj, View view, int i11, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, LinearLayout linearLayout, TPExoPlayerView tPExoPlayerView, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f29893a = lottieAnimationView;
        this.f29894b = constraintLayout;
        this.f29895c = imageView;
        this.f29896d = imageView2;
        this.f29897e = imageView3;
        this.f29898f = imageView4;
        this.f29899g = imageView5;
        this.f29900i = constraintLayout2;
        this.f29901k = constraintLayout3;
        this.f29902o = linearLayout;
        this.f29903p = tPExoPlayerView;
        this.f29904q = recyclerView;
        this.f29905r = textView;
        this.f29906s = textView2;
    }

    public abstract void d(@Nullable SummaryClipListViewModel summaryClipListViewModel);
}
