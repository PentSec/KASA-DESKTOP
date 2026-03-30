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
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySoftApCommonGuideKasaStyleBindingImpl extends ActivitySoftApCommonGuideKasaStyleBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29838q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29839r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29840o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f29841p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29839r = sparseIntArray;
        sparseIntArray.put(R.id.background_animation, 1);
        sparseIntArray.put(R.id.svg_image_view, 2);
        sparseIntArray.put(R.id.img_back, 3);
        sparseIntArray.put(R.id.tv_guide_title, 4);
        sparseIntArray.put(R.id.tv_guide_desc, 5);
        sparseIntArray.put(R.id.view_stub_content, 6);
        sparseIntArray.put(R.id.button_primary, 7);
        sparseIntArray.put(R.id.tv_bottom_tip, 8);
    }

    public ActivitySoftApCommonGuideKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f29838q, f29839r));
    }

    @Override // com.tplink.iot.databinding.ActivitySoftApCommonGuideKasaStyleBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29837k = onClickListener;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f29841p = 0L;
        }
        if (this.f29836i.getBinding() != null) {
            ViewDataBinding.executeBindingsOn(this.f29836i.getBinding());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29841p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29841p = 2L;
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

    private ActivitySoftApCommonGuideKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (KasaLottieAnimationView) objArr[1], (TextViewPlus) objArr[7], (ImageView) objArr[3], (AppSVGImageView) objArr[2], (TextViewPlus) objArr[8], (TextViewPlus) objArr[5], (TextViewPlus) objArr[4], new ViewStubProxy((ViewStub) objArr[6]));
        this.f29841p = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29840o = constraintLayout;
        constraintLayout.setTag(null);
        this.f29836i.setContainingBinding(this);
        setRootTag(view);
        invalidateAll();
    }
}
