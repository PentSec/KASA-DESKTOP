package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.BulbPresetsView;
import com.tplink.libbaseui.base.widget.colorbulb.HorizontalVP2LightBulbView;
import com.tplink.libbaseui.base.widget.colorbulb.SimpleTextSwitcher;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentPowerStripChildBulbBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final SimpleTextSwitcher f33842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final HorizontalVP2LightBulbView f33843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final CardView f33844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f33845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f33846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final BulbPresetsView f33847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f33848g;

    protected FragmentPowerStripChildBulbBinding(Object obj, View view, int i11, SimpleTextSwitcher simpleTextSwitcher, HorizontalVP2LightBulbView horizontalVP2LightBulbView, CardView cardView, ImageView imageView, ImageView imageView2, BulbPresetsView bulbPresetsView, TextView textView) {
        super(obj, view, i11);
        this.f33842a = simpleTextSwitcher;
        this.f33843b = horizontalVP2LightBulbView;
        this.f33844c = cardView;
        this.f33845d = imageView;
        this.f33846e = imageView2;
        this.f33847f = bulbPresetsView;
        this.f33848g = textView;
    }
}
