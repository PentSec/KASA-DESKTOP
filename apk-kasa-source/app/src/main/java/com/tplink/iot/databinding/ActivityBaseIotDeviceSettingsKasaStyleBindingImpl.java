package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devicecommon.viewmodel.IoTSettingsBaseViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.iot.widget.trv.ItemSettingLayout3;
import com.tplink.iot.widget.viewgroup.ItemInfoLayout;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityBaseIotDeviceSettingsKasaStyleBindingImpl extends ActivityBaseIotDeviceSettingsKasaStyleBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts A = null;

    @Nullable
    private static final SparseIntArray B;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25820y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f25821z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 10);
        sparseIntArray.put(R.id.fl_top_tip_ext, 11);
        sparseIntArray.put(R.id.right_arrow, 12);
        sparseIntArray.put(R.id.title_basics, 13);
        sparseIntArray.put(R.id.fl_feature_ext, 14);
        sparseIntArray.put(R.id.layout_group, 15);
    }

    public ActivityBaseIotDeviceSettingsKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, A, B));
    }

    private boolean f(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25821z |= 2;
        }
        return true;
    }

    private boolean h(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25821z |= 16;
        }
        return true;
    }

    private boolean i(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25821z |= 8;
        }
        return true;
    }

    private boolean j(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25821z |= 4;
        }
        return true;
    }

    private boolean l(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25821z |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityBaseIotDeviceSettingsKasaStyleBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f25818w = onClickListener;
        synchronized (this) {
            this.f25821z |= 64;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityBaseIotDeviceSettingsKasaStyleBinding
    public void e(@Nullable IoTSettingsBaseViewModel ioTSettingsBaseViewModel) {
        this.f25819x = ioTSettingsBaseViewModel;
        synchronized (this) {
            this.f25821z |= 32;
        }
        notifyPropertyChanged(BR.setting);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d1  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityBaseIotDeviceSettingsKasaStyleBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25821z != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25821z = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return l((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return f((LiveData) obj, i12);
        }
        if (i11 == 2) {
            return j((LiveData) obj, i12);
        }
        if (i11 == 3) {
            return i((LiveData) obj, i12);
        }
        if (i11 != 4) {
            return false;
        }
        return h((LiveData) obj, i12);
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

    private ActivityBaseIotDeviceSettingsKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (Button) objArr[9], (FrameLayout) objArr[14], (FrameLayout) objArr[11], (ImageView) objArr[3], (ConstraintLayout) objArr[1], (ItemSettingLayout2) objArr[7], (ItemSettingLayout3) objArr[8], (ItemSettingLayout2) objArr[6], (ItemSettingLayout2) objArr[4], (TextView) objArr[2], (ItemInfoLayout) objArr[5], (LinearLayout) objArr[15], (LinearLayout) objArr[10], (ImageView) objArr[12], (TextViewPlus) objArr[13]);
        this.f25821z = -1L;
        this.f25803a.setTag(null);
        this.f25806d.setTag(null);
        this.f25807e.setTag(null);
        this.f25808f.setTag(null);
        this.f25809g.setTag(null);
        this.f25810i.setTag(null);
        this.f25811k.setTag(null);
        this.f25812o.setTag(null);
        this.f25813p.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f25820y = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
