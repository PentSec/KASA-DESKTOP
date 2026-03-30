package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentWifiSwitchInstallGuideCommonBindingImpl extends FragmentWifiSwitchInstallGuideCommonBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36071s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36072v;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final FrameLayout f36073q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f36074r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36072v = sparseIntArray;
        sparseIntArray.put(R.id.svg_image_view, 5);
        sparseIntArray.put(R.id.view_animation, 6);
        sparseIntArray.put(R.id.tv_title, 7);
        sparseIntArray.put(R.id.tv_description, 8);
        sparseIntArray.put(R.id.iv_picture, 9);
        sparseIntArray.put(R.id.ll_bottom, 10);
    }

    public FragmentWifiSwitchInstallGuideCommonBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f36071s, f36072v));
    }

    @Override // com.tplink.iot.databinding.FragmentWifiSwitchInstallGuideCommonBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f36070p = onClickListener;
        synchronized (this) {
            this.f36074r |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36074r;
            this.f36074r = 0L;
        }
        View.OnClickListener onClickListener = this.f36070p;
        if ((j11 & 3) != 0) {
            this.f36060a.setOnClickListener(onClickListener);
            this.f36061b.setOnClickListener(onClickListener);
            this.f36062c.setOnClickListener(onClickListener);
            this.f36063d.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36074r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36074r = 2L;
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

    private FragmentWifiSwitchInstallGuideCommonBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[3], (Button) objArr[4], (ImageView) objArr[1], (ImageView) objArr[2], (ImageView) objArr[9], (LinearLayout) objArr[10], (AppSVGImageView) objArr[5], (TextView) objArr[8], (TextView) objArr[7], (KasaLottieAnimationView) objArr[6]);
        this.f36074r = -1L;
        this.f36060a.setTag(null);
        this.f36061b.setTag(null);
        this.f36062c.setTag(null);
        this.f36063d.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f36073q = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
