package com.tplink.hellotp.features.device.devicelist.item.hubdevice.camera;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.features.device.detail.base.DeviceDetailActivity;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelist.item.NoMvpDeviceListItemView;
import u7.i;
import u7.q;
import xa.a;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubListItemView extends NoMvpDeviceListItemView<DeviceListItemViewModel> {
    private View A;
    private TextView B;
    private ImageView H;

    public CameraHubListItemView(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    public void A(Activity activity, int i11) {
        VM vm2 = this.f14986e;
        if (vm2 != 0) {
            DeviceDetailActivity.Ch(activity, ((DeviceListItemViewModel) vm2).c(), q.AppTheme2);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void O(a aVar) {
        super.O(aVar);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.base.AbstractDeviceItemView
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void f(DeviceListItemViewModel deviceListItemViewModel) {
        super.f(deviceListItemViewModel);
        deviceListItemViewModel.a();
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.A = findViewById(i.view_child_count);
        this.B = (TextView) findViewById(i.tv_camera_count);
        this.H = (ImageView) findViewById(i.tv_right_arrow);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void setDeviceImage(a aVar) {
        super.B(aVar, true);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void setOnlineStateView(a aVar) {
        super.setOnlineStateView(aVar);
    }

    public CameraHubListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CameraHubListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
