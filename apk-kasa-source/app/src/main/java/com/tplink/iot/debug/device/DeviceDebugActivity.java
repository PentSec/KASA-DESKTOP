package com.tplink.iot.debug.device;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.tplink.iot.databinding.ActivityDeviceDebugBinding;
import com.tplink.iot.debug.device.DebugTextContentFragment;
import com.tplink.iot.devicecommon.utils.RxJavaTransformersKt;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.DeviceTimeInfo;
import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.FwDownloadStatus;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceDebugActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b;\u0010<J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0003H\u0002J \u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0002J\b\u0010\u0011\u001a\u00020\u0006H\u0002J\b\u0010\u0012\u001a\u00020\u0006H\u0002J\u0012\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003J\b\u0010\u0016\u001a\u00020\u0006H\u0002J\b\u0010\u0017\u001a\u00020\u0006H\u0002J\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001b\u001a\u00020\u0006H\u0002J\u0010\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0003J\b\u0010\u001f\u001a\u00020\u0006H\u0002J\b\u0010 \u001a\u00020\u0006H\u0002J\b\u0010!\u001a\u00020\u0006H\u0002J\b\u0010\"\u001a\u00020\u001cH\u0016J\b\u0010#\u001a\u00020\u0006H\u0016J\b\u0010$\u001a\u00020\u0006H\u0014J\b\u0010%\u001a\u00020\u0006H\u0016J\b\u0010&\u001a\u00020\u0006H\u0017J\b\u0010'\u001a\u00020\u0006H\u0016R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u00101R\u001b\u00105\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b4\u00101R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010*\u001a\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/tplink/iot/debug/device/DeviceDebugActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityDeviceDebugBinding;", "", Constants.ScionAnalytics.PARAM_LABEL, FirebaseAnalytics.Param.CONTENT, "Lpf0/j;", "copyToClipboard", "getClipboardContent", "generateUrl", "getServerInfo", "serverType", "setServerInfo", AppMeasurementSdk.ConditionalUserProperty.NAME, "psd", "keyType", "setWirelessInfo", "getDeviceTime", "showDeviceComponents", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/DeviceTimeInfo;", "timeInfo", "showDeviceTime", "showThingModelInfo", AbstractSmartDevice.updateFw, "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/FwDownloadStatus;", "status", "processFwDownloadStatus", "doOnDownloadFailed", "", NotificationCompat.CATEGORY_PROGRESS, "updateProgress", "setHomeKitInfo", "getHomeKitInfo", "pasteHomeKitInfo", "getLayoutId", "loadData", "onDestroy", "setupDataBinding", "initView", "subscribeToViewModel", "Landroid/widget/ProgressBar;", "mProgressBar$delegate", "Lpf0/f;", "getMProgressBar", "()Landroid/widget/ProgressBar;", "mProgressBar", "Landroid/widget/TextView;", "mProgressTv$delegate", "getMProgressTv", "()Landroid/widget/TextView;", "mProgressTv", "mDeviceTimeTv$delegate", "getMDeviceTimeTv", "mDeviceTimeTv", "Lcom/tplink/iot/debug/device/DeviceDebugViewModel;", "mViewModel$delegate", "getMViewModel", "()Lcom/tplink/iot/debug/device/DeviceDebugViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceDebugActivity extends IoTMVVMBaseActivity<ActivityDeviceDebugBinding> {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    /* JADX INFO: renamed from: mProgressBar$delegate, reason: from kotlin metadata */
    private final pf0.f mProgressBar = kotlin.b.b(new yf0.a<ProgressBar>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity$mProgressBar$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ProgressBar invoke() {
            ProgressBar progressBar = DeviceDebugActivity.access$getMBinding(this.this$0).f26377p1;
            kotlin.jvm.internal.j.g(progressBar, "mBinding.progressBar");
            return progressBar;
        }
    });

    /* JADX INFO: renamed from: mProgressTv$delegate, reason: from kotlin metadata */
    private final pf0.f mProgressTv = kotlin.b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity$mProgressTv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextView invoke() {
            TextView textView = DeviceDebugActivity.access$getMBinding(this.this$0).f26387v3;
            kotlin.jvm.internal.j.g(textView, "mBinding.tvProgress");
            return textView;
        }
    });

    /* JADX INFO: renamed from: mDeviceTimeTv$delegate, reason: from kotlin metadata */
    private final pf0.f mDeviceTimeTv = kotlin.b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity$mDeviceTimeTv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextView invoke() {
            TextView textView = DeviceDebugActivity.access$getMBinding(this.this$0).f26391x2;
            kotlin.jvm.internal.j.g(textView, "mBinding.tvDeviceTime");
            return textView;
        }
    });

    /* JADX INFO: renamed from: mViewModel$delegate, reason: from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<DeviceDebugViewModel>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final DeviceDebugViewModel invoke() {
            DeviceDebugActivity deviceDebugActivity = this.this$0;
            DeviceDebugActivity deviceDebugActivity2 = this.this$0;
            return (DeviceDebugViewModel) new ViewModelProvider(deviceDebugActivity, new IoTViewModelFactory(deviceDebugActivity2, deviceDebugActivity2.getMDeviceIdMD5())).get(DeviceDebugViewModel.class);
        }
    });

    public static final /* synthetic */ ActivityDeviceDebugBinding access$getMBinding(DeviceDebugActivity deviceDebugActivity) {
        return deviceDebugActivity.getMBinding();
    }

    private final void copyToClipboard(String str, String str2) {
        Object systemService = getSystemService("clipboard");
        kotlin.jvm.internal.j.f(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(str, str2));
        Toast.makeText(this, "已复制：" + str2, 0).show();
    }

    private final void doOnDownloadFailed() {
        com.tplink.libbaseui.base.utils.f0.C(this, "下载失败");
        updateProgress(0);
        getMBinding().f26365f.setEnabled(true);
    }

    private final String generateUrl() {
        return SSLClient.HTTP_PREFIX + ((Object) getMBinding().f26392y.getText()) + ':' + ((Object) getMBinding().I.getText()) + '/' + ((Object) getMBinding().f26389x.getText()) + ".bin";
    }

    private final String getClipboardContent() {
        ClipData.Item itemAt;
        CharSequence text;
        String string;
        Object systemService = getSystemService("clipboard");
        kotlin.jvm.internal.j.f(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
        if (primaryClip != null && (itemAt = primaryClip.getItemAt(0)) != null && (text = itemAt.getText()) != null && (string = text.toString()) != null) {
            return string;
        }
        Toast.makeText(this, "剪贴板为空", 0).show();
        return "";
    }

    private final void getDeviceTime() {
        getMViewModel().getDeviceTime();
    }

    private final void getHomeKitInfo() {
        ze0.q<HomeKitInfo> qVarO0 = getMViewModel().getHomeKitInfo().o0(bf0.a.a());
        final yf0.l<HomeKitInfo, pf0.j> lVar = new yf0.l<HomeKitInfo, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity.getHomeKitInfo.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(HomeKitInfo homeKitInfo) {
                invoke2(homeKitInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HomeKitInfo homeKitInfo) {
                DebugTextContentFragment.Companion companion = DebugTextContentFragment.INSTANCE;
                String strK = xc0.b.k(homeKitInfo);
                kotlin.jvm.internal.j.g(strK, "toPrettyJson(it)");
                DebugTextContentFragment debugTextContentFragmentNewInstance = companion.newInstance("HomeKit Info", strK);
                FragmentManager supportFragmentManager = DeviceDebugActivity.this.getSupportFragmentManager();
                kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
                debugTextContentFragmentNewInstance.showSingle(supportFragmentManager);
            }
        };
        qVarO0.G(new df0.g() { // from class: com.tplink.iot.debug.device.i0
            @Override // df0.g
            public final void accept(Object obj) {
                DeviceDebugActivity.getHomeKitInfo$lambda$36(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getHomeKitInfo$lambda$36(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final TextView getMDeviceTimeTv() {
        return (TextView) this.mDeviceTimeTv.getValue();
    }

    private final ProgressBar getMProgressBar() {
        return (ProgressBar) this.mProgressBar.getValue();
    }

    private final TextView getMProgressTv() {
        return (TextView) this.mProgressTv.getValue();
    }

    private final DeviceDebugViewModel getMViewModel() {
        return (DeviceDebugViewModel) this.mViewModel.getValue();
    }

    private final void getServerInfo() {
        getMViewModel().getServerInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.showDeviceComponents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$1(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.copyToClipboard("FirmwareUrl", this$0.generateUrl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$10(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.setHomeKitInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$11(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getHomeKitInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$12(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.pasteHomeKitInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$13(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        boolean z11 = !this$0.getMViewModel().getIsHomeKitInfoVisible().get();
        this$0.getMViewModel().getIsHomeKitInfoVisible().set(z11);
        this$0.getMBinding().W.animate().rotation(z11 ? 180.0f : 0.0f).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$15$lambda$14(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getMViewModel().setSub1gSetInfo(new Sub1gSetInfoParams(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$17$lambda$16(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getMViewModel().getDeviceInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$18(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gotoActivityByDeviceIdMD5(DebugDeviceLocalRequestActivity.class, this$0.getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$2(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Matcher matcher = Pattern.compile("^http://(.*):(.*)/(.*).bin$").matcher(this$0.getClipboardContent());
        if (matcher.matches() && matcher.groupCount() == 3) {
            this$0.getMBinding().f26392y.setText(matcher.group(1));
            this$0.getMBinding().I.setText(matcher.group(2));
            this$0.getMBinding().f26389x.setText(matcher.group(3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        view.setEnabled(false);
        this$0.updateFw();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getServerInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.setServerInfo(this$0.getMViewModel().getDeviceEnv());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.setWirelessInfo(String.valueOf(this$0.getMBinding().M.getText()), String.valueOf(this$0.getMBinding().L.getText()), String.valueOf(this$0.getMBinding().P.getText()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getDeviceTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$9(DeviceDebugActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.showThingModelInfo();
    }

    private final void pasteHomeKitInfo() {
        pf0.j jVar;
        String clipboardContent = getClipboardContent();
        if (!kotlin.text.t.t(clipboardContent)) {
            HomeKitInfo homeKitInfo = (HomeKitInfo) xc0.b.d(clipboardContent, HomeKitInfo.class);
            if (homeKitInfo != null) {
                getMViewModel().getMfiTokenUuid().set(homeKitInfo.getMfiTokenUuid());
                getMViewModel().getMfiTokenToken().set(homeKitInfo.getMfiTokenToken());
                getMViewModel().getMfiSetupId().set(homeKitInfo.getMfiSetupId());
                getMViewModel().getMfiSetupCode().set(homeKitInfo.getMfiSetupCode());
                jVar = pf0.j.f86523a;
            } else {
                jVar = null;
            }
            if (jVar == null) {
                Toast.makeText(this, "剪贴板的HomeKit信息格式不对", 0).show();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processFwDownloadStatus(FwDownloadStatus fwDownloadStatus) {
        switch (fwDownloadStatus.getErrorCode()) {
            case 1:
            case 3:
                getMBinding().f26365f.setEnabled(true);
                doOnDownloadFailed();
                break;
            case 2:
                getMBinding().f26365f.setEnabled(true);
                updateProgress(100);
                com.tplink.libbaseui.base.utils.f0.Q(this, "下载成功", null);
                break;
            case 4:
                updateProgress(fwDownloadStatus.getDownloadProgress());
                break;
            case 5:
                getMBinding().f26365f.setEnabled(true);
                updateProgress(100);
                com.tplink.libbaseui.base.utils.f0.y(this, "安装固件中...");
                break;
            case 6:
                getMBinding().f26365f.setEnabled(true);
                com.tplink.libbaseui.base.utils.f0.Q(this, "安装成功！", null);
                break;
        }
    }

    private final void setHomeKitInfo() {
        String homeKitInfo$check;
        String homeKitInfo$check2;
        String homeKitInfo$check3;
        String homeKitInfo$check4 = setHomeKitInfo$check(getMViewModel().getMfiTokenUuid().get(), this);
        if (homeKitInfo$check4 == null || (homeKitInfo$check = setHomeKitInfo$check(getMViewModel().getMfiTokenToken().get(), this)) == null || (homeKitInfo$check2 = setHomeKitInfo$check(getMViewModel().getMfiSetupId().get(), this)) == null || (homeKitInfo$check3 = setHomeKitInfo$check(getMViewModel().getMfiSetupCode().get(), this)) == null) {
            return;
        }
        ze0.a aVarU = getMViewModel().setHomeKitInfo(new HomeKitInfo(homeKitInfo$check4, homeKitInfo$check, homeKitInfo$check2, homeKitInfo$check3)).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity.setHomeKitInfo.1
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
                com.tplink.iot.Utils.extension.l.x(DeviceDebugActivity.this, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.debug.device.i
            @Override // df0.g
            public final void accept(Object obj) {
                DeviceDebugActivity.setHomeKitInfo$lambda$33(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.debug.device.t
            @Override // df0.a
            public final void run() {
                DeviceDebugActivity.setHomeKitInfo$lambda$34(this.f38902a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity.setHomeKitInfo.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.iot.Utils.extension.l.l(DeviceDebugActivity.this, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.debug.device.e0
            @Override // df0.g
            public final void accept(Object obj) {
                DeviceDebugActivity.setHomeKitInfo$lambda$35(lVar2, obj);
            }
        }).C();
    }

    private static final String setHomeKitInfo$check(String str, DeviceDebugActivity deviceDebugActivity) {
        if (!(str == null || kotlin.text.t.t(str))) {
            return str;
        }
        com.tplink.iot.Utils.extension.l.t(deviceDebugActivity, "HomeKit信息错误", null, 2, null);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setHomeKitInfo$lambda$33(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setHomeKitInfo$lambda$34(DeviceDebugActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.o(this$0, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setHomeKitInfo$lambda$35(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void setServerInfo(String str) {
        ze0.a aVarU = getMViewModel().setServerInfo(str).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity.setServerInfo.1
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
                com.tplink.iot.Utils.extension.l.x(DeviceDebugActivity.this, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.debug.device.a0
            @Override // df0.g
            public final void accept(Object obj) {
                DeviceDebugActivity.setServerInfo$lambda$24(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.debug.device.b0
            @Override // df0.a
            public final void run() {
                DeviceDebugActivity.setServerInfo$lambda$25(this.f38867a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity.setServerInfo.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.iot.Utils.extension.l.l(DeviceDebugActivity.this, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.debug.device.c0
            @Override // df0.g
            public final void accept(Object obj) {
                DeviceDebugActivity.setServerInfo$lambda$26(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setServerInfo$lambda$24(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setServerInfo$lambda$25(DeviceDebugActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.o(this$0, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setServerInfo$lambda$26(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void setWirelessInfo(String str, String str2, String str3) {
        ze0.a aVarU = getMViewModel().setWirelessInfo(str, str2, str3).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity.setWirelessInfo.1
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
                com.tplink.iot.Utils.extension.l.x(DeviceDebugActivity.this, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.debug.device.j0
            @Override // df0.g
            public final void accept(Object obj) {
                DeviceDebugActivity.setWirelessInfo$lambda$27(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.debug.device.k0
            @Override // df0.a
            public final void run() {
                DeviceDebugActivity.setWirelessInfo$lambda$28(this.f38885a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity.setWirelessInfo.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.iot.Utils.extension.l.l(DeviceDebugActivity.this, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.debug.device.l0
            @Override // df0.g
            public final void accept(Object obj) {
                DeviceDebugActivity.setWirelessInfo$lambda$29(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setWirelessInfo$lambda$27(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setWirelessInfo$lambda$28(DeviceDebugActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.o(this$0, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setWirelessInfo$lambda$29(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void showDeviceComponents() {
        String deviceComponentsStr = xc0.b.k(getMViewModel().getDeviceComponents());
        DebugTextContentFragment.Companion companion = DebugTextContentFragment.INSTANCE;
        kotlin.jvm.internal.j.g(deviceComponentsStr, "deviceComponentsStr");
        DebugTextContentFragment debugTextContentFragmentNewInstance = companion.newInstance("DeviceComponents", deviceComponentsStr);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        debugTextContentFragmentNewInstance.showSingle(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    public final void showDeviceTime(DeviceTimeInfo deviceTimeInfo) {
        if (deviceTimeInfo == null) {
            getMDeviceTimeTv().setText("未知");
            return;
        }
        TimeZone timezone = TimeZone.getTimeZone(deviceTimeInfo.getRegion());
        Date date = new Date(deviceTimeInfo.getTimestamp() * 1000);
        kotlin.jvm.internal.j.g(timezone, "timezone");
        String strS = e00.a.s(date, "yyyy-MM-dd HH:mm:ss", timezone, null, 4, null);
        getMDeviceTimeTv().setText(xc0.b.k(deviceTimeInfo) + '\n' + strS);
    }

    private final void showThingModelInfo() {
        String thingModelStr = xc0.b.k(getMViewModel().getThingModel());
        DebugTextContentFragment.Companion companion = DebugTextContentFragment.INSTANCE;
        kotlin.jvm.internal.j.g(thingModelStr, "thingModelStr");
        DebugTextContentFragment debugTextContentFragmentNewInstance = companion.newInstance("ThingModel", thingModelStr);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        debugTextContentFragmentNewInstance.showSingle(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$20(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$21(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$22(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$23(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void updateFw() {
        String strGenerateUrl = generateUrl();
        if (!kotlin.text.t.t(strGenerateUrl)) {
            ze0.a aVarU = getMViewModel().sendDownloadFwCmd(strGenerateUrl).G(jf0.a.c()).u(bf0.a.a());
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity.updateFw.1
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
                    com.tplink.libbaseui.base.utils.f0.y(DeviceDebugActivity.this, "Sending command...");
                }
            };
            ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.debug.device.x
                @Override // df0.g
                public final void accept(Object obj) {
                    DeviceDebugActivity.updateFw$lambda$30(lVar, obj);
                }
            }).l(new df0.a() { // from class: com.tplink.iot.debug.device.y
                @Override // df0.a
                public final void run() {
                    DeviceDebugActivity.updateFw$lambda$31(this.f38912a);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity.updateFw.3
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                    invoke2(th2);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Throwable th2) {
                    DeviceDebugActivity.access$getMBinding(DeviceDebugActivity.this).f26365f.setEnabled(true);
                    com.tplink.libbaseui.base.utils.f0.C(DeviceDebugActivity.this, "Send command Failed：" + th2);
                }
            };
            aVarL.m(new df0.g() { // from class: com.tplink.iot.debug.device.z
                @Override // df0.g
                public final void accept(Object obj) {
                    DeviceDebugActivity.updateFw$lambda$32(lVar2, obj);
                }
            }).C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateFw$lambda$30(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateFw$lambda$31(DeviceDebugActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.libbaseui.base.utils.f0.Q(this$0, "Send command success", null);
        this$0.updateProgress(0);
        this$0.getMViewModel().startDownload(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateFw$lambda$32(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @SuppressLint({"SetTextI18n"})
    private final void updateProgress(int i11) {
        getMProgressBar().setProgress(i11);
        TextView mProgressTv = getMProgressTv();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i11);
        sb2.append('%');
        mProgressTv.setText(sb2.toString());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this._$_findViewCache;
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

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_device_debug;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x01a7  */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    @android.annotation.SuppressLint({"SetTextI18n"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.debug.device.DeviceDebugActivity.initView():void");
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        getMViewModel().startDownload(true);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        getMViewModel().stopDownload();
        super.onDestroy();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        getMBinding().d(getMViewModel());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<FwDownloadStatus> fwStatusLiveData = getMViewModel().getFwStatusLiveData();
        final yf0.l<FwDownloadStatus, pf0.j> lVar = new yf0.l<FwDownloadStatus, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FwDownloadStatus fwDownloadStatus) {
                invoke2(fwDownloadStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FwDownloadStatus it) {
                DeviceDebugActivity deviceDebugActivity = DeviceDebugActivity.this;
                kotlin.jvm.internal.j.g(it, "it");
                deviceDebugActivity.processFwDownloadStatus(it);
            }
        };
        fwStatusLiveData.observe(this, new Observer() { // from class: com.tplink.iot.debug.device.d0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceDebugActivity.subscribeToViewModel$lambda$20(lVar, obj);
            }
        });
        LiveData<DeviceTimeInfo> deviceTimeLiveData = getMViewModel().getDeviceTimeLiveData();
        final yf0.l<DeviceTimeInfo, pf0.j> lVar2 = new yf0.l<DeviceTimeInfo, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DeviceTimeInfo deviceTimeInfo) {
                invoke2(deviceTimeInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DeviceTimeInfo deviceTimeInfo) {
                DeviceDebugActivity.this.showDeviceTime(deviceTimeInfo);
            }
        };
        deviceTimeLiveData.observe(this, new Observer() { // from class: com.tplink.iot.debug.device.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceDebugActivity.subscribeToViewModel$lambda$21(lVar2, obj);
            }
        });
        LiveData<String> serverTypeLiveData = getMViewModel().getServerTypeLiveData();
        final yf0.l<String, pf0.j> lVar3 = new yf0.l<String, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(String str) {
                invoke2(str);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                TextView textView = DeviceDebugActivity.access$getMBinding(DeviceDebugActivity.this).f26371m4;
                if (str == null) {
                    str = "未知";
                }
                textView.setText(str);
            }
        };
        serverTypeLiveData.observe(this, new Observer() { // from class: com.tplink.iot.debug.device.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceDebugActivity.subscribeToViewModel$lambda$22(lVar3, obj);
            }
        });
        MutableLiveData<p20.a<Integer>> requestEvent = getMViewModel().getRequestEvent();
        final yf0.l<p20.a<Integer>, pf0.j> lVar4 = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.debug.device.DeviceDebugActivity.subscribeToViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                RxJavaTransformersKt.t(DeviceDebugActivity.this, aVar, null, null, 6, null);
            }
        };
        requestEvent.observe(this, new Observer() { // from class: com.tplink.iot.debug.device.h0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceDebugActivity.subscribeToViewModel$lambda$23(lVar4, obj);
            }
        });
    }
}
