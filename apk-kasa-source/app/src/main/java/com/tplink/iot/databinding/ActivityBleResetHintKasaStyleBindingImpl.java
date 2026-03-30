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
public class ActivityBleResetHintKasaStyleBindingImpl extends ActivityBleResetHintKasaStyleBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26001q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26002r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f26003o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f26004p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26002r = sparseIntArray;
        sparseIntArray.put(R.id.background_animation, 4);
        sparseIntArray.put(R.id.svg_image_view, 5);
        sparseIntArray.put(R.id.tv_guide_title, 6);
        sparseIntArray.put(R.id.tv_guide_desc, 7);
        sparseIntArray.put(R.id.view_stub_content, 8);
    }

    public ActivityBleResetHintKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f26001q, f26002r));
    }

    @Override // com.tplink.iot.databinding.ActivityBleResetHintKasaStyleBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26000k = onClickListener;
        synchronized (this) {
            this.f26004p |= 1;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f26004p;
            this.f26004p = 0L;
        }
        View.OnClickListener onClickListener = this.f26000k;
        if ((j11 & 3) != 0) {
            this.f25993b.setOnClickListener(onClickListener);
            this.f25994c.setOnClickListener(onClickListener);
            this.f25996e.setOnClickListener(onClickListener);
        }
        if (this.f25999i.getBinding() != null) {
            ViewDataBinding.executeBindingsOn(this.f25999i.getBinding());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26004p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26004p = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private ActivityBleResetHintKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (KasaLottieAnimationView) objArr[4], (TextViewPlus) objArr[2], (ImageView) objArr[1], (AppSVGImageView) objArr[5], (TextViewPlus) objArr[3], (TextViewPlus) objArr[7], (TextViewPlus) objArr[6], new ViewStubProxy((ViewStub) objArr[8]));
        this.f26004p = -1L;
        this.f25993b.setTag(null);
        this.f25994c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f26003o = constraintLayout;
        constraintLayout.setTag(null);
        this.f25996e.setTag(null);
        this.f25999i.setContainingBinding(this);
        setRootTag(view);
        invalidateAll();
    }
}
