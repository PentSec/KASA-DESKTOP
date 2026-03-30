package com.tplink.iot.kasadevices.kasatrv.widget;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.Utils.c1;
import com.tplink.iot.cloud.bean.thing.result.DesiredStates;
import com.tplink.iot.cloud.bean.thing.result.Rule;
import com.tplink.iot.cloud.bean.thing.result.Schedule;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleInfo;
import com.tplink.iot.cloud.bean.thing.result.SmartControlScheduleRules;
import com.tplink.iot.databinding.FragmentScheduleRuleClockBinding;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.trv.CircleScheduleEditView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import pf0.f;

/* JADX INFO: compiled from: KasaTRVRuleClockPreviewFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000245B\u0007¢\u0006\u0004\b1\u00102J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u000e\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001dR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001dR\u0016\u0010(\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010.\u001a\b\u0012\u0004\u0012\u00020,0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\u001dR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00066"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/widget/KasaTRVRuleClockPreviewFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentScheduleRuleClockBinding;", "Lpf0/j;", "qd", "", "ud", "Landroid/view/View;", "view", "Ad", "Lcom/tplink/iot/cloud/bean/thing/result/Schedule;", "schedule", "Dd", "sd", "", "getLayoutId", "initView", "Lcom/tplink/iot/kasadevices/kasatrv/widget/KasaTRVRuleClockPreviewFragment$b;", "callback", "yd", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "i", "Lpf0/f;", "rd", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "mViewModel", "", "", "k", "Ljava/util/List;", "mWeekDaySatSunDayId", "o", "mSingleDayId", "", "p", "mWeekDaySatSunDayStr", "q", "mSingleDayStr", "r", "I", "mIndex", "s", "Ljava/lang/String;", "mMode", "Lcom/tplink/iot/widget/trv/CircleScheduleEditView$b;", "v", "cirquesList", "w", "Lcom/tplink/iot/kasadevices/kasatrv/widget/KasaTRVRuleClockPreviewFragment$b;", "<init>", "()V", "y", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVRuleClockPreviewFragment extends IoTMVVMBaseFragment<FragmentScheduleRuleClockBinding> {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int mIndex;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private b callback;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f44317x = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final f mViewModel = kotlin.b.b(new yf0.a<TRVSmartControlScheduleViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.widget.KasaTRVRuleClockPreviewFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSmartControlScheduleViewModel invoke() {
            KasaTRVRuleClockPreviewFragment kasaTRVRuleClockPreviewFragment = this.this$0;
            return (TRVSmartControlScheduleViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVRuleClockPreviewFragment, new IoTViewModelFactory(kasaTRVRuleClockPreviewFragment, kasaTRVRuleClockPreviewFragment.getMDeviceIdMD5())).get(TRVSmartControlScheduleViewModel.class));
        }
    });

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final List<String> mWeekDaySatSunDayId = r.l(Rule.RULE_ID_WEEKDAY_SUN, Rule.RULE_ID_WEEKDAY, Rule.RULE_ID_WEEKDAY_SAT);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final List<String> mSingleDayId = r.l(Rule.RULE_ID_SUN, Rule.RULE_ID_MON, Rule.RULE_ID_TUE, Rule.RULE_ID_WED, Rule.RULE_ID_THU, Rule.RULE_ID_FRI, Rule.RULE_ID_SAT);

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final List<String> mWeekDaySatSunDayStr = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final List<String> mSingleDayStr = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private String mMode = SmartControlScheduleInfo.MODE_EVERYDAY;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private List<CircleScheduleEditView.b> cirquesList = new ArrayList();

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.widget.KasaTRVRuleClockPreviewFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVRuleClockPreviewFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/widget/KasaTRVRuleClockPreviewFragment$a;", "", "", "deviceIdMD5", "", "page", "Lcom/tplink/iot/kasadevices/kasatrv/widget/KasaTRVRuleClockPreviewFragment;", "a", "KEY_INDEX", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final KasaTRVRuleClockPreviewFragment a(String deviceIdMD5, int page) {
            j.h(deviceIdMD5, "deviceIdMD5");
            KasaTRVRuleClockPreviewFragment kasaTRVRuleClockPreviewFragment = new KasaTRVRuleClockPreviewFragment();
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putInt("KEY_INDEX", page);
            kasaTRVRuleClockPreviewFragment.setArguments(bundle);
            return kasaTRVRuleClockPreviewFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: KasaTRVRuleClockPreviewFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/widget/KasaTRVRuleClockPreviewFragment$b;", "", "", FirebaseAnalytics.Param.INDEX, "Lpf0/j;", "p3", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void p3(int i11);
    }

    private final void Ad(View view) {
        ArrayList arrayList = new ArrayList();
        String str = this.mMode;
        if (j.c(str, SmartControlScheduleInfo.MODE_WEEKDAY_SAT_SUN)) {
            Iterator<T> it = this.mWeekDaySatSunDayStr.iterator();
            while (it.hasNext()) {
                arrayList.add((String) it.next());
            }
        } else if (j.c(str, SmartControlScheduleInfo.MODE_SINGLE_DAY)) {
            Iterator<T> it2 = this.mSingleDayStr.iterator();
            while (it2.hasNext()) {
                arrayList.add((String) it2.next());
            }
        }
        c1 c1Var = new c1(requireActivity(), 1, arrayList);
        c1Var.setAnimationStyle(R.style.popupAnimLeft);
        c1Var.h(getResources().getColor(R.color.color_252525));
        c1Var.g(new c1.d() { // from class: com.tplink.iot.kasadevices.kasatrv.widget.b
            @Override // com.tplink.iot.Utils.c1.d
            public final void a(View view2, int i11) {
                KasaTRVRuleClockPreviewFragment.Cd(this.f44321a, view2, i11);
            }
        });
        c1Var.j(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(KasaTRVRuleClockPreviewFragment this$0, View view, int i11) {
        j.h(this$0, "this$0");
        b bVar = this$0.callback;
        if (bVar != null) {
            bVar.p3(i11);
        }
    }

    private final void Dd(Schedule schedule) {
        CircleScheduleEditView circleScheduleEditView = getMBinding().f34657b;
        circleScheduleEditView.setOnTimeChanged(new c());
        circleScheduleEditView.setDragAble(false);
        circleScheduleEditView.setEnable(true);
        circleScheduleEditView.setEditMode(true);
        sd(schedule);
    }

    public static final /* synthetic */ FragmentScheduleRuleClockBinding kd(KasaTRVRuleClockPreviewFragment kasaTRVRuleClockPreviewFragment) {
        return kasaTRVRuleClockPreviewFragment.getMBinding();
    }

    private final void qd() {
        this.mWeekDaySatSunDayStr.addAll(r.l(getString(R.string.week_sun), getString(R.string.trv_mon_fri), getString(R.string.week_sat)));
        this.mSingleDayStr.addAll(r.l(getString(R.string.week_sun), getString(R.string.week_mon), getString(R.string.week_tue), getString(R.string.week_wed), getString(R.string.week_thu), getString(R.string.week_fri), getString(R.string.week_sat)));
    }

    private final TRVSmartControlScheduleViewModel rd() {
        return (TRVSmartControlScheduleViewModel) this.mViewModel.getValue();
    }

    private final void sd(Schedule schedule) {
        DesiredStates desiredStates;
        DesiredStates desiredStates2;
        Integer targetTemp;
        Integer endMin;
        Integer startMin;
        List<Rule> ruleList = schedule != null ? schedule.getRuleList() : null;
        CircleScheduleEditView circleScheduleEditView = getMBinding().f34657b;
        j.g(circleScheduleEditView, "mBinding.circleScheduleEditView");
        ArrayList arrayList = new ArrayList();
        circleScheduleEditView.e();
        if (ruleList != null) {
            int size = ruleList.size();
            for (int i11 = 0; i11 < size; i11++) {
                Rule rule = ruleList.get(i11);
                arrayList.add(new CircleScheduleEditView.b((rule == null || (startMin = rule.getStartMin()) == null) ? 0 : startMin.intValue(), (rule == null || (endMin = rule.getEndMin()) == null) ? 0 : endMin.intValue(), tr.a.e((rule == null || (desiredStates2 = rule.getDesiredStates()) == null || (targetTemp = desiredStates2.getTargetTemp()) == null) ? 20 : targetTemp.intValue(), (rule == null || (desiredStates = rule.getDesiredStates()) == null) ? null : desiredStates.getTempUnit())));
            }
        }
        this.cirquesList.addAll(arrayList);
        circleScheduleEditView.setTimeCirques(arrayList, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(KasaTRVRuleClockPreviewFragment this$0, FragmentScheduleRuleClockBinding this_run, View view) {
        j.h(this$0, "this$0");
        j.h(this_run, "$this_run");
        LinearLayout ruleSelectLl = this_run.f34661f;
        j.g(ruleSelectLl, "ruleSelectLl");
        this$0.Ad(ruleSelectLl);
    }

    private final CharSequence ud() {
        String str;
        String str2 = this.mMode;
        int iHashCode = str2.hashCode();
        String str3 = "";
        try {
            if (iHashCode == -66800548) {
                if (str2.equals(SmartControlScheduleInfo.MODE_WEEKDAY_SAT_SUN)) {
                    getMBinding().f34660e.setVisibility(0);
                    str = this.mWeekDaySatSunDayStr.get(this.mIndex);
                    str3 = str;
                    return str3;
                }
                getMBinding().f34660e.setVisibility(4);
                return "";
            }
            if (iHashCode != 281966241) {
                if (iHashCode == 913953573 && str2.equals(SmartControlScheduleInfo.MODE_SINGLE_DAY)) {
                    getMBinding().f34660e.setVisibility(0);
                    str = this.mSingleDayStr.get(this.mIndex);
                    str3 = str;
                    return str3;
                }
            } else if (str2.equals(SmartControlScheduleInfo.MODE_EVERYDAY)) {
                getMBinding().f34660e.setVisibility(4);
                String string = getString(R.string.schedule_every_day);
                j.g(string, "{\n                mBindi…_every_day)\n            }");
                return string;
            }
            getMBinding().f34660e.setVisibility(4);
            return "";
        } catch (Exception unused) {
            return str3;
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f44317x.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_schedule_rule_clock;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        String mode;
        List<Schedule> scheduleList;
        Bundle arguments = getArguments();
        this.mIndex = arguments != null ? arguments.getInt("KEY_INDEX") : 0;
        SmartControlScheduleInfo value = rd().C().getValue();
        if (value == null || (mode = value.getMode()) == null) {
            mode = this.mMode;
        }
        this.mMode = mode;
        qd();
        FragmentScheduleRuleClockBinding mBinding = getMBinding();
        mBinding.f34663i.setVisibility(4);
        mBinding.f34658c.setVisibility(8);
        if (j.c(this.mMode, SmartControlScheduleInfo.MODE_EVERYDAY)) {
            getMBinding().f34660e.setVisibility(4);
            getMBinding().f34662g.setText(getString(R.string.schedule_every_day));
        } else {
            getMBinding().f34660e.setVisibility(0);
            getMBinding().f34662g.setText(ud());
        }
        SmartControlScheduleRules value2 = rd().A().getValue();
        Dd((value2 == null || (scheduleList = value2.getScheduleList()) == null) ? null : scheduleList.get(this.mIndex));
        final FragmentScheduleRuleClockBinding mBinding2 = getMBinding();
        if (j.c(this.mMode, SmartControlScheduleInfo.MODE_EVERYDAY)) {
            return;
        }
        mBinding2.f34661f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.widget.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVRuleClockPreviewFragment.td(this.f44319a, mBinding2, view);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void yd(b callback) {
        j.h(callback, "callback");
        this.callback = callback;
    }

    /* JADX INFO: compiled from: KasaTRVRuleClockPreviewFragment.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J \u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/widget/KasaTRVRuleClockPreviewFragment$c", "Lcom/tplink/iot/widget/trv/CircleScheduleEditView$a;", "", "startTime", "endTime", "i", "touchMode", "Lpf0/j;", "b", "a", "selectedNumber", "e0", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements CircleScheduleEditView.a {
        c() {
        }

        @Override // com.tplink.iot.widget.trv.CircleScheduleEditView.a
        public void e0(int i11) {
            KasaTRVRuleClockPreviewFragment.kd(KasaTRVRuleClockPreviewFragment.this).f34657b.M(i11);
            CircleScheduleEditView.b bVar = (CircleScheduleEditView.b) KasaTRVRuleClockPreviewFragment.this.cirquesList.get(i11);
            TextViewPlus textViewPlus = KasaTRVRuleClockPreviewFragment.kd(KasaTRVRuleClockPreviewFragment.this).f34659d;
            textViewPlus.setText(KasaTRVRuleClockPreviewFragment.this.getString(R.string.schedule_detail_description, bVar.c(), y.a(textViewPlus.getContext(), bVar.b()), y.a(textViewPlus.getContext(), bVar.a())));
            if (textViewPlus.getLineCount() < 2) {
                textViewPlus.setGravity(17);
            }
        }

        @Override // com.tplink.iot.widget.trv.CircleScheduleEditView.a
        public void a(int i11, int i12, int i13) {
        }

        @Override // com.tplink.iot.widget.trv.CircleScheduleEditView.a
        public void b(int i11, int i12, int i13, int i14) {
        }
    }
}
