package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.ScheduleWeekdayTextView;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityBatteryCamAlarmSettingBinding extends ViewDataBinding {

    @NonNull
    public final RelativeLayout A;

    @NonNull
    public final TextView B;

    @NonNull
    public final ImageView H;

    @NonNull
    public final ImageView I;

    @NonNull
    public final ImageView L;

    @NonNull
    public final ImageView M;

    @Bindable
    protected View.OnClickListener M1;

    @NonNull
    public final RelativeLayout P;

    @NonNull
    public final TextView Q;

    @NonNull
    public final TextView W;

    @NonNull
    public final RelativeLayout X;

    @NonNull
    public final TextView Y;

    @NonNull
    public final TextView Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f25865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f25866b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f25867b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f25869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f25871f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25872g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f25873i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25874i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25875k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f25876o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25877p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    public final TextView f25878p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f25879p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f25880q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f25881r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25882s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f25883v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25884v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f25885w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25886x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @NonNull
    public final ScheduleWeekdayTextView f25887x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f25888y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @Bindable
    protected BatteryCamAlarmSettingsViewModel f25889y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f25890z;

    protected ActivityBatteryCamAlarmSettingBinding(Object obj, View view, int i11, TextView textView, TextView textView2, LinearLayout linearLayout, TextView textView3, RelativeLayout relativeLayout, TextView textView4, RelativeLayout relativeLayout2, TextView textView5, RelativeLayout relativeLayout3, TextView textView6, RelativeLayout relativeLayout4, TextView textView7, TextView textView8, RelativeLayout relativeLayout5, TextView textView9, TextView textView10, RelativeLayout relativeLayout6, TextView textView11, TextView textView12, RelativeLayout relativeLayout7, TextView textView13, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, RelativeLayout relativeLayout8, TextView textView14, TextView textView15, RelativeLayout relativeLayout9, TextView textView16, TextView textView17, TextView textView18, CameraLoadingView cameraLoadingView, RelativeLayout relativeLayout10, TPSwitchCompat tPSwitchCompat, LinearLayout linearLayout2, ScheduleWeekdayTextView scheduleWeekdayTextView) {
        super(obj, view, i11);
        this.f25865a = textView;
        this.f25866b = textView2;
        this.f25868c = linearLayout;
        this.f25869d = textView3;
        this.f25870e = relativeLayout;
        this.f25871f = textView4;
        this.f25872g = relativeLayout2;
        this.f25873i = textView5;
        this.f25875k = relativeLayout3;
        this.f25876o = textView6;
        this.f25877p = relativeLayout4;
        this.f25880q = textView7;
        this.f25881r = textView8;
        this.f25882s = relativeLayout5;
        this.f25883v = textView9;
        this.f25885w = textView10;
        this.f25886x = relativeLayout6;
        this.f25888y = textView11;
        this.f25890z = textView12;
        this.A = relativeLayout7;
        this.B = textView13;
        this.H = imageView;
        this.I = imageView2;
        this.L = imageView3;
        this.M = imageView4;
        this.P = relativeLayout8;
        this.Q = textView14;
        this.W = textView15;
        this.X = relativeLayout9;
        this.Y = textView16;
        this.Z = textView17;
        this.f25878p0 = textView18;
        this.f25867b1 = cameraLoadingView;
        this.f25874i1 = relativeLayout10;
        this.f25879p1 = tPSwitchCompat;
        this.f25884v1 = linearLayout2;
        this.f25887x1 = scheduleWeekdayTextView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel);
}
