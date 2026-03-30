package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.datetime.picker.day.DayPickerView;
import com.tplink.iot.widget.NoninteractiveCheckBox;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaModeNotificationBindingImpl extends ActivityKasaModeNotificationBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Y = null;

    @Nullable
    private static final SparseIntArray Z;

    @NonNull
    private final LinearLayout W;
    private long X;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Z = sparseIntArray;
        sparseIntArray.put(R.id.toolbar_divider, 2);
        sparseIntArray.put(R.id.rl_person_detected, 3);
        sparseIntArray.put(R.id.human_recognition_switch, 4);
        sparseIntArray.put(R.id.rl_baby_cry_detected, 5);
        sparseIntArray.put(R.id.baby_cry_switch, 6);
        sparseIntArray.put(R.id.rl_doorbell_is_pressed_detected, 7);
        sparseIntArray.put(R.id.doorbell_is_pressed_switch, 8);
        sparseIntArray.put(R.id.all_other_motion_sound_switch, 9);
        sparseIntArray.put(R.id.ll_rest_view, 10);
        sparseIntArray.put(R.id.cl_always, 11);
        sparseIntArray.put(R.id.always_item, 12);
        sparseIntArray.put(R.id.iv_always_selected, 13);
        sparseIntArray.put(R.id.cl_custom, 14);
        sparseIntArray.put(R.id.custom_item, 15);
        sparseIntArray.put(R.id.iv_custom_selected, 16);
        sparseIntArray.put(R.id.ll_custom_time, 17);
        sparseIntArray.put(R.id.cl_start_time_custom, 18);
        sparseIntArray.put(R.id.start_time_item, 19);
        sparseIntArray.put(R.id.start_time_str, 20);
        sparseIntArray.put(R.id.cl_end_time, 21);
        sparseIntArray.put(R.id.end_time_item, 22);
        sparseIntArray.put(R.id.ll_end_time_str, 23);
        sparseIntArray.put(R.id.end_time_str, 24);
        sparseIntArray.put(R.id.end_time_str_next_day, 25);
        sparseIntArray.put(R.id.auto_limit_notifications_switch, 26);
        sparseIntArray.put(R.id.tv_kasa_home_away_mode_notification_tips, 27);
    }

    public ActivityKasaModeNotificationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 28, Y, Z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.X = 0L;
        }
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
            this.X = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private ActivityKasaModeNotificationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (NoninteractiveCheckBox) objArr[9], (TextView) objArr[12], (NoninteractiveCheckBox) objArr[26], (NoninteractiveCheckBox) objArr[6], (ConstraintLayout) objArr[11], (ConstraintLayout) objArr[14], (ConstraintLayout) objArr[21], (ConstraintLayout) objArr[18], (TextView) objArr[15], (NoninteractiveCheckBox) objArr[8], (TextView) objArr[22], (TextViewPlus) objArr[24], (TextViewPlus) objArr[25], (NoninteractiveCheckBox) objArr[4], (ImageView) objArr[13], (ImageView) objArr[16], (LinearLayout) objArr[17], (LinearLayout) objArr[23], (LinearLayout) objArr[10], (RelativeLayout) objArr[5], (RelativeLayout) objArr[7], (RelativeLayout) objArr[3], (TextView) objArr[19], (TextViewPlus) objArr[20], (View) objArr[2], (TextView) objArr[27], (DayPickerView) objArr[1]);
        this.X = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.W = linearLayout;
        linearLayout.setTag(null);
        this.Q.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
