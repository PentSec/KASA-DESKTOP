package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.trv.viewmodel.TRVDetailViewModel;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutTrvDetailBottomExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f38339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f38340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f38341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f38342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f38343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ThingNextEventView f38344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f38345g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f38346i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f38347k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38348o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected TRVDetailViewModel f38349p;

    protected LayoutTrvDetailBottomExtBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, ThingNextEventView thingNextEventView, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f38339a = imageView;
        this.f38340b = imageView2;
        this.f38341c = imageView3;
        this.f38342d = linearLayout;
        this.f38343e = linearLayout2;
        this.f38344f = thingNextEventView;
        this.f38345g = textView;
        this.f38346i = textView2;
        this.f38347k = textView3;
    }
}
