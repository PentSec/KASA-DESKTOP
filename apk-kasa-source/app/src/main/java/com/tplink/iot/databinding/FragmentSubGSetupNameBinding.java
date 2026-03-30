package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubGSetupNameBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f35346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f35347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f35348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f35349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f35350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f35351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f35352g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected f f35353i;

    protected FragmentSubGSetupNameBinding(Object obj, View view, int i11, Button button, DrawableEditText drawableEditText, ImageView imageView, RelativeLayout relativeLayout, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f35346a = button;
        this.f35347b = drawableEditText;
        this.f35348c = imageView;
        this.f35349d = relativeLayout;
        this.f35350e = textView;
        this.f35351f = textView2;
    }
}
