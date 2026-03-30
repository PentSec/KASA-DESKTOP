package com.tplink.iot.kasadevices.kasasensor.view;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.adapter.iotsensor.SensorTriggerLogAdapter;
import com.tplink.iot.adapter.iotsensor.SensorTriggerLogDecoration;
import com.tplink.iot.adapter.iotsensor.SensorTriggerLogItem;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.databinding.FragmentKasaSensorDetailNewBinding;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.iot.devicefeature.firmware.errorstatus.FirmwareErrorStatusFeature;
import com.tplink.iot.devicefeature.firmware.errorstatus.RestartGuideCheckFragment;
import com.tplink.iot.devices.featuredactions.view.FeaturedActionHostActivity;
import com.tplink.iot.devices.sensor.view.SensorSetReportIntervalActivity;
import com.tplink.iot.devices.sensor.viewmodel.SensorDetailViewModel;
import com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment;
import com.tplink.iot.kasadevices.kasasensor.features.KasaHubVersionLowerReminder;
import com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailActivity;
import com.tplink.iot.view.quicksetup.base.EnumCountry;
import com.tplink.iot.widget.LowBatteryView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libbaseui.base.widget.SmartRefreshFooter;
import com.tplink.libbaseui.base.widget.refreshlayout.SmartRefreshHeader;
import com.tplink.libbaseui.base.widget.refreshlayout.TPSmartRefreshLayout;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumWaterLeakStatus;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLog;
import com.tplink.libtpnetwork.enumerate.EnumNotificationMsgType;
import hq.LowBatteryStatus;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaSensorDetailFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\t*\u0001Z\u0018\u0000 `2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001aB\u0007¢\u0006\u0004\b^\u0010_J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\n\u001a\u00020\u0005H\u0002J\u0012\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0005H\u0002J\b\u0010\u000f\u001a\u00020\u0005H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\u0016\u0010\u0014\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u0016\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J&\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0018j\b\u0012\u0004\u0012\u00020\u0012`\u00192\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\b\u0010\u001b\u001a\u00020\u0005H\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\b\u0010\u001d\u001a\u00020\u0005H\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\u0012\u0010 \u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001eH\u0014J\b\u0010#\u001a\u00020\u0005H\u0014J\b\u0010$\u001a\u00020\u0005H\u0016J\u0010\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%H\u0016J\b\u0010(\u001a\u00020\u0005H\u0016J\b\u0010)\u001a\u00020\u0005H\u0016J\b\u0010*\u001a\u00020\u0005H\u0016J\u0012\u0010-\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010+H\u0016J\u0014\u00100\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016J\b\u00101\u001a\u00020\u0016H\u0016J\u0010\u00104\u001a\n\u0012\u0006\b\u0001\u0012\u00020302H\u0016J\b\u00105\u001a\u00020\u0005H\u0016R\u0018\u00108\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010:R\u0016\u0010D\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001b\u0010N\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010:R\u0016\u0010S\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010U\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010RR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006b"}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/KasaSensorDetailFragment;", "Lcom/tplink/iot/kasadevices/common/view/TapoRemodelDeviceBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaSensorDetailNewBinding;", "Lcom/tplink/iot/devices/sensor/viewmodel/SensorDetailViewModel;", "Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter$a;", "Lpf0/j;", "bg", "zg", "sg", "Hg", "Pg", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "ih", "tg", "ah", "Lg", "", "Lcom/tplink/iot/adapter/iotsensor/a;", "logs", "ag", "list", "", "ng", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "dg", "gh", "cg", "hh", "", "yg", "dh", "isLocalOnly", "Ed", "Ad", "initView", "Landroid/content/Context;", "context", "onAttach", "ce", "Dd", "onResume", "Landroid/view/View;", "v", "onClick", "", "smartId", "w1", "gd", "Ljava/lang/Class;", "Landroidx/appcompat/app/AppCompatActivity;", "jd", "cd", "p", "Ljava/lang/String;", "mNotificationMsgType", "q", "Z", "mFrequentlyTriggerDialogHasShown", "Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter;", "r", "Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter;", "mTriggerLogAdapter", "s", "mIsLogLoaded", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "Lcom/tplink/iot/devicecommon/feature/LowBatteryFeature;", "mLowBatteryFeature", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "w", "Lcom/tplink/iot/devicefeature/firmware/errorstatus/FirmwareErrorStatusFeature;", "mFirmwareErrorStatusFeature", "Lcom/tplink/iot/kasadevices/kasasensor/features/KasaHubVersionLowerReminder;", "x", "Lpf0/f;", "lg", "()Lcom/tplink/iot/kasadevices/kasasensor/features/KasaHubVersionLowerReminder;", "mWaterLeakSensorHubVersionLowerReminder", "y", "filterLogsEnabled", "z", "I", "touchX", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "touchY", "Lcom/tplink/iot/kasadevices/kasasensor/view/KasaSensorDetailActivity;", "B", "Lcom/tplink/iot/kasadevices/kasasensor/view/KasaSensorDetailActivity;", "mActivity", "com/tplink/iot/kasadevices/kasasensor/view/KasaSensorDetailFragment$c", "H", "Lcom/tplink/iot/kasadevices/kasasensor/view/KasaSensorDetailFragment$c;", "touchActivityListener", "<init>", "()V", "L", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSensorDetailFragment extends TapoRemodelDeviceBaseFragment<FragmentKasaSensorDetailNewBinding, SensorDetailViewModel> implements SensorTriggerLogAdapter.a {

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private int touchY;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private KasaSensorDetailActivity mActivity;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final c touchActivityListener;
    public Map<Integer, View> I = new LinkedHashMap();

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

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private int touchX;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaSensorDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0006\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0007R\u0014\u0010\u0007\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/kasadevices/kasasensor/view/KasaSensorDetailFragment$a;", "", "Lcom/tplink/iot/kasadevices/kasasensor/view/KasaSensorDetailFragment;", "", "deviceIdMD5", "notificationMsgType", "a", "EXTRA_NOTIFICATION_MSG_TYPE", "Ljava/lang/String;", "", "MAX_NUM_OF_LOGS", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final KasaSensorDetailFragment a(KasaSensorDetailFragment kasaSensorDetailFragment, String deviceIdMD5, String str) {
            kotlin.jvm.internal.j.h(kasaSensorDetailFragment, "<this>");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle arguments = kasaSensorDetailFragment.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putString("device_id_md5", deviceIdMD5);
            arguments.putString("NotificationMsgTypeExtra", str);
            kasaSensorDetailFragment.setArguments(arguments);
            return kasaSensorDetailFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KasaSensorDetailFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f42695a;

        static {
            int[] iArr = new int[EnumCountry.values().length];
            try {
                iArr[EnumCountry.US.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f42695a = iArr;
        }
    }

    /* JADX INFO: compiled from: KasaSensorDetailFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/kasadevices/kasasensor/view/KasaSensorDetailFragment$c", "Lcom/tplink/iot/kasadevices/kasasensor/view/KasaSensorDetailActivity$b;", "Landroid/view/MotionEvent;", "ev", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements KasaSensorDetailActivity.b {
        c() {
        }

        @Override // com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailActivity.b
        public void a(MotionEvent motionEvent) {
            KasaSensorDetailFragment.this.touchX = motionEvent != null ? (int) motionEvent.getRawX() : 0;
            KasaSensorDetailFragment.this.touchY = motionEvent != null ? (int) motionEvent.getRawY() : 0;
            if (!cs.a.f(KasaSensorDetailFragment.nf(KasaSensorDetailFragment.this).f33076k, KasaSensorDetailFragment.this.touchX, KasaSensorDetailFragment.this.touchY)) {
                KasaSensorDetailFragment.this.pd().f31269v.H(true);
                return;
            }
            TPSmartRefreshLayout tPSmartRefreshLayout = KasaSensorDetailFragment.this.pd().f31269v;
            RecyclerView recyclerView = KasaSensorDetailFragment.nf(KasaSensorDetailFragment.this).f33084x;
            kotlin.jvm.internal.j.g(recyclerView, "mContentExtBinding.rvTriggerLogs");
            tPSmartRefreshLayout.H(true ^ cs.a.a(recyclerView, -1));
        }
    }

    public KasaSensorDetailFragment() {
        super(SensorDetailViewModel.class);
        this.mWaterLeakSensorHubVersionLowerReminder = kotlin.b.b(new yf0.a<KasaHubVersionLowerReminder>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailFragment$mWaterLeakSensorHubVersionLowerReminder$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final KasaHubVersionLowerReminder invoke() {
                return new KasaHubVersionLowerReminder(this.this$0.getMDeviceIdMD5(), "1.2.1");
            }
        });
        this.touchActivityListener = new c();
    }

    private final void Hg() {
        TPSmartRefreshLayout tPSmartRefreshLayout = qd().f33082v;
        tPSmartRefreshLayout.P(new SmartRefreshFooter(requireContext()));
        tPSmartRefreshLayout.H(false);
        tPSmartRefreshLayout.F(true);
        tPSmartRefreshLayout.G(true);
        tPSmartRefreshLayout.M(new a7.e() { // from class: com.tplink.iot.kasadevices.kasasensor.view.q
            @Override // a7.e
            public final void n(x6.f fVar) {
                KasaSensorDetailFragment.Jg(this.f42779a, fVar);
            }
        });
        TPSmartRefreshLayout tPSmartRefreshLayout2 = pd().f31269v;
        tPSmartRefreshLayout2.H(true);
        tPSmartRefreshLayout2.R(new SmartRefreshHeader(requireContext()));
        tPSmartRefreshLayout2.O(new a7.g() { // from class: com.tplink.iot.kasadevices.kasasensor.view.r
            @Override // a7.g
            public final void c(x6.f fVar) {
                KasaSensorDetailFragment.Ig(this.f42781a, fVar);
            }
        });
        qd().f33084x.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailFragment$setupSmartRefreshLayout$3
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
                kotlin.jvm.internal.j.h(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i11, i12);
                if (cs.a.f(KasaSensorDetailFragment.nf(this.f42697a).f33076k, this.f42697a.touchX, this.f42697a.touchY)) {
                    this.f42697a.pd().f31269v.H(!cs.a.a(recyclerView, -1));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ig(KasaSensorDetailFragment this$0, x6.f it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        CardView cardView = this$0.pd().f31256b;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        if (cardView.getVisibility() == 0) {
            this$0.sd().K1();
        } else {
            this$0.sd().H1();
        }
        this$0.sd().c1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jg(KasaSensorDetailFragment this$0, x6.f it) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(it, "it");
        CardView cardView = this$0.pd().f31256b;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        if (cardView.getVisibility() == 0) {
            this$0.sd().A1();
        } else {
            this$0.sd().x1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Lg() {
        FragmentKasaSensorDetailNewBinding fragmentKasaSensorDetailNewBindingQd = qd();
        if (this.filterLogsEnabled) {
            fragmentKasaSensorDetailNewBindingQd.f33075i.setImageResource(R.mipmap.nav_green_filter);
            fragmentKasaSensorDetailNewBindingQd.f33069b.setVisibility(0);
        } else {
            fragmentKasaSensorDetailNewBindingQd.f33075i.setImageResource(R.mipmap.nav_black_filter);
            fragmentKasaSensorDetailNewBindingQd.f33069b.setVisibility(8);
        }
    }

    private final void Pg() {
        com.tplink.iot.Utils.iot.a0.F(getParentFragmentManager(), getMBaseALIoTDevice());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ag(List<SensorTriggerLogItem> list) {
        if (this.filterLogsEnabled) {
            list = com.tplink.iot.Utils.iot.a0.a(list);
            kotlin.jvm.internal.j.g(list, "{\n            SensorUtil…ilterLogs(logs)\n        }");
        }
        int iNg = ng(list);
        SensorTriggerLogAdapter sensorTriggerLogAdapter = this.mTriggerLogAdapter;
        SensorTriggerLogAdapter sensorTriggerLogAdapter2 = null;
        if (sensorTriggerLogAdapter == null) {
            kotlin.jvm.internal.j.y("mTriggerLogAdapter");
            sensorTriggerLogAdapter = null;
        }
        sensorTriggerLogAdapter.Z(iNg > 5);
        ArrayList<SensorTriggerLogItem> arrayListDg = dg(list);
        TextView textView = qd().A;
        kotlin.jvm.internal.j.g(textView, "mContentExtBinding.tvNoEvents");
        textView.setVisibility(arrayListDg.isEmpty() ? 0 : 8);
        if (iNg >= 5) {
            qd().f33082v.F(false);
        } else if (!list.isEmpty()) {
            qd().f33082v.F(true);
        }
        SensorTriggerLogAdapter sensorTriggerLogAdapter3 = this.mTriggerLogAdapter;
        if (sensorTriggerLogAdapter3 == null) {
            kotlin.jvm.internal.j.y("mTriggerLogAdapter");
        } else {
            sensorTriggerLogAdapter2 = sensorTriggerLogAdapter3;
        }
        sensorTriggerLogAdapter2.y(arrayListDg);
    }

    private final void ah() {
        BaseALIoTDevice mBaseALIoTDevice;
        String str = this.mNotificationMsgType;
        if (str == null || (mBaseALIoTDevice = getMBaseALIoTDevice()) == null || EnumNotificationMsgType.fromString(str) != EnumNotificationMsgType.TAPO_SENSOR_FREQUENTLY_TRIGGERED || this.mFrequentlyTriggerDialogHasShown) {
            return;
        }
        this.mFrequentlyTriggerDialogHasShown = true;
        String string = getString(R.string.sensor_trigger_frequently_desc_v2, com.tplink.iot.Utils.iot.q.f(requireContext(), mBaseALIoTDevice));
        kotlin.jvm.internal.j.g(string, "getString(\n            R…text(), device)\n        )");
        new TPMaterialDialogV3.Builder(requireContext()).i(string).n(R.string.modify_detection_interval, R.color.common_iot_main_blue, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.kasadevices.kasasensor.view.p
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                KasaSensorDetailFragment.ch(this.f42777a, view);
            }
        }).k(R.string.common_cancel, R.color.common_iot_light_black, null).show();
    }

    private final void bg() {
        if (sd().j0()) {
            sd().K1();
        } else {
            sd().H1();
        }
        sd().c1();
    }

    private final int cg() {
        int i11;
        String str = sd().getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String();
        if (kotlin.jvm.internal.j.c(str, "S200B")) {
            return R.drawable.ic_button_s200b_detail_kasaui;
        }
        if (!kotlin.jvm.internal.j.c(str, "S200D")) {
            return 0;
        }
        BaseALIoTDevice mBaseALIoTDevice = getMBaseALIoTDevice();
        if (mBaseALIoTDevice != null) {
            EnumCountry enumCountryFromString = EnumCountry.fromString(mBaseALIoTDevice.getSpecs());
            if (enumCountryFromString == null) {
                enumCountryFromString = com.tplink.iot.view.quicksetup.base.f.a();
            }
            i11 = b.f42695a[enumCountryFromString.ordinal()] == 1 ? R.drawable.ic_button_s200d_us_detail_kasaui : R.drawable.ic_button_s200d_eu_detail_kasaui;
        } else {
            i11 = 0;
        }
        return getMBaseALIoTDevice() == null ? R.drawable.ic_button_s200d_eu_detail_kasaui : i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ch(KasaSensorDetailFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.td(SensorSetReportIntervalActivity.class, this$0.getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ArrayList<SensorTriggerLogItem> dg(List<SensorTriggerLogItem> list) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void dh(BaseALIoTDevice baseALIoTDevice) {
        if (com.tplink.iot.Utils.iot.a0.A(baseALIoTDevice)) {
            FragmentKasaSensorDetailNewBinding fragmentKasaSensorDetailNewBindingQd = qd();
            if (com.tplink.iot.Utils.iot.a0.B(baseALIoTDevice, EnumWaterLeakStatus.WATER_LEAK)) {
                fragmentKasaSensorDetailNewBindingQd.H.setVisibility(0);
                fragmentKasaSensorDetailNewBindingQd.f33080r.setVisibility(8);
                pd().f31272y.setVisibility(0);
            } else {
                fragmentKasaSensorDetailNewBindingQd.H.setVisibility(8);
                LowBatteryView lowBatteryView = fragmentKasaSensorDetailNewBindingQd.f33080r;
                LowBatteryFeature lowBatteryFeature = this.mLowBatteryFeature;
                if (lowBatteryFeature == null) {
                    kotlin.jvm.internal.j.y("mLowBatteryFeature");
                    lowBatteryFeature = null;
                }
                lowBatteryView.setVisibility(lowBatteryFeature.n() ? 0 : 8);
                pd().f31272y.setVisibility(8);
            }
            CardView cvClearAlert = fragmentKasaSensorDetailNewBindingQd.f33068a;
            kotlin.jvm.internal.j.g(cvClearAlert, "cvClearAlert");
            Object localIoTDevice = baseALIoTDevice != null ? baseALIoTDevice.getLocalIoTDevice() : null;
            IoTSubDevice ioTSubDevice = localIoTDevice instanceof IoTSubDevice ? (IoTSubDevice) localIoTDevice : null;
            cvClearAlert.setVisibility(ioTSubDevice != null && ioTSubDevice.isInAlarm() ? 0 : 8);
            TextView tvWaterLeakDetected = fragmentKasaSensorDetailNewBindingQd.H;
            kotlin.jvm.internal.j.g(tvWaterLeakDetected, "tvWaterLeakDetected");
            if (!(tvWaterLeakDetected.getVisibility() == 0)) {
                CardView cvClearAlert2 = fragmentKasaSensorDetailNewBindingQd.f33068a;
                kotlin.jvm.internal.j.g(cvClearAlert2, "cvClearAlert");
                if (!(cvClearAlert2.getVisibility() == 0)) {
                    fragmentKasaSensorDetailNewBindingQd.f33079q.setVisibility(8);
                    return;
                }
            }
            fragmentKasaSensorDetailNewBindingQd.f33079q.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void eh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fe(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void gh() {
        String str = sd().getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String();
        switch (str.hashCode()) {
            case 2551069:
                if (str.equals("T100")) {
                    pd().f31259e.setImageResource(R.drawable.ic_t100_detail_kasaui);
                    return;
                }
                return;
            case 2551100:
                if (str.equals("T110")) {
                    pd().f31259e.setImageResource(sd().r1() ? R.drawable.ic_t110_open_kasaui : R.drawable.ic_t110_close_kasaui);
                    return;
                }
                return;
            case 2552991:
                if (str.equals("T300")) {
                    pd().f31259e.setImageResource(yg() ? R.drawable.ic_t300_detail_water_leak_kasaui : R.drawable.ic_t300_detail_normal_kasaui);
                    return;
                }
                return;
            case 78189475:
                if (!str.equals("S200B")) {
                    return;
                }
                break;
            case 78189477:
                if (!str.equals("S200D")) {
                    return;
                }
                break;
            default:
                return;
        }
        pd().f31259e.setImageResource(cg());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void hh() {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailFragment.hh():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ih(BaseALIoTDevice baseALIoTDevice) {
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
        Od(baseALIoTDevice);
        ah();
        hh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void je(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final KasaHubVersionLowerReminder lg() {
        return (KasaHubVersionLowerReminder) this.mWaterLeakSensorHubVersionLowerReminder.getValue();
    }

    public static final /* synthetic */ FragmentKasaSensorDetailNewBinding nf(KasaSensorDetailFragment kasaSensorDetailFragment) {
        return kasaSensorDetailFragment.qd();
    }

    private final int ng(List<SensorTriggerLogItem> list) {
        int i11 = 0;
        for (SensorTriggerLogItem sensorTriggerLogItem : list) {
            if (sensorTriggerLogItem.getIsLog() && !mq.b.g(sensorTriggerLogItem.getTriggerLog())) {
                i11++;
            }
        }
        return i11;
    }

    private final void sg() {
        boolean zA0 = w10.c.a0(getMDeviceIdMD5());
        this.filterLogsEnabled = zA0;
        Lg();
        sd().N1(zA0);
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
    private final void tg() {
        /*
            r2 = this;
            com.tplink.iot.devicecommon.viewmodel.IoTDetailBaseViewModel r0 = r2.sd()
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
            androidx.databinding.ViewDataBinding r1 = r2.qd()
            com.tplink.iot.databinding.FragmentKasaSensorDetailNewBinding r1 = (com.tplink.iot.databinding.FragmentKasaSensorDetailNewBinding) r1
            android.widget.ImageView r1 = r1.f33074g
            r1.setImageResource(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailFragment.tg():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vg(KasaSensorDetailFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Pg();
    }

    private final boolean yg() {
        return com.tplink.iot.Utils.iot.a0.B(getMBaseALIoTDevice(), EnumWaterLeakStatus.WATER_LEAK);
    }

    private final void zg() {
        pd().f31269v.l();
        sd().E1();
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    protected void Ad() {
        String string;
        super.Ad();
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("NotificationMsgTypeExtra")) == null) {
            string = "";
        }
        this.mNotificationMsgType = string;
        ah();
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    public void Dd() {
        super.Dd();
        sd().w1();
        sd().a1();
        sd().O1();
        if (sd().getIsWaterLeakSensor()) {
            KasaHubVersionLowerReminder kasaHubVersionLowerReminderLg = lg();
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
            kasaHubVersionLowerReminderLg.e(contextRequireContext);
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    protected void Ed(boolean z11) {
        ImageView imageView = qd().f33075i;
        kotlin.jvm.internal.j.g(imageView, "mContentExtBinding.ivLogsFilter");
        imageView.setVisibility(z11 ^ true ? 0 : 8);
        qd().f33070c.setEnabled(!z11);
        qd().f33070c.setAlpha(z11 ? 0.5f : 1.0f);
        if (z11) {
            qd().f33069b.setVisibility(8);
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.I.clear();
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    public void ce() {
        super.ce();
        LiveData<BaseALIoTDevice> liveDataM = sd().M();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailFragment$subscribeToViewModel$1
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
                this.this$0.ih(baseALIoTDevice);
                KasaSensorDetailFragment.nf(this.this$0).f33080r.setLowBatteryModeByDeviceModel(baseALIoTDevice != null ? baseALIoTDevice.getDeviceModel() : null);
                this.this$0.dh(baseALIoTDevice);
            }
        };
        liveDataM.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSensorDetailFragment.eh(lVar, obj);
            }
        });
        LiveData<List<SensorTriggerLogItem>> liveDataQ1 = sd().q1();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final yf0.l<List<? extends SensorTriggerLogItem>, pf0.j> lVar2 = new yf0.l<List<? extends SensorTriggerLogItem>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailFragment$subscribeToViewModel$2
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
                    this.this$0.ag(list);
                }
                this.this$0.hh();
            }
        };
        liveDataQ1.observe(viewLifecycleOwner2, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSensorDetailFragment.de(lVar2, obj);
            }
        });
        LiveData<TriggerLog> liveDataF1 = sd().f1();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final yf0.l<TriggerLog, pf0.j> lVar3 = new yf0.l<TriggerLog, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailFragment$subscribeToViewModel$3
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
                this.this$0.hh();
            }
        };
        liveDataF1.observe(viewLifecycleOwner3, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSensorDetailFragment.fe(lVar3, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataG1 = sd().g1();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar4 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailFragment$subscribeToViewModel$4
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
                KasaSensorDetailFragment kasaSensorDetailFragment = this.this$0;
                if (boolA.booleanValue()) {
                    kasaSensorDetailFragment.Lg();
                    w10.c.D0(kasaSensorDetailFragment.getMDeviceIdMD5(), kasaSensorDetailFragment.filterLogsEnabled);
                    kasaSensorDetailFragment.pd().f31269v.r();
                    KasaSensorDetailFragment.nf(kasaSensorDetailFragment).f33082v.m();
                    return;
                }
                kasaSensorDetailFragment.filterLogsEnabled = !kasaSensorDetailFragment.filterLogsEnabled;
                kasaSensorDetailFragment.Lg();
                kasaSensorDetailFragment.sd().N1(kasaSensorDetailFragment.filterLogsEnabled);
                kasaSensorDetailFragment.pd().f31269v.r();
                KasaSensorDetailFragment.nf(kasaSensorDetailFragment).f33082v.m();
                com.tplink.libbaseui.base.utils.f0.A(kasaSensorDetailFragment.requireActivity(), R.string.common_operation_failed);
            }
        };
        mutableLiveDataG1.observe(viewLifecycleOwner4, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSensorDetailFragment.je(lVar4, obj);
            }
        });
        MutableLiveData<p20.a<Boolean>> mutableLiveDataH1 = sd().h1();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar5 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailFragment$subscribeToViewModel$5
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
                KasaSensorDetailFragment kasaSensorDetailFragment = this.this$0;
                kasaSensorDetailFragment.pd().f31269v.r();
                KasaSensorDetailFragment.nf(kasaSensorDetailFragment).f33082v.m();
            }
        };
        mutableLiveDataH1.observe(viewLifecycleOwner5, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSensorDetailFragment.le(lVar5, obj);
            }
        });
        LowBatteryFeature lowBatteryFeature = this.mLowBatteryFeature;
        if (lowBatteryFeature == null) {
            kotlin.jvm.internal.j.y("mLowBatteryFeature");
            lowBatteryFeature = null;
        }
        LiveData<LowBatteryStatus> liveDataK = lowBatteryFeature.k();
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        final yf0.l<LowBatteryStatus, pf0.j> lVar6 = new yf0.l<LowBatteryStatus, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailFragment$subscribeToViewModel$6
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
                TextView textView = KasaSensorDetailFragment.nf(this.this$0).H;
                kotlin.jvm.internal.j.g(textView, "mContentExtBinding.tvWaterLeakDetected");
                if (textView.getVisibility() == 0) {
                    return;
                }
                if (lowBatteryStatus != null) {
                    KasaSensorDetailFragment.nf(this.this$0).f33080r.e(lowBatteryStatus);
                }
                this.this$0.hh();
            }
        };
        liveDataK.observe(viewLifecycleOwner6, new Observer() { // from class: com.tplink.iot.kasadevices.kasasensor.view.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaSensorDetailFragment.fh(lVar6, obj);
            }
        });
        if (sd().getIsUserRoleTypeDevice()) {
            return;
        }
        FirmwareErrorStatusFeature.Companion companion = FirmwareErrorStatusFeature.INSTANCE;
        LifecycleOwner viewLifecycleOwner7 = getViewLifecycleOwner();
        kotlin.jvm.internal.j.g(viewLifecycleOwner7, "viewLifecycleOwner");
        FirmwareErrorStatusFeature firmwareErrorStatusFeatureA = companion.a(viewLifecycleOwner7, qd().f33071d, sd().getFirmwareErrorStatusFeatureHelper(), new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailFragment$subscribeToViewModel$7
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
                RestartGuideCheckFragment restartGuideCheckFragmentA = RestartGuideCheckFragment.INSTANCE.a(this.this$0.getMDeviceIdMD5(), this.this$0.sd().getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String());
                final KasaSensorDetailFragment kasaSensorDetailFragment = this.this$0;
                restartGuideCheckFragmentA.td(new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailFragment$subscribeToViewModel$7$1$1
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
                        FirmwareErrorStatusFeature firmwareErrorStatusFeature = kasaSensorDetailFragment.mFirmwareErrorStatusFeature;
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
        this.mFirmwareErrorStatusFeature = firmwareErrorStatusFeatureA;
        if (firmwareErrorStatusFeatureA != null) {
            firmwareErrorStatusFeatureA.j(new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasasensor.view.KasaSensorDetailFragment$subscribeToViewModel$8
                public final void invoke(boolean z11) {
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return pf0.j.f86523a;
                }
            });
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    public int gd() {
        return R.layout.fragment_kasa_sensor_detail_new;
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    public void initView() {
        super.initView();
        pd().f31259e.setVisibility(0);
        pd().f31262i.setVisibility(8);
        pd().f31272y.setVisibility(8);
        sg();
        Hg();
        qd().f33080r.setCallback(new LowBatteryView.a() { // from class: com.tplink.iot.kasadevices.kasasensor.view.o
            @Override // com.tplink.iot.widget.LowBatteryView.a
            public final void a() {
                KasaSensorDetailFragment.vg(this.f42775a);
            }
        });
        LowBatteryFeature.Companion companion = LowBatteryFeature.INSTANCE;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.j.g(viewLifecycleOwner, "viewLifecycleOwner");
        this.mLowBatteryFeature = companion.a(viewLifecycleOwner, getMDeviceIdMD5(), sd().getLowBatteryFeatureHelper());
        tg();
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        SensorTriggerLogAdapter sensorTriggerLogAdapter = new SensorTriggerLogAdapter(contextRequireContext, kotlin.collections.r.i(), false, false, 12, null);
        sensorTriggerLogAdapter.U(this);
        qd().f33084x.setAdapter(sensorTriggerLogAdapter);
        qd().f33084x.addItemDecoration(new SensorTriggerLogDecoration());
        this.mTriggerLogAdapter = sensorTriggerLogAdapter;
        KasaSensorDetailActivity kasaSensorDetailActivity = this.mActivity;
        if (kasaSensorDetailActivity != null) {
            kasaSensorDetailActivity.eh(this.touchActivityListener);
        }
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    public Class<? extends AppCompatActivity> jd() {
        return KasaSensorSettingActivity.class;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        kotlin.jvm.internal.j.h(context, "context");
        if (context instanceof KasaSensorDetailActivity) {
            this.mActivity = (KasaSensorDetailActivity) context;
        }
        super.onAttach(context);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        SensorTriggerLogAdapter sensorTriggerLogAdapter = null;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = qd().f33075i.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            this.filterLogsEnabled = !this.filterLogsEnabled;
            SensorTriggerLogAdapter sensorTriggerLogAdapter2 = this.mTriggerLogAdapter;
            if (sensorTriggerLogAdapter2 == null) {
                kotlin.jvm.internal.j.y("mTriggerLogAdapter");
            } else {
                sensorTriggerLogAdapter = sensorTriggerLogAdapter2;
            }
            sensorTriggerLogAdapter.V(this.filterLogsEnabled);
            sd().N1(this.filterLogsEnabled);
            zg();
            return;
        }
        int id3 = qd().f33068a.getId();
        if (numValueOf != null && numValueOf.intValue() == id3) {
            sd().Q1();
            qd().f33068a.setVisibility(8);
            return;
        }
        int id4 = qd().f33070c.getId();
        if (numValueOf == null || numValueOf.intValue() != id4) {
            super.onClick(view);
            return;
        }
        FeaturedActionHostActivity.Companion companion = FeaturedActionHostActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        String mDeviceIdMD5 = getMDeviceIdMD5();
        BaseALIoTDevice mBaseALIoTDevice = getMBaseALIoTDevice();
        String deviceType = mBaseALIoTDevice != null ? mBaseALIoTDevice.getDeviceType() : null;
        BaseALIoTDevice mBaseALIoTDevice2 = getMBaseALIoTDevice();
        companion.a(contextRequireContext, mDeviceIdMD5, deviceType, mBaseALIoTDevice2 != null ? mBaseALIoTDevice2.getDeviceModel() : null);
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.mIsLogLoaded) {
            return;
        }
        this.mIsLogLoaded = true;
        bg();
    }

    @Override // com.tplink.iot.adapter.iotsensor.SensorTriggerLogAdapter.a
    public String w1(String smartId) {
        SmartInfo smartInfoZ0 = sd().Z0(smartId);
        if (smartInfoZ0 != null) {
            return smartInfoZ0.getName();
        }
        return null;
    }

    @Override // com.tplink.iot.kasadevices.common.view.TapoRemodelDeviceBaseFragment
    public void cd() {
    }
}
