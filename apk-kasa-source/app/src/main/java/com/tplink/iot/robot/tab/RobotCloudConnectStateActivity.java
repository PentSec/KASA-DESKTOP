package com.tplink.iot.robot.tab;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.tab.RobotCloudConnectStateActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.databinding.ActivityCloudConnectGetStateBinding;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStateResult;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RobotCloudConnectStateActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\u000b\u001a\u00020\u0007H\u0002J\b\u0010\f\u001a\u00020\u0007H\u0014J\b\u0010\r\u001a\u00020\u0007H\u0014J\b\u0010\u000e\u001a\u00020\u0007H\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0016¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotCloudConnectStateActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/libbaseui/databinding/ActivityCloudConnectGetStateBinding;", "Lcom/tplink/iot/robot/tab/RobotCloudConnectViewModel;", "Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStateResult;", "dataWrapper", "Lpf0/j;", "oh", "stateResult", "nh", "lh", "initView", "loadData", "subscribeToViewModel", "", "getLayoutId", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCloudConnectStateActivity extends RobotBaseSettingsActivity<ActivityCloudConnectGetStateBinding, RobotCloudConnectViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f48653e = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.tab.RobotCloudConnectStateActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotCloudConnectStateActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotCloudConnectStateActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotCloudConnectStateActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.robot.tab.RobotCloudConnectStateActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: RobotCloudConnectStateActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lzy/n;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStateResult;", "kotlin.jvm.PlatformType", "dataWrapper", "Lpf0/j;", "invoke", "(Lzy/n;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    static final class AnonymousClass1 extends Lambda implements yf0.l<zy.n<CloudConnectStateResult>, pf0.j> {
        AnonymousClass1() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(yf0.l tmp0, Object obj) {
            kotlin.jvm.internal.j.h(tmp0, "$tmp0");
            tmp0.invoke(obj);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<CloudConnectStateResult> nVar) {
            invoke2(nVar);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final zy.n<CloudConnectStateResult> nVar) {
            ze0.q<Long> qVarO0 = ze0.q.f1(2L, TimeUnit.SECONDS).o0(bf0.a.a());
            final RobotCloudConnectStateActivity robotCloudConnectStateActivity = RobotCloudConnectStateActivity.this;
            final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotCloudConnectStateActivity.subscribeToViewModel.1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                    invoke2(l11);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Long l11) {
                    robotCloudConnectStateActivity.oh(nVar);
                }
            };
            qVarO0.G(new df0.g() { // from class: com.tplink.iot.robot.tab.g
                @Override // df0.g
                public final void accept(Object obj) {
                    RobotCloudConnectStateActivity.AnonymousClass1.b(lVar, obj);
                }
            }).L0();
        }
    }

    public RobotCloudConnectStateActivity() {
        super(RobotCloudConnectViewModel.class);
    }

    private final void lh() {
        com.tplink.libbaseui.base.utils.f0.B(this, R.string.common_operation_failed, new f0.g() { // from class: com.tplink.iot.robot.tab.f
            @Override // com.tplink.libbaseui.base.utils.f0.g
            public final void onDismiss() {
                RobotCloudConnectStateActivity.mh(this.f48823a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mh(RobotCloudConnectStateActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    private final void nh(CloudConnectStateResult cloudConnectStateResult) {
        if (cloudConnectStateResult == null) {
            lh();
            return;
        }
        int status = cloudConnectStateResult.getStatus();
        if (status == 0) {
            gotoActivityByDeviceIdMD5(RobotCloudConnectSuccessActivity.class, getDeviceIdMD5());
            finish();
        } else if (status != 2) {
            RobotCloudConnectFailActivity.INSTANCE.a(this, getDeviceIdMD5());
            finish();
        } else {
            RobotCloudConnectingActivity.INSTANCE.a(this, getDeviceIdMD5());
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oh(zy.n<CloudConnectStateResult> nVar) {
        com.tplink.libbaseui.base.utils.f0.j();
        if (nVar == null || nVar.b() != 0) {
            lh();
        } else {
            nh(nVar.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_cloud_connect_get_state;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        com.tplink.libbaseui.base.utils.f0.w(this);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void loadData() {
        gh().D();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        LiveData<zy.n<CloudConnectStateResult>> liveDataC = gh().C();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        liveDataC.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotCloudConnectStateActivity.ph(anonymousClass1, obj);
            }
        });
    }
}
