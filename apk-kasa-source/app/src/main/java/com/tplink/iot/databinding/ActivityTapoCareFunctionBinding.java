package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.card.MaterialCardView;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.detection.DetectionSettingsViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.TPCircleMaskView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityTapoCareFunctionBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final TextView L;

    @NonNull
    public final TextView M;

    @Bindable
    protected ObservableBoolean M1;

    @NonNull
    public final TextView P;

    @NonNull
    public final TextView Q;

    @NonNull
    public final TextView W;

    @NonNull
    public final TextView X;

    @NonNull
    public final TextView Y;

    @NonNull
    public final TextView Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPCircleMaskView f30060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f30061b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    public final TextView f30062b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f30064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f30065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f30066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f30067g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f30068i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f30069i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f30070k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final Toolbar f30071o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f30072p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    public final TextView f30073p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @Bindable
    protected ObservableField<String> f30074p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextView f30075q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f30076r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f30077s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final MaterialCardView f30078v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @Bindable
    protected ObservableField<String> f30079v1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f30080w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f30081x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @Bindable
    protected DetectionSettingsViewModel f30082x1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f30083y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @Bindable
    protected CloudVideoViewModel f30084y1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f30085z;

    protected ActivityTapoCareFunctionBinding(Object obj, View view, int i11, TPCircleMaskView tPCircleMaskView, TextView textView, LinearLayout linearLayout, ConstraintLayout constraintLayout, ItemSettingLayout itemSettingLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, CameraLoadingView cameraLoadingView, Toolbar toolbar, TextView textView2, TextView textView3, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, MaterialCardView materialCardView, ConstraintLayout constraintLayout7, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20) {
        super(obj, view, i11);
        this.f30060a = tPCircleMaskView;
        this.f30061b = textView;
        this.f30063c = linearLayout;
        this.f30064d = constraintLayout;
        this.f30065e = itemSettingLayout;
        this.f30066f = constraintLayout2;
        this.f30067g = constraintLayout3;
        this.f30068i = constraintLayout4;
        this.f30070k = cameraLoadingView;
        this.f30071o = toolbar;
        this.f30072p = textView2;
        this.f30075q = textView3;
        this.f30076r = constraintLayout5;
        this.f30077s = constraintLayout6;
        this.f30078v = materialCardView;
        this.f30080w = constraintLayout7;
        this.f30081x = textView4;
        this.f30083y = textView5;
        this.f30085z = textView6;
        this.A = textView7;
        this.B = textView8;
        this.H = textView9;
        this.I = textView10;
        this.L = textView11;
        this.M = textView12;
        this.P = textView13;
        this.Q = textView14;
        this.W = textView15;
        this.X = textView16;
        this.Y = textView17;
        this.Z = textView18;
        this.f30073p0 = textView19;
        this.f30062b1 = textView20;
    }

    public abstract void d(@Nullable CloudVideoViewModel cloudVideoViewModel);

    public abstract void e(@Nullable DetectionSettingsViewModel detectionSettingsViewModel);

    public abstract void f(@Nullable View.OnClickListener onClickListener);

    public abstract void h(@Nullable ObservableField<String> observableField);

    public abstract void i(@Nullable ObservableBoolean observableBoolean);

    public abstract void j(@Nullable ObservableField<String> observableField);
}
