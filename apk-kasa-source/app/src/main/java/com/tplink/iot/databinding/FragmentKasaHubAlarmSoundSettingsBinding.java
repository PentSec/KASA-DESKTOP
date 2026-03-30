package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.widget.SmoothSeekbar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaHubAlarmSoundSettingsBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f32949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final SmoothSeekbar f32950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f32951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected Integer f32952d;

    protected FragmentKasaHubAlarmSoundSettingsBinding(Object obj, View view, int i11, RecyclerView recyclerView, SmoothSeekbar smoothSeekbar, FrameLayout frameLayout) {
        super(obj, view, i11);
        this.f32949a = recyclerView;
        this.f32950b = smoothSeekbar;
        this.f32951c = frameLayout;
    }

    public abstract void d(@Nullable Integer num);
}
