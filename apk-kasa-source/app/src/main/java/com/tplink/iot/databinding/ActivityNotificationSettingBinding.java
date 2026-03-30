package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityNotificationSettingBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView H;

    @NonNull
    public final View I;

    @Bindable
    protected MessagePushViewModel L;

    @Bindable
    protected View.OnClickListener M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f28562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f28563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f28564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CardView f28565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f28566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ImageView f28567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f28568g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28569i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28570k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28571o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f28572p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f28573q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f28574r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f28575s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f28576v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f28577w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f28578x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f28579y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f28580z;

    protected ActivityNotificationSettingBinding(Object obj, View view, int i11, CardView cardView, CardView cardView2, CardView cardView3, CardView cardView4, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, SwitchCompat switchCompat, SwitchCompat switchCompat2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, View view2) {
        super(obj, view, i11);
        this.f28562a = cardView;
        this.f28563b = cardView2;
        this.f28564c = cardView3;
        this.f28565d = cardView4;
        this.f28566e = imageView;
        this.f28567f = imageView2;
        this.f28568g = imageView3;
        this.f28569i = linearLayout;
        this.f28570k = linearLayout2;
        this.f28571o = linearLayout3;
        this.f28572p = switchCompat;
        this.f28573q = switchCompat2;
        this.f28574r = textView;
        this.f28575s = textView2;
        this.f28576v = textView3;
        this.f28577w = textView4;
        this.f28578x = textView5;
        this.f28579y = textView6;
        this.f28580z = textView7;
        this.A = textView8;
        this.B = textView9;
        this.H = textView10;
        this.I = view2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable MessagePushViewModel messagePushViewModel);
}
