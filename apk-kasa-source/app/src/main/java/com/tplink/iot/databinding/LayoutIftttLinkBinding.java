package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutIftttLinkBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Button f37291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Toolbar f37292d;

    protected LayoutIftttLinkBinding(Object obj, View view, int i11, LinearLayout linearLayout, LinearLayout linearLayout2, Button button, Toolbar toolbar) {
        super(obj, view, i11);
        this.f37289a = linearLayout;
        this.f37290b = linearLayout2;
        this.f37291c = button;
        this.f37292d = toolbar;
    }

    @NonNull
    public static LayoutIftttLinkBinding d(@NonNull LayoutInflater layoutInflater) {
        return e(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutIftttLinkBinding e(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LayoutIftttLinkBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_ifttt_link, null, false, obj);
    }
}
