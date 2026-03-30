package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentGuardModeSetAlarmTimeBindingImpl extends FragmentGuardModeSetAlarmTimeBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32899g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32900i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final ScrollView f32901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f32902f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32900i = sparseIntArray;
        sparseIntArray.put(R.id.rv_config_alarm_time, 1);
        sparseIntArray.put(R.id.ll_time_picker, 2);
        sparseIntArray.put(R.id.npv_alarm_time_min, 3);
        sparseIntArray.put(R.id.npv_alarm_time_sec, 4);
    }

    public FragmentGuardModeSetAlarmTimeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f32899g, f32900i));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f32902f = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32902f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32902f = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private FragmentGuardModeSetAlarmTimeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[2], (NumberPickerView) objArr[3], (NumberPickerView) objArr[4], (RecyclerView) objArr[1]);
        this.f32902f = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.f32901e = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
