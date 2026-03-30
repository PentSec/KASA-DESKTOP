package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.lightstrip.widget.CircleEffectImageView;
import com.tplink.iot.devices.lightstrip.widget.ColorEffectPlateView;
import com.tplink.iot.devices.lightstrip.widget.ColorPaintingRingView;
import com.tplink.libbaseui.base.widget.SelectableColorPointView;
import com.tplink.libbaseui.base.widget.WaveView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutLightStripGuidePageBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f37466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CircleEffectImageView f37467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ColorEffectPlateView f37468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ColorPaintingRingView f37469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f37470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f37471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final SelectableColorPointView f37472g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f37473i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final WaveView f37474k;

    protected LayoutLightStripGuidePageBinding(Object obj, View view, int i11, TextView textView, CircleEffectImageView circleEffectImageView, ColorEffectPlateView colorEffectPlateView, ColorPaintingRingView colorPaintingRingView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, SelectableColorPointView selectableColorPointView, TextView textView2, WaveView waveView) {
        super(obj, view, i11);
        this.f37466a = textView;
        this.f37467b = circleEffectImageView;
        this.f37468c = colorEffectPlateView;
        this.f37469d = colorPaintingRingView;
        this.f37470e = relativeLayout;
        this.f37471f = relativeLayout2;
        this.f37472g = selectableColorPointView;
        this.f37473i = textView2;
        this.f37474k = waveView;
    }
}
