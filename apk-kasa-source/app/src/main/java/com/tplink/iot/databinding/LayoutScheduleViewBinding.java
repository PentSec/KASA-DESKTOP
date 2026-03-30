package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.ScheduleWeekdayTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutScheduleViewBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView H;

    @NonNull
    public final ScheduleWeekdayTextView I;

    @NonNull
    public final TextView L;

    @Bindable
    protected View.OnClickListener M;

    @Bindable
    protected ObservableBoolean P;

    @Bindable
    protected ObservableBoolean Q;

    @Bindable
    protected ObservableBoolean W;

    @Bindable
    protected ObservableBoolean X;

    @Bindable
    protected ObservableField<String> Y;

    @Bindable
    protected ObservableField<String> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f38020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f38021b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @Bindable
    protected ObservableInt f38022b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f38023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f38024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f38025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f38026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f38027g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f38028i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f38029k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f38030o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f38031p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Bindable
    protected ObservableBoolean f38032p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f38033q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f38034r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f38035s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f38036v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f38037w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f38038x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f38039y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f38040z;

    protected LayoutScheduleViewBinding(Object obj, View view, int i11, View view2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ConstraintLayout constraintLayout, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, ScheduleWeekdayTextView scheduleWeekdayTextView, TextView textView11) {
        super(obj, view, i11);
        this.f38020a = view2;
        this.f38021b = imageView;
        this.f38023c = imageView2;
        this.f38024d = imageView3;
        this.f38025e = imageView4;
        this.f38026f = imageView5;
        this.f38027g = imageView6;
        this.f38028i = constraintLayout;
        this.f38029k = relativeLayout;
        this.f38030o = relativeLayout2;
        this.f38031p = relativeLayout3;
        this.f38033q = relativeLayout4;
        this.f38034r = textView;
        this.f38035s = textView2;
        this.f38036v = textView3;
        this.f38037w = textView4;
        this.f38038x = textView5;
        this.f38039y = textView6;
        this.f38040z = textView7;
        this.A = textView8;
        this.B = textView9;
        this.H = textView10;
        this.I = scheduleWeekdayTextView;
        this.L = textView11;
    }

    public abstract void d(@Nullable ObservableBoolean observableBoolean);

    public abstract void e(@Nullable ObservableBoolean observableBoolean);

    public abstract void f(@Nullable ObservableBoolean observableBoolean);

    public abstract void h(@Nullable ObservableBoolean observableBoolean);

    public abstract void i(@Nullable View.OnClickListener onClickListener);

    public abstract void j(@Nullable ObservableInt observableInt);

    public abstract void l(@Nullable ObservableBoolean observableBoolean);

    public abstract void m(@Nullable ObservableField<String> observableField);

    public abstract void o(@Nullable ObservableField<String> observableField);
}
