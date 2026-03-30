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
public abstract class FragmentAlarmSoundSettingsBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f31191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final SmoothSeekbar f31192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f31193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected Integer f31194d;

    protected FragmentAlarmSoundSettingsBinding(Object obj, View view, int i11, RecyclerView recyclerView, SmoothSeekbar smoothSeekbar, FrameLayout frameLayout) {
        super(obj, view, i11);
        this.f31191a = recyclerView;
        this.f31192b = smoothSeekbar;
        this.f31193c = frameLayout;
    }

    public abstract void d(@Nullable Integer num);
}
