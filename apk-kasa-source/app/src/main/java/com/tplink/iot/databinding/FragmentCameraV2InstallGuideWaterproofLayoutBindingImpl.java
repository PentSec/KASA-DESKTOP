package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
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
public class FragmentCameraV2InstallGuideWaterproofLayoutBindingImpl extends FragmentCameraV2InstallGuideWaterproofLayoutBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32034p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32035q;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f32036o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32035q = sparseIntArray;
        sparseIntArray.put(R.id.install_guide_page_waterproof, 1);
        sparseIntArray.put(R.id.camera_install_watch_video, 2);
        sparseIntArray.put(R.id.ll_top, 3);
        sparseIntArray.put(R.id.ll_bottom, 4);
        sparseIntArray.put(R.id.ll_top2, 5);
        sparseIntArray.put(R.id.ll_bottom2, 6);
    }

    public FragmentCameraV2InstallGuideWaterproofLayoutBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f32034p, f32035q));
    }

    public void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f32032i = cameraOnBoardingViewModel;
    }

    public void e(@Nullable f fVar) {
        this.f32033k = fVar;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f32036o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32036o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32036o = 4L;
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

    private FragmentCameraV2InstallGuideWaterproofLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[2], (TextView) objArr[1], (LinearLayout) objArr[4], (LinearLayout) objArr[6], (LinearLayout) objArr[0], (LinearLayout) objArr[3], (LinearLayout) objArr[5]);
        this.f32036o = -1L;
        this.f32029e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
