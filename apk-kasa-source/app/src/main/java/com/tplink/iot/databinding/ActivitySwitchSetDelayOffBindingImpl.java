package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.devices.switches.viewmodel.SwitchSetDelayOffViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivitySwitchSetDelayOffBindingImpl extends ActivitySwitchSetDelayOffBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29989i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29990k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f29991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InverseBindingListener f29992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f29993g;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zB = b.b(ActivitySwitchSetDelayOffBindingImpl.this.f29987c);
            SwitchSetDelayOffViewModel switchSetDelayOffViewModel = ActivitySwitchSetDelayOffBindingImpl.this.f29988d;
            if (switchSetDelayOffViewModel != null) {
                ObservableBoolean isSwitchChecked = switchSetDelayOffViewModel.getIsSwitchChecked();
                if (isSwitchChecked != null) {
                    isSwitchChecked.set(zB);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29990k = sparseIntArray;
        sparseIntArray.put(R.id.rv_delay_time, 3);
    }

    public ActivitySwitchSetDelayOffBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f29989i, f29990k));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29993g |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivitySwitchSetDelayOffBinding
    public void d(@Nullable SwitchSetDelayOffViewModel switchSetDelayOffViewModel) {
        this.f29988d = switchSetDelayOffViewModel;
        synchronized (this) {
            this.f29993g |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f29993g;
            this.f29993g = 0L;
        }
        SwitchSetDelayOffViewModel switchSetDelayOffViewModel = this.f29988d;
        long j12 = 7 & j11;
        boolean z11 = false;
        if (j12 != 0) {
            ObservableBoolean isSwitchChecked = switchSetDelayOffViewModel != null ? switchSetDelayOffViewModel.getIsSwitchChecked() : null;
            updateRegistration(0, isSwitchChecked);
            if (isSwitchChecked != null) {
                z11 = isSwitchChecked.get();
            }
        }
        if (j12 != 0) {
            vv.b.f0(this.f29985a, z11);
            b.j(this.f29987c, z11);
        }
        if ((j11 & 4) != 0) {
            b.c(this.f29987c, this.f29992f);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29993g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29993g = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((SwitchSetDelayOffViewModel) obj);
        return true;
    }

    private ActivitySwitchSetDelayOffBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (LinearLayout) objArr[2], (RecyclerView) objArr[3], (TPSwitchCompat) objArr[1]);
        this.f29992f = new a();
        this.f29993g = -1L;
        this.f29985a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f29991e = linearLayout;
        linearLayout.setTag(null);
        this.f29987c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
