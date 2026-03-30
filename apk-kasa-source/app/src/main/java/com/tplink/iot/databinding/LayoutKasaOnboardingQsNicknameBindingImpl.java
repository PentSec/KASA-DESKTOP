package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.nameedittext.SetNameEditTextPlus;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutKasaOnboardingQsNicknameBindingImpl extends LayoutKasaOnboardingQsNicknameBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37411q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37412r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f37413o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f37414p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37412r = sparseIntArray;
        sparseIntArray.put(R.id.image_nav_back, 2);
        sparseIntArray.put(R.id.text_title, 3);
        sparseIntArray.put(R.id.text_subtitle, 4);
        sparseIntArray.put(R.id.text_input_layout_name, 5);
        sparseIntArray.put(R.id.text_device_name, 6);
        sparseIntArray.put(R.id.button_primary, 7);
        sparseIntArray.put(R.id.progress_indicator, 8);
    }

    public LayoutKasaOnboardingQsNicknameBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f37411q, f37412r));
    }

    @Override // com.tplink.iot.databinding.LayoutKasaOnboardingQsNicknameBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f37410k = onClickListener;
        synchronized (this) {
            this.f37414p |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f37414p;
            this.f37414p = 0L;
        }
        View.OnClickListener onClickListener = this.f37410k;
        if ((j11 & 3) != 0) {
            this.f37403b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37414p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37414p = 2L;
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

    private LayoutKasaOnboardingQsNicknameBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[7], (ButtonWithProgress) objArr[1], (ImageView) objArr[2], (CircularProgressView) objArr[8], (SetNameEditTextPlus) objArr[6], (TextInputLayout) objArr[5], (TextViewPlus) objArr[4], (TextViewPlus) objArr[3]);
        this.f37414p = -1L;
        this.f37403b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f37413o = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
