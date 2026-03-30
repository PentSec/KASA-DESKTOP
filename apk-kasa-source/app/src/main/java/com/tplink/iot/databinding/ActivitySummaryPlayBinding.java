package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.ui.PlayerView;
import com.tplink.iot.dailysummary.viewmodel.SummaryPlayViewModel;
import com.tplink.iot.dailysummary.widget.SummaryTimeAxisLayout;
import com.tplink.iot.widget.calendar.TPCalendarView;
import com.tplink.libbaseui.base.widget.calendar.WeekdayView;
import com.tplink.libbaseui.base.widget.calendar.scrollCalendar.ScrollCalendar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySummaryPlayBinding extends ViewDataBinding {

    @NonNull
    public final ConstraintLayout A;

    @NonNull
    public final TextView B;

    @Nullable
    public final TPCalendarView H;

    @NonNull
    public final ImageView I;

    @Nullable
    public final ImageView L;

    @NonNull
    public final ImageView M;

    @NonNull
    public final TextView M1;

    @Nullable
    public final ConstraintLayout P;

    @Nullable
    public final ConstraintLayout Q;

    @Nullable
    public final TextView V1;

    @Nullable
    public final ScrollCalendar W;

    @Nullable
    public final ConstraintLayout X;

    @Nullable
    public final LinearLayout Y;

    @Nullable
    public final ConstraintLayout Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LottieAnimationView f29935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f29936b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @Nullable
    public final ConstraintLayout f29937b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @NonNull
    public final TextView f29938b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f29939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f29940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final TextView f29941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final ImageView f29942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final ImageView f29943g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final TextView f29944i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @NonNull
    public final SummaryTimeAxisLayout f29945i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    @Nullable
    public final TextView f29946i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final CardView f29947k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final ImageView f29948o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final ImageView f29949p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Nullable
    public final ConstraintLayout f29950p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @NonNull
    public final PlayerView f29951p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @Nullable
    public final TextView f29952p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final ImageView f29953q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final ImageView f29954r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public final ImageView f29955s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f29956v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @Nullable
    public final TextView f29957v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    @Nullable
    public final WeekdayView f29958v2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    public final ImageView f29959w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final ImageView f29960x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @NonNull
    public final TextView f29961x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @Bindable
    protected SummaryPlayViewModel f29962x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final ImageView f29963y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @NonNull
    public final TextView f29964y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @Bindable
    protected SummaryTimeAxisLayout.b f29965y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final ImageView f29966z;

    protected ActivitySummaryPlayBinding(Object obj, View view, int i11, LottieAnimationView lottieAnimationView, TextView textView, TextView textView2, TextView textView3, TextView textView4, ImageView imageView, ImageView imageView2, TextView textView5, CardView cardView, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8, ImageView imageView9, ImageView imageView10, ImageView imageView11, ImageView imageView12, ConstraintLayout constraintLayout, TextView textView6, TPCalendarView tPCalendarView, ImageView imageView13, ImageView imageView14, ImageView imageView15, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ScrollCalendar scrollCalendar, ConstraintLayout constraintLayout4, LinearLayout linearLayout, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, SummaryTimeAxisLayout summaryTimeAxisLayout, PlayerView playerView, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, WeekdayView weekdayView) {
        super(obj, view, i11);
        this.f29935a = lottieAnimationView;
        this.f29936b = textView;
        this.f29939c = textView2;
        this.f29940d = textView3;
        this.f29941e = textView4;
        this.f29942f = imageView;
        this.f29943g = imageView2;
        this.f29944i = textView5;
        this.f29947k = cardView;
        this.f29948o = imageView3;
        this.f29949p = imageView4;
        this.f29953q = imageView5;
        this.f29954r = imageView6;
        this.f29955s = imageView7;
        this.f29956v = imageView8;
        this.f29959w = imageView9;
        this.f29960x = imageView10;
        this.f29963y = imageView11;
        this.f29966z = imageView12;
        this.A = constraintLayout;
        this.B = textView6;
        this.H = tPCalendarView;
        this.I = imageView13;
        this.L = imageView14;
        this.M = imageView15;
        this.P = constraintLayout2;
        this.Q = constraintLayout3;
        this.W = scrollCalendar;
        this.X = constraintLayout4;
        this.Y = linearLayout;
        this.Z = constraintLayout5;
        this.f29950p0 = constraintLayout6;
        this.f29937b1 = constraintLayout7;
        this.f29945i1 = summaryTimeAxisLayout;
        this.f29951p1 = playerView;
        this.f29957v1 = textView7;
        this.f29961x1 = textView8;
        this.f29964y1 = textView9;
        this.M1 = textView10;
        this.V1 = textView11;
        this.f29938b2 = textView12;
        this.f29946i2 = textView13;
        this.f29952p2 = textView14;
        this.f29958v2 = weekdayView;
    }

    public abstract void d(@Nullable SummaryTimeAxisLayout.b bVar);

    public abstract void e(@Nullable SummaryPlayViewModel summaryPlayViewModel);
}
