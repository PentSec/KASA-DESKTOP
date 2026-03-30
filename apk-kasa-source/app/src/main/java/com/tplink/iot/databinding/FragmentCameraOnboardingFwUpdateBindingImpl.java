package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.kasa_android.R;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraOnboardingFwUpdateBindingImpl extends FragmentCameraOnboardingFwUpdateBinding {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31793s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31794v;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final FrameLayout f31795p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final FrameLayout f31796q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f31797r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31794v = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 3);
        sparseIntArray.put(R.id.fw_update_title, 4);
        sparseIntArray.put(R.id.fw_update_tips, 5);
        sparseIntArray.put(R.id.device_name, 6);
        sparseIntArray.put(R.id.tv_location, 7);
        sparseIntArray.put(R.id.tv_latest_fw_version, 8);
        sparseIntArray.put(R.id.tv_description, 9);
    }

    public FragmentCameraOnboardingFwUpdateBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f31793s, f31794v));
    }

    private boolean d(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f31797r |= 1;
        }
        return true;
    }

    public void e(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f31791k = cameraOnBoardingViewModel;
        synchronized (this) {
            this.f31797r |= 4;
        }
        notifyPropertyChanged(BR.onBoardingViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int i11;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.f31797r;
            this.f31797r = 0L;
        }
        f fVar = this.f31792o;
        CameraOnBoardingViewModel cameraOnBoardingViewModel = this.f31791k;
        long j14 = j11 & 13;
        int i12 = 0;
        if (j14 != 0) {
            ObservableBoolean observableBoolean = cameraOnBoardingViewModel != null ? cameraOnBoardingViewModel.f58972p0 : null;
            updateRegistration(0, observableBoolean);
            boolean z11 = observableBoolean != null ? observableBoolean.get() : false;
            if (j14 != 0) {
                if (z11) {
                    j12 = j11 | 32;
                    j13 = 128;
                } else {
                    j12 = j11 | 16;
                    j13 = 64;
                }
                j11 = j12 | j13;
            }
            i11 = z11 ? 0 : 8;
            if (z11) {
                i12 = 8;
            }
        } else {
            i11 = 0;
        }
        if ((10 & j11) != 0) {
            this.f31783a.setOnClickListener(fVar);
        }
        if ((j11 & 13) != 0) {
            this.f31783a.setVisibility(i12);
            this.f31796q.setVisibility(i11);
        }
    }

    public void f(@Nullable f fVar) {
        this.f31792o = fVar;
        synchronized (this) {
            this.f31797r |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31797r != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31797r = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            f((f) obj);
        } else {
            if (150 != i11) {
                return false;
            }
            e((CameraOnBoardingViewModel) obj);
        }
        return true;
    }

    private FragmentCameraOnboardingFwUpdateBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (Button) objArr[2], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[4], (Toolbar) objArr[3], (TextView) objArr[9], (TextView) objArr[8], (TextView) objArr[7]);
        this.f31797r = -1L;
        this.f31783a.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f31795p = frameLayout;
        frameLayout.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArr[1];
        this.f31796q = frameLayout2;
        frameLayout2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
