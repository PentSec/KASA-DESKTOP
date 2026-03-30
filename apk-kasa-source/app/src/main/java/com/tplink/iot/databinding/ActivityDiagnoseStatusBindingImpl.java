package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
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
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.DiagnoseSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityDiagnoseStatusBindingImpl extends ActivityDiagnoseStatusBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26514p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26515q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f26516k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f26517o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26515q = sparseIntArray;
        sparseIntArray.put(R.id.diagnose_setting_item_bg, 3);
        sparseIntArray.put(R.id.textView8, 4);
        sparseIntArray.put(R.id.textView9, 5);
        sparseIntArray.put(R.id.textView10, 6);
    }

    public ActivityDiagnoseStatusBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f26514p, f26515q));
    }

    private boolean e(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26517o |= 1;
        }
        return true;
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26517o |= 2;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26517o |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityDiagnoseStatusBinding
    public void d(@Nullable DiagnoseSettingViewModel diagnoseSettingViewModel) {
        this.f26512g = diagnoseSettingViewModel;
        synchronized (this) {
            this.f26517o |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        boolean zSafeUnbox;
        synchronized (this) {
            j11 = this.f26517o;
            this.f26517o = 0L;
        }
        DiagnoseSettingViewModel diagnoseSettingViewModel = this.f26512g;
        if ((30 & j11) != 0) {
            if ((j11 & 26) != 0) {
                LiveData<?> liveData = diagnoseSettingViewModel != null ? diagnoseSettingViewModel.f59990a : null;
                updateLiveDataRegistration(1, liveData);
                zSafeUnbox = ViewDataBinding.safeUnbox(liveData != null ? liveData.getValue() : null);
            } else {
                zSafeUnbox = false;
            }
            if ((j11 & 28) != 0) {
                ObservableBoolean observableBoolean = diagnoseSettingViewModel != null ? diagnoseSettingViewModel.f59991b : null;
                updateRegistration(2, observableBoolean);
                zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(observableBoolean != null ? observableBoolean.get() : false));
            }
            z11 = zSafeUnbox;
            zSafeUnbox = zSafeUnbox;
        } else {
            z11 = false;
        }
        if ((26 & j11) != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f26507b, zSafeUnbox);
        }
        if ((j11 & 28) != 0) {
            b.V(this.f26508c, Boolean.valueOf(z11));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26517o != 0;
        }
    }

    public void i(@Nullable LiveData<Boolean> liveData) {
        this.f26513i = liveData;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26517o = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return f((MutableLiveData) obj, i12);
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
            d((DiagnoseSettingViewModel) obj);
        }
        return true;
    }

    private ActivityDiagnoseStatusBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (View) objArr[3], (CheckBox) objArr[1], (CameraLoadingView) objArr[2], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[5]);
        this.f26517o = -1L;
        this.f26507b.setTag(null);
        this.f26508c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f26516k = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
