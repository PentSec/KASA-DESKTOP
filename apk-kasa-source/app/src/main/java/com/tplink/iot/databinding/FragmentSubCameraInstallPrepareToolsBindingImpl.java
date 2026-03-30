package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubCameraInstallPrepareToolsBindingImpl extends FragmentSubCameraInstallPrepareToolsBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35013p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35014q;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35016g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35017i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35018k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f35019o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35014q = sparseIntArray;
        sparseIntArray.put(R.id.iv_picture, 4);
    }

    public FragmentSubCameraInstallPrepareToolsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f35013p, f35014q));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35012e;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f35012e;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 3) {
            return;
        }
        f fVar3 = this.f35012e;
        if (fVar3 != null) {
            fVar3.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35012e = fVar;
        synchronized (this) {
            this.f35019o |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35019o;
            this.f35019o = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f35008a.setOnClickListener(this.f35017i);
            this.f35009b.setOnClickListener(this.f35018k);
            this.f35010c.setOnClickListener(this.f35016g);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35019o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35019o = 2L;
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

    private FragmentSubCameraInstallPrepareToolsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[3], (ImageView) objArr[1], (ImageView) objArr[2], (ImageView) objArr[4]);
        this.f35019o = -1L;
        this.f35008a.setTag(null);
        this.f35009b.setTag(null);
        this.f35010c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35015f = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f35016g = new a(this, 2);
        this.f35017i = new a(this, 3);
        this.f35018k = new a(this, 1);
        invalidateAll();
    }
}
