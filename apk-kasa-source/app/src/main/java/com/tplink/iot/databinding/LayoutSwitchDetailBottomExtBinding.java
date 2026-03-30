package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.switches.viewmodel.SwitchDetailViewModel;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;
import com.tplink.libbaseui.base.widget.businessview.ThingUsageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutSwitchDetailBottomExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f38144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f38145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f38146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f38147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f38148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ThingNextEventView f38149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ThingUsageView f38150g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f38151i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f38152k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f38153o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38154p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected SwitchDetailViewModel f38155q;

    protected LayoutSwitchDetailBottomExtBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, ThingNextEventView thingNextEventView, ThingUsageView thingUsageView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f38144a = imageView;
        this.f38145b = imageView2;
        this.f38146c = imageView3;
        this.f38147d = linearLayout;
        this.f38148e = linearLayout2;
        this.f38149f = thingNextEventView;
        this.f38150g = thingUsageView;
        this.f38151i = textView;
        this.f38152k = textView2;
        this.f38153o = textView3;
    }
}
