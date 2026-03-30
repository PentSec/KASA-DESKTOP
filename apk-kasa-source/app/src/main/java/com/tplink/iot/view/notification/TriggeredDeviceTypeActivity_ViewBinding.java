package com.tplink.iot.view.notification;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import b.c;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class TriggeredDeviceTypeActivity_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TriggeredDeviceTypeActivity f55526b;

    @UiThread
    public TriggeredDeviceTypeActivity_ViewBinding(TriggeredDeviceTypeActivity triggeredDeviceTypeActivity, View view) {
        this.f55526b = triggeredDeviceTypeActivity;
        triggeredDeviceTypeActivity.mToolbarTitle = (TextView) c.d(view, R.id.toolbar_title, "field 'mToolbarTitle'", TextView.class);
        triggeredDeviceTypeActivity.mMotionDetectionDeviceRV = (RecyclerView) c.d(view, R.id.recycle_motion_detection_device_list, "field 'mMotionDetectionDeviceRV'", RecyclerView.class);
        triggeredDeviceTypeActivity.mNoMotionDeviceTv = (TextView) c.d(view, R.id.tv_no_motion_device, "field 'mNoMotionDeviceTv'", TextView.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        TriggeredDeviceTypeActivity triggeredDeviceTypeActivity = this.f55526b;
        if (triggeredDeviceTypeActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f55526b = null;
        triggeredDeviceTypeActivity.mToolbarTitle = null;
        triggeredDeviceTypeActivity.mMotionDetectionDeviceRV = null;
        triggeredDeviceTypeActivity.mNoMotionDeviceTv = null;
    }
}
