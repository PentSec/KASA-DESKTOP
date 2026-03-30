package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.UpnpSettingViewModel;
import com.tplink.iot.widget.NoninteractiveCheckBox;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityUpnpSettingBindingImpl extends ActivityUpnpSettingBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30437o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30438p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f30439i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f30440k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30438p = sparseIntArray;
        sparseIntArray.put(R.id.setting_record_audio_bg, 3);
        sparseIntArray.put(R.id.textView8, 4);
        sparseIntArray.put(R.id.textView9, 5);
    }

    public ActivityUpnpSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f30437o, f30438p));
    }

    private boolean e(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30440k |= 1;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30440k |= 2;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30440k |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityUpnpSettingBinding
    public void d(@Nullable UpnpSettingViewModel upnpSettingViewModel) {
        this.f30435f = upnpSettingViewModel;
        synchronized (this) {
            this.f30440k |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.f30440k;
            this.f30440k = 0L;
        }
        UpnpSettingViewModel upnpSettingViewModel = this.f30435f;
        if ((30 & j11) != 0) {
            if ((j11 & 26) != 0) {
                ObservableBoolean observableBoolean = upnpSettingViewModel != null ? upnpSettingViewModel.f60338b : null;
                updateRegistration(1, observableBoolean);
                zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean != null ? observableBoolean.get() : false));
            } else {
                zSafeUnbox = false;
            }
            if ((j11 & 28) != 0) {
                ObservableBoolean observableBoolean2 = upnpSettingViewModel != null ? upnpSettingViewModel.f60337a : null;
                updateRegistration(2, observableBoolean2);
                zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean2 != null ? observableBoolean2.get() : false));
            }
        } else {
            zSafeUnbox = false;
        }
        if ((28 & j11) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f30430a, zSafeUnbox);
        }
        if ((j11 & 26) != 0) {
            b.V(this.f30431b, Boolean.valueOf(zSafeUnbox));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30440k != 0;
        }
    }

    public void i(@Nullable LiveData<Boolean> liveData) {
        this.f30436g = liveData;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30440k = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (128 == i11) {
            i((LiveData) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            d((UpnpSettingViewModel) obj);
        }
        return true;
    }

    private ActivityUpnpSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (NoninteractiveCheckBox) objArr[1], (CameraLoadingView) objArr[2], (View) objArr[3], (TextView) objArr[4], (TextView) objArr[5]);
        this.f30440k = -1L;
        this.f30430a.setTag(null);
        this.f30431b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f30439i = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
