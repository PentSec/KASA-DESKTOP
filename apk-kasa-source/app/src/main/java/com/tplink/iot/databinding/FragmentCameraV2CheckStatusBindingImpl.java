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
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CheckStatusViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2CheckStatusBindingImpl extends FragmentCameraV2CheckStatusBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31908w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31909x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f31910q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f31911r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f31912s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f31913v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31909x = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 3);
        sparseIntArray.put(R.id.layout_bulb_install, 4);
        sparseIntArray.put(R.id.title, 5);
        sparseIntArray.put(R.id.hint, 6);
        sparseIntArray.put(R.id.tv_hint_tip, 7);
        sparseIntArray.put(R.id.check_light_iv, 8);
    }

    public FragmentCameraV2CheckStatusBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f31908w, f31909x));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f31907p;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f31907p;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f31906o = cameraOnBoardingViewModel;
    }

    public void e(@Nullable f fVar) {
        this.f31907p = fVar;
        synchronized (this) {
            this.f31913v |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f31913v;
            this.f31913v = 0L;
        }
        if ((j11 & 8) != 0) {
            this.f31900d.setOnClickListener(this.f31911r);
            this.f31903g.setOnClickListener(this.f31912s);
        }
    }

    public void f(@Nullable CheckStatusViewModel checkStatusViewModel) {
        this.f31905k = checkStatusViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31913v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31913v = 8L;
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
            f((CheckStatusViewModel) obj);
        }
        return true;
    }

    private FragmentCameraV2CheckStatusBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[8], (TextView) objArr[6], (RelativeLayout) objArr[4], (TPRefreshableButton2) objArr[1], (TextView) objArr[5], (Toolbar) objArr[3], (TextView) objArr[2], (TextView) objArr[7]);
        this.f31913v = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f31910q = relativeLayout;
        relativeLayout.setTag(null);
        this.f31900d.setTag(null);
        this.f31903g.setTag(null);
        setRootTag(view);
        this.f31911r = new a(this, 1);
        this.f31912s = new a(this, 2);
        invalidateAll();
    }
}
