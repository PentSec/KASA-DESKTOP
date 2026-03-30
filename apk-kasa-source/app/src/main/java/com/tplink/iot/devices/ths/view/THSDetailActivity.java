package com.tplink.iot.devices.ths.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.LayoutThsDetailBottomExtBinding;
import com.tplink.iot.databinding.LayoutThsDetailContentExtBinding;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.iot.devicecommon.view.IoTDetailBaseActivity;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusFeature;
import com.tplink.iot.devicefeature.firmware.errorstatus.RestartGuideCheckFragment;
import com.tplink.iot.devicefeature.subgcompat.HubVersionLowerReminder;
import com.tplink.iot.devices.featuredactions.view.FeaturedActionHostActivity;
import com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart;
import com.tplink.iot.devices.ths.viewmodel.THSDetailViewModel;
import com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailActivity;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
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

/* JADX INFO: compiled from: THSDetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 M2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0001NB\u0007¢\u0006\u0004\bK\u0010LJ\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J$\u0010\u0015\u001a\u00020\u00052\u001a\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0014J\b\u0010\u0019\u001a\u00020\u0005H\u0014J\b\u0010\u001a\u001a\u00020\u0005H\u0017J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010 \u001a\u00020\u001eH\u0016J\u0010\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0016J\b\u0010%\u001a\u00020\u001bH\u0016J\u0010\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020'0&H\u0016J\u0012\u0010+\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010)H\u0016R\"\u00102\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00109\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010D\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u00104\u001a\u0004\bB\u00106\"\u0004\bC\u00108R\u001b\u0010J\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I¨\u0006O"}, d2 = {"Lcom/tplink/iot/devices/ths/view/THSDetailActivity;", "Lcom/tplink/iot/devicecommon/view/IoTDetailBaseActivity;", "Lcom/tplink/iot/databinding/LayoutThsDetailContentExtBinding;", "Lcom/tplink/iot/databinding/LayoutThsDetailBottomExtBinding;", "Lcom/tplink/iot/devices/ths/viewmodel/THSDetailViewModel;", "Lpf0/j;", "hi", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "thsDevice", "ui", "", "show", "ti", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataResult;", "data", "si", "li", "Ljava/util/ArrayList;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataDayBean;", "Lkotlin/collections/ArrayList;", "dayData", "ii", "initView", "loadData", "onResume", "onPause", "subscribeToViewModel", "", "nh", "lh", "", "ph", "qh", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Lcom/tplink/iot/view/feedback/EnumFeedbackCategory;", "rh", "mh", "Ljava/lang/Class;", "Landroidx/appcompat/app/AppCompatActivity;", "oh", "Landroid/view/View;", "v", "onClick", "p", "Ljava/lang/String;", "ji", "()Ljava/lang/String;", "pi", "(Ljava/lang/String;)V", "currentTemp", "q", "Z", "getShowWarning", "()Z", "setShowWarning", "(Z)V", "showWarning", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "r", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "mLowBatteryFeature", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "s", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "mFirmwareErrorStatusFeature", "getFirstIn", "setFirstIn", "firstIn", "Lcom/tplink/iot/devicefeature/subgcompat/HubVersionLowerReminder;", "w", "Lpf0/f;", "ki", "()Lcom/tplink/iot/devicefeature/subgcompat/HubVersionLowerReminder;", "mHubVersionLowerReminder", "<init>", "()V", "y", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSDetailActivity extends IoTDetailBaseActivity<LayoutThsDetailContentExtBinding, LayoutThsDetailBottomExtBinding, THSDetailViewModel> {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String currentTemp;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean showWarning;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private LowBatteryFeature mLowBatteryFeature;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private FirmwareErrorStatusFeature mFirmwareErrorStatusFeature;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean firstIn;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mHubVersionLowerReminder;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f41319x = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devices.ths.view.THSDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: THSDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devices/ths/view/THSDetailActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            if (com.tplink.libbaseui.base.core.m.i()) {
                KasaSensorDetailActivity.INSTANCE.a(context, deviceIdMD5);
                return;
            }
            Intent intent = new Intent(context, (Class<?>) THSDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public THSDetailActivity() {
        super(THSDetailViewModel.class);
        this.currentTemp = EnumTemperatureUnit.CELSIUS.getValue();
        this.showWarning = true;
        this.firstIn = true;
        this.mHubVersionLowerReminder = kotlin.b.b(new yf0.a<HubVersionLowerReminder>() { // from class: com.tplink.iot.devices.ths.view.THSDetailActivity$mHubVersionLowerReminder$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final HubVersionLowerReminder invoke() {
                return new HubVersionLowerReminder(this.this$0.getMDeviceIdMD5(), "1.2.1");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ LayoutThsDetailContentExtBinding ai(THSDetailActivity tHSDetailActivity) {
        return tHSDetailActivity.xh();
    }

    public static final /* synthetic */ THSDetailViewModel di(THSDetailActivity tHSDetailActivity) {
        return tHSDetailActivity.yh();
    }

    private final void hi() {
        ki().a(new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.devices.ths.view.THSDetailActivity$checkAndHandleH100FirmwareVersionLowerEvent$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return pf0.j.f86523a;
            }

            public final void invoke(boolean z11) {
                LayoutThsDetailContentExtBinding layoutThsDetailContentExtBindingAi = THSDetailActivity.ai(this.this$0);
                View root = layoutThsDetailContentExtBindingAi.f38241w.getRoot();
                kotlin.jvm.internal.j.g(root, "layoutHubVersionLowerTip.root");
                root.setVisibility(z11 ? 0 : 8);
                CardView cvChart = layoutThsDetailContentExtBindingAi.f38226a;
                kotlin.jvm.internal.j.g(cvChart, "cvChart");
                cvChart.setVisibility(z11 ^ true ? 0 : 8);
                TextView tvViewAll = layoutThsDetailContentExtBindingAi.P;
                kotlin.jvm.internal.j.g(tvViewAll, "tvViewAll");
                tvViewAll.setVisibility(z11 ^ true ? 0 : 8);
            }
        }, new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.ths.view.THSDetailActivity$checkAndHandleH100FirmwareVersionLowerEvent$2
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
                THSDetailActivity.di(this.this$0).L0();
            }
        });
    }

    private final void ii(ArrayList<THSHistoryDataDayBean> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            xh().H.setVisibility(8);
            return;
        }
        xh().H.setVisibility(8);
        for (THSHistoryDataDayBean tHSHistoryDataDayBean : arrayList) {
            if (tHSHistoryDataDayBean.getHmdtException() == -1000 || tHSHistoryDataDayBean.getHmdtException() == 0) {
                if (!(tHSHistoryDataDayBean.getTempException() == -1000.0f)) {
                    if (!(tHSHistoryDataDayBean.getTempException() == 0.0f)) {
                    }
                }
            }
            xh().H.setVisibility(0);
            return;
        }
    }

    private final HubVersionLowerReminder ki() {
        return (HubVersionLowerReminder) this.mHubVersionLowerReminder.getValue();
    }

    private final void li() {
        String deviceModel = yh().getDeviceModel();
        FeaturedActionHostActivity.Companion companion = FeaturedActionHostActivity.INSTANCE;
        String mDeviceIdMD5 = getMDeviceIdMD5();
        BaseALIoTDevice baseALIoTDeviceTh = getMBaseALIoTDevice();
        companion.a(this, mDeviceIdMD5, baseALIoTDeviceTh != null ? baseALIoTDeviceTh.getDeviceType() : null, deviceModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mi(THSDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.iot.a0.F(this$0.getSupportFragmentManager(), this$0.getMBaseALIoTDevice());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ni(THSDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.w(this$0);
        this$0.yh().L0();
    }

    public static final void oi(Context context, String str) {
        INSTANCE.a(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ri(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void si(com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataResult r7) {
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
            androidx.databinding.ViewDataBinding r0 = r6.xh()
            com.tplink.iot.databinding.LayoutThsDetailContentExtBinding r0 = (com.tplink.iot.databinding.LayoutThsDetailContentExtBinding) r0
            com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart r0 = r0.f38243y
            com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryData r2 = r7.getData()
            java.util.ArrayList r2 = r2.getDay()
            com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel r3 = r6.yh()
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
            androidx.databinding.ViewDataBinding r0 = r6.xh()
            com.tplink.iot.databinding.LayoutThsDetailContentExtBinding r0 = (com.tplink.iot.databinding.LayoutThsDetailContentExtBinding) r0
            com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart r0 = r0.f38234k
            com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryData r1 = r7.getData()
            java.util.ArrayList r1 = r1.getDay()
            r0.setHumidityData(r1)
            goto La0
        L7e:
            androidx.databinding.ViewDataBinding r0 = r6.xh()
            com.tplink.iot.databinding.LayoutThsDetailContentExtBinding r0 = (com.tplink.iot.databinding.LayoutThsDetailContentExtBinding) r0
            com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart r0 = r0.f38243y
            java.lang.String r3 = "mContentExtBinding.tempChart"
            kotlin.jvm.internal.j.g(r0, r3)
            r3 = 0
            r4 = 2
            com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart.x(r0, r2, r3, r4, r1)
            androidx.databinding.ViewDataBinding r0 = r6.xh()
            com.tplink.iot.databinding.LayoutThsDetailContentExtBinding r0 = (com.tplink.iot.databinding.LayoutThsDetailContentExtBinding) r0
            com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart r0 = r0.f38234k
            java.lang.String r5 = "mContentExtBinding.humidityChart"
            kotlin.jvm.internal.j.g(r0, r5)
            com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart.x(r0, r2, r3, r4, r1)
        La0:
            com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryData r7 = r7.getData()
            java.util.ArrayList r7 = r7.getDay()
            r6.ii(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.ths.view.THSDetailActivity.si(com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataResult):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ti(boolean z11) {
        LayoutThsDetailContentExtBinding layoutThsDetailContentExtBindingXh = xh();
        if (z11) {
            layoutThsDetailContentExtBindingXh.f38229d.setVisibility(8);
            layoutThsDetailContentExtBindingXh.f38228c.setVisibility(0);
        } else {
            layoutThsDetailContentExtBindingXh.f38228c.setVisibility(8);
            ui(yh().T0().getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001a, code lost:
    
        if ((r6.getCurrentTempException() == 0.0f) != false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ui(com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L70
            boolean r0 = r5.showWarning
            if (r0 == 0) goto L70
            int r0 = r6.getCurrentHumidityException()
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != 0) goto L1d
            float r0 = r6.getCurrentTempException()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L19
            r0 = r1
            goto L1a
        L19:
            r0 = r3
        L1a:
            if (r0 == 0) goto L1d
            goto L70
        L1d:
            androidx.databinding.ViewDataBinding r0 = r5.xh()
            com.tplink.iot.databinding.LayoutThsDetailContentExtBinding r0 = (com.tplink.iot.databinding.LayoutThsDetailContentExtBinding) r0
            android.widget.TextView r0 = r0.Q
            float r4 = r6.getCurrentTempException()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 != 0) goto L2f
            r4 = r1
            goto L30
        L2f:
            r4 = r3
        L30:
            if (r4 == 0) goto L40
            int r4 = r6.getCurrentHumidityException()
            if (r4 == 0) goto L40
            r6 = 2131955790(0x7f13104e, float:1.9548117E38)
            java.lang.String r6 = r5.getString(r6)
            goto L61
        L40:
            int r4 = r6.getCurrentHumidityException()
            if (r4 != 0) goto L5a
            float r6 = r6.getCurrentTempException()
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 != 0) goto L4f
            goto L50
        L4f:
            r1 = r3
        L50:
            if (r1 != 0) goto L5a
            r6 = 2131961917(0x7f13283d, float:1.9560544E38)
            java.lang.String r6 = r5.getString(r6)
            goto L61
        L5a:
            r6 = 2131961915(0x7f13283b, float:1.956054E38)
            java.lang.String r6 = r5.getString(r6)
        L61:
            r0.setText(r6)
            androidx.databinding.ViewDataBinding r6 = r5.xh()
            com.tplink.iot.databinding.LayoutThsDetailContentExtBinding r6 = (com.tplink.iot.databinding.LayoutThsDetailContentExtBinding) r6
            androidx.cardview.widget.CardView r6 = r6.f38229d
            r6.setVisibility(r3)
            return
        L70:
            androidx.databinding.ViewDataBinding r6 = r5.xh()
            com.tplink.iot.databinding.LayoutThsDetailContentExtBinding r6 = (com.tplink.iot.databinding.LayoutThsDetailContentExtBinding) r6
            androidx.cardview.widget.CardView r6 = r6.f38229d
            r0 = 8
            r6.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.ths.view.THSDetailActivity.ui(com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice):void");
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void initView() {
        super.initView();
        uh().f25741r.setBackgroundColor(ContextCompat.getColor(this, R.color.common_iot_bg));
        this.mLowBatteryFeature = LowBatteryFeature.INSTANCE.a(this, getMDeviceIdMD5(), yh().getLowBatteryFeatureHelper());
        TempHumidityLineChart tempHumidityLineChart = xh().f38243y;
        kotlin.jvm.internal.j.g(tempHumidityLineChart, "mContentExtBinding.tempChart");
        TempHumidityLineChart.x(tempHumidityLineChart, true, false, 2, null);
        TempHumidityLineChart tempHumidityLineChart2 = xh().f38234k;
        kotlin.jvm.internal.j.g(tempHumidityLineChart2, "mContentExtBinding.humidityChart");
        TempHumidityLineChart.x(tempHumidityLineChart2, true, false, 2, null);
        w0.o(xh().I, getString(R.string.switch_how_to_replace_battery), ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.devices.ths.view.p
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                THSDetailActivity.mi(this.f41543a);
            }
        });
        TempHumidityLineChart tempHumidityLineChart3 = xh().f38243y;
        TimeZone timeZoneD = com.tplink.libbaseui.base.utils.z.d(yh().getDeviceRegion());
        kotlin.jvm.internal.j.g(timeZoneD, "getDeviceTimeZone(mViewModel.deviceRegion)");
        tempHumidityLineChart3.A(timeZoneD);
        TempHumidityLineChart tempHumidityLineChart4 = xh().f38234k;
        TimeZone timeZoneD2 = com.tplink.libbaseui.base.utils.z.d(yh().getDeviceRegion());
        kotlin.jvm.internal.j.g(timeZoneD2, "getDeviceTimeZone(\n     … mViewModel.deviceRegion)");
        tempHumidityLineChart4.A(timeZoneD2);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.tplink.iot.devices.ths.view.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                THSDetailActivity.ni(this.f41544a, view);
            }
        };
        xh().f38243y.setOnRetryClickListener(onClickListener);
        xh().f38234k.setOnRetryClickListener(onClickListener);
    }

    /* JADX INFO: renamed from: ji, reason: from getter */
    public final String getCurrentTemp() {
        return this.currentTemp;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int lh() {
        return R.layout.layout_ths_detail_bottom_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void loadData() {
        ki().e(this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int mh() {
        return wh().f38220b.getMeasuredHeight();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int nh() {
        return R.layout.layout_ths_detail_content_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public Class<? extends AppCompatActivity> oh() {
        return THSSettingsActivity.class;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_subg_update_hub) {
            ki().c(this);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_view_all) {
            uo.x.p(getMDeviceIdMD5());
            gotoActivityByDeviceIdMD5(THSHistoryDataActivity.class, getMDeviceIdMD5());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.iv_close) {
            xh().f38229d.setVisibility(8);
            this.showWarning = false;
        } else if (numValueOf != null && numValueOf.intValue() == R.id.iv_low_battery_more) {
            com.tplink.iot.Utils.iot.a0.F(getSupportFragmentManager(), getMBaseALIoTDevice());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_retry) {
            com.tplink.libbaseui.base.utils.f0.w(this);
            uo.x.B(getMDeviceIdMD5());
            yh().L0();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.item_smart_scene) {
            li();
        }
        super.onClick(view);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        yh().a1();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.firstIn) {
            this.firstIn = false;
            yh().L0();
        }
        if (kotlin.text.t.C(yh().getDeviceModel(), "T315", false, 2, null)) {
            yh().Y0();
        }
        hi();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public String ph() {
        String string = getString(R.string.sensor_param);
        kotlin.jvm.internal.j.g(string, "getString(R.string.sensor_param)");
        return string;
    }

    public final void pi(String str) {
        kotlin.jvm.internal.j.h(str, "<set-?>");
        this.currentTemp = str;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public String qh() {
        String string = getString(R.string.iot_temperature_humidity_sensors);
        kotlin.jvm.internal.j.g(string, "getString(R.string.iot_t…erature_humidity_sensors)");
        return string;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public EnumFeedbackCategory rh(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        return EnumFeedbackCategory.SENSOR;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    @SuppressLint({"SetTextI18n"})
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<IoTSubDevice> liveDataT0 = yh().T0();
        final yf0.l<IoTSubDevice, pf0.j> lVar = new yf0.l<IoTSubDevice, pf0.j>() { // from class: com.tplink.iot.devices.ths.view.THSDetailActivity.subscribeToViewModel.1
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
                    THSDetailActivity tHSDetailActivity = THSDetailActivity.this;
                    LayoutThsDetailContentExtBinding layoutThsDetailContentExtBindingAi = THSDetailActivity.ai(tHSDetailActivity);
                    layoutThsDetailContentExtBindingAi.L.setText(tr.a.c(ioTSubDevice.getCurrentTemp(), ioTSubDevice.getTempUnit()));
                    TextView textView = layoutThsDetailContentExtBindingAi.A;
                    kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                    String str = String.format("%d%%", Arrays.copyOf(new Object[]{Integer.valueOf(ioTSubDevice.getCurrentHumidity())}, 1));
                    kotlin.jvm.internal.j.g(str, "format(format, *args)");
                    textView.setText(str);
                    tHSDetailActivity.ui(ioTSubDevice);
                    TempHumidityLineChart tempHumidityLineChart = layoutThsDetailContentExtBindingAi.f38243y;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(tHSDetailActivity.getString(R.string.temperature));
                    sb2.append(kotlin.jvm.internal.j.c(ioTSubDevice.getTempUnit(), EnumTemperatureUnit.FAHRENHEIT.getValue()) ? "(℉)" : "(℃)");
                    tempHumidityLineChart.setChartTitle(sb2.toString());
                    layoutThsDetailContentExtBindingAi.f38234k.setChartTitle(tHSDetailActivity.getString(R.string.humidity) + "(%)");
                    if (ioTSubDevice.getTempUnit() != null && !kotlin.jvm.internal.j.c(tHSDetailActivity.getCurrentTemp(), ioTSubDevice.getTempUnit())) {
                        THSDetailActivity.ai(tHSDetailActivity).f38243y.g(kotlin.jvm.internal.j.c(ioTSubDevice.getTempUnit(), EnumTemperatureUnit.CELSIUS.getValue()), false);
                    }
                    String tempUnit = ioTSubDevice.getTempUnit();
                    if (tempUnit == null) {
                        tempUnit = tHSDetailActivity.getCurrentTemp();
                    } else {
                        kotlin.jvm.internal.j.g(tempUnit, "it.tempUnit ?: currentTemp");
                    }
                    tHSDetailActivity.pi(tempUnit);
                }
            }
        };
        liveDataT0.observe(this, new Observer() { // from class: com.tplink.iot.devices.ths.view.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                THSDetailActivity.qi(lVar, obj);
            }
        });
        MutableLiveData<THSHistoryDataResult> mutableLiveDataU0 = yh().U0();
        final yf0.l<THSHistoryDataResult, pf0.j> lVar2 = new yf0.l<THSHistoryDataResult, pf0.j>() { // from class: com.tplink.iot.devices.ths.view.THSDetailActivity.subscribeToViewModel.2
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
                THSDetailActivity tHSDetailActivity = THSDetailActivity.this;
                kotlin.jvm.internal.j.g(it, "it");
                tHSDetailActivity.si(it);
            }
        };
        mutableLiveDataU0.observe(this, new Observer() { // from class: com.tplink.iot.devices.ths.view.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                THSDetailActivity.ri(lVar2, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataR0 = yh().R0();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar3 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.devices.ths.view.THSDetailActivity.subscribeToViewModel.3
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
                    THSDetailActivity tHSDetailActivity = THSDetailActivity.this;
                    boolean z11 = true;
                    if (!boolA.booleanValue()) {
                        com.tplink.libbaseui.base.utils.f0.A(tHSDetailActivity, R.string.common_operation_failed);
                        THSDetailActivity.ai(tHSDetailActivity).f38243y.w(true, true);
                        THSDetailActivity.ai(tHSDetailActivity).f38234k.w(true, true);
                        THSDetailActivity.ai(tHSDetailActivity).f38243y.r(null);
                        THSDetailActivity.ai(tHSDetailActivity).f38234k.r(null);
                        THSDetailActivity.ai(tHSDetailActivity).H.setVisibility(8);
                        return;
                    }
                    com.tplink.libbaseui.base.utils.f0.j();
                    THSHistoryDataResult value = THSDetailActivity.di(tHSDetailActivity).U0().getValue();
                    ArrayList<THSHistoryDataDayBean> day = (value == null || (data = value.getData()) == null) ? null : data.getDay();
                    if (day != null && !day.isEmpty()) {
                        z11 = false;
                    }
                    TempHumidityLineChart tempHumidityLineChart = THSDetailActivity.ai(tHSDetailActivity).f38234k;
                    kotlin.jvm.internal.j.g(tempHumidityLineChart, "mContentExtBinding.humidityChart");
                    TempHumidityLineChart.x(tempHumidityLineChart, z11, false, 2, null);
                    TempHumidityLineChart tempHumidityLineChart2 = THSDetailActivity.ai(tHSDetailActivity).f38243y;
                    kotlin.jvm.internal.j.g(tempHumidityLineChart2, "mContentExtBinding.tempChart");
                    TempHumidityLineChart.x(tempHumidityLineChart2, z11, false, 2, null);
                    if (z11) {
                        THSDetailActivity.ai(tHSDetailActivity).f38243y.r(null);
                        THSDetailActivity.ai(tHSDetailActivity).f38234k.r(null);
                    }
                }
            }
        };
        mutableLiveDataR0.observe(this, new Observer() { // from class: com.tplink.iot.devices.ths.view.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                THSDetailActivity.Qh(lVar3, obj);
            }
        });
        LowBatteryFeature lowBatteryFeature = this.mLowBatteryFeature;
        if (lowBatteryFeature == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeature = null;
        }
        LiveData<LowBatteryStatus> liveDataK = lowBatteryFeature.k();
        final yf0.l<LowBatteryStatus, pf0.j> lVar4 = new yf0.l<LowBatteryStatus, pf0.j>() { // from class: com.tplink.iot.devices.ths.view.THSDetailActivity.subscribeToViewModel.4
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
                    THSDetailActivity.this.ti(lowBatteryStatus.a());
                }
            }
        };
        liveDataK.observe(this, new Observer() { // from class: com.tplink.iot.devices.ths.view.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                THSDetailActivity.subscribeToViewModel$lambda$5(lVar4, obj);
            }
        });
        if (yh().getIsUserRoleTypeDevice()) {
            return;
        }
        this.mFirmwareErrorStatusFeature = FirmwareErrorStatusFeature.INSTANCE.a(this, xh().f38231f, yh().getFirmwareErrorStatusFeatureHelper(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.ths.view.THSDetailActivity.subscribeToViewModel.5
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
                RestartGuideCheckFragment restartGuideCheckFragmentA = RestartGuideCheckFragment.INSTANCE.a(THSDetailActivity.this.getMDeviceIdMD5(), THSDetailActivity.di(THSDetailActivity.this).getDeviceModel());
                final THSDetailActivity tHSDetailActivity = THSDetailActivity.this;
                restartGuideCheckFragmentA.td(new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.ths.view.THSDetailActivity$subscribeToViewModel$5$1$1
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
                        FirmwareErrorStatusFeature firmwareErrorStatusFeature = tHSDetailActivity.mFirmwareErrorStatusFeature;
                        if (firmwareErrorStatusFeature != null) {
                            firmwareErrorStatusFeature.b();
                        }
                    }
                });
                FragmentManager supportFragmentManager = tHSDetailActivity.getSupportFragmentManager();
                kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
                restartGuideCheckFragmentA.showSingle(supportFragmentManager);
            }
        });
    }
}
