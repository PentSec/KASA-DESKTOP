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
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutKasaCommonPageWithAnimationTemplateProgressButtonBindingImpl extends LayoutKasaCommonPageWithAnimationTemplateProgressButtonBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37349s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37350v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f37351q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f37352r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37350v = sparseIntArray;
        sparseIntArray.put(R.id.view_animation, 5);
        sparseIntArray.put(R.id.text_title, 6);
        sparseIntArray.put(R.id.text_subtitle, 7);
        sparseIntArray.put(R.id.view_stub_content, 8);
        sparseIntArray.put(R.id.button_primary, 9);
        sparseIntArray.put(R.id.progress_indicator, 10);
    }

    public LayoutKasaCommonPageWithAnimationTemplateProgressButtonBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f37349s, f37350v));
    }

    @Override // com.tplink.iot.databinding.LayoutKasaCommonPageWithAnimationTemplateProgressButtonBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f37348p = onClickListener;
        synchronized (this) {
            this.f37352r |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f37352r;
            this.f37352r = 0L;
        }
        View.OnClickListener onClickListener = this.f37348p;
        if ((j11 & 3) != 0) {
            this.f37338a.setOnClickListener(onClickListener);
            this.f37340c.setOnClickListener(onClickListener);
            this.f37341d.setOnClickListener(onClickListener);
            this.f37342e.setOnClickListener(onClickListener);
        }
        if (this.f37347o.getBinding() != null) {
            ViewDataBinding.executeBindingsOn(this.f37347o.getBinding());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37352r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37352r = 2L;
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

    private LayoutKasaCommonPageWithAnimationTemplateProgressButtonBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[4], (TextViewPlus) objArr[9], (ButtonWithProgress) objArr[3], (ImageView) objArr[2], (ImageView) objArr[1], (CircularProgressView) objArr[10], (TextViewPlus) objArr[7], (TextViewPlus) objArr[6], (KasaLottieAnimationView) objArr[5], new ViewStubProxy((ViewStub) objArr[8]));
        this.f37352r = -1L;
        this.f37338a.setTag(null);
        this.f37340c.setTag(null);
        this.f37341d.setTag(null);
        this.f37342e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f37351q = constraintLayout;
        constraintLayout.setTag(null);
        this.f37347o.setContainingBinding(this);
        setRootTag(view);
        invalidateAll();
    }
}
