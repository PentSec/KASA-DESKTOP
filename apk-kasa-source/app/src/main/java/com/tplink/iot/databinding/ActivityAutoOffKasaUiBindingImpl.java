package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.devicefeature.autooff.AutoOffViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.HourMinPickerView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAutoOffKasaUiBindingImpl extends ActivityAutoOffKasaUiBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25649p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25650q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25651i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25652k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f25653o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25650q = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.tv_hint, 5);
        sparseIntArray.put(R.id.delay_time, 6);
        sparseIntArray.put(R.id.hour_minute_time_picker, 7);
    }

    public ActivityAutoOffKasaUiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f25649p, f25650q));
    }

    private boolean e(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25653o |= 1;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25653o |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityAutoOffKasaUiBinding
    public void d(@Nullable AutoOffViewModel autoOffViewModel) {
        this.f25648g = autoOffViewModel;
        synchronized (this) {
            this.f25653o |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.f25653o;
            this.f25653o = 0L;
        }
        AutoOffViewModel autoOffViewModel = this.f25648g;
        boolean z11 = false;
        if ((15 & j11) != 0) {
            if ((j11 & 13) != 0) {
                LiveData<?> liveDataA = autoOffViewModel != null ? autoOffViewModel.A() : null;
                updateLiveDataRegistration(0, liveDataA);
                zSafeUnbox = ViewDataBinding.safeUnbox(liveDataA != null ? liveDataA.getValue() : null);
            } else {
                zSafeUnbox = false;
            }
            if ((j11 & 14) != 0) {
                ObservableBoolean isDelayMinVisible = autoOffViewModel != null ? autoOffViewModel.getIsDelayMinVisible() : null;
                updateRegistration(1, isDelayMinVisible);
                if (isDelayMinVisible != null) {
                    z11 = isDelayMinVisible.get();
                }
            }
        } else {
            zSafeUnbox = false;
        }
        if ((14 & j11) != 0) {
            b.k(this.f25652k, z11);
            b.k(this.f25645d, z11);
        }
        if ((j11 & 13) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f25644c, zSafeUnbox);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25653o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25653o = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((LiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((AutoOffViewModel) obj);
        return true;
    }

    private ActivityAutoOffKasaUiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (TextView) objArr[6], (HourMinPickerView) objArr[7], (TPSwitchCompat) objArr[1], (TextView) objArr[3], (TextView) objArr[5], (TextView) objArr[4]);
        this.f25653o = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f25651i = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[2];
        this.f25652k = linearLayout2;
        linearLayout2.setTag(null);
        this.f25644c.setTag(null);
        this.f25645d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
