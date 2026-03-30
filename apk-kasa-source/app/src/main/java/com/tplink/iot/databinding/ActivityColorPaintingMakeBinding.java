package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.lightstrip.viewmodel.effects.ColorPaintingMakeViewModel;
import com.tplink.iot.devices.lightstrip.widget.ColorPaintingSegmentView;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityColorPaintingMakeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final BrightnessSeekBar f26213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f26214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f26215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ColorPaintingSegmentView f26216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CardView f26217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26218f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ImageView f26219g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f26220i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26221k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected ColorPaintingMakeViewModel f26222o;

    protected ActivityColorPaintingMakeBinding(Object obj, View view, int i11, BrightnessSeekBar brightnessSeekBar, Button button, Button button2, ColorPaintingSegmentView colorPaintingSegmentView, CardView cardView, ItemSettingLayout itemSettingLayout, ImageView imageView, TextView textView) {
        super(obj, view, i11);
        this.f26213a = brightnessSeekBar;
        this.f26214b = button;
        this.f26215c = button2;
        this.f26216d = colorPaintingSegmentView;
        this.f26217e = cardView;
        this.f26218f = itemSettingLayout;
        this.f26219g = imageView;
        this.f26220i = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable ColorPaintingMakeViewModel colorPaintingMakeViewModel);
}
