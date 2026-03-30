package com.tplink.hellotp.features.devicesettings.common.deviceinfo;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.NetworkType;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class IOTDeviceInfoComponentView extends LinearLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f16851p = "IOTDeviceInfoComponentView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f16852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f16853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f16854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f16855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f16856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f16857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f16858g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f16859i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f16860k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f16861o;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16862a;

        static {
            int[] iArr = new int[NetworkType.values().length];
            f16862a = iArr;
            try {
                iArr[NetworkType.ZIGBEE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16862a[NetworkType.ZIGBEE_GENERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16862a[NetworkType.ZWAVE_IP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16862a[NetworkType.ZWAVE_OPEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16862a[NetworkType.BLUETOOTH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f16862a[NetworkType.WIFI2G.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f16862a[NetworkType.WIFI5G.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public IOTDeviceInfoComponentView(Context context) {
        super(context);
    }

    @NonNull
    private String a(NetworkType networkType) {
        if (networkType == null) {
            networkType = NetworkType.GENERIC;
        }
        switch (a.f16862a[networkType.ordinal()]) {
            case 1:
            case 2:
                return getResources().getString(p.network_type_zigbee);
            case 3:
            case 4:
                return getResources().getString(p.network_type_zwave);
            case 5:
                return getResources().getString(p.network_type_bluetooth);
            case 6:
            case 7:
                return getResources().getString(p.network_type_wifi);
            default:
                return getResources().getString(p.network_type_other);
        }
    }

    private boolean b(DeviceContext deviceContext) {
        String deviceModel = deviceContext.getDeviceModel();
        if (TextUtils.isEmpty(deviceModel)) {
            deviceModel = deviceContext.getModel();
        }
        return (DeviceRegistry.Sensor.MS100.equals(deviceModel) || DeviceRegistry.Sensor.CS100.equals(deviceModel)) ? false : true;
    }

    private void setBatterLifeView(DeviceContext deviceContext) {
        String string = getResources().getString(p.text_not_available);
        if (deviceContext != null && deviceContext.getDeviceState() != null && deviceContext.getDeviceState().getBatteryLevel() != null) {
            string = deviceContext.getDeviceState().getBatteryLevel() + "%";
        }
        if (DeviceType.IOT_ROUTER_SMART_BULB.equals(DeviceType.getDeviceTypeFrom(deviceContext))) {
            this.f16855d.setVisibility(8);
        }
        this.f16856e.setText(string);
    }

    private void setBrandView(DeviceContext deviceContext) {
        this.f16853b.setText(TextUtils.isEmpty(deviceContext.getManufacturer()) ? getResources().getString(p.text_not_available) : deviceContext.getManufacturer());
        if (b(deviceContext)) {
            this.f16852a.setVisibility(0);
            return;
        }
        this.f16852a.setVisibility(8);
        View viewFindViewById = findViewById(i.bottom_divider_brand_row_view);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    private void setDeviceIdView(DeviceContext deviceContext) {
        String deviceId = deviceContext.getDeviceId();
        if (TextUtils.isEmpty(deviceId)) {
            return;
        }
        if (deviceId.length() < 32) {
            this.f16857f.setText(deviceId);
            return;
        }
        if (deviceId.length() <= 13) {
            this.f16857f.setText(deviceId);
            return;
        }
        try {
            this.f16857f.setText(deviceId.substring(deviceId.length() - 13));
        } catch (IndexOutOfBoundsException e11) {
            r.b(f16851p, Log.getStackTraceString(e11));
        }
    }

    private void setDeviceInfo(DeviceContext deviceContext) {
        setBrandView(deviceContext);
        String model = deviceContext.getModel();
        if (TextUtils.isEmpty(model)) {
            model = deviceContext.getDeviceModel();
        }
        if (TextUtils.isEmpty(model)) {
            model = getResources().getString(p.text_not_available);
        }
        this.f16854c.setText(model);
        setBatterLifeView(deviceContext);
        setDeviceIdView(deviceContext);
        setProtocolView(deviceContext);
        setFirmwareVersionView(deviceContext);
        this.f16860k.setText(TextUtils.isEmpty(deviceContext.getHardwareVersion()) ? getResources().getString(p.text_not_available) : deviceContext.getHardwareVersion());
    }

    private void setFirmwareVersionView(DeviceContext deviceContext) {
        String string = FirmwareVersionStringParser.a(deviceContext).parse(deviceContext.getSoftwareVersion());
        if (TextUtils.isEmpty(string)) {
            string = getResources().getString(p.text_not_available);
        }
        this.f16859i.setText(string);
    }

    private void setProtocolView(DeviceContext deviceContext) {
        NetworkType networkType = deviceContext.getNetworkType();
        if (networkType != null) {
            this.f16858g.setText(a(networkType));
        }
    }

    public void c(DeviceContext deviceContext) {
        this.f16861o = deviceContext;
        if (deviceContext != null) {
            setDeviceInfo(deviceContext);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
        c(this.f16861o);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f16852a = findViewById(i.brand_row_view);
        this.f16853b = (TextView) findViewById(i.brand_text);
        this.f16854c = (TextView) findViewById(i.model_text);
        View viewFindViewById = findViewById(i.battery_life_row_view);
        this.f16855d = viewFindViewById;
        this.f16856e = (TextView) viewFindViewById.findViewById(i.battery_life_text);
        this.f16857f = (TextView) findViewById(i.deviceId_text);
        this.f16858g = (TextView) findViewById(i.protocol_text);
        this.f16859i = (TextView) findViewById(i.firmware_version_text);
        this.f16860k = (TextView) findViewById(i.hardware_version_text);
    }

    public IOTDeviceInfoComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public IOTDeviceInfoComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
