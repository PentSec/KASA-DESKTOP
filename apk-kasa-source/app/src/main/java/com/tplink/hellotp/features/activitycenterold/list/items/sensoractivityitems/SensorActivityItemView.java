package com.tplink.hellotp.features.activitycenterold.list.items.sensoractivityitems;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView;
import com.tplink.hellotp.features.activitycenterold.list.items.sensoractivityitems.SensorActivityItemViewModel;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.ui.mvp.c;
import com.tplink.smarthome.model.PortraitManager;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import u7.h;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SensorActivityItemView extends AbstractEventNotificationItemView<c, com.tplink.hellotp.ui.mvp.b<c>, SensorActivityItemViewModel> {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f11954o;

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11956a;

        static {
            int[] iArr = new int[SensorActivityItemViewModel.SensorActivityType.values().length];
            f11956a = iArr;
            try {
                iArr[SensorActivityItemViewModel.SensorActivityType.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11956a[SensorActivityItemViewModel.SensorActivityType.CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11956a[SensorActivityItemViewModel.SensorActivityType.MOTION_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11956a[SensorActivityItemViewModel.SensorActivityType.MOTION_STOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11956a[SensorActivityItemViewModel.SensorActivityType.LOCK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11956a[SensorActivityItemViewModel.SensorActivityType.UNLOCK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11956a[SensorActivityItemViewModel.SensorActivityType.OFFLINE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11956a[SensorActivityItemViewModel.SensorActivityType.ONLINE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public SensorActivityItemView(Context context) {
        super(context);
    }

    private void setDefaultIcons(ImageView imageView) {
        if (DeviceRegistry.IOTROUTER_DEVICE_CONTACT_SENSOR.equalsIgnoreCase(((SensorActivityItemViewModel) this.f11847k).i())) {
            imageView.setImageResource(h.icon_generic_sensor_big);
        } else if (DeviceRegistry.IOTROUTER_DEVICE_MOTION_SENSOR.equalsIgnoreCase(((SensorActivityItemViewModel) this.f11847k).i())) {
            imageView.setImageResource(h.icon_motion_sensor);
        } else if (DeviceRegistry.IOTROUTER_DEVICE_DOOR_LOCK.equalsIgnoreCase(((SensorActivityItemViewModel) this.f11847k).i())) {
            imageView.setImageResource(h.icon_door_lock);
        }
        imageView.setActivated(true);
    }

    private SpannableStringBuilder w(String str) {
        return h9.b.e(getResources().getAssets(), str, ((SensorActivityItemViewModel) this.f11847k).a());
    }

    private String x(SensorActivityItemViewModel sensorActivityItemViewModel) {
        SensorActivityItemViewModel.SensorActivityType sensorActivityTypeJ = sensorActivityItemViewModel.j();
        Resources resources = getResources();
        if (resources == null) {
            return "";
        }
        switch (b.f11956a[sensorActivityTypeJ.ordinal()]) {
        }
        return "";
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: d */
    public com.tplink.hellotp.ui.mvp.b<c> td() {
        return new a();
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f11954o = (TextView) findViewById(i.message_text);
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView, com.tplink.hellotp.features.activitycenterold.list.items.base.a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public void c(SensorActivityItemViewModel sensorActivityItemViewModel) {
        super.c(sensorActivityItemViewModel);
        this.f11954o.setText(w(x(sensorActivityItemViewModel)));
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.items.base.AbstractEventNotificationItemView
    protected void setupIcon(ImageView imageView) {
        DeviceContext deviceContextZ = x7.i.u().c().z(((SensorActivityItemViewModel) this.f11847k).h());
        imageView.setActivated(true);
        if (deviceContextZ != null) {
            imageView.setImageDrawable(new DeviceImageResolver(PortraitManager.D(getContext()), getResources(), getContext()).a(deviceContextZ));
        } else {
            setDefaultIcons(imageView);
        }
    }

    public SensorActivityItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SensorActivityItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    class a implements com.tplink.hellotp.ui.mvp.b<c> {
        a() {
        }

        @Override // p4.a
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public void D1(c cVar) {
        }

        @Override // p4.a
        public void s4(boolean z11) {
        }
    }
}
