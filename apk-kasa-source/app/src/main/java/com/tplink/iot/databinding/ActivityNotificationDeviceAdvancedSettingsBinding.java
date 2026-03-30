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
public abstract class ActivityNotificationDeviceAdvancedSettingsBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f28531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f28532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f28533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f28534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f28536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f28537g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f28538i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f28539k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected MessagePushViewModel f28540o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f28541p;

    protected ActivityNotificationDeviceAdvancedSettingsBinding(Object obj, View view, int i11, View view2, CardView cardView, CardView cardView2, ImageView imageView, LinearLayout linearLayout, SwitchCompat switchCompat, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f28531a = view2;
        this.f28532b = cardView;
        this.f28533c = cardView2;
        this.f28534d = imageView;
        this.f28535e = linearLayout;
        this.f28536f = switchCompat;
        this.f28537g = textView;
        this.f28538i = textView2;
        this.f28539k = textView3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable MessagePushViewModel messagePushViewModel);
}
