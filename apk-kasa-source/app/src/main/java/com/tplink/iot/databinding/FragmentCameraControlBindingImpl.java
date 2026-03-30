package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.time.TimeMinSecSelectView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.BulbBrightnessView;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraControlBindingImpl extends FragmentCameraControlBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B = null;

    @Nullable
    private static final SparseIntArray H;
    private long A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f31657z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.rg_turn_radio, 1);
        sparseIntArray.put(R.id.rb_turn_on, 2);
        sparseIntArray.put(R.id.layout_turn_on_hint, 3);
        sparseIntArray.put(R.id.rb_turn_off, 4);
        sparseIntArray.put(R.id.rb_turn_reverse, 5);
        sparseIntArray.put(R.id.layout_turn_reverse_hint, 6);
        sparseIntArray.put(R.id.divider_lighting, 7);
        sparseIntArray.put(R.id.rb_set_lighting, 8);
        sparseIntArray.put(R.id.set_lighting_brightness_view, 9);
        sparseIntArray.put(R.id.rb_custom_on_duration, 10);
        sparseIntArray.put(R.id.time_min_sec_select, 11);
        sparseIntArray.put(R.id.on_duration_brightness_view, 12);
        sparseIntArray.put(R.id.divider_brightness, 13);
        sparseIntArray.put(R.id.rb_increase_brightness, 14);
        sparseIntArray.put(R.id.rb_decrease_brightness, 15);
        sparseIntArray.put(R.id.divider_privacy_mode, 16);
        sparseIntArray.put(R.id.rb_enable_privacy, 17);
        sparseIntArray.put(R.id.rb_disable_privacy, 18);
    }

    public FragmentCameraControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 19, B, H));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.A = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.A != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.A = 1L;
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

    private FragmentCameraControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[13], (View) objArr[7], (View) objArr[16], (LinearLayout) objArr[3], (LinearLayout) objArr[6], (BulbBrightnessView) objArr[12], (RadioButton) objArr[10], (RadioButton) objArr[15], (RadioButton) objArr[18], (RadioButton) objArr[17], (RadioButton) objArr[14], (RadioButton) objArr[8], (RadioButton) objArr[4], (RadioButton) objArr[2], (RadioButton) objArr[5], (RadioGroup) objArr[1], (BulbBrightnessView) objArr[9], (TimeMinSecSelectView) objArr[11]);
        this.A = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f31657z = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
