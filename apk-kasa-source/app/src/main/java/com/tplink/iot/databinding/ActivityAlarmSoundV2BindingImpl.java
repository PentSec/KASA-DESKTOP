package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.ipcamera.setting.AlarmSoundViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAlarmSoundV2BindingImpl extends ActivityAlarmSoundV2Binding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Q = null;

    @Nullable
    private static final SparseIntArray W;

    @NonNull
    private final TextView I;

    @NonNull
    private final LinearLayoutCompat L;

    @NonNull
    private final RelativeLayout M;
    private long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        W = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 18);
        sparseIntArray.put(R.id.tv_title, 19);
        sparseIntArray.put(R.id.alert_default_text, 20);
        sparseIntArray.put(R.id.tv_custom, 21);
    }

    public ActivityAlarmSoundV2BindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 22, Q, W));
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 16;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 4;
        }
        return true;
    }

    private boolean j(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 8;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 1;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 2;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 32;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityAlarmSoundV2Binding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.B = onClickListener;
        synchronized (this) {
            this.P |= 128;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityAlarmSoundV2Binding
    public void e(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch) {
        this.H = onStopTrackingTouch;
        synchronized (this) {
            this.P |= 64;
        }
        notifyPropertyChanged(BR.stopTrackingListener);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bc  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 731
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityAlarmSoundV2BindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.ActivityAlarmSoundV2Binding
    public void f(@Nullable AlarmSoundViewModel alarmSoundViewModel) {
        this.A = alarmSoundViewModel;
        synchronized (this) {
            this.P |= 256;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.P != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.P = 512L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return l((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return m((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 == 3) {
            return j((ObservableInt) obj, i12);
        }
        if (i11 == 4) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return o((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (196 == i11) {
            e((SeekBarBindingAdapter.OnStopTrackingTouch) obj);
        } else if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            f((AlarmSoundViewModel) obj);
        }
        return true;
    }

    private ActivityAlarmSoundV2BindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (RelativeLayout) objArr[15], (ImageView) objArr[16], (TextView) objArr[17], (RecyclerView) objArr[14], (RelativeLayout) objArr[9], (RecyclerView) objArr[12], (RelativeLayout) objArr[7], (ImageView) objArr[10], (ImageView) objArr[8], (TextView) objArr[20], (LinearLayout) objArr[0], (SeekBar) objArr[6], (TextView) objArr[5], (TextView) objArr[3], (TextView) objArr[4], (Toolbar) objArr[18], (TextView) objArr[21], (TextView) objArr[11], (TextView) objArr[19]);
        this.P = -1L;
        this.f25508a.setTag(null);
        this.f25509b.setTag(null);
        this.f25510c.setTag(null);
        this.f25511d.setTag(null);
        this.f25512e.setTag(null);
        this.f25513f.setTag(null);
        this.f25514g.setTag(null);
        this.f25515i.setTag(null);
        this.f25516k.setTag(null);
        this.f25518p.setTag(null);
        TextView textView = (TextView) objArr[1];
        this.I = textView;
        textView.setTag(null);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArr[13];
        this.L = linearLayoutCompat;
        linearLayoutCompat.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[2];
        this.M = relativeLayout;
        relativeLayout.setTag(null);
        this.f25519q.setTag(null);
        this.f25520r.setTag(null);
        this.f25521s.setTag(null);
        this.f25522v.setTag(null);
        this.f25525y.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
