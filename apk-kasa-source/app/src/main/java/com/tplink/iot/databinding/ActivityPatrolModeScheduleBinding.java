package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.ScheduleWeekdayTextView;
import com.tplink.iot.viewmodel.ipcamera.setting.patrolmode.PatrolModeScheduleViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPatrolModeScheduleBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final ImageView B;

    @NonNull
    public final TextView H;

    @NonNull
    public final RelativeLayout I;

    @NonNull
    public final ImageView L;

    @NonNull
    public final ScheduleWeekdayTextView M;

    @Bindable
    protected View.OnClickListener P;

    @Bindable
    protected PatrolModeScheduleViewModel Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f28667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f28668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f28669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f28671g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f28672i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f28673k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28674o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f28675p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f28676q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f28677r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28678s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f28679v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final Toolbar f28680w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f28681x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final ImageView f28682y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f28683z;

    protected ActivityPatrolModeScheduleBinding(Object obj, View view, int i11, CameraLoadingView cameraLoadingView, RelativeLayout relativeLayout, TextView textView, ImageView imageView, TextView textView2, RelativeLayout relativeLayout2, TextView textView3, ImageView imageView2, TextView textView4, RelativeLayout relativeLayout3, ImageView imageView3, TextView textView5, TextView textView6, RelativeLayout relativeLayout4, TextView textView7, Toolbar toolbar, TextView textView8, ImageView imageView4, TextView textView9, TextView textView10, ImageView imageView5, TextView textView11, RelativeLayout relativeLayout5, ImageView imageView6, ScheduleWeekdayTextView scheduleWeekdayTextView) {
        super(obj, view, i11);
        this.f28665a = cameraLoadingView;
        this.f28666b = relativeLayout;
        this.f28667c = textView;
        this.f28668d = imageView;
        this.f28669e = textView2;
        this.f28670f = relativeLayout2;
        this.f28671g = textView3;
        this.f28672i = imageView2;
        this.f28673k = textView4;
        this.f28674o = relativeLayout3;
        this.f28675p = imageView3;
        this.f28676q = textView5;
        this.f28677r = textView6;
        this.f28678s = relativeLayout4;
        this.f28679v = textView7;
        this.f28680w = toolbar;
        this.f28681x = textView8;
        this.f28682y = imageView4;
        this.f28683z = textView9;
        this.A = textView10;
        this.B = imageView5;
        this.H = textView11;
        this.I = relativeLayout5;
        this.L = imageView6;
        this.M = scheduleWeekdayTextView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable PatrolModeScheduleViewModel patrolModeScheduleViewModel);
}
