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
import androidx.lifecycle.LiveData;
import com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.colorbulb.light.LightBgAnimView;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;
import com.yinglan.scrolllayout.ScrollLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityBaseIotDeviceDetailBindingImpl extends ActivityBaseIotDeviceDetailBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts M;

    @Nullable
    private static final SparseIntArray P;
    private long L;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(21);
        M = includedLayouts;
        includedLayouts.setIncludes(6, new String[]{"layout_device_overheat_tips"}, new int[]{9}, new int[]{R.layout.layout_device_overheat_tips});
        includedLayouts.setIncludes(8, new String[]{"activity_base_iot_device_detail_bottom"}, new int[]{10}, new int[]{R.layout.activity_base_iot_device_detail_bottom});
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.bulb_bg_anim_view, 11);
        sparseIntArray.put(R.id.iv_bg, 12);
        sparseIntArray.put(R.id.ll_toolbar, 13);
        sparseIntArray.put(R.id.tv_music_rhythm_mode, 14);
        sparseIntArray.put(R.id.iv_setting, 15);
        sparseIntArray.put(R.id.img_more_local, 16);
        sparseIntArray.put(R.id.card_user_device, 17);
        sparseIntArray.put(R.id.refresh_layout, 18);
        sparseIntArray.put(R.id.content_scroll_view, 19);
        sparseIntArray.put(R.id.fl_content_ext, 20);
    }

    public ActivityBaseIotDeviceDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 21, M, P));
    }

    private boolean f(LayoutDeviceOverheatTipsBinding layoutDeviceOverheatTipsBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 4;
        }
        return true;
    }

    private boolean h(ActivityBaseIotDeviceDetailBottomBinding activityBaseIotDeviceDetailBottomBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 8;
        }
        return true;
    }

    private boolean i(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 2;
        }
        return true;
    }

    private boolean j(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 32;
        }
        return true;
    }

    private boolean l(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    private boolean m(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 16;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityBaseIotDeviceDetailBinding
    public void d(@Nullable IoTDetailBaseViewModel ioTDetailBaseViewModel) {
        this.H = ioTDetailBaseViewModel;
        synchronized (this) {
            this.L |= 64;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityBaseIotDeviceDetailBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.I = onClickListener;
        synchronized (this) {
            this.L |= 128;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fe  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityBaseIotDeviceDetailBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            return this.f25730b.hasPendingBindings() || this.f25734f.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.L = 256L;
        }
        this.f25730b.invalidateAll();
        this.f25734f.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return l((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return i((LiveData) obj, i12);
        }
        if (i11 == 2) {
            return f((LayoutDeviceOverheatTipsBinding) obj, i12);
        }
        if (i11 == 3) {
            return h((ActivityBaseIotDeviceDetailBottomBinding) obj, i12);
        }
        if (i11 == 4) {
            return m((LiveData) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return j((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f25730b.setLifecycleOwner(lifecycleOwner);
        this.f25734f.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            d((IoTDetailBaseViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityBaseIotDeviceDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (LightBgAnimView) objArr[11], (LayoutDeviceOverheatTipsBinding) objArr[9], (CardView) objArr[7], (CardView) objArr[17], (ScrollView) objArr[19], (ActivityBaseIotDeviceDetailBottomBinding) objArr[10], (FrameLayout) objArr[20], (FrameLayout) objArr[0], (FrameLayout) objArr[3], (FrameLayout) objArr[6], (ImageView) objArr[16], (ImageView) objArr[1], (ImageView) objArr[12], (ImageView) objArr[4], (ImageView) objArr[15], (LinearLayout) objArr[13], (TPSmartRefreshLayout) objArr[18], (ScrollLayout) objArr[8], (TextView) objArr[5], (TextView) objArr[14], (TextView) objArr[2]);
        this.L = -1L;
        setContainedBinding(this.f25730b);
        this.f25731c.setTag(null);
        setContainedBinding(this.f25734f);
        this.f25736i.setTag(null);
        this.f25737k.setTag(null);
        this.f25738o.setTag(null);
        this.f25740q.setTag(null);
        this.f25742s.setTag(null);
        this.f25746y.setTag(null);
        this.f25747z.setTag(null);
        this.B.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
