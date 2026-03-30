package com.tplink.iot.kasadevices.kasatrv.view;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.SmartModeGuideActivity;
import com.tplink.iot.Utils.c1;
import com.tplink.iot.cloud.bean.thing.result.DesiredStates;
import com.tplink.iot.cloud.bean.thing.result.EditSchedule;
import com.tplink.iot.cloud.bean.thing.result.Rule;
import com.tplink.iot.cloud.bean.thing.result.Schedule;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules;
import com.tplink.iot.databinding.FragmentScheduleRuleClockBinding;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.trv.CircleScheduleEditView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVRuleClockFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0014\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016B\u0007¢\u0006\u0004\b3\u00104J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J\u001a\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0002J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u0010\u0015\u001a\u00020\rH\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000b0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001fR\u0016\u0010*\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0018\u00102\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u00067"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVRuleClockFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentScheduleRuleClockBinding;", "Lpf0/j;", "rd", "", "Gd", "ud", "Landroid/view/View;", "view", "Ld", "", RtspHeaders.Values.MODE, "", FirebaseAnalytics.Param.INDEX, "sd", "Sd", "Lcom/tplink/iot/cloud/bean/thing/result/Schedule;", "schedule", "Wd", "yd", "getLayoutId", "initView", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "i", "Lpf0/f;", "td", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "mViewModel", "", "k", "Ljava/util/List;", "mWeekDaySatSunDayId", "o", "mSingleDayId", "", "p", "mWeekDaySatSunDayStr", "q", "mSingleDayStr", "r", "I", "mIndex", "s", "Ljava/lang/String;", "mMode", "v", "mDayId", "w", "Lcom/tplink/iot/cloud/bean/thing/result/Schedule;", "mSchedule", "<init>", "()V", "y", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVRuleClockFragment extends IoTMVVMBaseFragment<FragmentScheduleRuleClockBinding> {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int mIndex;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private Schedule mSchedule;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f43355x = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSmartControlScheduleViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVRuleClockFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSmartControlScheduleViewModel invoke() {
            KasaTRVRuleClockFragment kasaTRVRuleClockFragment = this.this$0;
            String mDeviceIdMD5 = kasaTRVRuleClockFragment.getMDeviceIdMD5();
            FragmentActivity fragmentActivityRequireActivity = kasaTRVRuleClockFragment.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (TRVSmartControlScheduleViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(kasaTRVRuleClockFragment.requireActivity(), mDeviceIdMD5)).get(TRVSmartControlScheduleViewModel.class));
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final List<String> mWeekDaySatSunDayId = kotlin.collections.r.l(Rule.RULE_ID_WEEKDAY_SUN, Rule.RULE_ID_WEEKDAY, Rule.RULE_ID_WEEKDAY_SAT);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final List<String> mSingleDayId = kotlin.collections.r.l(Rule.RULE_ID_SUN, Rule.RULE_ID_MON, Rule.RULE_ID_TUE, Rule.RULE_ID_WED, Rule.RULE_ID_THU, Rule.RULE_ID_FRI, Rule.RULE_ID_SAT);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final List<String> mWeekDaySatSunDayStr = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final List<String> mSingleDayStr = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private String mMode = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private String mDayId = "";

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVRuleClockFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVRuleClockFragment.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J2\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVRuleClockFragment$a;", "", "", "deviceIdMD5", "", "page", RtspHeaders.Values.MODE, "Lcom/tplink/iot/cloud/bean/thing/result/Schedule;", "schedule", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleRules;", "rules", "Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVRuleClockFragment;", "a", "KEY_INDEX", "Ljava/lang/String;", "KEY_MODE", "KEY_SCHEDULE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final KasaTRVRuleClockFragment a(String deviceIdMD5, int page, String mode, Schedule schedule, SmartControlScheduleRules rules) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(mode, "mode");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putInt("KEY_INDEX", page);
            bundle.putString("KEY_MODE", mode);
            bundle.putSerializable("KEY_SCHEDULE", schedule);
            KasaTRVRuleClockFragment kasaTRVRuleClockFragment = new KasaTRVRuleClockFragment();
            kasaTRVRuleClockFragment.setArguments(bundle);
            return kasaTRVRuleClockFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(KasaTRVRuleClockFragment this$0, FragmentScheduleRuleClockBinding this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        LinearLayout ruleSelectLl = this_run.f34661f;
        kotlin.jvm.internal.j.g(ruleSelectLl, "ruleSelectLl");
        this$0.Ld(ruleSelectLl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(KasaTRVRuleClockFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Sd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(KasaTRVRuleClockFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.ud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(KasaTRVRuleClockFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.ud();
    }

    private final CharSequence Gd() {
        String str = this.mMode;
        int iHashCode = str.hashCode();
        String str2 = "";
        if (iHashCode != -66800548) {
            if (iHashCode != 281966241) {
                if (iHashCode == 913953573 && str.equals(SmartControlScheduleInfo.MODE_SINGLE_DAY)) {
                    getMBinding().f34660e.setVisibility(0);
                    try {
                        str2 = this.mSingleDayStr.get(this.mIndex);
                    } catch (Exception unused) {
                    }
                    return String.valueOf(str2);
                }
            } else if (str.equals(SmartControlScheduleInfo.MODE_EVERYDAY)) {
                getMBinding().f34660e.setVisibility(4);
                return getString(R.string.schedule_every_day);
            }
        } else if (str.equals(SmartControlScheduleInfo.MODE_WEEKDAY_SAT_SUN)) {
            getMBinding().f34660e.setVisibility(0);
            try {
                str2 = this.mWeekDaySatSunDayStr.get(this.mIndex);
            } catch (Exception unused2) {
            }
            return String.valueOf(str2);
        }
        getMBinding().f34660e.setVisibility(4);
        return "";
    }

    private final void Ld(View view) {
        String mode;
        ArrayList arrayList = new ArrayList();
        SmartControlScheduleInfo value = td().C().getValue();
        if (value == null || (mode = value.getMode()) == null) {
            mode = SmartControlScheduleInfo.MODE_EVERYDAY;
        }
        if (kotlin.jvm.internal.j.c(mode, SmartControlScheduleInfo.MODE_WEEKDAY_SAT_SUN)) {
            Iterator<T> it = this.mWeekDaySatSunDayStr.iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
        } else if (kotlin.jvm.internal.j.c(mode, SmartControlScheduleInfo.MODE_SINGLE_DAY)) {
            Iterator<T> it2 = this.mSingleDayStr.iterator();
            while (it2.hasNext()) {
                arrayList.add((String) it2.next());
            }
        }
        com.tplink.iot.Utils.c1 c1Var = new com.tplink.iot.Utils.c1(getActivity(), 1, arrayList);
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(getResources().getColor(R.color.color_252525));
        c1Var.g(new c1.d() { // from class: com.tplink.iot.kasadevices.kasatrv.view.y3
            @Override // com.tplink.iot.Utils.c1.d
            public final void a(View view2, int i11) {
                KasaTRVRuleClockFragment.Od(this.f44130a, view2, i11);
            }
        });
        c1Var.j(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(KasaTRVRuleClockFragment this$0, View view, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        kotlin.jvm.internal.j.f(activity, "null cannot be cast to non-null type com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSmartControlScheduleActivity");
        ((KasaTRVSmartControlScheduleActivity) activity).Th(i11);
    }

    private final void Sd() {
        List<Rule> ruleList;
        List<Rule> ruleList2;
        List<Schedule> scheduleList;
        String str = this.mMode;
        String str2 = this.mDayId;
        SmartControlScheduleRules value = td().A().getValue();
        Schedule schedule = null;
        Object obj = null;
        schedule = null;
        if (value != null && (scheduleList = value.getScheduleList()) != null) {
            Iterator<T> it = scheduleList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Schedule schedule2 = (Schedule) next;
                if (kotlin.jvm.internal.j.c(schedule2 != null ? schedule2.getId() : null, str2)) {
                    obj = next;
                    break;
                }
            }
            schedule = (Schedule) obj;
        }
        EditSchedule editSchedule = new EditSchedule(str, str2, new ArrayList());
        editSchedule.setScheduleMode(str);
        editSchedule.setId(str2);
        List<Rule> ruleList3 = editSchedule.getRuleList();
        if (ruleList3 != null) {
            ruleList3.clear();
        }
        if (schedule != null && (ruleList = schedule.getRuleList()) != null && (ruleList2 = editSchedule.getRuleList()) != null) {
            ruleList2.addAll(ruleList);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            KasaTRVSyncRuleActivity.INSTANCE.a(activity, getMDeviceIdMD5(), editSchedule);
        }
    }

    private final void Wd(Schedule schedule) {
        List<Rule> ruleList = schedule != null ? schedule.getRuleList() : null;
        if (ruleList == null || ruleList.isEmpty()) {
            getMBinding().f34664k.setText(getString(R.string.add_time));
        } else {
            getMBinding().f34664k.setText(getString(R.string.trv_edit_rules));
        }
        CircleScheduleEditView circleScheduleEditView = getMBinding().f34657b;
        circleScheduleEditView.setOnTimeChanged(new b());
        circleScheduleEditView.setDragAble(false);
        circleScheduleEditView.setEditMode(false);
        circleScheduleEditView.setEnable(false);
        yd(schedule);
    }

    private final void rd() {
        this.mWeekDaySatSunDayStr.addAll(kotlin.collections.r.l(getString(R.string.week_sun), getString(R.string.trv_mon_fri), getString(R.string.week_sat)));
        this.mSingleDayStr.addAll(kotlin.collections.r.l(getString(R.string.week_sun), getString(R.string.week_mon), getString(R.string.week_tue), getString(R.string.week_wed), getString(R.string.week_thu), getString(R.string.week_fri), getString(R.string.week_sat)));
    }

    private final String sd(String mode, int index) {
        if (kotlin.jvm.internal.j.c(mode, SmartControlScheduleInfo.MODE_WEEKDAY_SAT_SUN)) {
            try {
                return this.mWeekDaySatSunDayId.get(index);
            } catch (Exception unused) {
                return Rule.RULE_ID_WEEKDAY_SUN;
            }
        }
        if (!kotlin.jvm.internal.j.c(mode, SmartControlScheduleInfo.MODE_SINGLE_DAY)) {
            return Rule.RULE_ID_EVERYDAY;
        }
        try {
            return this.mSingleDayId.get(index);
        } catch (Exception unused2) {
            return Rule.RULE_ID_SUN;
        }
    }

    private final TRVSmartControlScheduleViewModel td() {
        return (TRVSmartControlScheduleViewModel) this.mViewModel.getValue();
    }

    private final void ud() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (zd0.a.s(activity).h0()) {
                KasaTRVEditRulesActivity.INSTANCE.a(activity, getMDeviceIdMD5(), this.mDayId, this.mMode, this.mSchedule);
                f00.g.w(getMDeviceIdMD5());
            } else {
                SmartModeGuideActivity.wh(activity, "TYPE_FROM_KE100");
                zd0.a.r().M0();
            }
        }
    }

    private final void yd(Schedule schedule) {
        ArrayList arrayList;
        DesiredStates desiredStates;
        DesiredStates desiredStates2;
        Integer targetTemp;
        Integer endMin;
        Integer startMin;
        List<Rule> ruleList;
        DesiredStates desiredStates3;
        if (schedule == null || (ruleList = schedule.getRuleList()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : ruleList) {
                Rule rule = (Rule) obj;
                if ((rule == null || (desiredStates3 = rule.getDesiredStates()) == null) ? false : kotlin.jvm.internal.j.c(desiredStates3.getFrostProtectionOn(), Boolean.FALSE)) {
                    arrayList.add(obj);
                }
            }
        }
        CircleScheduleEditView circleScheduleEditView = getMBinding().f34657b;
        kotlin.jvm.internal.j.g(circleScheduleEditView, "mBinding.circleScheduleEditView");
        circleScheduleEditView.e();
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        oc.a.l(getContext());
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Rule rule2 = (Rule) arrayList.get(i11);
            arrayList2.add(new CircleScheduleEditView.b((rule2 == null || (startMin = rule2.getStartMin()) == null) ? 0 : startMin.intValue(), (rule2 == null || (endMin = rule2.getEndMin()) == null) ? 0 : endMin.intValue(), tr.a.e((rule2 == null || (desiredStates2 = rule2.getDesiredStates()) == null || (targetTemp = desiredStates2.getTargetTemp()) == null) ? 20 : targetTemp.intValue(), (rule2 == null || (desiredStates = rule2.getDesiredStates()) == null) ? null : desiredStates.getTempUnit())));
        }
        circleScheduleEditView.setTimeCirques(arrayList2, -1);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f43355x.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_schedule_rule_clock;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        Bundle arguments = getArguments();
        this.mIndex = arguments != null ? arguments.getInt("KEY_INDEX") : 0;
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("KEY_MODE") : null;
        if (string == null) {
            string = SmartControlScheduleInfo.MODE_EVERYDAY;
        }
        this.mMode = string;
        this.mDayId = sd(string, this.mIndex);
        Bundle arguments3 = getArguments();
        this.mSchedule = (Schedule) (arguments3 != null ? arguments3.getSerializable("KEY_SCHEDULE") : null);
        rd();
        if (kotlin.jvm.internal.j.c(this.mMode, SmartControlScheduleInfo.MODE_EVERYDAY)) {
            getMBinding().f34660e.setVisibility(4);
            getMBinding().f34663i.setVisibility(4);
            getMBinding().f34662g.setText(getString(R.string.schedule_every_day));
        } else {
            getMBinding().f34660e.setVisibility(0);
            getMBinding().f34663i.setVisibility(0);
            getMBinding().f34662g.setText(Gd());
        }
        Wd(this.mSchedule);
        final FragmentScheduleRuleClockBinding mBinding = getMBinding();
        if (!kotlin.jvm.internal.j.c(this.mMode, SmartControlScheduleInfo.MODE_EVERYDAY)) {
            mBinding.f34661f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.u3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaTRVRuleClockFragment.Ad(this.f44087a, mBinding, view);
                }
            });
        }
        LinearLayout linearLayout = mBinding.f34663i;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.v3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaTRVRuleClockFragment.Cd(this.f44098a, view);
                }
            });
        }
        FrameLayout frameLayout = mBinding.f34656a;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.w3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaTRVRuleClockFragment.Dd(this.f44110a, view);
                }
            });
        }
        LinearLayout linearLayout2 = mBinding.f34658c;
        if (linearLayout2 != null) {
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.x3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaTRVRuleClockFragment.Ed(this.f44120a, view);
                }
            });
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: compiled from: KasaTRVRuleClockFragment.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J \u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/KasaTRVRuleClockFragment$b", "Lcom/tplink/iot/widget/trv/CircleScheduleEditView$a;", "", "startTime", "endTime", "i", "touchMode", "Lpf0/j;", "b", "a", "selectedNumber", "e0", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements CircleScheduleEditView.a {
        b() {
        }

        @Override // com.tplink.iot.widget.trv.CircleScheduleEditView.a
        public void e0(int i11) {
        }

        @Override // com.tplink.iot.widget.trv.CircleScheduleEditView.a
        public void a(int i11, int i12, int i13) {
        }

        @Override // com.tplink.iot.widget.trv.CircleScheduleEditView.a
        public void b(int i11, int i12, int i13, int i14) {
        }
    }
}
