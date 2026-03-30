package com.tplink.iot.databinding;

import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityHubAlarmSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f27095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f27096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Toolbar f27097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RecyclerView f27098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f27099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f27100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f27101g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f27102i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f27103k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final SeekBar f27104o;

    protected ActivityHubAlarmSettingBinding(Object obj, View view, int i11, TextView textView, CameraLoadingView cameraLoadingView, Toolbar toolbar, RecyclerView recyclerView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, SeekBar seekBar) {
        super(obj, view, i11);
        this.f27095a = textView;
        this.f27096b = cameraLoadingView;
        this.f27097c = toolbar;
        this.f27098d = recyclerView;
        this.f27099e = textView2;
        this.f27100f = textView3;
        this.f27101g = textView4;
        this.f27102i = textView5;
        this.f27103k = textView6;
        this.f27104o = seekBar;
    }
}
