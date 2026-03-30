package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.view.ipcamera.widget.ScheduleWeekdayTextView;
import com.tplink.iot.viewmodel.ipcamera.setting.MsgPushViewModel;
import com.tplink.iot.widget.NoninteractiveCheckBox;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.ItemSettingLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityMsgPushBindingImpl extends ActivityMsgPushBinding {

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28387x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28388y1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28389b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28390i1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f28391p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28392p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private long f28393v1;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(33);
        f28387x1 = includedLayouts;
        includedLayouts.setIncludes(1, new String[]{"layout_me_notification_switch_close_tips"}, new int[]{19}, new int[]{R.layout.layout_me_notification_switch_close_tips});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28388y1 = sparseIntArray;
        sparseIntArray.put(R.id.toolbar_divider, 20);
        sparseIntArray.put(R.id.notification_setting, 21);
        sparseIntArray.put(R.id.schedule_mode, 22);
        sparseIntArray.put(R.id.always_item, 23);
        sparseIntArray.put(R.id.iv_always_selected, 24);
        sparseIntArray.put(R.id.iv_day_selected, 25);
        sparseIntArray.put(R.id.only_night_item, 26);
        sparseIntArray.put(R.id.iv_night_selected, 27);
        sparseIntArray.put(R.id.custom_item, 28);
        sparseIntArray.put(R.id.tv_custom, 29);
        sparseIntArray.put(R.id.iv_custom_selected, 30);
        sparseIntArray.put(R.id.time_text, 31);
        sparseIntArray.put(R.id.loading_view_msg_push, 32);
    }

    public ActivityMsgPushBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 33, f28387x1, f28388y1));
    }

    private boolean f(LayoutMeNotificationSwitchCloseTipsBinding layoutMeNotificationSwitchCloseTipsBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28393v1 |= 8;
        }
        return true;
    }

    private boolean h(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28393v1 |= 4;
        }
        return true;
    }

    private boolean i(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28393v1 |= 512;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28393v1 |= 2;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28393v1 |= 256;
        }
        return true;
    }

    private boolean m(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28393v1 |= 32;
        }
        return true;
    }

    private boolean o(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28393v1 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        return true;
    }

    private boolean p(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28393v1 |= 1;
        }
        return true;
    }

    private boolean q(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28393v1 |= 64;
        }
        return true;
    }

    private boolean s(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28393v1 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        return true;
    }

    private boolean t(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28393v1 |= 128;
        }
        return true;
    }

    private boolean u(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28393v1 |= 16;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityMsgPushBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.Y = onClickListener;
        synchronized (this) {
            this.f28393v1 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityMsgPushBinding
    public void e(@Nullable MsgPushViewModel msgPushViewModel) {
        this.Z = msgPushViewModel;
        synchronized (this) {
            this.f28393v1 |= 8192;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010a A[PHI: r2
  0x010a: PHI (r2v4 long) = (r2v3 long), (r2v6 long) binds: [B:70:0x00e2, B:83:0x0104] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0130  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 602
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityMsgPushBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f28393v1 != 0) {
                return true;
            }
            return this.f28369b.hasPendingBindings();
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28393v1 = 16384L;
        }
        this.f28369b.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        switch (i11) {
            case 0:
                return p((ObservableField) obj, i12);
            case 1:
                return j((ObservableBoolean) obj, i12);
            case 2:
                return h((ObservableInt) obj, i12);
            case 3:
                return f((LayoutMeNotificationSwitchCloseTipsBinding) obj, i12);
            case 4:
                return u((ObservableField) obj, i12);
            case 5:
                return m((ObservableBoolean) obj, i12);
            case 6:
                return q((ObservableBoolean) obj, i12);
            case 7:
                return t((ObservableBoolean) obj, i12);
            case 8:
                return l((ObservableBoolean) obj, i12);
            case 9:
                return i((ObservableField) obj, i12);
            case 10:
                return o((ObservableField) obj, i12);
            case 11:
                return s((ObservableBoolean) obj, i12);
            default:
                return false;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f28369b.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((MsgPushViewModel) obj);
        }
        return true;
    }

    private ActivityMsgPushBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 12, (TextView) objArr[23], (LayoutMeNotificationSwitchCloseTipsBinding) objArr[19], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[13], (ConstraintLayout) objArr[8], (ConstraintLayout) objArr[11], (TextView) objArr[28], (RelativeLayout) objArr[14], (ItemSettingLayout) objArr[4], (TextView) objArr[16], (TextView) objArr[17], (TextView) objArr[15], (ImageView) objArr[24], (ImageView) objArr[30], (ImageView) objArr[25], (ImageView) objArr[27], (CameraLoadingView) objArr[32], (LinearLayout) objArr[21], (CheckBox) objArr[2], (TextView) objArr[9], (TextView) objArr[26], (NoninteractiveCheckBox) objArr[6], (LinearLayout) objArr[22], (LinearLayout) objArr[31], (View) objArr[20], (TextView) objArr[29], (TextView) objArr[10], (TextView) objArr[12], (ScheduleWeekdayTextView) objArr[18]);
        this.f28393v1 = -1L;
        setContainedBinding(this.f28369b);
        this.f28370c.setTag(null);
        this.f28371d.setTag(null);
        this.f28372e.setTag(null);
        this.f28373f.setTag(null);
        this.f28375i.setTag(null);
        this.f28376k.setTag(null);
        this.f28377o.setTag(null);
        this.f28378p.setTag(null);
        this.f28379q.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f28391p0 = relativeLayout;
        relativeLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.f28389b1 = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[3];
        this.f28390i1 = linearLayout2;
        linearLayout2.setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArr[5];
        this.f28392p1 = linearLayout3;
        linearLayout3.setTag(null);
        this.f28386z.setTag(null);
        this.A.setTag(null);
        this.H.setTag(null);
        this.Q.setTag(null);
        this.W.setTag(null);
        this.X.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
