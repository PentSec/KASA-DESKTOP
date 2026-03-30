package com.tplink.iot.robot.setting.view.report;

import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.databinding.ActivityRobotReportDetailBinding;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotReportViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.robot.widget.j;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecord;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanErrorType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanModeType;
import com.tplink.libtprobotmapcommon.model.RobotMapViewLayoutParams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.s;
import kotlin.jvm.internal.p;
import kotlin.text.StringsKt__StringsKt;
import ua0.h;
import yf0.l;

/* JADX INFO: compiled from: RobotReportDetailActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001e2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\u001fB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u0007H\u0014J\b\u0010\u000e\u001a\u00020\u0007H\u0014J\b\u0010\u000f\u001a\u00020\u0007H\u0014J\u0012\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000bR\u0016\u0010\t\u001a\u00020\u00058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006 "}, d2 = {"Lcom/tplink/iot/robot/setting/view/report/RobotReportDetailActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotReportDetailBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotReportViewModel;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecord;", "record", "Lpf0/j;", "qh", "cleanRecord", "uh", "", "getLayoutId", "initData", "initView", "initDataBinding", "Landroid/view/View;", "v", "onClick", "value", "", "ph", "e", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecord;", "Lcom/tplink/iot/robot/widget/j;", "f", "Lcom/tplink/iot/robot/widget/j;", "popupWindow", "<init>", "()V", "i", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotReportDetailActivity extends RobotBaseSettingsActivity<ActivityRobotReportDetailBinding, RobotReportViewModel> implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private CleanRecord cleanRecord;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private j popupWindow;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f48240g = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.report.RobotReportDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotReportDetailActivity.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/robot/setting/view/report/RobotReportDetailActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecord;", "cleanRecord", "Lpf0/j;", "a", "KEY_RECORD", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5, CleanRecord cleanRecord) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            kotlin.jvm.internal.j.h(cleanRecord, "cleanRecord");
            Intent intent = new Intent(context, (Class<?>) RobotReportDetailActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("KEY_RECORD", cleanRecord);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotReportDetailActivity.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/robot/setting/view/report/RobotReportDetailActivity$b", "Lua0/h;", "Landroid/graphics/Point;", "showPos", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotCleanErrorType;", "errorList", "Lpf0/j;", "ya", "i5", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements h {
        b() {
        }

        @Override // ua0.h
        public void i5() {
            j jVar = RobotReportDetailActivity.this.popupWindow;
            if (jVar != null) {
                jVar.dismiss();
            }
            RobotReportDetailActivity.this.popupWindow = null;
        }

        @Override // ua0.h
        public void ya(Point showPos, List<? extends RobotCleanErrorType> errorList) {
            kotlin.jvm.internal.j.h(showPos, "showPos");
            kotlin.jvm.internal.j.h(errorList, "errorList");
            List<? extends RobotCleanErrorType> list = errorList;
            ArrayList arrayList = new ArrayList(s.s(list, 10));
            for (RobotCleanErrorType robotCleanErrorType : list) {
                arrayList.add("这里需要依据异常类型，匹配异常文案...");
            }
            j jVar = RobotReportDetailActivity.this.popupWindow;
            if (jVar != null) {
                jVar.dismiss();
            }
            RobotReportDetailActivity robotReportDetailActivity = RobotReportDetailActivity.this;
            j jVar2 = new j(RobotReportDetailActivity.this, arrayList);
            jVar2.a(RobotReportDetailActivity.lh(RobotReportDetailActivity.this).f29350g, showPos.x, showPos.y);
            robotReportDetailActivity.popupWindow = jVar2;
        }
    }

    /* JADX INFO: compiled from: RobotReportDetailActivity.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/setting/view/report/RobotReportDetailActivity$c", "Lua0/e;", "", "mapNotEmpty", "mapRoomFlag", "Lpf0/j;", "v3", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements ua0.e {
        c() {
        }

        @Override // ua0.e
        public void v3(boolean z11, boolean z12) {
            RobotReportDetailActivity.nh(RobotReportDetailActivity.this).L1(z11);
        }
    }

    public RobotReportDetailActivity() {
        super(RobotReportViewModel.class);
    }

    public static final /* synthetic */ ActivityRobotReportDetailBinding lh(RobotReportDetailActivity robotReportDetailActivity) {
        return robotReportDetailActivity.eh();
    }

    public static final /* synthetic */ RobotReportViewModel nh(RobotReportDetailActivity robotReportDetailActivity) {
        return robotReportDetailActivity.gh();
    }

    private final void qh(CleanRecord cleanRecord) {
        String str;
        String str2;
        SpannableString spannableString;
        ActivityRobotReportDetailBinding activityRobotReportDetailBindingEh = eh();
        com.tplink.iot.view.quicksetup.base.j.P(this, activityRobotReportDetailBindingEh.f29351i);
        AppCompatTextView appCompatTextView = activityRobotReportDetailBindingEh.f29362z;
        int taskType = cleanRecord.getTaskType();
        int value = RobotCleanModeType.StandardType.INSTANCE.getValue();
        int i11 = R.string.robot_everywhere_cleaning;
        if (taskType != value) {
            if (taskType == RobotCleanModeType.PoseType.INSTANCE.getValue() || taskType == RobotCleanModeType.WallType.INSTANCE.getValue()) {
                i11 = R.string.robot_spot_cleaning;
            } else if (taskType == RobotCleanModeType.RoomType.INSTANCE.getValue()) {
                i11 = R.string.robot_room_cleaning;
            } else if (taskType == RobotCleanModeType.CustomType.INSTANCE.getValue()) {
                i11 = R.string.robot_custom_cleaning2;
            } else if (taskType == RobotCleanModeType.AreaType.INSTANCE.getValue()) {
                i11 = R.string.robot_zone_cleaning;
            }
        }
        appCompatTextView.setText(getString(i11));
        eh().d(Integer.valueOf(cleanRecord.getError()));
        activityRobotReportDetailBindingEh.f29356r.setText(e00.a.a(this, cleanRecord.getTimestamp() * 1000));
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.text_size_16);
        String strPh = ph((int) RobotUtils.f48893a.d(Integer.valueOf(cleanRecord.getCleanArea()), Integer.valueOf(cleanRecord.getAreaUnit())));
        String string = getString(cleanRecord.getAreaUnit() == 1 ? R.string.unit_square_feet : R.string.unit_square_meter);
        kotlin.jvm.internal.j.g(string, "if (record.areaUnit == 1…string.unit_square_meter)");
        String str3 = strPh + ' ' + string;
        AppCompatTextView appCompatTextView2 = activityRobotReportDetailBindingEh.f29354p;
        SpannableString spannableString2 = new SpannableString(str3);
        try {
            Result.Companion companion = Result.INSTANCE;
            spannableString2.setSpan(new AbsoluteSizeSpan(dimensionPixelSize), strPh.length(), str3.length(), 17);
            Result.m139constructorimpl(pf0.j.f86523a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m139constructorimpl(pf0.g.a(th2));
        }
        appCompatTextView2.setText(spannableString2);
        int cleanTime = cleanRecord.getCleanTime() / 60;
        int cleanTime2 = cleanRecord.getCleanTime() % 60;
        String string2 = getString(R.string.unit_hours);
        kotlin.jvm.internal.j.g(string2, "getString(R.string.unit_hours)");
        String string3 = getString(R.string.unit_minutes2);
        kotlin.jvm.internal.j.g(string3, "getString(R.string.unit_minutes2)");
        if (cleanTime == 0) {
            str = ph(cleanTime2) + ' ' + string3;
        } else {
            str = cleanTime2 + ' ' + string3;
        }
        if (cleanTime == 0) {
            str2 = "";
        } else {
            str2 = cleanTime + ' ' + string2;
        }
        String string4 = StringsKt__StringsKt.F0(str2 + ' ' + str).toString();
        AppCompatTextView appCompatTextView3 = activityRobotReportDetailBindingEh.A;
        SpannableString spannableString3 = new SpannableString(string4);
        if (str2.length() > 0) {
            spannableString = spannableString3;
            int iQ = StringsKt__StringsKt.Q(string4, string2, 0, false, 6, null);
            try {
                spannableString.setSpan(new AbsoluteSizeSpan(dimensionPixelSize), iQ, string2.length() + iQ, 17);
                Result.m139constructorimpl(pf0.j.f86523a);
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m139constructorimpl(pf0.g.a(th3));
            }
        } else {
            spannableString = spannableString3;
        }
        int iQ2 = StringsKt__StringsKt.Q(string4, string3, 0, false, 6, null);
        try {
            spannableString.setSpan(new AbsoluteSizeSpan(dimensionPixelSize), iQ2, string3.length() + iQ2, 17);
            Result.m139constructorimpl(pf0.j.f86523a);
        } catch (Throwable th4) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m139constructorimpl(pf0.g.a(th4));
        }
        appCompatTextView3.setText(spannableString);
        switch (cleanRecord.getStartType()) {
            case 0:
                activityRobotReportDetailBindingEh.f29346c.setBackgroundResource(R.drawable.ic_robot_started_with_button);
                activityRobotReportDetailBindingEh.f29361y.setText(getString(R.string.robot_started_via_button));
                break;
            case 1:
                activityRobotReportDetailBindingEh.f29346c.setBackgroundResource(R.drawable.ic_robot_started_with_app);
                activityRobotReportDetailBindingEh.f29361y.setText(getString(R.string.robot_started_via_app));
                break;
            case 2:
                activityRobotReportDetailBindingEh.f29346c.setBackgroundResource(R.drawable.ic_robot_started_with_alexa);
                activityRobotReportDetailBindingEh.f29361y.setText(getString(R.string.robot_started_with_alexa));
                break;
            case 3:
                activityRobotReportDetailBindingEh.f29346c.setBackgroundResource(R.drawable.ic_robot_started_with_alexa);
                activityRobotReportDetailBindingEh.f29361y.setText(getString(R.string.robot_started_with_google_assistant));
                break;
            case 4:
                activityRobotReportDetailBindingEh.f29346c.setBackgroundResource(R.drawable.ic_robot_started_with_schedule);
                activityRobotReportDetailBindingEh.f29361y.setText(getString(R.string.robot_started_via_schedule));
                break;
            case 5:
                activityRobotReportDetailBindingEh.f29346c.setBackgroundResource(R.drawable.ic_robot_started_with_schedule);
                activityRobotReportDetailBindingEh.f29361y.setText(getString(R.string.robot_started_via_smart_action));
                break;
            case 6:
                activityRobotReportDetailBindingEh.f29346c.setBackgroundResource(R.drawable.ic_robot_started_with_schedule);
                activityRobotReportDetailBindingEh.f29361y.setText(getString(R.string.robot_started_via_ifttt));
                break;
            default:
                activityRobotReportDetailBindingEh.f29346c.setVisibility(8);
                activityRobotReportDetailBindingEh.f29361y.setVisibility(8);
                break;
        }
        eh().f29348e.setVisibility(cleanRecord.getDustCollection() ? 0 : 8);
        ra0.b.P(getDeviceIdMD5(), activityRobotReportDetailBindingEh.f29350g, new RobotMapViewLayoutParams(new Rect(va0.a.r(20, this), va0.a.r(100, this), va0.a.r(20, this), va0.a.r(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, this)), new Rect(va0.a.r(50, this), va0.a.r(100, this), va0.a.r(50, this), va0.a.r(300, this))));
        ze0.a aVarF = ra0.b.f(getDeviceIdMD5(), activityRobotReportDetailBindingEh.f29350g, cleanRecord.getRecordIndex(), com.tplink.iot.robot.utils.b.f48895a.d(), new b(), new c());
        final l<io.reactivex.disposables.b, pf0.j> lVar = new l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.report.RobotReportDetailActivity$initView$1$6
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
                RobotReportDetailActivity.nh(this.this$0).getIsLoading().set(true);
            }
        };
        ze0.a aVarK = aVarF.o(new df0.g() { // from class: com.tplink.iot.robot.setting.view.report.a
            @Override // df0.g
            public final void accept(Object obj) {
                RobotReportDetailActivity.rh(lVar, obj);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.robot.setting.view.report.b
            @Override // df0.a
            public final void run() {
                RobotReportDetailActivity.sh(this.f48257a);
            }
        });
        final RobotReportDetailActivity$initView$1$8 robotReportDetailActivity$initView$1$8 = new l<Throwable, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.report.RobotReportDetailActivity$initView$1$8
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th5) {
                invoke2(th5);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th5) {
                th5.printStackTrace();
            }
        };
        aVarK.m(new df0.g() { // from class: com.tplink.iot.robot.setting.view.report.c
            @Override // df0.g
            public final void accept(Object obj) {
                RobotReportDetailActivity.th(robotReportDetailActivity$initView$1$8, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rh(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(RobotReportDetailActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.gh().getIsLoading().set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void uh(CleanRecord cleanRecord) {
        if (cleanRecord != null) {
            if (!r10.d.H0().K0(getDeviceIdMD5(), cleanRecord.getRecordIndex())) {
                cleanRecord = null;
            }
            if (cleanRecord != null) {
                r10.d.H0().W0(getDeviceIdMD5(), cleanRecord.getRecordIndex());
            }
        }
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_report_detail;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initData() {
        super.initData();
        Intent intent = getIntent();
        CleanRecord cleanRecord = intent != null ? (CleanRecord) intent.getParcelableExtra("KEY_RECORD") : null;
        if (cleanRecord == null) {
            return;
        }
        this.cleanRecord = cleanRecord;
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
        CleanRecord cleanRecord = this.cleanRecord;
        CleanRecord cleanRecord2 = null;
        if (cleanRecord == null) {
            kotlin.jvm.internal.j.y("cleanRecord");
            cleanRecord = null;
        }
        qh(cleanRecord);
        CleanRecord cleanRecord3 = this.cleanRecord;
        if (cleanRecord3 == null) {
            kotlin.jvm.internal.j.y("cleanRecord");
        } else {
            cleanRecord2 = cleanRecord3;
        }
        uh(cleanRecord2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.iv_robot_clen_report_back) {
            finish();
        }
    }

    public final String ph(int value) {
        String str;
        if (value < 1) {
            p pVar = p.f81172a;
            str = String.format("<%d", Arrays.copyOf(new Object[]{1}, 1));
        } else {
            p pVar2 = p.f81172a;
            str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(value)}, 1));
        }
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        return str;
    }
}
