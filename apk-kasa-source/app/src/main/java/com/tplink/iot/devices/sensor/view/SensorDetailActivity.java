package com.tplink.iot.devices.sensor.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.adapter.iotsensor.SensorTriggerLogAdapter;
import com.tplink.iot.adapter.iotsensor.SensorTriggerLogDecoration;
import com.tplink.iot.adapter.iotsensor.SensorTriggerLogItem;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.databinding.LayoutSensorDetailBottomExtBinding;
import com.tplink.iot.databinding.LayoutSensorDetailContentExtBinding;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.iot.devicecommon.view.IoTDetailBaseActivity;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusFeature;
import com.tplink.iot.devicefeature.firmware.errorstatus.RestartGuideCheckFragment;
import com.tplink.iot.devicefeature.subgcompat.HubVersionLowerReminder;
import com.tplink.iot.devices.featuredactions.view.FeaturedActionHostActivity;
import com.tplink.iot.devices.sensor.viewmodel.SensorDetailViewModel;
import com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailActivity;
import com.tplink.iot.view.feedback.EnumFeedbackCategory;
import com.tplink.iot.widget.LowBatteryView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.widget.SmartRefreshFooter;
import com.tplink.libbaseui.base.widget.refreshlayout.SmartRefreshHeader;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;
import com.tplink.libtapoiotnetwork.enumerate.EnumWaterLeakStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLog;
import com.tplink.libtpnetwork.enumerate.EnumNotificationMsgType;
import hq.LowBatteryStatus;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SensorDetailActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 W2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u00020\u0005:\u0001XB\u0007¢\u0006\u0004\bU\u0010VJ\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\u0016\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0006H\u0002J\b\u0010\u0013\u001a\u00020\u0006H\u0002J\u0012\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0006H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0003J\b\u0010\u001a\u001a\u00020\u0006H\u0002J\b\u0010\u001b\u001a\u00020\u0006H\u0002J&\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\r0\u001dj\b\u0012\u0004\u0012\u00020\r`\u001e2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\u0016\u0010 \u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002J\b\u0010!\u001a\u00020\u0010H\u0002J\u0012\u0010\"\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0010H\u0014J\b\u0010%\u001a\u00020\u0006H\u0016J\b\u0010&\u001a\u00020\u0006H\u0016J\b\u0010'\u001a\u00020\u0006H\u0016J\u0012\u0010*\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010(H\u0016J\b\u0010+\u001a\u00020\u0006H\u0016J\b\u0010,\u001a\u00020\u0006H\u0014J\u0014\u0010/\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016J\b\u00100\u001a\u00020\u0018H\u0016J\b\u00101\u001a\u00020\u0018H\u0016J\b\u00102\u001a\u00020-H\u0016J\b\u00103\u001a\u00020-H\u0016J\u0010\u00105\u001a\u0002042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u00106\u001a\u00020\u0018H\u0016J\u0010\u00109\u001a\n\u0012\u0006\b\u0001\u0012\u00020807H\u0016R\u0018\u0010<\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010>R\u0016\u0010H\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u001b\u0010R\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010>¨\u0006Y"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/SensorDetailActivity;", "Lcom/tplink/iot/devicecommon/view/IoTDetailBaseActivity;", "Lcom/tplink/iot/databinding/LayoutSensorDetailContentExtBinding;", "Lcom/tplink/iot/databinding/LayoutSensorDetailBottomExtBinding;", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorDetailViewModel;", "Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter$a;", "Lpf0/j;", "xi", "Ei", "yi", "Di", "Hi", "", "Lcom/tplink/iot/adapter/iotsensor/a;", "logs", "ri", "", "Ai", "Ji", "Ii", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "Ti", "Ri", "", "si", "Si", "wi", "list", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "ti", "vi", "Bi", "Li", "isLocalOnly", "Ch", "initData", "initView", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "loadData", "onResume", "", "smartId", "w1", "nh", "lh", "ph", "qh", "Lcom/tplink/iot/view/feedback/EnumFeedbackCategory;", "rh", "mh", "Ljava/lang/Class;", "Landroidx/appcompat/app/AppCompatActivity;", "oh", "p", "Ljava/lang/String;", "mNotificationMsgType", "q", "Z", "mFrequentlyTriggerDialogHasShown", "Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter;", "r", "Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter;", "mTriggerLogAdapter", "s", "mIsLogLoaded", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "mLowBatteryFeature", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "w", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "mFirmwareErrorStatusFeature", "Lcom/tplink/iot/devicefeature/subgcompat/HubVersionLowerReminder;", "x", "Lpf0/f;", "ui", "()Lcom/tplink/iot/devicefeature/subgcompat/HubVersionLowerReminder;", "mWaterLeakSensorHubVersionLowerReminder", "y", "filterLogsEnabled", "<init>", "()V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorDetailActivity extends IoTDetailBaseActivity<LayoutSensorDetailContentExtBinding, LayoutSensorDetailBottomExtBinding, SensorDetailViewModel> implements SensorTriggerLogAdapter.a {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private String mNotificationMsgType;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean mFrequentlyTriggerDialogHasShown;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private SensorTriggerLogAdapter mTriggerLogAdapter;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean mIsLogLoaded;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private LowBatteryFeature mLowBatteryFeature;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private FirmwareErrorStatusFeature mFirmwareErrorStatusFeature;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mWaterLeakSensorHubVersionLowerReminder;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean filterLogsEnabled;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Map<Integer, View> f40893z = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devices.sensor.view.SensorDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SensorDetailActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J \u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0007R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/devices/sensor/view/SensorDetailActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "notificationMsgType", "b", "EXTRA_NOTIFICATION_MSG_TYPE", "Ljava/lang/String;", "", "MAX_NUM_OF_LOGS", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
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
            Intent intent = new Intent(context, (Class<?>) SensorDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        public final void b(Context context, String deviceIdMD5, String notificationMsgType) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(notificationMsgType, "notificationMsgType");
            if (com.tplink.libbaseui.base.core.m.i()) {
                KasaSensorDetailActivity.INSTANCE.b(context, deviceIdMD5, notificationMsgType);
                return;
            }
            Intent intent = new Intent(context, (Class<?>) SensorDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("NotificationMsgTypeExtra", notificationMsgType);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public SensorDetailActivity() {
        super(SensorDetailViewModel.class);
        this.mWaterLeakSensorHubVersionLowerReminder = kotlin.b.b(new yf0.a<HubVersionLowerReminder>() { // from class: com.tplink.iot.devices.sensor.view.SensorDetailActivity$mWaterLeakSensorHubVersionLowerReminder$2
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

    private final boolean Ai() {
        String str = yh().getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String();
        return kotlin.jvm.internal.j.c(str, "S200B") || kotlin.jvm.internal.j.c(str, "S200D") || kotlin.jvm.internal.j.c(str, "T100") || kotlin.jvm.internal.j.c(str, "T110") || kotlin.jvm.internal.j.c(str, "T300");
    }

    private final boolean Bi() {
        return com.tplink.iot.Utils.iot.a0.B(getMBaseALIoTDevice(), EnumWaterLeakStatus.WATER_LEAK);
    }

    public static final void Ci(Context context, String str, String str2) {
        INSTANCE.b(context, str, str2);
    }

    private final void Di() {
        uh().f25745x.l();
        yh().E1();
    }

    private final void Ei() {
        TPSmartRefreshLayout tPSmartRefreshLayout = xh().f38081k;
        tPSmartRefreshLayout.P(new SmartRefreshFooter(this));
        tPSmartRefreshLayout.H(false);
        tPSmartRefreshLayout.F(true);
        tPSmartRefreshLayout.G(true);
        tPSmartRefreshLayout.M(new a7.e() { // from class: com.tplink.iot.devices.sensor.view.r0
            @Override // a7.e
            public final void n(x6.f fVar) {
                SensorDetailActivity.Fi(this.f41020a, fVar);
            }
        });
        TPSmartRefreshLayout tPSmartRefreshLayout2 = uh().f25745x;
        tPSmartRefreshLayout2.H(true);
        tPSmartRefreshLayout2.R(new SmartRefreshHeader(this));
        tPSmartRefreshLayout2.O(new a7.g() { // from class: com.tplink.iot.devices.sensor.view.s0
            @Override // a7.g
            public final void c(x6.f fVar) {
                SensorDetailActivity.Gi(this.f41023a, fVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fi(SensorDetailActivity this$0, x6.f it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        CardView cardView = this$0.uh().f25731c;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        if (cardView.getVisibility() == 0) {
            this$0.yh().A1();
        } else {
            this$0.yh().x1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gi(SensorDetailActivity this$0, x6.f it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        CardView cardView = this$0.uh().f25731c;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        if (cardView.getVisibility() == 0) {
            this$0.yh().K1();
        } else {
            this$0.yh().H1();
        }
        this$0.yh().c1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Hi() {
        LayoutSensorDetailContentExtBinding layoutSensorDetailContentExtBindingXh = xh();
        if (this.filterLogsEnabled) {
            layoutSensorDetailContentExtBindingXh.f38079g.setImageResource(R.mipmap.nav_blue_filter);
            xh().f38074b.setVisibility(0);
        } else {
            layoutSensorDetailContentExtBindingXh.f38079g.setImageResource(R.mipmap.nav_black_filter);
            xh().f38074b.setVisibility(8);
        }
    }

    private final void Ii() {
        com.tplink.iot.Utils.iot.a0.F(getSupportFragmentManager(), getMBaseALIoTDevice());
    }

    private final void Ji() {
        BaseALIoTDevice baseALIoTDeviceTh;
        String str = this.mNotificationMsgType;
        if (str == null || (baseALIoTDeviceTh = getMBaseALIoTDevice()) == null || EnumNotificationMsgType.fromString(str) != EnumNotificationMsgType.TAPO_SENSOR_FREQUENTLY_TRIGGERED || this.mFrequentlyTriggerDialogHasShown) {
            return;
        }
        this.mFrequentlyTriggerDialogHasShown = true;
        String string = getString(R.string.sensor_trigger_frequently_desc_v2, com.tplink.iot.Utils.iot.q.f(this, baseALIoTDeviceTh));
        kotlin.jvm.internal.j.g(string, "getString(R.string.senso…DeviceName(this, device))");
        new TPMaterialDialogV3.Builder(this).i(string).n(R.string.modify_detection_interval, R.color.common_iot_main_blue, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.devices.sensor.view.q0
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                SensorDetailActivity.Ki(this.f41017a, view);
            }
        }).k(R.string.common_cancel, R.color.common_iot_light_black, null).show();
        uo.x.u(getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ki(SensorDetailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gotoActivityByDeviceIdMD5(SensorSetReportIntervalActivity.class, this$0.getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Li(com.tplink.libbasenetwork.base.BaseALIoTDevice r7) {
        /*
            r6 = this;
            boolean r0 = com.tplink.iot.Utils.iot.a0.A(r7)
            if (r0 != 0) goto L7
            return
        L7:
            androidx.databinding.ViewDataBinding r0 = r6.xh()
            com.tplink.iot.databinding.LayoutSensorDetailContentExtBinding r0 = (com.tplink.iot.databinding.LayoutSensorDetailContentExtBinding) r0
            com.tplink.libtapoiotnetwork.enumerate.EnumWaterLeakStatus r1 = com.tplink.libtapoiotnetwork.enumerate.EnumWaterLeakStatus.WATER_LEAK
            boolean r1 = com.tplink.iot.Utils.iot.a0.B(r7, r1)
            r2 = 0
            r3 = 8
            r4 = 0
            if (r1 == 0) goto L24
            android.widget.TextView r1 = r0.f38087v
            r1.setVisibility(r4)
            com.tplink.iot.widget.LowBatteryView r1 = r0.f38080i
            r1.setVisibility(r3)
            goto L41
        L24:
            android.widget.TextView r1 = r0.f38087v
            r1.setVisibility(r3)
            com.tplink.iot.widget.LowBatteryView r1 = r0.f38080i
            com.tplink.iot.devicecommon.feature.LowBatteryFeature r5 = r6.mLowBatteryFeature
            if (r5 != 0) goto L35
            java.lang.String r5 = "mLowBatteryFeature"
            kotlin.jvm.internal.j.y(r5)
            r5 = r2
        L35:
            boolean r5 = r5.n()
            if (r5 == 0) goto L3d
            r5 = r4
            goto L3e
        L3d:
            r5 = r3
        L3e:
            r1.setVisibility(r5)
        L41:
            androidx.cardview.widget.CardView r0 = r0.f38073a
            java.lang.String r1 = "cvClearAlert"
            kotlin.jvm.internal.j.g(r0, r1)
            if (r7 == 0) goto L4f
            java.lang.Object r7 = r7.getLocalIoTDevice()
            goto L50
        L4f:
            r7 = r2
        L50:
            boolean r1 = r7 instanceof com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice
            if (r1 == 0) goto L57
            r2 = r7
            com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice r2 = (com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice) r2
        L57:
            if (r2 == 0) goto L61
            boolean r7 = r2.isInAlarm()
            r1 = 1
            if (r7 != r1) goto L61
            goto L62
        L61:
            r1 = r4
        L62:
            if (r1 == 0) goto L65
            r3 = r4
        L65:
            r0.setVisibility(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.sensor.view.SensorDetailActivity.Li(com.tplink.libbasenetwork.base.BaseALIoTDevice):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ni(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ri() {
        uh().f25741r.setBackgroundResource(si());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Si() {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.sensor.view.SensorDetailActivity.Si():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ti(BaseALIoTDevice baseALIoTDevice) {
        SensorTriggerLogAdapter sensorTriggerLogAdapter = null;
        if (baseALIoTDevice != null) {
            SensorTriggerLogAdapter sensorTriggerLogAdapter2 = this.mTriggerLogAdapter;
            if (sensorTriggerLogAdapter2 == null) {
                kotlin.jvm.internal.j.y("mTriggerLogAdapter");
                sensorTriggerLogAdapter2 = null;
            }
            String deviceRegion = baseALIoTDevice.getDeviceRegion();
            kotlin.jvm.internal.j.g(deviceRegion, "deviceRegion");
            sensorTriggerLogAdapter2.T(deviceRegion);
            SensorTriggerLogAdapter sensorTriggerLogAdapter3 = this.mTriggerLogAdapter;
            if (sensorTriggerLogAdapter3 == null) {
                kotlin.jvm.internal.j.y("mTriggerLogAdapter");
            } else {
                sensorTriggerLogAdapter = sensorTriggerLogAdapter3;
            }
            String deviceIdMD5 = baseALIoTDevice.getDeviceIdMD5();
            kotlin.jvm.internal.j.g(deviceIdMD5, "deviceIdMD5");
            sensorTriggerLogAdapter.R(deviceIdMD5);
        } else {
            baseALIoTDevice = null;
        }
        Fh(baseALIoTDevice);
        Ji();
        Si();
        Ri();
    }

    public static final /* synthetic */ LayoutSensorDetailContentExtBinding hi(SensorDetailActivity sensorDetailActivity) {
        return sensorDetailActivity.xh();
    }

    public static final /* synthetic */ SensorDetailViewModel ki(SensorDetailActivity sensorDetailActivity) {
        return sensorDetailActivity.yh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ri(List<SensorTriggerLogItem> list) {
        if (this.filterLogsEnabled) {
            list = com.tplink.iot.Utils.iot.a0.a(list);
            kotlin.jvm.internal.j.g(list, "{\n            SensorUtil…ilterLogs(logs)\n        }");
        }
        int iVi = vi(list);
        SensorTriggerLogAdapter sensorTriggerLogAdapter = this.mTriggerLogAdapter;
        SensorTriggerLogAdapter sensorTriggerLogAdapter2 = null;
        if (sensorTriggerLogAdapter == null) {
            kotlin.jvm.internal.j.y("mTriggerLogAdapter");
            sensorTriggerLogAdapter = null;
        }
        sensorTriggerLogAdapter.Z(iVi > 5);
        ArrayList<SensorTriggerLogItem> arrayListTi = ti(list);
        TextView textView = xh().f38086s;
        kotlin.jvm.internal.j.g(textView, "mContentExtBinding.tvNoEvents");
        textView.setVisibility(arrayListTi.isEmpty() ? 0 : 8);
        if (iVi >= 5) {
            xh().f38081k.F(false);
        } else if (!list.isEmpty()) {
            xh().f38081k.F(true);
        }
        SensorTriggerLogAdapter sensorTriggerLogAdapter3 = this.mTriggerLogAdapter;
        if (sensorTriggerLogAdapter3 == null) {
            kotlin.jvm.internal.j.y("mTriggerLogAdapter");
        } else {
            sensorTriggerLogAdapter2 = sensorTriggerLogAdapter3;
        }
        sensorTriggerLogAdapter2.y(arrayListTi);
    }

    @DrawableRes
    private final int si() {
        FirmwareErrorStatusFeature firmwareErrorStatusFeature = this.mFirmwareErrorStatusFeature;
        boolean z11 = false;
        if (firmwareErrorStatusFeature != null && firmwareErrorStatusFeature.i()) {
            z11 = true;
        }
        return (z11 || Bi()) ? R.mipmap.detail_warning_bg : R.mipmap.plug_detail_bg_on;
    }

    private final ArrayList<SensorTriggerLogItem> ti(List<SensorTriggerLogItem> list) {
        int i11;
        ArrayList<SensorTriggerLogItem> arrayList = new ArrayList<>();
        int size = list.size();
        int i12 = 0;
        for (int i13 = 0; i13 < size && i12 < 5; i13++) {
            boolean z11 = list.get(i13).getIsLog() && !mq.b.g(list.get(i13).getTriggerLog());
            boolean z12 = list.get(i13).getIsDate() && (i11 = i13 + 1) < list.size() && !mq.b.g(list.get(i11).getTriggerLog());
            if (z11 || z12) {
                arrayList.add(list.get(i13));
                if (list.get(i13).getIsLog()) {
                    i12++;
                }
            }
        }
        return arrayList;
    }

    private final HubVersionLowerReminder ui() {
        return (HubVersionLowerReminder) this.mWaterLeakSensorHubVersionLowerReminder.getValue();
    }

    private final int vi(List<SensorTriggerLogItem> list) {
        int i11 = 0;
        for (SensorTriggerLogItem sensorTriggerLogItem : list) {
            if (sensorTriggerLogItem.getIsLog() && !mq.b.g(sensorTriggerLogItem.getTriggerLog())) {
                i11++;
            }
        }
        return i11;
    }

    private final void wi() {
        String str = yh().getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String();
        FeaturedActionHostActivity.Companion companion = FeaturedActionHostActivity.INSTANCE;
        String mDeviceIdMD5 = getMDeviceIdMD5();
        BaseALIoTDevice baseALIoTDeviceTh = getMBaseALIoTDevice();
        companion.a(this, mDeviceIdMD5, baseALIoTDeviceTh != null ? baseALIoTDeviceTh.getDeviceType() : null, str);
    }

    private final void xi() {
        boolean zA0 = w10.c.a0(getMDeviceIdMD5());
        this.filterLogsEnabled = zA0;
        Hi();
        yh().N1(zA0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void yi() {
        /*
            r2 = this;
            com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel r0 = r2.yh()
            com.tplink.iot.devices.sensor.viewmodel.SensorDetailViewModel r0 = (com.tplink.iot.devices.sensor.viewmodel.SensorDetailViewModel) r0
            java.lang.String r0 = r0.getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String()
            int r1 = r0.hashCode()
            switch(r1) {
                case 2551069: goto L3e;
                case 2551100: goto L31;
                case 2552991: goto L28;
                case 78189475: goto L1b;
                case 78189477: goto L12;
                default: goto L11;
            }
        L11:
            goto L4b
        L12:
            java.lang.String r1 = "S200D"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L24
            goto L4b
        L1b:
            java.lang.String r1 = "S200B"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L24
            goto L4b
        L24:
            r0 = 2131232199(0x7f0805c7, float:1.80805E38)
            goto L4c
        L28:
            java.lang.String r1 = "T300"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L47
            goto L4b
        L31:
            java.lang.String r1 = "T110"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L3a
            goto L4b
        L3a:
            r0 = 2131235683(0x7f081363, float:1.8087567E38)
            goto L4c
        L3e:
            java.lang.String r1 = "T100"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L47
            goto L4b
        L47:
            r0 = 2131235670(0x7f081356, float:1.808754E38)
            goto L4c
        L4b:
            r0 = 0
        L4c:
            androidx.databinding.ViewDataBinding r1 = r2.xh()
            com.tplink.iot.databinding.LayoutSensorDetailContentExtBinding r1 = (com.tplink.iot.databinding.LayoutSensorDetailContentExtBinding) r1
            android.widget.ImageView r1 = r1.f38078f
            r1.setImageResource(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.sensor.view.SensorDetailActivity.yi():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zi(SensorDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ii();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    protected void Ch(boolean z11) {
        ImageView imageView = xh().f38079g;
        kotlin.jvm.internal.j.g(imageView, "mContentExtBinding.ivLogsFilter");
        imageView.setVisibility(z11 ^ true ? 0 : 8);
        if (z11) {
            xh().f38074b.setVisibility(8);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        this.mNotificationMsgType = intent != null ? intent.getStringExtra("NotificationMsgTypeExtra") : null;
        Ji();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void initView() {
        super.initView();
        xi();
        Ei();
        boolean zAi = Ai();
        RelativeLayout relativeLayout = wh().f38066b;
        kotlin.jvm.internal.j.g(relativeLayout, "mBottomExtBinding.itemSmartScene");
        relativeLayout.setVisibility(zAi ? 0 : 8);
        View view = vh().f25750c;
        kotlin.jvm.internal.j.g(view, "mBottomBinding.dividerLine");
        view.setVisibility(zAi ? 0 : 8);
        xh().f38080i.setCallback(new LowBatteryView.a() { // from class: com.tplink.iot.devices.sensor.view.p0
            @Override // com.tplink.iot.widget.LowBatteryView.a
            public final void a() {
                SensorDetailActivity.zi(this.f41014a);
            }
        });
        this.mLowBatteryFeature = LowBatteryFeature.INSTANCE.a(this, getMDeviceIdMD5(), yh().getLowBatteryFeatureHelper());
        yi();
        SensorTriggerLogAdapter sensorTriggerLogAdapter = new SensorTriggerLogAdapter(this, kotlin.collections.r.i(), false, false, 12, null);
        sensorTriggerLogAdapter.U(this);
        xh().f38083p.setAdapter(sensorTriggerLogAdapter);
        xh().f38083p.addItemDecoration(new SensorTriggerLogDecoration());
        this.mTriggerLogAdapter = sensorTriggerLogAdapter;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int lh() {
        return R.layout.layout_sensor_detail_bottom_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void loadData() {
        super.loadData();
        yh().w1();
        yh().a1();
        yh().O1();
        if (yh().getIsWaterLeakSensor()) {
            ui().e(this);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int mh() {
        return Ai() ? wh().f38066b.getMeasuredHeight() : uh().f25734f.f25756k.getMeasuredHeight();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public int nh() {
        return R.layout.layout_sensor_detail_content_ext;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public Class<? extends AppCompatActivity> oh() {
        return SensorSettingActivity.class;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        SensorTriggerLogAdapter sensorTriggerLogAdapter = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_smart_scene) {
            wi();
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.iv_logs_filter) {
            if (numValueOf == null || numValueOf.intValue() != R.id.cv_clear_alert) {
                super.onClick(view);
                return;
            }
            uo.x.h(getMDeviceIdMD5());
            yh().Q1();
            xh().f38073a.setVisibility(8);
            return;
        }
        this.filterLogsEnabled = !this.filterLogsEnabled;
        SensorTriggerLogAdapter sensorTriggerLogAdapter2 = this.mTriggerLogAdapter;
        if (sensorTriggerLogAdapter2 == null) {
            kotlin.jvm.internal.j.y("mTriggerLogAdapter");
        } else {
            sensorTriggerLogAdapter = sensorTriggerLogAdapter2;
        }
        sensorTriggerLogAdapter.V(this.filterLogsEnabled);
        yh().N1(this.filterLogsEnabled);
        Di();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.mIsLogLoaded) {
            return;
        }
        this.mIsLogLoaded = true;
        uh().f25745x.j();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public String ph() {
        if (com.tplink.iot.Utils.iot.a0.s(getMBaseALIoTDevice())) {
            String string = getString(R.string.switch_param);
            kotlin.jvm.internal.j.g(string, "getString(R.string.switch_param)");
            return string;
        }
        String string2 = getString(R.string.sensor_param);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.sensor_param)");
        return string2;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public String qh() {
        if (com.tplink.iot.Utils.iot.a0.w(getMBaseALIoTDevice())) {
            String string = getString(R.string.iot_motion_sensors);
            kotlin.jvm.internal.j.g(string, "getString(R.string.iot_motion_sensors)");
            return string;
        }
        if (com.tplink.iot.Utils.iot.a0.u(getMBaseALIoTDevice())) {
            String string2 = getString(R.string.iot_contact_sensors);
            kotlin.jvm.internal.j.g(string2, "getString(R.string.iot_contact_sensors)");
            return string2;
        }
        if (com.tplink.iot.Utils.iot.a0.s(getMBaseALIoTDevice())) {
            String string3 = getString(R.string.iot_buttons);
            kotlin.jvm.internal.j.g(string3, "getString(R.string.iot_buttons)");
            return string3;
        }
        if (com.tplink.iot.Utils.iot.a0.A(getMBaseALIoTDevice())) {
            String string4 = getString(R.string.iot_water_leak_sensors);
            kotlin.jvm.internal.j.g(string4, "getString(R.string.iot_water_leak_sensors)");
            return string4;
        }
        String string5 = getString(R.string.iot_sensors);
        kotlin.jvm.internal.j.g(string5, "getString(R.string.iot_sensors)");
        return string5;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public EnumFeedbackCategory rh(BaseALIoTDevice device) {
        kotlin.jvm.internal.j.h(device, "device");
        return com.tplink.iot.Utils.iot.a0.s(getMBaseALIoTDevice()) ? EnumFeedbackCategory.SWITCH : EnumFeedbackCategory.SENSOR;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTDetailBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<BaseALIoTDevice> liveDataM = yh().M();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorDetailActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                SensorDetailActivity.this.Ti(baseALIoTDevice);
                SensorDetailActivity.hi(SensorDetailActivity.this).f38080i.setLowBatteryModeByDeviceModel(baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null);
                SensorDetailActivity.this.Li(baseALIoTDevice);
            }
        };
        liveDataM.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.j0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorDetailActivity.Rh(lVar, obj);
            }
        });
        LiveData<List<SensorTriggerLogItem>> liveDataQ1 = yh().q1();
        final yf0.l<List<? extends SensorTriggerLogItem>, pf0.j> lVar2 = new yf0.l<List<? extends SensorTriggerLogItem>, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorDetailActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends SensorTriggerLogItem> list) {
                invoke2((List<SensorTriggerLogItem>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<SensorTriggerLogItem> list) {
                if (list != null) {
                    SensorDetailActivity.this.ri(list);
                }
                SensorDetailActivity.this.Si();
            }
        };
        liveDataQ1.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.k0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorDetailActivity.Oi(lVar2, obj);
            }
        });
        LiveData<TriggerLog> liveDataF1 = yh().f1();
        final yf0.l<TriggerLog, pf0.j> lVar3 = new yf0.l<TriggerLog, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorDetailActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TriggerLog triggerLog) {
                invoke2(triggerLog);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TriggerLog triggerLog) {
                SensorDetailActivity.this.Si();
            }
        };
        liveDataF1.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.l0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorDetailActivity.Pi(lVar3, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataG1 = yh().g1();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar4 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorDetailActivity.subscribeToViewModel.4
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
                Boolean boolA;
                if (aVar == null || (boolA = aVar.a()) == null) {
                    return;
                }
                SensorDetailActivity sensorDetailActivity = SensorDetailActivity.this;
                if (boolA.booleanValue()) {
                    sensorDetailActivity.Hi();
                    w10.c.D0(sensorDetailActivity.getMDeviceIdMD5(), sensorDetailActivity.filterLogsEnabled);
                    sensorDetailActivity.uh().f25745x.r();
                    SensorDetailActivity.hi(sensorDetailActivity).f38081k.m();
                    return;
                }
                sensorDetailActivity.filterLogsEnabled = !sensorDetailActivity.filterLogsEnabled;
                sensorDetailActivity.Hi();
                SensorDetailActivity.ki(sensorDetailActivity).N1(sensorDetailActivity.filterLogsEnabled);
                sensorDetailActivity.uh().f25745x.r();
                SensorDetailActivity.hi(sensorDetailActivity).f38081k.m();
                com.tplink.libbaseui.base.utils.f0.A(sensorDetailActivity, R.string.common_operation_failed);
            }
        };
        mutableLiveDataG1.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorDetailActivity.Qi(lVar4, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataH1 = yh().h1();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar5 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorDetailActivity.subscribeToViewModel.5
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
                if (aVar == null || aVar.a() == null) {
                    return;
                }
                SensorDetailActivity sensorDetailActivity = SensorDetailActivity.this;
                sensorDetailActivity.uh().f25745x.r();
                SensorDetailActivity.hi(sensorDetailActivity).f38081k.m();
            }
        };
        mutableLiveDataH1.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.n0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorDetailActivity.Mi(lVar5, obj);
            }
        });
        LowBatteryFeature lowBatteryFeature = this.mLowBatteryFeature;
        if (lowBatteryFeature == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeature = null;
        }
        LiveData<LowBatteryStatus> liveDataK = lowBatteryFeature.k();
        final yf0.l<LowBatteryStatus, pf0.j> lVar6 = new yf0.l<LowBatteryStatus, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorDetailActivity.subscribeToViewModel.6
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
                TextView textView = SensorDetailActivity.hi(SensorDetailActivity.this).f38087v;
                kotlin.jvm.internal.j.g(textView, "mContentExtBinding.tvWaterLeakDetected");
                if (textView.getVisibility() == 0) {
                    return;
                }
                if (lowBatteryStatus != null) {
                    SensorDetailActivity.hi(SensorDetailActivity.this).f38080i.e(lowBatteryStatus);
                }
                SensorDetailActivity.this.Si();
            }
        };
        liveDataK.observe(this, new Observer() { // from class: com.tplink.iot.devices.sensor.view.o0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SensorDetailActivity.Ni(lVar6, obj);
            }
        });
        if (yh().getIsUserRoleTypeDevice()) {
            return;
        }
        FirmwareErrorStatusFeature firmwareErrorStatusFeatureA = FirmwareErrorStatusFeature.INSTANCE.a(this, xh().f38075c, yh().getFirmwareErrorStatusFeatureHelper(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorDetailActivity.subscribeToViewModel.7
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
                RestartGuideCheckFragment restartGuideCheckFragmentA = RestartGuideCheckFragment.INSTANCE.a(SensorDetailActivity.this.getMDeviceIdMD5(), SensorDetailActivity.ki(SensorDetailActivity.this).getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String());
                final SensorDetailActivity sensorDetailActivity = SensorDetailActivity.this;
                restartGuideCheckFragmentA.td(new yf0.a<pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorDetailActivity$subscribeToViewModel$7$1$1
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
                        FirmwareErrorStatusFeature firmwareErrorStatusFeature = sensorDetailActivity.mFirmwareErrorStatusFeature;
                        if (firmwareErrorStatusFeature != null) {
                            firmwareErrorStatusFeature.b();
                        }
                    }
                });
                FragmentManager supportFragmentManager = sensorDetailActivity.getSupportFragmentManager();
                kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
                restartGuideCheckFragmentA.showSingle(supportFragmentManager);
            }
        });
        this.mFirmwareErrorStatusFeature = firmwareErrorStatusFeatureA;
        if (firmwareErrorStatusFeatureA != null) {
            firmwareErrorStatusFeatureA.j(new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.devices.sensor.view.SensorDetailActivity.subscribeToViewModel.8
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return pf0.j.f86523a;
                }

                public final void invoke(boolean z11) {
                    SensorDetailActivity.this.Ri();
                }
            });
        }
    }

    @Override // com.tplink.iot.adapter.iotsensor.SensorTriggerLogAdapter.a
    public String w1(String smartId) {
        SmartInfo smartInfoZ0 = yh().Z0(smartId);
        if (smartInfoZ0 != null) {
            return smartInfoZ0.getName();
        }
        return null;
    }
}
