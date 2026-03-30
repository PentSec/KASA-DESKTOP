package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.widget.ItemSmartSettingLayout;
import com.tplink.iot.widget.viewgroup.InnerTimeHMSPicker;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSmartActionDetailCardUiBinding extends ViewDataBinding {

    @NonNull
    public final Toolbar A;

    @NonNull
    public final TextView B;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final TextView L;

    @NonNull
    public final TextView M;

    @NonNull
    public final TextView P;

    @NonNull
    public final TextView Q;

    @NonNull
    public final TextView W;

    @NonNull
    public final TextView X;

    @NonNull
    public final TextView Y;

    @NonNull
    public final TextView Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatSpinner f34748b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    public final View f34749b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f34750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CardView f34751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34753f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f34754g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final View f34755i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @Bindable
    protected ActionSetupViewModel f34756i1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f34757k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f34758o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f34759p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    public final TextView f34760p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ImageView f34761q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f34762r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f34763s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34764v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final ItemSmartSettingLayout f34765w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final ItemSmartSettingLayout f34766x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f34767y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final InnerTimeHMSPicker f34768z;

    protected FragmentSmartActionDetailCardUiBinding(Object obj, View view, int i11, Button button, AppCompatSpinner appCompatSpinner, TextView textView, CardView cardView, RecyclerView recyclerView, RecyclerView recyclerView2, View view2, View view3, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, LinearLayout linearLayout, ItemSmartSettingLayout itemSmartSettingLayout, ItemSmartSettingLayout itemSmartSettingLayout2, SwitchCompat switchCompat, InnerTimeHMSPicker innerTimeHMSPicker, Toolbar toolbar, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, View view4) {
        super(obj, view, i11);
        this.f34747a = button;
        this.f34748b = appCompatSpinner;
        this.f34750c = textView;
        this.f34751d = cardView;
        this.f34752e = recyclerView;
        this.f34753f = recyclerView2;
        this.f34754g = view2;
        this.f34755i = view3;
        this.f34757k = imageView;
        this.f34758o = imageView2;
        this.f34759p = imageView3;
        this.f34761q = imageView4;
        this.f34762r = constraintLayout;
        this.f34763s = constraintLayout2;
        this.f34764v = linearLayout;
        this.f34765w = itemSmartSettingLayout;
        this.f34766x = itemSmartSettingLayout2;
        this.f34767y = switchCompat;
        this.f34768z = innerTimeHMSPicker;
        this.A = toolbar;
        this.B = textView2;
        this.H = textView3;
        this.I = textView4;
        this.L = textView5;
        this.M = textView6;
        this.P = textView7;
        this.Q = textView8;
        this.W = textView9;
        this.X = textView10;
        this.Y = textView11;
        this.Z = textView12;
        this.f34760p0 = textView13;
        this.f34749b1 = view4;
    }

    public abstract void d(@Nullable ActionSetupViewModel actionSetupViewModel);
}
