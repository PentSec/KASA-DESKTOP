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
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.AlarmEventTypeViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAlarmEventSettingBindingImpl extends ActivityAlarmEventSettingBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25465i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25466k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f25467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f25468g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25466k = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 2);
        sparseIntArray.put(R.id.tv_alarm_event_tip, 3);
        sparseIntArray.put(R.id.recycler_view_event_type, 4);
    }

    public ActivityAlarmEventSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f25465i, f25466k));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25468g |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityAlarmEventSettingBinding
    public void d(@Nullable AlarmEventTypeViewModel alarmEventTypeViewModel) {
        this.f25464e = alarmEventTypeViewModel;
        synchronized (this) {
            this.f25468g |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f25468g;
            this.f25468g = 0L;
        }
        AlarmEventTypeViewModel alarmEventTypeViewModel = this.f25464e;
        long j12 = j11 & 7;
        boolean z11 = false;
        if (j12 != 0) {
            ObservableBoolean isLoading = alarmEventTypeViewModel != null ? alarmEventTypeViewModel.getIsLoading() : null;
            updateRegistration(0, isLoading);
            if (isLoading != null) {
                z11 = isLoading.get();
            }
        }
        if (j12 != 0) {
            b.V(this.f25460a, Boolean.valueOf(z11));
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25468g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25468g = 4L;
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
        d((AlarmEventTypeViewModel) obj);
        return true;
    }

    private ActivityAlarmEventSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (CameraLoadingView) objArr[1], (RecyclerView) objArr[4], (View) objArr[2], (TextView) objArr[3]);
        this.f25468g = -1L;
        this.f25460a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f25467f = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
