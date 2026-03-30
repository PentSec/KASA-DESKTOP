package com.tplink.hellotp.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.ui.SilentSwitch;
import com.tplink.hellotp.ui.SwitchWithProgressView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityLinkieOnSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f10839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CircularProgressView f10840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f10841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final SilentSwitch f10842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final SwitchWithProgressView f10843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TitleBarView f10844f;

    protected ActivityLinkieOnSettingBinding(Object obj, View view, int i11, TextViewPlus textViewPlus, CircularProgressView circularProgressView, LinearLayout linearLayout, SilentSwitch silentSwitch, SwitchWithProgressView switchWithProgressView, TitleBarView titleBarView) {
        super(obj, view, i11);
        this.f10839a = textViewPlus;
        this.f10840b = circularProgressView;
        this.f10841c = linearLayout;
        this.f10842d = silentSwitch;
        this.f10843e = switchWithProgressView;
        this.f10844f = titleBarView;
    }
}
