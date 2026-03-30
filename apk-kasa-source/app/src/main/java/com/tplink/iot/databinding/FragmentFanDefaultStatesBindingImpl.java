package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.switches.widget.FanSpeedLevelView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentFanDefaultStatesBindingImpl extends FragmentFanDefaultStatesBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32839p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32840q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f32841k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f32842o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32840q = sparseIntArray;
        sparseIntArray.put(R.id.ll_fan, 1);
        sparseIntArray.put(R.id.tv_fan_re_power_default_state_hint, 2);
        sparseIntArray.put(R.id.rg_fan_re_power_state, 3);
        sparseIntArray.put(R.id.rb_fan_last_on_state, 4);
        sparseIntArray.put(R.id.rb_fan_always_on, 5);
        sparseIntArray.put(R.id.fan_speed_level_view, 6);
        sparseIntArray.put(R.id.rb_fan_always_off, 7);
    }

    public FragmentFanDefaultStatesBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f32839p, f32840q));
    }

    private boolean d(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f32842o |= 1;
        }
        return true;
    }

    public void e(@Nullable ObservableBoolean observableBoolean) {
        this.f32838i = observableBoolean;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f32842o = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32842o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32842o = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (105 != i11) {
            return false;
        }
        e((ObservableBoolean) obj);
        return true;
    }

    private FragmentFanDefaultStatesBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (FanSpeedLevelView) objArr[6], (LinearLayout) objArr[1], (RadioButton) objArr[7], (RadioButton) objArr[5], (RadioButton) objArr[4], (RadioGroup) objArr[3], (TextView) objArr[2]);
        this.f32842o = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f32841k = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
