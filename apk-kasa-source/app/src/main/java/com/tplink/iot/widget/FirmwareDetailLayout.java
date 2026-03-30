package com.tplink.iot.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.firmware.IotDeviceListAdapter;
import com.tplink.iot.model.firmware.EnumIoTSeriesState;
import com.tplink.iot.model.firmware.IotSeriesBean;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import lt.i0;

/* JADX INFO: loaded from: classes6.dex */
public class FirmwareDetailLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f62519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f62520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ImageView f62521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f62522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RecyclerView f62523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private IotDeviceListAdapter f62524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private IotSeriesBean f62525g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f62526i;

    public FirmwareDetailLayout(Context context) {
        this(context, null);
    }

    private void a() {
        setVisibility(0);
        if (this.f62525g.getCurrentState() != EnumIoTSeriesState.SUCCESS) {
            setVisibility(8);
            return;
        }
        ArrayList<i0> batteryDisallowList = this.f62525g.getBatteryDisallowList();
        if (batteryDisallowList.size() == 0) {
            setVisibility(8);
        } else {
            this.f62519a.setVisibility(0);
            this.f62524f.q(batteryDisallowList);
        }
    }

    private void b(int i11) {
        setVisibility(0);
        if (this.f62525g.getCurrentState() != EnumIoTSeriesState.SUCCESS) {
            this.f62519a.setVisibility(8);
            this.f62524f.q(this.f62525g.getIoTDeviceStateList());
            return;
        }
        ArrayList<i0> downloadFailedList = this.f62525g.getDownloadFailedList();
        if (downloadFailedList.size() == 0) {
            setVisibility(8);
            return;
        }
        this.f62519a.setVisibility(0);
        this.f62522d.setVisibility(0);
        this.f62522d.setText(i11);
        this.f62524f.q(downloadFailedList);
    }

    private void c() {
        setVisibility(0);
        if (this.f62525g.getCurrentState() != EnumIoTSeriesState.SUCCESS) {
            setVisibility(8);
            return;
        }
        if (this.f62525g.getSuccessCount() == 0) {
            setVisibility(8);
            return;
        }
        if (this.f62525g.getDownloadedButNotTransferredList().size() > 0) {
            this.f62522d.setVisibility(0);
            this.f62522d.setText(R.string.firmware_update_downloaded_but_not_transferred_desc);
        } else {
            this.f62522d.setVisibility(8);
        }
        this.f62524f.q(this.f62525g.getDownloadSuccessList());
    }

    private void d() {
        setVisibility(0);
        if (this.f62525g.getCurrentState() != EnumIoTSeriesState.SUCCESS) {
            setVisibility(8);
            return;
        }
        ArrayList<i0> transferFailedList = this.f62525g.getTransferFailedList();
        if (transferFailedList.size() == 0) {
            setVisibility(8);
        } else {
            this.f62519a.setVisibility(0);
            this.f62524f.q(transferFailedList);
        }
    }

    public void setIotSeriesBean(IotSeriesBean iotSeriesBean) {
        this.f62525g = iotSeriesBean;
        int i11 = this.f62526i;
        if (i11 == 1) {
            c();
            return;
        }
        if (i11 == 2) {
            b(R.string.firmware_update_fail_desc);
            return;
        }
        if (i11 == 3) {
            a();
            return;
        }
        if (i11 == 4) {
            d();
            return;
        }
        if (i11 == -3004) {
            b(R.string.robot_fw_update_failed);
        } else if (i11 == -3008) {
            b(R.string.robot_power_switch_turn_off);
        } else if (i11 == -3001) {
            b(R.string.robot_operation_start_clean_failed_low_battery);
        }
    }

    public void setMode(int i11) {
        this.f62526i = i11;
        if (i11 == 1) {
            this.f62522d.setVisibility(8);
            this.f62520b.setTextColor(ContextCompat.getColor(getContext(), R.color.common_iot_green));
            this.f62520b.setText(getContext().getString(R.string.firmware_update_success));
            this.f62521c.setVisibility(0);
            this.f62521c.setImageResource(2131232792);
            return;
        }
        if (i11 == 2) {
            this.f62522d.setVisibility(0);
            this.f62520b.setTextColor(ContextCompat.getColor(getContext(), R.color.common_iot_red));
            this.f62520b.setText(getContext().getString(R.string.firmware_update_detail_part_failed));
            this.f62521c.setVisibility(0);
            this.f62521c.setImageResource(2131236119);
            return;
        }
        if (i11 == 3) {
            this.f62522d.setVisibility(8);
            this.f62520b.setText(R.string.firmware_update_detail_part_battery_disallow);
            this.f62520b.setTextColor(ContextCompat.getColor(getContext(), R.color.common_iot_orange));
            this.f62521c.setVisibility(0);
            this.f62521c.setImageResource(2131231900);
            return;
        }
        if (i11 == 4) {
            this.f62522d.setVisibility(8);
            this.f62520b.setText(R.string.firmware_update_detail_part_transfer_failed);
            this.f62520b.setTextColor(ContextCompat.getColor(getContext(), R.color.common_iot_red));
            this.f62521c.setVisibility(0);
            this.f62521c.setImageResource(2131236119);
            return;
        }
        this.f62522d.setVisibility(0);
        this.f62520b.setTextColor(ContextCompat.getColor(getContext(), R.color.common_iot_red));
        this.f62520b.setText(getContext().getString(R.string.firmware_update_detail_part_failed));
        this.f62521c.setVisibility(0);
        this.f62521c.setImageResource(2131236119);
    }

    public FirmwareDetailLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FirmwareDetailLayout(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(R.layout.activity_firmware_slide_update_detail_view, (ViewGroup) this, true);
        this.f62519a = findViewById(R.id.ll_update_header);
        this.f62520b = (TextView) findViewById(R.id.tv_update_part_header);
        this.f62521c = (ImageView) findViewById(R.id.iv_header_icon);
        this.f62522d = (TextView) findViewById(R.id.tv_updated_failed_tips);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.f62523e = recyclerView;
        recyclerView.setNestedScrollingEnabled(false);
        this.f62523e.setLayoutManager(new LinearLayoutManager(context));
        IotDeviceListAdapter iotDeviceListAdapter = new IotDeviceListAdapter(context, null);
        this.f62524f = iotDeviceListAdapter;
        this.f62523e.setAdapter(iotDeviceListAdapter);
    }
}
