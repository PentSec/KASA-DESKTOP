package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.play.CloudTerraceControlViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.LensMaskViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.AdvancedSettingViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.DiagnoseSettingViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.LdcSettingViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAdvancedSettingNewIpcBinding extends ViewDataBinding {

    @Bindable
    protected LdcSettingViewModel A;

    @Bindable
    protected DiagnoseSettingViewModel B;

    @Bindable
    protected View.OnClickListener H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f25414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f25415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25419g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25420i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25421k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25422o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25423p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25424q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25425r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final TextView f25426s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final Toolbar f25427v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25428w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected AdvancedSettingViewModel f25429x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Bindable
    protected CloudTerraceControlViewModel f25430y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Bindable
    protected LensMaskViewModel f25431z;

    protected ActivityAdvancedSettingNewIpcBinding(Object obj, View view, int i11, RelativeLayout relativeLayout, TextView textView, CameraLoadingView cameraLoadingView, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2, ItemSettingLayout itemSettingLayout3, ItemSettingLayout itemSettingLayout4, ItemSettingLayout itemSettingLayout5, ItemSettingLayout itemSettingLayout6, ItemSettingLayout itemSettingLayout7, ItemSettingLayout itemSettingLayout8, ItemSettingLayout itemSettingLayout9, ItemSettingLayout itemSettingLayout10, TextView textView2, Toolbar toolbar, ItemSettingLayout itemSettingLayout11) {
        super(obj, view, i11);
        this.f25413a = relativeLayout;
        this.f25414b = textView;
        this.f25415c = cameraLoadingView;
        this.f25416d = itemSettingLayout;
        this.f25417e = itemSettingLayout2;
        this.f25418f = itemSettingLayout3;
        this.f25419g = itemSettingLayout4;
        this.f25420i = itemSettingLayout5;
        this.f25421k = itemSettingLayout6;
        this.f25422o = itemSettingLayout7;
        this.f25423p = itemSettingLayout8;
        this.f25424q = itemSettingLayout9;
        this.f25425r = itemSettingLayout10;
        this.f25426s = textView2;
        this.f25427v = toolbar;
        this.f25428w = itemSettingLayout11;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable CloudTerraceControlViewModel cloudTerraceControlViewModel);

    public abstract void f(@Nullable DiagnoseSettingViewModel diagnoseSettingViewModel);

    public abstract void h(@Nullable LdcSettingViewModel ldcSettingViewModel);

    public abstract void i(@Nullable LensMaskViewModel lensMaskViewModel);

    public abstract void j(@Nullable AdvancedSettingViewModel advancedSettingViewModel);
}
