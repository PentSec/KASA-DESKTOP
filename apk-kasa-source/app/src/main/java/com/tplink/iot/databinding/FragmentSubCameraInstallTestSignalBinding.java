package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import org.libpag.PAGView;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubCameraInstallTestSignalBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f35058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f35059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f35060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f35061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f35062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final PAGView f35064g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f35065i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected f f35066k;

    protected FragmentSubCameraInstallTestSignalBinding(Object obj, View view, int i11, Button button, Button button2, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, PAGView pAGView, TextView textView) {
        super(obj, view, i11);
        this.f35058a = button;
        this.f35059b = button2;
        this.f35060c = imageView;
        this.f35061d = imageView2;
        this.f35062e = imageView3;
        this.f35063f = linearLayout;
        this.f35064g = pAGView;
        this.f35065i = textView;
    }
}
