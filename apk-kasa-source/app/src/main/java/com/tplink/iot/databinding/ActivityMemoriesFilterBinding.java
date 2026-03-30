package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.memories.MemoriesFilterViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityMemoriesFilterBinding extends ViewDataBinding {

    @NonNull
    public final TextView A;

    @NonNull
    public final CheckBox B;

    @NonNull
    public final RelativeLayout H;

    @Bindable
    protected f I;

    @Bindable
    protected MemoriesFilterViewModel L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f28222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CheckBox f28223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CheckBox f28224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f28226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RadioButton f28227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28228g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f28229i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RecyclerView f28230k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f28231o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final CheckBox f28232p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28233q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28234r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final View f28235s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final TextView f28236v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final TextView f28237w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final TextView f28238x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final RadioButton f28239y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28240z;

    protected ActivityMemoriesFilterBinding(Object obj, View view, int i11, Button button, CheckBox checkBox, CheckBox checkBox2, RelativeLayout relativeLayout, TextView textView, RadioButton radioButton, RelativeLayout relativeLayout2, TextView textView2, RecyclerView recyclerView, TextView textView3, CheckBox checkBox3, RelativeLayout relativeLayout3, RelativeLayout relativeLayout4, View view2, TextView textView4, TextView textView5, TextView textView6, RadioButton radioButton2, RelativeLayout relativeLayout5, TextView textView7, CheckBox checkBox4, RelativeLayout relativeLayout6) {
        super(obj, view, i11);
        this.f28222a = button;
        this.f28223b = checkBox;
        this.f28224c = checkBox2;
        this.f28225d = relativeLayout;
        this.f28226e = textView;
        this.f28227f = radioButton;
        this.f28228g = relativeLayout2;
        this.f28229i = textView2;
        this.f28230k = recyclerView;
        this.f28231o = textView3;
        this.f28232p = checkBox3;
        this.f28233q = relativeLayout3;
        this.f28234r = relativeLayout4;
        this.f28235s = view2;
        this.f28236v = textView4;
        this.f28237w = textView5;
        this.f28238x = textView6;
        this.f28239y = radioButton2;
        this.f28240z = relativeLayout5;
        this.A = textView7;
        this.B = checkBox4;
        this.H = relativeLayout6;
    }

    public abstract void d(@Nullable MemoriesFilterViewModel memoriesFilterViewModel);

    public abstract void e(@Nullable f fVar);
}
