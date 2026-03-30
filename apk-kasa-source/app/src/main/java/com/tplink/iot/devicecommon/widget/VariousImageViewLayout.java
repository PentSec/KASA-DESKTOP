package com.tplink.iot.devicecommon.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.RawRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.databinding.LayoutVariousImageViewBinding;
import com.tplink.iot.devicecommon.feature.AnimationDrawableImageViewFeature;
import com.tplink.iot.devicecommon.feature.LottieAnimationViewFeature;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import org.libpag.PAGView;
import yf0.l;

/* JADX INFO: compiled from: VariousImageViewLayout.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010!\u001a\u00020 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\b\b\u0002\u0010$\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0007\u001a\u00020\u0006J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0007\u001a\u00020\u0006J\"\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00020\u0011J0\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011H\u0007J0\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011H\u0007R\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001e¨\u0006'"}, d2 = {"Lcom/tplink/iot/devicecommon/widget/VariousImageViewLayout;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "a", "b", "c", "", "resId", "setStaticImageResource", "Landroid/graphics/drawable/Drawable;", "drawable", "setStaticImageDrawable", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "setDynamicImageResource", "setDynamicImageDrawable", "setLottieAnimationView", "Lkotlin/Function1;", "Lcom/airbnb/lottie/LottieAnimationView;", "setup", "Landroidx/fragment/app/Fragment;", "fragment", "", "pagFilePath", "Lorg/libpag/PAGView;", "config", "setPAGView", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/tplink/iot/databinding/LayoutVariousImageViewBinding;", "Lcom/tplink/iot/databinding/LayoutVariousImageViewBinding;", "mBinding", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class VariousImageViewLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutVariousImageViewBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f39286b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VariousImageViewLayout(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void a() {
        ImageView imageView = this.mBinding.f38467a;
        j.g(imageView, "mBinding.imageView");
        imageView.setVisibility(0);
        LottieAnimationView lottieAnimationView = this.mBinding.f38468b;
        j.g(lottieAnimationView, "mBinding.lottieAnimationView");
        lottieAnimationView.setVisibility(8);
        PAGView pAGView = this.mBinding.f38469c;
        j.g(pAGView, "mBinding.pagView");
        pAGView.setVisibility(8);
    }

    private final void b() {
        ImageView imageView = this.mBinding.f38467a;
        j.g(imageView, "mBinding.imageView");
        imageView.setVisibility(8);
        LottieAnimationView lottieAnimationView = this.mBinding.f38468b;
        j.g(lottieAnimationView, "mBinding.lottieAnimationView");
        lottieAnimationView.setVisibility(0);
        PAGView pAGView = this.mBinding.f38469c;
        j.g(pAGView, "mBinding.pagView");
        pAGView.setVisibility(8);
    }

    private final void c() {
        ImageView imageView = this.mBinding.f38467a;
        j.g(imageView, "mBinding.imageView");
        imageView.setVisibility(8);
        LottieAnimationView lottieAnimationView = this.mBinding.f38468b;
        j.g(lottieAnimationView, "mBinding.lottieAnimationView");
        lottieAnimationView.setVisibility(8);
        PAGView pAGView = this.mBinding.f38469c;
        j.g(pAGView, "mBinding.pagView");
        pAGView.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setPAGView$default(VariousImageViewLayout variousImageViewLayout, Fragment fragment, String str, l lVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        variousImageViewLayout.setPAGView(fragment, str, (l<? super PAGView, pf0.j>) lVar);
    }

    public final void setDynamicImageDrawable(LifecycleOwner lifecycleOwner, Drawable drawable) {
        j.h(lifecycleOwner, "lifecycleOwner");
        AnimationDrawableImageViewFeature.Companion companion = AnimationDrawableImageViewFeature.INSTANCE;
        ImageView imageView = this.mBinding.f38467a;
        j.g(imageView, "mBinding.imageView");
        companion.a(lifecycleOwner, imageView).b(drawable);
        a();
    }

    public final void setDynamicImageResource(LifecycleOwner lifecycleOwner, @DrawableRes int i11) {
        j.h(lifecycleOwner, "lifecycleOwner");
        AnimationDrawableImageViewFeature.Companion companion = AnimationDrawableImageViewFeature.INSTANCE;
        ImageView imageView = this.mBinding.f38467a;
        j.g(imageView, "mBinding.imageView");
        companion.a(lifecycleOwner, imageView).c(i11);
        a();
    }

    public final void setLottieAnimationView(LifecycleOwner lifecycleOwner, @RawRes int i11) {
        j.h(lifecycleOwner, "lifecycleOwner");
        LottieAnimationViewFeature.Companion companion = LottieAnimationViewFeature.INSTANCE;
        LottieAnimationView lottieAnimationView = this.mBinding.f38468b;
        j.g(lottieAnimationView, "mBinding.lottieAnimationView");
        companion.a(lifecycleOwner, lottieAnimationView, i11);
        b();
    }

    public final void setPAGView(AppCompatActivity activity, String pagFilePath) {
        j.h(activity, "activity");
        j.h(pagFilePath, "pagFilePath");
        setPAGView$default(this, activity, pagFilePath, (l) null, 4, (Object) null);
    }

    public final void setStaticImageDrawable(Drawable drawable) {
        this.mBinding.f38467a.setImageDrawable(drawable);
        a();
    }

    public final void setStaticImageResource(@DrawableRes int i11) {
        this.mBinding.f38467a.setImageResource(i11);
        a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VariousImageViewLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setPAGView$default(VariousImageViewLayout variousImageViewLayout, AppCompatActivity appCompatActivity, String str, l lVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        variousImageViewLayout.setPAGView(appCompatActivity, str, (l<? super PAGView, pf0.j>) lVar);
    }

    public final void setPAGView(Fragment fragment, String pagFilePath) {
        j.h(fragment, "fragment");
        j.h(pagFilePath, "pagFilePath");
        setPAGView$default(this, fragment, pagFilePath, (l) null, 4, (Object) null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VariousImageViewLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f39286b = new LinkedHashMap();
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.layout_various_image_view, this, true);
        j.g(viewDataBindingInflate, "inflate(LayoutInflater.f…s_image_view, this, true)");
        this.mBinding = (LayoutVariousImageViewBinding) viewDataBindingInflate;
    }

    public final void setLottieAnimationView(LifecycleOwner lifecycleOwner, l<? super LottieAnimationView, pf0.j> setup) {
        j.h(lifecycleOwner, "lifecycleOwner");
        j.h(setup, "setup");
        LottieAnimationViewFeature.Companion companion = LottieAnimationViewFeature.INSTANCE;
        LottieAnimationView lottieAnimationView = this.mBinding.f38468b;
        j.g(lottieAnimationView, "mBinding.lottieAnimationView");
        companion.c(lifecycleOwner, lottieAnimationView, setup);
        b();
    }

    public final void setPAGView(Fragment fragment, String pagFilePath, l<? super PAGView, pf0.j> lVar) {
        j.h(fragment, "fragment");
        j.h(pagFilePath, "pagFilePath");
        if (lVar == null) {
            PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
            PAGView pAGView = this.mBinding.f38469c;
            j.g(pAGView, "mBinding.pagView");
            PAGViewFeature.Companion.d(companion, fragment, pAGView, pagFilePath, null, 8, null);
        } else {
            PAGViewFeature.Companion companion2 = PAGViewFeature.INSTANCE;
            PAGView pAGView2 = this.mBinding.f38469c;
            j.g(pAGView2, "mBinding.pagView");
            companion2.b(fragment, pAGView2, pagFilePath, lVar);
        }
        c();
    }

    public /* synthetic */ VariousImageViewLayout(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    public final void setPAGView(AppCompatActivity activity, String pagFilePath, l<? super PAGView, pf0.j> lVar) {
        j.h(activity, "activity");
        j.h(pagFilePath, "pagFilePath");
        if (lVar == null) {
            PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
            PAGView pAGView = this.mBinding.f38469c;
            j.g(pAGView, "mBinding.pagView");
            PAGViewFeature.Companion.c(companion, activity, pAGView, pagFilePath, null, 8, null);
        } else {
            PAGViewFeature.Companion companion2 = PAGViewFeature.INSTANCE;
            PAGView pAGView2 = this.mBinding.f38469c;
            j.g(pAGView2, "mBinding.pagView");
            companion2.a(activity, pAGView2, pagFilePath, lVar);
        }
        c();
    }
}
