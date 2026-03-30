package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioButton;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.InnerTimeSelectView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentAutoOffTimerSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final InnerTimeSelectView f31209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RadioButton f31210b;

    protected FragmentAutoOffTimerSettingBinding(Object obj, View view, int i11, InnerTimeSelectView innerTimeSelectView, RadioButton radioButton) {
        super(obj, view, i11);
        this.f31209a = innerTimeSelectView;
        this.f31210b = radioButton;
    }
}
