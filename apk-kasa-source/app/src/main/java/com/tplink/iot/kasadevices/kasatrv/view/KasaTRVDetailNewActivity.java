package com.tplink.iot.kasadevices.kasatrv.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import com.tplink.hellotp.ui.NonSwipeableViewPager;
import com.tplink.hellotp.ui.SpotlightView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.adapter.ViewLayoutPagerAdapter;
import com.tplink.hellotp.ui.tab.SlidingSelectorTabLayout;
import com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.databinding.ActivityKasaTrvDetailNewBinding;
import com.tplink.iot.devicecommon.feature.LoseControlDialogController;
import com.tplink.iot.devicecommon.feature.LowBatteryFeature;
import com.tplink.iot.devicefeature.subgcompat.UpdateKasaHubForAllSubGFeatureReminder;
import com.tplink.iot.devices.trv.view.TRVSetChildProtectionActivity;
import com.tplink.iot.devices.trv.view.TRVSetRemoveScaleActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVDetailViewModel;
import com.tplink.iot.kasadevices.kasatrv.adapter.KasaTRVDetailPagerAdapter;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTroubleShootingActivity;
import com.tplink.iot.kasadevices.kasatrv.view.a;
import com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity;
import com.tplink.iot.view.cloudconnect.CloudConnectGetStateActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ChildProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TRVCacheTemp;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TemperatureCorrectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.WindowOpenDetectionBean;
import hq.LowBatteryStatus;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: KasaTRVDetailNewActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u008d\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u008e\u0001B\t¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u001a\u0010\r\u001a\u00020\b2\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nH\u0004J\u0012\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0014J\b\u0010\u0014\u001a\u00020\bH\u0015J\b\u0010\u0015\u001a\u00020\bH\u0016J\u0012\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u0019\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\u001a\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J \u0010\"\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001bH\u0016J\b\u0010#\u001a\u00020\bH\u0016J\b\u0010$\u001a\u00020\bH\u0016J\b\u0010%\u001a\u00020\bH\u0002J\b\u0010&\u001a\u00020\bH\u0002J\u0010\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u001bH\u0002J\u0018\u0010+\u001a\u00020\b2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010)H\u0002J\u0010\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0002J\u0010\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020/H\u0002J\b\u00102\u001a\u00020\bH\u0002J\u0010\u00105\u001a\u00020\b2\u0006\u00104\u001a\u000203H\u0002J\u0010\u00107\u001a\u00020\b2\u0006\u00106\u001a\u00020\u001bH\u0002J\u0018\u00109\u001a\u00020\b2\u0006\u00106\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u001bH\u0002J\"\u0010=\u001a\u00020\b2\u0006\u0010:\u001a\u00020\u001b2\b\b\u0002\u0010;\u001a\u00020\u001b2\u0006\u0010<\u001a\u00020\u001bH\u0002J\u0010\u0010>\u001a\u00020\b2\u0006\u00104\u001a\u000203H\u0002J\u0010\u0010?\u001a\u00020\u001b2\u0006\u00104\u001a\u000203H\u0002J\u0012\u0010@\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u000103H\u0002J\b\u0010A\u001a\u00020\bH\u0002J\b\u0010B\u001a\u00020\bH\u0002J\u0010\u0010D\u001a\u00020\b2\u0006\u0010C\u001a\u00020\u0006H\u0002J\b\u0010E\u001a\u00020\bH\u0002J\b\u0010F\u001a\u00020\bH\u0002J\b\u0010G\u001a\u00020\bH\u0002J\b\u0010H\u001a\u00020\bH\u0002J\u0017\u0010K\u001a\u00020\u001b*\u0004\u0018\u0001032\u0006\u0010J\u001a\u00020IH\u0082\u0004J\u0010\u0010M\u001a\u00020\b2\u0006\u0010L\u001a\u00020\u0006H\u0002J\u0010\u0010N\u001a\u00020\b2\u0006\u0010-\u001a\u00020,H\u0002J \u0010Q\u001a\u00020\b2\u0006\u0010-\u001a\u00020,2\u0006\u0010O\u001a\u00020/2\u0006\u0010P\u001a\u00020/H\u0002R\u001b\u0010W\u001a\u00020R8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0018\u0010Z\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010^\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010r\u001a\u00020o8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u001b\u0010{\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010T\u001a\u0004\by\u0010zR\u0016\u0010~\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0017\u0010\u0080\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010}R\u0018\u0010\u0082\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010}R\u0017\u0010\u0083\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010}R\u001b\u0010\u0086\u0001\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001¨\u0006\u008f\u0001"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVDetailNewActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvDetailNewBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/hellotp/ui/tab/impl/CustomizableTabLayout$c;", "Lcom/tplink/iot/kasadevices/kasatrv/view/a$b;", "", "getLayoutId", "Lpf0/j;", "initView", "Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStateResult;", "dataWrapper", "bi", "Landroid/view/View;", "v", "onClick", "setupDataBinding", "subscribeToViewModel", "onResume", "onPause", "loadData", "Lcom/tplink/hellotp/ui/tab/impl/CustomizableTabLayout$e;", "tab", "G6", "n7", "U9", "", "isHeatingOn", "zg", "", "temp", "lastFromUser", "isClick", "L3", "B", "r0", "ki", "li", "cloudConnected", "Ci", "Lp20/a;", NotificationCompat.CATEGORY_EVENT, "Uh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TemperatureCorrectionBean;", "info", "Qh", "", "ke110DeviceName", "Xh", "ci", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "trvDevice", "Ph", "heatingOn", "Bi", "reachable", "Di", "isOn", "isReachable", "animate", "ei", "Gi", "Zh", "Ei", "Fi", "oi", "lowBatteryLevel", "mi", "ii", "gi", "qi", "di", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTRVState;", "enumState", "Wh", "count", "Vh", "Rh", NotificationCompat.CATEGORY_MESSAGE, FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "hi", "Lcom/tplink/iot/devices/trv/viewmodel/TRVDetailViewModel;", "b", "Lpf0/f;", "Th", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVDetailViewModel;", "mViewModel", "c", "Lcom/tplink/libtapoiotnetwork/bean/sub/IoTSubDevice;", "mTRVDevice", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "d", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "Lhq/b;", "e", "Lhq/b;", "mLowBatteryStatus", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/FrostProtectionBean;", "f", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/FrostProtectionBean;", "mFrostProtectionInfo", "Lcom/tplink/iot/devicecommon/feature/LoseControlDialogController;", "g", "Lcom/tplink/iot/devicecommon/feature/LoseControlDialogController;", "mLoseControlDialogController", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "i", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "mBaseALIoTDevice", "Lcom/tplink/hellotp/ui/adapter/ViewLayoutPagerAdapter;", "k", "Lcom/tplink/hellotp/ui/adapter/ViewLayoutPagerAdapter;", "pagerAdapter", "Lcom/tplink/iot/kasadevices/kasatrv/view/a;", "o", "Lcom/tplink/iot/kasadevices/kasatrv/view/a;", "mKasaTRVControlPicker", "Lcom/tplink/iot/devicefeature/subgcompat/UpdateKasaHubForAllSubGFeatureReminder;", "p", "Sh", "()Lcom/tplink/iot/devicefeature/subgcompat/UpdateKasaHubForAllSubGFeatureReminder;", "mUpdateHubReminder", "q", "Z", "shownOnce", "r", "shownWindowTip", "s", "userShownWindowTip", "tempCorrectionDialogHasShown", "w", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/TemperatureCorrectionBean;", "mTempCorrectionInfo", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/WindowOpenDetectionBean;", "x", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/WindowOpenDetectionBean;", "mWindowOpenInfo", "<init>", "()V", "z", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVDetailNewActivity extends IoTMVVMAutoSizeBaseActivity<ActivityKasaTrvDetailNewBinding> implements View.OnClickListener, CustomizableTabLayout.c, a.b {

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private IoTSubDevice mTRVDevice;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private LowBatteryStatus mLowBatteryStatus;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private FrostProtectionBean mFrostProtectionInfo;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private BaseALIoTDevice mBaseALIoTDevice;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private ViewLayoutPagerAdapter pagerAdapter;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private a mKasaTRVControlPicker;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean shownWindowTip;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean tempCorrectionDialogHasShown;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private TemperatureCorrectionBean mTempCorrectionInfo;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private WindowOpenDetectionBean mWindowOpenInfo;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f43269y = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVDetailViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVDetailViewModel invoke() {
            KasaTRVDetailNewActivity kasaTRVDetailNewActivity = this.this$0;
            return (TRVDetailViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVDetailNewActivity, new IoTViewModelFactory(kasaTRVDetailNewActivity, kasaTRVDetailNewActivity.getMDeviceIdMD5())).get(TRVDetailViewModel.class));
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit = EnumTemperatureUnit.CELSIUS;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final LoseControlDialogController mLoseControlDialogController = new LoseControlDialogController();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mUpdateHubReminder = kotlin.b.b(new yf0.a<UpdateKasaHubForAllSubGFeatureReminder>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity$mUpdateHubReminder$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final UpdateKasaHubForAllSubGFeatureReminder invoke() {
            return new UpdateKasaHubForAllSubGFeatureReminder(this.this$0.getMDeviceIdMD5(), "1.2.3");
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean shownOnce = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean userShownWindowTip = true;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVDetailNewActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVDetailNewActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "", "LEVEL_CRITICAL_LOW_BATTERY", "I", "LEVEL_MINOR_LOW_BATTERY", "", "SPOTLIGHT_SCALE", "F", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) KasaTRVDetailNewActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity$subscribeToViewModel$10, reason: invalid class name */
    /* JADX INFO: compiled from: KasaTRVDetailNewActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements yf0.l<p20.a<Boolean>, pf0.j> {
        AnonymousClass10(Object obj) {
            super(1, obj, KasaTRVDetailNewActivity.class, "handleCloudConnectSuccessEvent", "handleCloudConnectSuccessEvent(Lcom/tplink/libtapocameranetwork/lifecycleutils/Event;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Boolean> aVar) {
            invoke2(aVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(p20.a<Boolean> aVar) {
            ((KasaTRVDetailNewActivity) this.receiver).Uh(aVar);
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity$subscribeToViewModel$9, reason: invalid class name */
    /* JADX INFO: compiled from: KasaTRVDetailNewActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass9 extends FunctionReferenceImpl implements yf0.l<zy.n<CloudConnectStateResult>, pf0.j> {
        AnonymousClass9(Object obj) {
            super(1, obj, KasaTRVDetailNewActivity.class, "parseCloudConnectStateResult", "parseCloudConnectStateResult(Lcom/tplink/iot/viewmodel/quicksetup/TMPDataWrapper;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<CloudConnectStateResult> nVar) {
            invoke2(nVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(zy.n<CloudConnectStateResult> nVar) {
            ((KasaTRVDetailNewActivity) this.receiver).bi(nVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ai(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Bi(boolean z11) {
        if (z11) {
            ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27626c.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.trv_device_detail_on));
        } else {
            ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27626c.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.trv_device_detail_off));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ci(boolean z11) {
        if (!z11) {
            CardView cardView = ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27629f;
            kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
            cardView.setVisibility(Th().j0() ? 0 : 8);
        } else if (kotlin.jvm.internal.j.c(Th().q0().getValue(), Boolean.TRUE)) {
            CardView cardView2 = ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27629f;
            kotlin.jvm.internal.j.g(cardView2, "mBinding.cardLocalOnly");
            cardView2.setVisibility(Th().k0() ? 0 : 8);
        } else {
            CardView cardView3 = ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27629f;
            kotlin.jvm.internal.j.g(cardView3, "mBinding.cardLocalOnly");
            cardView3.setVisibility(8);
        }
    }

    private final void Di(boolean z11, boolean z12) {
        a aVar = this.mKasaTRVControlPicker;
        if (aVar != null) {
            aVar.g(z11, false, z12);
        }
        if (z12) {
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String string = getString(R.string.trv_current_temp_is);
            kotlin.jvm.internal.j.g(string, "getString(R.string.trv_current_temp_is)");
            Object[] objArr = new Object[1];
            StringBuilder sb2 = new StringBuilder();
            IoTSubDevice ioTSubDevice = this.mTRVDevice;
            sb2.append(ioTSubDevice != null ? Float.valueOf(ioTSubDevice.getCurrentTemp()) : "-");
            sb2.append("°C");
            objArr[0] = sb2.toString();
            String str = String.format(string, Arrays.copyOf(objArr, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            a aVar2 = this.mKasaTRVControlPicker;
            if (aVar2 != null) {
                String string2 = getString(R.string.trv_frost_protection);
                kotlin.jvm.internal.j.g(string2, "getString(R.string.trv_frost_protection)");
                aVar2.e(z11, string2, str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ei(IoTSubDevice ioTSubDevice) {
        if (ioTSubDevice == null) {
            Fi();
        }
        if (ioTSubDevice != null) {
            FrostProtectionBean frostProtectionBean = this.mFrostProtectionInfo;
            float minTemp = frostProtectionBean != null ? frostProtectionBean.getMinTemp() : ioTSubDevice.getMinControlTemp();
            a aVar = this.mKasaTRVControlPicker;
            if (aVar != null) {
                aVar.c(ioTSubDevice.getTargetTemp(), ioTSubDevice.getCurrentTemp(), minTemp, ioTSubDevice.getMaxControlTemp());
            }
            r10.d.H0().p(getMDeviceIdMD5(), xc0.b.g(new TRVCacheTemp(ioTSubDevice.getCurrentTemp(), ioTSubDevice.getTargetTemp(), minTemp, ioTSubDevice.getMaxControlTemp())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Fi() {
        TRVCacheTemp tRVCacheTemp;
        String strC0 = r10.d.H0().C0(getMDeviceIdMD5());
        if (strC0 == null || (tRVCacheTemp = (TRVCacheTemp) xc0.b.d(strC0, TRVCacheTemp.class)) == null) {
            return;
        }
        a aVar = this.mKasaTRVControlPicker;
        if (aVar != null) {
            aVar.c(tRVCacheTemp.getTargetTemp(), tRVCacheTemp.getCurrentTemp(), tRVCacheTemp.getMinControlTemp(), tRVCacheTemp.getMaxControlTemp());
        }
        qb0.a.b("refresh TRV control picker by cache, " + xc0.b.g(tRVCacheTemp));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Gi(IoTSubDevice ioTSubDevice) {
        Ph(ioTSubDevice);
        if (((ActivityKasaTrvDetailNewBinding) getMBinding()).X.getCurrentItem() == 1) {
            Ei(ioTSubDevice);
        }
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String string = getString(R.string.trv_current_temp_is);
        kotlin.jvm.internal.j.g(string, "getString(R.string.trv_current_temp_is)");
        String str = String.format(string, Arrays.copyOf(new Object[]{Float.valueOf(ioTSubDevice.getCurrentTemp()) + "°C"}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        String string2 = getString(R.string.trv_heating_to_v2, com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.a.d(ioTSubDevice.getTargetTemp(), ioTSubDevice.getTempUnit()));
        kotlin.jvm.internal.j.g(string2, "getString(R.string.trv_h…ng_to_v2, targetTempText)");
        if (Wh(ioTSubDevice, EnumTRVState.DEVICE_ERROR)) {
            ii();
            a aVar = this.mKasaTRVControlPicker;
            if (aVar != null) {
                aVar.n(false);
            }
        } else if (Wh(ioTSubDevice, EnumTRVState.SHUTDOWN)) {
            oi();
            a aVar2 = this.mKasaTRVControlPicker;
            if (aVar2 != null) {
                aVar2.n(false);
            }
        } else if (Wh(ioTSubDevice, EnumTRVState.PROGRESS_CALIBRATION)) {
            gi();
            a aVar3 = this.mKasaTRVControlPicker;
            if (aVar3 != null) {
                aVar3.n(false);
            }
        } else if (Wh(ioTSubDevice, EnumTRVState.REMOVING_SCALE)) {
            gotoActivityByDeviceIdMD5(TRVSetRemoveScaleActivity.class, getMDeviceIdMD5());
        } else if (Wh(ioTSubDevice, EnumTRVState.WINDOW_OPEN)) {
            a aVar4 = this.mKasaTRVControlPicker;
            if (aVar4 != null) {
                aVar4.h(true);
            }
            boolean zK = com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.a.k(ioTSubDevice);
            List<EnumTRVState> trvStates = ioTSubDevice.getTrvStates();
            kotlin.jvm.internal.j.g(trvStates, "trvDevice.trvStates");
            boolean zP = tr.a.p(trvStates);
            if (zK) {
                this.shownWindowTip = true;
                r10.d.H0().s(getMDeviceIdMD5(), Boolean.TRUE);
                a aVar5 = this.mKasaTRVControlPicker;
                if (aVar5 != null) {
                    aVar5.i(zP, string2, str);
                }
            } else {
                a aVar6 = this.mKasaTRVControlPicker;
                if (aVar6 != null) {
                    String string3 = getString(R.string.trv_frost_protection);
                    kotlin.jvm.internal.j.g(string3, "getString(R.string.trv_frost_protection)");
                    aVar6.i(zP, string3, str);
                }
            }
            if (this.shownWindowTip && this.userShownWindowTip) {
                qi();
            }
        } else if (com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.a.k(ioTSubDevice)) {
            a aVar7 = this.mKasaTRVControlPicker;
            if (aVar7 != null) {
                aVar7.h(false);
            }
            ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27636p0.setVisibility(8);
        } else {
            LowBatteryStatus lowBatteryStatus = this.mLowBatteryStatus;
            if (lowBatteryStatus != null && lowBatteryStatus.getIsDisallowUpgrade()) {
                mi(2);
            } else {
                LowBatteryStatus lowBatteryStatus2 = this.mLowBatteryStatus;
                if (lowBatteryStatus2 != null && lowBatteryStatus2.getIsLow()) {
                    mi(1);
                } else {
                    di();
                }
            }
        }
        if (Wh(ioTSubDevice, EnumTRVState.WINDOW_OPEN)) {
            return;
        }
        this.shownWindowTip = false;
        r10.d.H0().s(getMDeviceIdMD5(), Boolean.FALSE);
        this.userShownWindowTip = true;
        r10.d.H0().r(getMDeviceIdMD5(), Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ph(IoTSubDevice ioTSubDevice) {
        boolean zS = tr.a.s(ioTSubDevice);
        List<EnumTRVState> trvStates = ioTSubDevice.getTrvStates();
        kotlin.jvm.internal.j.g(trvStates, "trvDevice.trvStates");
        boolean zP = tr.a.p(trvStates);
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).B.setVisibility(8);
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27644z.setVisibility(8);
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27642x.setVisibility(8);
        Di(zS, zP);
        Bi(zS);
        ei(zS, zP, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Qh(TemperatureCorrectionBean temperatureCorrectionBean) {
        BaseALIoTDevice baseALIoTDeviceA1 = Th().a1(temperatureCorrectionBean);
        if (temperatureCorrectionBean.getUsingOtherTempSensor() && es.g.c(baseALIoTDeviceA1)) {
            ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27628e.setAlpha(0.5f);
            Xh(cs.a.b(this, temperatureCorrectionBean.getTempSensorID()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Rh(TemperatureCorrectionBean temperatureCorrectionBean) {
        IoTSubDevice ioTSubDevice;
        if (!temperatureCorrectionBean.getUseOtherTempSensor() || (ioTSubDevice = this.mTRVDevice) == null || this.tempCorrectionDialogHasShown || Wh(ioTSubDevice, EnumTRVState.SHUTDOWN)) {
            return;
        }
        String strB = cs.a.b(this, temperatureCorrectionBean.getTempSensorID());
        if (temperatureCorrectionBean.getUsingOtherTempSensor()) {
            return;
        }
        String string = getString(R.string.temp_correction_not_report_data_detail_page_msg, strB);
        kotlin.jvm.internal.j.g(string, "getString(\n             …deviceAlias\n            )");
        String string2 = getString(R.string.temp_correction_not_report_data_detail_page_title, strB);
        kotlin.jvm.internal.j.g(string2, "getString(\n             …deviceAlias\n            )");
        hi(temperatureCorrectionBean, string, string2);
        this.tempCorrectionDialogHasShown = true;
    }

    private final UpdateKasaHubForAllSubGFeatureReminder Sh() {
        return (UpdateKasaHubForAllSubGFeatureReminder) this.mUpdateHubReminder.getValue();
    }

    private final TRVDetailViewModel Th() {
        return (TRVDetailViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Uh(p20.a<Boolean> aVar) {
        Boolean boolA;
        if (aVar == null || (boolA = aVar.a()) == null) {
            return;
        }
        Ci(boolA.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Vh(int i11) {
        if (i11 >= 3) {
            LoseControlDialogController.i(this.mLoseControlDialogController, this, this.mBaseALIoTDevice, null, 4, null);
        }
    }

    private final boolean Wh(IoTSubDevice ioTSubDevice, EnumTRVState enumTRVState) {
        List<EnumTRVState> trvStates;
        if (ioTSubDevice == null || (trvStates = ioTSubDevice.getTrvStates()) == null) {
            return false;
        }
        return trvStates.contains(enumTRVState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Xh(String str) {
        final ToastTipBarView toastTipBarView = ((ActivityKasaTrvDetailNewBinding) getMBinding()).L;
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String string = getString(R.string.temp_correction_bind_to_ke110_schedule_toast);
        kotlin.jvm.internal.j.g(string, "getString(R.string.temp_…_to_ke110_schedule_toast)");
        String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        toastTipBarView.setMessage(str2);
        toastTipBarView.setArrowLeftColor(-1);
        toastTipBarView.setOnTipBarClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVDetailNewActivity.Yh(toastTipBarView, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yh(ToastTipBarView this_apply, View view) {
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        this_apply.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Zh(IoTSubDevice trvDevice) {
        return Wh(trvDevice, EnumTRVState.DEVICE_ERROR) || Wh(trvDevice, EnumTRVState.SHUTDOWN) || Wh(trvDevice, EnumTRVState.PROGRESS_CALIBRATION) || Wh(trvDevice, EnumTRVState.WINDOW_OPEN);
    }

    public static final void ai(Context context, String str) {
        INSTANCE.a(context, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ci() {
        CardView cardView = ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27629f;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        if (cardView.getVisibility() == 0) {
            li();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void di() {
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27636p0.setVisibility(8);
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).B.setVisibility(8);
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27644z.setVisibility(8);
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27642x.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ei(boolean z11, boolean z12, boolean z13) {
        if (z13 && z12) {
            SpotlightView spotlightView = ((ActivityKasaTrvDetailNewBinding) getMBinding()).Y;
            if (spotlightView != null) {
                spotlightView.b(z11, 2.0f);
            }
        } else {
            SpotlightView spotlightView2 = ((ActivityKasaTrvDetailNewBinding) getMBinding()).Y;
            if (spotlightView2 != null) {
                spotlightView2.setFullScreenLight(z11, 2.0f);
            }
        }
        if (z11 && z12) {
            ((ActivityKasaTrvDetailNewBinding) getMBinding()).H.setVisibility(0);
        } else {
            ((ActivityKasaTrvDetailNewBinding) getMBinding()).H.setVisibility(4);
        }
        if (z11 && z12) {
            return;
        }
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).X.setCurrentItem(0);
    }

    static /* synthetic */ void fi(KasaTRVDetailNewActivity kasaTRVDetailNewActivity, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z12 = true;
        }
        kasaTRVDetailNewActivity.ei(z11, z12, z13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void gi() {
        di();
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).B.setVisibility(0);
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).M.setVisibility(8);
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).I.setText(getString(R.string.trv_progress_calibration_on_tip));
    }

    private final void hi(TemperatureCorrectionBean temperatureCorrectionBean, final String str, final String str2) {
        com.tplink.iot.Utils.extension.l.H(this, new yf0.l<com.tplink.iot.Utils.extension.p, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity$showDetectSensorOffLineDiag$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(com.tplink.iot.Utils.extension.p pVar) {
                invoke2(pVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(com.tplink.iot.Utils.extension.p showTPLongMaterialDialogV2) {
                kotlin.jvm.internal.j.h(showTPLongMaterialDialogV2, "$this$showTPLongMaterialDialogV2");
                showTPLongMaterialDialogV2.o(str2);
                showTPLongMaterialDialogV2.m(str);
                showTPLongMaterialDialogV2.g(R.string.common_cancel, showTPLongMaterialDialogV2.getBtnColorBlack(), null);
                int btnColorBlue = showTPLongMaterialDialogV2.getBtnColorBlue();
                final KasaTRVDetailNewActivity kasaTRVDetailNewActivity = this;
                showTPLongMaterialDialogV2.j(R.string.view_details, btnColorBlue, new yf0.a<pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity$showDetectSensorOffLineDiag$1.1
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
                        KasaTRVDetailNewActivity kasaTRVDetailNewActivity2 = kasaTRVDetailNewActivity;
                        kasaTRVDetailNewActivity2.gotoActivityByDeviceIdMD5(KasaTRVTemperatureCorrectionActivity.class, kasaTRVDetailNewActivity2.getMDeviceIdMD5());
                    }
                });
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ii() {
        di();
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27644z.setVisibility(0);
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).Z.setText(getString(R.string.trv_device_not_working));
        TextViewPlus textViewPlus = ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27623a;
        textViewPlus.setText(getString(R.string.common_details));
        textViewPlus.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVDetailNewActivity.ji(this.f43866a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ji(KasaTRVDetailNewActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaTRVTroubleShootingActivity.Companion.b(KasaTRVTroubleShootingActivity.INSTANCE, this$0, this$0.getMDeviceIdMD5(), 0, 4, null);
        f00.g.j(this$0.getMDeviceIdMD5());
    }

    private final void ki() {
        li();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void li() {
        boolean zP0 = Th().p0();
        ImageView imageView = ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27635p;
        kotlin.jvm.internal.j.g(imageView, "mBinding.imgMoreLocal");
        imageView.setVisibility(zP0 ? 0 : 8);
        if (zP0 && Th().j0()) {
            Th().G();
            return;
        }
        CardView cardView = ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27629f;
        kotlin.jvm.internal.j.g(cardView, "mBinding.cardLocalOnly");
        cardView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void mi(int i11) {
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27642x.setVisibility(0);
        if (i11 == 2) {
            ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27643y.setText(getString(R.string.trv_low_battery_not_work_tip));
        } else {
            ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27643y.setText(getString(R.string.trv_low_battery_tip));
        }
        com.tplink.iot.Utils.w0.o(((ActivityKasaTrvDetailNewBinding) getMBinding()).f27641w, getString(R.string.trv_how_to_replace_battery), ContextCompat.getColor(this, R.color.common_iot_main_blue), new w0.i() { // from class: com.tplink.iot.kasadevices.kasatrv.view.e
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                KasaTRVDetailNewActivity.ni(this.f43855a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ni(KasaTRVDetailNewActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaTRVTroubleShootingActivity.INSTANCE.a(this$0, this$0.getMDeviceIdMD5(), 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void oi() {
        di();
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).B.setVisibility(0);
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).I.setText(getString(R.string.trv_summer_mode_on));
        TextViewPlus textViewPlus = ((ActivityKasaTrvDetailNewBinding) getMBinding()).M;
        textViewPlus.setVisibility(0);
        textViewPlus.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVDetailNewActivity.pi(this.f43650a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pi(KasaTRVDetailNewActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaTRVSetShutdownModeActivity.INSTANCE.a(this$0, this$0.getMDeviceIdMD5(), true);
        f00.g.u(this$0.getMDeviceIdMD5());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void qi() {
        di();
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27636p0.setVisibility(0);
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27630g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVDetailNewActivity.ri(this.f43877a, view);
            }
        });
        Th().i1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void ri(KasaTRVDetailNewActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ((ActivityKasaTrvDetailNewBinding) this$0.getMBinding()).f27636p0.setVisibility(8);
        this$0.userShownWindowTip = false;
        r10.d.H0().r(this$0.getMDeviceIdMD5(), Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void si(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ti(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ui(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ActivityKasaTrvDetailNewBinding vh(KasaTRVDetailNewActivity kasaTRVDetailNewActivity) {
        return (ActivityKasaTrvDetailNewBinding) kasaTRVDetailNewActivity.getMBinding();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.a.b
    public void B() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        boolean z11 = false;
        if (baseALIoTDevice != null && !baseALIoTDevice.isUserRoleTypeDevice()) {
            z11 = true;
        }
        if (z11) {
            gotoActivityByDeviceIdMD5(TRVSetChildProtectionActivity.class, getMDeviceIdMD5());
        }
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.a.b
    public void L3(float f11, boolean z11, boolean z12) {
        if (z11) {
            Th().n1(ag0.c.b(f11), this.mTempUnit);
            if (z12) {
                f00.g.a(getMDeviceIdMD5(), ag0.c.b(f11), this.mTempUnit.getUnitText());
            } else {
                f00.g.c(getMDeviceIdMD5(), ag0.c.b(f11), this.mTempUnit.getUnitText());
            }
        }
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43269y.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43269y;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    protected final void bi(zy.n<CloudConnectStateResult> nVar) {
        if (nVar == null) {
            return;
        }
        CloudConnectStateResult cloudConnectStateResultA = nVar.a();
        boolean z11 = false;
        if (cloudConnectStateResultA != null && cloudConnectStateResultA.getStatus() == 0) {
            z11 = true;
        }
        Ci(z11);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_kasa_trv_detail_new;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        com.tplink.iot.view.quicksetup.base.j.P(this, ((ActivityKasaTrvDetailNewBinding) getMBinding()).f27640v);
        List listL = kotlin.collections.r.l(Integer.valueOf(R.layout.view_container_device_power_button2_tips), Integer.valueOf(R.layout.view_container_temp_circle_slide_picker));
        a aVar = new a();
        this.mKasaTRVControlPicker = aVar;
        aVar.f(this);
        this.shownOnce = true;
        Boolean boolF0 = r10.d.H0().F0(getMDeviceIdMD5());
        kotlin.jvm.internal.j.g(boolF0, "instance().getWindowTipShown(mDeviceIdMD5)");
        this.shownWindowTip = boolF0.booleanValue();
        Boolean boolE0 = r10.d.H0().E0(getMDeviceIdMD5());
        kotlin.jvm.internal.j.g(boolE0, "instance().getUserShowWindowTip(mDeviceIdMD5)");
        this.userShownWindowTip = boolE0.booleanValue();
        this.pagerAdapter = new KasaTRVDetailPagerAdapter(this, listL, this.mKasaTRVControlPicker);
        NonSwipeableViewPager nonSwipeableViewPager = ((ActivityKasaTrvDetailNewBinding) getMBinding()).X;
        ViewLayoutPagerAdapter viewLayoutPagerAdapter = this.pagerAdapter;
        if (viewLayoutPagerAdapter == null) {
            kotlin.jvm.internal.j.y("pagerAdapter");
            viewLayoutPagerAdapter = null;
        }
        nonSwipeableViewPager.setAdapter(viewLayoutPagerAdapter);
        SlidingSelectorTabLayout slidingSelectorTabLayout = ((ActivityKasaTrvDetailNewBinding) getMBinding()).H;
        slidingSelectorTabLayout.setupWithViewPager(((ActivityKasaTrvDetailNewBinding) getMBinding()).X);
        slidingSelectorTabLayout.a(slidingSelectorTabLayout);
        ((ActivityKasaTrvDetailNewBinding) getMBinding()).X.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity.initView.2
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i11) {
                if (i11 == 1) {
                    KasaTRVDetailNewActivity kasaTRVDetailNewActivity = KasaTRVDetailNewActivity.this;
                    kasaTRVDetailNewActivity.Ei(kasaTRVDetailNewActivity.mTRVDevice);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i11) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i11, float f11, int i12) {
            }
        });
        ki();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        Th().U0();
        if (Th().getIsSupportChildProtection()) {
            Th().Q0();
        }
        if (Th().getIsSupportTempCorrection()) {
            Th().d1();
        }
        if (Th().getIsSupportWindowOpenDetection()) {
            Th().i1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.card_local_only) {
            if (Th().p0()) {
                CloudConnectGetStateActivity.qh(this, getMDeviceIdMD5());
                f00.g.n(getMDeviceIdMD5());
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.button_schedule_ll) {
            if (es.a.f75371a.a()) {
                return;
            }
            if (((ActivityKasaTrvDetailNewBinding) getMBinding()).f27628e.getAlpha() == 0.5f) {
                ((ActivityKasaTrvDetailNewBinding) getMBinding()).L.f(3000);
                return;
            } else {
                gotoActivityByDeviceIdMD5(KasaTRVSmartControlScheduleActivity.class, getMDeviceIdMD5());
                return;
            }
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.button_report_ll) {
            gotoActivityByDeviceIdMD5(KasaTRVTempDetailReportsActivity.class, getMDeviceIdMD5());
            f00.g.q(getMDeviceIdMD5());
        } else if (numValueOf != null && numValueOf.intValue() == R.id.back_iv) {
            onBackPressed();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.fl_setting) {
            gotoActivityByDeviceIdMD5(KasaTRVSettingsActivity.class, getMDeviceIdMD5());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    @CallSuper
    protected void onPause() {
        Th().A0();
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Th().y0();
        ci();
        Th().b1().C();
        Sh().a(this);
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.a.b
    public void r0() {
        BaseALIoTDevice baseALIoTDevice = this.mBaseALIoTDevice;
        boolean z11 = false;
        if (baseALIoTDevice != null && !baseALIoTDevice.isUserRoleTypeDevice()) {
            z11 = true;
        }
        if (z11) {
            gotoActivityByDeviceIdMD5(KasaTRVOpenWindowDetectionActivity.class, getMDeviceIdMD5());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityKasaTrvDetailNewBinding activityKasaTrvDetailNewBinding = (ActivityKasaTrvDetailNewBinding) getMBinding();
        activityKasaTrvDetailNewBinding.setVariable(35, Th());
        activityKasaTrvDetailNewBinding.setVariable(BR.onClickListener, this);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<BaseALIoTDevice> liveDataM = Th().M();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity.subscribeToViewModel.1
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
                KasaTRVDetailNewActivity.this.mBaseALIoTDevice = baseALIoTDevice;
            }
        };
        liveDataM.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVDetailNewActivity.ui(lVar, obj);
            }
        });
        LiveData<TemperatureCorrectionBean> liveDataE1 = Th().e1();
        final yf0.l<TemperatureCorrectionBean, pf0.j> lVar2 = new yf0.l<TemperatureCorrectionBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TemperatureCorrectionBean temperatureCorrectionBean) {
                invoke2(temperatureCorrectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TemperatureCorrectionBean temperatureCorrectionBean) {
                if (temperatureCorrectionBean != null) {
                    KasaTRVDetailNewActivity kasaTRVDetailNewActivity = KasaTRVDetailNewActivity.this;
                    kasaTRVDetailNewActivity.Rh(temperatureCorrectionBean);
                    kasaTRVDetailNewActivity.Qh(temperatureCorrectionBean);
                    kasaTRVDetailNewActivity.mTempCorrectionInfo = temperatureCorrectionBean;
                }
            }
        };
        liveDataE1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVDetailNewActivity.vi(lVar2, obj);
            }
        });
        LiveData<IoTSubDevice> liveDataH1 = Th().h1();
        final yf0.l<IoTSubDevice, pf0.j> lVar3 = new yf0.l<IoTSubDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity.subscribeToViewModel.3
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
                KasaTRVDetailNewActivity.this.mTRVDevice = ioTSubDevice;
                if (ioTSubDevice == null) {
                    KasaTRVDetailNewActivity.this.Fi();
                }
                if (ioTSubDevice != null) {
                    KasaTRVDetailNewActivity kasaTRVDetailNewActivity = KasaTRVDetailNewActivity.this;
                    EnumTemperatureUnit enumTempUnit = ioTSubDevice.getEnumTempUnit();
                    kotlin.jvm.internal.j.g(enumTempUnit, "it.enumTempUnit");
                    kasaTRVDetailNewActivity.mTempUnit = enumTempUnit;
                    IoTSubDevice ioTSubDevice2 = kasaTRVDetailNewActivity.mTRVDevice;
                    if (ioTSubDevice2 != null) {
                        kasaTRVDetailNewActivity.Gi(ioTSubDevice2);
                    }
                }
                TemperatureCorrectionBean temperatureCorrectionBean = KasaTRVDetailNewActivity.this.mTempCorrectionInfo;
                if (temperatureCorrectionBean != null) {
                    KasaTRVDetailNewActivity.this.Rh(temperatureCorrectionBean);
                }
                WindowOpenDetectionBean unused = KasaTRVDetailNewActivity.this.mWindowOpenInfo;
                qb0.a.q("TRV", "TRV Brief Info: " + g80.l.n(ioTSubDevice));
            }
        };
        liveDataH1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVDetailNewActivity.wi(lVar3, obj);
            }
        });
        LiveData<ChildProtectionBean> liveDataR0 = Th().R0();
        final yf0.l<ChildProtectionBean, pf0.j> lVar4 = new yf0.l<ChildProtectionBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity.subscribeToViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ChildProtectionBean childProtectionBean) {
                invoke2(childProtectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ChildProtectionBean childProtectionBean) {
                a aVar = KasaTRVDetailNewActivity.this.mKasaTRVControlPicker;
                if (aVar != null) {
                    aVar.d(childProtectionBean != null ? childProtectionBean.getEnable() : false);
                }
            }
        };
        liveDataR0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVDetailNewActivity.subscribeToViewModel$lambda$5(lVar4, obj);
            }
        });
        LiveData<FrostProtectionBean> liveDataV0 = Th().V0();
        final yf0.l<FrostProtectionBean, pf0.j> lVar5 = new yf0.l<FrostProtectionBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity.subscribeToViewModel.5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FrostProtectionBean frostProtectionBean) {
                invoke2(frostProtectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FrostProtectionBean frostProtectionBean) {
                KasaTRVDetailNewActivity.this.mFrostProtectionInfo = frostProtectionBean;
            }
        };
        liveDataV0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVDetailNewActivity.xi(lVar5, obj);
            }
        });
        LiveData<Integer> liveDataS0 = Th().S0();
        final yf0.l<Integer, pf0.j> lVar6 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity.subscribeToViewModel.6
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                IoTSubDevice ioTSubDevice = KasaTRVDetailNewActivity.this.mTRVDevice;
                boolean z11 = false;
                if (ioTSubDevice != null && !ioTSubDevice.isFrostProtectionOn()) {
                    z11 = true;
                }
                KasaTRVDetailNewActivity.fi(KasaTRVDetailNewActivity.this, z11, false, true, 2, null);
                if (num != null) {
                    KasaTRVDetailNewActivity.this.Vh(num.intValue());
                }
            }
        };
        liveDataS0.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVDetailNewActivity.yi(lVar6, obj);
            }
        });
        LiveData<LowBatteryStatus> liveDataK = LowBatteryFeature.INSTANCE.a(this, getMDeviceIdMD5(), Th().getLowBatteryFeatureHelper()).k();
        final yf0.l<LowBatteryStatus, pf0.j> lVar7 = new yf0.l<LowBatteryStatus, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity.subscribeToViewModel.7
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
                KasaTRVDetailNewActivity.this.mLowBatteryStatus = lowBatteryStatus;
                IoTSubDevice ioTSubDevice = KasaTRVDetailNewActivity.this.mTRVDevice;
                if (ioTSubDevice != null) {
                    KasaTRVDetailNewActivity kasaTRVDetailNewActivity = KasaTRVDetailNewActivity.this;
                    if (kasaTRVDetailNewActivity.Zh(ioTSubDevice)) {
                        return;
                    }
                    LowBatteryStatus lowBatteryStatus2 = kasaTRVDetailNewActivity.mLowBatteryStatus;
                    boolean z11 = false;
                    if (lowBatteryStatus2 != null && lowBatteryStatus2.getIsDisallowUpgrade()) {
                        kasaTRVDetailNewActivity.mi(2);
                        return;
                    }
                    LowBatteryStatus lowBatteryStatus3 = kasaTRVDetailNewActivity.mLowBatteryStatus;
                    if (lowBatteryStatus3 != null && lowBatteryStatus3.getIsLow()) {
                        z11 = true;
                    }
                    if (z11) {
                        kasaTRVDetailNewActivity.mi(1);
                    }
                }
            }
        };
        liveDataK.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVDetailNewActivity.zi(lVar7, obj);
            }
        });
        LiveData<SmartControlScheduleInfo> liveDataC1 = Th().c1();
        final yf0.l<SmartControlScheduleInfo, pf0.j> lVar8 = new yf0.l<SmartControlScheduleInfo, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVDetailNewActivity.subscribeToViewModel.8
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(SmartControlScheduleInfo smartControlScheduleInfo) {
                invoke2(smartControlScheduleInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartControlScheduleInfo smartControlScheduleInfo) {
                if (smartControlScheduleInfo != null ? kotlin.jvm.internal.j.c(smartControlScheduleInfo.getEnable(), Boolean.TRUE) : false) {
                    KasaTRVDetailNewActivity.vh(KasaTRVDetailNewActivity.this).A.setImageDrawable(ContextCompat.getDrawable(KasaTRVDetailNewActivity.this, R.drawable.ic_light_smart_open));
                } else {
                    KasaTRVDetailNewActivity.vh(KasaTRVDetailNewActivity.this).A.setImageDrawable(ContextCompat.getDrawable(KasaTRVDetailNewActivity.this, R.drawable.ic_light_smart));
                }
            }
        };
        liveDataC1.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVDetailNewActivity.Ai(lVar8, obj);
            }
        });
        LiveData<zy.n<CloudConnectStateResult>> liveDataN = Th().N();
        final AnonymousClass9 anonymousClass9 = new AnonymousClass9(this);
        liveDataN.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVDetailNewActivity.si(anonymousClass9, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataO = Th().O();
        final AnonymousClass10 anonymousClass10 = new AnonymousClass10(this);
        liveDataO.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVDetailNewActivity.ti(anonymousClass10, obj);
            }
        });
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.a.b
    public void zg(boolean z11) {
        a aVar = this.mKasaTRVControlPicker;
        if (aVar != null) {
            aVar.g(z11, true, true);
        }
        Th().m1(!z11);
        if (!r10.d.H0().E0(getMDeviceIdMD5()).booleanValue() && z11) {
            this.userShownWindowTip = true;
            r10.d.H0().r(getMDeviceIdMD5(), Boolean.TRUE);
        }
        f00.g.G(getMDeviceIdMD5(), z11);
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
    public void G6(CustomizableTabLayout.e eVar) {
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
    public void U9(CustomizableTabLayout.e eVar) {
    }

    @Override // com.tplink.hellotp.ui.tab.impl.CustomizableTabLayout.c
    public void n7(CustomizableTabLayout.e eVar) {
    }
}
