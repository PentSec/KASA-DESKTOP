package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentBaseTapoRemodelDeviceBindingImpl extends FragmentBaseTapoRemodelDeviceBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts H;

    @Nullable
    private static final SparseIntArray I;

    @NonNull
    private final FrameLayout A;
    private long B;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(19);
        H = includedLayouts;
        includedLayouts.setIncludes(3, new String[]{"layout_device_overheat_tips_kasa_style"}, new int[]{5}, new int[]{R.layout.layout_device_overheat_tips_kasa_style});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.device_svg_image, 6);
        sparseIntArray.put(R.id.water_leak_background, 7);
        sparseIntArray.put(R.id.position_view, 8);
        sparseIntArray.put(R.id.ll_toolbar, 9);
        sparseIntArray.put(R.id.tv_name, 10);
        sparseIntArray.put(R.id.iv_setting, 11);
        sparseIntArray.put(R.id.iv_red_point, 12);
        sparseIntArray.put(R.id.tv_location, 13);
        sparseIntArray.put(R.id.img_more_local, 14);
        sparseIntArray.put(R.id.card_user_device, 15);
        sparseIntArray.put(R.id.refresh_layout, 16);
        sparseIntArray.put(R.id.content_scroll_view, 17);
        sparseIntArray.put(R.id.fl_content_ext, 18);
    }

    public FragmentBaseTapoRemodelDeviceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 19, H, I));
    }

    private boolean h(LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.B;
            this.B = 0L;
        }
        View.OnClickListener onClickListener = this.f31273z;
        if ((j11 & 6) != 0) {
            this.f31256b.setOnClickListener(onClickListener);
            this.f31261g.setOnClickListener(onClickListener);
            this.f31263k.setOnClickListener(onClickListener);
        }
        ViewDataBinding.executeBindingsOn(this.f31255a);
    }

    @Override // com.tplink.iot.databinding.FragmentBaseTapoRemodelDeviceBinding
    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f31273z = onClickListener;
        synchronized (this) {
            this.B |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.B != 0) {
                return true;
            }
            return this.f31255a.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.B = 4L;
        }
        this.f31255a.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return h((LayoutDeviceOverheatTipsKasaStyleBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f31255a.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        f((View.OnClickListener) obj);
        return true;
    }

    private FragmentBaseTapoRemodelDeviceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (LayoutDeviceOverheatTipsKasaStyleBinding) objArr[5], (CardView) objArr[4], (CardView) objArr[15], (ScrollView) objArr[17], (ImageView) objArr[6], (FrameLayout) objArr[18], (FrameLayout) objArr[2], (ImageView) objArr[14], (ImageView) objArr[1], (ImageView) objArr[12], (ImageView) objArr[11], (LinearLayout) objArr[9], (LinearLayout) objArr[3], (View) objArr[8], (TPSmartRefreshLayout) objArr[16], (TextView) objArr[13], (TextView) objArr[10], (View) objArr[7]);
        this.B = -1L;
        setContainedBinding(this.f31255a);
        this.f31256b.setTag(null);
        this.f31261g.setTag(null);
        this.f31263k.setTag(null);
        this.f31267r.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.A = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
