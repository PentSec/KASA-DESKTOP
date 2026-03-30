package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.kasa.KasaModeDetectionSettingsViewModel;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaModeDetectSettingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f27433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f27434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f27435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Toolbar f27436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f27437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f27438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected KasaModeDetectionSettingsViewModel f27439g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27440i;

    protected ActivityKasaModeDetectSettingBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2, ItemSettingLayout itemSettingLayout3, Toolbar toolbar, ItemSettingLayout itemSettingLayout4, TextView textView) {
        super(obj, view, i11);
        this.f27433a = itemSettingLayout;
        this.f27434b = itemSettingLayout2;
        this.f27435c = itemSettingLayout3;
        this.f27436d = toolbar;
        this.f27437e = itemSettingLayout4;
        this.f27438f = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable KasaModeDetectionSettingsViewModel kasaModeDetectionSettingsViewModel);
}
