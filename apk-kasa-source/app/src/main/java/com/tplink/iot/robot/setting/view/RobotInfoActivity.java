package com.tplink.iot.robot.setting.view;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.ActivityRobotInfoBinding;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.view.RobotNameActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel;
import com.tplink.iot.view.iotcommon.IoTSettingLocationSelectActivity;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotInfoActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u001aB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0006\u001a\u00020\u0005H\u0014J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0014J\b\u0010\u000b\u001a\u00020\u0005H\u0014J\b\u0010\f\u001a\u00020\u0005H\u0014J\b\u0010\u000e\u001a\u00020\rH\u0016R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotInfoActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotInfoBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotSettingViewModel;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "initView", "Landroid/view/View;", "v", "onClick", "initDataBinding", "subscribeToViewModel", "loadData", "", "getLayoutId", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "e", "Lcom/tplink/libtpnetwork/robotnetwork/bean/RobotBaseDeviceInfo;", "deviceInfo", "", "f", "Z", "isShowRssi", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotInfoActivity extends RobotBaseSettingsActivity<ActivityRobotInfoBinding, RobotSettingViewModel> implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private RobotBaseDeviceInfo deviceInfo;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isShowRssi;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f48058g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotInfoActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotInfoActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotInfoActivity$a;", "", "Landroid/app/Activity;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotInfoActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotInfoActivity() {
        super(RobotSettingViewModel.class);
    }

    public static final /* synthetic */ ActivityRobotInfoBinding lh(RobotInfoActivity robotInfoActivity) {
        return robotInfoActivity.eh();
    }

    public static final /* synthetic */ RobotSettingViewModel nh(RobotInfoActivity robotInfoActivity) {
        return robotInfoActivity.gh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(RobotInfoActivity this$0, TextView this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        this$0.isShowRssi = !this$0.isShowRssi;
        RobotBaseDeviceInfo robotBaseDeviceInfo = this$0.deviceInfo;
        if (robotBaseDeviceInfo != null) {
            kotlin.jvm.internal.j.e(robotBaseDeviceInfo);
            Integer numValueOf = Integer.valueOf(robotBaseDeviceInfo.getSignalLevel());
            RobotBaseDeviceInfo robotBaseDeviceInfo2 = this$0.deviceInfo;
            kotlin.jvm.internal.j.e(robotBaseDeviceInfo2);
            com.tplink.iot.Utils.iot.q.z(this$0, this_run, numValueOf, Integer.valueOf(robotBaseDeviceInfo2.getRssi()), this$0.isShowRssi);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_info;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initDataBinding() {
        super.initDataBinding();
        eh().f(gh());
        eh().e(this);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        final TextView itemRightTextView = eh().f29193i.getItemRightTextView();
        boolean z11 = false;
        itemRightTextView.setVisibility(0);
        itemRightTextView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotInfoActivity.qh(this.f48349a, itemRightTextView, view);
            }
        });
        ItemSettingLayoutNew itemSettingLayoutNew = eh().f29189d;
        if (!gh().getIsOnlyDeviceUser() && gh().getIsSupportIoTCloud()) {
            z11 = true;
        }
        itemSettingLayoutNew.setEnabled(z11);
        itemSettingLayoutNew.setAlpha(itemSettingLayoutNew.isEnabled() ? 1.0f : 0.5f);
        ItemSettingLayoutNew itemSettingLayoutNew2 = eh().f29192g;
        itemSettingLayoutNew2.setEnabled(!gh().getIsOnlyDeviceUser());
        itemSettingLayoutNew2.setAlpha(gh().getIsOnlyDeviceUser() ? 0.5f : 1.0f);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void loadData() {
        gh().getDeviceInfo();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = eh().f29192g.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            RobotNameActivity.Companion aVar = RobotNameActivity.INSTANCE;
            String deviceIdMD5 = getDeviceIdMD5();
            RobotBaseDeviceInfo robotBaseDeviceInfo = this.deviceInfo;
            aVar.a(this, deviceIdMD5, robotBaseDeviceInfo != null ? robotBaseDeviceInfo.getNickname() : null);
            return;
        }
        int id3 = eh().f29189d.getId();
        if (numValueOf == null || numValueOf.intValue() != id3 || gh().getMDeviceID() == null) {
            return;
        }
        IoTSettingLocationSelectActivity.mh(this, gh().getMDeviceID());
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        LiveData<RobotBaseDeviceInfo> liveDataB0 = gh().B0();
        final yf0.l<RobotBaseDeviceInfo, pf0.j> lVar = new yf0.l<RobotBaseDeviceInfo, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotInfoActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                invoke2(robotBaseDeviceInfo);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0014  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo r5) {
                /*
                    r4 = this;
                    if (r5 == 0) goto L14
                    java.lang.String r0 = r5.getNickname()
                    if (r0 == 0) goto L11
                    int r0 = r0.length()
                    if (r0 != 0) goto Lf
                    goto L11
                Lf:
                    r0 = 0
                    goto L12
                L11:
                    r0 = 1
                L12:
                    if (r0 == 0) goto L33
                L14:
                    com.tplink.iot.robot.setting.view.RobotInfoActivity r0 = com.tplink.iot.robot.setting.view.RobotInfoActivity.this
                    com.tplink.iot.databinding.ActivityRobotInfoBinding r0 = com.tplink.iot.robot.setting.view.RobotInfoActivity.lh(r0)
                    com.tplink.iot.widget.ItemSettingLayoutNew r0 = r0.f29192g
                    com.tplink.iot.robot.setting.view.RobotInfoActivity r1 = com.tplink.iot.robot.setting.view.RobotInfoActivity.this
                    com.tplink.iot.robot.setting.viewmodel.RobotSettingViewModel r2 = com.tplink.iot.robot.setting.view.RobotInfoActivity.nh(r1)
                    androidx.lifecycle.LiveData r2 = r2.X()
                    java.lang.Object r2 = r2.getValue()
                    com.tplink.libbasenetwork.base.BaseALIoTDevice r2 = (com.tplink.libbasenetwork.base.BaseALIoTDevice) r2
                    java.lang.String r1 = com.tplink.iot.Utils.iot.q.f(r1, r2)
                    r0.setItemRightAnnotation(r1)
                L33:
                    com.tplink.iot.robot.setting.view.RobotInfoActivity r0 = com.tplink.iot.robot.setting.view.RobotInfoActivity.this
                    com.tplink.iot.robot.setting.view.RobotInfoActivity.ph(r0, r5)
                    com.tplink.iot.robot.setting.view.RobotInfoActivity r0 = com.tplink.iot.robot.setting.view.RobotInfoActivity.this
                    com.tplink.iot.databinding.ActivityRobotInfoBinding r0 = com.tplink.iot.robot.setting.view.RobotInfoActivity.lh(r0)
                    r0.d(r5)
                    com.tplink.iot.robot.setting.view.RobotInfoActivity r5 = com.tplink.iot.robot.setting.view.RobotInfoActivity.this
                    com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo r5 = com.tplink.iot.robot.setting.view.RobotInfoActivity.mh(r5)
                    if (r5 == 0) goto L80
                    com.tplink.iot.robot.setting.view.RobotInfoActivity r5 = com.tplink.iot.robot.setting.view.RobotInfoActivity.this
                    com.tplink.iot.databinding.ActivityRobotInfoBinding r0 = com.tplink.iot.robot.setting.view.RobotInfoActivity.lh(r5)
                    com.tplink.iot.widget.ItemSettingLayoutNew r0 = r0.f29193i
                    android.widget.TextView r0 = r0.getItemRightTextView()
                    com.tplink.iot.robot.setting.view.RobotInfoActivity r1 = com.tplink.iot.robot.setting.view.RobotInfoActivity.this
                    com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo r1 = com.tplink.iot.robot.setting.view.RobotInfoActivity.mh(r1)
                    kotlin.jvm.internal.j.e(r1)
                    int r1 = r1.getSignalLevel()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    com.tplink.iot.robot.setting.view.RobotInfoActivity r2 = com.tplink.iot.robot.setting.view.RobotInfoActivity.this
                    com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo r2 = com.tplink.iot.robot.setting.view.RobotInfoActivity.mh(r2)
                    kotlin.jvm.internal.j.e(r2)
                    int r2 = r2.getRssi()
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    com.tplink.iot.robot.setting.view.RobotInfoActivity r3 = com.tplink.iot.robot.setting.view.RobotInfoActivity.this
                    boolean r3 = com.tplink.iot.robot.setting.view.RobotInfoActivity.oh(r3)
                    com.tplink.iot.Utils.iot.q.z(r5, r0, r1, r2, r3)
                L80:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.setting.view.RobotInfoActivity.AnonymousClass1.invoke2(com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo):void");
            }
        };
        liveDataB0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.s0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotInfoActivity.subscribeToViewModel$lambda$5(lVar, obj);
            }
        });
        LiveData<BaseALIoTDevice> liveDataX = gh().X();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar2 = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotInfoActivity.subscribeToViewModel.2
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
                RobotInfoActivity.nh(RobotInfoActivity.this).F0().set(com.tplink.iot.Utils.iot.q.o(baseALIoTDevice));
            }
        };
        liveDataX.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.t0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotInfoActivity.rh(lVar2, obj);
            }
        });
    }
}
