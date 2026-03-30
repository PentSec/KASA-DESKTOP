package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.ChargingPrivacyModeViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityChargingPrivacyModeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f26162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CheckBox f26163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CheckBox f26165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f26166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final View f26167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f26168g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26169i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26170k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26171o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final Toolbar f26172p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26173q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final TextView f26174r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26175s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Bindable
    protected ChargingPrivacyModeViewModel f26176v;

    protected ActivityChargingPrivacyModeBinding(Object obj, View view, int i11, TextView textView, CheckBox checkBox, LinearLayout linearLayout, CheckBox checkBox2, TextView textView2, View view2, View view3, LinearLayout linearLayout2, LinearLayout linearLayout3, CameraLoadingView cameraLoadingView, Toolbar toolbar, LinearLayout linearLayout4, TextView textView3) {
        super(obj, view, i11);
        this.f26162a = textView;
        this.f26163b = checkBox;
        this.f26164c = linearLayout;
        this.f26165d = checkBox2;
        this.f26166e = textView2;
        this.f26167f = view2;
        this.f26168g = view3;
        this.f26169i = linearLayout2;
        this.f26170k = linearLayout3;
        this.f26171o = cameraLoadingView;
        this.f26172p = toolbar;
        this.f26173q = linearLayout4;
        this.f26174r = textView3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable ChargingPrivacyModeViewModel chargingPrivacyModeViewModel);
}
