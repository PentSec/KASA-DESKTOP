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
import com.tplink.iot.devices.switches.widget.GroupOnOffView;
import com.tplink.iot.kasadevices.kasaswitch.preset.LightPresetView;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentBaseIotDeviceDetailKasauiBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextViewPlus B;

    @NonNull
    public final SpotlightView H;

    @Bindable
    protected View.OnClickListener I;

    @Bindable
    protected IoTDetailBaseViewModel L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LayoutDeviceOverheatTipsKasaStyleBinding f31236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f31237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f31238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f31239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final FrameLayout f31240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final FrameLayout f31241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f31242g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final GroupOnOffView f31243i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f31244k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f31245o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final AppSVGImageView f31246p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f31247q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ImageView f31248r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final LightPresetView f31249s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31250v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final MultiFeaturesGridView f31251w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final SlidingSelectorTabLayout f31252x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f31253y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f31254z;

    protected FragmentBaseIotDeviceDetailKasauiBinding(Object obj, View view, int i11, LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding, CardView cardView, CardView cardView2, ConstraintLayout constraintLayout, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, GroupOnOffView groupOnOffView, ImageView imageView, ImageView imageView2, AppSVGImageView appSVGImageView, ImageView imageView3, ImageView imageView4, LightPresetView lightPresetView, LinearLayout linearLayout, MultiFeaturesGridView multiFeaturesGridView, SlidingSelectorTabLayout slidingSelectorTabLayout, TextViewPlus textViewPlus, TextView textView, TextView textView2, TextViewPlus textViewPlus2, SpotlightView spotlightView) {
        super(obj, view, i11);
        this.f31236a = layoutDeviceOverheatTipsKasaStyleBinding;
        this.f31237b = cardView;
        this.f31238c = cardView2;
        this.f31239d = constraintLayout;
        this.f31240e = frameLayout;
        this.f31241f = frameLayout2;
        this.f31242g = frameLayout3;
        this.f31243i = groupOnOffView;
        this.f31244k = imageView;
        this.f31245o = imageView2;
        this.f31246p = appSVGImageView;
        this.f31247q = imageView3;
        this.f31248r = imageView4;
        this.f31249s = lightPresetView;
        this.f31250v = linearLayout;
        this.f31251w = multiFeaturesGridView;
        this.f31252x = slidingSelectorTabLayout;
        this.f31253y = textViewPlus;
        this.f31254z = textView;
        this.A = textView2;
        this.B = textViewPlus2;
        this.H = spotlightView;
    }

    @NonNull
    public static FragmentBaseIotDeviceDetailKasauiBinding d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11) {
        return e(layoutInflater, viewGroup, z11, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentBaseIotDeviceDetailKasauiBinding e(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z11, @Nullable Object obj) {
        return (FragmentBaseIotDeviceDetailKasauiBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_base_iot_device_detail_kasaui, viewGroup, z11, obj);
    }

    public abstract void f(@Nullable IoTDetailBaseViewModel ioTDetailBaseViewModel);

    public abstract void h(@Nullable View.OnClickListener onClickListener);
}
