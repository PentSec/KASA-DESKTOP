package com.tplink.iot.databinding;

import android.view.View;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicefeature.doubleclick.DoubleClickViewModel;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityDoubleClickBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final SeekBar f26642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f26643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected DoubleClickViewModel f26644c;

    protected ActivityDoubleClickBinding(Object obj, View view, int i11, SeekBar seekBar, TPSwitchCompat tPSwitchCompat) {
        super(obj, view, i11);
        this.f26642a = seekBar;
        this.f26643b = tPSwitchCompat;
    }

    public abstract void d(@Nullable DoubleClickViewModel doubleClickViewModel);
}
