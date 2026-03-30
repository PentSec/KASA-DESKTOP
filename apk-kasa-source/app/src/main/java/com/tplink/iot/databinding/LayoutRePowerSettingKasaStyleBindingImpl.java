package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutRePowerSettingKasaStyleBindingImpl extends LayoutRePowerSettingKasaStyleBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37811k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37812o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f37813i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37812o = sparseIntArray;
        sparseIntArray.put(R.id.tv_re_power_default_state_hint, 1);
        sparseIntArray.put(R.id.rg_re_power_state, 2);
        sparseIntArray.put(R.id.rb_re_power_state_always_on, 3);
        sparseIntArray.put(R.id.rb_re_power_state_always_off, 4);
        sparseIntArray.put(R.id.rb_re_power_state_last_state, 5);
        sparseIntArray.put(R.id.rb_re_power_state_toggle_state, 6);
    }

    public LayoutRePowerSettingKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f37811k, f37812o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f37813i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37813i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37813i = 1L;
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

    private LayoutRePowerSettingKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (LinearLayout) objArr[0], (RadioButton) objArr[4], (RadioButton) objArr[3], (RadioButton) objArr[5], (RadioButton) objArr[6], (RadioGroup) objArr[2], (TextView) objArr[1]);
        this.f37813i = -1L;
        this.f37804a.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
