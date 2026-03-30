package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentTerminalTriggerContainerBindingImpl extends FragmentTerminalTriggerContainerBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35808w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35809x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35810s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f35811v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35809x = sparseIntArray;
        sparseIntArray.put(R.id.tv_when, 1);
        sparseIntArray.put(R.id.this_device_text, 2);
        sparseIntArray.put(R.id.tv_geofencing_disabled, 3);
        sparseIntArray.put(R.id.this_device_switch, 4);
        sparseIntArray.put(R.id.this_device_switch_description, 5);
        sparseIntArray.put(R.id.tv_trigger_type, 6);
        sparseIntArray.put(R.id.item_place, 7);
        sparseIntArray.put(R.id.place_icon, 8);
        sparseIntArray.put(R.id.place_name, 9);
        sparseIntArray.put(R.id.choose_location, 10);
        sparseIntArray.put(R.id.change_place, 11);
        sparseIntArray.put(R.id.end_arrow, 12);
        sparseIntArray.put(R.id.tv_geofencing_bottom_tips, 13);
    }

    public FragmentTerminalTriggerContainerBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, f35808w, f35809x));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f35811v = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35811v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35811v = 1L;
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

    private FragmentTerminalTriggerContainerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[11], (TextView) objArr[10], (ImageView) objArr[12], (LinearLayout) objArr[7], (ImageView) objArr[8], (TextView) objArr[9], (SwitchCompat) objArr[4], (TextView) objArr[5], (TextView) objArr[2], (TextView) objArr[13], (TextView) objArr[3], (TextView) objArr[6], (TextView) objArr[1]);
        this.f35811v = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35810s = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
