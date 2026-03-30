package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityBaseIotDeviceSettingsBinding extends ViewDataBinding {

    @NonNull
    public final ImageView A;

    @NonNull
    public final ImageView B;

    @Bindable
    protected View.OnClickListener H;

    @Bindable
    protected IoTSettingsBaseViewModel I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f25784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f25785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f25786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25788e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25789f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f25790g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f25791i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25792k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25793o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f25794p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f25795q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25796r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout f25797s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f25798v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25799w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25800x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final View f25801y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final ImageView f25802z;

    protected ActivityBaseIotDeviceSettingsBinding(Object obj, View view, int i11, Button button, View view2, View view3, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, ConstraintLayout constraintLayout, RelativeLayout relativeLayout, ItemSettingLayout itemSettingLayout, ItemSettingLayout itemSettingLayout2, TextView textView, ItemInfoLayout itemInfoLayout, ItemSettingLayout itemSettingLayout3, ItemSettingLayout itemSettingLayout4, ItemInfoLayout itemInfoLayout2, LinearLayout linearLayout, LinearLayout linearLayout2, View view4, ImageView imageView, ImageView imageView2, ImageView imageView3) {
        super(obj, view, i11);
        this.f25784a = button;
        this.f25785b = view2;
        this.f25786c = view3;
        this.f25787d = frameLayout;
        this.f25788e = frameLayout2;
        this.f25789f = frameLayout3;
        this.f25790g = constraintLayout;
        this.f25791i = relativeLayout;
        this.f25792k = itemSettingLayout;
        this.f25793o = itemSettingLayout2;
        this.f25794p = textView;
        this.f25795q = itemInfoLayout;
        this.f25796r = itemSettingLayout3;
        this.f25797s = itemSettingLayout4;
        this.f25798v = itemInfoLayout2;
        this.f25799w = linearLayout;
        this.f25800x = linearLayout2;
        this.f25801y = view4;
        this.f25802z = imageView;
        this.A = imageView2;
        this.B = imageView3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable IoTSettingsBaseViewModel ioTSettingsBaseViewModel);
}
