package com.tplink.iot.view.group.trv;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.databinding.ActivityGroupKasaTrvSetShutDownModeBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAntiBlockScheduleActivity;
import com.tplink.iot.view.firmware.FirmwareSlideActivity;
import com.tplink.iot.view.group.trv.GroupKasaTRVSetShutdownModeActivity;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.group.GroupSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.EnumShutdownMode;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.ShutdownInfoBean;
import com.tplinkra.iot.events.EventConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: GroupKasaTRVSetShutdownModeActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\u0018\u0000 F2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001%B\u0007¢\u0006\u0004\bD\u0010EJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0003J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J)\u0010\u000e\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0013\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0016\u0010\u0017\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0016\u0010\u0018\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u0006H\u0016J\b\u0010\u001c\u001a\u00020\u0006H\u0016J\b\u0010\u001d\u001a\u00020\u0006H\u0016J\b\u0010\u001e\u001a\u00020\u0006H\u0016J\b\u0010\u001f\u001a\u00020\u0006H\u0016J\u001a\u0010#\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u0019H\u0016R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010.R\u0018\u00107\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00109R(\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006G"}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupKasaTRVSetShutdownModeActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityGroupKasaTrvSetShutDownModeBinding;", "Landroid/widget/RadioGroup$OnCheckedChangeListener;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ShutdownInfoBean;", "info", "Lpf0/j;", "Dh", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "vh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EnumShutdownMode;", RtspHeaders.Values.MODE, "antiBlockEnable", "wh", "(ZLcom/tplink/libtpnetwork/IoTNetwork/bean/trv/EnumShutdownMode;Ljava/lang/Boolean;)V", "", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "deviceList", "Ah", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "zh", "th", "sh", "", "getLayoutId", "initData", "setupDataBinding", "loadData", "subscribeToViewModel", "initView", "Landroid/widget/RadioGroup;", MigrationParams.Trait.GROUP, "checkedId", "onCheckedChanged", "Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "a", "Lpf0/f;", "rh", "()Lcom/tplink/iot/viewmodel/group/GroupSettingViewModel;", "mGroupSettingViewModel", "b", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/ShutdownInfoBean;", "mShutdownModeInfo", "c", "Ljava/lang/String;", "mGroupId", "d", "Z", "lastEnableState", "e", "lastMode", "f", "Ljava/lang/Boolean;", "lastAntiBlockEnable", "g", "Ljava/lang/Integer;", "antiBlockDay", "i", "antiBlockTime", "k", "Ljava/util/List;", "getTrvDeviceList", "()Ljava/util/List;", "setTrvDeviceList", "(Ljava/util/List;)V", "trvDeviceList", "<init>", "()V", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GroupKasaTRVSetShutdownModeActivity extends IoTMVVMBaseActivity<ActivityGroupKasaTrvSetShutDownModeBinding> implements RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ShutdownInfoBean mShutdownModeInfo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean lastEnableState;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Boolean lastAntiBlockEnable;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Integer antiBlockDay;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Integer antiBlockTime;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f50515o = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mGroupSettingViewModel = kotlin.b.b(new yf0.a<GroupSettingViewModel>() { // from class: com.tplink.iot.view.group.trv.GroupKasaTRVSetShutdownModeActivity$mGroupSettingViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final GroupSettingViewModel invoke() {
            return (GroupSettingViewModel) new ViewModelProvider(this.this$0).get(GroupSettingViewModel.class);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mGroupId = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String lastMode = EnumShutdownMode.FULL_CLOSED.getValue();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private List<? extends BaseALIoTDevice> trvDeviceList = new ArrayList();

    /* JADX INFO: renamed from: com.tplink.iot.view.group.trv.GroupKasaTRVSetShutdownModeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: GroupKasaTRVSetShutdownModeActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/group/trv/GroupKasaTRVSetShutdownModeActivity$a;", "", "Landroid/content/Context;", "context", "", "groupId", "Lpf0/j;", "a", "", "DAY", "I", "TIME_MIN", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String groupId) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(groupId, "groupId");
            Intent intent = new Intent(context, (Class<?>) GroupKasaTRVSetShutdownModeActivity.class);
            intent.putExtra("GROUP_ID", groupId);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.view.group.trv.GroupKasaTRVSetShutdownModeActivity$subscribeToViewModel$2, reason: invalid class name */
    /* JADX INFO: compiled from: GroupKasaTRVSetShutdownModeActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052*\u0010\u0004\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00030\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "", "kotlin.jvm.PlatformType", "", "syncFailedDeviceIds", "Lpf0/j;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass2 extends Lambda implements yf0.l<List<String>, pf0.j> {
        AnonymousClass2() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(GroupKasaTRVSetShutdownModeActivity this$0, List list, DialogInterface dialogInterface, int i11) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            f0.w(this$0);
            this$0.rh().i0(list, new ShutdownInfoBean(this$0.lastEnableState, this$0.lastMode, this$0.lastAntiBlockEnable, this$0.antiBlockDay, this$0.antiBlockTime));
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(List<String> list) {
            invoke2(list);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final List<String> list) {
            f0.j();
            if (list.size() == 0) {
                TSnackbar.x(GroupKasaTRVSetShutdownModeActivity.this, R.string.settings_sync_to_group_device_success, PlaybackException.ERROR_CODE_IO_UNSPECIFIED).O();
            } else {
                final GroupKasaTRVSetShutdownModeActivity groupKasaTRVSetShutdownModeActivity = GroupKasaTRVSetShutdownModeActivity.this;
                com.tplink.iot.Utils.iot.t.k(groupKasaTRVSetShutdownModeActivity, list, new DialogInterface.OnClickListener() { // from class: com.tplink.iot.view.group.trv.o
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        GroupKasaTRVSetShutdownModeActivity.AnonymousClass2.b(groupKasaTRVSetShutdownModeActivity, list, dialogInterface, i11);
                    }
                });
            }
        }
    }

    private final void Ah(List<? extends BaseALIoTDevice> list) {
        ArrayList arrayList = new ArrayList();
        for (BaseALIoTDevice baseALIoTDevice : list) {
            if (so.a.a(baseALIoTDevice.getDeviceIdMD5(), EnumIoTComponent.SHUTDOWN_MODE) == 1) {
                arrayList.add(baseALIoTDevice);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add("· " + ((BaseALIoTDevice) it.next()).getDeviceName());
        }
        zh(CollectionsKt___CollectionsKt.U(arrayList2, "\n", null, null, 0, null, null, 62, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    public final void Dh(ShutdownInfoBean shutdownInfoBean) {
        getMBinding().f27029k.setOnCheckedChangeListener(null);
        getMBinding().f27030o.setOnCheckedChangeListener(null);
        boolean enable = shutdownInfoBean.getEnable();
        if (enable) {
            getMBinding().f27030o.check(R.id.enable_rb);
        } else if (!enable) {
            getMBinding().f27030o.check(R.id.disable_rb);
        }
        LinearLayout linearLayout = getMBinding().f27026f;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.llSleepModeOn");
        linearLayout.setVisibility(shutdownInfoBean.getEnable() ? 0 : 8);
        String mode = shutdownInfoBean.getMode();
        if (kotlin.jvm.internal.j.c(mode, EnumShutdownMode.FULL_CLOSED.getValue())) {
            getMBinding().f27029k.check(R.id.rb_full_closed);
        } else if (kotlin.jvm.internal.j.c(mode, EnumShutdownMode.FULL_OPEN.getValue())) {
            getMBinding().f27029k.check(R.id.rb_full_open);
        } else {
            getMBinding().f27029k.clearCheck();
        }
        getMBinding().f27029k.setOnCheckedChangeListener(this);
        getMBinding().f27030o.setOnCheckedChangeListener(this);
        TextView rightAnnotationTv = getMBinding().f27023c.getRightAnnotationTv();
        Boolean anti_clogging_enable = shutdownInfoBean.getAnti_clogging_enable();
        rightAnnotationTv.setText(kotlin.jvm.internal.j.c(anti_clogging_enable, Boolean.TRUE) ? getString(R.string.setting_on) : kotlin.jvm.internal.j.c(anti_clogging_enable, Boolean.FALSE) ? getString(R.string.setting_off) : SSLClient.WHITE_SPACE);
        if (shutdownInfoBean.getAnti_clogging_min() == null || shutdownInfoBean.getAnti_clogging_day() == null) {
            getMBinding().f27024d.getRightAnnotationTv().setText(SSLClient.WHITE_SPACE);
            return;
        }
        Integer anti_clogging_day = shutdownInfoBean.getAnti_clogging_day();
        kotlin.jvm.internal.j.e(anti_clogging_day);
        String strP = com.tplink.iot.Utils.iot.q.p(this, anti_clogging_day.intValue() + 1);
        Integer anti_clogging_min = shutdownInfoBean.getAnti_clogging_min();
        kotlin.jvm.internal.j.e(anti_clogging_min);
        String strA = com.tplink.libbaseui.base.utils.y.a(this, anti_clogging_min.intValue());
        getMBinding().f27024d.getRightAnnotationTv().setText(strP + ' ' + strA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GroupSettingViewModel rh() {
        return (GroupSettingViewModel) this.mGroupSettingViewModel.getValue();
    }

    private final boolean sh(List<? extends BaseALIoTDevice> deviceList) {
        if (deviceList.isEmpty()) {
            return false;
        }
        int iA = so.a.a(deviceList.get(0).getDeviceIdMD5(), EnumIoTComponent.SHUTDOWN_MODE);
        Iterator<? extends BaseALIoTDevice> it = deviceList.iterator();
        while (it.hasNext()) {
            if (so.a.a(it.next().getDeviceIdMD5(), EnumIoTComponent.SHUTDOWN_MODE) != iA) {
                return false;
            }
        }
        return true;
    }

    private final boolean th(List<? extends BaseALIoTDevice> deviceList) {
        Iterator<? extends BaseALIoTDevice> it = deviceList.iterator();
        while (it.hasNext()) {
            if (so.a.a(it.next().getDeviceIdMD5(), EnumIoTComponent.SHUTDOWN_MODE) >= 2) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(GroupKasaTRVSetShutdownModeActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ah(this$0.trvDeviceList);
    }

    private final void vh(boolean z11) {
        EnumShutdownMode enumMode;
        LinearLayout linearLayout = getMBinding().f27026f;
        kotlin.jvm.internal.j.g(linearLayout, "mBinding.llSleepModeOn");
        linearLayout.setVisibility(z11 ? 0 : 8);
        ShutdownInfoBean shutdownInfoBean = this.mShutdownModeInfo;
        if (shutdownInfoBean == null || (enumMode = shutdownInfoBean.getEnumMode()) == null) {
            enumMode = EnumShutdownMode.FULL_CLOSED;
        }
        ShutdownInfoBean shutdownInfoBean2 = this.mShutdownModeInfo;
        Boolean anti_clogging_enable = shutdownInfoBean2 != null ? shutdownInfoBean2.getAnti_clogging_enable() : null;
        if (z11) {
            wh(true, enumMode, anti_clogging_enable);
        } else {
            wh(false, enumMode, anti_clogging_enable);
        }
    }

    private final void wh(boolean enabled, EnumShutdownMode mode, Boolean antiBlockEnable) {
        int anti_clogging_day;
        int anti_clogging_min;
        this.lastEnableState = enabled;
        this.lastMode = mode.getValue();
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
        ShutdownInfoBean shutdownInfoBean3 = new ShutdownInfoBean(enabled, mode.getValue(), this.lastAntiBlockEnable, this.antiBlockDay, this.antiBlockTime);
        com.tplink.iot.Utils.extension.l.x(this, null, 1, null);
        rh().h0(this.mGroupId, shutdownInfoBean3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(GroupKasaTRVSetShutdownModeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        GroupKasaTRVSetAntiBlockActivity.INSTANCE.a(this$0, this$0.mGroupId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(GroupKasaTRVSetShutdownModeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        KasaTRVSelectAntiBlockScheduleActivity.INSTANCE.a(this$0, this$0.getMDeviceIdMD5(), false, this$0.mGroupId);
    }

    private final void zh(final String str) {
        com.tplink.iot.Utils.extension.l.H(this, new yf0.l<com.tplink.iot.Utils.extension.p, pf0.j>() { // from class: com.tplink.iot.view.group.trv.GroupKasaTRVSetShutdownModeActivity$showNeedUpdateDialog$1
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
                String string = this.this$0.getString(R.string.trv_not_support_anti_blocking_dialog_title);
                kotlin.jvm.internal.j.g(string, "getString(R.string.trv_n…ti_blocking_dialog_title)");
                showTPLongMaterialDialogV2.o(string);
                showTPLongMaterialDialogV2.m(str);
                showTPLongMaterialDialogV2.g(R.string.button_skip, showTPLongMaterialDialogV2.getBtnColorBlue(), null);
                int btnColorBlue = showTPLongMaterialDialogV2.getBtnColorBlue();
                final GroupKasaTRVSetShutdownModeActivity groupKasaTRVSetShutdownModeActivity = this.this$0;
                showTPLongMaterialDialogV2.j(R.string.button_update, btnColorBlue, new yf0.a<pf0.j>() { // from class: com.tplink.iot.view.group.trv.GroupKasaTRVSetShutdownModeActivity$showNeedUpdateDialog$1.1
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
                        FirmwareSlideActivity.Bh(groupKasaTRVSetShutdownModeActivity, "sleep mode");
                    }
                });
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f50515o.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f50515o;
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
        return R.layout.activity_group_kasa_trv_set_shut_down_mode;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("GROUP_ID") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mGroupId = stringExtra;
        rh().Y(this.mGroupId);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_shutdown_summer_mode_title);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        List<BaseALIoTDevice> listP = g80.e.p(g80.e.j(this.mGroupId));
        kotlin.jvm.internal.j.g(listP, "getTrvDeviceList(GroupIn…s.getGroupInfo(mGroupId))");
        this.trvDeviceList = listP;
        if (th(listP)) {
            LinearLayout linearLayout = getMBinding().f27025e;
            kotlin.jvm.internal.j.g(linearLayout, "mBinding.llAntiBlocking");
            linearLayout.setVisibility(8);
        }
        TextViewPlus textViewPlus = getMBinding().f27031p;
        kotlin.jvm.internal.j.g(textViewPlus, "mBinding.tvNotSupportAntiBlock");
        textViewPlus.setVisibility(sh(this.trvDeviceList) ^ true ? 0 : 8);
        String str = getString(R.string.trv_not_support_anti_blocking_hint) + ' ' + getString(R.string.button_check_details);
        String string = getString(R.string.button_check_details);
        kotlin.jvm.internal.j.g(string, "getString(R.string.button_check_details)");
        w0.j(getMBinding().f27031p, str, string, getResources().getColor(R.color.common_iot_main_blue), new w0.i() { // from class: com.tplink.iot.view.group.trv.l
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                GroupKasaTRVSetShutdownModeActivity.uh(this.f50563a);
            }
        });
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i11) {
        boolean z11 = false;
        if (radioGroup != null && radioGroup.getId() == R.id.rg_sleep_mode_radio) {
            if (i11 == R.id.disable_rb) {
                vh(false);
            } else if (i11 == R.id.enable_rb) {
                vh(true);
            }
        }
        ShutdownInfoBean shutdownInfoBean = this.mShutdownModeInfo;
        Boolean anti_clogging_enable = shutdownInfoBean != null ? shutdownInfoBean.getAnti_clogging_enable() : null;
        if (radioGroup != null && radioGroup.getId() == R.id.rg_shutdown_mode) {
            z11 = true;
        }
        if (z11) {
            switch (i11) {
                case R.id.rb_full_closed /* 2131367334 */:
                    wh(true, EnumShutdownMode.FULL_CLOSED, anti_clogging_enable);
                    break;
                case R.id.rb_full_open /* 2131367335 */:
                    wh(true, EnumShutdownMode.FULL_OPEN, anti_clogging_enable);
                    break;
            }
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        getMBinding().f27030o.setOnCheckedChangeListener(this);
        getMBinding().f27029k.setOnCheckedChangeListener(this);
        getMBinding().f27023c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.group.trv.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupKasaTRVSetShutdownModeActivity.xh(this.f50561a, view);
            }
        });
        getMBinding().f27024d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.group.trv.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupKasaTRVSetShutdownModeActivity.yh(this.f50562a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        MediatorLiveData<ShutdownInfoBean> mediatorLiveDataM = rh().M();
        final yf0.l<ShutdownInfoBean, pf0.j> lVar = new yf0.l<ShutdownInfoBean, pf0.j>() { // from class: com.tplink.iot.view.group.trv.GroupKasaTRVSetShutdownModeActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ShutdownInfoBean shutdownInfoBean) {
                invoke2(shutdownInfoBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ShutdownInfoBean shutdownInfoBean) {
                GroupKasaTRVSetShutdownModeActivity.this.mShutdownModeInfo = shutdownInfoBean;
                if (shutdownInfoBean != null) {
                    GroupKasaTRVSetShutdownModeActivity.this.Dh(shutdownInfoBean);
                }
            }
        };
        mediatorLiveDataM.observe(this, new Observer() { // from class: com.tplink.iot.view.group.trv.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupKasaTRVSetShutdownModeActivity.Bh(lVar, obj);
            }
        });
        MediatorLiveData<List<String>> mediatorLiveDataN = rh().N();
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        mediatorLiveDataN.observe(this, new Observer() { // from class: com.tplink.iot.view.group.trv.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupKasaTRVSetShutdownModeActivity.Ch(anonymousClass2, obj);
            }
        });
    }
}
