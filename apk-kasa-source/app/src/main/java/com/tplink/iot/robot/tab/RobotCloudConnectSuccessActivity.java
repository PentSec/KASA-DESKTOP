package com.tplink.iot.robot.tab;

import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.databinding.ActivityCloudConnectSuccessBinding;
import com.tplink.libiotcloud.bean.ThingDevice;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotCloudConnectSuccessActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u001e\u0010\n\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0014J\b\u0010\r\u001a\u00020\u0004H\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotCloudConnectSuccessActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/libbaseui/databinding/ActivityCloudConnectSuccessBinding;", "Lcom/tplink/iot/robot/tab/RobotCloudConnectViewModel;", "Lpf0/j;", "sh", "Lzy/n;", "", "Lcom/tplink/libiotcloud/bean/ThingDevice;", "dataWrapper", "ph", "oh", "initView", "subscribeToViewModel", "", "getLayoutId", "onBackPressed", "<init>", "()V", "f", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCloudConnectSuccessActivity extends RobotBaseSettingsActivity<ActivityCloudConnectSuccessBinding, RobotCloudConnectViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f48655e = new LinkedHashMap();

    public RobotCloudConnectSuccessActivity() {
        super(RobotCloudConnectViewModel.class);
    }

    private final void oh() {
        setResult(-1);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ph(zy.n<List<ThingDevice>> nVar) {
        List<ThingDevice> listA;
        if (nVar != null) {
            com.tplink.libbaseui.base.utils.f0.j();
            if (nVar.b() != 0 || (listA = nVar.a()) == null || listA.isEmpty()) {
                return;
            }
            Iterator<ThingDevice> it = listA.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.j.c(ac0.a.h(it.next().getThingName()), getDeviceIdMD5())) {
                    gh().O();
                    qb0.a.f("CloudConnectSuccess", "Find IoT Thing");
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(RobotCloudConnectSuccessActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.oh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(RobotCloudConnectSuccessActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.oh();
    }

    private final void sh() {
        com.tplink.libbaseui.base.utils.f0.y(this, getString(R.string.firmware_checking));
        ze0.q<Long> qVarF1 = ze0.q.f1(2L, TimeUnit.SECONDS);
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotCloudConnectSuccessActivity$refreshIoTCloudThingList$1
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
                this.this$0.gh().P();
            }
        };
        qVarF1.G(new df0.g() { // from class: com.tplink.iot.robot.tab.k
            @Override // df0.g
            public final void accept(Object obj) {
                RobotCloudConnectSuccessActivity.th(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_cloud_connect_success;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        ActivityCloudConnectSuccessBinding activityCloudConnectSuccessBindingEh = eh();
        activityCloudConnectSuccessBindingEh.f65272a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.tab.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotCloudConnectSuccessActivity.qh(this.f48831a, view);
            }
        });
        activityCloudConnectSuccessBindingEh.f65273b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.tab.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotCloudConnectSuccessActivity.rh(this.f48835a, view);
            }
        });
        sh();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        oh();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        LiveData<zy.n<List<ThingDevice>>> liveDataL = gh().L();
        final yf0.l<zy.n<List<? extends ThingDevice>>, pf0.j> lVar = new yf0.l<zy.n<List<? extends ThingDevice>>, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotCloudConnectSuccessActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(zy.n<List<? extends ThingDevice>> nVar) {
                invoke2((zy.n<List<ThingDevice>>) nVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(zy.n<List<ThingDevice>> nVar) {
                RobotCloudConnectSuccessActivity.this.ph(nVar);
            }
        };
        liveDataL.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotCloudConnectSuccessActivity.uh(lVar, obj);
            }
        });
    }
}
