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
import com.tplink.iot.viewmodel.ipcamera.setting.RecordAudioSettingViewModel;
import com.tplink.iot.widget.NoninteractiveCheckBox;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRecordAudioSettingBindingImpl extends ActivityRecordAudioSettingBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28944o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28945p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f28946i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f28947k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28945p = sparseIntArray;
        sparseIntArray.put(R.id.setting_record_audio_bg, 3);
        sparseIntArray.put(R.id.textView8, 4);
        sparseIntArray.put(R.id.textView9, 5);
    }

    public ActivityRecordAudioSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f28944o, f28945p));
    }

    private boolean e(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28947k |= 1;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28947k |= 2;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28947k |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityRecordAudioSettingBinding
    public void d(@Nullable RecordAudioSettingViewModel recordAudioSettingViewModel) {
        this.f28942f = recordAudioSettingViewModel;
        synchronized (this) {
            this.f28947k |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.f28947k;
            this.f28947k = 0L;
        }
        RecordAudioSettingViewModel recordAudioSettingViewModel = this.f28942f;
        if ((30 & j11) != 0) {
            if ((j11 & 26) != 0) {
                ObservableBoolean observableBoolean = recordAudioSettingViewModel != null ? recordAudioSettingViewModel.f60264b : null;
                updateRegistration(1, observableBoolean);
                zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean != null ? observableBoolean.get() : false));
            } else {
                zSafeUnbox = false;
            }
            if ((j11 & 28) != 0) {
                ObservableBoolean observableBoolean2 = recordAudioSettingViewModel != null ? recordAudioSettingViewModel.f60263a : null;
                updateRegistration(2, observableBoolean2);
                zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean2 != null ? observableBoolean2.get() : false));
            }
        } else {
            zSafeUnbox = false;
        }
        if ((28 & j11) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f28937a, zSafeUnbox);
        }
        if ((j11 & 26) != 0) {
            b.V(this.f28938b, Boolean.valueOf(zSafeUnbox));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28947k != 0;
        }
    }

    public void i(@Nullable LiveData<Boolean> liveData) {
        this.f28943g = liveData;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28947k = 16L;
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
            d((RecordAudioSettingViewModel) obj);
        }
        return true;
    }

    private ActivityRecordAudioSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (NoninteractiveCheckBox) objArr[1], (CameraLoadingView) objArr[2], (View) objArr[3], (TextView) objArr[4], (TextView) objArr[5]);
        this.f28947k = -1L;
        this.f28937a.setTag(null);
        this.f28938b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f28946i = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
