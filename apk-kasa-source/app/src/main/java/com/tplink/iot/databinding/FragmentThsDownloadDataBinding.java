package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.ths.THSCalendarView;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentThsDownloadDataBinding extends ViewDataBinding {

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
    public final NumberPickerView P;

    @Bindable
    protected View.OnClickListener Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f35858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f35859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final View f35860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f35861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final THSCalendarView f35862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final FrameLayout f35863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final FrameLayout f35864g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f35865i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final ImageView f35866k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35867o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35868p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final NestedScrollView f35869q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final NumberPickerView f35870r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f35871s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f35872v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f35873w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final THSCalendarView f35874x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final TextView f35875y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final TextView f35876z;

    protected FragmentThsDownloadDataBinding(Object obj, View view, int i11, Button button, View view2, View view3, DrawableEditText drawableEditText, THSCalendarView tHSCalendarView, FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LinearLayout linearLayout2, NestedScrollView nestedScrollView, NumberPickerView numberPickerView, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, THSCalendarView tHSCalendarView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, NumberPickerView numberPickerView2) {
        super(obj, view, i11);
        this.f35858a = button;
        this.f35859b = view2;
        this.f35860c = view3;
        this.f35861d = drawableEditText;
        this.f35862e = tHSCalendarView;
        this.f35863f = frameLayout;
        this.f35864g = frameLayout2;
        this.f35865i = imageView;
        this.f35866k = imageView2;
        this.f35867o = linearLayout;
        this.f35868p = linearLayout2;
        this.f35869q = nestedScrollView;
        this.f35870r = numberPickerView;
        this.f35871s = relativeLayout;
        this.f35872v = relativeLayout2;
        this.f35873w = relativeLayout3;
        this.f35874x = tHSCalendarView2;
        this.f35875y = textView;
        this.f35876z = textView2;
        this.A = textView3;
        this.B = textView4;
        this.H = textView5;
        this.I = textView6;
        this.L = textView7;
        this.M = textView8;
        this.P = numberPickerView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
