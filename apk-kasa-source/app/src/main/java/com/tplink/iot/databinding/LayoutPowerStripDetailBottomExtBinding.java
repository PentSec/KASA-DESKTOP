package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.powerstrip.viewmodel.PowerStripDetailViewModel;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;
import com.tplink.libbaseui.base.widget.businessview.ThingUsageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutPowerStripDetailBottomExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f37701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f37702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f37703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f37704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ThingNextEventView f37707g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ThingUsageView f37708i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f37709k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f37710o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f37711p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f37712q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected PowerStripDetailViewModel f37713r;

    protected LayoutPowerStripDetailBottomExtBinding(Object obj, View view, int i11, View view2, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, ThingNextEventView thingNextEventView, ThingUsageView thingUsageView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f37701a = view2;
        this.f37702b = imageView;
        this.f37703c = imageView2;
        this.f37704d = imageView3;
        this.f37705e = linearLayout;
        this.f37706f = linearLayout2;
        this.f37707g = thingNextEventView;
        this.f37708i = thingUsageView;
        this.f37709k = textView;
        this.f37710o = textView2;
        this.f37711p = textView3;
    }
}
