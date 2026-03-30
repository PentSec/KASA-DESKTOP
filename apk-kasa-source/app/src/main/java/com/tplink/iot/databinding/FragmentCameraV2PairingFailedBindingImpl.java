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
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.PairingFailedViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2PairingFailedBindingImpl extends FragmentCameraV2PairingFailedBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32177v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32178w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32179q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32180r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f32181s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32178w = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 2);
        sparseIntArray.put(R.id.ll_content, 3);
        sparseIntArray.put(R.id.img_ble_state, 4);
        sparseIntArray.put(R.id.point_view1, 5);
        sparseIntArray.put(R.id.point_view2, 6);
        sparseIntArray.put(R.id.point_view3, 7);
        sparseIntArray.put(R.id.tv_contact_us, 8);
    }

    public FragmentCameraV2PairingFailedBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f32177v, f32178w));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f32176p;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    public void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f32175o = cameraOnBoardingViewModel;
    }

    public void e(@Nullable f fVar) {
        this.f32176p = fVar;
        synchronized (this) {
            this.f32181s |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32181s;
            this.f32181s = 0L;
        }
        if ((j11 & 8) != 0) {
            this.f32166a.setOnClickListener(this.f32180r);
        }
    }

    public void f(@Nullable PairingFailedViewModel pairingFailedViewModel) {
        this.f32174k = pairingFailedViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32181s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32181s = 8L;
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
            f((PairingFailedViewModel) obj);
        }
        return true;
    }

    private FragmentCameraV2PairingFailedBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[1], (ImageView) objArr[4], (LinearLayout) objArr[3], (PointTextView) objArr[5], (PointTextView) objArr[6], (PointTextView) objArr[7], (Toolbar) objArr[2], (TextView) objArr[8]);
        this.f32181s = -1L;
        this.f32166a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32179q = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f32180r = new a(this, 1);
        invalidateAll();
    }
}
