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
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraCompleteViewModel;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraOnBoardingViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2CompleteBindingImpl extends FragmentCameraV2CompleteBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31924v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31925w;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f31926p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f31927q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f31928r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f31929s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31925w = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 3);
        sparseIntArray.put(R.id.ll_content, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.tv_tip2, 6);
        sparseIntArray.put(R.id.image_device, 7);
    }

    public FragmentCameraV2CompleteBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f31924v, f31925w));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f31923o;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f31923o;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f31922k = cameraOnBoardingViewModel;
    }

    public void e(@Nullable f fVar) {
        this.f31923o = fVar;
        synchronized (this) {
            this.f31929s |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f31929s;
            this.f31929s = 0L;
        }
        if ((j11 & 8) != 0) {
            this.f31914a.setOnClickListener(this.f31927q);
            this.f31915b.setOnClickListener(this.f31928r);
        }
    }

    public void f(@Nullable CameraCompleteViewModel cameraCompleteViewModel) {
        this.f31921i = cameraCompleteViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31929s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31929s = 8L;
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
            f((CameraCompleteViewModel) obj);
        }
        return true;
    }

    private FragmentCameraV2CompleteBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[1], (TextView) objArr[2], (ImageView) objArr[7], (LinearLayout) objArr[4], (Toolbar) objArr[3], (TextView) objArr[6], (TextView) objArr[5]);
        this.f31929s = -1L;
        this.f31914a.setTag(null);
        this.f31915b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f31926p = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f31927q = new a(this, 1);
        this.f31928r = new a(this, 2);
        invalidateAll();
    }
}
