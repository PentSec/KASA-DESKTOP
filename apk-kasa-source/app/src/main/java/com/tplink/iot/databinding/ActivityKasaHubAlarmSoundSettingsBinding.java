package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.titlebar.TitleBarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaHubAlarmSoundSettingsBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f27278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TitleBarView f27279b;

    protected ActivityKasaHubAlarmSoundSettingsBinding(Object obj, View view, int i11, FrameLayout frameLayout, TitleBarView titleBarView) {
        super(obj, view, i11);
        this.f27278a = frameLayout;
        this.f27279b = titleBarView;
    }
}
