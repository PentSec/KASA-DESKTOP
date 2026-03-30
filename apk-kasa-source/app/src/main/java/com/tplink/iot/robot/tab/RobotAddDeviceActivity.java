package com.tplink.iot.robot.tab;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.adapter.quicksetup.DeviceCategoryBean;
import com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter;
import com.tplink.iot.base.BaseKtActivity;
import com.tplink.iot.databinding.ActivityRobotAddDeviceBinding;
import com.tplink.iot.robot.tab.adapter.AddRobotSelectAdapter;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotAddDeviceActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotAddDeviceActivity;", "Lcom/tplink/iot/base/BaseKtActivity;", "Lcom/tplink/iot/databinding/ActivityRobotAddDeviceBinding;", "Lpf0/j;", "gh", "", "Lcom/tplink/iot/adapter/quicksetup/DeviceCategoryBean;", "fh", "", "getLayoutId", "initView", "", "c", "Ljava/lang/String;", "getPathParam", "()Ljava/lang/String;", "setPathParam", "(Ljava/lang/String;)V", "pathParam", "<init>", "()V", "e", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotAddDeviceActivity extends BaseKtActivity<ActivityRobotAddDeviceBinding> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String pathParam;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f48644d = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.tab.RobotAddDeviceActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotAddDeviceActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/robot/tab/RobotAddDeviceActivity$a;", "", "Landroid/content/Context;", "context", "", "pathParam", "Lpf0/j;", "a", "PATH_FEEDBACK_FAQ", "Ljava/lang/String;", "PATH_OB", "PATH_PARAMS", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String pathParam) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(pathParam, "pathParam");
            Intent intent = new Intent(context, (Class<?>) RobotAddDeviceActivity.class);
            intent.putExtra("path_params", pathParam);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    private final List<DeviceCategoryBean> fh() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = com.tplink.iot.view.quicksetup.base.d.h().iterator();
        while (it.hasNext()) {
            arrayList.add(new DeviceCategoryBean(it.next()));
        }
        return arrayList;
    }

    private final void gh() {
        String str = this.pathParam;
        if (kotlin.jvm.internal.j.c(str, "path_ob")) {
            getMBinding().f28948a.setToolBarTitle(getString(R.string.robot_add));
        } else if (kotlin.jvm.internal.j.c(str, "path_feedback_faq")) {
            getMBinding().f28948a.setToolBarTitle(getString(R.string.iot_robot_vacuums));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hh(RobotAddDeviceActivity this$0, DeviceCategoryBean deviceCategoryBean) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (deviceCategoryBean.isCategory()) {
            return;
        }
        String str = this$0.pathParam;
        if (kotlin.jvm.internal.j.c(str, "path_ob")) {
            com.tplink.iot.view.quicksetup.base.d.r(this$0, deviceCategoryBean.getDevice());
        } else if (kotlin.jvm.internal.j.c(str, "path_feedback_faq")) {
            RobotUtils.n(this$0, deviceCategoryBean.getDevice());
        }
    }

    @Override // com.tplink.iot.base.BaseKtActivity
    public int getLayoutId() {
        return R.layout.activity_robot_add_device;
    }

    @Override // com.tplink.iot.base.BaseKtActivity
    public void initView() {
        getWindow().setStatusBarColor(ContextCompat.getColor(this, R.color.robot_common_bg_color));
        this.pathParam = getIntent().getStringExtra("path_params");
        gh();
        getMBinding().f28949b.setLayoutManager(new LinearLayoutManager(this));
        AddRobotSelectAdapter addRobotSelectAdapter = new AddRobotSelectAdapter(this, fh());
        getMBinding().f28949b.setAdapter(addRobotSelectAdapter);
        addRobotSelectAdapter.q(new SelectCategoryNewAdapter.c() { // from class: com.tplink.iot.robot.tab.a
            @Override // com.tplink.iot.adapter.quicksetup.SelectCategoryNewAdapter.c
            public final void a(DeviceCategoryBean deviceCategoryBean) {
                RobotAddDeviceActivity.hh(this.f48738a, deviceCategoryBean);
            }
        });
    }
}
