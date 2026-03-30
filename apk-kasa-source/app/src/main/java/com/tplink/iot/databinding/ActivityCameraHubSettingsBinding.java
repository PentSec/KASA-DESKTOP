package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.camerahub.viewmodel.CameraHubSettingsViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.DiagnoseSettingViewModel;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityCameraHubSettingsBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @Bindable
    protected View.OnClickListener B;

    @Bindable
    protected CameraHubSettingsViewModel H;

    @Bindable
    protected DiagnoseSettingViewModel I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f26060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Button f26061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f26062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26063d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26064e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26066g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26067i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26068k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f26069o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f26070p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26071q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26072r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f26073s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f26074v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26075w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final ImageView f26076x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final ImageView f26077y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f26078z;

    protected ActivityCameraHubSettingsBinding(Object obj, View view, int i11, Button button, Button button2, View view2, ItemSettingLayout itemSettingLayout, ConstraintLayout constraintLayout, ItemSettingLayout itemSettingLayout2, ItemSettingLayout itemSettingLayout3, ItemSettingLayout itemSettingLayout4, ItemSettingLayout itemSettingLayout5, TextView textView, RelativeLayout relativeLayout, ItemSettingLayout itemSettingLayout6, ItemSettingLayout itemSettingLayout7, ItemSettingLayout itemSettingLayout8, ItemInfoLayout itemInfoLayout, LinearLayout linearLayout, ImageView imageView, ImageView imageView2, TPSwitchCompat tPSwitchCompat, TextView textView2) {
        super(obj, view, i11);
        this.f26060a = button;
        this.f26061b = button2;
        this.f26062c = view2;
        this.f26063d = itemSettingLayout;
        this.f26064e = constraintLayout;
        this.f26065f = itemSettingLayout2;
        this.f26066g = itemSettingLayout3;
        this.f26067i = itemSettingLayout4;
        this.f26068k = itemSettingLayout5;
        this.f26069o = textView;
        this.f26070p = relativeLayout;
        this.f26071q = itemSettingLayout6;
        this.f26072r = itemSettingLayout7;
        this.f26073s = itemSettingLayout8;
        this.f26074v = itemInfoLayout;
        this.f26075w = linearLayout;
        this.f26076x = imageView;
        this.f26077y = imageView2;
        this.f26078z = tPSwitchCompat;
        this.A = textView2;
    }

    public abstract void d(@Nullable DiagnoseSettingViewModel diagnoseSettingViewModel);

    public abstract void e(@Nullable View.OnClickListener onClickListener);

    public abstract void f(@Nullable CameraHubSettingsViewModel cameraHubSettingsViewModel);
}
