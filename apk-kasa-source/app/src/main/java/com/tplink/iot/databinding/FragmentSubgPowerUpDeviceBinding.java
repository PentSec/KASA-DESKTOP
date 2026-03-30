package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubgPowerUpDeviceBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f35446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f35447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f35448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f35449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f35451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f35452g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f35453i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected f f35454k;

    protected FragmentSubgPowerUpDeviceBinding(Object obj, View view, int i11, Button button, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout, LinearLayout linearLayout, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f35446a = button;
        this.f35447b = imageView;
        this.f35448c = imageView2;
        this.f35449d = relativeLayout;
        this.f35450e = linearLayout;
        this.f35451f = textView;
        this.f35452g = textView2;
    }
}
