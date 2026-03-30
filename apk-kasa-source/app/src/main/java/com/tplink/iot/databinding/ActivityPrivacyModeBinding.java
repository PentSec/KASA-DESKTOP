package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import com.tplink.iot.viewmodel.ipcamera.play.LensMaskViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPrivacyModeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f28880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f28881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CheckBox f28882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f28883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f28884e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected LensMaskViewModel f28885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected LiveData<Boolean> f28886g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected String f28887i;

    protected ActivityPrivacyModeBinding(Object obj, View view, int i11, CameraLoadingView cameraLoadingView, View view2, CheckBox checkBox, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f28880a = cameraLoadingView;
        this.f28881b = view2;
        this.f28882c = checkBox;
        this.f28883d = textView;
        this.f28884e = textView2;
    }

    public abstract void d(@Nullable String str);

    public abstract void e(@Nullable LensMaskViewModel lensMaskViewModel);
}
