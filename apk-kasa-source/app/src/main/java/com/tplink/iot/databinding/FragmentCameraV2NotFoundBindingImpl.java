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
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2NotFoundBindingImpl extends FragmentCameraV2NotFoundBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32160v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32161w;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32162p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final FrameLayout f32163q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32164r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f32165s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32161w = sparseIntArray;
        sparseIntArray.put(R.id.camera_no_found_tips_content, 3);
        sparseIntArray.put(R.id.camera_wired_no_found_tips_content, 4);
        sparseIntArray.put(R.id.toolbar, 5);
        sparseIntArray.put(R.id.ll_content, 6);
        sparseIntArray.put(R.id.img_ble_state, 7);
        sparseIntArray.put(R.id.tv_bottom_tip, 8);
    }

    public FragmentCameraV2NotFoundBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f32160v, f32161w));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f32158k;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    public void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f32157i = cameraOnBoardingViewModel;
    }

    public void e(@Nullable f fVar) {
        this.f32158k = fVar;
        synchronized (this) {
            this.f32165s |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32165s;
            this.f32165s = 0L;
        }
        if ((j11 & 8) != 0) {
            this.f32150a.setOnClickListener(this.f32164r);
        }
    }

    public void f(@Nullable View view) {
        this.f32159o = view;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32165s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32165s = 8L;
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
            return true;
        }
        if (150 == i11) {
            d((CameraOnBoardingViewModel) obj);
            return true;
        }
        if (1 != i11) {
            return false;
        }
        f((View) obj);
        return true;
    }

    private FragmentCameraV2NotFoundBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (View) objArr[3], (View) objArr[4], (ImageView) objArr[7], (LinearLayout) objArr[6], (Toolbar) objArr[5], (TextView) objArr[8]);
        this.f32165s = -1L;
        this.f32150a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32162p = linearLayout;
        linearLayout.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[1];
        this.f32163q = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        this.f32164r = new a(this, 1);
        invalidateAll();
    }
}
