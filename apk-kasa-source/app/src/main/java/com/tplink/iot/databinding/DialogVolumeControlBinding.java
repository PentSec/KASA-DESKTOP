package com.tplink.iot.databinding;

import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.widget.touchlayout.TouchListenerConstraintLayout;
import com.tplink.iot.viewmodel.ipcamera.play.TalkViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogVolumeControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TouchListenerConstraintLayout f31004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final SeekBar f31005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final SeekBar f31006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f31007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f31008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected TalkViewModel f31009f;

    protected DialogVolumeControlBinding(Object obj, View view, int i11, TouchListenerConstraintLayout touchListenerConstraintLayout, SeekBar seekBar, SeekBar seekBar2, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f31004a = touchListenerConstraintLayout;
        this.f31005b = seekBar;
        this.f31006c = seekBar2;
        this.f31007d = textView;
        this.f31008e = textView2;
    }

    public abstract void d(@Nullable TalkViewModel talkViewModel);
}
