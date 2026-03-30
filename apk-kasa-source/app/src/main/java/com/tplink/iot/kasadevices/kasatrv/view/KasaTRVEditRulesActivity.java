package com.tplink.iot.kasadevices.kasatrv.view;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.cloud.bean.thing.result.DesiredStates;
import com.tplink.iot.cloud.bean.thing.result.EditSchedule;
import com.tplink.iot.cloud.bean.thing.result.Rule;
import com.tplink.iot.cloud.bean.thing.result.Schedule;
import com.tplink.iot.databinding.ActivityKasaTrvEditRulesBinding;
import com.tplink.iot.databinding.ViewKasaTrvCurrentSelectRuleCardBinding;
import com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.iot.widget.trv.CircleScheduleEditView;
import com.tplink.iot.widget.trv.TimeAmPmPickerFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: KasaTRVEditRulesActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 V2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001WB\u0007¢\u0006\u0004\bT\u0010UJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0014J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0014J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0014J\u0006\u0010\u000e\u001a\u00020\u0005J\u0006\u0010\u000f\u001a\u00020\u0005J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0014\u001a\u00020\u0005H\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0003H\u0002J+\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J3\u0010!\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001c\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0017\u001a\u00020\u0003H\u0002¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0003H\u0002J\u0010\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u001fH\u0002J\u0012\u0010'\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002J\u001a\u0010*\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u001f2\b\u0010)\u001a\u0004\u0018\u00010(H\u0002J\u001c\u0010,\u001a\u00020+2\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u0003H\u0002J\b\u0010.\u001a\u00020-H\u0002J\u0012\u0010/\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002J\b\u00100\u001a\u00020\u0005H\u0002R\u0016\u00103\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R\u0018\u0010;\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00102R\u0016\u0010B\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00102R\u0016\u0010E\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u00102R\u0016\u0010M\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u00102R\u001b\u0010S\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R¨\u0006X"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVEditRulesActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvEditRulesBinding;", "", "getLayoutId", "Lpf0/j;", "initData", "", "needSupportActionBar", "initView", "onResume", "setupDataBinding", "subscribeToViewModel", "onDestroy", "di", "fi", "", "dayId", "", "Xh", "Jh", "i", "ii", FirebaseAnalytics.Param.INDEX, "startMin", "endMin", "Yh", "(ILjava/lang/Integer;Ljava/lang/Integer;)V", "fromOrTo", "bi", "chooseMin", "Lcom/tplink/iot/cloud/bean/thing/result/EditSchedule;", "editSchedule", "Kh", "(Ljava/lang/Integer;ILcom/tplink/iot/cloud/bean/thing/result/EditSchedule;I)I", "min", "ci", "edit", "Lh", "Th", "Lcom/tplink/iot/cloud/bean/thing/result/Schedule;", "schedule", "Ih", "Lcom/tplink/iot/cloud/bean/thing/result/Rule;", "Qh", "Lcom/tplink/iot/cloud/bean/thing/result/DesiredStates;", "Ph", "Sh", "Zh", "b", "I", "mCurrentSelectIndex", "c", "Ljava/lang/String;", "mDayId", "d", "mMode", "e", "Lcom/tplink/iot/cloud/bean/thing/result/Schedule;", "mSchedule", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "f", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "g", "mMinControlTemp", "mMaxControlTemp", "k", "Z", "mHasNotSaveRule", "Lio/reactivex/disposables/b;", "o", "Lio/reactivex/disposables/b;", "timerDisposable", "p", "mCurRuleId", "q", "mCurRuleTemp", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "r", "Lpf0/f;", "Rh", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVSmartControlScheduleViewModel;", "mViewModel", "<init>", "()V", "v", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVEditRulesActivity extends IoTMVVMAutoSizeBaseActivity<ActivityKasaTrvEditRulesBinding> {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Schedule mSchedule;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean mHasNotSaveRule;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b timerDisposable;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int mCurRuleId;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int mCurRuleTemp;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f43286s = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int mCurrentSelectIndex = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String mDayId = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mMode = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit = EnumTemperatureUnit.CELSIUS;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mMinControlTemp = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mMaxControlTemp = 30;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSmartControlScheduleViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVEditRulesActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSmartControlScheduleViewModel invoke() {
            KasaTRVEditRulesActivity kasaTRVEditRulesActivity = this.this$0;
            return (TRVSmartControlScheduleViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVEditRulesActivity, new IoTViewModelFactory(kasaTRVEditRulesActivity, kasaTRVEditRulesActivity.getMDeviceIdMD5())).get(TRVSmartControlScheduleViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVEditRulesActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVEditRulesActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J2\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0007R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVEditRulesActivity$a;", "", "Landroid/app/Activity;", "activity", "", "deviceIdMD5", "dayId", RtspHeaders.Values.MODE, "Lcom/tplink/iot/cloud/bean/thing/result/Schedule;", "schedule", "Lpf0/j;", "a", "", "MAX_RULES_NUM", "I", "PARAM_DAY_ID", "Ljava/lang/String;", "PARAM_MODE", "PARAM_SCHEDULE", "PICK_TIME_ERROR_CODE_OVERLAP", "PICK_TIME_ERROR_CROSS_THE_DAY", "PICK_TIME_ERROR_LESS_THAN_ONE_HOUR", "PICK_TIME_VALID", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Activity activity, String deviceIdMD5, String dayId, String mode, Schedule schedule) {
            kotlin.jvm.internal.j.h(activity, "activity");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(dayId, "dayId");
            kotlin.jvm.internal.j.h(mode, "mode");
            Intent intent = new Intent(activity, (Class<?>) KasaTRVEditRulesActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("dayId", dayId);
            intent.putExtra("PARAM_MODE", mode);
            intent.putExtra("PARAM_SCHEDULE", schedule);
            activity.startActivityForResult(intent, 5003);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            Integer startMin;
            Integer startMin2;
            Rule rule = (Rule) t11;
            int iIntValue = 0;
            Integer numValueOf = Integer.valueOf((rule == null || (startMin2 = rule.getStartMin()) == null) ? 0 : startMin2.intValue());
            Rule rule2 = (Rule) t12;
            if (rule2 != null && (startMin = rule2.getStartMin()) != null) {
                iIntValue = startMin.intValue();
            }
            return rf0.b.a(numValueOf, Integer.valueOf(iIntValue));
        }
    }

    /* JADX INFO: compiled from: KasaTRVEditRulesActivity.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J(\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J \u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/KasaTRVEditRulesActivity$c", "Lcom/tplink/iot/widget/trv/CircleScheduleEditView$a;", "", "startTime", "endTime", "i", "touchMode", "Lpf0/j;", "b", "a", "e0", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements CircleScheduleEditView.a {
        c() {
        }

        @Override // com.tplink.iot.widget.trv.CircleScheduleEditView.a
        public void a(int i11, int i12, int i13) {
            List<Rule> ruleList;
            Rule rule;
            KasaTRVEditRulesActivity.this.mCurrentSelectIndex = i13;
            LiveData<EditSchedule> liveDataW = KasaTRVEditRulesActivity.this.Rh().w();
            EditSchedule value = liveDataW != null ? liveDataW.getValue() : null;
            if (value != null && (ruleList = value.getRuleList()) != null && (rule = ruleList.get(i13)) != null) {
                rule.setStartMin(Integer.valueOf(i11));
                rule.setEndMin(Integer.valueOf(i12));
            }
            KasaTRVEditRulesActivity.this.Rh().H(value);
            KasaTRVEditRulesActivity.this.mHasNotSaveRule = true;
        }

        @Override // com.tplink.iot.widget.trv.CircleScheduleEditView.a
        public void b(int i11, int i12, int i13, int i14) {
            KasaTRVEditRulesActivity.this.Yh(i13, Integer.valueOf(i11), Integer.valueOf(i12));
            if (i14 == 0 || i14 == 1) {
                f00.g.E(KasaTRVEditRulesActivity.this.getMDeviceIdMD5());
            } else {
                if (i14 != 2) {
                    return;
                }
                f00.g.F(KasaTRVEditRulesActivity.this.getMDeviceIdMD5());
            }
        }

        @Override // com.tplink.iot.widget.trv.CircleScheduleEditView.a
        public void e0(int i11) {
            KasaTRVEditRulesActivity.this.mCurrentSelectIndex = i11;
            KasaTRVEditRulesActivity.this.ii(i11);
        }
    }

    private final void Ih(EditSchedule editSchedule, Schedule schedule) {
        List listI0;
        List<Rule> ruleList;
        List<Rule> ruleList2;
        DesiredStates desiredStates;
        if (schedule == null || (ruleList2 = schedule.getRuleList()) == null) {
            listI0 = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : ruleList2) {
                Rule rule = (Rule) obj;
                if ((rule == null || (desiredStates = rule.getDesiredStates()) == null) ? false : kotlin.jvm.internal.j.c(desiredStates.getFrostProtectionOn(), Boolean.FALSE)) {
                    arrayList.add(obj);
                }
            }
            listI0 = CollectionsKt___CollectionsKt.i0(arrayList, new b());
        }
        List list = listI0;
        if ((list == null || list.isEmpty()) || (ruleList = editSchedule.getRuleList()) == null) {
            return;
        }
        ruleList.addAll(list);
    }

    private final void Jh() {
        Integer startMin;
        Integer endMin;
        Integer startMin2;
        Integer endMin2;
        Integer endMin3;
        Integer startMin3;
        Integer startMin4;
        Integer endMin4;
        List<Rule> ruleList;
        EditSchedule value = Rh().w().getValue();
        EditSchedule value2 = Rh().w().getValue();
        List<Rule> ruleList2 = value2 != null ? value2.getRuleList() : null;
        List<Rule> list = ruleList2;
        if (list == null || list.isEmpty()) {
            if (ruleList2 == null && value != null) {
                value.setRuleList(new ArrayList());
            }
            if (value != null && (ruleList = value.getRuleList()) != null) {
                ruleList.add(Qh(0, 719));
            }
            this.mCurrentSelectIndex = 0;
            Rh().H(value);
            this.mHasNotSaveRule = true;
            return;
        }
        if (ruleList2.size() == 1) {
            Rule rule = ruleList2.get(0);
            int iIntValue = (rule == null || (endMin4 = rule.getEndMin()) == null) ? 0 : endMin4.intValue();
            if (iIntValue <= 1379) {
                ruleList2.add(Qh(iIntValue + 1, 1439));
                this.mCurrentSelectIndex = 1;
                Rh().H(value);
                this.mHasNotSaveRule = true;
                return;
            }
            Rule rule2 = ruleList2.get(0);
            int iIntValue2 = (rule2 == null || (startMin4 = rule2.getStartMin()) == null) ? 0 : startMin4.intValue();
            if (iIntValue2 >= 60) {
                ruleList2.add(0, Qh(0, iIntValue2 - 1));
                this.mCurrentSelectIndex = 0;
                Rh().H(value);
                this.mHasNotSaveRule = true;
                return;
            }
        }
        int i11 = 0;
        for (Object obj : ruleList2) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.r.r();
            }
            Rule rule3 = (Rule) obj;
            int i13 = this.mCurrentSelectIndex;
            if (i13 == -1) {
                i13 = 0;
            }
            if (i11 > 0) {
                if (i11 > i13) {
                    int iIntValue3 = (rule3 == null || (startMin3 = rule3.getStartMin()) == null) ? 0 : startMin3.intValue();
                    Rule rule4 = ruleList2.get(i11 - 1);
                    int iIntValue4 = (rule4 == null || (endMin3 = rule4.getEndMin()) == null) ? 0 : endMin3.intValue();
                    if (iIntValue3 - iIntValue4 > 60) {
                        ruleList2.add(i11, Qh(iIntValue4 + 1, iIntValue3 - 1));
                        this.mCurrentSelectIndex = i11;
                        Rh().H(Rh().w().getValue());
                        this.mHasNotSaveRule = true;
                        return;
                    }
                }
                if (i11 != ruleList2.size() - 1) {
                    continue;
                } else {
                    int iIntValue5 = (rule3 == null || (endMin2 = rule3.getEndMin()) == null) ? 0 : endMin2.intValue();
                    if (1439 - iIntValue5 >= 60) {
                        ruleList2.add(Qh(iIntValue5 + 1, 1439));
                        this.mCurrentSelectIndex = i12;
                        Rh().H(Rh().w().getValue());
                        this.mHasNotSaveRule = true;
                        return;
                    }
                }
            }
            i11 = i12;
        }
        int i14 = 0;
        for (Object obj2 : ruleList2) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                kotlin.collections.r.r();
            }
            Rule rule5 = (Rule) obj2;
            if (i15 <= ruleList2.size() - 1) {
                if (i14 == 0) {
                    int iIntValue6 = (rule5 == null || (startMin2 = rule5.getStartMin()) == null) ? 0 : startMin2.intValue();
                    if (iIntValue6 >= 60) {
                        ruleList2.add(0, Qh(0, iIntValue6 - 1));
                        this.mCurrentSelectIndex = 0;
                        Rh().H(Rh().w().getValue());
                        this.mHasNotSaveRule = true;
                        return;
                    }
                }
                int iIntValue7 = (rule5 == null || (endMin = rule5.getEndMin()) == null) ? 0 : endMin.intValue();
                Rule rule6 = ruleList2.get(i15);
                int iIntValue8 = (rule6 == null || (startMin = rule6.getStartMin()) == null) ? 0 : startMin.intValue();
                if (iIntValue8 - iIntValue7 > 60) {
                    ruleList2.add(i15, Qh(iIntValue7 + 1, iIntValue8 - 1));
                    this.mCurrentSelectIndex = i15;
                    Rh().H(Rh().w().getValue());
                    this.mHasNotSaveRule = true;
                    return;
                }
            }
            i14 = i15;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Kh(Integer chooseMin, int fromOrTo, EditSchedule editSchedule, int index) {
        int iIntValue;
        List<Rule> ruleList;
        Rule rule;
        Integer startMin;
        List<Rule> ruleList2;
        Rule rule2;
        Integer endMin;
        List<Rule> ruleList3;
        Rule rule3;
        Integer endMin2;
        List<Rule> ruleList4;
        Rule rule4;
        Integer startMin2;
        List<Rule> ruleList5;
        if (chooseMin != null) {
            try {
                iIntValue = chooseMin.intValue();
            } catch (Exception e11) {
                e11.printStackTrace();
                return 1;
            }
        } else {
            iIntValue = 0;
        }
        int size = (editSchedule == null || (ruleList5 = editSchedule.getRuleList()) == null) ? 0 : ruleList5.size();
        if (size == 0) {
            return 1;
        }
        int iIntValue2 = (editSchedule == null || (ruleList4 = editSchedule.getRuleList()) == null || (rule4 = ruleList4.get(index)) == null || (startMin2 = rule4.getStartMin()) == null) ? 0 : startMin2.intValue();
        int iIntValue3 = (editSchedule == null || (ruleList3 = editSchedule.getRuleList()) == null || (rule3 = ruleList3.get(index)) == null || (endMin2 = rule3.getEndMin()) == null) ? 0 : endMin2.intValue();
        if (fromOrTo == 0) {
            if (iIntValue > iIntValue3) {
                return 3;
            }
            if (index != 0) {
                if (iIntValue <= ((editSchedule == null || (ruleList2 = editSchedule.getRuleList()) == null || (rule2 = ruleList2.get(index - 1)) == null || (endMin = rule2.getEndMin()) == null) ? 0 : endMin.intValue())) {
                    return 1;
                }
            }
            if (iIntValue3 - iIntValue < 59) {
                return 2;
            }
        } else {
            if (iIntValue < iIntValue2) {
                return 3;
            }
            if (index != size - 1) {
                if (iIntValue >= ((editSchedule == null || (ruleList = editSchedule.getRuleList()) == null || (rule = ruleList.get(index + 1)) == null || (startMin = rule.getStartMin()) == null) ? 0 : startMin.intValue())) {
                    return 1;
                }
            }
            if (iIntValue - iIntValue2 < 59) {
                return 2;
            }
        }
        return 0;
    }

    private final void Lh(final EditSchedule editSchedule) {
        ze0.a aVarU = Rh().s(editSchedule).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVEditRulesActivity$editScheduleRule$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.b0
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVEditRulesActivity.Mh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.c0
            @Override // df0.a
            public final void run() {
                KasaTRVEditRulesActivity.Nh(this.f43651a, editSchedule);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVEditRulesActivity$editScheduleRule$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.d0
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVEditRulesActivity.Oh(lVar2, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Mh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nh(KasaTRVEditRulesActivity this$0, EditSchedule edit) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(edit, "$edit");
        f00.g.D(this$0.getMDeviceIdMD5(), edit);
        Intent intent = new Intent();
        intent.putExtra("PARAM_RULE_CHANGE", true);
        this$0.setResult(-1, intent);
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Oh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final DesiredStates Ph() {
        return new DesiredStates(Boolean.FALSE, 20, DesiredStates.TEMP_UNIT_CELSIUS);
    }

    private final Rule Qh(int startMin, int endMin) {
        return new Rule(Integer.valueOf(startMin), Integer.valueOf(endMin), Ph());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TRVSmartControlScheduleViewModel Rh() {
        return (TRVSmartControlScheduleViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Sh(EditSchedule editSchedule) {
        Integer startMin;
        DesiredStates desiredStates;
        DesiredStates desiredStates2;
        Integer targetTemp;
        Integer endMin;
        Integer startMin2;
        List<Rule> ruleList = editSchedule != null ? editSchedule.getRuleList() : null;
        CircleScheduleEditView circleScheduleEditView = ((ActivityKasaTrvEditRulesBinding) getMBinding()).f27659b;
        kotlin.jvm.internal.j.g(circleScheduleEditView, "mBinding.circleScheduleEditView");
        circleScheduleEditView.e();
        if (ruleList == null || ruleList.isEmpty()) {
            ((ActivityKasaTrvEditRulesBinding) getMBinding()).f27661d.setVisibility(8);
            ((ActivityKasaTrvEditRulesBinding) getMBinding()).f27660c.getRoot().setVisibility(8);
            return;
        }
        ((ActivityKasaTrvEditRulesBinding) getMBinding()).f27661d.setVisibility(0);
        ((ActivityKasaTrvEditRulesBinding) getMBinding()).f27660c.getRoot().setVisibility(0);
        ArrayList arrayList = new ArrayList();
        int iL = oc.a.l(this);
        int size = ruleList.size();
        int i11 = -1;
        for (int i12 = 0; i12 < size; i12++) {
            Rule rule = ruleList.get(i12);
            int iIntValue = (rule == null || (startMin2 = rule.getStartMin()) == null) ? 0 : startMin2.intValue();
            int iIntValue2 = (rule == null || (endMin = rule.getEndMin()) == null) ? 0 : endMin.intValue();
            arrayList.add(new CircleScheduleEditView.b(iIntValue, iIntValue2, tr.a.e((rule == null || (desiredStates2 = rule.getDesiredStates()) == null || (targetTemp = desiredStates2.getTargetTemp()) == null) ? 20 : targetTemp.intValue(), (rule == null || (desiredStates = rule.getDesiredStates()) == null) ? null : desiredStates.getTempUnit())));
            int i13 = this.mCurrentSelectIndex;
            if (i13 != -1) {
                circleScheduleEditView.M(i13);
                i11 = this.mCurrentSelectIndex;
            } else if (iIntValue <= iL && iL <= iIntValue2) {
                circleScheduleEditView.M(i12);
                i11 = i12;
            }
        }
        if (i11 == -1) {
            int size2 = ruleList.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size2) {
                    i14 = -1;
                    break;
                }
                Rule rule2 = ruleList.get(i14);
                if (((rule2 == null || (startMin = rule2.getStartMin()) == null) ? 0 : startMin.intValue()) > iL) {
                    break;
                } else {
                    i14++;
                }
            }
            i11 = i14 != -1 ? i14 : 0;
        }
        this.mCurrentSelectIndex = i11;
        circleScheduleEditView.setTimeCirques(arrayList, i11);
        ii(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Th(EditSchedule editSchedule) {
        if (com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.a.e(editSchedule != null ? editSchedule.getRuleList() : null)) {
            ((ActivityKasaTrvEditRulesBinding) getMBinding()).f27663f.setVisibility(8);
            ((ActivityKasaTrvEditRulesBinding) getMBinding()).f27658a.setVisibility(8);
        } else {
            ((ActivityKasaTrvEditRulesBinding) getMBinding()).f27663f.setVisibility(0);
            ((ActivityKasaTrvEditRulesBinding) getMBinding()).f27658a.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Uh(KasaTRVEditRulesActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.mHasNotSaveRule) {
            this$0.Zh();
        } else {
            this$0.fi();
            this$0.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Vh(KasaTRVEditRulesActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        EditSchedule value = this$0.Rh().w().getValue();
        if (value != null) {
            this$0.Lh(value);
        }
        this$0.fi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Wh(KasaTRVEditRulesActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        EditSchedule value = this$0.Rh().w().getValue();
        List<Rule> ruleList = value != null ? value.getRuleList() : null;
        List<Rule> list = ruleList;
        if ((list == null || list.isEmpty()) || ruleList.size() < 6) {
            if (!com.tplink.hellotp.features.device.devicelisttapo.item.thermostat.a.f(ruleList)) {
                Toast.makeText(this$0, this$0.getString(R.string.trv_edit_rule_error_tip1), 0).show();
                return;
            } else {
                this$0.Jh();
                f00.g.v(this$0.getMDeviceIdMD5());
                return;
            }
        }
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String string = this$0.getString(R.string.trv_edit_rule_error_tip2);
        kotlin.jvm.internal.j.g(string, "getString(R.string.trv_edit_rule_error_tip2)");
        String str = String.format(string, Arrays.copyOf(new Object[]{"6"}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        Toast.makeText(this$0, str, 0).show();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (r2.equals(com.tplink.iot.cloud.bean.thing.result.Rule.RULE_ID_SAT) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        if (r2.equals(com.tplink.iot.cloud.bean.thing.result.Rule.RULE_ID_WEEKDAY_SAT) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        if (r2.equals(com.tplink.iot.cloud.bean.thing.result.Rule.RULE_ID_WEEKDAY_SUN) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008f, code lost:
    
        if (r2.equals(com.tplink.iot.cloud.bean.thing.result.Rule.RULE_ID_SUN) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        return getString(com.tplink.kasa_android.R.string.week_sat);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return getString(com.tplink.kasa_android.R.string.week_sun);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.CharSequence Xh(java.lang.String r2) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVEditRulesActivity.Xh(java.lang.String):java.lang.CharSequence");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void Yh(int index, Integer startMin, Integer endMin) {
        ViewKasaTrvCurrentSelectRuleCardBinding viewKasaTrvCurrentSelectRuleCardBinding = ((ActivityKasaTrvEditRulesBinding) getMBinding()).f27660c;
        viewKasaTrvCurrentSelectRuleCardBinding.f38727c.setText(String.valueOf(ci(startMin != null ? startMin.intValue() : 0)));
        viewKasaTrvCurrentSelectRuleCardBinding.f38731g.setText(String.valueOf(ci((endMin != null ? endMin.intValue() : 0) + 1)));
    }

    private final void Zh() {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).t(getString(R.string.mode_not_save_confirm_dialog_title)).j(getString(R.string.mode_not_save_confirm_dialog_msg)).l(R.string.common_cancel, R.color.common_iot_main_blue, null).o(R.string.trv_leave, R.color.common_iot_light_black, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.kasadevices.kasatrv.view.a0
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                KasaTRVEditRulesActivity.ai(this.f43524a, view);
            }
        }).g(8, 8).setCancelable(false).c(false).create();
        kotlin.jvm.internal.j.g(tPMaterialDialogV2Create, "Builder(this)\n          …se)\n            .create()");
        tPMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ai(KasaTRVEditRulesActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    private final void bi(int i11, int i12) {
        Integer endMin;
        Integer startMin;
        List<Rule> ruleList;
        d dVar = new d(i12);
        try {
            LiveData<EditSchedule> liveDataW = Rh().w();
            Rule rule = null;
            EditSchedule value = liveDataW != null ? liveDataW.getValue() : null;
            if (value != null && (ruleList = value.getRuleList()) != null) {
                rule = ruleList.get(i12);
            }
            int iIntValue = 0;
            if (i11 != 0) {
                if (rule != null && (endMin = rule.getEndMin()) != null) {
                    iIntValue = endMin.intValue();
                }
                iIntValue = (iIntValue + 1) % 1440;
            } else if (rule != null && (startMin = rule.getStartMin()) != null) {
                iIntValue = startMin.intValue();
            }
            TimeAmPmPickerFragment timeAmPmPickerFragmentB = TimeAmPmPickerFragment.Companion.b(TimeAmPmPickerFragment.INSTANCE, iIntValue, i11, 0, 4, null);
            timeAmPmPickerFragmentB.ud(dVar);
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.j.g(supportFragmentManager, "supportFragmentManager");
            timeAmPmPickerFragmentB.yd(supportFragmentManager);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private final String ci(int min) {
        String strA = com.tplink.libbaseui.base.utils.y.a(this, min);
        kotlin.jvm.internal.j.g(strA, "get12And24hourTimeStr(th…RVEditRulesActivity, min)");
        return strA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ei(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void ii(final int i11) {
        DesiredStates desiredStates;
        Integer targetTemp;
        List<Rule> ruleList;
        DesiredStates desiredStates2;
        Integer targetTemp2;
        Integer endMin;
        List<Rule> ruleList2;
        LiveData<EditSchedule> liveDataW = Rh().w();
        final Rule rule = null;
        EditSchedule value = liveDataW != null ? liveDataW.getValue() : null;
        Rule rule2 = (value == null || (ruleList2 = value.getRuleList()) == null) ? null : ruleList2.get(i11);
        ViewKasaTrvCurrentSelectRuleCardBinding viewKasaTrvCurrentSelectRuleCardBinding = ((ActivityKasaTrvEditRulesBinding) getMBinding()).f27660c;
        Yh(i11, rule2 != null ? rule2.getStartMin() : null, rule2 != null ? rule2.getEndMin() : null);
        int iIntValue = 0;
        if (((rule2 == null || (endMin = rule2.getEndMin()) == null) ? 0 : endMin.intValue()) + 1 == 1440) {
            viewKasaTrvCurrentSelectRuleCardBinding.f38731g.setTextColor(ContextCompat.getColor(this, R.color.color_7C7C7C));
        } else {
            viewKasaTrvCurrentSelectRuleCardBinding.f38731g.setTextColor(ContextCompat.getColor(this, R.color.color_00D1B2));
        }
        viewKasaTrvCurrentSelectRuleCardBinding.f38727c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVEditRulesActivity.ji(this.f43878a, i11, view);
            }
        });
        viewKasaTrvCurrentSelectRuleCardBinding.f38731g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVEditRulesActivity.ki(this.f43891a, i11, view);
            }
        });
        if (rule2 != null && (desiredStates2 = rule2.getDesiredStates()) != null && (targetTemp2 = desiredStates2.getTargetTemp()) != null) {
            int iIntValue2 = targetTemp2.intValue();
            DesiredStates desiredStates3 = rule2.getDesiredStates();
            String string = kotlin.jvm.internal.j.c(desiredStates3 != null ? desiredStates3.getTempUnit() : null, DesiredStates.TEMP_UNIT_CELSIUS) ? getString(R.string.trv_celsius_unit) : getString(R.string.trv_fahrenheit_unit);
            kotlin.jvm.internal.j.g(string, "if (rule?.desiredStates?…t_unit)\n                }");
            TextViewPlus textViewPlus = viewKasaTrvCurrentSelectRuleCardBinding.f38730f;
            if (textViewPlus != null) {
                kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
                String string2 = getString(R.string.trv_two_string);
                kotlin.jvm.internal.j.g(string2, "getString(R.string.trv_two_string)");
                String str = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(iIntValue2), string}, 2));
                kotlin.jvm.internal.j.g(str, "format(format, *args)");
                textViewPlus.setText(str);
            }
        }
        final EditSchedule value2 = Rh().w().getValue();
        if (value2 != null && (ruleList = value2.getRuleList()) != null) {
            rule = ruleList.get(i11);
        }
        this.mCurRuleId = i11;
        if (rule != null && (desiredStates = rule.getDesiredStates()) != null && (targetTemp = desiredStates.getTargetTemp()) != null) {
            iIntValue = targetTemp.intValue();
        }
        this.mCurRuleTemp = iIntValue;
        ImageView imageView = viewKasaTrvCurrentSelectRuleCardBinding.f38725a;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaTRVEditRulesActivity.li(rule, this, value2, view);
                }
            });
        }
        ImageView imageView2 = viewKasaTrvCurrentSelectRuleCardBinding.f38728d;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaTRVEditRulesActivity.mi(rule, this, value2, view);
                }
            });
        }
        viewKasaTrvCurrentSelectRuleCardBinding.f38726b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVEditRulesActivity.ni(this.f43926a, i11, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ji(KasaTRVEditRulesActivity this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.bi(0, i11);
        f00.g.B(this$0.getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ki(KasaTRVEditRulesActivity this$0, int i11, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.bi(1, i11);
        f00.g.B(this$0.getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void li(Rule rule, KasaTRVEditRulesActivity this$0, EditSchedule editSchedule, View view) {
        int iIntValue;
        DesiredStates desiredStates;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Integer targetTemp = (rule == null || (desiredStates = rule.getDesiredStates()) == null) ? null : desiredStates.getTargetTemp();
        if (targetTemp == null || (iIntValue = targetTemp.intValue()) <= this$0.mMinControlTemp) {
            return;
        }
        DesiredStates desiredStates2 = rule != null ? rule.getDesiredStates() : null;
        if (desiredStates2 != null) {
            desiredStates2.setTargetTemp(Integer.valueOf(iIntValue - 1));
        }
        this$0.Rh().H(editSchedule);
        this$0.mHasNotSaveRule = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mi(Rule rule, KasaTRVEditRulesActivity this$0, EditSchedule editSchedule, View view) {
        int iIntValue;
        DesiredStates desiredStates;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Integer targetTemp = (rule == null || (desiredStates = rule.getDesiredStates()) == null) ? null : desiredStates.getTargetTemp();
        if (targetTemp == null || (iIntValue = targetTemp.intValue()) >= this$0.mMaxControlTemp) {
            return;
        }
        DesiredStates desiredStates2 = rule != null ? rule.getDesiredStates() : null;
        if (desiredStates2 != null) {
            desiredStates2.setTargetTemp(Integer.valueOf(iIntValue + 1));
        }
        this$0.mCurRuleTemp = iIntValue + 1;
        this$0.Rh().H(editSchedule);
        this$0.mHasNotSaveRule = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ni(KasaTRVEditRulesActivity this$0, int i11, View view) {
        List<Rule> ruleList;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        try {
            EditSchedule value = this$0.Rh().w().getValue();
            if (value != null && (ruleList = value.getRuleList()) != null) {
                ruleList.remove(i11);
            }
            this$0.mCurrentSelectIndex = -1;
            this$0.Rh().H(value);
            this$0.mHasNotSaveRule = true;
            f00.g.x(this$0.getMDeviceIdMD5());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f43286s.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f43286s;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    public final void di() {
        fi();
        ze0.q<Long> qVarC0 = ze0.q.c0(0L, 2L, TimeUnit.SECONDS);
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVEditRulesActivity$startRefreshTimer$1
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
                f00.g.A(this.this$0.getMDeviceIdMD5(), this.this$0.mCurRuleId, this.this$0.mCurRuleTemp);
            }
        };
        this.timerDisposable = qVarC0.M0(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.y
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVEditRulesActivity.ei(lVar, obj);
            }
        });
    }

    public final void fi() {
        io.reactivex.disposables.b bVar = this.timerDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_kasa_trv_edit_rules;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        setMDeviceIdMD5(stringExtra);
        Intent intent2 = getIntent();
        String stringExtra2 = intent2 != null ? intent2.getStringExtra("dayId") : null;
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.mDayId = stringExtra2;
        Intent intent3 = getIntent();
        String stringExtra3 = intent3 != null ? intent3.getStringExtra("PARAM_MODE") : null;
        this.mMode = stringExtra3 != null ? stringExtra3 : "";
        Intent intent4 = getIntent();
        this.mSchedule = (Schedule) (intent4 != null ? intent4.getSerializableExtra("PARAM_SCHEDULE") : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_edit_rules);
        EditSchedule editSchedule = new EditSchedule(this.mMode, this.mDayId, new ArrayList());
        Ih(editSchedule, this.mSchedule);
        Rh().H(editSchedule);
        ActivityKasaTrvEditRulesBinding activityKasaTrvEditRulesBinding = (ActivityKasaTrvEditRulesBinding) getMBinding();
        activityKasaTrvEditRulesBinding.f27662e.setText(Xh(this.mDayId));
        activityKasaTrvEditRulesBinding.f27664g.f38327a.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVEditRulesActivity.Uh(this.f43938a, view);
            }
        });
        activityKasaTrvEditRulesBinding.f27664g.f38328b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVEditRulesActivity.Vh(this.f43949a, view);
            }
        });
        activityKasaTrvEditRulesBinding.f27658a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVEditRulesActivity.Wh(this.f44139a, view);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity
    protected boolean needSupportActionBar() {
        return false;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        com.tplink.iot.Utils.extension.l.j();
        fi();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        di();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityKasaTrvEditRulesBinding activityKasaTrvEditRulesBinding = (ActivityKasaTrvEditRulesBinding) getMBinding();
        activityKasaTrvEditRulesBinding.setVariable(BR.f785vm, Rh());
        CircleScheduleEditView circleScheduleEditView = activityKasaTrvEditRulesBinding.f27659b;
        circleScheduleEditView.setRefreshOnCirqueChanged(true);
        circleScheduleEditView.setOnTimeChanged(new c());
        circleScheduleEditView.setDragAble(true);
        circleScheduleEditView.setEditMode(true);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<EditSchedule> liveDataW = Rh().w();
        final yf0.l<EditSchedule, pf0.j> lVar = new yf0.l<EditSchedule, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVEditRulesActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(EditSchedule editSchedule) {
                invoke2(editSchedule);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(EditSchedule editSchedule) {
                KasaTRVEditRulesActivity.this.Sh(editSchedule);
                KasaTRVEditRulesActivity.this.Th(editSchedule);
            }
        };
        liveDataW.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVEditRulesActivity.gi(lVar, obj);
            }
        });
        LiveData<IoTSubDevice> liveDataG = Rh().G();
        final yf0.l<IoTSubDevice, pf0.j> lVar2 = new yf0.l<IoTSubDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVEditRulesActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTSubDevice ioTSubDevice) {
                invoke2(ioTSubDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTSubDevice ioTSubDevice) {
                if (ioTSubDevice != null) {
                    KasaTRVEditRulesActivity kasaTRVEditRulesActivity = KasaTRVEditRulesActivity.this;
                    kasaTRVEditRulesActivity.mMinControlTemp = ioTSubDevice.getMinControlTemp();
                    kasaTRVEditRulesActivity.mMaxControlTemp = ioTSubDevice.getMaxControlTemp();
                    EnumTemperatureUnit enumTempUnit = ioTSubDevice.getEnumTempUnit();
                    kotlin.jvm.internal.j.g(enumTempUnit, "it.enumTempUnit");
                    kasaTRVEditRulesActivity.mTempUnit = enumTempUnit;
                }
            }
        };
        liveDataG.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVEditRulesActivity.hi(lVar2, obj);
            }
        });
    }

    /* JADX INFO: compiled from: KasaTRVEditRulesActivity.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J!\u0010\u0007\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/KasaTRVEditRulesActivity$d", "Lcom/tplink/iot/widget/trv/TimeAmPmPickerFragment$b;", "Lpf0/j;", "onCancel", "", "chooseMin", "fromOrTo", "b", "(Ljava/lang/Integer;I)V", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TimeAmPmPickerFragment.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f43289b;

        d(int i11) {
            this.f43289b = i11;
        }

        @Override // com.tplink.iot.widget.trv.TimeAmPmPickerFragment.b
        public boolean a() {
            return true;
        }

        @Override // com.tplink.iot.widget.trv.TimeAmPmPickerFragment.b
        public void b(Integer chooseMin, int fromOrTo) {
            int iIntValue;
            Rule rule;
            LiveData<EditSchedule> liveDataW = KasaTRVEditRulesActivity.this.Rh().w();
            EditSchedule value = liveDataW != null ? liveDataW.getValue() : null;
            if (fromOrTo == 0) {
                iIntValue = chooseMin != null ? chooseMin.intValue() : 0;
            } else {
                iIntValue = ((chooseMin != null ? chooseMin.intValue() : 1) + 1439) % 1440;
            }
            int iKh = KasaTRVEditRulesActivity.this.Kh(Integer.valueOf(iIntValue), fromOrTo, value, KasaTRVEditRulesActivity.this.mCurrentSelectIndex);
            if (iKh != 0) {
                if (iKh == 1) {
                    Toast.makeText(KasaTRVEditRulesActivity.this.getApplicationContext(), KasaTRVEditRulesActivity.this.getString(R.string.set_time_conflict_remind), 0).show();
                    return;
                } else if (iKh == 2) {
                    Toast.makeText(KasaTRVEditRulesActivity.this.getApplicationContext(), KasaTRVEditRulesActivity.this.getString(R.string.routine_time_at_least_one_hour), 0).show();
                    return;
                } else {
                    if (iKh != 3) {
                        return;
                    }
                    Toast.makeText(KasaTRVEditRulesActivity.this.getApplicationContext(), KasaTRVEditRulesActivity.this.getString(R.string.trv_edit_rule_error_cross_the_day_tip), 0).show();
                    return;
                }
            }
            if (value != null) {
                try {
                    List<Rule> ruleList = value.getRuleList();
                    if (ruleList != null && (rule = ruleList.get(this.f43289b)) != null) {
                        if (fromOrTo == 0) {
                            rule.setStartMin(Integer.valueOf(iIntValue));
                        } else {
                            rule.setEndMin(Integer.valueOf(iIntValue));
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return;
                }
            }
            KasaTRVEditRulesActivity.this.Rh().H(value);
            KasaTRVEditRulesActivity.this.mHasNotSaveRule = true;
        }

        @Override // com.tplink.iot.widget.trv.TimeAmPmPickerFragment.b
        public void onCancel() {
        }
    }
}
