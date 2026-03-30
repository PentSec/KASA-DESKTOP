package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentWifiSwitchInstallGuideCommonKasaStyleBindingImpl extends FragmentWifiSwitchInstallGuideCommonKasaStyleBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36087s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36088v;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f36089r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36088v = sparseIntArray;
        sparseIntArray.put(R.id.svg_image_view, 6);
        sparseIntArray.put(R.id.view_animation, 7);
        sparseIntArray.put(R.id.text_title, 8);
        sparseIntArray.put(R.id.text_subtitle, 9);
        sparseIntArray.put(R.id.view_stub_content, 10);
    }

    public FragmentWifiSwitchInstallGuideCommonKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f36087s, f36088v));
    }

    @Override // com.tplink.iot.databinding.FragmentWifiSwitchInstallGuideCommonKasaStyleBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f36086q = onClickListener;
        synchronized (this) {
            this.f36089r |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36089r;
            this.f36089r = 0L;
        }
        View.OnClickListener onClickListener = this.f36086q;
        if ((j11 & 3) != 0) {
            this.f36075a.setOnClickListener(onClickListener);
            this.f36076b.setOnClickListener(onClickListener);
            this.f36077c.setOnClickListener(onClickListener);
            this.f36079e.setOnClickListener(onClickListener);
            this.f36080f.setOnClickListener(onClickListener);
        }
        if (this.f36085p.getBinding() != null) {
            ViewDataBinding.executeBindingsOn(this.f36085p.getBinding());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36089r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36089r = 2L;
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

    private FragmentWifiSwitchInstallGuideCommonKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[5], (TextViewPlus) objArr[3], (TextViewPlus) objArr[4], (ConstraintLayout) objArr[0], (ImageView) objArr[2], (ImageView) objArr[1], (AppSVGImageView) objArr[6], (TextViewPlus) objArr[9], (TextViewPlus) objArr[8], (KasaLottieAnimationView) objArr[7], new ViewStubProxy((ViewStub) objArr[10]));
        this.f36089r = -1L;
        this.f36075a.setTag(null);
        this.f36076b.setTag(null);
        this.f36077c.setTag(null);
        this.f36078d.setTag(null);
        this.f36079e.setTag(null);
        this.f36080f.setTag(null);
        this.f36085p.setContainingBinding(this);
        setRootTag(view);
        invalidateAll();
    }
}
