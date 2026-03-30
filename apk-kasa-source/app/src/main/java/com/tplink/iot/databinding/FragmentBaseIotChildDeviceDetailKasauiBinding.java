package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.SpotlightView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.hellotp.ui.tab.SlidingSelectorTabLayout;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.iot.kasadevices.kasaswitch.preset.LightPresetView;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentBaseIotChildDeviceDetailKasauiBinding extends ViewDataBinding {

    @NonNull
    public final MultiFeaturesGridView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final SlidingSelectorTabLayout H;

    @NonNull
    public final TextView I;

    @NonNull
    public final TextView L;

    @NonNull
    public final TextViewPlus M;

    @NonNull
    public final TextViewPlus P;

    @NonNull
    public final SpotlightView Q;

    @Bindable
    protected View.OnClickListener W;

    @Bindable
    protected IoTDetailBaseViewModel X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LayoutDeviceOverheatTipsKasaStyleBinding f31215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f31216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f31217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f31218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final FrameLayout f31219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final FrameLayout f31220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f31221g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f31222i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31223k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31224o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f31225p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f31226q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ImageView f31227r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ImageView f31228s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ImageView f31229v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final ImageView f31230w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final LightPresetView f31231x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f31232y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31233z;

    protected FragmentBaseIotChildDeviceDetailKasauiBinding(Object obj, View view, int i11, LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding, CardView cardView, CardView cardView2, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, FrameLayout frameLayout4, ImageView imageView, LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView2, AppSVGImageView appSVGImageView, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, LightPresetView lightPresetView, ConstraintLayout constraintLayout, LinearLayout linearLayout3, MultiFeaturesGridView multiFeaturesGridView, TextView textView, SlidingSelectorTabLayout slidingSelectorTabLayout, TextView textView2, TextView textView3, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, SpotlightView spotlightView) {
        super(obj, view, i11);
        this.f31215a = layoutDeviceOverheatTipsKasaStyleBinding;
        this.f31216b = cardView;
        this.f31217c = cardView2;
        this.f31218d = frameLayout;
        this.f31219e = frameLayout2;
        this.f31220f = frameLayout3;
        this.f31221g = frameLayout4;
        this.f31222i = imageView;
        this.f31223k = linearLayout;
        this.f31224o = linearLayout2;
        this.f31225p = imageView2;
        this.f31226q = appSVGImageView;
        this.f31227r = imageView3;
        this.f31228s = imageView4;
        this.f31229v = imageView5;
        this.f31230w = imageView6;
        this.f31231x = lightPresetView;
        this.f31232y = constraintLayout;
        this.f31233z = linearLayout3;
        this.A = multiFeaturesGridView;
        this.B = textView;
        this.H = slidingSelectorTabLayout;
        this.I = textView2;
        this.L = textView3;
        this.M = textViewPlus;
        this.P = textViewPlus2;
        this.Q = spotlightView;
    }

    @NonNull
    public static FragmentBaseIotChildDeviceDetailKasauiBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentBaseIotChildDeviceDetailKasauiBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (FragmentBaseIotChildDeviceDetailKasauiBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_base_iot_child_device_detail_kasaui, viewGroup, z11, obj);
    }

    public abstract void f(@Nullable IoTDetailBaseViewModel ioTDetailBaseViewModel);

    public abstract void h(@Nullable View.OnClickListener onClickListener);
}
