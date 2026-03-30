package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubCameraInstallChargeBatteryBindingImpl extends FragmentSubCameraInstallChargeBatteryBinding implements a.InterfaceC0791a {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34953z = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34954s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34955v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34956w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34957x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f34958y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.tv_hint, 4);
        sparseIntArray.put(R.id.tv_method_1, 5);
        sparseIntArray.put(R.id.iv_image1, 6);
        sparseIntArray.put(R.id.layout_method_2, 7);
        sparseIntArray.put(R.id.tv_method_2, 8);
        sparseIntArray.put(R.id.iv_image2, 9);
        sparseIntArray.put(R.id.tv_point_1, 10);
        sparseIntArray.put(R.id.tv_point_2, 11);
        sparseIntArray.put(R.id.ll_bottom, 12);
    }

    public FragmentSubCameraInstallChargeBatteryBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f34953z, A));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f34952r;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f34952r;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 3) {
            return;
        }
        f fVar3 = this.f34952r;
        if (fVar3 != null) {
            fVar3.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f34952r = fVar;
        synchronized (this) {
            this.f34958y |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34958y;
            this.f34958y = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f34940a.setOnClickListener(this.f34957x);
            this.f34941b.setOnClickListener(this.f34956w);
            this.f34946g.setOnClickListener(this.f34955v);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34958y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34958y = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 != i11) {
            return false;
        }
        d((f) obj);
        return true;
    }

    private FragmentSubCameraInstallChargeBatteryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[3], (ImageView) objArr[1], (ImageView) objArr[6], (ImageView) objArr[9], (LinearLayout) objArr[7], (LinearLayout) objArr[12], (TextView) objArr[2], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[8], (PointTextView) objArr[10], (PointTextView) objArr[11]);
        this.f34958y = -1L;
        this.f34940a.setTag(null);
        this.f34941b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34954s = linearLayout;
        linearLayout.setTag(null);
        this.f34946g.setTag(null);
        setRootTag(view);
        this.f34955v = new a(this, 2);
        this.f34956w = new a(this, 1);
        this.f34957x = new a(this, 3);
        invalidateAll();
    }
}
