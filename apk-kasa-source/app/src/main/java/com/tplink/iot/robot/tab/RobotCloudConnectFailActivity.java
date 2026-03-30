package com.tplink.iot.robot.tab;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.databinding.ActivityCloudConnectBinding;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStatus;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotCloudConnectFailActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\u0006H\u0014J\b\u0010\u000e\u001a\u00020\u0006H\u0014J\b\u0010\u000f\u001a\u00020\nH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0014¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotCloudConnectFailActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/libbaseui/databinding/ActivityCloudConnectBinding;", "Lcom/tplink/iot/robot/tab/RobotCloudConnectViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStatus;", "status", "Lpf0/j;", "rh", "oh", "mh", "", "errorCode", "nh", "initView", "subscribeToViewModel", "getLayoutId", "onDestroy", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCloudConnectFailActivity extends RobotBaseSettingsActivity<ActivityCloudConnectBinding, RobotCloudConnectViewModel> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f48651e = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.tab.RobotCloudConnectFailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotCloudConnectFailActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotCloudConnectFailActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotCloudConnectFailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotCloudConnectFailActivity() {
        super(RobotCloudConnectViewModel.class);
    }

    private final void mh() {
        eh().f65257a.setText(getString(R.string.try_again));
        eh().f65257a.h();
    }

    private final void nh(int i11) {
        eh().f65257a.setText(getString(R.string.try_again));
        eh().f65257a.h();
    }

    private final void oh() {
        gotoActivityByDeviceIdMD5(RobotCloudConnectSuccessActivity.class, getDeviceIdMD5());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(RobotCloudConnectFailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(RobotCloudConnectFailActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rh(CloudConnectStatus cloudConnectStatus) {
        if (cloudConnectStatus == null) {
            mh();
            return;
        }
        if (cloudConnectStatus.getErrorCode() == 1 && kotlin.jvm.internal.j.c(CloudConnectStatus.ERROR_MSG_CLOUD_SEND_CONNECT_FAIL, cloudConnectStatus.getErrorMsg())) {
            mh();
        } else {
            if (cloudConnectStatus.getErrorCode() == 2) {
                return;
            }
            if (cloudConnectStatus.getErrorCode() == 0) {
                oh();
            } else {
                nh(cloudConnectStatus.getErrorCode());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_cloud_connect;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        TextView textView = eh().f65261e;
        kotlin.jvm.internal.j.g(textView, "binding.tvErrorCode");
        textView.setVisibility(8);
        eh().f65258b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.tab.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotCloudConnectFailActivity.ph(this.f48759a, view);
            }
        });
        eh().f65257a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.tab.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotCloudConnectFailActivity.qh(this.f48814a, view);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        eh().f65257a.h();
        gh().W();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        LiveData<CloudConnectStatus> liveDataJ = gh().J();
        final yf0.l<CloudConnectStatus, pf0.j> lVar = new yf0.l<CloudConnectStatus, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotCloudConnectFailActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CloudConnectStatus cloudConnectStatus) {
                invoke2(cloudConnectStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CloudConnectStatus cloudConnectStatus) {
                RobotCloudConnectFailActivity.this.rh(cloudConnectStatus);
            }
        };
        liveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotCloudConnectFailActivity.sh(lVar, obj);
            }
        });
    }
}
