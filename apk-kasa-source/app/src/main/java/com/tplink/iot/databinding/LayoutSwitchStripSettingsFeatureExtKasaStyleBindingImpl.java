package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devices.switchstrip.viewmodel.SwitchStripSettingsViewModel;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutSwitchStripSettingsFeatureExtKasaStyleBindingImpl extends LayoutSwitchStripSettingsFeatureExtKasaStyleBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38196w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38197x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final LinearLayout f38198s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f38199v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38197x = sparseIntArray;
        sparseIntArray.put(R.id.rv_switch, 10);
        sparseIntArray.put(R.id.title_basics, 11);
    }

    public LayoutSwitchStripSettingsFeatureExtKasaStyleBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f38196w, f38197x));
    }

    private boolean d(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38199v |= 128;
        }
        return true;
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38199v |= 16;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38199v |= 8;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38199v |= 1;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38199v |= 32;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38199v |= 2;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38199v |= 4;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38199v |= 64;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0125  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutSwitchStripSettingsFeatureExtKasaStyleBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38199v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38199v = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        requestRebind();
    }

    public void o(@Nullable View.OnClickListener onClickListener) {
        this.f38194q = onClickListener;
        synchronized (this) {
            this.f38199v |= 512;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return h((ObservableBoolean) obj, i12);
            case 1:
                return j((ObservableBoolean) obj, i12);
            case 2:
                return l((ObservableBoolean) obj, i12);
            case 3:
                return f((ObservableBoolean) obj, i12);
            case 4:
                return e((ObservableBoolean) obj, i12);
            case 5:
                return i((ObservableBoolean) obj, i12);
            case 6:
                return m((ObservableBoolean) obj, i12);
            case 7:
                return d((LiveData) obj, i12);
            default:
                return false;
        }
    }

    public void p(@Nullable SwitchStripSettingsViewModel switchStripSettingsViewModel) {
        this.f38195r = switchStripSettingsViewModel;
        synchronized (this) {
            this.f38199v |= 256;
        }
        notifyPropertyChanged(BR.setting);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (181 == i11) {
            p((SwitchStripSettingsViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            o((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutSwitchStripSettingsFeatureExtKasaStyleBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 8, (ItemSettingLayout2) objArr[2], (ItemSettingLayout2) objArr[3], (ItemSettingLayout2) objArr[5], (ItemSettingLayout2) objArr[8], (ItemSettingLayout2) objArr[7], (ItemSettingLayout2) objArr[6], (ItemSettingLayout2) objArr[4], (ItemSettingLayout2) objArr[9], (ItemSettingLayout2) objArr[1], (RecyclerView) objArr[10], (TextViewPlus) objArr[11]);
        this.f38199v = -1L;
        this.f38183a.setTag(null);
        this.f38184b.setTag(null);
        this.f38185c.setTag(null);
        this.f38186d.setTag(null);
        this.f38187e.setTag(null);
        this.f38188f.setTag(null);
        this.f38189g.setTag(null);
        this.f38190i.setTag(null);
        this.f38191k.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f38198s = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
