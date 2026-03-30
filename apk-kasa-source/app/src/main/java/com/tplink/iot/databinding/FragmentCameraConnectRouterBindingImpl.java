package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraConnectRouterViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.widget.button.TPAutoTextSizeRefreshableButton;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraConnectRouterBindingImpl extends FragmentCameraConnectRouterBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31614w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31615x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f31616q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f31617r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f31618s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f31619v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31615x = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 3);
        sparseIntArray.put(R.id.layout_bulb_install, 4);
        sparseIntArray.put(R.id.title, 5);
        sparseIntArray.put(R.id.hint, 6);
        sparseIntArray.put(R.id.same_router_tips, 7);
        sparseIntArray.put(R.id.connect_router_iv, 8);
    }

    public FragmentCameraConnectRouterBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f31614w, f31615x));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f31613p;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f31613p;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f31612o = cameraOnBoardingViewModel;
    }

    public void e(@Nullable f fVar) {
        this.f31613p = fVar;
        synchronized (this) {
            this.f31619v |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f31619v;
            this.f31619v = 0L;
        }
        if ((j11 & 8) != 0) {
            this.f31606d.setOnClickListener(this.f31617r);
            this.f31610i.setOnClickListener(this.f31618s);
        }
    }

    public void f(@Nullable CameraConnectRouterViewModel cameraConnectRouterViewModel) {
        this.f31611k = cameraConnectRouterViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31619v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31619v = 8L;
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
            f((CameraConnectRouterViewModel) obj);
        }
        return true;
    }

    private FragmentCameraConnectRouterBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[8], (TextView) objArr[6], (RelativeLayout) objArr[4], (TPAutoTextSizeRefreshableButton) objArr[1], (TextView) objArr[7], (TextView) objArr[5], (Toolbar) objArr[3], (TextView) objArr[2]);
        this.f31619v = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f31616q = relativeLayout;
        relativeLayout.setTag(null);
        this.f31606d.setTag(null);
        this.f31610i.setTag(null);
        setRootTag(view);
        this.f31617r = new a(this, 1);
        this.f31618s = new a(this, 2);
        invalidateAll();
    }
}
