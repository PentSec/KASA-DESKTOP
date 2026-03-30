package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityBaseIotDeviceSettingsBindingImpl extends ActivityBaseIotDeviceSettingsBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts P = null;

    @Nullable
    private static final SparseIntArray Q;

    @NonNull
    private final LinearLayout L;
    private long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 11);
        sparseIntArray.put(R.id.fl_top_tip_ext, 12);
        sparseIntArray.put(R.id.item_icon_hint, 13);
        sparseIntArray.put(R.id.right_arrow, 14);
        sparseIntArray.put(R.id.feature_ext_divider, 15);
        sparseIntArray.put(R.id.fl_feature_ext, 16);
        sparseIntArray.put(R.id.feature_ext_bottom_divider, 17);
        sparseIntArray.put(R.id.layout_group, 18);
        sparseIntArray.put(R.id.right_arrow_device_info, 19);
        sparseIntArray.put(R.id.other_ext_divider, 20);
        sparseIntArray.put(R.id.fl_other_ext, 21);
    }

    public ActivityBaseIotDeviceSettingsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 22, P, Q));
    }

    private boolean f(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 1;
        }
        return true;
    }

    private boolean h(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 128;
        }
        return true;
    }

    private boolean i(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 4;
        }
        return true;
    }

    private boolean j(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 16;
        }
        return true;
    }

    private boolean l(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 8;
        }
        return true;
    }

    private boolean m(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 2;
        }
        return true;
    }

    private boolean o(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 32;
        }
        return true;
    }

    private boolean p(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 64;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityBaseIotDeviceSettingsBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.H = onClickListener;
        synchronized (this) {
            this.M |= 512;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityBaseIotDeviceSettingsBinding
    public void e(@Nullable IoTSettingsBaseViewModel ioTSettingsBaseViewModel) {
        this.I = ioTSettingsBaseViewModel;
        synchronized (this) {
            this.M |= 256;
        }
        notifyPropertyChanged(BR.setting);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013a  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 569
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityBaseIotDeviceSettingsBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.M != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.M = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return f((LiveData) obj, i12);
            case 1:
                return m((LiveData) obj, i12);
            case 2:
                return i((LiveData) obj, i12);
            case 3:
                return l((LiveData) obj, i12);
            case 4:
                return j((LiveData) obj, i12);
            case 5:
                return o((LiveData) obj, i12);
            case 6:
                return p((LiveData) obj, i12);
            case 7:
                return h((LiveData) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (181 == i11) {
            e((IoTSettingsBaseViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            d((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityBaseIotDeviceSettingsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 8, (Button) objArr[10], (View) objArr[17], (View) objArr[15], (FrameLayout) objArr[16], (FrameLayout) objArr[21], (FrameLayout) objArr[12], (ConstraintLayout) objArr[1], (RelativeLayout) objArr[8], (ItemSettingLayout) objArr[9], (ItemSettingLayout) objArr[7], (TextView) objArr[13], (ItemInfoLayout) objArr[6], (ItemSettingLayout) objArr[4], (ItemSettingLayout) objArr[3], (ItemInfoLayout) objArr[5], (LinearLayout) objArr[18], (LinearLayout) objArr[11], (View) objArr[20], (ImageView) objArr[2], (ImageView) objArr[14], (ImageView) objArr[19]);
        this.M = -1L;
        this.f25784a.setTag(null);
        this.f25790g.setTag(null);
        this.f25791i.setTag(null);
        this.f25792k.setTag(null);
        this.f25793o.setTag(null);
        this.f25795q.setTag(null);
        this.f25796r.setTag(null);
        this.f25797s.setTag(null);
        this.f25798v.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.L = linearLayout;
        linearLayout.setTag(null);
        this.f25802z.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
