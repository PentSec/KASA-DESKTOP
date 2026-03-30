package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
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
public class FragmentKasaSubgQsFirmwareDoneBindingImpl extends FragmentKasaSubgQsFirmwareDoneBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33182r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33183s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33184p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f33185q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33183s = sparseIntArray;
        sparseIntArray.put(R.id.image_svg_background, 3);
        sparseIntArray.put(R.id.view_animation, 4);
        sparseIntArray.put(R.id.image_svg_foreground, 5);
        sparseIntArray.put(R.id.text_title, 6);
        sparseIntArray.put(R.id.text_subtitle, 7);
        sparseIntArray.put(R.id.ll_low_battery, 8);
        sparseIntArray.put(R.id.tv_replace_battery_hint, 9);
    }

    public FragmentKasaSubgQsFirmwareDoneBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f33182r, f33183s));
    }

    @Override // com.tplink.iot.databinding.FragmentKasaSubgQsFirmwareDoneBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f33181o = onClickListener;
        synchronized (this) {
            this.f33185q |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33185q;
            this.f33185q = 0L;
        }
        View.OnClickListener onClickListener = this.f33181o;
        if ((j11 & 3) != 0) {
            this.f33172a.setOnClickListener(onClickListener);
            this.f33173b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33185q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33185q = 2L;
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

    private FragmentKasaSubgQsFirmwareDoneBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[2], (TextViewPlus) objArr[1], (AppSVGImageView) objArr[3], (AppSVGImageView) objArr[5], (LinearLayout) objArr[8], (TextViewPlus) objArr[7], (TextViewPlus) objArr[6], (TextViewPlus) objArr[9], (KasaLottieAnimationView) objArr[4]);
        this.f33185q = -1L;
        this.f33172a.setTag(null);
        this.f33173b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33184p = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
