package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutListItemPickDeviceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f37511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPCheckboxCompat f37512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f37513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f37514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f37515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f37517g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f37518i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final View f37519k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f37520o;

    protected LayoutListItemPickDeviceBinding(Object obj, View view, int i11, View view2, TPCheckboxCompat tPCheckboxCompat, CardView cardView, TextView textView, ImageView imageView, LinearLayout linearLayout, TextView textView2, ImageView imageView2, View view3, TextView textView3) {
        super(obj, view, i11);
        this.f37511a = view2;
        this.f37512b = tPCheckboxCompat;
        this.f37513c = cardView;
        this.f37514d = textView;
        this.f37515e = imageView;
        this.f37516f = linearLayout;
        this.f37517g = textView2;
        this.f37518i = imageView2;
        this.f37519k = view3;
        this.f37520o = textView3;
    }
}
