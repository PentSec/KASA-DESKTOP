package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityGroupKasaTrvNightModeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f26988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RadioButton f26989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RadioButton f26991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f26993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f26994g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f26995i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RadioGroup f26996k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f26997o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f26998p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f26999q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected GroupSettingViewModel f27000r;

    protected ActivityGroupKasaTrvNightModeBinding(Object obj, View view, int i11, View view2, RadioButton radioButton, ConstraintLayout constraintLayout, RadioButton radioButton2, ConstraintLayout constraintLayout2, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, ConstraintLayout constraintLayout3, RadioGroup radioGroup, ImageView imageView, TextViewPlus textViewPlus3) {
        super(obj, view, i11);
        this.f26988a = view2;
        this.f26989b = radioButton;
        this.f26990c = constraintLayout;
        this.f26991d = radioButton2;
        this.f26992e = constraintLayout2;
        this.f26993f = textViewPlus;
        this.f26994g = textViewPlus2;
        this.f26995i = constraintLayout3;
        this.f26996k = radioGroup;
        this.f26997o = imageView;
        this.f26998p = textViewPlus3;
    }
}
