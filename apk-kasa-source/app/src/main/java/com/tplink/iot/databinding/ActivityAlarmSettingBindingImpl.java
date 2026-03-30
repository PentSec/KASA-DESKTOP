package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.ipcamera.widget.ScheduleWeekdayTextView;
import com.tplink.iot.viewmodel.ipcamera.setting.AlarmSettingViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAlarmSettingBindingImpl extends ActivityAlarmSettingBinding {

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25493i2 = null;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25494p2;

    @NonNull
    private final LinearLayout M1;
    private InverseBindingListener V1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private long f25495b2;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25496x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @NonNull
    private final View f25497y1;

    class a implements InverseBindingListener {
        a() {
        }

        @Override // androidx.databinding.InverseBindingListener
        public void onChange() {
            boolean zIsChecked = ActivityAlarmSettingBindingImpl.this.f25476g.isChecked();
            AlarmSettingViewModel alarmSettingViewModel = ActivityAlarmSettingBindingImpl.this.f25488v1;
            if (alarmSettingViewModel != null) {
                ObservableBoolean observableBoolean = alarmSettingViewModel.f59749d;
                if (observableBoolean != null) {
                    observableBoolean.set(zIsChecked);
                }
            }
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25494p2 = sparseIntArray;
        sparseIntArray.put(R.id.toolbar_divider, 27);
        sparseIntArray.put(R.id.type_title_v1, 28);
        sparseIntArray.put(R.id.sound_title_v1, 29);
        sparseIntArray.put(R.id.type_title_v2, 30);
        sparseIntArray.put(R.id.type_title, 31);
        sparseIntArray.put(R.id.alarm_duration_title, 32);
        sparseIntArray.put(R.id.alarm_type_title, 33);
        sparseIntArray.put(R.id.schedule_mode, 34);
        sparseIntArray.put(R.id.all_day_content, 35);
        sparseIntArray.put(R.id.time_text, 36);
    }

    public ActivityAlarmSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 37, f25493i2, f25494p2));
    }

    private boolean A(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= 32;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= 128;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= 8;
        }
        return true;
    }

    private boolean j(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= 16;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= 2;
        }
        return true;
    }

    private boolean o(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean p(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= 256;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= 8192;
        }
        return true;
    }

    private boolean s(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= 16384;
        }
        return true;
    }

    private boolean t(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= 4;
        }
        return true;
    }

    private boolean u(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean v(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean w(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= 64;
        }
        return true;
    }

    private boolean x(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= 512;
        }
        return true;
    }

    private boolean y(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f25495b2 |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityAlarmSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f25483p1 = onClickListener;
        synchronized (this) {
            this.f25495b2 |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityAlarmSettingBinding
    public void e(@Nullable AlarmSettingViewModel alarmSettingViewModel) {
        this.f25488v1 = alarmSettingViewModel;
        synchronized (this) {
            this.f25495b2 |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:340:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011a  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 1329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityAlarmSettingBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25495b2 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25495b2 = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return y((ObservableField) obj, i12);
            case 1:
                return m((ObservableBoolean) obj, i12);
            case 2:
                return t((ObservableInt) obj, i12);
            case 3:
                return i((ObservableBoolean) obj, i12);
            case 4:
                return l((ObservableBoolean) obj, i12);
            case 5:
                return A((ObservableField) obj, i12);
            case 6:
                return w((ObservableField) obj, i12);
            case 7:
                return f((ObservableBoolean) obj, i12);
            case 8:
                return p((ObservableBoolean) obj, i12);
            case 9:
                return x((ObservableBoolean) obj, i12);
            case 10:
                return v((ObservableBoolean) obj, i12);
            case 11:
                return u((ObservableField) obj, i12);
            case 12:
                return o((ObservableField) obj, i12);
            case 13:
                return q((ObservableBoolean) obj, i12);
            case 14:
                return s((ObservableField) obj, i12);
            case 15:
                return j((ObservableField) obj, i12);
            case 16:
                return h((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((AlarmSettingViewModel) obj);
        }
        return true;
    }

    private ActivityAlarmSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 17, (RelativeLayout) objArr[3], (LinearLayout) objArr[8], (RelativeLayout) objArr[13], (TextView) objArr[14], (TextView) objArr[32], (RelativeLayout) objArr[15], (CheckBox) objArr[1], (TextView) objArr[33], (RelativeLayout) objArr[4], (RelativeLayout) objArr[9], (TextView) objArr[35], (RadioButton) objArr[16], (RadioButton) objArr[21], (TextView) objArr[18], (RadioButton) objArr[17], (RelativeLayout) objArr[22], (TextView) objArr[24], (TextView) objArr[25], (TextView) objArr[23], (TextView) objArr[20], (RadioButton) objArr[19], (RelativeLayout) objArr[12], (RadioGroup) objArr[34], (TextView) objArr[7], (TextView) objArr[29], (RelativeLayout) objArr[6], (LinearLayout) objArr[36], (View) objArr[27], (TextView) objArr[5], (TextView) objArr[10], (TextView) objArr[31], (TextView) objArr[28], (TextView) objArr[30], (ScheduleWeekdayTextView) objArr[26]);
        this.V1 = new a();
        this.f25495b2 = -1L;
        this.f25469a.setTag(null);
        this.f25470b.setTag(null);
        this.f25472c.setTag(null);
        this.f25473d.setTag(null);
        this.f25475f.setTag(null);
        this.f25476g.setTag(null);
        this.f25479k.setTag(null);
        this.f25480o.setTag(null);
        this.f25484q.setTag(null);
        this.f25485r.setTag(null);
        this.f25486s.setTag(null);
        this.f25487v.setTag(null);
        this.f25489w.setTag(null);
        this.f25490x.setTag(null);
        this.f25491y.setTag(null);
        this.f25492z.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f25496x1 = linearLayout;
        linearLayout.setTag(null);
        View view2 = (View) objArr[11];
        this.f25497y1 = view2;
        view2.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[2];
        this.M1 = linearLayout2;
        linearLayout2.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.H.setTag(null);
        this.L.setTag(null);
        this.P.setTag(null);
        this.X.setTag(null);
        this.Y.setTag(null);
        this.f25478i1.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
