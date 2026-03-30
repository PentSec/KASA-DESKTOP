package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.ScheduleWeekdayTextView;
import com.tplink.iot.viewmodel.ipcamera.setting.AlarmSettingViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAlarmSettingBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final RadioButton B;

    @NonNull
    public final RelativeLayout H;

    @NonNull
    public final RadioGroup I;

    @NonNull
    public final TextView L;

    @NonNull
    public final TextView M;

    @NonNull
    public final RelativeLayout P;

    @NonNull
    public final LinearLayout Q;

    @NonNull
    public final View W;

    @NonNull
    public final TextView X;

    @NonNull
    public final TextView Y;

    @NonNull
    public final TextView Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25470b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    public final TextView f25471b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f25473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f25474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final CheckBox f25476g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f25477i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @NonNull
    public final ScheduleWeekdayTextView f25478i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25479k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25480o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f25481p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    public final TextView f25482p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f25483p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final RadioButton f25484q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final RadioButton f25485r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f25486s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final RadioButton f25487v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @Bindable
    protected AlarmSettingViewModel f25488v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25489w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f25490x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f25491y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f25492z;

    protected ActivityAlarmSettingBinding(Object obj, View view, int i11, RelativeLayout relativeLayout, LinearLayout linearLayout, RelativeLayout relativeLayout2, TextView textView, TextView textView2, RelativeLayout relativeLayout3, CheckBox checkBox, TextView textView3, RelativeLayout relativeLayout4, RelativeLayout relativeLayout5, TextView textView4, RadioButton radioButton, RadioButton radioButton2, TextView textView5, RadioButton radioButton3, RelativeLayout relativeLayout6, TextView textView6, TextView textView7, TextView textView8, TextView textView9, RadioButton radioButton4, RelativeLayout relativeLayout7, RadioGroup radioGroup, TextView textView10, TextView textView11, RelativeLayout relativeLayout8, LinearLayout linearLayout2, View view2, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, ScheduleWeekdayTextView scheduleWeekdayTextView) {
        super(obj, view, i11);
        this.f25469a = relativeLayout;
        this.f25470b = linearLayout;
        this.f25472c = relativeLayout2;
        this.f25473d = textView;
        this.f25474e = textView2;
        this.f25475f = relativeLayout3;
        this.f25476g = checkBox;
        this.f25477i = textView3;
        this.f25479k = relativeLayout4;
        this.f25480o = relativeLayout5;
        this.f25481p = textView4;
        this.f25484q = radioButton;
        this.f25485r = radioButton2;
        this.f25486s = textView5;
        this.f25487v = radioButton3;
        this.f25489w = relativeLayout6;
        this.f25490x = textView6;
        this.f25491y = textView7;
        this.f25492z = textView8;
        this.A = textView9;
        this.B = radioButton4;
        this.H = relativeLayout7;
        this.I = radioGroup;
        this.L = textView10;
        this.M = textView11;
        this.P = relativeLayout8;
        this.Q = linearLayout2;
        this.W = view2;
        this.X = textView12;
        this.Y = textView13;
        this.Z = textView14;
        this.f25482p0 = textView15;
        this.f25471b1 = textView16;
        this.f25478i1 = scheduleWeekdayTextView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable AlarmSettingViewModel alarmSettingViewModel);
}
