package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.wifiswitch.viewmodel.WiFiSwitchDetailViewModel;
import com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerLayout;
import com.tplink.iot.widget.DiffuseViewV2;
import com.tplink.libbaseui.base.widget.BulbPresetsView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutWifiSwitchDetailContentExtBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final BrightnessControllerLayout f38499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final BulbPresetsView f38500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final DiffuseViewV2 f38501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f38502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f38503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f38504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f38505g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f38506i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f38507k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f38508o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f38509p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected WiFiSwitchDetailViewModel f38510q;

    protected LayoutWifiSwitchDetailContentExtBinding(Object obj, View view, int i11, BrightnessControllerLayout brightnessControllerLayout, BulbPresetsView bulbPresetsView, DiffuseViewV2 diffuseViewV2, ImageView imageView, LinearLayout linearLayout, ConstraintLayout constraintLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f38499a = brightnessControllerLayout;
        this.f38500b = bulbPresetsView;
        this.f38501c = diffuseViewV2;
        this.f38502d = imageView;
        this.f38503e = linearLayout;
        this.f38504f = constraintLayout;
        this.f38505g = linearLayout2;
        this.f38506i = linearLayout3;
        this.f38507k = textView;
        this.f38508o = textView2;
    }
}
