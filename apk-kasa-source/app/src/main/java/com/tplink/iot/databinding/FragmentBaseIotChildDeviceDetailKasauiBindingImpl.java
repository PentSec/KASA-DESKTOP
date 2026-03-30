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
import com.tplink.iot.kasadevices.kasaswitch.preset.LightPresetView;
import com.tplink.iot.widget.viewgroup.MultiFeaturesGridView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentBaseIotChildDeviceDetailKasauiBindingImpl extends FragmentBaseIotChildDeviceDetailKasauiBinding {

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31234b1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31235p0;

    @NonNull
    private final FrameLayout Y;
    private long Z;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(28);
        f31235p0 = includedLayouts;
        includedLayouts.setIncludes(3, new String[]{"layout_device_overheat_tips_kasa_style"}, new int[]{5}, new int[]{R.layout.layout_device_overheat_tips_kasa_style});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31234b1 = sparseIntArray;
        sparseIntArray.put(R.id.iv_bg, 6);
        sparseIntArray.put(R.id.ll_toolbar, 7);
        sparseIntArray.put(R.id.tv_name, 8);
        sparseIntArray.put(R.id.iv_setting, 9);
        sparseIntArray.put(R.id.iv_red_point, 10);
        sparseIntArray.put(R.id.tv_location, 11);
        sparseIntArray.put(R.id.switch_hint, 12);
        sparseIntArray.put(R.id.img_more_local, 13);
        sparseIntArray.put(R.id.card_user_device, 14);
        sparseIntArray.put(R.id.fl_top_func, 15);
        sparseIntArray.put(R.id.layout_preset_view, 16);
        sparseIntArray.put(R.id.layout_sleep_mode, 17);
        sparseIntArray.put(R.id.item_standard_mode, 18);
        sparseIntArray.put(R.id.iv_standard_mode, 19);
        sparseIntArray.put(R.id.tv_standard_mode, 20);
        sparseIntArray.put(R.id.item_sleep_mode, 21);
        sparseIntArray.put(R.id.iv_sleep_mode, 22);
        sparseIntArray.put(R.id.tv_sleep_mode, 23);
        sparseIntArray.put(R.id.tab_layout, 24);
        sparseIntArray.put(R.id.multi_features_grid, 25);
        sparseIntArray.put(R.id.view_spotlight, 26);
        sparseIntArray.put(R.id.fl_content_ext, 27);
    }

    public FragmentBaseIotChildDeviceDetailKasauiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 28, f31235p0, f31234b1));
    }

    private boolean i(LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Z |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.Z;
            this.Z = 0L;
        }
        View.OnClickListener onClickListener = this.W;
        if ((j11 & 12) != 0) {
            this.f31216b.setOnClickListener(onClickListener);
            this.f31219e.setOnClickListener(onClickListener);
            this.f31225p.setOnClickListener(onClickListener);
        }
        ViewDataBinding.executeBindingsOn(this.f31215a);
    }

    @Override // com.tplink.iot.databinding.FragmentBaseIotChildDeviceDetailKasauiBinding
    public void f(@Nullable IoTDetailBaseViewModel ioTDetailBaseViewModel) {
        this.X = ioTDetailBaseViewModel;
    }

    @Override // com.tplink.iot.databinding.FragmentBaseIotChildDeviceDetailKasauiBinding
    public void h(@Nullable View.OnClickListener onClickListener) {
        this.W = onClickListener;
        synchronized (this) {
            this.Z |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.Z != 0) {
                return true;
            }
            return this.f31215a.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Z = 8L;
        }
        this.f31215a.invalidateAll();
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
        this.f31215a.setLifecycleOwner(lifecycleOwner);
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

    private FragmentBaseIotChildDeviceDetailKasauiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (LayoutDeviceOverheatTipsKasaStyleBinding) objArr[5], (CardView) objArr[4], (CardView) objArr[14], (FrameLayout) objArr[27], (FrameLayout) objArr[2], (FrameLayout) objArr[15], (FrameLayout) objArr[3], (ImageView) objArr[13], (LinearLayout) objArr[21], (LinearLayout) objArr[18], (ImageView) objArr[1], (AppSVGImageView) objArr[6], (ImageView) objArr[10], (ImageView) objArr[9], (ImageView) objArr[22], (ImageView) objArr[19], (LightPresetView) objArr[16], (ConstraintLayout) objArr[17], (LinearLayout) objArr[7], (MultiFeaturesGridView) objArr[25], (TextView) objArr[12], (SlidingSelectorTabLayout) objArr[24], (TextView) objArr[11], (TextView) objArr[8], (TextViewPlus) objArr[23], (TextViewPlus) objArr[20], (SpotlightView) objArr[26]);
        this.Z = -1L;
        setContainedBinding(this.f31215a);
        this.f31216b.setTag(null);
        this.f31219e.setTag(null);
        this.f31221g.setTag(null);
        this.f31225p.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.Y = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
