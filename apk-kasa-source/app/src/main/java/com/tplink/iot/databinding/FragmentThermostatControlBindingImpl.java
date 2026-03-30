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
public class FragmentThermostatControlBindingImpl extends FragmentThermostatControlBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35816g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35817i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final CardView f35818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f35819f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35817i = sparseIntArray;
        sparseIntArray.put(R.id.radio_group, 1);
        sparseIntArray.put(R.id.rb_heating_to, 2);
        sparseIntArray.put(R.id.met_temp, 3);
        sparseIntArray.put(R.id.rb_off, 4);
    }

    public FragmentThermostatControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f35816g, f35817i));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f35819f = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35819f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35819f = 1L;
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

    private FragmentThermostatControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (MaterialEditText) objArr[3], (RadioGroup) objArr[1], (RadioButton) objArr[2], (RadioButton) objArr[4]);
        this.f35819f = -1L;
        CardView cardView = (CardView) objArr[0];
        this.f35818e = cardView;
        cardView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
