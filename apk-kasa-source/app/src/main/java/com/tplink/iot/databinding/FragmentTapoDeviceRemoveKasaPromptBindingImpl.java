package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentTapoDeviceRemoveKasaPromptBindingImpl extends FragmentTapoDeviceRemoveKasaPromptBinding {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35715z = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f35716x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f35717y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.text_desc, 3);
        sparseIntArray.put(R.id.image_bullet_one_icon, 4);
        sparseIntArray.put(R.id.text_bullet_one_text, 5);
        sparseIntArray.put(R.id.image_bullet_two_icon, 6);
        sparseIntArray.put(R.id.text_bullet_two_text, 7);
        sparseIntArray.put(R.id.image_bullet_three_icon, 8);
        sparseIntArray.put(R.id.text_bullet_three_text, 9);
        sparseIntArray.put(R.id.image_bullet_four_icon, 10);
        sparseIntArray.put(R.id.text_bullet_four_text, 11);
        sparseIntArray.put(R.id.image_bullet_five_icon, 12);
        sparseIntArray.put(R.id.text_bullet_five_text, 13);
        sparseIntArray.put(R.id.button_primary, 14);
        sparseIntArray.put(R.id.progress_indicator, 15);
    }

    public FragmentTapoDeviceRemoveKasaPromptBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, f35715z, A));
    }

    @Override // com.tplink.iot.databinding.FragmentTapoDeviceRemoveKasaPromptBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f35714w = onClickListener;
        synchronized (this) {
            this.f35717y |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35717y;
            this.f35717y = 0L;
        }
        View.OnClickListener onClickListener = this.f35714w;
        if ((j11 & 3) != 0) {
            this.f35699a.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35717y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35717y = 2L;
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

    private FragmentTapoDeviceRemoveKasaPromptBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ButtonWithProgress) objArr[2], (TextViewPlus) objArr[14], (AppCompatImageView) objArr[12], (AppCompatImageView) objArr[10], (AppCompatImageView) objArr[4], (AppCompatImageView) objArr[8], (AppCompatImageView) objArr[6], (CircularProgressView) objArr[15], (TextViewPlus) objArr[13], (TextViewPlus) objArr[11], (TextViewPlus) objArr[5], (TextViewPlus) objArr[9], (TextViewPlus) objArr[7], (TextViewPlus) objArr[3], (TitleBarView) objArr[1]);
        this.f35717y = -1L;
        this.f35699a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f35716x = constraintLayout;
        constraintLayout.setTag(null);
        this.f35713v.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
