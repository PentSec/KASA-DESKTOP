package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaOnboardingQsFirmwareSuccessBindingImpl extends ActivityKasaOnboardingQsFirmwareSuccessBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27546o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27547p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f27548i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f27549k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27547p = sparseIntArray;
        sparseIntArray.put(R.id.image_svg_background, 2);
        sparseIntArray.put(R.id.view_animation, 3);
        sparseIntArray.put(R.id.image_svg_foreground, 4);
        sparseIntArray.put(R.id.text_title, 5);
        sparseIntArray.put(R.id.text_subtitle, 6);
    }

    public ActivityKasaOnboardingQsFirmwareSuccessBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f27546o, f27547p));
    }

    @Override // com.tplink.iot.databinding.ActivityKasaOnboardingQsFirmwareSuccessBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f27545g = onClickListener;
        synchronized (this) {
            this.f27549k |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27549k;
            this.f27549k = 0L;
        }
        View.OnClickListener onClickListener = this.f27545g;
        if ((j11 & 3) != 0) {
            this.f27539a.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27549k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27549k = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private ActivityKasaOnboardingQsFirmwareSuccessBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[1], (AppSVGImageView) objArr[2], (AppSVGImageView) objArr[4], (TextViewPlus) objArr[6], (TextViewPlus) objArr[5], (KasaLottieAnimationView) objArr[3]);
        this.f27549k = -1L;
        this.f27539a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f27548i = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
