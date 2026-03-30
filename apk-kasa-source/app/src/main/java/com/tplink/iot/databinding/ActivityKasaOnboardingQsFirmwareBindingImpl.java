package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.iot.kasadevicescommon.widget.KasaSquareProgressBarButton;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaOnboardingQsFirmwareBindingImpl extends ActivityKasaOnboardingQsFirmwareBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27524r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27525s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f27526p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f27527q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27525s = sparseIntArray;
        sparseIntArray.put(R.id.image_svg_background, 2);
        sparseIntArray.put(R.id.view_animation, 3);
        sparseIntArray.put(R.id.image_svg_foreground, 4);
        sparseIntArray.put(R.id.text_title, 5);
        sparseIntArray.put(R.id.text_subtitle, 6);
        sparseIntArray.put(R.id.btn_update, 7);
        sparseIntArray.put(R.id.button_primary, 8);
        sparseIntArray.put(R.id.progress_indicator, 9);
    }

    public ActivityKasaOnboardingQsFirmwareBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f27524r, f27525s));
    }

    @Override // com.tplink.iot.databinding.ActivityKasaOnboardingQsFirmwareBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f27523o = onClickListener;
        synchronized (this) {
            this.f27527q |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27527q;
            this.f27527q = 0L;
        }
        View.OnClickListener onClickListener = this.f27523o;
        if ((j11 & 3) != 0) {
            this.f27516c.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27527q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27527q = 2L;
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

    private ActivityKasaOnboardingQsFirmwareBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (KasaSquareProgressBarButton) objArr[7], (TextViewPlus) objArr[8], (ButtonWithProgress) objArr[1], (AppSVGImageView) objArr[2], (AppSVGImageView) objArr[4], (CircularProgressView) objArr[9], (TextViewPlus) objArr[6], (TextViewPlus) objArr[5], (KasaLottieAnimationView) objArr[3]);
        this.f27527q = -1L;
        this.f27516c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f27526p = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
