package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSwitchCustomActionSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f35603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f35604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f35605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f35606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TitleBarView f35607e;

    protected FragmentSwitchCustomActionSettingBinding(Object obj, View view, int i11, View view2, View view3, View view4, TextViewPlus textViewPlus, TitleBarView titleBarView) {
        super(obj, view, i11);
        this.f35603a = view2;
        this.f35604b = view3;
        this.f35605c = view4;
        this.f35606d = textViewPlus;
        this.f35607e = titleBarView;
    }
}
