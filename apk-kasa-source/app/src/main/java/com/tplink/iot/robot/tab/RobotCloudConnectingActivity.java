package com.tplink.iot.robot.tab;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.databinding.ActivityCloudConnectingBinding;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.CloudConnectStatus;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotCloudConnectingActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00172\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\u0006H\u0014J\b\u0010\u000e\u001a\u00020\u0006H\u0014J\b\u0010\u000f\u001a\u00020\tH\u0016J\b\u0010\u0010\u001a\u00020\u0006H\u0014R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotCloudConnectingActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/libbaseui/databinding/ActivityCloudConnectingBinding;", "Lcom/tplink/iot/robot/tab/RobotCloudConnectViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/common/result/CloudConnectStatus;", "status", "Lpf0/j;", "rh", "nh", "", "errorCode", "mh", "oh", "initView", "subscribeToViewModel", "getLayoutId", "onDestroy", "Landroid/animation/ValueAnimator;", "e", "Landroid/animation/ValueAnimator;", "lineAnim", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCloudConnectingActivity extends RobotBaseSettingsActivity<ActivityCloudConnectingBinding, RobotCloudConnectViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ValueAnimator lineAnim;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f48672f = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.tab.RobotCloudConnectingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotCloudConnectingActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotCloudConnectingActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotCloudConnectingActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotCloudConnectingActivity() {
        super(RobotCloudConnectViewModel.class);
    }

    private final void mh(int i11) {
        RobotCloudConnectFailActivity.INSTANCE.a(this, getDeviceIdMD5());
        finish();
    }

    private final void nh() {
        gotoActivityByDeviceIdMD5(RobotCloudConnectSuccessActivity.class, getDeviceIdMD5());
        finish();
    }

    private final void oh() {
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(500L);
        kotlin.jvm.internal.j.g(duration, "ofFloat(0.0f, 1.0f).setDuration(500)");
        this.lineAnim = duration;
        ValueAnimator valueAnimator = null;
        if (duration == null) {
            kotlin.jvm.internal.j.y("lineAnim");
            duration = null;
        }
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tplink.iot.robot.tab.v
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                RobotCloudConnectingActivity.ph(this.f48880a, valueAnimator2);
            }
        });
        ValueAnimator valueAnimator2 = this.lineAnim;
        if (valueAnimator2 == null) {
            kotlin.jvm.internal.j.y("lineAnim");
            valueAnimator2 = null;
        }
        valueAnimator2.setRepeatCount(-1);
        ValueAnimator valueAnimator3 = this.lineAnim;
        if (valueAnimator3 == null) {
            kotlin.jvm.internal.j.y("lineAnim");
            valueAnimator3 = null;
        }
        valueAnimator3.setRepeatMode(2);
        ValueAnimator valueAnimator4 = this.lineAnim;
        if (valueAnimator4 == null) {
            kotlin.jvm.internal.j.y("lineAnim");
        } else {
            valueAnimator = valueAnimator4;
        }
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(RobotCloudConnectingActivity this$0, ValueAnimator animation) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        kotlin.jvm.internal.j.f(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.eh().f65281b.setAlpha(((Float) animatedValue).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qh(RobotCloudConnectingActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rh(CloudConnectStatus cloudConnectStatus) {
        if (cloudConnectStatus == null) {
            mh(0);
        } else {
            if (cloudConnectStatus.getErrorCode() == 2) {
                return;
            }
            if (cloudConnectStatus.getErrorCode() == 0) {
                nh();
            } else {
                mh(cloudConnectStatus.getErrorCode());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_cloud_connecting;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        if (com.tplink.libbaseui.base.core.k.a() == 0) {
            return;
        }
        eh().f65280a.h();
        eh().f65284e.setImageResource(com.tplink.iot.Utils.iot.q.i(TPIoTClientManager.I1(getDeviceIdMD5()).getIoTDevice()));
        eh().f65282c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.tab.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotCloudConnectingActivity.qh(this.f48877a, view);
            }
        });
        oh();
        gh().G();
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ValueAnimator valueAnimator = this.lineAnim;
        ValueAnimator valueAnimator2 = null;
        if (valueAnimator == null) {
            kotlin.jvm.internal.j.y("lineAnim");
            valueAnimator = null;
        }
        valueAnimator.cancel();
        ValueAnimator valueAnimator3 = this.lineAnim;
        if (valueAnimator3 == null) {
            kotlin.jvm.internal.j.y("lineAnim");
        } else {
            valueAnimator2 = valueAnimator3;
        }
        valueAnimator2.removeAllUpdateListeners();
        eh().f65280a.h();
        gh().V();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        LiveData<CloudConnectStatus> liveDataK = gh().K();
        final yf0.l<CloudConnectStatus, pf0.j> lVar = new yf0.l<CloudConnectStatus, pf0.j>() { // from class: com.tplink.iot.robot.tab.RobotCloudConnectingActivity.subscribeToViewModel.1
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
                RobotCloudConnectingActivity.this.rh(cloudConnectStatus);
            }
        };
        liveDataK.observe(this, new Observer() { // from class: com.tplink.iot.robot.tab.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotCloudConnectingActivity.subscribeToViewModel$lambda$1(lVar, obj);
            }
        });
    }
}
