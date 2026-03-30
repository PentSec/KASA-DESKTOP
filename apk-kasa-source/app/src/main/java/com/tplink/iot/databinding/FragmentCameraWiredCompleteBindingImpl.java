package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraWiredCompleteViewModel;
import com.tplink.iot.widget.button.TPAutoTextSizeRefreshableButton;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraWiredCompleteBindingImpl extends FragmentCameraWiredCompleteBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32359x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32360y;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f32361q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32362r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32363s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32364v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f32365w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32360y = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 4);
        sparseIntArray.put(R.id.layout_bulb_install, 5);
        sparseIntArray.put(R.id.title, 6);
        sparseIntArray.put(R.id.hint, 7);
        sparseIntArray.put(R.id.connect_router_iv, 8);
    }

    public FragmentCameraWiredCompleteBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f32359x, f32360y));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f32358p;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f32358p;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 3) {
            return;
        }
        f fVar3 = this.f32358p;
        if (fVar3 != null) {
            fVar3.onClick(view);
        }
    }

    public void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f32357o = cameraOnBoardingViewModel;
    }

    public void e(@Nullable f fVar) {
        this.f32358p = fVar;
        synchronized (this) {
            this.f32365w |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32365w;
            this.f32365w = 0L;
        }
        if ((j11 & 8) != 0) {
            this.f32348a.setOnClickListener(this.f32362r);
            this.f32349b.setOnClickListener(this.f32364v);
            this.f32350c.setOnClickListener(this.f32363s);
        }
    }

    public void f(@Nullable CameraWiredCompleteViewModel cameraWiredCompleteViewModel) {
        this.f32356k = cameraWiredCompleteViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32365w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32365w = 8L;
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
            f((CameraWiredCompleteViewModel) obj);
        }
        return true;
    }

    private FragmentCameraWiredCompleteBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (TPAutoTextSizeRefreshableButton) objArr[1], (Button) objArr[3], (ImageView) objArr[8], (TextView) objArr[7], (RelativeLayout) objArr[5], (TextView) objArr[6], (Toolbar) objArr[4]);
        this.f32365w = -1L;
        this.f32348a.setTag(null);
        this.f32349b.setTag(null);
        this.f32350c.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f32361q = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        this.f32362r = new a(this, 2);
        this.f32363s = new a(this, 3);
        this.f32364v = new a(this, 1);
        invalidateAll();
    }
}
