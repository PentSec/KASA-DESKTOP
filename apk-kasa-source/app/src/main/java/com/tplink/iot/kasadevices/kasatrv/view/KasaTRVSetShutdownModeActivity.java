package com.tplink.iot.kasadevices.kasatrv.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityKasaTrvSetShutdownModeBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.trv.ItemSettingLayout2;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.EnumShutdownMode;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import com.tplinkra.iot.events.EventConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVSetShutdownModeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u0000 D2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001fB\u0007¢\u0006\u0004\bB\u0010CJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J)\u0010\u000f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\b\u0010\u0017\u001a\u00020\u0006H\u0016J\"\u0010\u001c\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0016J\b\u0010\u001d\u001a\u00020\u0006H\u0014R\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R\"\u0010>\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010-\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSetShutdownModeActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvSetShutdownModeBinding;", "Lcom/tplink/libtpcontrols/materialnormalcompat/radio/TPRadioButton$a;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ShutdownInfoBean;", "info", "Lpf0/j;", "Ah", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "rh", "qh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EnumShutdownMode;", RtspHeaders.Values.MODE, "antiBlockEnable", "sh", "(ZLcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EnumShutdownMode;Ljava/lang/Boolean;)V", "", "getLayoutId", "initData", "setupDataBinding", "initView", "loadData", "subscribeToViewModel", "Landroid/widget/CompoundButton;", "button", "isChecked", "fromUser", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "onDestroy", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "a", "Lpf0/f;", "oh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "b", "getMGroupSettingViewModel", "()Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "mGroupSettingViewModel", "c", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ShutdownInfoBean;", "mShutdownModeInfo", "d", "Z", "mFromDetailPage", "e", "lastEnableState", "", "f", "Ljava/lang/String;", "lastMode", "g", "Ljava/lang/Boolean;", "lastAntiBlockEnable", "i", "Ljava/lang/Integer;", "antiBlockDay", "k", "antiBlockTime", "o", "isSupportV2", "()Z", "setSupportV2", "(Z)V", "<init>", "()V", "q", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVSetShutdownModeActivity extends IoTMVVMBaseActivity<ActivityKasaTrvSetShutdownModeBinding> implements TPRadioButton.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ShutdownInfoBean mShutdownModeInfo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mFromDetailPage;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean lastEnableState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Boolean lastAntiBlockEnable;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Integer antiBlockDay;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Integer antiBlockTime;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportV2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f43425p = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetShutdownModeActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            KasaTRVSetShutdownModeActivity kasaTRVSetShutdownModeActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVSetShutdownModeActivity, new IoTViewModelFactory(kasaTRVSetShutdownModeActivity, kasaTRVSetShutdownModeActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mGroupSettingViewModel = kotlin.b.b(new yf0.a<GroupSettingViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetShutdownModeActivity$mGroupSettingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GroupSettingViewModel invoke() {
            return (GroupSettingViewModel) new ViewModelProvider(this.this$0).get(GroupSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String lastMode = EnumShutdownMode.FULL_CLOSED.getValue();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetShutdownModeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVSetShutdownModeActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVSetShutdownModeActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIDMD5", "", "fromDetailPage", "Lpf0/j;", "a", "", "DAY", "I", "EXTRA_FROM_DETAIL", "Ljava/lang/String;", "TIME_MIN", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIDMD5, boolean z11) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIDMD5, "deviceIDMD5");
            Intent intent = new Intent(context, (Class<?>) KasaTRVSetShutdownModeActivity.class);
            intent.putExtra("device_id_md5", deviceIDMD5);
            intent.putExtra("FromDetailPageExtra", z11);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    @SuppressLint({"SetTextI18n"})
    private final void Ah(ShutdownInfoBean shutdownInfoBean) {
        getMBinding().f27836o.setChecked(shutdownInfoBean.getEnable());
        LinearLayout linearLayout = getMBinding().f27829c;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.llSleepModeOn");
        linearLayout.setVisibility(shutdownInfoBean.getEnable() ? 0 : 8);
        String mode = shutdownInfoBean.getMode();
        if (kotlin.jvm.internal.j.c(mode, EnumShutdownMode.FULL_CLOSED.getValue())) {
            getMBinding().f27832f.check(R.id.rb_full_closed);
        } else if (kotlin.jvm.internal.j.c(mode, EnumShutdownMode.FULL_OPEN.getValue())) {
            getMBinding().f27832f.check(R.id.rb_full_open);
        }
        TPSwitchCompat tPSwitchCompat = getMBinding().f27835k;
        Boolean anti_clogging_enable = shutdownInfoBean.getAnti_clogging_enable();
        tPSwitchCompat.setChecked(anti_clogging_enable != null ? anti_clogging_enable.booleanValue() : false);
        ItemSettingLayout2 itemSettingLayout2 = getMBinding().f27827a;
        kotlin.jvm.internal.j.g(itemSettingLayout2, "mBinding.itemAntiBlockingSchedule");
        Boolean anti_clogging_enable2 = shutdownInfoBean.getAnti_clogging_enable();
        itemSettingLayout2.setVisibility(anti_clogging_enable2 != null ? anti_clogging_enable2.booleanValue() : false ? 0 : 8);
        Integer anti_clogging_day = shutdownInfoBean.getAnti_clogging_day();
        String strP = com.tplink.iot.Utils.iot.q.p(this, (anti_clogging_day != null ? anti_clogging_day.intValue() : 1) + 1);
        Integer anti_clogging_min = shutdownInfoBean.getAnti_clogging_min();
        String strA = com.tplink.libbaseui.base.utils.y.a(this, anti_clogging_min != null ? anti_clogging_min.intValue() : 660);
        getMBinding().f27827a.getRightAnnotationTv().setText(strP + ' ' + strA);
    }

    public static final /* synthetic */ ActivityKasaTrvSetShutdownModeBinding mh(KasaTRVSetShutdownModeActivity kasaTRVSetShutdownModeActivity) {
        return kasaTRVSetShutdownModeActivity.getMBinding();
    }

    private final TRVSettingsViewModel oh() {
        return (TRVSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void qh(boolean z11) {
        EnumShutdownMode enumMode;
        ItemSettingLayout2 itemSettingLayout2 = getMBinding().f27827a;
        kotlin.jvm.internal.j.g(itemSettingLayout2, "mBinding.itemAntiBlockingSchedule");
        itemSettingLayout2.setVisibility(z11 ? 0 : 8);
        ShutdownInfoBean shutdownInfoBean = this.mShutdownModeInfo;
        if (shutdownInfoBean == null || (enumMode = shutdownInfoBean.getEnumMode()) == null) {
            enumMode = EnumShutdownMode.FULL_CLOSED;
        }
        if (z11) {
            sh(true, enumMode, Boolean.TRUE);
        } else {
            sh(true, enumMode, Boolean.FALSE);
        }
    }

    private final void rh(boolean z11) {
        EnumShutdownMode enumMode;
        LinearLayout linearLayout = getMBinding().f27829c;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.llSleepModeOn");
        linearLayout.setVisibility(z11 ? 0 : 8);
        ShutdownInfoBean shutdownInfoBean = this.mShutdownModeInfo;
        if (shutdownInfoBean == null || (enumMode = shutdownInfoBean.getEnumMode()) == null) {
            enumMode = EnumShutdownMode.FULL_CLOSED;
        }
        ShutdownInfoBean shutdownInfoBean2 = this.mShutdownModeInfo;
        Boolean anti_clogging_enable = shutdownInfoBean2 != null ? shutdownInfoBean2.getAnti_clogging_enable() : null;
        if (z11) {
            sh(true, enumMode, anti_clogging_enable);
        } else {
            sh(false, enumMode, anti_clogging_enable);
        }
    }

    private final void sh(boolean enabled, EnumShutdownMode mode, Boolean antiBlockEnable) {
        int anti_clogging_day;
        int anti_clogging_min;
        this.lastEnableState = enabled;
        this.lastMode = mode.getValue();
        if (this.isSupportV2) {
            if (antiBlockEnable == null) {
                antiBlockEnable = Boolean.FALSE;
            }
            this.lastAntiBlockEnable = antiBlockEnable;
            ShutdownInfoBean shutdownInfoBean = this.mShutdownModeInfo;
            if (shutdownInfoBean == null || (anti_clogging_day = shutdownInfoBean.getAnti_clogging_day()) == null) {
                anti_clogging_day = 1;
            }
            this.antiBlockDay = anti_clogging_day;
            ShutdownInfoBean shutdownInfoBean2 = this.mShutdownModeInfo;
            if (shutdownInfoBean2 == null || (anti_clogging_min = shutdownInfoBean2.getAnti_clogging_min()) == null) {
                anti_clogging_min = 660;
            }
            this.antiBlockTime = anti_clogging_min;
        } else {
            this.lastAntiBlockEnable = null;
            this.antiBlockDay = null;
            this.antiBlockTime = null;
        }
        ze0.a aVarU = oh().K2(new ShutdownInfoBean(enabled, mode.getValue(), this.lastAntiBlockEnable, this.antiBlockDay, this.antiBlockTime)).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetShutdownModeActivity$saveShutdownModeInfo$1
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
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.m6
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSetShutdownModeActivity.th(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.n6
            @Override // df0.a
            public final void run() {
                KasaTRVSetShutdownModeActivity.uh(this.f43966a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetShutdownModeActivity$saveShutdownModeInfo$3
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
                com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.o6
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVSetShutdownModeActivity.vh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(KasaTRVSetShutdownModeActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.o(this$0, null, 1, null);
        es.c.f75379a.a(this$0.getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(KasaTRVSetShutdownModeActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            TPSwitchCompat tPSwitchCompat = this$0.getMBinding().f27836o;
            kotlin.jvm.internal.j.g(tPSwitchCompat, "mBinding.switchButton");
            com.tplink.iot.Utils.extension.z.f(tPSwitchCompat, 0L, 1, null);
            this$0.rh(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(KasaTRVSetShutdownModeActivity this$0, CompoundButton compoundButton, boolean z11, boolean z12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z12) {
            TPSwitchCompat tPSwitchCompat = this$0.getMBinding().f27835k;
            kotlin.jvm.internal.j.g(tPSwitchCompat, "mBinding.switchAntiBlocking");
            com.tplink.iot.Utils.extension.z.f(tPSwitchCompat, 0L, 1, null);
            this$0.qh(z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(KasaTRVSetShutdownModeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaTRVSelectAntiBlockScheduleActivity.INSTANCE.a(this$0, this$0.getMDeviceIdMD5(), this$0.mFromDetailPage, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(KasaTRVSetShutdownModeActivity this$0, ShutdownInfoBean shutdownInfoBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mShutdownModeInfo = shutdownInfoBean;
        if (shutdownInfoBean != null) {
            this$0.Ah(shutdownInfoBean);
        }
    }

    @Override // com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton.a
    public void A(CompoundButton compoundButton, boolean z11, boolean z12) {
        ShutdownInfoBean shutdownInfoBean = this.mShutdownModeInfo;
        Boolean anti_clogging_enable = shutdownInfoBean != null ? shutdownInfoBean.getAnti_clogging_enable() : null;
        boolean z13 = false;
        if ((compoundButton != null && compoundButton.getId() == R.id.rb_full_closed) && z11 && z12) {
            sh(true, EnumShutdownMode.FULL_CLOSED, anti_clogging_enable);
            return;
        }
        if (compoundButton != null && compoundButton.getId() == R.id.rb_full_open) {
            z13 = true;
        }
        if (z13 && z11 && z12) {
            sh(true, EnumShutdownMode.FULL_OPEN, anti_clogging_enable);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43425p.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43425p;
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
        return R.layout.activity_kasa_trv_set_shutdown_mode;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        this.mFromDetailPage = intent != null ? intent.getBooleanExtra("FromDetailPageExtra", false) : false;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_shutdown_summer_mode_title);
        LiveData<BaseALIoTDevice> liveDataJ = oh().J();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSetShutdownModeActivity.initView.1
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
                if (es.g.c(baseALIoTDevice)) {
                    KasaTRVSetShutdownModeActivity.mh(KasaTRVSetShutdownModeActivity.this).f27840s.setText(KasaTRVSetShutdownModeActivity.this.getString(R.string.ke110_shutdown_mode_hint));
                    KasaTRVSetShutdownModeActivity.mh(KasaTRVSetShutdownModeActivity.this).f27838q.setText(KasaTRVSetShutdownModeActivity.this.getString(R.string.ke110_shutdown_mode_thimble_close_hint));
                    KasaTRVSetShutdownModeActivity.mh(KasaTRVSetShutdownModeActivity.this).f27839r.setText(KasaTRVSetShutdownModeActivity.this.getString(R.string.ke110_shutdown_mode_thimble_open_hint));
                    KasaTRVSetShutdownModeActivity.mh(KasaTRVSetShutdownModeActivity.this).f27837p.setText(KasaTRVSetShutdownModeActivity.this.getString(R.string.ke110_shutdown_mode_anti_blocking));
                }
            }
        };
        liveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.k6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSetShutdownModeActivity.ph(lVar, obj);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        oh().m0();
        this.isSupportV2 = oh().getIsSupportShutdownModeV2().get();
        if (this.mFromDetailPage || oh().S1().getValue() == null) {
            oh().R1();
        }
        LinearLayout linearLayout = getMBinding().f27828b;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.llAntiBlocking");
        linearLayout.setVisibility(this.isSupportV2 ? 0 : 8);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        f00.g.t(getMDeviceIdMD5(), new ShutdownInfoBean(this.lastEnableState, this.lastMode, this.lastAntiBlockEnable, this.antiBlockDay, this.antiBlockTime));
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        getMBinding().f27836o.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.h6
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                KasaTRVSetShutdownModeActivity.wh(this.f43897a, compoundButton, z11, z12);
            }
        });
        getMBinding().f27830d.setOnCheckedChangeListener(this);
        getMBinding().f27831e.setOnCheckedChangeListener(this);
        getMBinding().f27835k.setOnSwitchCheckedChangeListener(new TPSwitchCompat.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.i6
            @Override // com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat.a
            public final void A(CompoundButton compoundButton, boolean z11, boolean z12) {
                KasaTRVSetShutdownModeActivity.xh(this.f43910a, compoundButton, z11, z12);
            }
        });
        getMBinding().f27827a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.j6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVSetShutdownModeActivity.yh(this.f43923a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        oh().S1().observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.l6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVSetShutdownModeActivity.zh(this.f43944a, (ShutdownInfoBean) obj);
            }
        });
    }
}
