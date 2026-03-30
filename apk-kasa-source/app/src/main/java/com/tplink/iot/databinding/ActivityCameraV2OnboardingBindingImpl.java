package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityCameraV2OnboardingBindingImpl extends ActivityCameraV2OnboardingBinding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26158e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26159f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f26160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f26161d;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26159f = sparseIntArray;
        sparseIntArray.put(R.id.content, 1);
    }

    public ActivityCameraV2OnboardingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, f26158e, f26159f));
    }

    @Override // com.tplink.iot.databinding.ActivityCameraV2OnboardingBinding
    public void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f26157b = cameraOnBoardingViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f26161d = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26161d != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26161d = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((CameraOnBoardingViewModel) obj);
        return true;
    }

    private ActivityCameraV2OnboardingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[1]);
        this.f26161d = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f26160c = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
