package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraAutoUpdateHintViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraAutoUpdateHintBindingImpl extends FragmentCameraAutoUpdateHintBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31581q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31582r;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ScrollView f31583i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f31584k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f31585o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f31586p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31582r = sparseIntArray;
        sparseIntArray.put(R.id.ll_info, 3);
        sparseIntArray.put(R.id.item_reboot_time, 4);
    }

    public FragmentCameraAutoUpdateHintBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f31581q, f31582r));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f31580g;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f31580g;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f31579f = cameraOnBoardingViewModel;
    }

    public void e(@Nullable f fVar) {
        this.f31580g = fVar;
        synchronized (this) {
            this.f31586p |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f31586p;
            this.f31586p = 0L;
        }
        if ((j11 & 8) != 0) {
            this.f31574a.setOnClickListener(this.f31584k);
            this.f31575b.setOnClickListener(this.f31585o);
        }
    }

    public void f(@Nullable CameraAutoUpdateHintViewModel cameraAutoUpdateHintViewModel) {
        this.f31578e = cameraAutoUpdateHintViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31586p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31586p = 8L;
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
            f((CameraAutoUpdateHintViewModel) obj);
        }
        return true;
    }

    private FragmentCameraAutoUpdateHintBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[1], (Button) objArr[2], (RelativeLayout) objArr[4], (LinearLayout) objArr[3]);
        this.f31586p = -1L;
        this.f31574a.setTag(null);
        this.f31575b.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f31583i = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        this.f31584k = new a(this, 1);
        this.f31585o = new a(this, 2);
        invalidateAll();
    }
}
