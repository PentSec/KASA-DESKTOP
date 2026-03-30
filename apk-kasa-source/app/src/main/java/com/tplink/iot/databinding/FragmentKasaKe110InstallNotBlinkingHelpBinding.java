package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.kasadevices.onboarding.widget.KasaBulletPointOneLineTextView;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaKe110InstallNotBlinkingHelpBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f32999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f33000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final VariousImageViewLayout f33001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f33003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final KasaBulletPointOneLineTextView f33004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final KasaBulletPointOneLineTextView f33005g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final KasaBulletPointOneLineTextView f33006i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f33007k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f33008o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f33009p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected f f33010q;

    protected FragmentKasaKe110InstallNotBlinkingHelpBinding(Object obj, View view, int i11, Button button, ImageView imageView, VariousImageViewLayout variousImageViewLayout, LinearLayout linearLayout, TextView textView, KasaBulletPointOneLineTextView kasaBulletPointOneLineTextView, KasaBulletPointOneLineTextView kasaBulletPointOneLineTextView2, KasaBulletPointOneLineTextView kasaBulletPointOneLineTextView3, TextView textView2, TextView textView3) {
        super(obj, view, i11);
        this.f32999a = button;
        this.f33000b = imageView;
        this.f33001c = variousImageViewLayout;
        this.f33002d = linearLayout;
        this.f33003e = textView;
        this.f33004f = kasaBulletPointOneLineTextView;
        this.f33005g = kasaBulletPointOneLineTextView2;
        this.f33006i = kasaBulletPointOneLineTextView3;
        this.f33007k = textView2;
        this.f33008o = textView3;
    }
}
