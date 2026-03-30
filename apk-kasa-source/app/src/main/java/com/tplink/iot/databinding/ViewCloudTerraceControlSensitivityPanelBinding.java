package com.tplink.iot.databinding;

import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.lifecycle.LiveData;
import com.tplink.iot.view.ipcamera.widget.touchlayout.TouchListenerCardView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ViewCloudTerraceControlSensitivityPanelBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TouchListenerCardView f38621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final SeekBar f38622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f38623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f38624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f38625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected LiveData<Integer> f38626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected SeekBarBindingAdapter.OnStopTrackingTouch f38627g;

    protected ViewCloudTerraceControlSensitivityPanelBinding(Object obj, View view, int i11, TouchListenerCardView touchListenerCardView, SeekBar seekBar, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f38621a = touchListenerCardView;
        this.f38622b = seekBar;
        this.f38623c = textView;
        this.f38624d = textView2;
        this.f38625e = textView3;
    }

    public abstract void d(@Nullable LiveData<Integer> liveData);

    public abstract void e(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch);
}
