package com.tplink.iot.devices.featuredactions.viewmodel;

import android.app.Application;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingStateReported;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerStateValue;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.enumerate.StateOperator;
import com.tplink.iot.cloud.enumerate.StateValueDataType;
import com.tplink.iot.devices.featuredactions.viewmodel.base.AbstractFeaturedActionViewModel;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.iot.view.smart.utils.h;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.i0;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import kotlin.text.t;
import yf0.p;

/* JADX INFO: compiled from: TempHmdtSensorFeaturedActionViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0006H\u0002J\u0006\u0010\u000f\u001a\u00020\u000eJ\u001c\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u001c\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00022\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011R\u001a\u0010\u001b\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010!\u001a\u00020\u001c8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b#\u0010\u001a¨\u0006+"}, d2 = {"Lcom/tplink/iot/devices/featuredactions/viewmodel/TempHmdtSensorFeaturedActionViewModel;", "Lcom/tplink/iot/devices/featuredactions/viewmodel/base/AbstractFeaturedActionViewModel;", "", "temperature", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "tempUnit", "Lcom/tplink/iot/cloud/enumerate/StateOperator;", "temperatureOp", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "d0", "", "humidity", "humidityOp", "c0", "", "j0", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "devices", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "e0", "f0", "r", "I", "g0", "()I", "DEFAULT_CELSIUS_TEMPERATURE", "", "s", "F", "h0", "()F", "DEFAULT_FAHRENHEIT_TEMPERATURE", "v", "i0", "DEFAULT_HUMIDITY", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TempHmdtSensorFeaturedActionViewModel extends AbstractFeaturedActionViewModel {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int DEFAULT_CELSIUS_TEMPERATURE;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final float DEFAULT_FAHRENHEIT_TEMPERATURE;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final int DEFAULT_HUMIDITY;

    /* JADX INFO: compiled from: TempHmdtSensorFeaturedActionViewModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40024a;

        static {
            int[] iArr = new int[EnumTemperatureUnit.values().length];
            try {
                iArr[EnumTemperatureUnit.CELSIUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumTemperatureUnit.FAHRENHEIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f40024a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempHmdtSensorFeaturedActionViewModel(Application application, ThingContext iotDeviceContext) {
        super(application, iotDeviceContext);
        j.h(application, "application");
        j.h(iotDeviceContext, "iotDeviceContext");
        this.DEFAULT_CELSIUS_TEMPERATURE = 26;
        this.DEFAULT_FAHRENHEIT_TEMPERATURE = 78.8f;
        this.DEFAULT_HUMIDITY = 30;
    }

    private final SmartThingTrigger c0(int humidity, StateOperator humidityOp) {
        ThingProperty thingProperty;
        SmartThingTriggerState smartThingTriggerState = new SmartThingTriggerState();
        smartThingTriggerState.setValue(new SmartThingTriggerStateValue(String.valueOf(humidity)));
        ThingModel thingModelR = R(getMALIoTDevice());
        String dataType = (thingModelR == null || (thingProperty = thingModelR.getThingProperty("current_humidity")) == null) ? null : thingProperty.getDataType();
        if (dataType == null) {
            dataType = StateValueDataType.INT.name();
        }
        smartThingTriggerState.setDataType(h.F(dataType));
        smartThingTriggerState.setOp(humidityOp);
        smartThingTriggerState.setKey("current_humidity");
        SmartThingTrigger smartThingTriggerV = V(getMALIoTDevice());
        SmartThingStateReported smartThingStateReported = new SmartThingStateReported();
        smartThingStateReported.setStateList(q.d(smartThingTriggerState));
        smartThingStateReported.setPending(SmartThingTriggerUtils.f57747a.a());
        smartThingTriggerV.setStateReported(smartThingStateReported);
        return smartThingTriggerV;
    }

    private final SmartThingTrigger d0(String temperature, EnumTemperatureUnit tempUnit, StateOperator temperatureOp) {
        ThingProperty thingProperty;
        SmartThingTriggerState smartThingTriggerState = new SmartThingTriggerState();
        smartThingTriggerState.setKey("current_temp");
        smartThingTriggerState.setValue(new SmartThingTriggerStateValue(temperature));
        smartThingTriggerState.setOp(temperatureOp);
        ThingModel thingModelR = R(getMALIoTDevice());
        String dataType = (thingModelR == null || (thingProperty = thingModelR.getThingProperty("current_temp")) == null) ? null : thingProperty.getDataType();
        if (dataType == null) {
            dataType = StateValueDataType.DOUBLE.name();
        }
        smartThingTriggerState.setDataType(h.F(dataType));
        SmartThingTriggerUtils smartThingTriggerUtils = SmartThingTriggerUtils.f57747a;
        SmartThingTriggerState smartThingTriggerStateB = smartThingTriggerUtils.b(tempUnit);
        SmartThingTrigger smartThingTriggerV = V(getMALIoTDevice());
        SmartThingStateReported smartThingStateReported = new SmartThingStateReported();
        smartThingStateReported.setStateList(r.l(smartThingTriggerState, smartThingTriggerStateB));
        smartThingStateReported.setPending(smartThingTriggerUtils.a());
        smartThingTriggerV.setStateReported(smartThingStateReported);
        return smartThingTriggerV;
    }

    public final SmartInfo e0(String title, List<? extends BaseALIoTDevice> devices) {
        String strValueOf;
        j.h(title, "title");
        j.h(devices, "devices");
        EnumTemperatureUnit.Companion companion = EnumTemperatureUnit.INSTANCE;
        BaseALIoTDevice mALIoTDevice = getMALIoTDevice();
        Object localIoTDevice = mALIoTDevice != null ? mALIoTDevice.getLocalIoTDevice() : null;
        IoTSubDevice ioTSubDevice = localIoTDevice instanceof IoTSubDevice ? (IoTSubDevice) localIoTDevice : null;
        EnumTemperatureUnit enumTemperatureUnitA = companion.a(ioTSubDevice != null ? ioTSubDevice.getTempUnit() : null);
        int i11 = a.f40024a[enumTemperatureUnitA.ordinal()];
        if (i11 == 1) {
            strValueOf = String.valueOf(this.DEFAULT_CELSIUS_TEMPERATURE);
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            strValueOf = String.valueOf(this.DEFAULT_FAHRENHEIT_TEMPERATURE);
        }
        return A(title, d0(strValueOf, enumTemperatureUnitA, StateOperator.GT), devices, new p<SmartThingAction, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.TempHmdtSensorFeaturedActionViewModel$createTurnOnFanWhenTooWarmFeaturedAction$smartInfo$1
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(SmartThingAction smartThingAction, BaseALIoTDevice baseALIoTDevice) {
                invoke2(smartThingAction, baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartThingAction buildThingTriggerBasedSmartInfo, BaseALIoTDevice it) {
                j.h(buildThingTriggerBasedSmartInfo, "$this$buildThingTriggerBasedSmartInfo");
                j.h(it, "it");
                buildThingTriggerBasedSmartInfo.setStateDesired(i0.g(pf0.h.a("on", Boolean.TRUE)));
            }
        });
    }

    public final SmartInfo f0(String title, List<? extends BaseALIoTDevice> devices) {
        j.h(title, "title");
        j.h(devices, "devices");
        return A(title, c0(this.DEFAULT_HUMIDITY, StateOperator.LT), devices, new p<SmartThingAction, BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.featuredactions.viewmodel.TempHmdtSensorFeaturedActionViewModel$createTurnOnHumidifierWhenTooDryFeaturedAction$smartInfo$1
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(SmartThingAction smartThingAction, BaseALIoTDevice baseALIoTDevice) {
                invoke2(smartThingAction, baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartThingAction buildThingTriggerBasedSmartInfo, BaseALIoTDevice it) {
                j.h(buildThingTriggerBasedSmartInfo, "$this$buildThingTriggerBasedSmartInfo");
                j.h(it, "it");
                buildThingTriggerBasedSmartInfo.setStateDesired(i0.g(pf0.h.a("on", Boolean.TRUE)));
            }
        });
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public final int getDEFAULT_CELSIUS_TEMPERATURE() {
        return this.DEFAULT_CELSIUS_TEMPERATURE;
    }

    /* JADX INFO: renamed from: h0, reason: from getter */
    public final float getDEFAULT_FAHRENHEIT_TEMPERATURE() {
        return this.DEFAULT_FAHRENHEIT_TEMPERATURE;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final int getDEFAULT_HUMIDITY() {
        return this.DEFAULT_HUMIDITY;
    }

    public final boolean j0() {
        String deviceModel;
        BaseALIoTDevice mALIoTDevice = getMALIoTDevice();
        return (mALIoTDevice == null || (deviceModel = mALIoTDevice.getDeviceModel()) == null || !t.C(deviceModel, "T310", false, 2, null)) ? false : true;
    }
}
