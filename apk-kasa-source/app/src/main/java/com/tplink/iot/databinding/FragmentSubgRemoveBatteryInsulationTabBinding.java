package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentSubgRemoveBatteryInsulationTabBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f35518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f35519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final VariousImageViewLayout f35520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f35521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f35523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f35524g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f35525i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f35526k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected SubGViewModel f35527o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Bindable
    protected f f35528p;

    protected FragmentSubgRemoveBatteryInsulationTabBinding(Object obj, View view, int i11, Button button, ImageView imageView, VariousImageViewLayout variousImageViewLayout, RelativeLayout relativeLayout, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f35518a = button;
        this.f35519b = imageView;
        this.f35520c = variousImageViewLayout;
        this.f35521d = relativeLayout;
        this.f35522e = linearLayout;
        this.f35523f = textView;
        this.f35524g = textView2;
        this.f35525i = textView3;
        this.f35526k = textView4;
    }
}
