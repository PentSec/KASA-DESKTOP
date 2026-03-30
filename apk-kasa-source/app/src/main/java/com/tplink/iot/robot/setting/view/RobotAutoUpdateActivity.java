package com.tplink.iot.robot.setting.view;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.ActivityRobotAutoUpdateBinding;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotAutoUpdateViewModel;
import com.tplink.iot.view.ipcamera.setting.firmware.AutoUpdateTimePickerDialog;
import com.tplink.kasa_android.R;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.result.AutoUpdateBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotAutoUpdateActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\"\u0010#J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\nH\u0014J\b\u0010\u000e\u001a\u00020\nH\u0014J\b\u0010\u000f\u001a\u00020\nH\u0014J\b\u0010\u0010\u001a\u00020\nH\u0014J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0005H\u0016R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006$"}, d2 = {"Lcom/tplink/iot/robot/setting/view/RobotAutoUpdateActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotAutoUpdateBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotAutoUpdateViewModel;", "Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateTimePickerDialog$a;", "", "time", "uh", "", "yh", "Lpf0/j;", "zh", "getLayoutId", "initData", "initView", "loadData", "subscribeToViewModel", "startTimeIndex", "J2", "", "", "e", "[Ljava/lang/String;", "mTimeRangeArr", "Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateTimePickerDialog;", "f", "Lcom/tplink/iot/view/ipcamera/setting/firmware/AutoUpdateTimePickerDialog;", "mTimePickerDialog", "g", "I", "mTime", "i", "Z", "is24HourFormat", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotAutoUpdateActivity extends RobotBaseSettingsActivity<ActivityRobotAutoUpdateBinding, RobotAutoUpdateViewModel> implements AutoUpdateTimePickerDialog.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String[] mTimeRangeArr;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private AutoUpdateTimePickerDialog mTimePickerDialog;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mTime;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean is24HourFormat;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f48023k = new LinkedHashMap();

    public RobotAutoUpdateActivity() {
        super(RobotAutoUpdateViewModel.class);
        this.mTime = 180;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ ActivityRobotAutoUpdateBinding oh(RobotAutoUpdateActivity robotAutoUpdateActivity) {
        return robotAutoUpdateActivity.eh();
    }

    public static final /* synthetic */ RobotAutoUpdateViewModel sh(RobotAutoUpdateActivity robotAutoUpdateActivity) {
        return robotAutoUpdateActivity.gh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int uh(int time) {
        return (time / 60) % 24;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(RobotAutoUpdateActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().v1(this$0.eh().f28980a.isChecked(), this$0.mTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(RobotAutoUpdateActivity this$0, CompoundButton compoundButton, boolean z11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (compoundButton.isPressed()) {
            this$0.eh().f28984e.setRightEnabled(this$0.yh());
            this$0.eh().f28983d.setVisibility(z11 ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(RobotAutoUpdateActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.zh();
    }

    private final boolean yh() {
        if (gh().getAutoUpdateCache() == null) {
            return true;
        }
        AutoUpdateBean autoUpdateCache = gh().getAutoUpdateCache();
        if (!(autoUpdateCache != null && autoUpdateCache.isEnable() == eh().f28980a.isChecked())) {
            return true;
        }
        AutoUpdateBean autoUpdateCache2 = gh().getAutoUpdateCache();
        return !(autoUpdateCache2 != null && autoUpdateCache2.getTime() == this.mTime);
    }

    private final void zh() {
        AutoUpdateTimePickerDialog autoUpdateTimePickerDialog = this.mTimePickerDialog;
        if (autoUpdateTimePickerDialog != null) {
            kotlin.jvm.internal.j.e(autoUpdateTimePickerDialog);
            if (autoUpdateTimePickerDialog.isVisible()) {
                return;
            }
        }
        AutoUpdateTimePickerDialog autoUpdateTimePickerDialogJc = AutoUpdateTimePickerDialog.Jc(this.mTime, this.is24HourFormat);
        this.mTimePickerDialog = autoUpdateTimePickerDialogJc;
        if (autoUpdateTimePickerDialogJc != null) {
            autoUpdateTimePickerDialogJc.Lc(this);
        }
        AutoUpdateTimePickerDialog autoUpdateTimePickerDialog2 = this.mTimePickerDialog;
        if (autoUpdateTimePickerDialog2 != null) {
            autoUpdateTimePickerDialog2.show(getSupportFragmentManager(), (String) null);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.setting.firmware.AutoUpdateTimePickerDialog.a
    public void J2(int i11) {
        this.mTime = i11 * 60;
        TextView textView = eh().f28981b;
        String[] strArr = this.mTimeRangeArr;
        if (strArr == null) {
            kotlin.jvm.internal.j.y("mTimeRangeArr");
            strArr = null;
        }
        textView.setText(strArr[i11]);
        eh().f28984e.setRightEnabled(yh());
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_auto_update;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initData() {
        String[] strArrE;
        super.initData();
        boolean zU = com.tplink.libbaseui.base.utils.y.u(this);
        this.is24HourFormat = zU;
        if (zU) {
            strArrE = com.tplink.libbaseui.base.widget.v.f();
            kotlin.jvm.internal.j.g(strArrE, "getAutoUpdateTimeRangeList24Hour()");
        } else {
            strArrE = com.tplink.libbaseui.base.widget.v.e();
            kotlin.jvm.internal.j.g(strArrE, "getAutoUpdateTimeRangeList()");
        }
        this.mTimeRangeArr = strArrE;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        eh().f28984e.setOnRightClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotAutoUpdateActivity.vh(this.f48142a, view);
            }
        });
        eh().f28980a.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tplink.iot.robot.setting.view.e
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                RobotAutoUpdateActivity.wh(this.f48146a, compoundButton, z11);
            }
        });
        int iUh = uh(this.mTime);
        TextView textView = eh().f28981b;
        String[] strArr = this.mTimeRangeArr;
        if (strArr == null) {
            kotlin.jvm.internal.j.y("mTimeRangeArr");
            strArr = null;
        }
        textView.setText(strArr[iUh]);
        eh().f28981b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.setting.view.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotAutoUpdateActivity.xh(this.f48150a, view);
            }
        });
        TextView textView2 = eh().f28986g;
        kotlin.jvm.internal.j.g(textView2, "binding.tvHubTip");
        textView2.setVisibility(8);
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void loadData() {
        gh().r1();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<AutoUpdateBean> liveDataS1 = gh().s1();
        final yf0.l<AutoUpdateBean, pf0.j> lVar = new yf0.l<AutoUpdateBean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotAutoUpdateActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(AutoUpdateBean autoUpdateBean) {
                invoke2(autoUpdateBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AutoUpdateBean autoUpdateBean) {
                if (kotlin.jvm.internal.j.c(RobotAutoUpdateActivity.sh(RobotAutoUpdateActivity.this).getAutoUpdateCache(), autoUpdateBean)) {
                    return;
                }
                RobotAutoUpdateActivity.sh(RobotAutoUpdateActivity.this).A1(autoUpdateBean);
                if (autoUpdateBean != null) {
                    RobotAutoUpdateActivity.this.mTime = autoUpdateBean.getTime();
                    RobotAutoUpdateActivity.oh(RobotAutoUpdateActivity.this).f28980a.setChecked(autoUpdateBean.isEnable());
                    RobotAutoUpdateActivity robotAutoUpdateActivity = RobotAutoUpdateActivity.this;
                    int iUh = robotAutoUpdateActivity.uh(robotAutoUpdateActivity.mTime);
                    TextView textView = RobotAutoUpdateActivity.oh(RobotAutoUpdateActivity.this).f28981b;
                    String[] strArr = RobotAutoUpdateActivity.this.mTimeRangeArr;
                    if (strArr == null) {
                        kotlin.jvm.internal.j.y("mTimeRangeArr");
                        strArr = null;
                    }
                    textView.setText(strArr[iUh]);
                    RobotAutoUpdateActivity.oh(RobotAutoUpdateActivity.this).f28983d.setVisibility(autoUpdateBean.isEnable() ? 0 : 8);
                }
            }
        };
        liveDataS1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotAutoUpdateActivity.Ah(lVar, obj);
            }
        });
        SingleLiveEvent<Integer> singleLiveEventT1 = gh().t1();
        final yf0.l<Integer, pf0.j> lVar2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotAutoUpdateActivity.subscribeToViewModel.2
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
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (iIntValue == -1) {
                        RobotAutoUpdateActivity robotAutoUpdateActivity = RobotAutoUpdateActivity.this;
                        com.tplink.libbaseui.base.utils.f0.C(robotAutoUpdateActivity, robotAutoUpdateActivity.getString(R.string.common_operation_failed));
                    } else {
                        if (iIntValue != 0) {
                            return;
                        }
                        RobotAutoUpdateActivity.this.finish();
                    }
                }
            }
        };
        singleLiveEventT1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotAutoUpdateActivity.Bh(lVar2, obj);
            }
        });
        SingleLiveEvent<Boolean> singleLiveEventU1 = gh().u1();
        final yf0.l<Boolean, pf0.j> lVar3 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.RobotAutoUpdateActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (bool == null || !bool.booleanValue()) {
                    RobotAutoUpdateActivity.oh(RobotAutoUpdateActivity.this).f28985f.a();
                } else {
                    RobotAutoUpdateActivity.oh(RobotAutoUpdateActivity.this).f28985f.b();
                }
            }
        };
        singleLiveEventU1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotAutoUpdateActivity.subscribeToViewModel$lambda$5(lVar3, obj);
            }
        });
    }
}
