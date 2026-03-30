package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.kasa_android.R;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2InstallGuideItemLayoutBindingImpl extends FragmentCameraV2InstallGuideItemLayoutBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32022k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32023o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f32024i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32023o = sparseIntArray;
        sparseIntArray.put(R.id.install_guide_page_no, 1);
        sparseIntArray.put(R.id.install_guide_page_other, 2);
        sparseIntArray.put(R.id.tv_content, 3);
        sparseIntArray.put(R.id.iv_content, 4);
    }

    public FragmentCameraV2InstallGuideItemLayoutBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f32022k, f32023o));
    }

    public void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f32020f = cameraOnBoardingViewModel;
    }

    public void e(@Nullable f fVar) {
        this.f32021g = fVar;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f32024i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32024i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32024i = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            e((f) obj);
        } else {
            if (150 != i11) {
                return false;
            }
            d((CameraOnBoardingViewModel) obj);
        }
        return true;
    }

    private FragmentCameraV2InstallGuideItemLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[1], (TextView) objArr[2], (ImageView) objArr[4], (LinearLayout) objArr[0], (TextView) objArr[3]);
        this.f32024i = -1L;
        this.f32018d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
