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
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubCameraChargeBatteryBindingImpl extends FragmentSubCameraChargeBatteryBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34870y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34871z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34872r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34873s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34874v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34875w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f34876x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34871z = sparseIntArray;
        sparseIntArray.put(R.id.tv_hint, 4);
        sparseIntArray.put(R.id.tv_method_1, 5);
        sparseIntArray.put(R.id.iv_image1, 6);
        sparseIntArray.put(R.id.layout_method_2, 7);
        sparseIntArray.put(R.id.tv_method_2, 8);
        sparseIntArray.put(R.id.iv_image2, 9);
        sparseIntArray.put(R.id.ll_bottom, 10);
    }

    public FragmentSubCameraChargeBatteryBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f34870y, f34871z));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f34869q;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f34869q;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 3) {
            return;
        }
        f fVar3 = this.f34869q;
        if (fVar3 != null) {
            fVar3.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f34869q = fVar;
        synchronized (this) {
            this.f34876x |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f34868p = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34876x;
            this.f34876x = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f34858a.setOnClickListener(this.f34874v);
            this.f34859b.setOnClickListener(this.f34875w);
            this.f34864g.setOnClickListener(this.f34873s);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34876x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34876x = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (198 == i11) {
            e((SubGViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            d((f) obj);
        }
        return true;
    }

    private FragmentSubCameraChargeBatteryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[3], (ImageView) objArr[1], (ImageView) objArr[6], (ImageView) objArr[9], (LinearLayout) objArr[7], (LinearLayout) objArr[10], (TextView) objArr[2], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[8]);
        this.f34876x = -1L;
        this.f34858a.setTag(null);
        this.f34859b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34872r = linearLayout;
        linearLayout.setTag(null);
        this.f34864g.setTag(null);
        setRootTag(view);
        this.f34873s = new a(this, 2);
        this.f34874v = new a(this, 3);
        this.f34875w = new a(this, 1);
        invalidateAll();
    }
}
