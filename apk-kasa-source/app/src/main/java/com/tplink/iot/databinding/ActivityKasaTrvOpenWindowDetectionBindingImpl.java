package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devices.trv.viewmodel.TRVWindowOpenViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvOpenWindowDetectionBindingImpl extends ActivityKasaTrvOpenWindowDetectionBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Z;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27736p0;

    @NonNull
    private final LinearLayout X;
    private long Y;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(27);
        Z = includedLayouts;
        includedLayouts.setIncludes(3, new String[]{"layout_item_trv_left_text_right_checkmark", "layout_item_trv_left_text_right_checkmark", "layout_item_trv_left_text_right_checkmark"}, new int[]{4, 5, 6}, new int[]{R.layout.layout_item_trv_left_text_right_checkmark, R.layout.layout_item_trv_left_text_right_checkmark, R.layout.layout_item_trv_left_text_right_checkmark});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27736p0 = sparseIntArray;
        sparseIntArray.put(R.id.error_icon_sleep, 7);
        sparseIntArray.put(R.id.rl_switch, 8);
        sparseIntArray.put(R.id.tv_title, 9);
        sparseIntArray.put(R.id.tv_tip, 10);
        sparseIntArray.put(R.id.item_detection_sensor_list, 11);
        sparseIntArray.put(R.id.ll_right, 12);
        sparseIntArray.put(R.id.iv_error, 13);
        sparseIntArray.put(R.id.right_annotation_tv, 14);
        sparseIntArray.put(R.id.right_arrow, 15);
        sparseIntArray.put(R.id.ll_detection_sensor_error_tips, 16);
        sparseIntArray.put(R.id.tv_detection_sensor_error_tips, 17);
        sparseIntArray.put(R.id.ll_turn_off_heating_tips, 18);
        sparseIntArray.put(R.id.bottom_tips_tv, 19);
        sparseIntArray.put(R.id.bottom_tips_tv_note, 20);
        sparseIntArray.put(R.id.ll_action_buffer, 21);
        sparseIntArray.put(R.id.item_action_buffer, 22);
        sparseIntArray.put(R.id.buffer_time, 23);
        sparseIntArray.put(R.id.view_time_picker, 24);
        sparseIntArray.put(R.id.picker_view, 25);
        sparseIntArray.put(R.id.tv_buffer_tip, 26);
    }

    public ActivityKasaTrvOpenWindowDetectionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 27, Z, f27736p0));
    }

    private boolean e(LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y |= 8;
        }
        return true;
    }

    private boolean f(LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y |= 4;
        }
        return true;
    }

    private boolean h(LayoutItemTrvLeftTextRightCheckmarkBinding layoutItemTrvLeftTextRightCheckmarkBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y |= 1;
        }
        return true;
    }

    private boolean i(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityKasaTrvOpenWindowDetectionBinding
    public void d(@Nullable TRVWindowOpenViewModel tRVWindowOpenViewModel) {
        this.W = tRVWindowOpenViewModel;
        synchronized (this) {
            this.Y |= 32;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.Y;
            this.Y = 0L;
        }
        TRVWindowOpenViewModel tRVWindowOpenViewModel = this.W;
        long j14 = j11 & 98;
        if (j14 != 0) {
            LiveData<Boolean> liveDataQ = tRVWindowOpenViewModel != null ? tRVWindowOpenViewModel.Q() : null;
            updateLiveDataRegistration(1, liveDataQ);
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(liveDataQ != null ? liveDataQ.getValue() : null);
            if (j14 != 0) {
                if (zSafeUnbox) {
                    j12 = j11 | 256;
                    j13 = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
                } else {
                    j12 = j11 | 128;
                    j13 = 512;
                }
                j11 = j12 | j13;
            }
            i = zSafeUnbox ? 0 : 8;
            z11 = !zSafeUnbox;
        } else {
            z11 = false;
        }
        if ((j11 & 98) != 0) {
            this.f27720d.setVisibility(i);
            this.A.setEnabled(z11);
        }
        ViewDataBinding.executeBindingsOn(this.f27731v);
        ViewDataBinding.executeBindingsOn(this.B);
        ViewDataBinding.executeBindingsOn(this.f27730s);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.Y != 0) {
                return true;
            }
            return this.f27731v.hasPendingBindings() || this.B.hasPendingBindings() || this.f27730s.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Y = 64L;
        }
        this.f27731v.invalidateAll();
        this.B.invalidateAll();
        this.f27730s.invalidateAll();
        requestRebind();
    }

    public void j(@Nullable View.OnClickListener onClickListener) {
        this.Q = onClickListener;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((LayoutItemTrvLeftTextRightCheckmarkBinding) obj, i12);
        }
        if (i11 == 1) {
            return i((LiveData) obj, i12);
        }
        if (i11 == 2) {
            return f((LayoutItemTrvLeftTextRightCheckmarkBinding) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return e((LayoutItemTrvLeftTextRightCheckmarkBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f27731v.setLifecycleOwner(lifecycleOwner);
        this.B.setLifecycleOwner(lifecycleOwner);
        this.f27730s.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            j((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            d((TRVWindowOpenViewModel) obj);
        }
        return true;
    }

    private ActivityKasaTrvOpenWindowDetectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (TextViewPlus) objArr[19], (TextViewPlus) objArr[20], (TextViewPlus) objArr[23], (CardView) objArr[1], (ImageView) objArr[7], (RelativeLayout) objArr[22], (ConstraintLayout) objArr[11], (ImageView) objArr[13], (LinearLayout) objArr[21], (LinearLayout) objArr[16], (LinearLayout) objArr[3], (LinearLayout) objArr[12], (LinearLayout) objArr[18], (LayoutItemTrvLeftTextRightCheckmarkBinding) objArr[6], (LayoutItemTrvLeftTextRightCheckmarkBinding) objArr[4], (NumberPickerView) objArr[25], (TextViewPlus) objArr[14], (ImageView) objArr[15], (RelativeLayout) objArr[8], (TPSwitchCompat) objArr[2], (LayoutItemTrvLeftTextRightCheckmarkBinding) objArr[5], (TextViewPlus) objArr[26], (TextViewPlus) objArr[17], (TextViewPlus) objArr[10], (TextViewPlus) objArr[9], (ConstraintLayout) objArr[24]);
        this.Y = -1L;
        this.f27720d.setTag(null);
        this.f27727p.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.X = linearLayout;
        linearLayout.setTag(null);
        setContainedBinding(this.f27730s);
        setContainedBinding(this.f27731v);
        this.A.setTag(null);
        setContainedBinding(this.B);
        setRootTag(view);
        invalidateAll();
    }
}
