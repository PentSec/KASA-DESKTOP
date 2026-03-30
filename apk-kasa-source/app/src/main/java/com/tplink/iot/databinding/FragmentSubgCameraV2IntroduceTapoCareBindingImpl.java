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
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraTapoCareIntroduceViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubgCameraV2IntroduceTapoCareBindingImpl extends FragmentSubgCameraV2IntroduceTapoCareBinding implements a.InterfaceC0791a {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35389z = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35390r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35391s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35392v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35393w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35394x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f35395y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 5);
        sparseIntArray.put(R.id.ll_content, 6);
        sparseIntArray.put(R.id.tv_title, 7);
        sparseIntArray.put(R.id.tv_tips, 8);
        sparseIntArray.put(R.id.image_introduce, 9);
    }

    public FragmentSubgCameraV2IntroduceTapoCareBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f35389z, A));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35388q;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f35388q;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f35388q;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 4) {
            return;
        }
        f fVar4 = this.f35388q;
        if (fVar4 != null) {
            fVar4.onClick(view);
        }
    }

    public void d(@Nullable CameraOnBoardingViewModel cameraOnBoardingViewModel) {
        this.f35387p = cameraOnBoardingViewModel;
    }

    public void e(@Nullable f fVar) {
        this.f35388q = fVar;
        synchronized (this) {
            this.f35395y |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35395y;
            this.f35395y = 0L;
        }
        if ((j11 & 8) != 0) {
            this.f35377a.setOnClickListener(this.f35394x);
            this.f35378b.setOnClickListener(this.f35392v);
            this.f35379c.setOnClickListener(this.f35393w);
            this.f35380d.setOnClickListener(this.f35391s);
        }
    }

    public void f(@Nullable CameraTapoCareIntroduceViewModel cameraTapoCareIntroduceViewModel) {
        this.f35386o = cameraTapoCareIntroduceViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35395y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35395y = 8L;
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
            f((CameraTapoCareIntroduceViewModel) obj);
        }
        return true;
    }

    private FragmentSubgCameraV2IntroduceTapoCareBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (TextView) objArr[4], (TextView) objArr[1], (TextView) objArr[3], (ImageView) objArr[9], (LinearLayout) objArr[6], (Toolbar) objArr[5], (TextView) objArr[8], (TextView) objArr[7]);
        this.f35395y = -1L;
        this.f35377a.setTag(null);
        this.f35378b.setTag(null);
        this.f35379c.setTag(null);
        this.f35380d.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35390r = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f35391s = new a(this, 3);
        this.f35392v = new a(this, 4);
        this.f35393w = new a(this, 1);
        this.f35394x = new a(this, 2);
        invalidateAll();
    }
}
