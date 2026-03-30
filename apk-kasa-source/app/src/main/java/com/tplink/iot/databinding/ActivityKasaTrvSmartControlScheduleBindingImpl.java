package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.iot.widget.WrapContentHeightViewPager;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.viewpagerindicator.CirclePageIndicator;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvSmartControlScheduleBindingImpl extends ActivityKasaTrvSmartControlScheduleBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts M;

    @Nullable
    private static final SparseIntArray P;

    @NonNull
    private final LinearLayout I;
    private long L;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(21);
        M = includedLayouts;
        includedLayouts.setIncludes(4, new String[]{"layout_item_trv_left_text_right_text_arrow"}, new int[]{5}, new int[]{R.layout.layout_item_trv_left_text_right_text_arrow});
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.ll_toolbar, 6);
        sparseIntArray.put(R.id.tv_name, 7);
        sparseIntArray.put(R.id.tv_music_rhythm_mode, 8);
        sparseIntArray.put(R.id.iv_setting, 9);
        sparseIntArray.put(R.id.iv_red_point, 10);
        sparseIntArray.put(R.id.rl_switch, 11);
        sparseIntArray.put(R.id.tv_title, 12);
        sparseIntArray.put(R.id.switch_button, 13);
        sparseIntArray.put(R.id.switch_tips_tv, 14);
        sparseIntArray.put(R.id.clock_view_pager, 15);
        sparseIntArray.put(R.id.view_pager_indicator_cl, 16);
        sparseIntArray.put(R.id.previous_iv, 17);
        sparseIntArray.put(R.id.indicator, 18);
        sparseIntArray.put(R.id.next_iv, 19);
        sparseIntArray.put(R.id.copy_from_other_device, 20);
    }

    public ActivityKasaTrvSmartControlScheduleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 21, M, P));
    }

    private boolean d(LayoutItemTrvLeftTextRightTextArrowBinding layoutItemTrvLeftTextRightTextArrowBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 2;
        }
        return true;
    }

    private boolean e(LiveData<SmartControlScheduleInfo> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.L;
            this.L = 0L;
        }
        TRVSmartControlScheduleViewModel tRVSmartControlScheduleViewModel = this.H;
        View.OnClickListener onClickListener = this.B;
        long j12 = 21 & j11;
        boolean zSafeUnbox = false;
        if (j12 != 0) {
            LiveData<SmartControlScheduleInfo> liveDataC = tRVSmartControlScheduleViewModel != null ? tRVSmartControlScheduleViewModel.C() : null;
            updateLiveDataRegistration(0, liveDataC);
            SmartControlScheduleInfo value = liveDataC != null ? liveDataC.getValue() : null;
            zSafeUnbox = ViewDataBinding.safeUnbox(value != null ? value.getEnable() : null);
        }
        if ((j11 & 24) != 0) {
            this.f27848c.setOnClickListener(onClickListener);
            this.f27850e.setOnClickListener(onClickListener);
            this.f27851f.setOnClickListener(onClickListener);
            this.f27858r.getRoot().setOnClickListener(onClickListener);
        }
        if (j12 != 0) {
            b.k(this.f27859s, zSafeUnbox);
        }
        ViewDataBinding.executeBindingsOn(this.f27858r);
    }

    public void f(@Nullable View.OnClickListener onClickListener) {
        this.B = onClickListener;
        synchronized (this) {
            this.L |= 8;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    public void h(@Nullable TRVSmartControlScheduleViewModel tRVSmartControlScheduleViewModel) {
        this.H = tRVSmartControlScheduleViewModel;
        synchronized (this) {
            this.L |= 4;
        }
        notifyPropertyChanged(BR.f785vm);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            return this.f27858r.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.L = 16L;
        }
        this.f27858r.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return e((LiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return d((LayoutItemTrvLeftTextRightTextArrowBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f27858r.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (227 == i11) {
            h((TRVSmartControlScheduleViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            f((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityKasaTrvSmartControlScheduleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (WrapContentHeightViewPager) objArr[15], (FrameLayout) objArr[20], (FrameLayout) objArr[3], (CirclePageIndicator) objArr[18], (ImageView) objArr[1], (ImageView) objArr[2], (ImageView) objArr[10], (ImageView) objArr[9], (LinearLayout) objArr[6], (ImageView) objArr[19], (ImageView) objArr[17], (RelativeLayout) objArr[11], (LayoutItemTrvLeftTextRightTextArrowBinding) objArr[5], (ConstraintLayout) objArr[4], (TPSwitchCompat) objArr[13], (TextViewPlus) objArr[14], (TextViewPlus) objArr[8], (TextViewPlus) objArr[7], (TextViewPlus) objArr[12], (ConstraintLayout) objArr[16]);
        this.L = -1L;
        this.f27848c.setTag(null);
        this.f27850e.setTag(null);
        this.f27851f.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.I = linearLayout;
        linearLayout.setTag(null);
        setContainedBinding(this.f27858r);
        this.f27859s.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
