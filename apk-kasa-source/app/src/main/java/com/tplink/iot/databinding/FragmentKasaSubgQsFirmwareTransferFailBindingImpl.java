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
public class FragmentKasaSubgQsFirmwareTransferFailBindingImpl extends FragmentKasaSubgQsFirmwareTransferFailBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33203p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33204q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33205k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f33206o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33204q = sparseIntArray;
        sparseIntArray.put(R.id.image_svg_background, 3);
        sparseIntArray.put(R.id.view_animation, 4);
        sparseIntArray.put(R.id.image_svg_foreground, 5);
        sparseIntArray.put(R.id.text_title, 6);
        sparseIntArray.put(R.id.text_subtitle, 7);
    }

    public FragmentKasaSubgQsFirmwareTransferFailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f33203p, f33204q));
    }

    @Override // com.tplink.iot.databinding.FragmentKasaSubgQsFirmwareTransferFailBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f33202i = onClickListener;
        synchronized (this) {
            this.f33206o |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33206o;
            this.f33206o = 0L;
        }
        View.OnClickListener onClickListener = this.f33202i;
        if ((j11 & 3) != 0) {
            this.f33195a.setOnClickListener(onClickListener);
            this.f33196b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33206o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33206o = 2L;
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

    private FragmentKasaSubgQsFirmwareTransferFailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[2], (TextViewPlus) objArr[1], (AppSVGImageView) objArr[3], (AppSVGImageView) objArr[5], (TextViewPlus) objArr[7], (TextViewPlus) objArr[6], (KasaLottieAnimationView) objArr[4]);
        this.f33206o = -1L;
        this.f33195a.setTag(null);
        this.f33196b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33205k = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
