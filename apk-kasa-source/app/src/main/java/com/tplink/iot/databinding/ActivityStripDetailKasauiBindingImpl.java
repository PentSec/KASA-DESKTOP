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
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.iot.widget.PowerStripBottomDots;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityStripDetailKasauiBindingImpl extends ActivityStripDetailKasauiBinding {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29884z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29885x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f29886y;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(16);
        f29884z = includedLayouts;
        includedLayouts.setIncludes(3, new String[]{"layout_device_overheat_tips_kasa_style"}, new int[]{5}, new int[]{R.layout.layout_device_overheat_tips_kasa_style});
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.vp2, 6);
        sparseIntArray.put(R.id.ll_toolbar, 7);
        sparseIntArray.put(R.id.tv_name, 8);
        sparseIntArray.put(R.id.iv_setting, 9);
        sparseIntArray.put(R.id.iv_red_point, 10);
        sparseIntArray.put(R.id.tv_location, 11);
        sparseIntArray.put(R.id.switch_hint, 12);
        sparseIntArray.put(R.id.img_more_local, 13);
        sparseIntArray.put(R.id.card_user_device, 14);
        sparseIntArray.put(R.id.power_strip_bottom_dots, 15);
    }

    public ActivityStripDetailKasauiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, f29884z, A));
    }

    private boolean e(LayoutDeviceOverheatTipsKasaStyleBinding layoutDeviceOverheatTipsKasaStyleBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29886y |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityStripDetailKasauiBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29883w = onClickListener;
        synchronized (this) {
            this.f29886y |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f29886y;
            this.f29886y = 0L;
        }
        View.OnClickListener onClickListener = this.f29883w;
        if ((j11 & 6) != 0) {
            this.f29869b.setOnClickListener(onClickListener);
            this.f29871d.setOnClickListener(onClickListener);
            this.f29874g.setOnClickListener(onClickListener);
        }
        ViewDataBinding.executeBindingsOn(this.f29868a);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f29886y != 0) {
                return true;
            }
            return this.f29868a.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29886y = 4L;
        }
        this.f29868a.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((LayoutDeviceOverheatTipsKasaStyleBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f29868a.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private ActivityStripDetailKasauiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (LayoutDeviceOverheatTipsKasaStyleBinding) objArr[5], (CardView) objArr[4], (CardView) objArr[14], (FrameLayout) objArr[2], (FrameLayout) objArr[3], (ImageView) objArr[13], (ImageView) objArr[1], (ImageView) objArr[10], (ImageView) objArr[9], (LinearLayout) objArr[7], (PowerStripBottomDots) objArr[15], (TextView) objArr[12], (TextView) objArr[11], (TextView) objArr[8], (ViewPager2) objArr[6]);
        this.f29886y = -1L;
        setContainedBinding(this.f29868a);
        this.f29869b.setTag(null);
        this.f29871d.setTag(null);
        this.f29872e.setTag(null);
        this.f29874g.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29885x = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
