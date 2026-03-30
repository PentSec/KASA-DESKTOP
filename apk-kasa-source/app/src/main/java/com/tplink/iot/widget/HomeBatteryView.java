package com.tplink.iot.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.IntRange;
import androidx.core.content.ContextCompat;
import com.google.android.material.timepicker.TimeModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.databinding.ViewHomeBatteryBinding;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: HomeBatteryView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 <2\u00020\u0001:\u0001\u0006B'\b\u0007\u0012\u0006\u00106\u001a\u000205\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107\u0012\b\b\u0002\u00109\u001a\u00020\u0004¢\u0006\u0004\b:\u0010;J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0016\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010!R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010!R\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b)\u0010!R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010!R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b-\u0010!R\u0014\u00100\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b/\u0010!R\u0014\u00102\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b1\u0010!R\u0014\u00104\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b3\u0010!¨\u0006="}, d2 = {"Lcom/tplink/iot/widget/HomeBatteryView;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "b", "", FirebaseAnalytics.Param.LEVEL, "a", DefaultStatesBean.KEY_STATE, "setStateAndLevel", "setState", "setLevel", "", "shown", "setShowText", "Lcom/tplink/iot/databinding/ViewHomeBatteryBinding;", "Lcom/tplink/iot/databinding/ViewHomeBatteryBinding;", "mBinding", "Landroid/widget/ImageView;", "Landroid/widget/ImageView;", "mClipImageView", "c", "mChargeImageView", "d", "Landroid/widget/FrameLayout;", "mContainer", "Landroid/widget/TextView;", "e", "Landroid/widget/TextView;", "mPercentTextView", "f", "Z", "mShowText", "g", "I", "mCurrentState", "i", "mCurrentLevel", "k", "mNormalColor", "o", "mNormalProgressColor", "p", "mLowPowerColor", "q", "mLowPowerProgressColor", "r", "mPowerSaveModeColor", "s", "mPowerSaveModeProgressColor", "v", "mChargingColor", "w", "mChargingProgressColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "y", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HomeBatteryView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ViewHomeBatteryBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ImageView mClipImageView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ImageView mChargeImageView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final FrameLayout mContainer;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TextView mPercentTextView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mShowText;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mCurrentState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @IntRange(from = 0, to = 100)
    private int mCurrentLevel;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final int mNormalColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final int mNormalProgressColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int mLowPowerColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int mLowPowerProgressColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int mPowerSaveModeColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final int mPowerSaveModeProgressColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final int mChargingColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final int mChargingProgressColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f62608x;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeBatteryView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final int a(int level) {
        if (level < 0) {
            return 0;
        }
        if (level > 100) {
            return 100;
        }
        return level;
    }

    private final void b() {
        switch (this.mCurrentState) {
            case 1:
                FrameLayout frameLayout = this.mContainer;
                frameLayout.setBackground(ContextCompat.getDrawable(frameLayout.getContext(), 2131234137));
                frameLayout.setBackgroundTintList(ColorStateList.valueOf(this.mNormalColor));
                this.mChargeImageView.setVisibility(8);
                TextView textView = this.mPercentTextView;
                p pVar = p.f81172a;
                String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(this.mCurrentLevel)}, 1));
                kotlin.jvm.internal.j.g(str, "format(format, *args)");
                textView.setText(str);
                textView.setTextColor(this.mNormalColor);
                textView.setVisibility(this.mShowText ? 0 : 8);
                this.mClipImageView.setVisibility(0);
                Drawable drawable = this.mClipImageView.getDrawable();
                kotlin.jvm.internal.j.f(drawable, "null cannot be cast to non-null type android.graphics.drawable.ClipDrawable");
                ClipDrawable clipDrawable = (ClipDrawable) drawable;
                clipDrawable.setLevel(this.mCurrentLevel * 100);
                clipDrawable.setTint(this.mNormalProgressColor);
                break;
            case 2:
                FrameLayout frameLayout2 = this.mContainer;
                frameLayout2.setBackground(ContextCompat.getDrawable(frameLayout2.getContext(), 2131234137));
                frameLayout2.setBackgroundTintList(ColorStateList.valueOf(this.mLowPowerColor));
                this.mChargeImageView.setVisibility(8);
                TextView textView2 = this.mPercentTextView;
                p pVar2 = p.f81172a;
                String str2 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(this.mCurrentLevel)}, 1));
                kotlin.jvm.internal.j.g(str2, "format(format, *args)");
                textView2.setText(str2);
                textView2.setTextColor(this.mLowPowerColor);
                textView2.setVisibility(this.mShowText ? 0 : 8);
                this.mClipImageView.setVisibility(0);
                Drawable drawable2 = this.mClipImageView.getDrawable();
                kotlin.jvm.internal.j.f(drawable2, "null cannot be cast to non-null type android.graphics.drawable.ClipDrawable");
                ClipDrawable clipDrawable2 = (ClipDrawable) drawable2;
                clipDrawable2.setLevel(this.mCurrentLevel * 100);
                clipDrawable2.setTint(this.mLowPowerProgressColor);
                break;
            case 3:
                FrameLayout frameLayout3 = this.mContainer;
                frameLayout3.setBackground(ContextCompat.getDrawable(frameLayout3.getContext(), 2131234137));
                frameLayout3.setBackgroundTintList(ColorStateList.valueOf(this.mPowerSaveModeColor));
                this.mChargeImageView.setVisibility(8);
                TextView textView3 = this.mPercentTextView;
                p pVar3 = p.f81172a;
                String str3 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(this.mCurrentLevel)}, 1));
                kotlin.jvm.internal.j.g(str3, "format(format, *args)");
                textView3.setText(str3);
                textView3.setTextColor(this.mPowerSaveModeColor);
                textView3.setVisibility(this.mShowText ? 0 : 8);
                this.mClipImageView.setVisibility(0);
                Drawable drawable3 = this.mClipImageView.getDrawable();
                kotlin.jvm.internal.j.f(drawable3, "null cannot be cast to non-null type android.graphics.drawable.ClipDrawable");
                ClipDrawable clipDrawable3 = (ClipDrawable) drawable3;
                clipDrawable3.setLevel(this.mCurrentLevel * 100);
                clipDrawable3.setTint(this.mPowerSaveModeProgressColor);
                break;
            case 4:
                FrameLayout frameLayout4 = this.mContainer;
                frameLayout4.setBackground(ContextCompat.getDrawable(frameLayout4.getContext(), 2131233130));
                frameLayout4.setBackgroundTintList(null);
                this.mChargeImageView.setVisibility(8);
                this.mClipImageView.setVisibility(8);
                this.mPercentTextView.setVisibility(8);
                break;
            case 5:
                FrameLayout frameLayout5 = this.mContainer;
                frameLayout5.setBackground(ContextCompat.getDrawable(frameLayout5.getContext(), 2131234137));
                frameLayout5.setBackgroundTintList(ColorStateList.valueOf(this.mChargingColor));
                this.mChargeImageView.setVisibility(0);
                this.mPercentTextView.setVisibility(8);
                this.mClipImageView.setVisibility(0);
                Drawable drawable4 = this.mClipImageView.getDrawable();
                kotlin.jvm.internal.j.f(drawable4, "null cannot be cast to non-null type android.graphics.drawable.ClipDrawable");
                ClipDrawable clipDrawable4 = (ClipDrawable) drawable4;
                clipDrawable4.setLevel(this.mCurrentLevel * 100);
                clipDrawable4.setTint(this.mChargingProgressColor);
                break;
            case 6:
                FrameLayout frameLayout6 = this.mContainer;
                frameLayout6.setBackground(ContextCompat.getDrawable(frameLayout6.getContext(), 2131234137));
                frameLayout6.setBackgroundTintList(ColorStateList.valueOf(this.mChargingColor));
                this.mChargeImageView.setVisibility(0);
                this.mPercentTextView.setVisibility(8);
                this.mClipImageView.setVisibility(0);
                Drawable drawable5 = this.mClipImageView.getDrawable();
                kotlin.jvm.internal.j.f(drawable5, "null cannot be cast to non-null type android.graphics.drawable.ClipDrawable");
                ClipDrawable clipDrawable5 = (ClipDrawable) drawable5;
                clipDrawable5.setLevel(10000);
                clipDrawable5.setTint(this.mChargingProgressColor);
                break;
        }
    }

    public final void setLevel(int i11) {
        this.mCurrentLevel = a(i11);
        b();
    }

    public final void setShowText(boolean z11) {
        this.mShowText = z11;
    }

    public final void setState(int i11) {
        this.mCurrentState = i11;
        b();
    }

    public final void setStateAndLevel(int i11, int i12) {
        this.mCurrentState = i11;
        this.mCurrentLevel = a(i12);
        b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HomeBatteryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeBatteryView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f62608x = new LinkedHashMap();
        ViewHomeBatteryBinding viewHomeBatteryBindingD = ViewHomeBatteryBinding.d(LayoutInflater.from(context), this, true);
        kotlin.jvm.internal.j.g(viewHomeBatteryBindingD, "inflate(LayoutInflater.from(context), this, true)");
        this.mBinding = viewHomeBatteryBindingD;
        ImageView imageView = viewHomeBatteryBindingD.f38708c;
        kotlin.jvm.internal.j.g(imageView, "mBinding.ivClip");
        this.mClipImageView = imageView;
        ImageView imageView2 = viewHomeBatteryBindingD.f38707b;
        kotlin.jvm.internal.j.g(imageView2, "mBinding.ivCharge");
        this.mChargeImageView = imageView2;
        FrameLayout frameLayout = viewHomeBatteryBindingD.f38706a;
        kotlin.jvm.internal.j.g(frameLayout, "mBinding.flContainer");
        this.mContainer = frameLayout;
        TextView textView = viewHomeBatteryBindingD.f38709d;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvPercent");
        this.mPercentTextView = textView;
        this.mShowText = true;
        this.mCurrentState = 1;
        this.mCurrentLevel = 50;
        this.mNormalColor = -14955521;
        this.mNormalProgressColor = 857459711;
        this.mLowPowerColor = -54956;
        this.mLowPowerProgressColor = 872360276;
        this.mPowerSaveModeColor = -22528;
        this.mPowerSaveModeProgressColor = 872392704;
        this.mChargingColor = -15736697;
        this.mChargingProgressColor = -15736697;
        b();
    }

    public /* synthetic */ HomeBatteryView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
