package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.trv.viewmodel.TRVTemperatureCorrectionViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvTemperatureCorrectionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final CardView f27920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CardView f27921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f27922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f27923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f27924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final ItemSettingLayout2 f27925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f27926g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RadioGroup f27927i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f27928k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27929o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected TRVTemperatureCorrectionViewModel f27930p;

    protected ActivityKasaTrvTemperatureCorrectionBinding(Object obj, View view, int i11, CardView cardView, CardView cardView2, ImageView imageView, ImageView imageView2, TPRadioButton tPRadioButton, ItemSettingLayout2 itemSettingLayout2, TPRadioButton tPRadioButton2, RadioGroup radioGroup, TextView textView) {
        super(obj, view, i11);
        this.f27920a = cardView;
        this.f27921b = cardView2;
        this.f27922c = imageView;
        this.f27923d = imageView2;
        this.f27924e = tPRadioButton;
        this.f27925f = itemSettingLayout2;
        this.f27926g = tPRadioButton2;
        this.f27927i = radioGroup;
        this.f27928k = textView;
    }

    public abstract void d(@Nullable TRVTemperatureCorrectionViewModel tRVTemperatureCorrectionViewModel);
}
