package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.material.card.MaterialCardView;
import com.tplink.iot.viewmodel.cloudvideo.CloudVideoViewModel;
import com.tplink.iot.viewmodel.ipcamera.setting.detection.DetectionSettingsViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;
import com.tplink.libtpcontrols.TPCircleMaskView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityTapoCareFunctionBindingImpl extends ActivityTapoCareFunctionBinding {

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30086x2 = null;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30087y2;

    @NonNull
    private final LinearLayout V1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @NonNull
    private final TextView f30088b2;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    @NonNull
    private final TextView f30089i2;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @NonNull
    private final TextView f30090p2;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private long f30091v2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30087y2 = sparseIntArray;
        sparseIntArray.put(R.id.mtb, 17);
        sparseIntArray.put(R.id.mtb_title, 18);
        sparseIntArray.put(R.id.tv_has_subscribed, 19);
        sparseIntArray.put(R.id.tapo_care_card, 20);
        sparseIntArray.put(R.id.free_member_card, 21);
        sparseIntArray.put(R.id.account_icon, 22);
        sparseIntArray.put(R.id.tv_free_member_info, 23);
        sparseIntArray.put(R.id.tv_nickname, 24);
        sparseIntArray.put(R.id.tv_email, 25);
        sparseIntArray.put(R.id.tv_update_order, 26);
        sparseIntArray.put(R.id.tv_remain_time_title, 27);
        sparseIntArray.put(R.id.tv_tapo_care_trial, 28);
        sparseIntArray.put(R.id.tv_subscribed_description, 29);
        sparseIntArray.put(R.id.ai_function_container, 30);
        sparseIntArray.put(R.id.video_summary_title, 31);
        sparseIntArray.put(R.id.tv_video_summary_beta, 32);
        sparseIntArray.put(R.id.weekly_report_title, 33);
        sparseIntArray.put(R.id.tv_weekly_report_beta, 34);
        sparseIntArray.put(R.id.tv_weekly_report_switch, 35);
        sparseIntArray.put(R.id.loading_view, 36);
    }

    public ActivityTapoCareFunctionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 37, f30086x2, f30087y2));
    }

    private boolean A(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30091v2 |= 8;
        }
        return true;
    }

    private boolean B(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30091v2 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        return true;
    }

    private boolean l(ObservableField<Boolean> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30091v2 |= 512;
        }
        return true;
    }

    private boolean m(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30091v2 |= 256;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30091v2 |= 4;
        }
        return true;
    }

    private boolean p(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30091v2 |= 16;
        }
        return true;
    }

    private boolean q(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30091v2 |= 2;
        }
        return true;
    }

    private boolean s(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30091v2 |= 1;
        }
        return true;
    }

    private boolean t(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30091v2 |= 128;
        }
        return true;
    }

    private boolean u(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30091v2 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean v(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30091v2 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean w(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30091v2 |= 32;
        }
        return true;
    }

    private boolean x(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30091v2 |= 8192;
        }
        return true;
    }

    private boolean y(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30091v2 |= 64;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityTapoCareFunctionBinding
    public void d(@Nullable CloudVideoViewModel cloudVideoViewModel) {
        this.f30084y1 = cloudVideoViewModel;
        synchronized (this) {
            this.f30091v2 |= 16384;
        }
        notifyPropertyChanged(28);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityTapoCareFunctionBinding
    public void e(@Nullable DetectionSettingsViewModel detectionSettingsViewModel) {
        this.f30082x1 = detectionSettingsViewModel;
        synchronized (this) {
            this.f30091v2 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        notifyPropertyChanged(36);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:253:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0149  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 989
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityTapoCareFunctionBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.ActivityTapoCareFunctionBinding
    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f30069i1 = onClickListener;
        synchronized (this) {
            this.f30091v2 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityTapoCareFunctionBinding
    public void h(@Nullable ObservableField<String> observableField) {
        updateRegistration(6, observableField);
        this.f30074p1 = observableField;
        synchronized (this) {
            this.f30091v2 |= 64;
        }
        notifyPropertyChanged(BR.richNotificationStatus);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30091v2 != 0;
        }
    }

    @Override // com.tplink.iot.databinding.ActivityTapoCareFunctionBinding
    public void i(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(3, observableBoolean);
        this.M1 = observableBoolean;
        synchronized (this) {
            this.f30091v2 |= 8;
        }
        notifyPropertyChanged(BR.specialFunctionVisiable);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30091v2 = PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityTapoCareFunctionBinding
    public void j(@Nullable ObservableField<String> observableField) {
        updateRegistration(12, observableField);
        this.f30079v1 = observableField;
        synchronized (this) {
            this.f30091v2 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        notifyPropertyChanged(BR.weeklyReportStatus);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return s((ObservableBoolean) obj, i12);
            case 1:
                return q((ObservableField) obj, i12);
            case 2:
                return o((ObservableBoolean) obj, i12);
            case 3:
                return A((ObservableBoolean) obj, i12);
            case 4:
                return p((ObservableBoolean) obj, i12);
            case 5:
                return w((ObservableBoolean) obj, i12);
            case 6:
                return y((ObservableField) obj, i12);
            case 7:
                return t((ObservableField) obj, i12);
            case 8:
                return m((ObservableField) obj, i12);
            case 9:
                return l((ObservableField) obj, i12);
            case 10:
                return u((ObservableBoolean) obj, i12);
            case 11:
                return v((ObservableField) obj, i12);
            case 12:
                return B((ObservableField) obj, i12);
            case 13:
                return x((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (28 == i11) {
            d((CloudVideoViewModel) obj);
        } else if (125 == i11) {
            f((View.OnClickListener) obj);
        } else if (190 == i11) {
            i((ObservableBoolean) obj);
        } else if (174 == i11) {
            h((ObservableField) obj);
        } else if (36 == i11) {
            e((DetectionSettingsViewModel) obj);
        } else {
            if (230 != i11) {
                return false;
            }
            j((ObservableField) obj);
        }
        return true;
    }

    private ActivityTapoCareFunctionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 14, (TPCircleMaskView) objArr[22], (TextView) objArr[10], (LinearLayout) objArr[30], (ConstraintLayout) objArr[13], (ItemSettingLayout) objArr[11], (ConstraintLayout) objArr[16], (ConstraintLayout) objArr[14], (ConstraintLayout) objArr[21], (CameraLoadingView) objArr[36], (Toolbar) objArr[17], (TextView) objArr[18], (TextView) objArr[12], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[8], (MaterialCardView) objArr[20], (ConstraintLayout) objArr[6], (TextView) objArr[5], (TextView) objArr[25], (TextView) objArr[23], (TextView) objArr[9], (TextView) objArr[19], (TextView) objArr[24], (TextView) objArr[3], (TextView) objArr[27], (TextView) objArr[2], (TextView) objArr[29], (TextView) objArr[28], (TextView) objArr[26], (TextView) objArr[32], (TextView) objArr[34], (TextView) objArr[35], (TextView) objArr[31], (TextView) objArr[33]);
        this.f30091v2 = -1L;
        this.f30061b.setTag(null);
        this.f30064d.setTag(null);
        this.f30065e.setTag(null);
        this.f30066f.setTag(null);
        this.f30067g.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.V1 = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[15];
        this.f30088b2 = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) objArr[4];
        this.f30089i2 = textView2;
        textView2.setTag(null);
        TextView textView3 = (TextView) objArr[7];
        this.f30090p2 = textView3;
        textView3.setTag(null);
        this.f30075q.setTag(null);
        this.f30076r.setTag(null);
        this.f30077s.setTag(null);
        this.f30080w.setTag(null);
        this.f30081x.setTag(null);
        this.A.setTag(null);
        this.I.setTag(null);
        this.M.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
