package com.tplink.iot.kasadevices.kasasensor.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentKasaThsDetailBinding;
import com.tplink.iot.databinding.LayoutHubVersionLowerTipDetailCardBinding;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusFeature;
import com.tplink.iot.devicefeature.firmware.errorstatus.RestartGuideCheckFragment;
import com.tplink.iot.devices.featuredactions.view.FeaturedActionHostActivity;
import com.tplink.iot.devices.ths.view.THSHistoryDataActivity;
import com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart;
import com.tplink.iot.devices.ths.viewmodel.THSDetailViewModel;
import com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment;
import com.tplink.iot.kasadevices.kasasensor.features.KasaHubVersionLowerReminder;
import com.tplink.iot.kasadevices.kasasensor.view.SensorComfortConfigKasaStyleActivity;
import com.tplink.iot.kasadevices.kasasensor.view.THSComfortableTipsFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryData;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataDayBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataResult;
import hq.LowBatteryStatus;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTHSDetailFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\bG\u0010HJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\tH\u0002J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J$\u0010\u0015\u001a\u00020\u00042\u001a\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0004H\u0016J\b\u0010\u0017\u001a\u00020\u0004H\u0016J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\tH\u0014J\b\u0010\u001a\u001a\u00020\u0004H\u0016J\b\u0010\u001b\u001a\u00020\u0004H\u0016J\b\u0010\u001c\u001a\u00020\u0004H\u0016J\u0012\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016J\u0006\u0010 \u001a\u00020\u0004J\b\u0010\"\u001a\u00020!H\u0016J\u0010\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020$0#H\u0016J\b\u0010&\u001a\u00020\u0004H\u0016R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00105\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\"\u0010@\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u00100\u001a\u0004\b>\u00102\"\u0004\b?\u00104R\u001b\u0010F\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E¨\u0006I"}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/KasaTHSDetailFragment;", "Lcom/tplink/iot/kasadevices/common/view/TapoRemodelDeviceBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaThsDetailBinding;", "Lcom/tplink/iot/devices/ths/viewmodel/THSDetailViewModel;", "Lpf0/j;", "qf", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "thsDevice", "dg", "", "isLow", "Pf", "show", "cg", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataResult;", "data", "bg", "Ljava/util/ArrayList;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataDayBean;", "Lkotlin/collections/ArrayList;", "dayData", "tf", "initView", "Dd", "isLocalOnly", "Ed", "ce", "onResume", "onPause", "Landroid/view/View;", "v", "onClick", "Sf", "", "gd", "Ljava/lang/Class;", "Landroidx/appcompat/app/AppCompatActivity;", "jd", "cd", "", "p", "Ljava/lang/String;", "wf", "()Ljava/lang/String;", "Lf", "(Ljava/lang/String;)V", "currentTempUnit", "q", "Z", "getShowWarning", "()Z", "setShowWarning", "(Z)V", "showWarning", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "r", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "mLowBatteryFeature", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "s", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "mFirmwareErrorStatusFeature", "getMFirstIn", "setMFirstIn", "mFirstIn", "Lcom/tplink/iot/kasadevices/kasasensor/features/KasaHubVersionLowerReminder;", "w", "Lpf0/f;", "Bf", "()Lcom/tplink/iot/kasadevices/kasasensor/features/KasaHubVersionLowerReminder;", "mHubVersionLowerReminder", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTHSDetailFragment extends TapoRemodelDeviceBaseFragment<FragmentKasaThsDetailBinding, THSDetailViewModel> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String currentTempUnit;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean showWarning;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private LowBatteryFeature mLowBatteryFeature;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private FirmwareErrorStatusFeature mFirmwareErrorStatusFeature;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean mFirstIn;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mHubVersionLowerReminder;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f42710x = new LinkedHashMap();

    public KasaTHSDetailFragment() {
        super(THSDetailViewModel.class);
        this.currentTempUnit = EnumTemperatureUnit.CELSIUS.getValue();
        this.showWarning = true;
        this.mFirstIn = true;
        this.mHubVersionLowerReminder = kotlin.b.b(new yf0.a<KasaHubVersionLowerReminder>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSDetailFragment$mHubVersionLowerReminder$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final KasaHubVersionLowerReminder invoke() {
                return new KasaHubVersionLowerReminder(this.this$0.getMDeviceIdMD5(), "1.2.1");
            }
        });
    }

    private final KasaHubVersionLowerReminder Bf() {
        return (KasaHubVersionLowerReminder) this.mHubVersionLowerReminder.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ff(KasaTHSDetailFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.w(this$0.requireActivity());
        this$0.sd().L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void If(KasaTHSDetailFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.iot.a0.F(this$0.getParentFragmentManager(), this$0.getMBaseALIoTDevice());
    }

    private final void Pf(boolean z11) {
        qd().f33239v.setImageResource(z11 ? R.drawable.ic_temperature_low_kasaui : R.drawable.ic_temperature_kasaui);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vf(KasaTHSDetailFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        SensorComfortConfigKasaStyleActivity.Companion companion = SensorComfortConfigKasaStyleActivity.INSTANCE;
        Context contextRequireContext = this$0.requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        companion.a(contextRequireContext, this$0.getMDeviceIdMD5(), this$0.currentTempUnit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xf(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ag(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void bg(com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataResult r7) {
        /*
            r6 = this;
            com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryData r0 = r7.getData()
            java.util.ArrayList r0 = r0.getDay()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L7e
            com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryData r0 = r7.getData()
            java.util.ArrayList r0 = r0.getDay()
            kotlin.jvm.internal.j.e(r0)
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r2
            if (r0 == 0) goto L7e
            androidx.databinding.ViewDataBinding r0 = r6.qd()
            com.tplink.iot.databinding.FragmentKasaThsDetailBinding r0 = (com.tplink.iot.databinding.FragmentKasaThsDetailBinding) r0
            com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart r0 = r0.A
            com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryData r2 = r7.getData()
            java.util.ArrayList r2 = r2.getDay()
            com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel r3 = r6.sd()
            com.tplink.iot.devices.ths.viewmodel.THSDetailViewModel r3 = (com.tplink.iot.devices.ths.viewmodel.THSDetailViewModel) r3
            androidx.lifecycle.LiveData r3 = r3.T0()
            java.lang.Object r3 = r3.getValue()
            com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r3 = (com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice) r3
            if (r3 == 0) goto L46
            java.lang.String r3 = r3.getTempUnit()
            if (r3 != 0) goto L5f
        L46:
            java.lang.String r3 = r6.getMDeviceIdMD5()
            com.tplink.libbasenetwork.base.BaseALIoTDevice r3 = com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager.W0(r3)
            if (r3 == 0) goto L54
            java.lang.Object r1 = r3.getLocalIoTDevice()
        L54:
            java.lang.String r3 = "null cannot be cast to non-null type com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice"
            kotlin.jvm.internal.j.f(r1, r3)
            com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r1 = (com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice) r1
            java.lang.String r3 = r1.getTempUnit()
        L5f:
            if (r3 != 0) goto L67
            com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit r1 = com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit.CELSIUS
            java.lang.String r3 = r1.getValue()
        L67:
            r0.setTemperatureData(r2, r3)
            androidx.databinding.ViewDataBinding r0 = r6.qd()
            com.tplink.iot.databinding.FragmentKasaThsDetailBinding r0 = (com.tplink.iot.databinding.FragmentKasaThsDetailBinding) r0
            com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart r0 = r0.f33233k
            com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryData r1 = r7.getData()
            java.util.ArrayList r1 = r1.getDay()
            r0.setHumidityData(r1)
            goto La0
        L7e:
            androidx.databinding.ViewDataBinding r0 = r6.qd()
            com.tplink.iot.databinding.FragmentKasaThsDetailBinding r0 = (com.tplink.iot.databinding.FragmentKasaThsDetailBinding) r0
            com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart r0 = r0.A
            java.lang.String r3 = "mContentExtBinding.tempChart"
            kotlin.jvm.internal.j.g(r0, r3)
            r3 = 0
            r4 = 2
            com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart.x(r0, r2, r3, r4, r1)
            androidx.databinding.ViewDataBinding r0 = r6.qd()
            com.tplink.iot.databinding.FragmentKasaThsDetailBinding r0 = (com.tplink.iot.databinding.FragmentKasaThsDetailBinding) r0
            com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart r0 = r0.f33233k
            java.lang.String r5 = "mContentExtBinding.humidityChart"
            kotlin.jvm.internal.j.g(r0, r5)
            com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart.x(r0, r2, r3, r4, r1)
        La0:
            com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryData r7 = r7.getData()
            java.util.ArrayList r7 = r7.getDay()
            r6.tf(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSDetailFragment.bg(com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataResult):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cg(boolean z11) {
        FragmentKasaThsDetailBinding fragmentKasaThsDetailBindingQd = qd();
        if (z11) {
            fragmentKasaThsDetailBindingQd.f33229e.setVisibility(8);
            fragmentKasaThsDetailBindingQd.f33227c.setVisibility(0);
        } else {
            fragmentKasaThsDetailBindingQd.f33227c.setVisibility(8);
            dg(sd().T0().getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if ((r6.getCurrentTempException() == 0.0f) != false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dg(com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r6) {
        /*
            r5 = this;
            androidx.databinding.ViewDataBinding r0 = r5.qd()
            com.tplink.iot.databinding.FragmentKasaThsDetailBinding r0 = (com.tplink.iot.databinding.FragmentKasaThsDetailBinding) r0
            androidx.cardview.widget.CardView r0 = r0.f33227c
            java.lang.String r1 = "mContentExtBinding.cvLowBattery"
            kotlin.jvm.internal.j.g(r0, r1)
            int r0 = r0.getVisibility()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L17
            r0 = r1
            goto L18
        L17:
            r0 = r2
        L18:
            if (r0 == 0) goto L1b
            return
        L1b:
            if (r6 == 0) goto L92
            boolean r0 = r5.showWarning
            if (r0 == 0) goto L92
            int r0 = r6.getCurrentHumidityException()
            r3 = 0
            if (r0 != 0) goto L36
            float r0 = r6.getCurrentTempException()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L32
            r0 = r1
            goto L33
        L32:
            r0 = r2
        L33:
            if (r0 == 0) goto L36
            goto L92
        L36:
            androidx.databinding.ViewDataBinding r0 = r5.qd()
            com.tplink.iot.databinding.FragmentKasaThsDetailBinding r0 = (com.tplink.iot.databinding.FragmentKasaThsDetailBinding) r0
            androidx.cardview.widget.CardView r0 = r0.f33229e
            r0.setVisibility(r2)
            androidx.databinding.ViewDataBinding r0 = r5.qd()
            com.tplink.iot.databinding.FragmentKasaThsDetailBinding r0 = (com.tplink.iot.databinding.FragmentKasaThsDetailBinding) r0
            android.widget.TextView r0 = r0.Y
            float r4 = r6.getCurrentTempException()
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r4 != 0) goto L53
            r4 = r1
            goto L54
        L53:
            r4 = r2
        L54:
            if (r4 == 0) goto L67
            int r4 = r6.getCurrentHumidityException()
            if (r4 == 0) goto L67
            r5.Pf(r1)
            r6 = 2131955790(0x7f13104e, float:1.9548117E38)
            java.lang.String r6 = r5.getString(r6)
            goto L8e
        L67:
            int r4 = r6.getCurrentHumidityException()
            if (r4 != 0) goto L84
            float r6 = r6.getCurrentTempException()
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 != 0) goto L76
            goto L77
        L76:
            r1 = r2
        L77:
            if (r1 != 0) goto L84
            r5.Pf(r2)
            r6 = 2131961917(0x7f13283d, float:1.9560544E38)
            java.lang.String r6 = r5.getString(r6)
            goto L8e
        L84:
            r5.Pf(r2)
            r6 = 2131961915(0x7f13283b, float:1.956054E38)
            java.lang.String r6 = r5.getString(r6)
        L8e:
            r0.setText(r6)
            return
        L92:
            androidx.databinding.ViewDataBinding r6 = r5.qd()
            com.tplink.iot.databinding.FragmentKasaThsDetailBinding r6 = (com.tplink.iot.databinding.FragmentKasaThsDetailBinding) r6
            androidx.cardview.widget.CardView r6 = r6.f33229e
            r0 = 8
            r6.setVisibility(r0)
            r5.Pf(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSDetailFragment.dg(com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void qf() {
        Bf().a(new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSDetailFragment$checkAndHandleH100FirmwareVersionLowerEvent$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return pf0.j.f86523a;
            }

            public final void invoke(boolean z11) {
                FragmentKasaThsDetailBinding fragmentKasaThsDetailBindingQd = this.this$0.qd();
                View root = fragmentKasaThsDetailBindingQd.f33240w.getRoot();
                kotlin.jvm.internal.j.g(root, "layoutHubVersionLowerTip.root");
                root.setVisibility(z11 ? 0 : 8);
                CardView cvChart = fragmentKasaThsDetailBindingQd.f33225a;
                kotlin.jvm.internal.j.g(cvChart, "cvChart");
                cvChart.setVisibility(z11 ^ true ? 0 : 8);
                TextView tvViewAll = fragmentKasaThsDetailBindingQd.X;
                kotlin.jvm.internal.j.g(tvViewAll, "tvViewAll");
                tvViewAll.setVisibility(z11 ^ true ? 0 : 8);
            }
        }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSDetailFragment$checkAndHandleH100FirmwareVersionLowerEvent$2
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.sd().L0();
            }
        });
    }

    private final void tf(ArrayList<THSHistoryDataDayBean> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            qd().L.setVisibility(8);
            return;
        }
        qd().L.setVisibility(8);
        for (THSHistoryDataDayBean tHSHistoryDataDayBean : arrayList) {
            if (tHSHistoryDataDayBean.getHmdtException() == -1000 || tHSHistoryDataDayBean.getHmdtException() == 0) {
                if (!(tHSHistoryDataDayBean.getTempException() == -1000.0f)) {
                    if (!(tHSHistoryDataDayBean.getTempException() == 0.0f)) {
                    }
                }
            }
            qd().L.setVisibility(0);
            return;
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    public void Dd() {
        super.Dd();
        KasaHubVersionLowerReminder kasaHubVersionLowerReminderBf = Bf();
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        kasaHubVersionLowerReminderBf.e(contextRequireContext);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    protected void Ed(boolean z11) {
        qd().f33228d.setEnabled(!z11);
        qd().f33228d.setAlpha(z11 ? 0.5f : 1.0f);
    }

    public final void Lf(String str) {
        kotlin.jvm.internal.j.h(str, "<set-?>");
        this.currentTempUnit = str;
    }

    public final void Sf() {
        THSComfortableTipsFragment tHSComfortableTipsFragmentKd = THSComfortableTipsFragment.INSTANCE.a().kd(new THSComfortableTipsFragment.b() { // from class: com.tplink.iot.kasadevices.kasasensor.view.c0
            @Override // com.tplink.iot.kasadevices.kasasensor.view.THSComfortableTipsFragment.b
            public final void d() {
                KasaTHSDetailFragment.Vf(this.f42753a);
            }
        });
        FragmentManager parentFragmentManager = getParentFragmentManager();
        kotlin.jvm.internal.j.g(parentFragmentManager, "parentFragmentManager");
        tHSComfortableTipsFragmentKd.showSingle(parentFragmentManager);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f42710x.clear();
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    public void ce() {
        super.ce();
        LiveData<IoTSubDevice> liveDataT0 = sd().T0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<IoTSubDevice, pf0.j> lVar = new yf0.l<IoTSubDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSDetailFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTSubDevice ioTSubDevice) {
                invoke2(ioTSubDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTSubDevice ioTSubDevice) {
                if (ioTSubDevice != null) {
                    KasaTHSDetailFragment kasaTHSDetailFragment = this.this$0;
                    FragmentKasaThsDetailBinding fragmentKasaThsDetailBindingQd = kasaTHSDetailFragment.qd();
                    fragmentKasaThsDetailBindingQd.Q.setText(tr.a.c(ioTSubDevice.getCurrentTemp(), ioTSubDevice.getTempUnit()));
                    TextView textView = fragmentKasaThsDetailBindingQd.H;
                    kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                    String str = String.format("%d%%", Arrays.copyOf(new Object[]{Integer.valueOf(ioTSubDevice.getCurrentHumidity())}, 1));
                    kotlin.jvm.internal.j.g(str, "format(format, *args)");
                    textView.setText(str);
                    kasaTHSDetailFragment.dg(ioTSubDevice);
                    TempHumidityLineChart tempHumidityLineChart = fragmentKasaThsDetailBindingQd.A;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(kasaTHSDetailFragment.getString(R.string.temperature));
                    sb2.append(kotlin.jvm.internal.j.c(ioTSubDevice.getTempUnit(), EnumTemperatureUnit.FAHRENHEIT.getValue()) ? "(℉)" : "(℃)");
                    tempHumidityLineChart.setChartTitle(sb2.toString());
                    fragmentKasaThsDetailBindingQd.f33233k.setChartTitle(kasaTHSDetailFragment.getString(R.string.humidity) + "(%)");
                    if (ioTSubDevice.getTempUnit() != null && !kotlin.jvm.internal.j.c(kasaTHSDetailFragment.getCurrentTempUnit(), ioTSubDevice.getTempUnit())) {
                        kasaTHSDetailFragment.qd().A.g(kotlin.jvm.internal.j.c(ioTSubDevice.getTempUnit(), EnumTemperatureUnit.CELSIUS.getValue()), false);
                    }
                    String tempUnit = ioTSubDevice.getTempUnit();
                    if (tempUnit == null) {
                        tempUnit = kasaTHSDetailFragment.getCurrentTempUnit();
                    } else {
                        kotlin.jvm.internal.j.g(tempUnit, "it.tempUnit ?: currentTempUnit");
                    }
                    kasaTHSDetailFragment.Lf(tempUnit);
                }
            }
        };
        liveDataT0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTHSDetailFragment.le(lVar, obj);
            }
        });
        MutableLiveData<THSHistoryDataResult> mutableLiveDataU0 = sd().U0();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<THSHistoryDataResult, pf0.j> lVar2 = new yf0.l<THSHistoryDataResult, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSDetailFragment$subscribeToViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(THSHistoryDataResult tHSHistoryDataResult) {
                invoke2(tHSHistoryDataResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(THSHistoryDataResult it) {
                KasaTHSDetailFragment kasaTHSDetailFragment = this.this$0;
                kotlin.jvm.internal.j.g(it, "it");
                kasaTHSDetailFragment.bg(it);
            }
        };
        mutableLiveDataU0.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTHSDetailFragment.Wf(lVar2, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataR0 = sd().R0();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar3 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSDetailFragment$subscribeToViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Boolean> aVar) {
                THSHistoryData data;
                Boolean boolA = aVar.a();
                if (boolA != null) {
                    KasaTHSDetailFragment kasaTHSDetailFragment = this.this$0;
                    boolean z11 = true;
                    if (!boolA.booleanValue()) {
                        com.tplink.libbaseui.base.utils.f0.A(kasaTHSDetailFragment.requireActivity(), R.string.common_operation_failed);
                        kasaTHSDetailFragment.qd().A.w(true, true);
                        kasaTHSDetailFragment.qd().f33233k.w(true, true);
                        kasaTHSDetailFragment.qd().A.r(null);
                        kasaTHSDetailFragment.qd().f33233k.r(null);
                        kasaTHSDetailFragment.qd().L.setVisibility(8);
                        return;
                    }
                    com.tplink.libbaseui.base.utils.f0.j();
                    THSHistoryDataResult value = kasaTHSDetailFragment.sd().U0().getValue();
                    ArrayList<THSHistoryDataDayBean> day = (value == null || (data = value.getData()) == null) ? null : data.getDay();
                    if (day != null && !day.isEmpty()) {
                        z11 = false;
                    }
                    TempHumidityLineChart tempHumidityLineChart = kasaTHSDetailFragment.qd().f33233k;
                    kotlin.jvm.internal.j.g(tempHumidityLineChart, "mContentExtBinding.humidityChart");
                    TempHumidityLineChart.x(tempHumidityLineChart, z11, false, 2, null);
                    TempHumidityLineChart tempHumidityLineChart2 = kasaTHSDetailFragment.qd().A;
                    kotlin.jvm.internal.j.g(tempHumidityLineChart2, "mContentExtBinding.tempChart");
                    TempHumidityLineChart.x(tempHumidityLineChart2, z11, false, 2, null);
                    if (z11) {
                        kasaTHSDetailFragment.qd().A.r(null);
                        kasaTHSDetailFragment.qd().f33233k.r(null);
                    }
                }
            }
        };
        mutableLiveDataR0.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTHSDetailFragment.Xf(lVar3, obj);
            }
        });
        LowBatteryFeature lowBatteryFeature = this.mLowBatteryFeature;
        if (lowBatteryFeature == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeature = null;
        }
        LiveData<LowBatteryStatus> liveDataK = lowBatteryFeature.k();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final yf0.l<LowBatteryStatus, pf0.j> lVar4 = new yf0.l<LowBatteryStatus, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSDetailFragment$subscribeToViewModel$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(LowBatteryStatus lowBatteryStatus) {
                invoke2(lowBatteryStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LowBatteryStatus lowBatteryStatus) {
                if (lowBatteryStatus != null) {
                    this.this$0.cg(lowBatteryStatus.a());
                }
            }
        };
        liveDataK.observe(viewLifecycleOwner4, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTHSDetailFragment.ag(lVar4, obj);
            }
        });
        if (sd().getIsUserRoleTypeDevice()) {
            return;
        }
        FirmwareErrorStatusFeature.Companion companion = FirmwareErrorStatusFeature.INSTANCE;
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        kotlin.jvm.internal.j.g(viewLifecycleOwner5, "viewLifecycleOwner");
        this.mFirmwareErrorStatusFeature = companion.a(viewLifecycleOwner5, qd().f33231g, sd().getFirmwareErrorStatusFeatureHelper(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSDetailFragment$subscribeToViewModel$5
            {
                super(0);
            }

            @Override // yf0.a
            public /* bridge */ /* synthetic */ pf0.j invoke() {
                invoke2();
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                RestartGuideCheckFragment restartGuideCheckFragmentA = RestartGuideCheckFragment.INSTANCE.a(this.this$0.getMDeviceIdMD5(), this.this$0.sd().getDeviceModel());
                final KasaTHSDetailFragment kasaTHSDetailFragment = this.this$0;
                restartGuideCheckFragmentA.td(new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaTHSDetailFragment$subscribeToViewModel$5$1$1
                    {
                        super(0);
                    }

                    @Override // yf0.a
                    public /* bridge */ /* synthetic */ pf0.j invoke() {
                        invoke2();
                        return pf0.j.f86523a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        FirmwareErrorStatusFeature firmwareErrorStatusFeature = kasaTHSDetailFragment.mFirmwareErrorStatusFeature;
                        if (firmwareErrorStatusFeature != null) {
                            firmwareErrorStatusFeature.b();
                        }
                    }
                });
                FragmentManager parentFragmentManager = this.this$0.getParentFragmentManager();
                kotlin.jvm.internal.j.g(parentFragmentManager, "parentFragmentManager");
                restartGuideCheckFragmentA.showSingle(parentFragmentManager);
            }
        });
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    public int gd() {
        return R.layout.fragment_kasa_ths_detail;
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    public void initView() {
        super.initView();
        pd().f31262i.setVisibility(8);
        LowBatteryFeature.Companion companion = LowBatteryFeature.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.j.g(viewLifecycleOwner, "viewLifecycleOwner");
        this.mLowBatteryFeature = companion.a(viewLifecycleOwner, getMDeviceIdMD5(), sd().getLowBatteryFeatureHelper());
        qd().f33231g.setCardRadius(0.0f);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasasensor.view.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTHSDetailFragment.Ff(this.f42755a, view);
            }
        };
        TempHumidityLineChart initView$lambda$1 = qd().A;
        kotlin.jvm.internal.j.g(initView$lambda$1, "initView$lambda$1");
        TempHumidityLineChart.x(initView$lambda$1, true, false, 2, null);
        TimeZone timeZoneD = com.tplink.libbaseui.base.utils.z.d(sd().getDeviceRegion());
        kotlin.jvm.internal.j.g(timeZoneD, "getDeviceTimeZone(mViewModel.deviceRegion)");
        initView$lambda$1.A(timeZoneD);
        initView$lambda$1.setOnRetryClickListener(onClickListener);
        TempHumidityLineChart initView$lambda$2 = qd().f33233k;
        kotlin.jvm.internal.j.g(initView$lambda$2, "initView$lambda$2");
        TempHumidityLineChart.x(initView$lambda$2, true, false, 2, null);
        TimeZone timeZoneD2 = com.tplink.libbaseui.base.utils.z.d(sd().getDeviceRegion());
        kotlin.jvm.internal.j.g(timeZoneD2, "getDeviceTimeZone(mViewModel.deviceRegion)");
        initView$lambda$2.A(timeZoneD2);
        initView$lambda$2.setOnRetryClickListener(onClickListener);
        com.tplink.iot.Utils.w0.o(qd().M, getString(R.string.switch_how_to_replace_battery), ContextCompat.getColor(requireContext(), R.color.common_iot_main_blue), new w0.i() { // from class: com.tplink.iot.kasadevices.kasasensor.view.e0
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                KasaTHSDetailFragment.If(this.f42757a);
            }
        });
        TextView textView = qd().f33240w.f37275d;
        textView.setTextColor(ContextCompat.getColor(requireContext(), R.color.common_iot_main_blue));
        textView.setBackgroundResource(R.drawable.common_button_background_kasaui);
        LayoutHubVersionLowerTipDetailCardBinding layoutHubVersionLowerTipDetailCardBinding = qd().f33240w;
        layoutHubVersionLowerTipDetailCardBinding.f37273b.setImageResource(R.drawable.ic_hub_version_low_kh100);
        layoutHubVersionLowerTipDetailCardBinding.f37272a.setCardElevation(0.0f);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    public Class<? extends AppCompatActivity> jd() {
        return KasaTHSSettingsActivity.class;
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = qd().f33240w.f37275d.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            KasaHubVersionLowerReminder kasaHubVersionLowerReminderBf = Bf();
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
            kasaHubVersionLowerReminderBf.b(contextRequireContext);
            return;
        }
        int id3 = qd().X.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            td(THSHistoryDataActivity.class, getMDeviceIdMD5());
            return;
        }
        int id4 = qd().f33236q.getId();
        if (numValueOf != null && numValueOf.intValue() == id4) {
            qd().f33229e.setVisibility(8);
            this.showWarning = false;
            return;
        }
        int id5 = qd().f33238s.getId();
        if (numValueOf != null && numValueOf.intValue() == id5) {
            com.tplink.iot.Utils.iot.a0.F(getParentFragmentManager(), getMBaseALIoTDevice());
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_retry) {
            com.tplink.libbaseui.base.utils.f0.w(requireActivity());
            sd().L0();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_warning) {
            Sf();
            return;
        }
        int id6 = qd().f33228d.getId();
        if (numValueOf == null || numValueOf.intValue() != id6) {
            super.onClick(view);
            return;
        }
        FeaturedActionHostActivity.Companion companion = FeaturedActionHostActivity.INSTANCE;
        Context contextRequireContext2 = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext2, "requireContext()");
        String mDeviceIdMD5 = getMDeviceIdMD5();
        BaseALIoTDevice mBaseALIoTDevice = getMBaseALIoTDevice();
        String deviceType = mBaseALIoTDevice != null ? mBaseALIoTDevice.getDeviceType() : null;
        BaseALIoTDevice mBaseALIoTDevice2 = getMBaseALIoTDevice();
        companion.a(contextRequireContext2, mDeviceIdMD5, deviceType, mBaseALIoTDevice2 != null ? mBaseALIoTDevice2.getDeviceModel() : null);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        sd().a1();
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.mFirstIn) {
            this.mFirstIn = false;
            sd().L0();
        }
        if (kotlin.text.t.C(sd().getDeviceModel(), "T315", false, 2, null)) {
            sd().Y0();
        }
        qf();
    }

    /* JADX INFO: renamed from: wf, reason: from getter */
    public final String getCurrentTempUnit() {
        return this.currentTempUnit;
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    public void cd() {
    }
}
