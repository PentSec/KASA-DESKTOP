package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySoftApCommonGuideBindingImpl extends ActivitySoftApCommonGuideBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29825s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29826v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29827q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f29828r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29826v = sparseIntArray;
        sparseIntArray.put(R.id.background_animation, 3);
        sparseIntArray.put(R.id.tv_guide_title, 4);
        sparseIntArray.put(R.id.tv_guide_desc, 5);
        sparseIntArray.put(R.id.tv_guide_tips, 6);
        sparseIntArray.put(R.id.fl_led_container, 7);
        sparseIntArray.put(R.id.image_check_led, 8);
        sparseIntArray.put(R.id.lottie_animation_view, 9);
        sparseIntArray.put(R.id.tv_bottom_tip, 10);
    }

    public ActivitySoftApCommonGuideBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f29825s, f29826v));
    }

    @Override // com.tplink.iot.databinding.ActivitySoftApCommonGuideBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29824p = onClickListener;
        synchronized (this) {
            this.f29828r |= 1;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f29828r;
            this.f29828r = 0L;
        }
        View.OnClickListener onClickListener = this.f29824p;
        if ((j11 & 3) != 0) {
            this.f29815b.setOnClickListener(onClickListener);
            this.f29818e.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29828r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29828r = 2L;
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

    private ActivitySoftApCommonGuideBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (KasaLottieAnimationView) objArr[3], (TPRefreshableButton2) objArr[2], (FrameLayout) objArr[7], (ImageView) objArr[8], (ImageView) objArr[1], (LottieAnimationView) objArr[9], (TextView) objArr[10], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[4]);
        this.f29828r = -1L;
        this.f29815b.setTag(null);
        this.f29818e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29827q = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
