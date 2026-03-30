package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraSoundAlarmDurationBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f31845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f31846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f31847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RadioGroup f31848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RadioButton f31849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RadioButton f31850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RecyclerView f31851g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f31852i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f31853k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f31854o;

    protected FragmentCameraSoundAlarmDurationBinding(Object obj, View view, int i11, View view2, ImageView imageView, NestedScrollView nestedScrollView, RadioGroup radioGroup, RadioButton radioButton, RadioButton radioButton2, RecyclerView recyclerView, NumberPickerView numberPickerView, TextView textView) {
        super(obj, view, i11);
        this.f31845a = view2;
        this.f31846b = imageView;
        this.f31847c = nestedScrollView;
        this.f31848d = radioGroup;
        this.f31849e = radioButton;
        this.f31850f = radioButton2;
        this.f31851g = recyclerView;
        this.f31852i = numberPickerView;
        this.f31853k = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
