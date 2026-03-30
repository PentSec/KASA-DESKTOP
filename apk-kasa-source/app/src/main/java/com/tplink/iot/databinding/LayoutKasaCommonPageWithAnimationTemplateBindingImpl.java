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
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutKasaCommonPageWithAnimationTemplateBindingImpl extends LayoutKasaCommonPageWithAnimationTemplateBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37334q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37335r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f37336o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f37337p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37335r = sparseIntArray;
        sparseIntArray.put(R.id.view_animation, 5);
        sparseIntArray.put(R.id.text_title, 6);
        sparseIntArray.put(R.id.text_subtitle, 7);
        sparseIntArray.put(R.id.view_stub_content, 8);
    }

    public LayoutKasaCommonPageWithAnimationTemplateBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f37334q, f37335r));
    }

    @Override // com.tplink.iot.databinding.LayoutKasaCommonPageWithAnimationTemplateBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f37333k = onClickListener;
        synchronized (this) {
            this.f37337p |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f37337p;
            this.f37337p = 0L;
        }
        View.OnClickListener onClickListener = this.f37333k;
        if ((j11 & 3) != 0) {
            this.f37325a.setOnClickListener(onClickListener);
            this.f37326b.setOnClickListener(onClickListener);
            this.f37327c.setOnClickListener(onClickListener);
            this.f37328d.setOnClickListener(onClickListener);
        }
        if (this.f37332i.getBinding() != null) {
            ViewDataBinding.executeBindingsOn(this.f37332i.getBinding());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37337p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37337p = 2L;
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

    private LayoutKasaCommonPageWithAnimationTemplateBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[4], (TextViewPlus) objArr[3], (ImageView) objArr[2], (ImageView) objArr[1], (TextViewPlus) objArr[7], (TextViewPlus) objArr[6], (KasaLottieAnimationView) objArr[5], new ViewStubProxy((ViewStub) objArr[8]));
        this.f37337p = -1L;
        this.f37325a.setTag(null);
        this.f37326b.setTag(null);
        this.f37327c.setTag(null);
        this.f37328d.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f37336o = constraintLayout;
        constraintLayout.setTag(null);
        this.f37332i.setContainingBinding(this);
        setRootTag(view);
        invalidateAll();
    }
}
