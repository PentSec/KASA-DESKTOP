package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import com.tplink.iot.viewmodel.ipcamera.play.kasa.KasaModeSoundDetectionViewModel;
import com.tplink.iot.widget.NoninteractiveCheckBox;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaModeSoundDetectionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f27489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final NoninteractiveCheckBox f27490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f27491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f27493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final SeekBar f27494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f27495g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f27496i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f27497k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final NoninteractiveCheckBox f27498o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected KasaModeSoundDetectionViewModel f27499p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27500q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected SeekBarBindingAdapter.OnStopTrackingTouch f27501r;

    protected ActivityKasaModeSoundDetectionBinding(Object obj, View view, int i11, TextView textView, NoninteractiveCheckBox noninteractiveCheckBox, ImageView imageView, LinearLayout linearLayout, RelativeLayout relativeLayout, SeekBar seekBar, TextView textView2, TextView textView3, TextView textView4, NoninteractiveCheckBox noninteractiveCheckBox2) {
        super(obj, view, i11);
        this.f27489a = textView;
        this.f27490b = noninteractiveCheckBox;
        this.f27491c = imageView;
        this.f27492d = linearLayout;
        this.f27493e = relativeLayout;
        this.f27494f = seekBar;
        this.f27495g = textView2;
        this.f27496i = textView3;
        this.f27497k = textView4;
        this.f27498o = noninteractiveCheckBox2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch);

    public abstract void f(@Nullable KasaModeSoundDetectionViewModel kasaModeSoundDetectionViewModel);
}
