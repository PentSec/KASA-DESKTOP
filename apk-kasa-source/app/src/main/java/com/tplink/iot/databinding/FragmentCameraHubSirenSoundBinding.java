package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraHubSirenSoundBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f31707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final SeekBar f31708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f31709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected Integer f31710d;

    protected FragmentCameraHubSirenSoundBinding(Object obj, View view, int i11, RecyclerView recyclerView, SeekBar seekBar, FrameLayout frameLayout) {
        super(obj, view, i11);
        this.f31707a = recyclerView;
        this.f31708b = seekBar;
        this.f31709c = frameLayout;
    }

    public abstract void d(@Nullable Integer num);
}
