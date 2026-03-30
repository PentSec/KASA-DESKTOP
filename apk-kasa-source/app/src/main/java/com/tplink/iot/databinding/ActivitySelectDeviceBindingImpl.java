package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.play.SelectDeviceViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySelectDeviceBindingImpl extends ActivitySelectDeviceBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29635f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29636g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f29638e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29636g = sparseIntArray;
        sparseIntArray.put(R.id.recycler_view, 2);
    }

    public ActivitySelectDeviceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f29635f, f29636g));
    }

    private boolean e(MutableLiveData<Integer> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29638e |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivitySelectDeviceBinding
    public void d(@Nullable SelectDeviceViewModel selectDeviceViewModel) {
        this.f29634c = selectDeviceViewModel;
        synchronized (this) {
            this.f29638e |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038 A[PHI: r1
  0x0038: PHI (r1v1 boolean) = (r1v0 boolean), (r1v4 boolean) binds: [B:6:0x0011, B:17:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r7 = this;
            monitor-enter(r7)
            long r0 = r7.f29638e     // Catch: java.lang.Throwable -> L4a
            r2 = 0
            r7.f29638e = r2     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4a
            com.tplink.iot.viewmodel.ipcamera.play.SelectDeviceViewModel r4 = r7.f29634c
            r5 = 7
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L38
            if (r4 == 0) goto L1a
            androidx.lifecycle.MutableLiveData r3 = r4.D()
            goto L1b
        L1a:
            r3 = r2
        L1b:
            r7.updateLiveDataRegistration(r1, r3)
            if (r3 == 0) goto L27
            java.lang.Object r3 = r3.getValue()
            java.lang.Integer r3 = (java.lang.Integer) r3
            goto L28
        L27:
            r3 = r2
        L28:
            int r3 = androidx.databinding.ViewDataBinding.safeUnbox(r3)
            r5 = 32
            if (r3 <= r5) goto L31
            r1 = 1
        L31:
            if (r4 == 0) goto L38
            java.lang.String r3 = r4.y(r3)
            goto L39
        L38:
            r3 = r2
        L39:
            if (r0 == 0) goto L49
            android.widget.TextView r0 = r7.f29632a
            androidx.databinding.adapters.TextViewBindingAdapter.setText(r0, r3)
            android.widget.TextView r0 = r7.f29632a
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            vv.b.d(r0, r1, r2)
        L49:
            return
        L4a:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivitySelectDeviceBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29638e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29638e = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((SelectDeviceViewModel) obj);
        return true;
    }

    private ActivitySelectDeviceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextView) objArr[1], (RecyclerView) objArr[2]);
        this.f29638e = -1L;
        this.f29632a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29637d = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
