package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.SelectDeviceViewModel;
import com.tplink.kasa_android.R;
import gp.d;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class ItemCameraSelectDeviceFullScreenBindingImpl extends ItemCameraSelectDeviceFullScreenBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36233q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36234r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36235k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f36236o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f36237p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36234r = sparseIntArray;
        sparseIntArray.put(R.id.bottom_divider, 5);
    }

    public ItemCameraSelectDeviceFullScreenBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f36233q, f36234r));
    }

    private boolean d(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36237p |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        d dVar = this.f36231g;
        Integer num = this.f36232i;
        if (dVar != null) {
            dVar.c(view, ViewDataBinding.safeUnbox(num));
        }
    }

    public void e(@Nullable d dVar) {
        this.f36231g = dVar;
        synchronized (this) {
            this.f36237p |= 8;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00b4 A[PHI: r2
  0x00b4: PHI (r2v2 long) = (r2v1 long), (r2v6 long) binds: [B:43:0x0099, B:53:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ItemCameraSelectDeviceFullScreenBindingImpl.executeBindings():void");
    }

    public void f(@Nullable SelectDeviceViewModel.a aVar) {
        this.f36230f = aVar;
        synchronized (this) {
            this.f36237p |= 2;
        }
        notifyPropertyChanged(63);
        super.requestRebind();
    }

    public void h(@Nullable Integer num) {
        this.f36232i = num;
        synchronized (this) {
            this.f36237p |= 4;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36237p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36237p = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (63 == i11) {
            f((SelectDeviceViewModel.a) obj);
        } else if (161 == i11) {
            h((Integer) obj);
        } else {
            if (23 != i11) {
                return false;
            }
            e((d) obj);
        }
        return true;
    }

    private ItemCameraSelectDeviceFullScreenBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (View) objArr[5], (ImageView) objArr[4], (TextView) objArr[2], (ImageView) objArr[1], (TextView) objArr[3]);
        this.f36237p = -1L;
        this.f36226b.setTag(null);
        this.f36227c.setTag(null);
        this.f36228d.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36235k = constraintLayout;
        constraintLayout.setTag(null);
        this.f36229e.setTag(null);
        setRootTag(view);
        this.f36236o = new a(this, 1);
        invalidateAll();
    }
}
