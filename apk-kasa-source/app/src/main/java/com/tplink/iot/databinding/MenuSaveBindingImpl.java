package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class MenuSaveBindingImpl extends MenuSaveBinding {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38553e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38554f = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final LinearLayout f38555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f38556d;

    public MenuSaveBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, f38553e, f38554f));
    }

    private boolean e(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38556d |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.MenuSaveBinding
    public void d(@Nullable MutableLiveData<Boolean> mutableLiveData) {
        updateLiveDataRegistration(0, mutableLiveData);
        this.f38552b = mutableLiveData;
        synchronized (this) {
            this.f38556d |= 1;
        }
        notifyPropertyChanged(46);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        Boolean value;
        boolean z11;
        synchronized (this) {
            j11 = this.f38556d;
            this.f38556d = 0L;
        }
        MutableLiveData<Boolean> mutableLiveData = this.f38552b;
        long j12 = j11 & 3;
        boolean z12 = false;
        if (j12 != 0) {
            value = mutableLiveData != null ? mutableLiveData.getValue() : null;
            z11 = value == null;
            if (j12 != 0) {
                j11 |= z11 ? 8L : 4L;
            }
        } else {
            value = null;
            z11 = false;
        }
        long j13 = j11 & 3;
        if (j13 != 0) {
            z12 = !(z11 ? true : value.booleanValue());
        }
        if (j13 != 0) {
            b.d(this.f38551a, Boolean.valueOf(z12), null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38556d != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38556d = 2L;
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
        if (46 != i11) {
            return false;
        }
        d((MutableLiveData) obj);
        return true;
    }

    private MenuSaveBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextView) objArr[1]);
        this.f38556d = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f38555c = linearLayout;
        linearLayout.setTag(null);
        this.f38551a.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
