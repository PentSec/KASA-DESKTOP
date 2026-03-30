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
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.MsgPushEventSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityMsgPushEventSettingBindingImpl extends ActivityMsgPushEventSettingBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28399i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28400k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f28401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f28402g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28400k = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 2);
        sparseIntArray.put(R.id.tv_explain, 3);
        sparseIntArray.put(R.id.recycler_notifications, 4);
    }

    public ActivityMsgPushEventSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f28399i, f28400k));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28402g |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityMsgPushEventSettingBinding
    public void d(@Nullable MsgPushEventSettingViewModel msgPushEventSettingViewModel) {
        this.f28398e = msgPushEventSettingViewModel;
        synchronized (this) {
            this.f28402g |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f28402g;
            this.f28402g = 0L;
        }
        MsgPushEventSettingViewModel msgPushEventSettingViewModel = this.f28398e;
        long j12 = j11 & 7;
        if (j12 != 0) {
            ObservableBoolean isLoading = msgPushEventSettingViewModel != null ? msgPushEventSettingViewModel.getIsLoading() : null;
            updateRegistration(0, isLoading);
            zSafeUnbox = ViewDataBinding.safeUnbox(Boolean.valueOf(isLoading != null ? isLoading.get() : false));
        }
        if (j12 != 0) {
            b.V(this.f28394a, Boolean.valueOf(zSafeUnbox));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28402g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28402g = 4L;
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
        d((MsgPushEventSettingViewModel) obj);
        return true;
    }

    private ActivityMsgPushEventSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (CameraLoadingView) objArr[1], (RecyclerView) objArr[4], (View) objArr[2], (TextView) objArr[3]);
        this.f28402g = -1L;
        this.f28394a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f28401f = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
