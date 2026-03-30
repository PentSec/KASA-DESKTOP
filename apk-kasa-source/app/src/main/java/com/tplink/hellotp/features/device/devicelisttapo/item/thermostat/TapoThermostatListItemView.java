package com.tplink.hellotp.features.device.devicelisttapo.item.thermostat;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.features.device.DevicePowerButtonView;
import com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView;
import com.tplink.hellotp.features.device.devicelisttapo.TapoDeviceListItemViewModel;
import com.tplink.hellotp.features.device.devicelisttapo.item.NoMvpTapoDeviceListItemView;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotapi.repository.child.TRVRepository;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.bean.sub.params.SubDeviceInfoParams;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import f00.g;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.f;
import u7.i;
import xc0.h;
import yf0.l;

/* JADX INFO: compiled from: TapoThermostatListItemView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010`\u001a\u00020_¢\u0006\u0004\ba\u0010bB\u001b\b\u0016\u0012\u0006\u0010`\u001a\u00020_\u0012\b\u0010d\u001a\u0004\u0018\u00010c¢\u0006\u0004\ba\u0010eB#\b\u0016\u0012\u0006\u0010`\u001a\u00020_\u0012\b\u0010d\u001a\u0004\u0018\u00010c\u0012\u0006\u0010f\u001a\u00020\u000f¢\u0006\u0004\ba\u0010gJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0007H\u0002J\u001c\u0010\u0012\u001a\u00020\u00032\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\u000fH\u0002J\u001a\u0010\u0015\u001a\u00020\u00032\b\b\u0001\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\"\u0010\u0019\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J\u001a\u0010\u001a\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J\u001a\u0010\u001c\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J\u0010\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0013H\u0002J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0007H\u0002J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0007H\u0002J\u0010\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000fH\u0002J!\u0010&\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b&\u0010'JA\u0010,\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010*\u001a\u00020\u00072\b\b\u0002\u0010+\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b,\u0010-J\b\u0010.\u001a\u00020\u0003H\u0014J\u0012\u00100\u001a\u00020\u00032\b\u0010/\u001a\u0004\u0018\u00010\u0002H\u0017R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00106\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00103R\u0018\u0010>\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00109R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010D\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00103R\u0018\u0010F\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u00103R\u0018\u0010H\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010AR\u0018\u0010J\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u00103R\u0018\u0010L\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010AR\u0018\u0010N\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00109R\u0018\u0010P\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u00103R\u0018\u0010R\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010AR\u0018\u0010T\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u00109R\u0018\u0010V\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u00103R\u0018\u0010Z\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]¨\u0006h"}, d2 = {"Lcom/tplink/hellotp/features/device/devicelisttapo/item/thermostat/TapoThermostatListItemView;", "Lcom/tplink/hellotp/features/device/devicelisttapo/item/NoMvpTapoDeviceListItemView;", "Lcom/tplink/hellotp/features/device/devicelisttapo/TapoDeviceListItemViewModel;", "Lpf0/j;", "U0", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "alIoTDevice", "", "Z", "L0", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "subDevice", "setThermostatStateUI", "visible", "setPowerButtonVisibility", "", "iconResId", "textResId", "G0", "", "text", "I0", "currentTemp", "showDivider", "show", "D0", "E0", "currentHum", "s0", "deviceIdMD5", "a0", "shown", "setStatusLayoutVisible", "setWindowOpenLayoutVisible", "percentage", "r0", "device", "showException", "F0", "(Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;Ljava/lang/Boolean;)V", "", "currentHumidity", "tempException", "humidityException", "J0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZZLjava/lang/Boolean;)V", "onFinishInflate", "viewModel", "Y", "Landroid/view/View;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/view/View;", "mBatteryView", "B", "mBatteryDividerView", "Landroid/widget/ImageView;", "H", "Landroid/widget/ImageView;", "mIcBattery", "I", "mStatusLayout", "L", "mStatusIcon", "Landroid/widget/TextView;", "M", "Landroid/widget/TextView;", "mStatusTextView", "P", "mCurrentTempView", "Q", "mDividerCurrentTemp", ExifInterface.LONGITUDE_WEST, "mCurrentTempTextView", "p0", "mCurrentHumView", "b1", "mCurrentHumTextView", "i1", "mHumWarnIcon", "p1", "mCurrentTemp2View", "v1", "mCurrentTemp2TextView", "x1", "mTemp2WarnIcon", "y1", "mWindowOpenView", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView;", "M1", "Lcom/tplink/hellotp/features/device/DevicePowerButtonView;", "mPowerButtonView", "Landroid/view/View$OnClickListener;", "V1", "Landroid/view/View$OnClickListener;", "mPowerButtonClickListener", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoThermostatListItemView extends NoMvpTapoDeviceListItemView<TapoDeviceListItemViewModel> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private View mBatteryView;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private View mBatteryDividerView;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private ImageView mIcBattery;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private View mStatusLayout;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private ImageView mStatusIcon;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private TextView mStatusTextView;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private DevicePowerButtonView mPowerButtonView;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private View mCurrentTempView;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private View mDividerCurrentTemp;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final View.OnClickListener mPowerButtonClickListener;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private TextView mCurrentTempTextView;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private TextView mCurrentHumTextView;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public Map<Integer, View> f15221b2;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private ImageView mHumWarnIcon;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private View mCurrentHumView;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private View mCurrentTemp2View;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private TextView mCurrentTemp2TextView;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private ImageView mTemp2WarnIcon;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private View mWindowOpenView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoThermostatListItemView(Context context) {
        super(context);
        j.h(context, "context");
        this.f15221b2 = new LinkedHashMap();
        this.mPowerButtonClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoThermostatListItemView.e0(this.f15229a, view);
            }
        };
    }

    private final void D0(String str, boolean z11, boolean z12) {
        View view = this.mDividerCurrentTemp;
        if (view != null) {
            view.setVisibility(z11 ? 0 : 8);
        }
        TextView textView = this.mCurrentTempTextView;
        if (textView != null) {
            textView.setText(str);
        }
        View view2 = this.mCurrentTempView;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(z12 ? 0 : 8);
    }

    private final void E0(String str, boolean z11) {
        TextView textView = this.mCurrentTemp2TextView;
        if (textView != null) {
            textView.setText(str);
        }
        View view = this.mCurrentTemp2View;
        if (view == null) {
            return;
        }
        view.setVisibility(z11 ? 0 : 8);
    }

    private final void F0(IoTSubDevice device, Boolean showException) {
        try {
            View view = this.mCurrentTempView;
            if (view != null) {
                view.setVisibility(8);
            }
            String str = vd.b.a(Float.valueOf(device.getCurrentTemp())) + EnumTemperatureUnit.INSTANCE.a(device.getTempUnit()).getUnitText();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(device.getCurrentHumidity());
            sb2.append('%');
            J0(str, sb2.toString(), !((device.getCurrentTempException() > 0.0f ? 1 : (device.getCurrentTempException() == 0.0f ? 0 : -1)) == 0), device.getCurrentHumidityException() != 0, showException);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private final void G0(@DrawableRes int i11, @StringRes int i12) {
        String string = getContext().getString(i12);
        j.g(string, "context.getString(textResId)");
        I0(i11, string);
    }

    private final void I0(@DrawableRes int i11, String str) {
        setStatusLayoutVisible(true);
        ImageView imageView = this.mStatusIcon;
        if (imageView != null) {
            imageView.setImageResource(i11);
        }
        TextView textView = this.mStatusTextView;
        if (textView != null) {
            textView.setText(str);
        }
    }

    private final void J0(CharSequence currentTemp, CharSequence currentHumidity, boolean tempException, boolean humidityException, Boolean showException) {
        if (!((currentTemp == null || currentHumidity == null) ? false : true)) {
            E0(null, false);
            s0(null, false);
            return;
        }
        E0(String.valueOf(currentTemp), true);
        s0(String.valueOf(currentHumidity), true);
        qb0.a.d("nnnnn", "showException = " + showException);
        if (showException != null) {
            if (tempException && showException.booleanValue()) {
                TextView textView = this.mCurrentTemp2TextView;
                if (textView != null) {
                    textView.setTextColor(getResources().getColor(f.color_FF5156));
                }
            } else {
                TextView textView2 = this.mCurrentTemp2TextView;
                if (textView2 != null) {
                    textView2.setTextColor(getResources().getColor(f.color_4A4A4A));
                }
            }
            if (humidityException && showException.booleanValue()) {
                TextView textView3 = this.mCurrentHumTextView;
                if (textView3 != null) {
                    textView3.setTextColor(getResources().getColor(f.color_FF5156));
                }
            } else {
                TextView textView4 = this.mCurrentHumTextView;
                if (textView4 != null) {
                    textView4.setTextColor(getResources().getColor(f.color_4A4A4A));
                }
            }
            ImageView imageView = this.mTemp2WarnIcon;
            if (imageView != null) {
                imageView.setVisibility(tempException && showException.booleanValue() ? 0 : 8);
            }
            ImageView imageView2 = this.mHumWarnIcon;
            if (imageView2 == null) {
                return;
            }
            imageView2.setVisibility(humidityException && showException.booleanValue() ? 0 : 8);
        }
    }

    private final void L0() {
        View view = this.mBatteryView;
        if (view != null) {
            view.setVisibility(8);
        }
        setStatusLayoutVisible(false);
        setPowerButtonVisibility(false);
        setWindowOpenLayoutVisible(false);
        D0(null, false, false);
        s0(null, false);
        E0(null, false);
    }

    private final void U0() {
        com.tplink.hellotp.features.device.devicelist.a aVar = this.f14987f;
        if (aVar != null) {
            aVar.Z(cn.f.f2106q.intValue());
        }
    }

    private final boolean Z(BaseALIoTDevice alIoTDevice) {
        return ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(alIoTDevice.getDeviceIdMD5(), TRVRepository.class)).z8();
    }

    private final boolean a0(String deviceIdMD5) {
        return ((TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(deviceIdMD5, TRVRepository.class)).m7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(final TapoThermostatListItemView this$0, View view) {
        j.h(this$0, "this$0");
        if (this$0.p(this$0.f14986e)) {
            TRVRepository tRVRepository = (TRVRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.h(((TapoDeviceListItemViewModel) this$0.f14986e).getBaseALIoTDevice().getDeviceIdMD5(), TRVRepository.class);
            String deviceIdMD5 = ((TapoDeviceListItemViewModel) this$0.f14986e).getBaseALIoTDevice().getDeviceIdMD5();
            DevicePowerButtonView devicePowerButtonView = this$0.mPowerButtonView;
            boolean z11 = false;
            g.H(deviceIdMD5, devicePowerButtonView != null && devicePowerButtonView.a());
            DevicePowerButtonView devicePowerButtonView2 = this$0.mPowerButtonView;
            if (devicePowerButtonView2 != null && devicePowerButtonView2.a()) {
                z11 = true;
            }
            if (!z11) {
                this$0.U0();
                DevicePowerButtonView devicePowerButtonView3 = this$0.mPowerButtonView;
                if (devicePowerButtonView3 != null) {
                    devicePowerButtonView3.c(true);
                }
                SubDeviceInfoParams subDeviceInfoParams = new SubDeviceInfoParams();
                subDeviceInfoParams.setFrostProtectionOn(Boolean.TRUE);
                ze0.a aVarF9 = tRVRepository.f9(subDeviceInfoParams);
                final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.TapoThermostatListItemView$mPowerButtonClickListener$1$2
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                        invoke2(bVar);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(io.reactivex.disposables.b bVar) {
                        Object localIoTDevice = ((TapoDeviceListItemViewModel) ((AbstractDeviceListItemView) this.this$0).f14986e).getBaseALIoTDevice().getLocalIoTDevice();
                        IoTSubDevice ioTSubDevice = localIoTDevice instanceof IoTSubDevice ? (IoTSubDevice) localIoTDevice : null;
                        if (ioTSubDevice != null) {
                            r10.d.H0().q(h.a(ioTSubDevice.getDeviceId()));
                        }
                    }
                };
                aVarF9.o(new df0.g() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.d
                    @Override // df0.g
                    public final void accept(Object obj) {
                        TapoThermostatListItemView.n0(lVar, obj);
                    }
                }).C();
                return;
            }
            Object localIoTDevice = ((TapoDeviceListItemViewModel) this$0.f14986e).getBaseALIoTDevice().getLocalIoTDevice();
            final IoTSubDevice ioTSubDevice = localIoTDevice instanceof IoTSubDevice ? (IoTSubDevice) localIoTDevice : null;
            if (ioTSubDevice != null) {
                this$0.U0();
                DevicePowerButtonView devicePowerButtonView4 = this$0.mPowerButtonView;
                if (devicePowerButtonView4 != null) {
                    devicePowerButtonView4.c(true);
                }
                SubDeviceInfoParams subDeviceInfoParams2 = new SubDeviceInfoParams();
                subDeviceInfoParams2.setTargetTemp(Integer.valueOf(ioTSubDevice.getTargetTemp()));
                subDeviceInfoParams2.setTempUnit(ioTSubDevice.getTempUnit());
                subDeviceInfoParams2.setFrostProtectionOn(Boolean.FALSE);
                ze0.a aVarF92 = tRVRepository.f9(subDeviceInfoParams2);
                final l<io.reactivex.disposables.b, pf0.j> lVar2 = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.TapoThermostatListItemView$mPowerButtonClickListener$1$1$1
                    {
                        super(1);
                    }

                    @Override // yf0.l
                    public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                        invoke2(bVar);
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(io.reactivex.disposables.b bVar) {
                        r10.d.H0().q(h.a(ioTSubDevice.getDeviceId()));
                    }
                };
                aVarF92.o(new df0.g() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.c
                    @Override // df0.g
                    public final void accept(Object obj) {
                        TapoThermostatListItemView.i0(lVar2, obj);
                    }
                }).C();
                if (r10.d.H0().E0(h.a(ioTSubDevice.getDeviceId())).booleanValue()) {
                    return;
                }
                r10.d.H0().r(h.a(ioTSubDevice.getDeviceId()), Boolean.TRUE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final int r0(int percentage) {
        int[] iArr = {5, 20, 50, 75, 100};
        HashMap map = new HashMap();
        if (percentage >= 0 && percentage <= 100) {
            map.put(5, new int[]{u7.h.ic_low_battery_4_0, u7.h.ic_low_battery_4_1, u7.h.ic_low_battery_4_2, u7.h.ic_low_battery_4_3, u7.h.ic_low_battery_4_4});
            int[] iArr2 = (int[]) map.get(5);
            if (iArr2 == null) {
                return 0;
            }
            for (int i11 = 0; i11 < 5; i11++) {
                if (percentage <= iArr[i11]) {
                    return iArr2[i11];
                }
            }
        }
        return 0;
    }

    private final void s0(String str, boolean z11) {
        TextView textView = this.mCurrentHumTextView;
        if (textView != null) {
            textView.setText(str);
        }
        View view = this.mCurrentHumView;
        if (view == null) {
            return;
        }
        view.setVisibility(z11 ? 0 : 8);
    }

    private final void setPowerButtonVisibility(boolean z11) {
        DevicePowerButtonView devicePowerButtonView = this.mPowerButtonView;
        if (devicePowerButtonView == null) {
            return;
        }
        devicePowerButtonView.setVisibility(!z11 || this.f15000z ? 4 : 0);
    }

    private final void setStatusLayoutVisible(boolean z11) {
        View view = this.mStatusLayout;
        if (view == null) {
            return;
        }
        view.setVisibility(z11 ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void setThermostatStateUI(com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r8) {
        /*
            Method dump skipped, instruction units count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.TapoThermostatListItemView.setThermostatStateUI(com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice):void");
    }

    private final void setWindowOpenLayoutVisible(boolean z11) {
        View view = this.mWindowOpenView;
        if (view == null) {
            return;
        }
        view.setVisibility(z11 ? 0 : 8);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, com.tplink.hellotp.features.device.base.AbstractDeviceItemView
    @SuppressLint({"SetTextI18n"})
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void f(TapoDeviceListItemViewModel tapoDeviceListItemViewModel) {
        super.f(tapoDeviceListItemViewModel);
        if (tapoDeviceListItemViewModel == null) {
            return;
        }
        DevicePowerButtonView devicePowerButtonView = this.mPowerButtonView;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.c(false);
        }
        if (!tapoDeviceListItemViewModel.a()) {
            L0();
            return;
        }
        Object localIoTDevice = tapoDeviceListItemViewModel.getBaseALIoTDevice().getLocalIoTDevice();
        IoTSubDevice ioTSubDevice = localIoTDevice instanceof IoTSubDevice ? (IoTSubDevice) localIoTDevice : null;
        if (ioTSubDevice == null) {
            L0();
            return;
        }
        setThermostatStateUI(ioTSubDevice);
        if (a.g(tapoDeviceListItemViewModel.getBaseALIoTDevice())) {
            F0(ioTSubDevice, Boolean.valueOf(Z(tapoDeviceListItemViewModel.getBaseALIoTDevice())));
        } else {
            E0(null, false);
            s0(null, false);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.AbstractDeviceListItemView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mBatteryView = findViewById(i.ll_battery);
        this.mBatteryDividerView = findViewById(i.divider_battery);
        this.mIcBattery = (ImageView) findViewById(i.ic_battery);
        this.mStatusLayout = findViewById(i.ll_status);
        this.mStatusIcon = (ImageView) findViewById(i.iv_status_icon);
        this.mStatusTextView = (TextView) findViewById(i.tv_status);
        DevicePowerButtonView devicePowerButtonView = (DevicePowerButtonView) findViewById(i.power_button_view);
        this.mPowerButtonView = devicePowerButtonView;
        if (devicePowerButtonView != null) {
            devicePowerButtonView.setOnClickListener(this.mPowerButtonClickListener);
        }
        this.mCurrentTempView = findViewById(i.ll_current_temp);
        this.mDividerCurrentTemp = findViewById(i.divider_current_temp);
        this.mCurrentTempTextView = (TextView) findViewById(i.tv_current_temp);
        this.mCurrentHumView = findViewById(i.ll_current_hum);
        this.mCurrentHumTextView = (TextView) findViewById(i.tv_current_hum);
        this.mHumWarnIcon = (ImageView) findViewById(i.iv_hum_warn);
        this.mCurrentTemp2View = findViewById(i.ll_current_temp_2);
        this.mCurrentTemp2TextView = (TextView) findViewById(i.tv_current_temp_2);
        this.mTemp2WarnIcon = (ImageView) findViewById(i.iv_temp_warn);
        this.mWindowOpenView = findViewById(i.ll_window_open);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoThermostatListItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f15221b2 = new LinkedHashMap();
        this.mPowerButtonClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoThermostatListItemView.e0(this.f15229a, view);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoThermostatListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f15221b2 = new LinkedHashMap();
        this.mPowerButtonClickListener = new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TapoThermostatListItemView.e0(this.f15229a, view);
            }
        };
    }
}
