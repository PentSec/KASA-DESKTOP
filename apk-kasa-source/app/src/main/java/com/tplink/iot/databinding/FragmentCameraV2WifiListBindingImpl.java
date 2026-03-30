package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraWifiListViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameranetwork.model.Wifi;
import vv.b;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2WifiListBindingImpl extends FragmentCameraV2WifiListBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts I = null;

    @Nullable
    private static final SparseIntArray L;

    @Nullable
    private final View.OnClickListener A;

    @Nullable
    private final View.OnClickListener B;
    private long H;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f32342s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f32343v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f32344w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32345x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32346y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32347z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 9);
        sparseIntArray.put(R.id.tv_title, 10);
        sparseIntArray.put(R.id.tv_tip, 11);
        sparseIntArray.put(R.id.ll_content, 12);
    }

    public FragmentCameraV2WifiListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, I, L));
    }

    private boolean d(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 1;
        }
        return true;
    }

    private boolean e(ObservableList<Wifi> observableList, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 2;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f32341r;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f32341r;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f32341r;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 4) {
            f fVar4 = this.f32341r;
            if (fVar4 != null) {
                fVar4.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 5) {
            return;
        }
        f fVar5 = this.f32341r;
        if (fVar5 != null) {
            fVar5.onClick(view);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int i11;
        boolean z11;
        ObservableList observableList;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.H;
            this.H = 0L;
        }
        CameraOnBoardingViewModel cameraOnBoardingViewModel = this.f32340q;
        ObservableList observableList2 = null;
        ObservableBoolean observableBoolean = null;
        if ((j11 & 43) != 0) {
            if (cameraOnBoardingViewModel != null) {
                observableBoolean = cameraOnBoardingViewModel.f58979r;
                observableList = cameraOnBoardingViewModel.f58969o;
            } else {
                observableList = null;
            }
            updateRegistration(0, observableBoolean);
            updateRegistration(1, observableList);
            boolean z12 = observableBoolean != null ? observableBoolean.get() : false;
            long j14 = j11 & 42;
            if (j14 != 0) {
                boolean z13 = (observableList != null ? observableList.size() : 0) == 0;
                if (j14 != 0) {
                    if (z13) {
                        j12 = j11 | 128;
                        j13 = 512;
                    } else {
                        j12 = j11 | 64;
                        j13 = 256;
                    }
                    j11 = j12 | j13;
                }
                int i12 = z13 ? 8 : 0;
                i = z13 ? 0 : 8;
                z11 = z12;
                observableList2 = observableList;
                i11 = i;
                i = i12;
            } else {
                z11 = z12;
                observableList2 = observableList;
                i11 = 0;
            }
        } else {
            i11 = 0;
            z11 = false;
        }
        if ((32 & j11) != 0) {
            this.f32329a.setOnClickListener(this.A);
            this.f32330b.setOnClickListener(this.f32346y);
            this.f32334f.setOnClickListener(this.B);
            this.f32335g.setOnClickListener(this.f32345x);
            this.f32336i.setOnClickListener(this.f32347z);
        }
        if ((42 & j11) != 0) {
            this.f32343v.setVisibility(i);
            this.f32344w.setVisibility(i11);
        }
        if ((j11 & 43) != 0) {
            b.w(this.f32332d, observableList2, z11);
        }
    }

    public void f(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f32340q = cameraOnBoardingViewModel;
        synchronized (this) {
            this.H |= 8;
        }
        notifyPropertyChanged(BR.onBoardingViewModel);
        super.requestRebind();
    }

    public void h(@Nullable f fVar) {
        this.f32341r = fVar;
        synchronized (this) {
            this.H |= 4;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.H != 0;
        }
    }

    public void i(@Nullable CameraWifiListViewModel cameraWifiListViewModel) {
        this.f32339p = cameraWifiListViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.H = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return d((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return e((ObservableList) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            h((f) obj);
        } else if (150 == i11) {
            f((CameraOnBoardingViewModel) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            i((CameraWifiListViewModel) obj);
        }
        return true;
    }

    private FragmentCameraV2WifiListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (Button) objArr[6], (Button) objArr[7], (LinearLayout) objArr[12], (RecyclerView) objArr[4], (Toolbar) objArr[9], (TextView) objArr[8], (TextView) objArr[3], (TextView) objArr[1], (TextView) objArr[11], (TextView) objArr[10]);
        this.H = -1L;
        this.f32329a.setTag(null);
        this.f32330b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f32342s = relativeLayout;
        relativeLayout.setTag(null);
        RelativeLayout relativeLayout2 = (RelativeLayout) objArr[2];
        this.f32343v = relativeLayout2;
        relativeLayout2.setTag(null);
        RelativeLayout relativeLayout3 = (RelativeLayout) objArr[5];
        this.f32344w = relativeLayout3;
        relativeLayout3.setTag(null);
        this.f32332d.setTag(null);
        this.f32334f.setTag(null);
        this.f32335g.setTag(null);
        this.f32336i.setTag(null);
        setRootTag(view);
        this.f32345x = new a(this, 2);
        this.f32346y = new a(this, 4);
        this.f32347z = new a(this, 1);
        this.A = new a(this, 3);
        this.B = new a(this, 5);
        invalidateAll();
    }
}
