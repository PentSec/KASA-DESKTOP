package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.ipcamera.widget.ScheduleWeekdayTextView;
import com.tplink.iot.viewmodel.ipcamera.setting.batterycamalarm.BatteryCamAlarmSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityBatteryCamAlarmSettingBindingImpl extends ActivityBatteryCamAlarmSettingBinding {

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25891v2 = null;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25892x2;

    @NonNull
    private final RelativeLayout V1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25893b2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25894i2;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private long f25895p2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25892x2 = sparseIntArray;
        sparseIntArray.put(R.id.rl_switch_show_on_live_view, 20);
        sparseIntArray.put(R.id.switch_alarm, 21);
        sparseIntArray.put(R.id.bat_cam_alarm_content, 22);
        sparseIntArray.put(R.id.bat_cam_alarm_type_title, 23);
        sparseIntArray.put(R.id.bat_cam_alarm_type_content, 24);
        sparseIntArray.put(R.id.bat_cam_alarm_siren_title, 25);
        sparseIntArray.put(R.id.bat_cam_alarm_duration_title, 26);
        sparseIntArray.put(R.id.bat_cam_alarm_duration_content, 27);
        sparseIntArray.put(R.id.bat_cam_trigger_hub_alarm_title, 28);
        sparseIntArray.put(R.id.bat_cam_trigger_hub_alarm_content, 29);
        sparseIntArray.put(R.id.alarm_schedule_divider_title, 30);
        sparseIntArray.put(R.id.bat_cam_alarm_setting_all_day_title, 31);
        sparseIntArray.put(R.id.bat_cam_all_day_check, 32);
        sparseIntArray.put(R.id.bat_cam_alarm_setting_in_day_title, 33);
        sparseIntArray.put(R.id.bat_cam_in_day_check, 34);
        sparseIntArray.put(R.id.bat_cam_alarm_setting_in_night_title, 35);
        sparseIntArray.put(R.id.bat_cam_in_night_check, 36);
        sparseIntArray.put(R.id.bat_cam_alarm_setting_custom_schedule_title, 37);
        sparseIntArray.put(R.id.bat_cam_custom_schedule_check, 38);
        sparseIntArray.put(R.id.time_text, 39);
    }

    public ActivityBatteryCamAlarmSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 40, f25891v2, f25892x2));
    }

    private boolean f(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25895p2 |= 1;
        }
        return true;
    }

    private boolean h(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25895p2 |= 512;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25895p2 |= 2;
        }
        return true;
    }

    private boolean j(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25895p2 |= 8;
        }
        return true;
    }

    private boolean l(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25895p2 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25895p2 |= 128;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25895p2 |= 16;
        }
        return true;
    }

    private boolean p(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25895p2 |= 256;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25895p2 |= 4;
        }
        return true;
    }

    private boolean s(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25895p2 |= 64;
        }
        return true;
    }

    private boolean t(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25895p2 |= 32;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityBatteryCamAlarmSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.M1 = onClickListener;
        synchronized (this) {
            this.f25895p2 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityBatteryCamAlarmSettingBinding
    public void e(@Nullable BatteryCamAlarmSettingsViewModel batteryCamAlarmSettingsViewModel) {
        this.f25889y1 = batteryCamAlarmSettingsViewModel;
        synchronized (this) {
            this.f25895p2 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0110 A[PHI: r2
  0x0110: PHI (r2v4 long) = (r2v3 long), (r2v17 long) binds: [B:71:0x00e8, B:84:0x010a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0117  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 755
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityBatteryCamAlarmSettingBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25895p2 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25895p2 = 8192L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return f((ObservableField) obj, i12);
            case 1:
                return i((ObservableBoolean) obj, i12);
            case 2:
                return q((ObservableBoolean) obj, i12);
            case 3:
                return j((ObservableInt) obj, i12);
            case 4:
                return o((ObservableBoolean) obj, i12);
            case 5:
                return t((ObservableField) obj, i12);
            case 6:
                return s((ObservableBoolean) obj, i12);
            case 7:
                return m((ObservableBoolean) obj, i12);
            case 8:
                return p((ObservableBoolean) obj, i12);
            case 9:
                return h((ObservableField) obj, i12);
            case 10:
                return l((ObservableField) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((BatteryCamAlarmSettingsViewModel) obj);
        }
        return true;
    }

    private ActivityBatteryCamAlarmSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 11, (TextView) objArr[30], (TextView) objArr[8], (LinearLayout) objArr[22], (TextView) objArr[27], (RelativeLayout) objArr[4], (TextView) objArr[26], (RelativeLayout) objArr[7], (TextView) objArr[31], (RelativeLayout) objArr[13], (TextView) objArr[37], (RelativeLayout) objArr[9], (TextView) objArr[10], (TextView) objArr[33], (RelativeLayout) objArr[11], (TextView) objArr[12], (TextView) objArr[35], (RelativeLayout) objArr[3], (TextView) objArr[25], (TextView) objArr[24], (RelativeLayout) objArr[2], (TextView) objArr[23], (ImageView) objArr[32], (ImageView) objArr[38], (ImageView) objArr[34], (ImageView) objArr[36], (RelativeLayout) objArr[5], (TextView) objArr[29], (TextView) objArr[28], (RelativeLayout) objArr[14], (TextView) objArr[16], (TextView) objArr[17], (TextView) objArr[15], (CameraLoadingView) objArr[19], (RelativeLayout) objArr[20], (TPSwitchCompat) objArr[21], (LinearLayout) objArr[39], (ScheduleWeekdayTextView) objArr[18]);
        this.f25895p2 = -1L;
        this.f25866b.setTag(null);
        this.f25870e.setTag(null);
        this.f25872g.setTag(null);
        this.f25875k.setTag(null);
        this.f25877p.setTag(null);
        this.f25880q.setTag(null);
        this.f25882s.setTag(null);
        this.f25883v.setTag(null);
        this.f25886x.setTag(null);
        this.A.setTag(null);
        this.P.setTag(null);
        this.X.setTag(null);
        this.Y.setTag(null);
        this.Z.setTag(null);
        this.f25878p0.setTag(null);
        this.f25867b1.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.V1 = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f25893b2 = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[6];
        this.f25894i2 = linearLayout2;
        linearLayout2.setTag(null);
        this.f25887x1.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
