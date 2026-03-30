package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaSoftapConnectingProgressBindingImpl extends ActivityKasaSoftapConnectingProgressBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27586o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27587p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final FrameLayout f27588i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f27589k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27587p = sparseIntArray;
        sparseIntArray.put(R.id.image_svg_background, 2);
        sparseIntArray.put(R.id.view_animation, 3);
        sparseIntArray.put(R.id.image_svg_foreground, 4);
        sparseIntArray.put(R.id.text_title, 5);
        sparseIntArray.put(R.id.text_subtitle, 6);
    }

    public ActivityKasaSoftapConnectingProgressBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f27586o, f27587p));
    }

    @Override // com.tplink.iot.databinding.ActivityKasaSoftapConnectingProgressBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f27585g = onClickListener;
        synchronized (this) {
            this.f27589k |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27589k;
            this.f27589k = 0L;
        }
        View.OnClickListener onClickListener = this.f27585g;
        if ((j11 & 3) != 0) {
            this.f27579a.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27589k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27589k = 2L;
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

    private ActivityKasaSoftapConnectingProgressBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (AppSVGImageView) objArr[2], (AppSVGImageView) objArr[4], (TextViewPlus) objArr[6], (TextViewPlus) objArr[5], (KasaLottieAnimationView) objArr[3]);
        this.f27589k = -1L;
        this.f27579a.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f27588i = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
