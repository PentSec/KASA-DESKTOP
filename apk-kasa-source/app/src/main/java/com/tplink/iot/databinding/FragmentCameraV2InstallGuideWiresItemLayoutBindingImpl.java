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
public class FragmentCameraV2InstallGuideWiresItemLayoutBindingImpl extends FragmentCameraV2InstallGuideWiresItemLayoutBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32042g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32043i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f32044f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32043i = sparseIntArray;
        sparseIntArray.put(R.id.tv_content, 1);
        sparseIntArray.put(R.id.iv_content, 2);
    }

    public FragmentCameraV2InstallGuideWiresItemLayoutBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f32042g, f32043i));
    }

    public void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f32040d = cameraOnBoardingViewModel;
    }

    public void e(@Nullable f fVar) {
        this.f32041e = fVar;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f32044f = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32044f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32044f = 4L;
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

    private FragmentCameraV2InstallGuideWiresItemLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[2], (LinearLayout) objArr[0], (TextView) objArr[1]);
        this.f32044f = -1L;
        this.f32038b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
