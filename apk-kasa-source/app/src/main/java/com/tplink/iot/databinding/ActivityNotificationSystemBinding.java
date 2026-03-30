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
public abstract class ActivityNotificationSystemBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f28581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f28582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f28583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f28584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f28586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f28587g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f28588i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f28589k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f28590o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f28591p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f28592q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected MessagePushViewModel f28593r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28594s;

    protected ActivityNotificationSystemBinding(Object obj, View view, int i11, CardView cardView, CardView cardView2, CardView cardView3, ImageView imageView, LinearLayout linearLayout, SwitchCompat switchCompat, SwitchCompat switchCompat2, SwitchCompat switchCompat3, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f28581a = cardView;
        this.f28582b = cardView2;
        this.f28583c = cardView3;
        this.f28584d = imageView;
        this.f28585e = linearLayout;
        this.f28586f = switchCompat;
        this.f28587g = switchCompat2;
        this.f28588i = switchCompat3;
        this.f28589k = textView;
        this.f28590o = textView2;
        this.f28591p = textView3;
        this.f28592q = textView4;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable MessagePushViewModel messagePushViewModel);
}
