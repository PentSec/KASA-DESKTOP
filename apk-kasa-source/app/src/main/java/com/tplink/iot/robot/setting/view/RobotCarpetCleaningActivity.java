package com.tplink.iot.robot.setting.view;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ActivityRobotCarpetCleaningBinding;
import com.tplink.iot.robot.setting.adapter.RobotSingleChoiceWithExplainAdapter;
import com.tplink.iot.robot.setting.adapter.itemdecoration.RobotSettingsItemDecoration;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.model.CarpetCleanType;
import com.tplink.iot.robot.setting.viewmodel.RobotCarpetCleaningViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotComponent;
import com.tplinkra.iot.events.EventConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotCarpetCleaningActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 *2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001+B\u0007¢\u0006\u0004\b(\u0010)J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0014J\b\u0010\u000b\u001a\u00020\u0006H\u0014J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0014J\u0010\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u001a\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016R\u0016\u0010\u0019\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0018¨\u0006,"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotCarpetCleaningActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotCarpetCleaningBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotCarpetCleaningViewModel;", "Lcom/tplink/iot/robot/setting/model/CarpetCleanType;", RtspHeaders.Values.MODE, "Lpf0/j;", "wh", "vh", "uh", "initDataBinding", "initView", "", "getLayoutId", "subscribeToViewModel", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "e", "Lcom/tplink/iot/robot/setting/model/CarpetCleanType;", "selectedMode", "", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceWithExplainAdapter$a;", "f", "Ljava/util/List;", "itemList", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceWithExplainAdapter;", "g", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceWithExplainAdapter;", "robotAdapter", "i", "Z", EventConstants.ClientConnection.NAME_CHANGED, "k", "originalData", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCarpetCleaningActivity extends RobotBaseSettingsActivity<ActivityRobotCarpetCleaningBinding, RobotCarpetCleaningViewModel> {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private CarpetCleanType selectedMode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<RobotSingleChoiceWithExplainAdapter.Item> itemList;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private RobotSingleChoiceWithExplainAdapter robotAdapter;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean changed;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private CarpetCleanType originalData;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f48030o = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotCarpetCleaningActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotCarpetCleaningActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotCarpetCleaningActivity$a;", "", "Landroid/app/Activity;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotCarpetCleaningActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotCarpetCleaningActivity() {
        super(RobotCarpetCleaningViewModel.class);
        CarpetCleanType carpetCleanType = CarpetCleanType.NORMAL;
        this.selectedMode = carpetCleanType;
        CarpetCleanType carpetCleanType2 = CarpetCleanType.BOOST;
        this.itemList = kotlin.collections.r.l(new RobotSingleChoiceWithExplainAdapter.Item(carpetCleanType2.getLabel(), carpetCleanType2.getExplain(), false, false, 0, 28, null), new RobotSingleChoiceWithExplainAdapter.Item(carpetCleanType.getLabel(), carpetCleanType.getExplain(), false, false, 0, 28, null));
    }

    public static final /* synthetic */ ActivityRobotCarpetCleaningBinding mh(RobotCarpetCleaningActivity robotCarpetCleaningActivity) {
        return robotCarpetCleaningActivity.eh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(RobotCarpetCleaningActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().o1(this$0.selectedMode);
    }

    private final void uh() {
        if (this.changed) {
            RobotUtils.x(this, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotCarpetCleaningActivity$setBack$1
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
                    this.this$0.finish();
                }
            });
        } else {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vh() {
        String value = this.selectedMode.getValue();
        this.changed = !kotlin.jvm.internal.j.c(value, this.originalData != null ? r1.getValue() : null);
        eh().f28991a.setRightEnabled(this.changed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wh(CarpetCleanType carpetCleanType) {
        for (RobotSingleChoiceWithExplainAdapter.Item item : this.itemList) {
            item.f(kotlin.jvm.internal.j.c(item.getItemName(), carpetCleanType.getLabel()));
        }
        RobotSingleChoiceWithExplainAdapter robotSingleChoiceWithExplainAdapter = this.robotAdapter;
        if (robotSingleChoiceWithExplainAdapter == null) {
            kotlin.jvm.internal.j.y("robotAdapter");
            robotSingleChoiceWithExplainAdapter = null;
        }
        robotSingleChoiceWithExplainAdapter.t(this.itemList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_carpet_cleaning;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initDataBinding() {
        super.initDataBinding();
        eh().e(gh());
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        eh().f28991a.setOnRightClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotCarpetCleaningActivity.th(this.f48178a, view);
            }
        });
        RecyclerView recyclerView = eh().f28993c;
        RobotSettingsItemDecoration robotSettingsItemDecoration = new RobotSettingsItemDecoration(this, 1);
        robotSettingsItemDecoration.setDrawable(new ColorDrawable(ContextCompat.getColor(this, R.color.common_iot_divider)));
        recyclerView.addItemDecoration(robotSettingsItemDecoration);
        RobotSingleChoiceWithExplainAdapter robotSingleChoiceWithExplainAdapter = new RobotSingleChoiceWithExplainAdapter(this.itemList, new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotCarpetCleaningActivity$initView$2$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                RobotCarpetCleaningActivity robotCarpetCleaningActivity = this.this$0;
                robotCarpetCleaningActivity.selectedMode = CarpetCleanType.INSTANCE.a(((RobotSingleChoiceWithExplainAdapter.Item) robotCarpetCleaningActivity.itemList.get(i11)).getItemName());
                this.this$0.vh();
            }
        });
        this.robotAdapter = robotSingleChoiceWithExplainAdapter;
        recyclerView.setAdapter(robotSingleChoiceWithExplainAdapter);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        uh();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        uh();
        return true;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<CarpetCleanType> liveDataZ = gh().Z();
        final yf0.l<CarpetCleanType, pf0.j> lVar = new yf0.l<CarpetCleanType, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotCarpetCleaningActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CarpetCleanType carpetCleanType) {
                invoke2(carpetCleanType);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CarpetCleanType it) {
                RobotCarpetCleaningActivity.this.originalData = it;
                RobotCarpetCleaningActivity robotCarpetCleaningActivity = RobotCarpetCleaningActivity.this;
                kotlin.jvm.internal.j.g(it, "it");
                robotCarpetCleaningActivity.selectedMode = it;
                RobotCarpetCleaningActivity robotCarpetCleaningActivity2 = RobotCarpetCleaningActivity.this;
                robotCarpetCleaningActivity2.wh(robotCarpetCleaningActivity2.selectedMode);
            }
        };
        liveDataZ.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotCarpetCleaningActivity.xh(lVar, obj);
            }
        });
        LiveData<Integer> liveDataX0 = gh().x0();
        final yf0.l<Integer, pf0.j> lVar2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotCarpetCleaningActivity.subscribeToViewModel.2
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
                com.tplink.libbaseui.base.utils.f0.j();
                if (num != null && num.intValue() == 0) {
                    RobotCarpetCleaningActivity.this.finish();
                    return;
                }
                if (num != null && num.intValue() == -1012) {
                    com.tplink.iot.Utils.n0.f();
                } else if (num != null && num.intValue() == 9999) {
                    com.tplink.libbaseui.base.utils.f0.A(RobotCarpetCleaningActivity.this, R.string.common_operation_failed);
                } else {
                    com.tplink.libbaseui.base.utils.f0.A(RobotCarpetCleaningActivity.this, R.string.operation_failed_try_again);
                }
            }
        };
        liveDataX0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotCarpetCleaningActivity.yh(lVar2, obj);
            }
        });
        LiveData<RobotComponent> liveDataA0 = gh().A0();
        final yf0.l<RobotComponent, pf0.j> lVar3 = new yf0.l<RobotComponent, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotCarpetCleaningActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotComponent robotComponent) {
                invoke2(robotComponent);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotComponent robotComponent) {
                RobotCarpetCleaningActivity.mh(RobotCarpetCleaningActivity.this).d(Boolean.valueOf(robotComponent.isSupportMopMode()));
            }
        };
        liveDataA0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotCarpetCleaningActivity.subscribeToViewModel$lambda$5(lVar3, obj);
            }
        });
    }
}
