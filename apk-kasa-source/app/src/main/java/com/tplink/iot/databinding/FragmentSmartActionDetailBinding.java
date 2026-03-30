package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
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
public abstract class FragmentSmartActionDetailBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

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
    public final View Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f34720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final AppCompatSpinner f34721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f34722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final CardView f34723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RecyclerView f34725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final View f34726g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f34727i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f34728k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final ImageView f34729o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ImageView f34730p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Bindable
    protected ActionSetupViewModel f34731p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f34732q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f34733r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34734s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final ItemSmartSettingLayout f34735v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final ItemSmartSettingLayout f34736w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final SwitchCompat f34737x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final InnerTimeHMSPicker f34738y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final Toolbar f34739z;

    protected FragmentSmartActionDetailBinding(Object obj, View view, int i11, Button button, AppCompatSpinner appCompatSpinner, TextView textView, CardView cardView, RecyclerView recyclerView, RecyclerView recyclerView2, View view2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, LinearLayout linearLayout, ItemSmartSettingLayout itemSmartSettingLayout, ItemSmartSettingLayout itemSmartSettingLayout2, SwitchCompat switchCompat, InnerTimeHMSPicker innerTimeHMSPicker, Toolbar toolbar, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, View view3) {
        super(obj, view, i11);
        this.f34720a = button;
        this.f34721b = appCompatSpinner;
        this.f34722c = textView;
        this.f34723d = cardView;
        this.f34724e = recyclerView;
        this.f34725f = recyclerView2;
        this.f34726g = view2;
        this.f34727i = imageView;
        this.f34728k = imageView2;
        this.f34729o = imageView3;
        this.f34730p = imageView4;
        this.f34732q = constraintLayout;
        this.f34733r = constraintLayout2;
        this.f34734s = linearLayout;
        this.f34735v = itemSmartSettingLayout;
        this.f34736w = itemSmartSettingLayout2;
        this.f34737x = switchCompat;
        this.f34738y = innerTimeHMSPicker;
        this.f34739z = toolbar;
        this.A = textView2;
        this.B = textView3;
        this.H = textView4;
        this.I = textView5;
        this.L = textView6;
        this.M = textView7;
        this.P = textView8;
        this.Q = textView9;
        this.W = textView10;
        this.X = textView11;
        this.Y = textView12;
        this.Z = view3;
    }
}
