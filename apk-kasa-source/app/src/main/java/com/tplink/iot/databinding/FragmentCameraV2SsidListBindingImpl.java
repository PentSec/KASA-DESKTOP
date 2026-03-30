package com.tplink.iot.databinding;

import android.net.wifi.ScanResult;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableList;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraSSIDListViewModel;
import com.tplink.kasa_android.R;
import vv.b;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2SsidListBindingImpl extends FragmentCameraV2SsidListBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32286p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32287q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32288i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32289k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f32290o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32287q = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 3);
        sparseIntArray.put(R.id.layout_content, 4);
    }

    public FragmentCameraV2SsidListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f32286p, f32287q));
    }

    private boolean d(ObservableList<ScanResult> observableList, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32290o |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f32285g;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    public void e(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f32284f = cameraOnBoardingViewModel;
        synchronized (this) {
            this.f32290o |= 4;
        }
        notifyPropertyChanged(BR.onBoardingViewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32290o;
            this.f32290o = 0L;
        }
        CameraOnBoardingViewModel cameraOnBoardingViewModel = this.f32284f;
        long j12 = 21 & j11;
        if (j12 != 0) {
            observableList = cameraOnBoardingViewModel != null ? cameraOnBoardingViewModel.f58966k : null;
            updateRegistration(0, observableList);
        }
        if ((j11 & 16) != 0) {
            this.f32279a.setOnClickListener(this.f32289k);
        }
        if (j12 != 0) {
            b.Q(this.f32281c, observableList);
        }
    }

    public void f(@Nullable f fVar) {
        this.f32285g = fVar;
        synchronized (this) {
            this.f32290o |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void h(@Nullable CameraSSIDListViewModel cameraSSIDListViewModel) {
        this.f32283e = cameraSSIDListViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32290o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32290o = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((ObservableList) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 == i11) {
            f((f) obj);
        } else if (150 == i11) {
            e((CameraOnBoardingViewModel) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            h((CameraSSIDListViewModel) obj);
        }
        return true;
    }

    private FragmentCameraV2SsidListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextView) objArr[2], (LinearLayout) objArr[4], (RecyclerView) objArr[1], (Toolbar) objArr[3]);
        this.f32290o = -1L;
        this.f32279a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32288i = linearLayout;
        linearLayout.setTag(null);
        this.f32281c.setTag(null);
        setRootTag(view);
        this.f32289k = new a(this, 1);
        invalidateAll();
    }
}
