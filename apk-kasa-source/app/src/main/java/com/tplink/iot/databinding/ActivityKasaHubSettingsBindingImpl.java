package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.iot.devices.iothub.viewmodel.HubSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaHubSettingsBindingImpl extends ActivityKasaHubSettingsBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Y = null;

    @Nullable
    private static final SparseIntArray Z;

    @NonNull
    private final LinearLayout L;

    @NonNull
    private final LinearLayout M;

    @NonNull
    private final LinearLayout P;

    @NonNull
    private final LinearLayout Q;

    @NonNull
    private final View W;
    private long X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Z = sparseIntArray;
        sparseIntArray.put(R.id.item_name, 13);
        sparseIntArray.put(R.id.item_location, 14);
        sparseIntArray.put(R.id.item_led, 15);
        sparseIntArray.put(R.id.item_bind_to_matter, 16);
        sparseIntArray.put(R.id.item_user_manual, 17);
        sparseIntArray.put(R.id.item_device_info, 18);
        sparseIntArray.put(R.id.ll_content, 19);
        sparseIntArray.put(R.id.item_icon_hint, 20);
        sparseIntArray.put(R.id.right_arrow, 21);
        sparseIntArray.put(R.id.divider_user_manual, 22);
        sparseIntArray.put(R.id.tv_load_hint, 23);
        sparseIntArray.put(R.id.button_primary, 24);
        sparseIntArray.put(R.id.progress_indicator, 25);
    }

    public ActivityKasaHubSettingsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 26, Y, Z));
    }

    private boolean f(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 1;
        }
        return true;
    }

    private boolean h(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 4;
        }
        return true;
    }

    private boolean i(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 16;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 8;
        }
        return true;
    }

    private boolean l(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.X |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityKasaHubSettingsBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.H = onClickListener;
        synchronized (this) {
            this.X |= 64;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityKasaHubSettingsBinding
    public void e(@Nullable HubSettingsViewModel hubSettingsViewModel) {
        this.I = hubSettingsViewModel;
        synchronized (this) {
            this.X |= 32;
        }
        notifyPropertyChanged(BR.setting);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0092 A[PHI: r2
  0x0092: PHI (r2v3 long) = (r2v0 long), (r2v8 long) binds: [B:29:0x0063, B:43:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ef  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityKasaHubSettingsBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.X != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.X = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return l((LiveData) obj, i12);
        }
        if (i11 == 2) {
            return h((LiveData) obj, i12);
        }
        if (i11 == 3) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 != 4) {
            return false;
        }
        return i((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (181 == i11) {
            e((HubSettingsViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            d((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityKasaHubSettingsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (ButtonWithProgress) objArr[12], (TextViewPlus) objArr[24], (View) objArr[22], (ImageView) objArr[10], (ConstraintLayout) objArr[3], (View) objArr[16], (View) objArr[18], (ItemSettingLayout) objArr[8], (TextViewPlus) objArr[20], (View) objArr[15], (View) objArr[14], (ConstraintLayout) objArr[9], (View) objArr[13], (View) objArr[17], (LinearLayout) objArr[19], (ImageView) objArr[4], (CircularProgressView) objArr[25], (ImageView) objArr[21], (TextView) objArr[11], (TitleBarView) objArr[1], (TextView) objArr[23]);
        this.X = -1L;
        this.f27307a.setTag(null);
        this.f27310d.setTag(null);
        this.f27311e.setTag(null);
        this.f27314i.setTag(null);
        this.f27318q.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.L = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[2];
        this.M = linearLayout2;
        linearLayout2.setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArr[5];
        this.P = linearLayout3;
        linearLayout3.setTag(null);
        LinearLayout linearLayout4 = (LinearLayout) objArr[6];
        this.Q = linearLayout4;
        linearLayout4.setTag(null);
        View view2 = (View) objArr[7];
        this.W = view2;
        view2.setTag(null);
        this.f27322w.setTag(null);
        this.f27325z.setTag(null);
        this.A.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
