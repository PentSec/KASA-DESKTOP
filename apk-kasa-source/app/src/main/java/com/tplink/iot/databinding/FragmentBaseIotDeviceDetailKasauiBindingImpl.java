package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.ui.SpotlightView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.hellotp.ui.tab.SlidingSelectorTabLayout;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.iot.devices.switches.widget.GroupOnOffView;
import com.tplink.iot.kasadevices.kasaswitch.preset.LightPresetView;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentBaseIotDeviceDetailKasauiBindingImpl extends FragmentBaseIotDeviceDetailKasauiBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Q;

    @Nullable
    private static final SparseIntArray W;

    @NonNull
    private final FrameLayout M;
    private long P;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(23);
        Q = includedLayouts;
        includedLayouts.setIncludes(3, new String[]{"layout_device_overheat_tips_kasa_style"}, new int[]{5}, new int[]{R.layout.layout_device_overheat_tips_kasa_style});
        SparseIntArray sparseIntArray = new SparseIntArray();
        W = sparseIntArray;
        sparseIntArray.put(R.id.iv_bg, 6);
        sparseIntArray.put(R.id.ll_toolbar, 7);
        sparseIntArray.put(R.id.tv_name, 8);
        sparseIntArray.put(R.id.iv_setting, 9);
        sparseIntArray.put(R.id.iv_red_point, 10);
        sparseIntArray.put(R.id.tv_location, 11);
        sparseIntArray.put(R.id.img_more_local, 12);
        sparseIntArray.put(R.id.card_user_device, 13);
        sparseIntArray.put(R.id.tv_smart_lighting_mode, 14);
        sparseIntArray.put(R.id.layout_preset_view, 15);
        sparseIntArray.put(R.id.tab_layout, 16);
        sparseIntArray.put(R.id.multi_features_grid, 17);
        sparseIntArray.put(R.id.view_spotlight, 18);
        sparseIntArray.put(R.id.fl_content_ext, 19);
        sparseIntArray.put(R.id.cl_smart_relay, 20);
        sparseIntArray.put(R.id.group_on_off_view, 21);
        sparseIntArray.put(R.id.tv_group_on_off, 22);
    }

    public FragmentBaseIotDeviceDetailKasauiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 23, Q, W));
    }

    private boolean i(LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.P;
            this.P = 0L;
        }
        View.OnClickListener onClickListener = this.I;
        if ((j11 & 12) != 0) {
            this.f31237b.setOnClickListener(onClickListener);
            this.f31241f.setOnClickListener(onClickListener);
            this.f31245o.setOnClickListener(onClickListener);
        }
        ViewDataBinding.executeBindingsOn(this.f31236a);
    }

    @Override // com.tplink.iot.databinding.FragmentBaseIotDeviceDetailKasauiBinding
    public void f(@Nullable IoTDetailBaseViewModel ioTDetailBaseViewModel) {
        this.L = ioTDetailBaseViewModel;
    }

    @Override // com.tplink.iot.databinding.FragmentBaseIotDeviceDetailKasauiBinding
    public void h(@Nullable View.OnClickListener onClickListener) {
        this.I = onClickListener;
        synchronized (this) {
            this.P |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.P != 0) {
                return true;
            }
            return this.f31236a.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.P = 8L;
        }
        this.f31236a.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return i((LayoutDeviceOverheatTipsKasaStyleBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f31236a.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            f((IoTDetailBaseViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            h((View.OnClickListener) obj);
        }
        return true;
    }

    private FragmentBaseIotDeviceDetailKasauiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (LayoutDeviceOverheatTipsKasaStyleBinding) objArr[5], (CardView) objArr[4], (CardView) objArr[13], (ConstraintLayout) objArr[20], (FrameLayout) objArr[19], (FrameLayout) objArr[2], (FrameLayout) objArr[3], (GroupOnOffView) objArr[21], (ImageView) objArr[12], (ImageView) objArr[1], (AppSVGImageView) objArr[6], (ImageView) objArr[10], (ImageView) objArr[9], (LightPresetView) objArr[15], (LinearLayout) objArr[7], (MultiFeaturesGridView) objArr[17], (SlidingSelectorTabLayout) objArr[16], (TextViewPlus) objArr[22], (TextView) objArr[11], (TextView) objArr[8], (TextViewPlus) objArr[14], (SpotlightView) objArr[18]);
        this.P = -1L;
        setContainedBinding(this.f31236a);
        this.f31237b.setTag(null);
        this.f31241f.setTag(null);
        this.f31242g.setTag(null);
        this.f31245o.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.M = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
