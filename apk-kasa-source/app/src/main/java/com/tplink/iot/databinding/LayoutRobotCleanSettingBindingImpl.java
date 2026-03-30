package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutRobotCleanSettingBindingImpl extends LayoutRobotCleanSettingBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts J4 = null;

    @Nullable
    private static final SparseIntArray K4;

    @NonNull
    private final ConstraintLayout H4;
    private long I4;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K4 = sparseIntArray;
        sparseIntArray.put(R.id.tv_robot_clean_setting_times_title, 1);
        sparseIntArray.put(R.id.layout_robot_clean_times, 2);
        sparseIntArray.put(R.id.layout_robot_clean_times_1, 3);
        sparseIntArray.put(R.id.iv_robot_clean_times_1, 4);
        sparseIntArray.put(R.id.tv_robot_clean_times_1, 5);
        sparseIntArray.put(R.id.layout_robot_clean_times_2, 6);
        sparseIntArray.put(R.id.iv_robot_clean_times_2, 7);
        sparseIntArray.put(R.id.tv_robot_clean_times_2, 8);
        sparseIntArray.put(R.id.layout_robot_clean_times_3, 9);
        sparseIntArray.put(R.id.iv_robot_clean_times_3, 10);
        sparseIntArray.put(R.id.tv_robot_clean_times_3, 11);
        sparseIntArray.put(R.id.seekbar_robot_clean_times, 12);
        sparseIntArray.put(R.id.view_robot_clean_times_spot_1, 13);
        sparseIntArray.put(R.id.view_robot_clean_times_spot_2, 14);
        sparseIntArray.put(R.id.view_robot_clean_times_spot_3, 15);
        sparseIntArray.put(R.id.iv_clean_times_min, 16);
        sparseIntArray.put(R.id.iv_clean_times_max, 17);
        sparseIntArray.put(R.id.view_robot_clean_times_cover, 18);
        sparseIntArray.put(R.id.tv_robot_clean_times_setting_tips, 19);
        sparseIntArray.put(R.id.tv_robot_clean_setting_sweep_level_title, 20);
        sparseIntArray.put(R.id.layout_robot_sweep, 21);
        sparseIntArray.put(R.id.layout_robot_sweep_level_1, 22);
        sparseIntArray.put(R.id.iv_robot_sweep_level_1, 23);
        sparseIntArray.put(R.id.tv_robot_sweep_level_1, 24);
        sparseIntArray.put(R.id.layout_robot_sweep_level_2, 25);
        sparseIntArray.put(R.id.iv_robot_sweep_level_2, 26);
        sparseIntArray.put(R.id.tv_robot_sweep_level_2, 27);
        sparseIntArray.put(R.id.layout_robot_sweep_level_3, 28);
        sparseIntArray.put(R.id.iv_robot_sweep_level_3, 29);
        sparseIntArray.put(R.id.tv_robot_sweep_level_3, 30);
        sparseIntArray.put(R.id.layout_robot_sweep_level_4, 31);
        sparseIntArray.put(R.id.iv_robot_sweep_level_4, 32);
        sparseIntArray.put(R.id.tv_robot_sweep_level_4, 33);
        sparseIntArray.put(R.id.layout_robot_sweep_level_5, 34);
        sparseIntArray.put(R.id.iv_robot_sweep_level_5, 35);
        sparseIntArray.put(R.id.tv_robot_sweep_level_5, 36);
        sparseIntArray.put(R.id.seekbar_robot_sweep_level, 37);
        sparseIntArray.put(R.id.view_robot_sweep_level_spot_1, 38);
        sparseIntArray.put(R.id.view_robot_sweep_level_spot_2, 39);
        sparseIntArray.put(R.id.view_robot_sweep_level_spot_3, 40);
        sparseIntArray.put(R.id.view_robot_sweep_level_spot_4, 41);
        sparseIntArray.put(R.id.view_robot_sweep_level_spot_5, 42);
        sparseIntArray.put(R.id.iv_sweep_level_min, 43);
        sparseIntArray.put(R.id.iv_sweep_level_max, 44);
        sparseIntArray.put(R.id.tv_robot_sweep_setting_tips, 45);
        sparseIntArray.put(R.id.group_robot_mop_config, 46);
        sparseIntArray.put(R.id.tv_robot_clean_setting_mop_level_title, 47);
        sparseIntArray.put(R.id.iv_mop_level_tips, 48);
        sparseIntArray.put(R.id.layout_robot_mop, 49);
        sparseIntArray.put(R.id.layout_robot_mop_level_1, 50);
        sparseIntArray.put(R.id.iv_robot_mop_level_1, 51);
        sparseIntArray.put(R.id.tv_robot_mop_level_1, 52);
        sparseIntArray.put(R.id.layout_robot_mop_level_2, 53);
        sparseIntArray.put(R.id.iv_robot_mop_level_2, 54);
        sparseIntArray.put(R.id.tv_robot_mop_level_2, 55);
        sparseIntArray.put(R.id.layout_robot_mop_level_3, 56);
        sparseIntArray.put(R.id.iv_robot_mop_level_3, 57);
        sparseIntArray.put(R.id.tv_robot_mop_level_3, 58);
        sparseIntArray.put(R.id.layout_robot_mop_level_4, 59);
        sparseIntArray.put(R.id.iv_robot_mop_level_4, 60);
        sparseIntArray.put(R.id.tv_robot_mop_level_4, 61);
        sparseIntArray.put(R.id.seekbar_robot_mop_level, 62);
        sparseIntArray.put(R.id.view_robot_mop_level_spot_1, 63);
        sparseIntArray.put(R.id.view_robot_mop_level_spot_2, 64);
        sparseIntArray.put(R.id.view_robot_mop_level_spot_3, 65);
        sparseIntArray.put(R.id.view_robot_mop_level_spot_4, 66);
        sparseIntArray.put(R.id.iv_mop_level_min, 67);
        sparseIntArray.put(R.id.iv_mop_level_max, 68);
        sparseIntArray.put(R.id.view_robot_mop_cover, 69);
        sparseIntArray.put(R.id.tv_robot_mop_setting_tips, 70);
    }

    public LayoutRobotCleanSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 71, J4, K4));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.I4 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.I4 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.I4 = 1L;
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

    private LayoutRobotCleanSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Group) objArr[46], (AppCompatImageView) objArr[17], (AppCompatImageView) objArr[16], (AppCompatImageView) objArr[68], (AppCompatImageView) objArr[67], (ImageView) objArr[48], (AppCompatImageView) objArr[4], (AppCompatImageView) objArr[7], (AppCompatImageView) objArr[10], (AppCompatImageView) objArr[51], (AppCompatImageView) objArr[54], (AppCompatImageView) objArr[57], (AppCompatImageView) objArr[60], (AppCompatImageView) objArr[23], (AppCompatImageView) objArr[26], (AppCompatImageView) objArr[29], (AppCompatImageView) objArr[32], (AppCompatImageView) objArr[35], (AppCompatImageView) objArr[44], (AppCompatImageView) objArr[43], (ConstraintLayout) objArr[2], (LinearLayout) objArr[3], (LinearLayout) objArr[6], (LinearLayout) objArr[9], (ConstraintLayout) objArr[49], (LinearLayout) objArr[50], (LinearLayout) objArr[53], (LinearLayout) objArr[56], (LinearLayout) objArr[59], (ConstraintLayout) objArr[21], (LinearLayout) objArr[22], (LinearLayout) objArr[25], (LinearLayout) objArr[28], (LinearLayout) objArr[31], (LinearLayout) objArr[34], (SmoothSeekbar) objArr[12], (SmoothSeekbar) objArr[62], (SmoothSeekbar) objArr[37], (TextView) objArr[47], (TextView) objArr[20], (TextView) objArr[1], (AppCompatTextView) objArr[5], (AppCompatTextView) objArr[8], (AppCompatTextView) objArr[11], (TextView) objArr[19], (AppCompatTextView) objArr[52], (AppCompatTextView) objArr[55], (AppCompatTextView) objArr[58], (AppCompatTextView) objArr[61], (TextView) objArr[70], (AppCompatTextView) objArr[24], (AppCompatTextView) objArr[27], (AppCompatTextView) objArr[30], (AppCompatTextView) objArr[33], (AppCompatTextView) objArr[36], (TextView) objArr[45], (View) objArr[18], (View) objArr[13], (View) objArr[14], (View) objArr[15], (View) objArr[69], (View) objArr[63], (View) objArr[64], (View) objArr[65], (View) objArr[66], (View) objArr[38], (View) objArr[39], (View) objArr[40], (View) objArr[41], (View) objArr[42]);
        this.I4 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.H4 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
