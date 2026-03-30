package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentRecordTypeDialogBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f33893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f33894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final AppCompatRadioButton f33895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final AppCompatRadioButton f33896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Button f33897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f33898f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f33899g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RadioGroup f33900i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33901k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected RadioGroup.OnCheckedChangeListener f33902o;

    protected FragmentRecordTypeDialogBinding(Object obj, View view, int i11, Button button, View view2, AppCompatRadioButton appCompatRadioButton, AppCompatRadioButton appCompatRadioButton2, Button button2, TextView textView, TextView textView2, RadioGroup radioGroup) {
        super(obj, view, i11);
        this.f33893a = button;
        this.f33894b = view2;
        this.f33895c = appCompatRadioButton;
        this.f33896d = appCompatRadioButton2;
        this.f33897e = button2;
        this.f33898f = textView;
        this.f33899g = textView2;
        this.f33900i = radioGroup;
    }

    public abstract void d(@Nullable RadioGroup.OnCheckedChangeListener onCheckedChangeListener);

    public abstract void e(@Nullable View.OnClickListener onClickListener);
}
