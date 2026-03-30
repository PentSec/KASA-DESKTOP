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
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutKasaOnboardingQsLocationCustomBindingImpl extends LayoutKasaOnboardingQsLocationCustomBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37386p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37387q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f37388k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f37389o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37387q = sparseIntArray;
        sparseIntArray.put(R.id.text_title, 3);
        sparseIntArray.put(R.id.draw_edit_text, 4);
        sparseIntArray.put(R.id.flow_tag_layout, 5);
        sparseIntArray.put(R.id.button_primary, 6);
        sparseIntArray.put(R.id.progress_indicator, 7);
    }

    public LayoutKasaOnboardingQsLocationCustomBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f37386p, f37387q));
    }

    @Override // com.tplink.iot.databinding.LayoutKasaOnboardingQsLocationCustomBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f37385i = onClickListener;
        synchronized (this) {
            this.f37389o |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f37389o;
            this.f37389o = 0L;
        }
        View.OnClickListener onClickListener = this.f37385i;
        if ((j11 & 3) != 0) {
            this.f37379b.setOnClickListener(onClickListener);
            this.f37382e.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37389o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37389o = 2L;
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

    private LayoutKasaOnboardingQsLocationCustomBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[6], (ButtonWithProgress) objArr[2], (DrawableEditText) objArr[4], (FlowTagLayout) objArr[5], (ImageView) objArr[1], (CircularProgressView) objArr[7], (TextViewPlus) objArr[3]);
        this.f37389o = -1L;
        this.f37379b.setTag(null);
        this.f37382e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f37388k = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
