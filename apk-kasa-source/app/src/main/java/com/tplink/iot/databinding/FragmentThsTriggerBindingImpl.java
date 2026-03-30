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
import com.tplink.iot.widget.viewgroup.RangeableLabelSeekbar;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentThsTriggerBindingImpl extends FragmentThsTriggerBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35901q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35902r;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final CardView f35903o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f35904p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35902r = sparseIntArray;
        sparseIntArray.put(R.id.radio_group, 1);
        sparseIntArray.put(R.id.rb_temp_above, 2);
        sparseIntArray.put(R.id.seekbar_temp_above, 3);
        sparseIntArray.put(R.id.rb_temp_below, 4);
        sparseIntArray.put(R.id.seekbar_temp_below, 5);
        sparseIntArray.put(R.id.rb_humidity_above, 6);
        sparseIntArray.put(R.id.seekbar_humidity_above, 7);
        sparseIntArray.put(R.id.rb_humidity_below, 8);
        sparseIntArray.put(R.id.seekbar_humidity_below, 9);
    }

    public FragmentThsTriggerBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f35901q, f35902r));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f35904p = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35904p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35904p = 1L;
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

    private FragmentThsTriggerBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RadioGroup) objArr[1], (RadioButton) objArr[6], (RadioButton) objArr[8], (RadioButton) objArr[2], (RadioButton) objArr[4], (RangeableLabelSeekbar) objArr[7], (RangeableLabelSeekbar) objArr[9], (RangeableLabelSeekbar) objArr[3], (RangeableLabelSeekbar) objArr[5]);
        this.f35904p = -1L;
        CardView cardView = (CardView) objArr[0];
        this.f35903o = cardView;
        cardView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
