package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentWifiSwitchInstallGuideCommonStubPageBindingImpl extends FragmentWifiSwitchInstallGuideCommonStubPageBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36097o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36098p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final FrameLayout f36099i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f36100k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36098p = sparseIntArray;
        sparseIntArray.put(R.id.svg_image_view, 3);
        sparseIntArray.put(R.id.view_animation, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.view_stub_content, 6);
    }

    public FragmentWifiSwitchInstallGuideCommonStubPageBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f36097o, f36098p));
    }

    @Override // com.tplink.iot.databinding.FragmentWifiSwitchInstallGuideCommonStubPageBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f36096g = onClickListener;
        synchronized (this) {
            this.f36100k |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36100k;
            this.f36100k = 0L;
        }
        View.OnClickListener onClickListener = this.f36096g;
        if ((j11 & 3) != 0) {
            this.f36090a.setOnClickListener(onClickListener);
            this.f36091b.setOnClickListener(onClickListener);
        }
        if (this.f36095f.getBinding() != null) {
            ViewDataBinding.executeBindingsOn(this.f36095f.getBinding());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36100k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36100k = 2L;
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

    private FragmentWifiSwitchInstallGuideCommonStubPageBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (ImageView) objArr[2], (AppSVGImageView) objArr[3], (TextView) objArr[5], (KasaLottieAnimationView) objArr[4], new ViewStubProxy((ViewStub) objArr[6]));
        this.f36100k = -1L;
        this.f36090a.setTag(null);
        this.f36091b.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f36099i = frameLayout;
        frameLayout.setTag(null);
        this.f36095f.setContainingBinding(this);
        setRootTag(view);
        invalidateAll();
    }
}
