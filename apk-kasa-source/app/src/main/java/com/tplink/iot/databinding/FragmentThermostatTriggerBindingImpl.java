package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.edittext.MaterialEditText;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentThermostatTriggerBindingImpl extends FragmentThermostatTriggerBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35826k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35827o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final CardView f35828g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f35829i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35827o = sparseIntArray;
        sparseIntArray.put(R.id.radio_group, 1);
        sparseIntArray.put(R.id.rb_window_open, 2);
        sparseIntArray.put(R.id.rb_temp_above, 3);
        sparseIntArray.put(R.id.met_temp_above, 4);
        sparseIntArray.put(R.id.rb_temp_below, 5);
        sparseIntArray.put(R.id.met_temp_below, 6);
    }

    public FragmentThermostatTriggerBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f35826k, f35827o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f35829i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35829i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35829i = 1L;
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

    private FragmentThermostatTriggerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (MaterialEditText) objArr[4], (MaterialEditText) objArr[6], (RadioGroup) objArr[1], (RadioButton) objArr[3], (RadioButton) objArr[5], (RadioButton) objArr[2]);
        this.f35829i = -1L;
        CardView cardView = (CardView) objArr[0];
        this.f35828g = cardView;
        cardView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
