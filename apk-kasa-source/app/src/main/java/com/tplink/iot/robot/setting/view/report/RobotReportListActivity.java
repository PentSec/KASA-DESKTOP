package com.tplink.iot.robot.setting.view.report;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.databinding.ActivityRobotReportListBinding;
import com.tplink.iot.robot.setting.adapter.RobotCleaningReportAdapter;
import com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity;
import com.tplink.iot.robot.setting.view.report.RobotReportDetailActivity;
import com.tplink.iot.robot.setting.viewmodel.RobotReportViewModel;
import com.tplink.iot.robot.utils.RobotUtils;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.a0;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.q;
import com.tplink.libtpnetwork.robotnetwork.bean.RobotBaseDeviceInfo;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecord;
import com.tplink.libtpnetwork.robotnetwork.datamodel.CleanRecords;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import yf0.l;

/* JADX INFO: compiled from: RobotReportListActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 32\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u00014B\u0007¢\u0006\u0004\b1\u00102J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0016\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\b\u0010\r\u001a\u00020\u0006H\u0014J\b\u0010\u000e\u001a\u00020\u0006H\u0014J\b\u0010\u000f\u001a\u00020\u0006H\u0014J\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u0014J\b\u0010\u0018\u001a\u00020\u0010H\u0016R\u0016\u0010\u001b\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010\"\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0016\u0010$\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001dR\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00120%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020)0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/¨\u00065"}, d2 = {"Lcom/tplink/iot/robot/setting/view/report/RobotReportListActivity;", "Lcom/tplink/iot/robot/setting/base/RobotBaseSettingsActivity;", "Lcom/tplink/iot/databinding/ActivityRobotReportListBinding;", "Lcom/tplink/iot/robot/setting/viewmodel/RobotReportViewModel;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecords;", "records", "Lpf0/j;", "Fh", "Eh", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanRecord;", "cleaningRecordList", "Dh", "initView", "loadData", "subscribeToViewModel", "", "cleanArea", "", "Bh", "", "timestamp", "Ljava/util/Date;", "Ch", "getLayoutId", "e", "Ljava/lang/String;", "robotName", "f", "I", "cleanTaskNum", "g", "totalArea", "i", "totalTime", "k", "areaUnit", "", "o", "[Ljava/lang/String;", "months", "", "p", "Ljava/util/List;", "groups", "Lcom/tplink/iot/robot/setting/adapter/RobotCleaningReportAdapter;", "q", "Lcom/tplink/iot/robot/setting/adapter/RobotCleaningReportAdapter;", "reportAdapter", "<init>", "()V", "s", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotReportListActivity extends RobotBaseSettingsActivity<ActivityRobotReportListBinding, RobotReportViewModel> {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f48244v = q.b(R.string.this_week);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f48245w = q.b(R.string.this_month);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String robotName;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int cleanTaskNum;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int totalArea;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int totalTime;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int areaUnit;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final String[] months;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final List<Object> groups;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private RobotCleaningReportAdapter reportAdapter;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f48254r = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.setting.view.report.RobotReportListActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotReportListActivity.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u001c\u0010\t\u001a\n \b*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\n \b*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/robot/setting/view/report/RobotReportListActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "a", "kotlin.jvm.PlatformType", "GROUP_THIS_MONTH", "Ljava/lang/String;", "GROUP_THIS_WEEK", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final void a(Context context, String deviceIdMD5) {
            j.h(context, "context");
            j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) RobotReportListActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    public RobotReportListActivity() {
        super(RobotReportViewModel.class);
        String strB = q.b(R.string.robot_vacuum);
        j.g(strB, "getString(R.string.robot_vacuum)");
        this.robotName = strB;
        this.months = e00.a.f();
        this.groups = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dh(List<CleanRecord> list) {
        this.groups.clear();
        if (list.isEmpty()) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (CleanRecord cleanRecord : list) {
            Date dateCh = Ch(cleanRecord.getTimestamp());
            if (dateCh == null) {
                this.groups.add(cleanRecord);
            } else {
                if (a0.q(dateCh)) {
                    String GROUP_THIS_WEEK = f48244v;
                    if (!linkedHashSet.contains(GROUP_THIS_WEEK)) {
                        List<Object> list2 = this.groups;
                        j.g(GROUP_THIS_WEEK, "GROUP_THIS_WEEK");
                        list2.add(GROUP_THIS_WEEK);
                        j.g(GROUP_THIS_WEEK, "GROUP_THIS_WEEK");
                        linkedHashSet.add(GROUP_THIS_WEEK);
                    }
                } else if (a0.o(dateCh)) {
                    String GROUP_THIS_MONTH = f48245w;
                    if (!linkedHashSet.contains(GROUP_THIS_MONTH)) {
                        List<Object> list3 = this.groups;
                        j.g(GROUP_THIS_MONTH, "GROUP_THIS_MONTH");
                        list3.add(GROUP_THIS_MONTH);
                        j.g(GROUP_THIS_MONTH, "GROUP_THIS_MONTH");
                        linkedHashSet.add(GROUP_THIS_MONTH);
                    }
                } else if (a0.s(dateCh)) {
                    int iH = a0.h(cleanRecord.getTimestamp());
                    boolean z11 = false;
                    if (iH >= 0 && iH < this.months.length) {
                        z11 = true;
                    }
                    if (z11) {
                        String str = this.months[iH];
                        if (!linkedHashSet.contains(str)) {
                            this.groups.add(str);
                            linkedHashSet.add(str);
                        }
                    }
                } else {
                    String year = a0.i(dateCh);
                    if (!linkedHashSet.contains(year)) {
                        List<Object> list4 = this.groups;
                        j.g(year, "year");
                        list4.add(year);
                        linkedHashSet.add(year);
                    }
                }
                this.groups.add(cleanRecord);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Eh() {
        String string = getResources().getString(R.string.robot_complete_jobs);
        j.g(string, "resources.getString(R.string.robot_complete_jobs)");
        AppCompatTextView appCompatTextView = eh().f29370i;
        p pVar = p.f81172a;
        String str = String.format(string, Arrays.copyOf(new Object[]{this.robotName, Integer.valueOf(this.cleanTaskNum)}, 2));
        j.g(str, "format(format, *args)");
        appCompatTextView.setText(str);
        eh().f29371k.setText(Bh((int) RobotUtils.f48893a.d(Integer.valueOf(this.totalArea), Integer.valueOf(this.areaUnit))));
        eh().f29373p.setText(this.areaUnit == 1 ? getString(R.string.unit_square_feet) : getString(R.string.unit_square_meter));
        int i11 = this.totalTime;
        AppCompatTextView appCompatTextView2 = eh().f29374q;
        String str2 = String.format("%d ", Arrays.copyOf(new Object[]{Integer.valueOf(i11 / 60)}, 1));
        j.g(str2, "format(format, *args)");
        appCompatTextView2.setText(str2);
        AppCompatTextView appCompatTextView3 = eh().f29377v;
        String str3 = String.format(" %d ", Arrays.copyOf(new Object[]{Integer.valueOf(i11 % 60)}, 1));
        j.g(str3, "format(format, *args)");
        appCompatTextView3.setText(str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Fh(CleanRecords cleanRecords) {
        List<CleanRecord> recordList;
        CleanRecord cleanRecord;
        if (cleanRecords == null || (recordList = cleanRecords.getRecordList()) == null || (cleanRecord = (CleanRecord) CollectionsKt___CollectionsKt.N(recordList)) == null) {
            return;
        }
        if (!r10.d.H0().K0(getDeviceIdMD5(), cleanRecord.getRecordIndex())) {
            cleanRecord = null;
        }
        if (cleanRecord != null) {
            r10.d.H0().W0(getDeviceIdMD5(), cleanRecord.getRecordIndex());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final /* synthetic */ ActivityRobotReportListBinding mh(RobotReportListActivity robotReportListActivity) {
        return robotReportListActivity.eh();
    }

    public static final /* synthetic */ RobotReportViewModel sh(RobotReportListActivity robotReportListActivity) {
        return robotReportListActivity.gh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final String Bh(int cleanArea) {
        if (cleanArea < 1) {
            p pVar = p.f81172a;
            String str = String.format("<%d ", Arrays.copyOf(new Object[]{1}, 1));
            j.g(str, "format(format, *args)");
            return str;
        }
        p pVar2 = p.f81172a;
        String str2 = String.format("%d ", Arrays.copyOf(new Object[]{Integer.valueOf(cleanArea)}, 1));
        j.g(str2, "format(format, *args)");
        return str2;
    }

    public final Date Ch(long timestamp) {
        Object objM139constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM139constructorimpl = Result.m139constructorimpl(new Date(timestamp * 1000));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM139constructorimpl = Result.m139constructorimpl(pf0.g.a(th2));
        }
        if (Result.m145isFailureimpl(objM139constructorimpl)) {
            objM139constructorimpl = null;
        }
        return (Date) objM139constructorimpl;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    public int getLayoutId() {
        return R.layout.activity_robot_report_list;
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void initView() {
        super.initView();
        Eh();
        final RecyclerView recyclerView = eh().f29369g;
        RobotCleaningReportAdapter robotCleaningReportAdapter = new RobotCleaningReportAdapter(this);
        this.reportAdapter = robotCleaningReportAdapter;
        robotCleaningReportAdapter.u(new yf0.p<Integer, CleanRecord, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.report.RobotReportListActivity$initView$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(Integer num, CleanRecord cleanRecord) {
                invoke(num.intValue(), cleanRecord);
                return pf0.j.f86523a;
            }

            public final void invoke(int i11, CleanRecord record) {
                j.h(record, "record");
                RobotReportDetailActivity.Companion companion = RobotReportDetailActivity.INSTANCE;
                Context context = recyclerView.getContext();
                j.g(context, "context");
                companion.a(context, this.getDeviceIdMD5(), record);
            }
        });
        RobotCleaningReportAdapter robotCleaningReportAdapter2 = this.reportAdapter;
        RobotCleaningReportAdapter robotCleaningReportAdapter3 = null;
        if (robotCleaningReportAdapter2 == null) {
            j.y("reportAdapter");
            robotCleaningReportAdapter2 = null;
        }
        robotCleaningReportAdapter2.v(new l<Integer, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.report.RobotReportListActivity$initView$1$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke(num.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11) {
                RobotReportListActivity.mh(this.this$0).f29368f.b();
                RobotReportListActivity.sh(this.this$0).w1(i11);
            }
        });
        RobotCleaningReportAdapter robotCleaningReportAdapter4 = this.reportAdapter;
        if (robotCleaningReportAdapter4 == null) {
            j.y("reportAdapter");
        } else {
            robotCleaningReportAdapter3 = robotCleaningReportAdapter4;
        }
        recyclerView.setAdapter(robotCleaningReportAdapter3);
        PullToRefreshContainer pullToRefreshContainer = eh().f29365c;
        pullToRefreshContainer.setHeader(new com.tplink.iot.widget.g());
        pullToRefreshContainer.setEnableFooter(false);
        pullToRefreshContainer.setListener(new b());
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void loadData() {
        gh().B1();
        gh().C1();
    }

    @Override // com.tplink.iot.robot.setting.base.RobotBaseSettingsActivity
    protected void subscribeToViewModel() {
        LiveData<RobotBaseDeviceInfo> liveDataB0 = gh().B0();
        final l<RobotBaseDeviceInfo, pf0.j> lVar = new l<RobotBaseDeviceInfo, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.report.RobotReportListActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                invoke2(robotBaseDeviceInfo);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RobotBaseDeviceInfo robotBaseDeviceInfo) {
                if (robotBaseDeviceInfo != null) {
                    RobotReportListActivity robotReportListActivity = RobotReportListActivity.this;
                    String nickname = robotBaseDeviceInfo.getNickname();
                    String str = "";
                    if (nickname == null) {
                        nickname = "";
                    } else {
                        j.g(nickname, "it.nickname ?: \"\"");
                    }
                    robotReportListActivity.robotName = nickname;
                    AppCompatTextView appCompatTextView = RobotReportListActivity.mh(robotReportListActivity).f29370i;
                    p pVar = p.f81172a;
                    String string = robotReportListActivity.getResources().getString(R.string.robot_complete_jobs);
                    j.g(string, "resources.getString(R.string.robot_complete_jobs)");
                    String str2 = String.format(string, Arrays.copyOf(new Object[]{robotReportListActivity.robotName, Integer.valueOf(robotReportListActivity.cleanTaskNum)}, 2));
                    j.g(str2, "format(format, *args)");
                    appCompatTextView.setText(str2);
                    String model = robotBaseDeviceInfo.getModel();
                    if (model != null) {
                        j.g(model, "it.model ?: \"\"");
                        str = model;
                    }
                    RobotReportListActivity.mh(robotReportListActivity).f29363a.setImageResource(RobotUtils.f(str));
                }
            }
        };
        liveDataB0.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.report.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotReportListActivity.Gh(lVar, obj);
            }
        });
        LiveData<CleanRecords> liveDataG1 = gh().G1();
        final l<CleanRecords, pf0.j> lVar2 = new l<CleanRecords, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.report.RobotReportListActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CleanRecords cleanRecords) {
                invoke2(cleanRecords);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CleanRecords cleanRecords) {
                RobotReportListActivity.mh(RobotReportListActivity.this).f29365c.A();
                ArrayList arrayList = new ArrayList();
                if (cleanRecords == null) {
                    RobotReportListActivity.mh(RobotReportListActivity.this).f29364b.setVisibility(0);
                } else {
                    RobotReportListActivity.this.cleanTaskNum = cleanRecords.getTotalNumber();
                    RobotReportListActivity.this.totalTime = cleanRecords.getTotalTime();
                    RobotReportListActivity.this.totalArea = cleanRecords.getTotalArea();
                    RobotReportListActivity.this.areaUnit = cleanRecords.getAreaUnit();
                    List<CleanRecord> recordList = cleanRecords.getRecordList();
                    if (recordList == null || recordList.isEmpty()) {
                        RobotReportListActivity.mh(RobotReportListActivity.this).f29364b.setVisibility(0);
                    } else {
                        List<CleanRecord> recordList2 = cleanRecords.getRecordList();
                        j.e(recordList2);
                        arrayList.addAll(recordList2);
                        RobotReportListActivity.mh(RobotReportListActivity.this).f29364b.setVisibility(8);
                    }
                }
                RobotReportListActivity.this.Dh(arrayList);
                RobotCleaningReportAdapter robotCleaningReportAdapter = RobotReportListActivity.this.reportAdapter;
                if (robotCleaningReportAdapter == null) {
                    j.y("reportAdapter");
                    robotCleaningReportAdapter = null;
                }
                robotCleaningReportAdapter.t(RobotReportListActivity.this.groups);
                RobotReportListActivity.this.Eh();
                RobotReportListActivity.this.Fh(cleanRecords);
            }
        };
        liveDataG1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.report.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotReportListActivity.Hh(lVar2, obj);
            }
        });
        LiveData<Boolean> liveDataJ1 = gh().J1();
        final l<Boolean, pf0.j> lVar3 = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.report.RobotReportListActivity.subscribeToViewModel.3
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
                RobotReportListActivity.mh(RobotReportListActivity.this).f29368f.a();
                if (j.c(bool, Boolean.TRUE)) {
                    return;
                }
                f0.A(RobotReportListActivity.this, R.string.operation_failed_try_again);
            }
        };
        liveDataJ1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.report.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotReportListActivity.Ih(lVar3, obj);
            }
        });
        LiveData<Boolean> liveDataH1 = gh().H1();
        final l<Boolean, pf0.j> lVar4 = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.robot.setting.view.report.RobotReportListActivity.subscribeToViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean result) {
                RobotReportListActivity.mh(RobotReportListActivity.this).f29365c.A();
                if (result == null) {
                    j.g(result, "result");
                    if (!result.booleanValue()) {
                        return;
                    }
                }
                f0.A(RobotReportListActivity.this, R.string.general_failed);
            }
        };
        liveDataH1.observe(this, new Observer() { // from class: com.tplink.iot.robot.setting.view.report.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RobotReportListActivity.subscribeToViewModel$lambda$5(lVar4, obj);
            }
        });
    }

    /* JADX INFO: compiled from: RobotReportListActivity.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/iot/robot/setting/view/report/RobotReportListActivity$b", "Lcom/tplink/iot/widget/springview/widget/PullToRefreshContainer$f;", "Lpf0/j;", "onRefresh", "qc", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements PullToRefreshContainer.f {
        b() {
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void onRefresh() {
            RobotReportListActivity.sh(RobotReportListActivity.this).C1();
        }

        @Override // com.tplink.iot.widget.springview.widget.PullToRefreshContainer.f
        public void qc() {
        }
    }
}
