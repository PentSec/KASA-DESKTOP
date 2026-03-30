package com.tplink.iot.databinding;

import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class DialogMusicRhythmLightStrengthSheetBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final SeekBar f30977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f30978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30980d;

    protected DialogMusicRhythmLightStrengthSheetBinding(Object obj, View view, int i11, SeekBar seekBar, TextView textView, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f30977a = seekBar;
        this.f30978b = textView;
        this.f30979c = textView2;
        this.f30980d = textView3;
    }
}
