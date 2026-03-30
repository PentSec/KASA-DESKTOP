package com.tplink.iot.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutIftttHintBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f37280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f37282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final Button f37283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Toolbar f37284e;

    protected LayoutIftttHintBinding(Object obj, View view, int i11, TextView textView, LinearLayout linearLayout, LinearLayout linearLayout2, Button button, Toolbar toolbar) {
        super(obj, view, i11);
        this.f37280a = textView;
        this.f37281b = linearLayout;
        this.f37282c = linearLayout2;
        this.f37283d = button;
        this.f37284e = toolbar;
    }

    @NonNull
    public static LayoutIftttHintBinding d(@NonNull LayoutInflater layoutInflater) {
        return e(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static LayoutIftttHintBinding e(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LayoutIftttHintBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_ifttt_hint, null, false, obj);
    }
}
