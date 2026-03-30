package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.hellotp.ui.NonSwipeableViewPager;
import com.tplink.hellotp.ui.SpotlightView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.tab.SlidingSelectorTabLayout;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaTrvDetailNewBindingImpl extends ActivityKasaTrvDetailNewBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts M1 = null;

    @Nullable
    private static final SparseIntArray V1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @NonNull
    private final FrameLayout f27645p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @NonNull
    private final View f27646v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @NonNull
    private final ImageView f27647x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private long f27648y1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        V1 = sparseIntArray;
        sparseIntArray.put(R.id.devices_detail_page_root_cl, 10);
        sparseIntArray.put(R.id.bg_status_iv, 11);
        sparseIntArray.put(R.id.view_spotlight, 12);
        sparseIntArray.put(R.id.ll_toolbar, 13);
        sparseIntArray.put(R.id.tv_music_rhythm_mode, 14);
        sparseIntArray.put(R.id.iv_setting, 15);
        sparseIntArray.put(R.id.iv_red_point, 16);
        sparseIntArray.put(R.id.ll_location, 17);
        sparseIntArray.put(R.id.img_more_local, 18);
        sparseIntArray.put(R.id.low_battery_ll, 19);
        sparseIntArray.put(R.id.low_battery_tv, 20);
        sparseIntArray.put(R.id.low_battery_action_tv, 21);
        sparseIntArray.put(R.id.window_open_detect_tips_ll, 22);
        sparseIntArray.put(R.id.close_iv, 23);
        sparseIntArray.put(R.id.red_warning_tips_ll, 24);
        sparseIntArray.put(R.id.waring_tips_tv, 25);
        sparseIntArray.put(R.id.action_tv, 26);
        sparseIntArray.put(R.id.sleep_mode_tips_ll, 27);
        sparseIntArray.put(R.id.tips_tv, 28);
        sparseIntArray.put(R.id.turn_off_tv, 29);
        sparseIntArray.put(R.id.view_pager, 30);
        sparseIntArray.put(R.id.tab_layout, 31);
        sparseIntArray.put(R.id.footer_section_view, 32);
        sparseIntArray.put(R.id.schedule_iv, 33);
        sparseIntArray.put(R.id.toast_tip_bar, 34);
    }

    public ActivityKasaTrvDetailNewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 35, M1, V1));
    }

    private boolean d(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27648y1 |= 1;
        }
        return true;
    }

    private boolean e(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27648y1 |= 16;
        }
        return true;
    }

    private boolean f(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27648y1 |= 4;
        }
        return true;
    }

    private boolean h(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27648y1 |= 8;
        }
        return true;
    }

    private boolean i(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27648y1 |= 2;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d2  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityKasaTrvDetailNewBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27648y1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27648y1 = 128L;
        }
        requestRebind();
    }

    public void j(@Nullable IoTDetailBaseViewModel ioTDetailBaseViewModel) {
        this.f27625b1 = ioTDetailBaseViewModel;
        synchronized (this) {
            this.f27648y1 |= 32;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    public void l(@Nullable View.OnClickListener onClickListener) {
        this.f27632i1 = onClickListener;
        synchronized (this) {
            this.f27648y1 |= 64;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return d((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return i((LiveData) obj, i12);
        }
        if (i11 == 2) {
            return f((LiveData) obj, i12);
        }
        if (i11 == 3) {
            return h((LiveData) obj, i12);
        }
        if (i11 != 4) {
            return false;
        }
        return e((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            j((IoTDetailBaseViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            l((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityKasaTrvDetailNewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (TextViewPlus) objArr[26], (ImageView) objArr[1], (ImageView) objArr[11], (LinearLayout) objArr[9], (LinearLayout) objArr[8], (CardView) objArr[7], (ImageView) objArr[23], (ConstraintLayout) objArr[10], (FrameLayout) objArr[3], (LinearLayout) objArr[32], (ImageView) objArr[18], (ImageView) objArr[16], (ImageView) objArr[15], (LinearLayout) objArr[17], (LinearLayout) objArr[13], (TextViewPlus) objArr[21], (LinearLayout) objArr[19], (TextViewPlus) objArr[20], (LinearLayout) objArr[24], (ImageView) objArr[33], (LinearLayout) objArr[27], (SlidingSelectorTabLayout) objArr[31], (TextViewPlus) objArr[28], (ToastTipBarView) objArr[34], (TextViewPlus) objArr[29], (TextViewPlus) objArr[4], (TextViewPlus) objArr[14], (TextViewPlus) objArr[2], (NonSwipeableViewPager) objArr[30], (SpotlightView) objArr[12], (TextViewPlus) objArr[25], (LinearLayout) objArr[22]);
        this.f27648y1 = -1L;
        this.f27624b.setTag(null);
        this.f27627d.setTag(null);
        this.f27628e.setTag(null);
        this.f27629f.setTag(null);
        this.f27633k.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f27645p1 = frameLayout;
        frameLayout.setTag(null);
        View view2 = (View) objArr[5];
        this.f27646v1 = view2;
        view2.setTag(null);
        ImageView imageView = (ImageView) objArr[6];
        this.f27647x1 = imageView;
        imageView.setTag(null);
        this.P.setTag(null);
        this.W.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
