package com.tplink.iot.robot.setting.view;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.iot.cloud.bean.thing.common.ThingFirmware;
import com.tplink.iot.databinding.ActivityIotFirmwareDownloadAndInstallMultiStatusBinding;
import com.tplink.iot.databinding.ActivityIotFirmwareLoadingBinding;
import com.tplink.iot.databinding.ActivityRobotFirmwareUpdateBinding;
import com.tplink.iot.devicecommon.utils.DeviceLowBatteryUtils;
import com.tplink.iot.devicefeature.firmware.errorstatus.RestartGuideCheckFragment;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotFirmwareUpdateViewModel;
import com.tplink.iot.widget.ProgressBarButton;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.result.RealTimeBatteryInfoResult;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotFirmwareUpdateActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 02\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00011B\u0007¢\u0006\u0004\b.\u0010/J\u001a\u0010\b\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\u0018\u0010\r\u001a\u00020\u00072\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0012\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000eH\u0002J\b\u0010\u0016\u001a\u00020\u0007H\u0002J\"\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000e2\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0018H\u0002J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000eH\u0002J\b\u0010\u001d\u001a\u00020\u000eH\u0016J\b\u0010\u001e\u001a\u00020\u0007H\u0014J\b\u0010\u001f\u001a\u00020\u0007H\u0014J\u000e\u0010 \u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eJ\b\u0010!\u001a\u00020\u0007H\u0014J\u0010\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020\u0007H\u0016R\u0016\u0010(\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010-\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u00062"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotFirmwareUpdateActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotFirmwareUpdateBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotFirmwareUpdateViewModel;", "Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/result/RealTimeBatteryInfoResult;", "result", "Lpf0/j;", "Nh", "Zh", "Lp20/a;", "", NotificationCompat.CATEGORY_EVENT, "Mh", "", DefaultStatesBean.KEY_STATE, "Th", "Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "downloadProgressState", "li", "installTime", "Rh", "Kh", "errorCode", "Lkotlin/Function0;", "action", "Uh", "resId", "Xh", "getLayoutId", "initView", "subscribeToViewModel", "Wh", "onDestroy", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onBackPressed", "e", "I", "mCurrentState", "f", "mErrorCode", "g", "Z", "showingToast", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotFirmwareUpdateActivity extends RobotBaseSettingsActivity<ActivityRobotFirmwareUpdateBinding, RobotFirmwareUpdateViewModel> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mCurrentState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mErrorCode;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean showingToast;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f48052i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotFirmwareUpdateActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\nR\u0014\u0010\u0012\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\nR\u0014\u0010\u0013\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\nR\u0014\u0010\u0014\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\nR\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotFirmwareUpdateActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "", "BATTERY_DETECTING", "I", "BATTERY_DETECT_FAIL", "BATTERY_DETECT_FINISH", "CHECK_SUCCESS", "DOWNLOADED_BUT_NOT_TRANSFERRED", "DOWNLOADING", "DOWNLOAD_FAIL", "INSTALLING", "INSTALL_FAIL", "INSTALL_SUCCESS", "LOADING", "TAG", "Ljava/lang/String;", "TRANSFER_FAIL", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotFirmwareUpdateActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotFirmwareUpdateActivity() {
        super(RobotFirmwareUpdateViewModel.class);
        this.mCurrentState = 1;
    }

    public static final /* synthetic */ ActivityRobotFirmwareUpdateBinding Bh(RobotFirmwareUpdateActivity robotFirmwareUpdateActivity) {
        return robotFirmwareUpdateActivity.eh();
    }

    public static final /* synthetic */ RobotFirmwareUpdateViewModel Dh(RobotFirmwareUpdateActivity robotFirmwareUpdateActivity) {
        return robotFirmwareUpdateActivity.gh();
    }

    private final void Kh() {
        int i11 = this.mCurrentState;
        if (i11 == 3 || i11 == 5) {
            new TPMaterialDialogV2.Builder(this).g(8, 8).setMessage(R.string.fw_downloading_background_hint).o(R.string.share_device_share_device_got_it, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.robot.setting.view.b0
                @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
                public final void onClick(View view) {
                    RobotFirmwareUpdateActivity.Lh(this.f48132a, view);
                }
            }).show();
        } else {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(RobotFirmwareUpdateActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Mh(p20.a<Boolean> aVar) {
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Nh(zy.n<RealTimeBatteryInfoResult> nVar) {
        qb0.a.q("FirmwareUpdate", "handleRealTimeBatteryInfoResult");
        if (nVar == null) {
            return;
        }
        int iB = nVar.b();
        if (iB == 10) {
            qb0.a.q("FirmwareUpdate", "handleRealTimeBatteryInfoResult detecting");
            com.tplink.libbaseui.base.utils.f0.w(this);
            return;
        }
        if (iB != 20) {
            if (iB != 30) {
                return;
            }
            qb0.a.q("FirmwareUpdate", "handleRealTimeBatteryInfoResult fail");
            Uh(this.mErrorCode, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity$handleRealTimeBatteryInfoResult$2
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
                    this.this$0.Xh(R.string.common_operation_failed);
                }
            });
            return;
        }
        if (nVar.a() == null) {
            qb0.a.q("FirmwareUpdate", "handleRealTimeBatteryInfoResult null result");
            Uh(this.mErrorCode, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity$handleRealTimeBatteryInfoResult$1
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
                    this.this$0.Xh(R.string.common_operation_failed);
                }
            });
            return;
        }
        qb0.a.q("FirmwareUpdate", "handleRealTimeBatteryInfoResult finish rtBatteryInfo: " + xc0.b.k(nVar.a()));
        com.tplink.libbaseui.base.utils.f0.j();
        RealTimeBatteryInfoResult realTimeBatteryInfoResultA = nVar.a();
        kotlin.jvm.internal.j.e(realTimeBatteryInfoResultA);
        if (!realTimeBatteryInfoResultA.getAllowUpgrade()) {
            DeviceLowBatteryUtils.d(this, gh().getMBaseALIoTDevice());
        } else {
            qb0.a.q("FirmwareUpdate", "handleRealTimeBatteryInfoResult startDownload");
            Zh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(final RobotFirmwareUpdateActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        RestartGuideCheckFragment restartGuideCheckFragmentA = RestartGuideCheckFragment.INSTANCE.a(this$0.getDeviceIdMD5(), this$0.gh().getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String());
        restartGuideCheckFragmentA.td(new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity$initView$2$1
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
                RobotFirmwareUpdateActivity.Dh(this.this$0).D1();
            }
        });
        FragmentManager supportFragmentManager = this$0.getSupportFragmentManager();
        kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
        restartGuideCheckFragmentA.showSingle(supportFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ph(RobotFirmwareUpdateActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Zh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(RobotFirmwareUpdateActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gotoActivityByDeviceIdMD5(RobotAutoUpdateActivity.class, this$0.getDeviceIdMD5());
    }

    private final void Rh(int i11) {
        eh().f29167c.f27223k.setModeAndTextParams(2, getString(R.string.fw_installing));
        Wh(5);
        this.mHandler.postDelayed(new Runnable() { // from class: com.tplink.iot.robot.setting.view.g0
            @Override // java.lang.Runnable
            public final void run() {
                RobotFirmwareUpdateActivity.Sh(this.f48155a);
            }
        }, ((long) i11) * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sh(RobotFirmwareUpdateActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Wh(7);
    }

    private final void Th(int i11) {
        boolean z11 = (i11 == 3 || i11 == 5) ? false : true;
        RelativeLayout relativeLayout = eh().f29167c.f27217c.f36832d;
        relativeLayout.setEnabled(z11);
        relativeLayout.setAlpha(z11 ? 1.0f : 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Uh(int i11, yf0.a<pf0.j> aVar) {
        if (i11 == -3008) {
            Xh(R.string.robot_power_switch_turn_off);
            return;
        }
        if (i11 == -3004) {
            Xh(R.string.robot_fw_update_failed);
        } else if (i11 == -3001) {
            Xh(R.string.robot_operation_start_clean_failed_low_battery);
        } else if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void Vh(RobotFirmwareUpdateActivity robotFirmwareUpdateActivity, int i11, yf0.a aVar, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            aVar = null;
        }
        robotFirmwareUpdateActivity.Uh(i11, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Xh(int i11) {
        if (this.showingToast) {
            return;
        }
        this.showingToast = true;
        new TPMaterialDialogV3.Builder(this).i(getString(i11)).o(R.string.common_ok, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.robot.setting.view.e0
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                RobotFirmwareUpdateActivity.Yh(this.f48147a, view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yh(RobotFirmwareUpdateActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.showingToast = false;
    }

    private final void Zh() {
        final FirmwareDownloadState mFirmwareDownloadStateWhenAutoUpgradeDownloaded = gh().getMFirmwareDownloadStateWhenAutoUpgradeDownloaded();
        if (!gh().getMIsFwCheckedDownloadedByAutoUpgrade() || mFirmwareDownloadStateWhenAutoUpgradeDownloaded == null) {
            gh().W1();
            Wh(3);
            ProgressBarButton progressBarButton = eh().f29167c.f27223k;
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String string = getString(R.string.fw_downloading_prefix);
            kotlin.jvm.internal.j.g(string, "getString(R.string.fw_downloading_prefix)");
            String str = String.format(string, Arrays.copyOf(new Object[]{"0%"}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            progressBarButton.setProgressModeAndTextParams(0, str);
        } else {
            ze0.a aVarL = gh().Z1().u(bf0.a.a()).l(new df0.a() { // from class: com.tplink.iot.robot.setting.view.c0
                @Override // df0.a
                public final void run() {
                    RobotFirmwareUpdateActivity.ai(mFirmwareDownloadStateWhenAutoUpgradeDownloaded, this);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity$startDownload$2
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
                    RobotFirmwareUpdateActivity robotFirmwareUpdateActivity = this.this$0;
                    int i11 = robotFirmwareUpdateActivity.mErrorCode;
                    final RobotFirmwareUpdateActivity robotFirmwareUpdateActivity2 = this.this$0;
                    robotFirmwareUpdateActivity.Uh(i11, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity$startDownload$2.1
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
                            robotFirmwareUpdateActivity2.Xh(R.string.common_operation_failed);
                        }
                    });
                }
            };
            aVarL.m(new df0.g() { // from class: com.tplink.iot.robot.setting.view.d0
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotFirmwareUpdateActivity.ci(lVar, obj);
                }
            }).C();
            eh().f29167c.f27223k.setModeAndTextParams(2, getString(R.string.fw_installing));
            Wh(5);
        }
        uo.l.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ai(FirmwareDownloadState firmwareDownloadState, final RobotFirmwareUpdateActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        qb0.a.q("FirmwareUpdate", "startDownload WhenAutoUpgrade send cmd success. Start countdown.");
        this$0.mHandler.postDelayed(new Runnable() { // from class: com.tplink.iot.robot.setting.view.h0
            @Override // java.lang.Runnable
            public final void run() {
                RobotFirmwareUpdateActivity.bi(this.f48159a);
            }
        }, ((long) (firmwareDownloadState.getUpgradeTime() + firmwareDownloadState.getRebootTime())) * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bi(RobotFirmwareUpdateActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Wh(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ci(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void di(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ei(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ii(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ji(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ki(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void li(FirmwareDownloadState firmwareDownloadState) {
        if (firmwareDownloadState != null) {
            int status = firmwareDownloadState.getStatus();
            if (status == 0) {
                if (this.mCurrentState == 3) {
                    Wh(4);
                    return;
                }
                return;
            }
            if (status != 1 && status != 2) {
                if (status != 3) {
                    return;
                }
                Rh(firmwareDownloadState.getUpgradeTime() + firmwareDownloadState.getRebootTime());
                return;
            }
            ProgressBarButton progressBarButton = eh().f29167c.f27223k;
            int downloadProgress = firmwareDownloadState.getDownloadProgress();
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String string = getString(R.string.fw_downloading_prefix);
            kotlin.jvm.internal.j.g(string, "getString(R.string.fw_downloading_prefix)");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(firmwareDownloadState.getDownloadProgress());
            sb2.append('%');
            String str = String.format(string, Arrays.copyOf(new Object[]{sb2.toString()}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            progressBarButton.setProgressModeAndTextParams(downloadProgress, str);
            this.mHandler.postDelayed(new Runnable() { // from class: com.tplink.iot.robot.setting.view.f0
                @Override // java.lang.Runnable
                public final void run() {
                    RobotFirmwareUpdateActivity.mi(this.f48151a);
                }
            }, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mi(RobotFirmwareUpdateActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().K1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void Wh(int i11) {
        ActivityIotFirmwareLoadingBinding activityIotFirmwareLoadingBinding = eh().f29166b;
        activityIotFirmwareLoadingBinding.getRoot().setVisibility(8);
        activityIotFirmwareLoadingBinding.f27234a.i();
        ActivityIotFirmwareDownloadAndInstallMultiStatusBinding activityIotFirmwareDownloadAndInstallMultiStatusBinding = eh().f29167c;
        activityIotFirmwareDownloadAndInstallMultiStatusBinding.getRoot().setVisibility(8);
        activityIotFirmwareDownloadAndInstallMultiStatusBinding.f27216b.setImageResource(R.mipmap.info_yellow);
        activityIotFirmwareDownloadAndInstallMultiStatusBinding.f27221g.setVisibility(8);
        activityIotFirmwareDownloadAndInstallMultiStatusBinding.f27215a.setVisibility(8);
        activityIotFirmwareDownloadAndInstallMultiStatusBinding.f27230w.setVisibility(8);
        activityIotFirmwareDownloadAndInstallMultiStatusBinding.f27223k.setVisibility(8);
        activityIotFirmwareDownloadAndInstallMultiStatusBinding.f27229v.setVisibility(8);
        this.mCurrentState = i11;
        switch (i11) {
            case 1:
                ActivityIotFirmwareLoadingBinding activityIotFirmwareLoadingBinding2 = eh().f29166b;
                activityIotFirmwareLoadingBinding2.getRoot().setVisibility(0);
                activityIotFirmwareLoadingBinding2.f27234a.g();
                gh().D1();
                break;
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                ActivityIotFirmwareDownloadAndInstallMultiStatusBinding activityIotFirmwareDownloadAndInstallMultiStatusBinding2 = eh().f29167c;
                activityIotFirmwareDownloadAndInstallMultiStatusBinding2.getRoot().setVisibility(0);
                activityIotFirmwareDownloadAndInstallMultiStatusBinding2.f27221g.setVisibility(0);
                activityIotFirmwareDownloadAndInstallMultiStatusBinding2.f27216b.setImageResource(R.mipmap.info_yellow);
                activityIotFirmwareDownloadAndInstallMultiStatusBinding2.f27226q.setText(R.string.fw_check_success_title);
                ActivityIotFirmwareDownloadAndInstallMultiStatusBinding activityIotFirmwareDownloadAndInstallMultiStatusBinding3 = eh().f29167c;
                if (2 == i11) {
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27215a.setVisibility(0);
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27215a.setText(R.string.fw_update_now);
                } else if (6 == i11) {
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27226q.setText(R.string.fw_install_fail_title);
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27215a.setVisibility(0);
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27215a.setText(R.string.iot_philips_hue_bridge_try_again);
                    Uh(this.mErrorCode, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity$showLayoutByState$7$1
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
                            this.this$0.Xh(R.string.account_login_common_failed_tip);
                        }
                    });
                    uo.l.f(getDeviceIdMD5(), false);
                } else if (7 == i11) {
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27227r.setVisibility(4);
                    gh().n0();
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27216b.setImageResource(R.mipmap.info_success);
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27226q.setText(R.string.fw_install_success_title);
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27221g.setVisibility(8);
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27220f.setVisibility(8);
                    uo.l.f(getDeviceIdMD5(), true);
                } else if (8 == i11) {
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27229v.setVisibility(0);
                } else if (9 != i11) {
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27223k.setVisibility(0);
                    if (5 == i11) {
                        gh().V1();
                        activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27223k.setModeAndTextParams(2, getResources().getString(R.string.fw_installing));
                    }
                } else {
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27216b.setImageResource(R.mipmap.info_failed);
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27226q.setText(R.string.fw_transfer_failed);
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding3.f27229v.setVisibility(0);
                }
                break;
            case 4:
                ActivityIotFirmwareDownloadAndInstallMultiStatusBinding activityIotFirmwareDownloadAndInstallMultiStatusBinding4 = eh().f29167c;
                activityIotFirmwareDownloadAndInstallMultiStatusBinding4.getRoot().setVisibility(0);
                activityIotFirmwareDownloadAndInstallMultiStatusBinding4.f27216b.setImageResource(R.mipmap.info_failed);
                activityIotFirmwareDownloadAndInstallMultiStatusBinding4.f27226q.setText(R.string.download_failed);
                activityIotFirmwareDownloadAndInstallMultiStatusBinding4.f27215a.setVisibility(0);
                activityIotFirmwareDownloadAndInstallMultiStatusBinding4.f27215a.setText(R.string.iot_philips_hue_bridge_try_again);
                Uh(this.mErrorCode, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity$showLayoutByState$5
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
                        this.this$0.Xh(R.string.fw_download_fail_toast_tips);
                    }
                });
                break;
        }
        Th(i11);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_firmware_update;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        eh().f29166b.f27234a.setProgressBarColor(ContextCompat.getColor(this, R.color.common_iot_light_gray));
        ActivityIotFirmwareLoadingBinding activityIotFirmwareLoadingBinding = eh().f29166b;
        activityIotFirmwareLoadingBinding.f27234a.setProgressBarColor(ContextCompat.getColor(this, R.color.common_iot_light_gray));
        activityIotFirmwareLoadingBinding.getRoot().setBackgroundColor(ContextCompat.getColor(this, R.color.robot_common_bg_color));
        com.tplink.iot.Utils.w0.o(eh().f29167c.f27229v, getString(R.string.how_to_restart_device), ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.robot.setting.view.y
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                RobotFirmwareUpdateActivity.Oh(this.f48364a);
            }
        });
        ActivityIotFirmwareDownloadAndInstallMultiStatusBinding activityIotFirmwareDownloadAndInstallMultiStatusBinding = eh().f29167c;
        activityIotFirmwareDownloadAndInstallMultiStatusBinding.f27220f.setVisibility(8);
        activityIotFirmwareDownloadAndInstallMultiStatusBinding.f27215a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.i0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotFirmwareUpdateActivity.Ph(this.f48163a, view);
            }
        });
        activityIotFirmwareDownloadAndInstallMultiStatusBinding.f27217c.f36832d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.j0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotFirmwareUpdateActivity.Qh(this.f48167a, view);
            }
        });
        activityIotFirmwareDownloadAndInstallMultiStatusBinding.f27217c.f36830b.setText(R.string.common_on);
        uo.l.d();
        Wh(1);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Kh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        com.tplink.libbaseui.base.core.r rVar = this.mHandler;
        if (rVar != null) {
            rVar.removeCallbacksAndMessages(null);
        }
        super.onDestroy();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        Kh();
        return true;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        LiveData<Integer> liveDataJ1 = gh().J1();
        final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer errorCode) {
                RobotFirmwareUpdateActivity robotFirmwareUpdateActivity = RobotFirmwareUpdateActivity.this;
                kotlin.jvm.internal.j.g(errorCode, "errorCode");
                robotFirmwareUpdateActivity.mErrorCode = errorCode.intValue();
                RobotFirmwareUpdateActivity.Vh(RobotFirmwareUpdateActivity.this, errorCode.intValue(), null, 2, null);
            }
        };
        liveDataJ1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.k0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotFirmwareUpdateActivity.subscribeToViewModel$lambda$5(lVar, obj);
            }
        });
        LiveData<RobotBaseDeviceInfo> liveDataB0 = gh().B0();
        final yf0.l<RobotBaseDeviceInfo, pf0.j> lVar2 = new yf0.l<RobotBaseDeviceInfo, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                invoke2(robotBaseDeviceInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                if (robotBaseDeviceInfo != null) {
                    RobotFirmwareUpdateActivity robotFirmwareUpdateActivity = RobotFirmwareUpdateActivity.this;
                    RobotFirmwareUpdateActivity.Bh(robotFirmwareUpdateActivity).f29167c.f27228s.setText(robotBaseDeviceInfo.getNickname());
                    if (TextUtils.isEmpty(robotBaseDeviceInfo.getLocation())) {
                        RobotFirmwareUpdateActivity.Bh(robotFirmwareUpdateActivity).f29167c.f27219e.setVisibility(8);
                    } else {
                        RobotFirmwareUpdateActivity.Bh(robotFirmwareUpdateActivity).f29167c.f27219e.setVisibility(0);
                        RobotFirmwareUpdateActivity.Bh(robotFirmwareUpdateActivity).f29167c.f27225p.setText(robotBaseDeviceInfo.getLocation());
                    }
                }
            }
        };
        liveDataB0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.l0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotFirmwareUpdateActivity.hi(lVar2, obj);
            }
        });
        LiveData<ThingFirmware> liveDataO0 = gh().o0();
        final yf0.l<ThingFirmware, pf0.j> lVar3 = new yf0.l<ThingFirmware, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ThingFirmware thingFirmware) {
                invoke2(thingFirmware);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ThingFirmware thingFirmware) {
                if (thingFirmware != null) {
                    ActivityIotFirmwareDownloadAndInstallMultiStatusBinding activityIotFirmwareDownloadAndInstallMultiStatusBinding = RobotFirmwareUpdateActivity.Bh(RobotFirmwareUpdateActivity.this).f29167c;
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding.f27224o.setText(thingFirmware.getFwVer());
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding.f27224o.setTextDirection(3);
                    activityIotFirmwareDownloadAndInstallMultiStatusBinding.f27231x.setText(thingFirmware.getReleaseNote());
                }
            }
        };
        liveDataO0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.m0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotFirmwareUpdateActivity.ii(lVar3, obj);
            }
        });
        LiveData<Boolean> liveDataR1 = gh().R1();
        final yf0.l<Boolean, pf0.j> lVar4 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity.subscribeToViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool != null) {
                    if (bool.booleanValue()) {
                        RobotFirmwareUpdateActivity.Dh(RobotFirmwareUpdateActivity.this).K1();
                    } else {
                        RobotFirmwareUpdateActivity.this.Wh(4);
                    }
                }
            }
        };
        liveDataR1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.n0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotFirmwareUpdateActivity.ji(lVar4, obj);
            }
        });
        LiveData<FirmwareDownloadState> liveDataP1 = gh().P1();
        final yf0.l<FirmwareDownloadState, pf0.j> lVar5 = new yf0.l<FirmwareDownloadState, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity.subscribeToViewModel.5
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FirmwareDownloadState firmwareDownloadState) {
                invoke2(firmwareDownloadState);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FirmwareDownloadState firmwareDownloadState) {
                RobotFirmwareUpdateActivity.this.li(firmwareDownloadState);
            }
        };
        liveDataP1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.o0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotFirmwareUpdateActivity.ki(lVar5, obj);
            }
        });
        LiveData<Integer> liveDataO1 = gh().O1();
        final yf0.l<Integer, pf0.j> lVar6 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity.subscribeToViewModel.6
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
                if (num != null) {
                    RobotFirmwareUpdateActivity.this.Wh(num.intValue());
                }
            }
        };
        liveDataO1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.p0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotFirmwareUpdateActivity.di(lVar6, obj);
            }
        });
        LiveData<Boolean> liveDataI1 = gh().I1();
        final yf0.l<Boolean, pf0.j> lVar7 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity.subscribeToViewModel.7
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool != null) {
                    RobotFirmwareUpdateActivity.Bh(RobotFirmwareUpdateActivity.this).f29167c.f27217c.f36830b.setText(bool.booleanValue() ? R.string.common_on : R.string.common_off);
                }
            }
        };
        liveDataI1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.q0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotFirmwareUpdateActivity.ei(lVar7, obj);
            }
        });
        LiveData<p20.a<Boolean>> liveDataT1 = gh().T1();
        final yf0.l<p20.a<Boolean>, pf0.j> lVar8 = new yf0.l<p20.a<Boolean>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity.subscribeToViewModel.8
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
                RobotFirmwareUpdateActivity.this.Mh(aVar);
            }
        };
        liveDataT1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotFirmwareUpdateActivity.fi(lVar8, obj);
            }
        });
        LiveData<zy.n<RealTimeBatteryInfoResult>> liveDataQ1 = gh().Q1();
        final yf0.l<zy.n<RealTimeBatteryInfoResult>, pf0.j> lVar9 = new yf0.l<zy.n<RealTimeBatteryInfoResult>, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotFirmwareUpdateActivity.subscribeToViewModel.9
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<RealTimeBatteryInfoResult> nVar) {
                invoke2(nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(zy.n<RealTimeBatteryInfoResult> nVar) {
                RobotFirmwareUpdateActivity.this.Nh(nVar);
            }
        };
        liveDataQ1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotFirmwareUpdateActivity.gi(lVar9, obj);
            }
        });
    }
}
