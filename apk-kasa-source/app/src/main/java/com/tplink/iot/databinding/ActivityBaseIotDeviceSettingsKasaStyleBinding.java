package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.iot.widget.trv.ItemSettingLayout3;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityBaseIotDeviceSettingsKasaStyleBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f25803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f25805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f25806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f25807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f25808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout3 f25809g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f25810i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f25811k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f25812o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ItemInfoLayout f25813p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25814q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final LinearLayout f25815r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ImageView f25816s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f25817v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f25818w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Bindable
    protected IoTSettingsBaseViewModel f25819x;

    protected ActivityBaseIotDeviceSettingsKasaStyleBinding(Object obj, View view, int i11, Button button, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, ConstraintLayout constraintLayout, ItemSettingLayout2 itemSettingLayout2, ItemSettingLayout3 itemSettingLayout3, ItemSettingLayout2 itemSettingLayout22, ItemSettingLayout2 itemSettingLayout23, TextView textView, ItemInfoLayout itemInfoLayout, LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView2, TextViewPlus textViewPlus) {
        super(obj, view, i11);
        this.f25803a = button;
        this.f25804b = frameLayout;
        this.f25805c = frameLayout2;
        this.f25806d = imageView;
        this.f25807e = constraintLayout;
        this.f25808f = itemSettingLayout2;
        this.f25809g = itemSettingLayout3;
        this.f25810i = itemSettingLayout22;
        this.f25811k = itemSettingLayout23;
        this.f25812o = textView;
        this.f25813p = itemInfoLayout;
        this.f25814q = linearLayout;
        this.f25815r = linearLayout2;
        this.f25816s = imageView2;
        this.f25817v = textViewPlus;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable IoTSettingsBaseViewModel ioTSettingsBaseViewModel);
}
