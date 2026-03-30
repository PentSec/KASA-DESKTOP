package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaSubgCompleteBindingImpl extends FragmentKasaSubgCompleteBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33097r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33098s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33099p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f33100q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33098s = sparseIntArray;
        sparseIntArray.put(R.id.image_svg_background, 2);
        sparseIntArray.put(R.id.image_svg_foreground, 3);
        sparseIntArray.put(R.id.image_nav_back, 4);
        sparseIntArray.put(R.id.text_title, 5);
        sparseIntArray.put(R.id.text_subtitle, 6);
        sparseIntArray.put(R.id.tv_tip_check, 7);
        sparseIntArray.put(R.id.button_primary, 8);
        sparseIntArray.put(R.id.progress_indicator, 9);
    }

    public FragmentKasaSubgCompleteBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f33097r, f33098s));
    }

    @Override // com.tplink.iot.databinding.FragmentKasaSubgCompleteBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f33096o = onClickListener;
        synchronized (this) {
            this.f33100q |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f33100q;
            this.f33100q = 0L;
        }
        View.OnClickListener onClickListener = this.f33096o;
        if ((j11 & 3) != 0) {
            this.f33088b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33100q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33100q = 2L;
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

    private FragmentKasaSubgCompleteBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[8], (ButtonWithProgress) objArr[1], (ImageView) objArr[4], (AppSVGImageView) objArr[2], (AppSVGImageView) objArr[3], (CircularProgressView) objArr[9], (TextViewPlus) objArr[6], (TextViewPlus) objArr[5], (TextView) objArr[7]);
        this.f33100q = -1L;
        this.f33088b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33099p = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
