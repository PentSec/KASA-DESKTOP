package com.tplink.iot.robot.setting.view;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.ActivityRobotDoNotDisturbModeBinding;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotDoNotDisturbModeViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.InnerTimePicker;
import com.tplink.libtpnetwork.robotnetwork.datamodel.DoNotDisturb;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotDoNotDisturbModeActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 +2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001,B\u0007¢\u0006\u0004\b)\u0010*J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0005H\u0014J\b\u0010\r\u001a\u00020\u0005H\u0014J\b\u0010\u000e\u001a\u00020\u0005H\u0014J\b\u0010\u000f\u001a\u00020\u0005H\u0014J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u001a\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016R\u0016\u0010\u001d\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\u001c¨\u0006-"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotDoNotDisturbModeActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotDoNotDisturbModeBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotDoNotDisturbModeViewModel;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "wh", "vh", "Ah", "Bh", "", "getLayoutId", "initView", "initDataBinding", "loadData", "subscribeToViewModel", "Landroid/view/View;", "v", "onClick", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "e", "Z", "status", "f", "I", "startTimeMin", "g", "endTimeMin", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/DoNotDisturb;", "i", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/DoNotDisturb;", "originalData", "k", EventConstants.ClientConnection.NAME_CHANGED, "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotDoNotDisturbModeActivity extends RobotBaseSettingsActivity<ActivityRobotDoNotDisturbModeBinding, RobotDoNotDisturbModeViewModel> implements View.OnClickListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean status;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int startTimeMin;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int endTimeMin;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private DoNotDisturb originalData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean changed;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f48039o = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.RobotDoNotDisturbModeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotDoNotDisturbModeActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotDoNotDisturbModeActivity$a;", "", "Landroid/app/Activity;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "", "EIGHT_AM", "I", "TEN_PM", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotDoNotDisturbModeActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotDoNotDisturbModeActivity() {
        super(RobotDoNotDisturbModeViewModel.class);
        this.startTimeMin = 1320;
        this.endTimeMin = 480;
    }

    private final void Ah() {
        boolean z11;
        DoNotDisturb doNotDisturb = this.originalData;
        if (doNotDisturb == null) {
            z11 = this.status;
        } else {
            kotlin.jvm.internal.j.e(doNotDisturb);
            z11 = (doNotDisturb.getDoNotDisturb() == this.status && doNotDisturb.getStartMin() == this.startTimeMin && doNotDisturb.getEndMin() == this.endTimeMin) ? false : true;
        }
        this.changed = z11;
        eh().f29130g.setRightEnabled(this.changed);
    }

    private final void Bh() {
        if (this.changed) {
            RobotUtils.x(this, new yf0.a<pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotDoNotDisturbModeActivity$setBack$1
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
    public static final void Ch(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ ActivityRobotDoNotDisturbModeBinding nh(RobotDoNotDisturbModeActivity robotDoNotDisturbModeActivity) {
        return robotDoNotDisturbModeActivity.eh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vh() {
        eh().f29135q.setText(com.tplink.libbaseui.base.utils.y.a(this, this.startTimeMin));
        String strA = com.tplink.libbaseui.base.utils.y.a(this, this.endTimeMin);
        AppCompatTextView appCompatTextView = eh().f29134p;
        if (this.startTimeMin > this.endTimeMin) {
            strA = strA + " (" + com.tplink.libbaseui.base.utils.q.b(R.string.next_day) + ')';
        }
        appCompatTextView.setText(strA);
        eh().f29125b.setMinuteOfDay(this.startTimeMin);
        eh().f29124a.setMinuteOfDay(this.endTimeMin);
    }

    private final void wh() {
        final InnerTimePicker innerTimePicker = eh().f29125b;
        innerTimePicker.setTextColorNormal(ContextCompat.getColor(this, R.color.light_black));
        innerTimePicker.setSelectedTextColor(ContextCompat.getColor(this, R.color.common_iot_dark_black));
        innerTimePicker.setOnTimePickerChangeListener(new InnerTimePicker.a() { // from class: com.tplink.iot.robot.setting.view.t
            @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
            public final void R1() {
                RobotDoNotDisturbModeActivity.xh(this.f48342a, innerTimePicker);
            }
        });
        final InnerTimePicker innerTimePicker2 = eh().f29124a;
        innerTimePicker2.setTextColorNormal(ContextCompat.getColor(this, R.color.light_black));
        innerTimePicker2.setSelectedTextColor(ContextCompat.getColor(this, R.color.common_iot_dark_black));
        innerTimePicker2.setOnTimePickerChangeListener(new InnerTimePicker.a() { // from class: com.tplink.iot.robot.setting.view.u
            @Override // com.tplink.libbaseui.base.widget.InnerTimePicker.a
            public final void R1() {
                RobotDoNotDisturbModeActivity.yh(this.f48347a, innerTimePicker2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(RobotDoNotDisturbModeActivity this$0, InnerTimePicker this_run) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        this$0.startTimeMin = this_run.getMinutesOfDay();
        this$0.eh().f29135q.setText(com.tplink.libbaseui.base.utils.y.a(this$0, this$0.startTimeMin));
        if (!TextUtils.isEmpty(this$0.eh().f29134p.getText())) {
            String strA = com.tplink.libbaseui.base.utils.y.a(this$0, this$0.endTimeMin);
            AppCompatTextView appCompatTextView = this$0.eh().f29134p;
            if (this$0.startTimeMin >= this$0.endTimeMin) {
                strA = strA + " (" + com.tplink.libbaseui.base.utils.q.b(R.string.next_day) + ')';
            }
            appCompatTextView.setText(strA);
        }
        this$0.Ah();
        com.tplink.libbaseui.base.utils.h0.a(this$0, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(RobotDoNotDisturbModeActivity this$0, InnerTimePicker this_run) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        int minutesOfDay = this_run.getMinutesOfDay();
        this$0.endTimeMin = minutesOfDay;
        String strA = com.tplink.libbaseui.base.utils.y.a(this$0, minutesOfDay);
        AppCompatTextView appCompatTextView = this$0.eh().f29134p;
        if (this$0.startTimeMin >= this$0.endTimeMin && !TextUtils.isEmpty(this$0.eh().f29135q.getText())) {
            strA = strA + " (" + com.tplink.libbaseui.base.utils.q.b(R.string.next_day) + ')';
        }
        appCompatTextView.setText(strA);
        this$0.Ah();
        com.tplink.libbaseui.base.utils.h0.a(this$0, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(RobotDoNotDisturbModeActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().r1(this$0.status, this$0.startTimeMin, this$0.endTimeMin);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_do_not_disturb_mode;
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
        eh().f29132k.setChecked(false);
        eh().f29128e.setVisibility(8);
        vh();
        eh().f29130g.setOnRightClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotDoNotDisturbModeActivity.zh(this.f48263a, view);
            }
        });
        wh();
        gh().q1();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void loadData() {
        gh().j0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id2 = eh().f29132k.getId();
        if (numValueOf != null && numValueOf.intValue() == id2) {
            this.status = eh().f29132k.isChecked();
            if (eh().f29132k.isChecked()) {
                LinearLayout linearLayout = eh().f29128e;
                kotlin.jvm.internal.j.g(linearLayout, "binding.layoutTimeSelect");
                linearLayout.setVisibility(0);
                vh();
            } else {
                LinearLayout linearLayout2 = eh().f29128e;
                kotlin.jvm.internal.j.g(linearLayout2, "binding.layoutTimeSelect");
                linearLayout2.setVisibility(8);
                InnerTimePicker innerTimePicker = eh().f29125b;
                kotlin.jvm.internal.j.g(innerTimePicker, "binding.innerTimeSelectViewStart");
                innerTimePicker.setVisibility(8);
                InnerTimePicker innerTimePicker2 = eh().f29124a;
                kotlin.jvm.internal.j.g(innerTimePicker2, "binding.innerTimeSelectViewEnd");
                innerTimePicker2.setVisibility(8);
            }
            com.tplink.libbaseui.base.utils.h0.a(this, 100L);
        } else {
            int id3 = eh().f29129f.getId();
            if (numValueOf != null && numValueOf.intValue() == id3) {
                InnerTimePicker innerTimePicker3 = eh().f29125b;
                kotlin.jvm.internal.j.g(innerTimePicker3, "binding.innerTimeSelectViewStart");
                InnerTimePicker innerTimePicker4 = eh().f29125b;
                kotlin.jvm.internal.j.g(innerTimePicker4, "binding.innerTimeSelectViewStart");
                innerTimePicker3.setVisibility((innerTimePicker4.getVisibility() == 0) ^ true ? 0 : 8);
                InnerTimePicker innerTimePicker5 = eh().f29124a;
                kotlin.jvm.internal.j.g(innerTimePicker5, "binding.innerTimeSelectViewEnd");
                innerTimePicker5.setVisibility(8);
            } else {
                int id4 = eh().f29127d.getId();
                if (numValueOf != null && numValueOf.intValue() == id4) {
                    InnerTimePicker innerTimePicker6 = eh().f29124a;
                    kotlin.jvm.internal.j.g(innerTimePicker6, "binding.innerTimeSelectViewEnd");
                    InnerTimePicker innerTimePicker7 = eh().f29124a;
                    kotlin.jvm.internal.j.g(innerTimePicker7, "binding.innerTimeSelectViewEnd");
                    innerTimePicker6.setVisibility((innerTimePicker7.getVisibility() == 0) ^ true ? 0 : 8);
                    InnerTimePicker innerTimePicker8 = eh().f29125b;
                    kotlin.jvm.internal.j.g(innerTimePicker8, "binding.innerTimeSelectViewStart");
                    innerTimePicker8.setVisibility(8);
                }
            }
        }
        Ah();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        Bh();
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        Bh();
        return true;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<DoNotDisturb> liveDataM0 = gh().m0();
        final yf0.l<DoNotDisturb, pf0.j> lVar = new yf0.l<DoNotDisturb, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotDoNotDisturbModeActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DoNotDisturb doNotDisturb) {
                invoke2(doNotDisturb);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DoNotDisturb doNotDisturb) {
                if (doNotDisturb == null || kotlin.jvm.internal.j.c(RobotDoNotDisturbModeActivity.this.originalData, doNotDisturb)) {
                    return;
                }
                RobotDoNotDisturbModeActivity.this.originalData = doNotDisturb;
                RobotDoNotDisturbModeActivity.this.status = doNotDisturb.getDoNotDisturb();
                if (!RobotDoNotDisturbModeActivity.this.status && doNotDisturb.getStartMin() == 0 && doNotDisturb.getEndMin() == 0) {
                    RobotDoNotDisturbModeActivity.this.startTimeMin = 1320;
                    RobotDoNotDisturbModeActivity.this.endTimeMin = 480;
                } else {
                    RobotDoNotDisturbModeActivity.this.startTimeMin = doNotDisturb.getStartMin();
                    RobotDoNotDisturbModeActivity.this.endTimeMin = doNotDisturb.getEndMin();
                }
                RobotDoNotDisturbModeActivity.this.vh();
                RobotDoNotDisturbModeActivity.nh(RobotDoNotDisturbModeActivity.this).f29132k.setChecked(doNotDisturb.getDoNotDisturb());
                RobotDoNotDisturbModeActivity.nh(RobotDoNotDisturbModeActivity.this).f29128e.setVisibility(doNotDisturb.getDoNotDisturb() ? 0 : 8);
            }
        };
        liveDataM0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDoNotDisturbModeActivity.subscribeToViewModel$lambda$5(lVar, obj);
            }
        });
        LiveData<Integer> liveDataP1 = gh().p1();
        final yf0.l<Integer, pf0.j> lVar2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotDoNotDisturbModeActivity.subscribeToViewModel.2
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
                    RobotDoNotDisturbModeActivity.this.finish();
                    return;
                }
                if (num != null && num.intValue() == -1012) {
                    com.tplink.iot.Utils.n0.f();
                } else if (num != null && num.intValue() == 9999) {
                    com.tplink.libbaseui.base.utils.f0.A(RobotDoNotDisturbModeActivity.this, R.string.common_operation_failed);
                } else {
                    com.tplink.libbaseui.base.utils.f0.A(RobotDoNotDisturbModeActivity.this, R.string.operation_failed_try_again);
                }
            }
        };
        liveDataP1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotDoNotDisturbModeActivity.Ch(lVar2, obj);
            }
        });
    }
}
