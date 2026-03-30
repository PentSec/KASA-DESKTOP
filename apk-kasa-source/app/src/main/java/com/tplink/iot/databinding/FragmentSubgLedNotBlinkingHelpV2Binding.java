package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubgLedNotBlinkingHelpV2Binding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f35427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f35428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final VariousImageViewLayout f35429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f35432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f35433g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final PointTextView f35434i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final PointTextView f35435k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final PointTextView f35436o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final PointTextView f35437p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f35438q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f35439r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected f f35440s;

    protected FragmentSubgLedNotBlinkingHelpV2Binding(Object obj, View view, int i11, Button button, ImageView imageView, VariousImageViewLayout variousImageViewLayout, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, PointTextView pointTextView, PointTextView pointTextView2, PointTextView pointTextView3, PointTextView pointTextView4, TextView textView3) {
        super(obj, view, i11);
        this.f35427a = button;
        this.f35428b = imageView;
        this.f35429c = variousImageViewLayout;
        this.f35430d = linearLayout;
        this.f35431e = linearLayout2;
        this.f35432f = textView;
        this.f35433g = textView2;
        this.f35434i = pointTextView;
        this.f35435k = pointTextView2;
        this.f35436o = pointTextView3;
        this.f35437p = pointTextView4;
        this.f35438q = textView3;
    }
}
