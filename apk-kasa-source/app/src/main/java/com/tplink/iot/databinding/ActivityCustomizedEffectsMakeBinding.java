package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.devices.lightstrip.viewmodel.effects.CustomizedEffectsMakeViewModel;
import com.tplink.iot.devices.lightstrip.widget.DiscreteSeekBarTextView;
import com.tplink.iot.devices.lightstrip.widget.multicolorpalette.MultiColorPaletteView;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityCustomizedEffectsMakeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final BrightnessSeekBar f26257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f26258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f26259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final DiscreteSeekBarTextView f26260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final MultiColorPaletteView f26262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RecyclerView f26263g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final SeekBar f26264i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final SeekBar f26265k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f26266o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26267p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected CustomizedEffectsMakeViewModel f26268q;

    protected ActivityCustomizedEffectsMakeBinding(Object obj, View view, int i11, BrightnessSeekBar brightnessSeekBar, Button button, Button button2, DiscreteSeekBarTextView discreteSeekBarTextView, ItemSettingLayout itemSettingLayout, MultiColorPaletteView multiColorPaletteView, RecyclerView recyclerView, SeekBar seekBar, SeekBar seekBar2, TextView textView) {
        super(obj, view, i11);
        this.f26257a = brightnessSeekBar;
        this.f26258b = button;
        this.f26259c = button2;
        this.f26260d = discreteSeekBarTextView;
        this.f26261e = itemSettingLayout;
        this.f26262f = multiColorPaletteView;
        this.f26263g = recyclerView;
        this.f26264i = seekBar;
        this.f26265k = seekBar2;
        this.f26266o = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable CustomizedEffectsMakeViewModel customizedEffectsMakeViewModel);
}
