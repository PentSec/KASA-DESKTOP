package com.tplink.hellotp.features.device.deviceavailability;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.features.device.deviceavailability.a;
import u7.f;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class AddDevicesItemView extends FrameLayout implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.tplink.hellotp.features.device.deviceavailability.a f14678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f14679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f14680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f14681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f14682e;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14683a;

        static {
            int[] iArr = new int[AddDeviceViewType.values().length];
            f14683a = iArr;
            try {
                iArr[AddDeviceViewType.DEVICE_SMART_ROUTER_CONFIGURED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14683a[AddDeviceViewType.DEVICE_CONTACT_SENSOR_100_DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14683a[AddDeviceViewType.DEVICE_MOTION_SENSOR_100_DISABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AddDevicesItemView(Context context) {
        super(context);
        b();
    }

    private void b() {
        this.f14678a = new com.tplink.hellotp.features.device.deviceavailability.a(this, this);
    }

    private boolean c(AddDevicesViewModel addDevicesViewModel) {
        AddDeviceViewType addDeviceViewTypeD = addDevicesViewModel.d();
        if (addDeviceViewTypeD == null) {
            return false;
        }
        int i11 = a.f14683a[addDeviceViewTypeD.ordinal()];
        return i11 == 1 || i11 == 2 || i11 == 3;
    }

    private void setDeviceIcon(AddDevicesViewModel addDevicesViewModel) {
        this.f14681d.setImageResource(addDevicesViewModel.a());
    }

    private void setDeviceModelTextView(AddDevicesViewModel addDevicesViewModel) {
        if (addDevicesViewModel.b() == 0) {
            this.f14680c.setVisibility(8);
        } else {
            this.f14680c.setVisibility(0);
            this.f14680c.setText(addDevicesViewModel.b());
        }
    }

    private void setDeviceName(AddDevicesViewModel addDevicesViewModel) {
        this.f14679b.setText(addDevicesViewModel.c());
    }

    private void setTextColor(boolean z11) {
        Resources resources = getResources();
        if (z11) {
            this.f14679b.setTextColor(resources.getColor(f.dark_blue));
            this.f14680c.setTextColor(resources.getColor(f.navy_blue));
        } else {
            TextView textView = this.f14679b;
            int i11 = f.add_device_disable_grey;
            textView.setTextColor(resources.getColor(i11));
            this.f14680c.setTextColor(resources.getColor(i11));
        }
    }

    public void a(AddDevicesViewModel addDevicesViewModel) {
        if (addDevicesViewModel != null) {
            setDeviceName(addDevicesViewModel);
            setDeviceModelTextView(addDevicesViewModel);
            setDeviceIcon(addDevicesViewModel);
            if (c(addDevicesViewModel)) {
                setTextColor(false);
            } else {
                setTextColor(true);
            }
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f14682e = findViewById(i.root_view);
        this.f14679b = (TextView) findViewById(i.device_name);
        this.f14680c = (TextView) findViewById(i.device_model_name);
        this.f14681d = (ImageView) findViewById(i.device_icon);
        this.f14678a.b();
    }

    public AddDevicesItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    public AddDevicesItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        b();
    }

    @Override // com.tplink.hellotp.features.device.deviceavailability.a.b
    public void setPressedState(boolean z11) {
    }
}
