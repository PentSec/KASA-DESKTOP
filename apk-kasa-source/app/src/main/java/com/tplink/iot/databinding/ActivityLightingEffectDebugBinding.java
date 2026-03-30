package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.ChipGroup;
import com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityLightingEffectDebugBinding extends ViewDataBinding {

    @NonNull
    public final AppCompatSpinner A;

    @NonNull
    public final AppCompatSpinner B;

    @NonNull
    public final TextView H;

    @Bindable
    protected View.OnClickListener I;

    @Bindable
    protected LightingEffectDebugViewModel L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f28085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f28086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f28087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Button f28088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Button f28089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Button f28090f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ChipGroup f28091g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28092i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28093k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28094o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28095p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final SeekBar f28096q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final SeekBar f28097r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final SeekBar f28098s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final SeekBar f28099v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final SeekBar f28100w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final SeekBar f28101x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final SeekBar f28102y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final AppCompatSpinner f28103z;

    protected ActivityLightingEffectDebugBinding(Object obj, View view, int i11, Button button, Button button2, Button button3, Button button4, Button button5, Button button6, ChipGroup chipGroup, RecyclerView recyclerView, RecyclerView recyclerView2, RecyclerView recyclerView3, RecyclerView recyclerView4, SeekBar seekBar, SeekBar seekBar2, SeekBar seekBar3, SeekBar seekBar4, SeekBar seekBar5, SeekBar seekBar6, SeekBar seekBar7, AppCompatSpinner appCompatSpinner, AppCompatSpinner appCompatSpinner2, AppCompatSpinner appCompatSpinner3, TextView textView) {
        super(obj, view, i11);
        this.f28085a = button;
        this.f28086b = button2;
        this.f28087c = button3;
        this.f28088d = button4;
        this.f28089e = button5;
        this.f28090f = button6;
        this.f28091g = chipGroup;
        this.f28092i = recyclerView;
        this.f28093k = recyclerView2;
        this.f28094o = recyclerView3;
        this.f28095p = recyclerView4;
        this.f28096q = seekBar;
        this.f28097r = seekBar2;
        this.f28098s = seekBar3;
        this.f28099v = seekBar4;
        this.f28100w = seekBar5;
        this.f28101x = seekBar6;
        this.f28102y = seekBar7;
        this.f28103z = appCompatSpinner;
        this.A = appCompatSpinner2;
        this.B = appCompatSpinner3;
        this.H = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable LightingEffectDebugViewModel lightingEffectDebugViewModel);
}
