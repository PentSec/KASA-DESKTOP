package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAlarmVolumeSettingsBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f25538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final SeekBar f25539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Bindable
    protected Integer f25541d;

    protected ActivityAlarmVolumeSettingsBinding(Object obj, View view, int i11, RecyclerView recyclerView, SeekBar seekBar, FrameLayout frameLayout) {
        super(obj, view, i11);
        this.f25538a = recyclerView;
        this.f25539b = seekBar;
        this.f25540c = frameLayout;
    }
}
