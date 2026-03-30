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

/* JADX INFO: loaded from: classes4.dex */
public class FragmentKasaSwitchTriggerBindingImpl extends FragmentKasaSwitchTriggerBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f33221f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f33222g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final CardView f33223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f33224e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f33222g = sparseIntArray;
        sparseIntArray.put(R.id.rg_turn_device, 1);
        sparseIntArray.put(R.id.rb_turn_on, 2);
        sparseIntArray.put(R.id.rb_turn_off, 3);
    }

    public FragmentKasaSwitchTriggerBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f33221f, f33222g));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f33224e = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f33224e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f33224e = 1L;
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

    private FragmentKasaSwitchTriggerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RadioButton) objArr[3], (RadioButton) objArr[2], (RadioGroup) objArr[1]);
        this.f33224e = -1L;
        CardView cardView = (CardView) objArr[0];
        this.f33223d = cardView;
        cardView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
