package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.InnerTimePicker;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotScheduleDetailBindingImpl extends ActivityRobotScheduleDetailBinding {

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f29452n4;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f29453o4;

    @NonNull
    private final ConstraintLayout V2;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private long f29454m4;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29455p3;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29456v3;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(39);
        f29452n4 = includedLayouts;
        includedLayouts.setIncludes(4, new String[]{"layout_robot_schedule_clean_config"}, new int[]{16}, new int[]{R.layout.layout_robot_schedule_clean_config});
        includedLayouts.setIncludes(6, new String[]{"layout_robot_schedule_clean_config"}, new int[]{17}, new int[]{R.layout.layout_robot_schedule_clean_config});
        SparseIntArray sparseIntArray = new SparseIntArray();
        f29453o4 = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 18);
        sparseIntArray.put(R.id.layout_schedule_time, 19);
        sparseIntArray.put(R.id.tv_time, 20);
        sparseIntArray.put(R.id.bottom_divider, 21);
        sparseIntArray.put(R.id.view_select_time, 22);
        sparseIntArray.put(R.id.layout_repeat_right, 23);
        sparseIntArray.put(R.id.tv_repeat_right, 24);
        sparseIntArray.put(R.id.iv_repeat_right_arrow, 25);
        sparseIntArray.put(R.id.tv_cleaning_preference_label, 26);
        sparseIntArray.put(R.id.iv_cleaning_preference_right_arrow, 27);
        sparseIntArray.put(R.id.tv_cleaning_preference_label_e1, 28);
        sparseIntArray.put(R.id.iv_cleaning_preference_right_arrow_e1, 29);
        sparseIntArray.put(R.id.iv_clean_number, 30);
        sparseIntArray.put(R.id.iv_suction_level, 31);
        sparseIntArray.put(R.id.item_alarm_min, 32);
        sparseIntArray.put(R.id.tv_alarm_min_msg, 33);
        sparseIntArray.put(R.id.tv_repeat_title, 34);
        sparseIntArray.put(R.id.layout_picker, 35);
        sparseIntArray.put(R.id.weekday_picker_view, 36);
        sparseIntArray.put(R.id.tv_weekday_description, 37);
        sparseIntArray.put(R.id.live_loading_view, 38);
    }

    public ActivityRobotScheduleDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 39, f29452n4, f29453o4));
    }

    private boolean q(LayoutRobotScheduleCleanConfigBinding layoutRobotScheduleCleanConfigBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29454m4 |= 2;
        }
        return true;
    }

    private boolean s(LayoutRobotScheduleCleanConfigBinding layoutRobotScheduleCleanConfigBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29454m4 |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityRobotScheduleDetailBinding
    public void d(@Nullable Integer num) {
        this.f29431i2 = num;
        synchronized (this) {
            this.f29454m4 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        notifyPropertyChanged(20);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotScheduleDetailBinding
    public void e(@Nullable String str) {
        this.f29443v2 = str;
        synchronized (this) {
            this.f29454m4 |= 64;
        }
        notifyPropertyChanged(21);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0196 A[PHI: r2
  0x0196: PHI (r2v11 long) = (r2v10 long), (r2v16 long) binds: [B:97:0x0179, B:107:0x0190] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b6 A[PHI: r2
  0x01b6: PHI (r2v13 long) = (r2v12 long), (r2v14 long) binds: [B:112:0x019c, B:121:0x01b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013c A[PHI: r2
  0x013c: PHI (r2v4 long) = (r2v3 long), (r2v20 long) binds: [B:69:0x0123, B:76:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0173 A[PHI: r2
  0x0173: PHI (r2v9 long) = (r2v5 long), (r2v18 long) binds: [B:83:0x0153, B:92:0x016d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017b  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityRobotScheduleDetailBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.ActivityRobotScheduleDetailBinding
    public void f(@Nullable String str) {
        this.f29437p2 = str;
        synchronized (this) {
            this.f29454m4 |= 16;
        }
        notifyPropertyChanged(22);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotScheduleDetailBinding
    public void h(@Nullable String str) {
        this.f29423b2 = str;
        synchronized (this) {
            this.f29454m4 |= 4;
        }
        notifyPropertyChanged(64);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.f29454m4 != 0) {
                return true;
            }
            return this.f29433o.hasPendingBindings() || this.f29451z.hasPendingBindings();
        }
    }

    @Override // com.tplink.iot.databinding.ActivityRobotScheduleDetailBinding
    public void i(@Nullable Boolean bool) {
        this.M1 = bool;
        synchronized (this) {
            this.f29454m4 |= 8;
        }
        notifyPropertyChanged(108);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29454m4 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        this.f29433o.invalidateAll();
        this.f29451z.invalidateAll();
        requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotScheduleDetailBinding
    public void j(@Nullable String str) {
        this.f29447x2 = str;
        synchronized (this) {
            this.f29454m4 |= 512;
        }
        notifyPropertyChanged(BR.mapName);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotScheduleDetailBinding
    public void l(@Nullable Boolean bool) {
        this.f29450y2 = bool;
        synchronized (this) {
            this.f29454m4 |= 128;
        }
        notifyPropertyChanged(BR.mapNameVisible);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotScheduleDetailBinding
    public void m(@Nullable Boolean bool) {
        this.V1 = bool;
        synchronized (this) {
            this.f29454m4 |= 32;
        }
        notifyPropertyChanged(BR.mapValid);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotScheduleDetailBinding
    public void o(@Nullable View.OnClickListener onClickListener) {
        this.f29446x1 = onClickListener;
        synchronized (this) {
            this.f29454m4 |= 256;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return s((LayoutRobotScheduleCleanConfigBinding) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return q((LayoutRobotScheduleCleanConfigBinding) obj, i12);
    }

    @Override // com.tplink.iot.databinding.ActivityRobotScheduleDetailBinding
    public void p(@Nullable Boolean bool) {
        this.f29449y1 = bool;
        synchronized (this) {
            this.f29454m4 |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        }
        notifyPropertyChanged(BR.supportMap);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f29433o.setLifecycleOwner(lifecycleOwner);
        this.f29451z.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (64 == i11) {
            h((String) obj);
        } else if (108 == i11) {
            i((Boolean) obj);
        } else if (22 == i11) {
            f((String) obj);
        } else if (138 == i11) {
            m((Boolean) obj);
        } else if (21 == i11) {
            e((String) obj);
        } else if (136 == i11) {
            l((Boolean) obj);
        } else if (151 == i11) {
            o((View.OnClickListener) obj);
        } else if (135 == i11) {
            j((String) obj);
        } else if (202 == i11) {
            p((Boolean) obj);
        } else {
            if (20 != i11) {
                return false;
            }
            d((Integer) obj);
        }
        return true;
    }

    private ActivityRobotScheduleDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (View) objArr[21], (ItemSettingLayoutNew) objArr[32], (AppCompatImageView) objArr[30], (AppCompatImageView) objArr[27], (AppCompatImageView) objArr[29], (AppCompatImageView) objArr[25], (AppCompatImageView) objArr[31], (AppCompatImageView) objArr[14], (FrameLayout) objArr[15], (LayoutRobotScheduleCleanConfigBinding) objArr[16], (FrameLayout) objArr[11], (LinearLayout) objArr[13], (FrameLayout) objArr[3], (FrameLayout) objArr[5], (FrameLayout) objArr[35], (FrameLayout) objArr[2], (ConstraintLayout) objArr[23], (LinearLayout) objArr[19], (LayoutRobotScheduleCleanConfigBinding) objArr[17], (FrameLayout) objArr[1], (ToolBar) objArr[18], (CameraLoadingView) objArr[38], (AppCompatTextView) objArr[12], (AppCompatTextView) objArr[33], (AppCompatTextView) objArr[8], (AppCompatTextView) objArr[10], (AppCompatTextView) objArr[26], (AppCompatTextView) objArr[28], (AppCompatTextView) objArr[7], (AppCompatTextView) objArr[24], (AppCompatTextView) objArr[34], (AppCompatTextView) objArr[20], (AppCompatTextView) objArr[37], (View) objArr[9], (InnerTimePicker) objArr[22], (WeekdayPickerView) objArr[36]);
        this.f29454m4 = -1L;
        this.f29429i.setTag(null);
        this.f29432k.setTag(null);
        setContainedBinding(this.f29433o);
        this.f29434p.setTag(null);
        this.f29438q.setTag(null);
        this.f29439r.setTag(null);
        this.f29440s.setTag(null);
        this.f29444w.setTag(null);
        setContainedBinding(this.f29451z);
        this.A.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.V2 = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[4];
        this.f29455p3 = constraintLayout2;
        constraintLayout2.setTag(null);
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArr[6];
        this.f29456v3 = constraintLayout3;
        constraintLayout3.setTag(null);
        this.I.setTag(null);
        this.M.setTag(null);
        this.P.setTag(null);
        this.X.setTag(null);
        this.f29430i1.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
