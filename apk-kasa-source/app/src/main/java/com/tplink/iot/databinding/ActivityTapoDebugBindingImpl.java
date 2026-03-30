package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityTapoDebugBindingImpl extends ActivityTapoDebugBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts C4 = null;

    @Nullable
    private static final SparseIntArray D4;

    @NonNull
    private final LinearLayout A4;
    private long B4;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D4 = sparseIntArray;
        sparseIntArray.put(R.id.layout_root, 14);
        sparseIntArray.put(R.id.group_cloud_env, 15);
        sparseIntArray.put(R.id.tv_header_switch_cloud_env, 16);
        sparseIntArray.put(R.id.ll_tp_cloud_env, 17);
        sparseIntArray.put(R.id.tv_tp_cloud_env, 18);
        sparseIntArray.put(R.id.ll_iot_cloud_env, 19);
        sparseIntArray.put(R.id.tv_iot_cloud_env, 20);
        sparseIntArray.put(R.id.ll_tapo_care_env, 21);
        sparseIntArray.put(R.id.tv_tapo_care_env, 22);
        sparseIntArray.put(R.id.group_log, 23);
        sparseIntArray.put(R.id.tv_header_save_log, 24);
        sparseIntArray.put(R.id.ll_log_path, 25);
        sparseIntArray.put(R.id.tv_log_file_path, 26);
        sparseIntArray.put(R.id.tv_log_path, 27);
        sparseIntArray.put(R.id.group_latest_log, 28);
        sparseIntArray.put(R.id.barrier_latest_log, 29);
        sparseIntArray.put(R.id.rv_logs, 30);
        sparseIntArray.put(R.id.tv_header_app_info, 31);
        sparseIntArray.put(R.id.ll_app_package_name, 32);
        sparseIntArray.put(R.id.tv_app_package_name, 33);
        sparseIntArray.put(R.id.ll_app_ver_code, 34);
        sparseIntArray.put(R.id.tv_app_ver_code, 35);
        sparseIntArray.put(R.id.group_app_info, 36);
        sparseIntArray.put(R.id.tv_debug_floating_window, 37);
        sparseIntArray.put(R.id.switch_debug_floating_window, 38);
        sparseIntArray.put(R.id.group_debug_floating_window, 39);
        sparseIntArray.put(R.id.group_navigation, 40);
        sparseIntArray.put(R.id.tv_header_navigation, 41);
        sparseIntArray.put(R.id.ll_ui_demo, 42);
        sparseIntArray.put(R.id.tv_header_ui_demo, 43);
        sparseIntArray.put(R.id.group_audio_video_switches, 44);
        sparseIntArray.put(R.id.tv_cipc_env, 45);
        sparseIntArray.put(R.id.ll_p2p_relay, 46);
        sparseIntArray.put(R.id.forbid_p2p_switch, 47);
        sparseIntArray.put(R.id.forbid_relay_switch, 48);
        sparseIntArray.put(R.id.ll_relay_path, 49);
        sparseIntArray.put(R.id.switch_mqtt_enable, 50);
        sparseIntArray.put(R.id.switch_cipc_enable, 51);
        sparseIntArray.put(R.id.switch_old_process_enable, 52);
        sparseIntArray.put(R.id.ll_audio_algorithm, 53);
        sparseIntArray.put(R.id.player_ns_switch, 54);
        sparseIntArray.put(R.id.player_hs_switch, 55);
        sparseIntArray.put(R.id.speaker_aec_switch, 56);
        sparseIntArray.put(R.id.speaker_ns_switch, 57);
        sparseIntArray.put(R.id.speaker_hs_switch, 58);
        sparseIntArray.put(R.id.ll_switches, 59);
        sparseIntArray.put(R.id.tv_switches, 60);
        sparseIntArray.put(R.id.switch_canary_user, 61);
    }

    public ActivityTapoDebugBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 62, C4, D4));
    }

    @Override // com.tplink.iot.databinding.ActivityTapoDebugBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f30137y4 = onClickListener;
        synchronized (this) {
            this.B4 |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityTapoDebugBinding
    public void e(@Nullable View.OnLongClickListener onLongClickListener) {
        this.f30139z4 = onLongClickListener;
        synchronized (this) {
            this.B4 |= 1;
        }
        notifyPropertyChanged(BR.onLongClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.B4;
            this.B4 = 0L;
        }
        View.OnLongClickListener onLongClickListener = this.f30139z4;
        View.OnClickListener onClickListener = this.f30137y4;
        long j12 = 5 & j11;
        if ((j11 & 6) != 0) {
            this.f30093b.setOnClickListener(onClickListener);
            this.f30096c.setOnClickListener(onClickListener);
            this.f30097d.setOnClickListener(onClickListener);
            this.f30098e.setOnClickListener(onClickListener);
            this.f30099f.setOnClickListener(onClickListener);
            this.f30100g.setOnClickListener(onClickListener);
            this.f30101i.setOnClickListener(onClickListener);
            this.f30107o.setOnClickListener(onClickListener);
            this.f30109p.setOnClickListener(onClickListener);
            this.f30115q.setOnClickListener(onClickListener);
            this.f30117r.setOnClickListener(onClickListener);
            this.Y.setOnClickListener(onClickListener);
        }
        if (j12 != 0) {
            this.f30104k.setOnLongClickListener(onLongClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.B4 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.B4 = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (153 == i11) {
            e((View.OnLongClickListener) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            d((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityTapoDebugBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Barrier) objArr[29], (Button) objArr[7], (Button) objArr[6], (Button) objArr[5], (Button) objArr[8], (Button) objArr[9], (Button) objArr[10], (Button) objArr[11], (Button) objArr[3], (FloatingActionButton) objArr[4], (Button) objArr[1], (Button) objArr[2], (Button) objArr[12], (SwitchMaterial) objArr[47], (SwitchMaterial) objArr[48], (Group) objArr[36], (Group) objArr[44], (Group) objArr[15], (Group) objArr[39], (Group) objArr[28], (Group) objArr[23], (Group) objArr[40], (ConstraintLayout) objArr[14], (LinearLayout) objArr[32], (LinearLayout) objArr[34], (LinearLayout) objArr[53], (LinearLayout) objArr[19], (LinearLayout) objArr[25], (LinearLayout) objArr[46], (LinearLayout) objArr[13], (LinearLayout) objArr[49], (LinearLayout) objArr[59], (LinearLayout) objArr[21], (LinearLayout) objArr[17], (LinearLayout) objArr[42], (SwitchMaterial) objArr[55], (SwitchMaterial) objArr[54], (RecyclerView) objArr[30], (SwitchMaterial) objArr[56], (SwitchMaterial) objArr[58], (SwitchMaterial) objArr[57], (SwitchMaterial) objArr[61], (SwitchMaterial) objArr[51], (SwitchMaterial) objArr[38], (SwitchMaterial) objArr[50], (SwitchMaterial) objArr[52], (TextView) objArr[33], (TextView) objArr[35], (TextView) objArr[45], (TextView) objArr[37], (TextView) objArr[31], (TextView) objArr[41], (TextView) objArr[24], (TextView) objArr[16], (TextView) objArr[43], (TextView) objArr[20], (TextView) objArr[26], (TextView) objArr[27], (TextView) objArr[60], (TextView) objArr[22], (TextView) objArr[18]);
        this.B4 = -1L;
        this.f30093b.setTag(null);
        this.f30096c.setTag(null);
        this.f30097d.setTag(null);
        this.f30098e.setTag(null);
        this.f30099f.setTag(null);
        this.f30100g.setTag(null);
        this.f30101i.setTag(null);
        this.f30104k.setTag(null);
        this.f30107o.setTag(null);
        this.f30109p.setTag(null);
        this.f30115q.setTag(null);
        this.f30117r.setTag(null);
        this.Y.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.A4 = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
