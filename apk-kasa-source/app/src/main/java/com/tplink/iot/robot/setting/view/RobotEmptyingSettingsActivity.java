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
import com.tplink.iot.databinding.ActivityRobotEmptyingSettingsBinding;
import com.tplink.iot.robot.setting.adapter.RobotSingleChoiceWithExplainAdapter;
import com.tplink.iot.robot.setting.adapter.itemdecoration.RobotSettingsItemDecoration;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.model.AutoEmptyingType;
import com.tplink.iot.robot.setting.viewmodel.RobotEmptyingSettingsViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.EmptyingSettings;
import com.tplinkra.iot.events.EventConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotEmptyingSettingsActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 32\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u00014B\u0007¢\u0006\u0004\b1\u00102J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0007H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0007H\u0014J\b\u0010\u000e\u001a\u00020\u0007H\u0014J\b\u0010\u000f\u001a\u00020\u0007H\u0014J\b\u0010\u0010\u001a\u00020\u0007H\u0014J\u0012\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u001a\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016R\u0016\u0010\u001e\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010\u001d¨\u00065"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotEmptyingSettingsActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotEmptyingSettingsBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotEmptyingSettingsViewModel;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/robot/setting/model/AutoEmptyingType;", RtspHeaders.Values.MODE, "Lpf0/j;", "xh", "wh", "vh", "", "getLayoutId", "initData", "initView", "initDataBinding", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "e", "Z", "autoEmpty", "f", "Lcom/tplink/iot/robot/setting/model/AutoEmptyingType;", "selectedMode", "", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceWithExplainAdapter$a;", "g", "Ljava/util/List;", "itemList", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceWithExplainAdapter;", "i", "Lcom/tplink/iot/robot/setting/adapter/RobotSingleChoiceWithExplainAdapter;", "robotAdapter", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/EmptyingSettings;", "k", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/EmptyingSettings;", "originalData", "o", EventConstants.ClientConnection.NAME_CHANGED, "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotEmptyingSettingsActivity extends RobotBaseSettingsActivity<ActivityRobotEmptyingSettingsBinding, RobotEmptyingSettingsViewModel> implements View.OnClickListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean autoEmpty;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private AutoEmptyingType selectedMode;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<RobotSingleChoiceWithExplainAdapter.Item> itemList;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RobotSingleChoiceWithExplainAdapter robotAdapter;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private EmptyingSettings originalData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean changed;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f48047p = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotEmptyingSettingsActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotEmptyingSettingsActivity$a;", "", "Landroid/app/Activity;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotEmptyingSettingsActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotEmptyingSettingsActivity() {
        super(RobotEmptyingSettingsViewModel.class);
        this.autoEmpty = true;
        AutoEmptyingType autoEmptyingType = AutoEmptyingType.SMART;
        this.selectedMode = autoEmptyingType;
        AutoEmptyingType autoEmptyingType2 = AutoEmptyingType.LIGHT;
        AutoEmptyingType autoEmptyingType3 = AutoEmptyingType.BALANCED;
        AutoEmptyingType autoEmptyingType4 = AutoEmptyingType.MAX;
        this.itemList = kotlin.collections.r.l(new RobotSingleChoiceWithExplainAdapter.Item(autoEmptyingType.getLabel(), autoEmptyingType.getExplain(), false, false, 0, 28, null), new RobotSingleChoiceWithExplainAdapter.Item(autoEmptyingType2.getLabel(), autoEmptyingType2.getExplain(), false, false, 0, 28, null), new RobotSingleChoiceWithExplainAdapter.Item(autoEmptyingType3.getLabel(), autoEmptyingType3.getExplain(), false, false, 0, 28, null), new RobotSingleChoiceWithExplainAdapter.Item(autoEmptyingType4.getLabel(), autoEmptyingType4.getExplain(), false, false, 0, 28, null));
    }

    public static final /* synthetic */ ActivityRobotEmptyingSettingsBinding mh(RobotEmptyingSettingsActivity robotEmptyingSettingsActivity) {
        return robotEmptyingSettingsActivity.eh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(RobotEmptyingSettingsActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().o1(Boolean.valueOf(this$0.autoEmpty), Integer.valueOf(this$0.selectedMode.getValue()));
    }

    private final void vh() {
        if (this.changed) {
            RobotUtils.x(this, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity$setBack$1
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
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void wh() {
        /*
            r4 = this;
            com.tplink.libtpnetwork.robotnetwork.datamodel.EmptyingSettings r0 = r4.originalData
            r1 = 0
            if (r0 == 0) goto L14
            boolean r2 = r4.autoEmpty
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.Boolean r0 = r0.getAutoDustCollection()
            boolean r0 = kotlin.jvm.internal.j.c(r2, r0)
            goto L15
        L14:
            r0 = r1
        L15:
            r2 = 1
            if (r0 == 0) goto L34
            com.tplink.libtpnetwork.robotnetwork.datamodel.EmptyingSettings r0 = r4.originalData
            if (r0 == 0) goto L31
            com.tplink.iot.robot.setting.model.AutoEmptyingType r3 = r4.selectedMode
            int r3 = r3.getValue()
            java.lang.Integer r0 = r0.getDustCollectionMode()
            if (r0 != 0) goto L29
            goto L31
        L29:
            int r0 = r0.intValue()
            if (r3 != r0) goto L31
            r0 = r2
            goto L32
        L31:
            r0 = r1
        L32:
            if (r0 != 0) goto L35
        L34:
            r1 = r2
        L35:
            r4.changed = r1
            androidx.databinding.ViewDataBinding r0 = r4.eh()
            com.tplink.iot.databinding.ActivityRobotEmptyingSettingsBinding r0 = (com.tplink.iot.databinding.ActivityRobotEmptyingSettingsBinding) r0
            com.tplink.iot.widget.ToolBar r0 = r0.f29143b
            boolean r1 = r4.changed
            r0.setRightEnabled(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.wh():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void xh(AutoEmptyingType autoEmptyingType) {
        for (RobotSingleChoiceWithExplainAdapter.Item item : this.itemList) {
            item.f(kotlin.jvm.internal.j.c(item.getItemName(), autoEmptyingType.getLabel()));
        }
        RobotSingleChoiceWithExplainAdapter robotSingleChoiceWithExplainAdapter = this.robotAdapter;
        if (robotSingleChoiceWithExplainAdapter == null) {
            kotlin.jvm.internal.j.y("robotAdapter");
            robotSingleChoiceWithExplainAdapter = null;
        }
        robotSingleChoiceWithExplainAdapter.t(this.itemList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_emptying_settings;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initData() {
        super.initData();
        Iterator<T> it = this.itemList.iterator();
        while (it.hasNext()) {
            ((RobotSingleChoiceWithExplainAdapter.Item) it.next()).f(false);
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initDataBinding() {
        super.initDataBinding();
        eh().d(this);
        eh().e(gh());
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        eh().f29143b.setOnRightClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotEmptyingSettingsActivity.uh(this.f48360a, view);
            }
        });
        RecyclerView recyclerView = eh().f29145d;
        RobotSettingsItemDecoration robotSettingsItemDecoration = new RobotSettingsItemDecoration(this, 1);
        robotSettingsItemDecoration.setDrawable(new ColorDrawable(ContextCompat.getColor(this, R.color.common_iot_divider)));
        recyclerView.addItemDecoration(robotSettingsItemDecoration);
        RobotSingleChoiceWithExplainAdapter robotSingleChoiceWithExplainAdapter = new RobotSingleChoiceWithExplainAdapter(this.itemList, new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity$initView$2$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                RobotEmptyingSettingsActivity robotEmptyingSettingsActivity = this.this$0;
                robotEmptyingSettingsActivity.selectedMode = AutoEmptyingType.INSTANCE.a(((RobotSingleChoiceWithExplainAdapter.Item) robotEmptyingSettingsActivity.itemList.get(i11)).getItemName());
                this.this$0.wh();
            }
        });
        this.robotAdapter = robotSingleChoiceWithExplainAdapter;
        recyclerView.setAdapter(robotSingleChoiceWithExplainAdapter);
        eh().f29146e.setChecked(this.autoEmpty);
        xh(this.selectedMode);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = eh().f29146e.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            this.autoEmpty = eh().f29146e.isChecked();
            wh();
            com.tplink.libbaseui.base.utils.h0.a(this, 100L);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        vh();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        vh();
        return true;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<EmptyingSettings> liveDataY = gh().Y();
        final yf0.l<EmptyingSettings, pf0.j> lVar = new yf0.l<EmptyingSettings, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(EmptyingSettings emptyingSettings) {
                invoke2(emptyingSettings);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x004a A[PHI: r1
  0x004a: PHI (r1v9 com.tplink.iot.robot.setting.model.AutoEmptyingType) = 
  (r1v8 com.tplink.iot.robot.setting.model.AutoEmptyingType)
  (r1v7 com.tplink.iot.robot.setting.model.AutoEmptyingType)
  (r1v6 com.tplink.iot.robot.setting.model.AutoEmptyingType)
 binds: [B:28:0x0069, B:22:0x0059, B:16:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(com.tplink.libtpnetwork.robotnetwork.datamodel.EmptyingSettings r5) {
                /*
                    r4 = this;
                    com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity r0 = com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.this
                    com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.qh(r0, r5)
                    com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity r0 = com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.this
                    java.lang.Boolean r1 = r5.getAutoDustCollection()
                    if (r1 == 0) goto L12
                    boolean r1 = r1.booleanValue()
                    goto L13
                L12:
                    r1 = 1
                L13:
                    com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.ph(r0, r1)
                    com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity r0 = com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.this
                    com.tplink.iot.databinding.ActivityRobotEmptyingSettingsBinding r0 = com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.mh(r0)
                    androidx.appcompat.widget.SwitchCompat r0 = r0.f29146e
                    com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity r1 = com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.this
                    boolean r1 = com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.lh(r1)
                    r0.setChecked(r1)
                    java.lang.Integer r5 = r5.getDustCollectionMode()
                    com.tplink.iot.robot.setting.model.AutoEmptyingType r0 = com.tplink.iot.robot.setting.model.AutoEmptyingType.SMART
                    int r1 = r0.getValue()
                    if (r5 != 0) goto L34
                    goto L3b
                L34:
                    int r2 = r5.intValue()
                    if (r2 != r1) goto L3b
                    goto L6c
                L3b:
                    com.tplink.iot.robot.setting.model.AutoEmptyingType r1 = com.tplink.iot.robot.setting.model.AutoEmptyingType.LIGHT
                    int r2 = r1.getValue()
                    if (r5 != 0) goto L44
                    goto L4c
                L44:
                    int r3 = r5.intValue()
                    if (r3 != r2) goto L4c
                L4a:
                    r0 = r1
                    goto L6c
                L4c:
                    com.tplink.iot.robot.setting.model.AutoEmptyingType r1 = com.tplink.iot.robot.setting.model.AutoEmptyingType.BALANCED
                    int r2 = r1.getValue()
                    if (r5 != 0) goto L55
                    goto L5c
                L55:
                    int r3 = r5.intValue()
                    if (r3 != r2) goto L5c
                    goto L4a
                L5c:
                    com.tplink.iot.robot.setting.model.AutoEmptyingType r1 = com.tplink.iot.robot.setting.model.AutoEmptyingType.MAX
                    int r2 = r1.getValue()
                    if (r5 != 0) goto L65
                    goto L6c
                L65:
                    int r5 = r5.intValue()
                    if (r5 != r2) goto L6c
                    goto L4a
                L6c:
                    com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity r5 = com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.this
                    com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.th(r5, r0)
                    com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity r5 = com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.this
                    com.tplink.iot.robot.setting.model.AutoEmptyingType r0 = com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.oh(r5)
                    com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.sh(r5, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.AnonymousClass1.invoke2(com.tplink.libtpnetwork.robotnetwork.datamodel.EmptyingSettings):void");
            }
        };
        liveDataY.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotEmptyingSettingsActivity.yh(lVar, obj);
            }
        });
        LiveData<Integer> liveDataX0 = gh().x0();
        final yf0.l<Integer, pf0.j> lVar2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotEmptyingSettingsActivity.subscribeToViewModel.2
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
                if (num != null && num.intValue() == 0) {
                    RobotEmptyingSettingsActivity.this.finish();
                    return;
                }
                if (num != null && num.intValue() == -1012) {
                    com.tplink.iot.Utils.n0.f();
                } else if (num != null && num.intValue() == 9999) {
                    com.tplink.libbaseui.base.utils.f0.A(RobotEmptyingSettingsActivity.this, R.string.common_operation_failed);
                } else {
                    com.tplink.libbaseui.base.utils.f0.A(RobotEmptyingSettingsActivity.this, R.string.operation_failed_try_again);
                }
            }
        };
        liveDataX0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotEmptyingSettingsActivity.subscribeToViewModel$lambda$5(lVar2, obj);
            }
        });
    }
}
