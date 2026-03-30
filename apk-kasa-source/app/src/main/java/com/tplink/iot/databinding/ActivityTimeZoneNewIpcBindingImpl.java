package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.TimezoneViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityTimeZoneNewIpcBindingImpl extends ActivityTimeZoneNewIpcBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30286q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30287r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f30288o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f30289p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30287r = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 5);
        sparseIntArray.put(R.id.location_title, 6);
        sparseIntArray.put(R.id.timezone_list, 7);
    }

    public ActivityTimeZoneNewIpcBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f30286q, f30287r));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30289p |= 1;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30289p |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityTimeZoneNewIpcBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f30285k = onClickListener;
        synchronized (this) {
            this.f30289p |= 4;
        }
        notifyPropertyChanged(11);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityTimeZoneNewIpcBinding
    public void e(@Nullable TimezoneViewModel timezoneViewModel) {
        this.f30284i = timezoneViewModel;
        synchronized (this) {
            this.f30289p |= 8;
        }
        notifyPropertyChanged(BR.viewmodel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        boolean z12;
        synchronized (this) {
            j11 = this.f30289p;
            this.f30289p = 0L;
        }
        View.OnClickListener onClickListener = this.f30285k;
        TimezoneViewModel timezoneViewModel = this.f30284i;
        long j12 = 20 & j11;
        if ((27 & j11) != 0) {
            if ((j11 & 25) != 0) {
                ObservableBoolean observableBoolean = timezoneViewModel != null ? timezoneViewModel.f60330b : null;
                updateRegistration(0, observableBoolean);
                z11 = observableBoolean != null ? observableBoolean.get() : false;
                z12 = !z11;
            } else {
                z11 = false;
                z12 = false;
            }
            if ((j11 & 26) != 0) {
                ObservableBoolean observableBoolean2 = timezoneViewModel != null ? timezoneViewModel.f60329a : null;
                updateRegistration(1, observableBoolean2);
                zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean2 != null ? observableBoolean2.get() : false));
            }
        } else {
            z11 = false;
            z12 = false;
        }
        if ((26 & j11) != 0) {
            b.V(this.f30277a, Boolean.valueOf(zSafeUnbox));
        }
        if ((j11 & 25) != 0) {
            b.f0(this.f30278b, z12);
            b.f0(this.f30279c, z11);
        }
        if (j12 != 0) {
            this.f30281e.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30289p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30289p = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (11 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (223 != i11) {
                return false;
            }
            e((TimezoneViewModel) obj);
        }
        return true;
    }

    private ActivityTimeZoneNewIpcBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (CameraLoadingView) objArr[4], (TextView) objArr[1], (TextView) objArr[2], (TextView) objArr[6], (Button) objArr[3], (RecyclerView) objArr[7], (Toolbar) objArr[5]);
        this.f30289p = -1L;
        this.f30277a.setTag(null);
        this.f30278b.setTag(null);
        this.f30279c.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f30288o = relativeLayout;
        relativeLayout.setTag(null);
        this.f30281e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
