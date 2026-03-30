package com.tplink.hellotp.features.device.devicelisttapo.item.sensor;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.device.devicelisttapo.TapoDeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelisttapo.item.NoMvpTapoDeviceListItemView;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotapi.repository.child.SensorRepository;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtapoiotnetwork.enumerate.EnumWaterLeakStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLog;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.f;
import u7.i;
import u7.p;
import vd.a;
import vd.b;

/* JADX INFO: compiled from: TapoSensorListItemView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0016\u0012\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105B\u001b\b\u0016\u0012\u0006\u00103\u001a\u000202\u0012\b\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b4\u00108B#\b\u0016\u0012\u0006\u00103\u001a\u000202\u0012\b\u00107\u001a\u0004\u0018\u000106\u0012\u0006\u0010:\u001a\u000209¢\u0006\u0004\b4\u0010;J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0007H\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0014J\b\u0010\u0011\u001a\u00020\u0005H\u0014J\b\u0010\u0012\u001a\u00020\u0005H\u0014J.\u0010\u0018\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0003J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\n\u001a\u00020\u0007H\u0016J\u001a\u0010 \u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u0003H\u0014R\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010#R\u0018\u00100\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010#R\u0018\u00101\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010#¨\u0006<"}, d2 = {"Lcom/tplink/hellotp/features/device/devicelisttapo/item/sensor/TapoSensorListItemView;", "Lcom/tplink/hellotp/features/device/devicelisttapo/item/NoMvpTapoDeviceListItemView;", "Lcom/tplink/hellotp/features/device/devicelisttapo/TapoDeviceListItemViewModel;", "", "show", "Lpf0/j;", "setStatusLayoutVisible", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "setTHSStateUI", "baseALIoTDevice", "setWaterLeakSensorUI", ExifInterface.LONGITUDE_WEST, "alIoTDevice", ExifInterface.LATITUDE_SOUTH, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "onFinishInflate", "N", "M", "", "currentTemp", "currentHumidity", "tempException", "HumidityException", "setCurrentTempAndHumidityState", "setCurrentInfoVisible", "Y", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLog;", "P", "Lxa/a;", "viewModel", "isOn", "B", "Landroid/view/View;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/view/View;", "mStatusLayout", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "mCurrentTempTextView", "H", "mCurrentHumidityTextView", "Landroid/widget/ImageView;", "I", "Landroid/widget/ImageView;", "mWalterLeakWarning", "L", "mDivider", "mLowBatteryView", "mLowBatteryDividerView", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class TapoSensorListItemView extends NoMvpTapoDeviceListItemView<TapoDeviceListItemViewModel> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private View mStatusLayout;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private TextView mCurrentTempTextView;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private TextView mCurrentHumidityTextView;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private ImageView mWalterLeakWarning;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private View mDivider;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private View mLowBatteryView;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private View mLowBatteryDividerView;
    public Map<Integer, View> Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoSensorListItemView(Context context) {
        super(context);
        j.h(context, "context");
        this.Q = new LinkedHashMap();
    }

    private final boolean S(BaseALIoTDevice alIoTDevice) {
        if (alIoTDevice.isTapoSensor()) {
            return ((SensorRepository) d.h(alIoTDevice.getDeviceIdMD5(), SensorRepository.class)).c5();
        }
        return false;
    }

    private final void V() {
        TextView textView = this.f14994r;
        if (textView != null && textView.getVisibility() == 0) {
            View view = this.mLowBatteryDividerView;
            if (view == null) {
                return;
            }
            view.setVisibility(0);
            return;
        }
        TextView textView2 = this.f14994r;
        if (textView2 != null) {
            textView2.setVisibility(4);
        }
        TextView textView3 = this.f14994r;
        if (textView3 != null) {
            textView3.setText("");
        }
        View view2 = this.mLowBatteryDividerView;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    private final void W(BaseALIoTDevice baseALIoTDevice) {
        if ((baseALIoTDevice instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.BATTERY_DETECT)) {
            if (S(baseALIoTDevice)) {
                View view = this.mLowBatteryView;
                if (view != null) {
                    view.setVisibility(0);
                }
                V();
                return;
            }
            View view2 = this.mLowBatteryView;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(8);
        }
    }

    public static /* synthetic */ void setCurrentTempAndHumidityState$default(TapoSensorListItemView tapoSensorListItemView, CharSequence charSequence, CharSequence charSequence2, boolean z11, boolean z12, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCurrentTempAndHumidityState");
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        if ((i11 & 8) != 0) {
            z12 = false;
        }
        tapoSensorListItemView.setCurrentTempAndHumidityState(charSequence, charSequence2, z11, z12);
    }

    private final void setStatusLayoutVisible(boolean z11) {
        View view = this.mStatusLayout;
        if (view == null) {
            return;
        }
        view.setVisibility(z11 ? 0 : 8);
    }

    private final void setTHSStateUI(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null || !(baseALIoTDevice.getLocalIoTDevice() instanceof IoTSubDevice)) {
            return;
        }
        try {
            Object localIoTDevice = baseALIoTDevice.getLocalIoTDevice();
            j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice");
            IoTSubDevice ioTSubDevice = (IoTSubDevice) localIoTDevice;
            String str = b.a(Float.valueOf(ioTSubDevice.getCurrentTemp())) + EnumTemperatureUnit.INSTANCE.a(ioTSubDevice.getTempUnit()).getUnitText();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ioTSubDevice.getCurrentHumidity());
            sb2.append('%');
            String string = sb2.toString();
            boolean z11 = true;
            boolean z12 = !((ioTSubDevice.getCurrentTempException() > 0.0f ? 1 : (ioTSubDevice.getCurrentTempException() == 0.0f ? 0 : -1)) == 0);
            if (ioTSubDevice.getCurrentHumidityException() == 0) {
                z11 = false;
            }
            setCurrentTempAndHumidityState(str, string, z12, z11);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private final void setWaterLeakSensorUI(BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice.getLocalIoTDevice() instanceof IoTSubDevice) {
            boolean zG = a.g(baseALIoTDevice, EnumWaterLeakStatus.WATER_LEAK);
            boolean zG2 = a.g(baseALIoTDevice, EnumWaterLeakStatus.WATER_DRY);
            if (zG) {
                setCurrentInfoVisible(true);
                Context context = getContext();
                Object localIoTDevice = baseALIoTDevice.getLocalIoTDevice();
                j.f(localIoTDevice, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice");
                String strC = a.c(context, baseALIoTDevice, ((IoTSubDevice) localIoTDevice).getTriggerTimestamp());
                TextView textView = this.mCurrentTempTextView;
                if (textView != null) {
                    textView.setText(getContext().getString(p.water_leak));
                }
                TextView textView2 = this.mCurrentHumidityTextView;
                if (textView2 != null) {
                    textView2.setText(strC);
                }
                TextView textView3 = this.mCurrentTempTextView;
                if (textView3 != null) {
                    textView3.setTextColor(getResources().getColor(f.color_FF5156));
                }
                TextView textView4 = this.mCurrentHumidityTextView;
                if (textView4 != null) {
                    textView4.setTextColor(getResources().getColor(f.color_FF5156));
                }
                View view = this.mDivider;
                if (view != null) {
                    view.setBackgroundColor(getResources().getColor(f.color_FF5156));
                }
                ImageView imageView = this.mWalterLeakWarning;
                if (imageView == null) {
                    return;
                }
                imageView.setVisibility(0);
                return;
            }
            if (!zG2) {
                setCurrentInfoVisible(false);
                return;
            }
            setCurrentInfoVisible(true);
            Context context2 = getContext();
            Object localIoTDevice2 = baseALIoTDevice.getLocalIoTDevice();
            j.f(localIoTDevice2, "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice");
            String strC2 = a.c(context2, baseALIoTDevice, ((IoTSubDevice) localIoTDevice2).getTriggerTimestamp());
            TextView textView5 = this.mCurrentTempTextView;
            if (textView5 != null) {
                textView5.setText(getContext().getString(p.water_leak_solved));
            }
            TextView textView6 = this.mCurrentHumidityTextView;
            if (textView6 != null) {
                textView6.setText(strC2);
            }
            TextView textView7 = this.mCurrentTempTextView;
            if (textView7 != null) {
                textView7.setTextColor(getResources().getColor(f.color_4A4A4A));
            }
            TextView textView8 = this.mCurrentHumidityTextView;
            if (textView8 != null) {
                textView8.setTextColor(getResources().getColor(f.color_4A4A4A));
            }
            View view2 = this.mDivider;
            if (view2 != null) {
                view2.setBackgroundColor(getResources().getColor(f.color_4A4A4A));
            }
            ImageView imageView2 = this.mWalterLeakWarning;
            if (imageView2 == null) {
                return;
            }
            imageView2.setVisibility(8);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void B(xa.a aVar, boolean z11) {
        super.B(aVar, true);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void M() {
        super.M();
        setStatusLayoutVisible(false);
        View view = this.mLowBatteryView;
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView
    protected void N() {
        super.N();
        setStatusLayoutVisible(false);
        BaseALIoTDevice baseALIoTDevice = ((TapoDeviceListItemViewModel) this.f14986e).getBaseALIoTDevice();
        if (baseALIoTDevice != null) {
            if (a.f(baseALIoTDevice)) {
                setWaterLeakSensorUI(baseALIoTDevice);
            } else if (b.b(baseALIoTDevice)) {
                setTHSStateUI(baseALIoTDevice);
            }
            Y(baseALIoTDevice);
            W(baseALIoTDevice);
        }
    }

    public TriggerLog P(BaseALIoTDevice baseALIoTDevice) {
        j.h(baseALIoTDevice, "baseALIoTDevice");
        String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
        j.g(deviceIdMD5, "baseALIoTDevice.deviceIdMD5");
        ThingBaseRepository thingBaseRepositoryI = c30.b.i(deviceIdMD5);
        if (thingBaseRepositoryI instanceof AbstractSubThingRepository) {
            return ((AbstractSubThingRepository) thingBaseRepositoryI).F1().getValue();
        }
        return null;
    }

    public void Y(BaseALIoTDevice baseALIoTDevice) {
        j.h(baseALIoTDevice, "baseALIoTDevice");
        boolean z11 = true;
        boolean z12 = (baseALIoTDevice instanceof ALIoTDevice) && ((ALIoTDevice) baseALIoTDevice).isSupportIoTComponent(EnumIoTComponent.TRIGGER_LOG);
        if (!baseALIoTDevice.isTapoSwitch() && !a.f(baseALIoTDevice) && !b.b(baseALIoTDevice)) {
            z11 = false;
        }
        if (!z12 || z11) {
            return;
        }
        TriggerLog triggerLogP = P(baseALIoTDevice);
        if (triggerLogP == null || triggerLogP.getTimestamp() <= 0) {
            setCurrentInfoVisible(false);
        } else {
            setCurrentTempAndHumidityState$default(this, a.e(triggerLogP) ? a.d(getContext(), a.i(triggerLogP)) : a.a(getContext(), triggerLogP.getEvent()), a.b(getContext(), baseALIoTDevice, Long.valueOf(triggerLogP.getTimestamp())), false, false, 12, null);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mStatusLayout = findViewById(i.ll_status);
        this.mCurrentTempTextView = (TextView) findViewById(i.tv_current_temp);
        this.mCurrentHumidityTextView = (TextView) findViewById(i.tv_current_humidity);
        this.mWalterLeakWarning = (ImageView) findViewById(i.iv_walter_leak_warning);
        this.mDivider = findViewById(i.divider);
        this.mLowBatteryView = findViewById(i.ll_low_battery);
        this.mLowBatteryDividerView = findViewById(i.divider_low_battery);
    }

    public final void setCurrentInfoVisible(boolean z11) {
        setStatusLayoutVisible(z11);
        TextView textView = this.mCurrentTempTextView;
        if (textView != null) {
            textView.setVisibility(z11 ? 0 : 8);
        }
        TextView textView2 = this.mCurrentHumidityTextView;
        if (textView2 != null) {
            textView2.setVisibility(z11 ? 0 : 8);
        }
        View view = this.mDivider;
        if (view == null) {
            return;
        }
        view.setVisibility(z11 ? 0 : 8);
    }

    public final void setCurrentTempAndHumidityState(CharSequence charSequence, CharSequence charSequence2, boolean z11, boolean z12) {
        Resources resources;
        int i11;
        Resources resources2;
        int i12;
        if (!((charSequence == null || charSequence2 == null) ? false : true)) {
            setCurrentInfoVisible(false);
            return;
        }
        setCurrentInfoVisible(true);
        TextView textView = this.mCurrentTempTextView;
        if (textView != null) {
            textView.setText(charSequence);
        }
        TextView textView2 = this.mCurrentHumidityTextView;
        if (textView2 != null) {
            textView2.setText(charSequence2);
        }
        TextView textView3 = this.mCurrentTempTextView;
        if (z11) {
            if (textView3 != null) {
                resources = getResources();
                i11 = f.color_FF5156;
                textView3.setTextColor(resources.getColor(i11));
            }
        } else if (textView3 != null) {
            resources = getResources();
            i11 = f.color_4A4A4A;
            textView3.setTextColor(resources.getColor(i11));
        }
        TextView textView4 = this.mCurrentHumidityTextView;
        if (z12) {
            if (textView4 == null) {
                return;
            }
            resources2 = getResources();
            i12 = f.color_FF5156;
        } else {
            if (textView4 == null) {
                return;
            }
            resources2 = getResources();
            i12 = f.color_4A4A4A;
        }
        textView4.setTextColor(resources2.getColor(i12));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoSensorListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.Q = new LinkedHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoSensorListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.Q = new LinkedHashMap();
    }
}
