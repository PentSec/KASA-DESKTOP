package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.ResetCameraViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2ResetBindingImpl extends FragmentCameraV2ResetBinding implements a.InterfaceC0791a {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32208z = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32209w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32210x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f32211y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 2);
        sparseIntArray.put(R.id.layout_camera_reset, 3);
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.layout_wireless_reset, 5);
        sparseIntArray.put(R.id.tv_reset_title1, 6);
        sparseIntArray.put(R.id.tv_reset_hint0, 7);
        sparseIntArray.put(R.id.tv_reset_hint1, 8);
        sparseIntArray.put(R.id.tv_reset_title2, 9);
        sparseIntArray.put(R.id.tv_reset_hint2, 10);
        sparseIntArray.put(R.id.reset_hint, 11);
        sparseIntArray.put(R.id.check_light_iv, 12);
    }

    public FragmentCameraV2ResetBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f32208z, A));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f32207v;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    public void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f32206s = cameraOnBoardingViewModel;
    }

    public void e(@Nullable f fVar) {
        this.f32207v = fVar;
        synchronized (this) {
            this.f32211y |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32211y;
            this.f32211y = 0L;
        }
        if ((j11 & 8) != 0) {
            this.f32193a.setOnClickListener(this.f32210x);
        }
    }

    public void f(@Nullable ResetCameraViewModel resetCameraViewModel) {
        this.f32205r = resetCameraViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32211y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32211y = 8L;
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
        } else if (150 == i11) {
            d((CameraOnBoardingViewModel) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            f((ResetCameraViewModel) obj);
        }
        return true;
    }

    private FragmentCameraV2ResetBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[1], (ImageView) objArr[12], (LinearLayout) objArr[3], (LinearLayout) objArr[5], (TextView) objArr[11], (Toolbar) objArr[2], (TextView) objArr[7], (TextView) objArr[8], (TextView) objArr[10], (PointTextView) objArr[6], (PointTextView) objArr[9], (TextView) objArr[4]);
        this.f32211y = -1L;
        this.f32193a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32209w = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f32210x = new a(this, 1);
        invalidateAll();
    }
}
