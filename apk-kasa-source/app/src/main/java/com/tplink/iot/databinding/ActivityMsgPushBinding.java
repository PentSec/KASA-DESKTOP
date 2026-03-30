package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.ScheduleWeekdayTextView;
import com.tplink.iot.viewmodel.ipcamera.setting.MsgPushViewModel;
import com.tplink.iot.widget.NoninteractiveCheckBox;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityMsgPushBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final NoninteractiveCheckBox H;

    @NonNull
    public final LinearLayout I;

    @NonNull
    public final LinearLayout L;

    @NonNull
    public final View M;

    @NonNull
    public final TextView P;

    @NonNull
    public final TextView Q;

    @NonNull
    public final TextView W;

    @NonNull
    public final ScheduleWeekdayTextView X;

    @Bindable
    protected View.OnClickListener Y;

    @Bindable
    protected MsgPushViewModel Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f28368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LayoutMeNotificationSwitchCloseTipsBinding f28369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f28373f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f28374g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28375i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f28376k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f28377o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f28378p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f28379q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ImageView f28380r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ImageView f28381s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f28382v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final ImageView f28383w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28384x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28385y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final CheckBox f28386z;

    protected ActivityMsgPushBinding(Object obj, View view, int i11, TextView textView, LayoutMeNotificationSwitchCloseTipsBinding layoutMeNotificationSwitchCloseTipsBinding, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, TextView textView2, RelativeLayout relativeLayout, ItemSettingLayout itemSettingLayout, TextView textView3, TextView textView4, TextView textView5, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, CameraLoadingView cameraLoadingView, LinearLayout linearLayout, CheckBox checkBox, TextView textView6, TextView textView7, NoninteractiveCheckBox noninteractiveCheckBox, LinearLayout linearLayout2, LinearLayout linearLayout3, View view2, TextView textView8, TextView textView9, TextView textView10, ScheduleWeekdayTextView scheduleWeekdayTextView) {
        super(obj, view, i11);
        this.f28368a = textView;
        this.f28369b = layoutMeNotificationSwitchCloseTipsBinding;
        this.f28370c = constraintLayout;
        this.f28371d = constraintLayout2;
        this.f28372e = constraintLayout3;
        this.f28373f = constraintLayout4;
        this.f28374g = textView2;
        this.f28375i = relativeLayout;
        this.f28376k = itemSettingLayout;
        this.f28377o = textView3;
        this.f28378p = textView4;
        this.f28379q = textView5;
        this.f28380r = imageView;
        this.f28381s = imageView2;
        this.f28382v = imageView3;
        this.f28383w = imageView4;
        this.f28384x = cameraLoadingView;
        this.f28385y = linearLayout;
        this.f28386z = checkBox;
        this.A = textView6;
        this.B = textView7;
        this.H = noninteractiveCheckBox;
        this.I = linearLayout2;
        this.L = linearLayout3;
        this.M = view2;
        this.P = textView8;
        this.Q = textView9;
        this.W = textView10;
        this.X = scheduleWeekdayTextView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable MsgPushViewModel msgPushViewModel);
}
