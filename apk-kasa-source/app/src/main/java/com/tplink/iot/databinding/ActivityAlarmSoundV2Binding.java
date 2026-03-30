package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.AlarmSoundViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAlarmSoundV2Binding extends ViewDataBinding {

    @Bindable
    protected AlarmSoundViewModel A;

    @Bindable
    protected View.OnClickListener B;

    @Bindable
    protected SeekBarBindingAdapter.OnStopTrackingTouch H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f25509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f25510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f25511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RecyclerView f25513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25514g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f25515i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f25516k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f25517o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25518p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final SeekBar f25519q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f25520r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f25521s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f25522v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final Toolbar f25523w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f25524x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f25525y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f25526z;

    protected ActivityAlarmSoundV2Binding(Object obj, View view, int i11, RelativeLayout relativeLayout, ImageView imageView, TextView textView, RecyclerView recyclerView, RelativeLayout relativeLayout2, RecyclerView recyclerView2, RelativeLayout relativeLayout3, ImageView imageView2, ImageView imageView3, TextView textView2, LinearLayout linearLayout, SeekBar seekBar, TextView textView3, TextView textView4, TextView textView5, Toolbar toolbar, TextView textView6, TextView textView7, TextView textView8) {
        super(obj, view, i11);
        this.f25508a = relativeLayout;
        this.f25509b = imageView;
        this.f25510c = textView;
        this.f25511d = recyclerView;
        this.f25512e = relativeLayout2;
        this.f25513f = recyclerView2;
        this.f25514g = relativeLayout3;
        this.f25515i = imageView2;
        this.f25516k = imageView3;
        this.f25517o = textView2;
        this.f25518p = linearLayout;
        this.f25519q = seekBar;
        this.f25520r = textView3;
        this.f25521s = textView4;
        this.f25522v = textView5;
        this.f25523w = toolbar;
        this.f25524x = textView6;
        this.f25525y = textView7;
        this.f25526z = textView8;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch);

    public abstract void f(@Nullable AlarmSoundViewModel alarmSoundViewModel);
}
