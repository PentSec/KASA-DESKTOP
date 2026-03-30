package com.tplink.iot.databinding;

import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityChildCamRecordManageBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f26201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f26202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CheckBox f26203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f26204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f26205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected StoreManageViewModel f26206g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26207i;

    protected ActivityChildCamRecordManageBinding(Object obj, View view, int i11, ItemSettingLayout itemSettingLayout, CameraLoadingView cameraLoadingView, FrameLayout frameLayout, CheckBox checkBox, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f26200a = itemSettingLayout;
        this.f26201b = cameraLoadingView;
        this.f26202c = frameLayout;
        this.f26203d = checkBox;
        this.f26204e = textView;
        this.f26205f = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable StoreManageViewModel storeManageViewModel);
}
