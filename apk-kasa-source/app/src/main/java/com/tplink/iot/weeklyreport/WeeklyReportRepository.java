package com.tplink.iot.weeklyreport;

import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.iot.weeklyreport.network.bean.params.WeeklyReportTimezoneParams;
import com.tplink.iot.weeklyreport.network.bean.result.WeeklyReport;
import com.tplink.libiotcloud.repository.AppUrlRepository;
import com.tplinkra.db.android.model.Location;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import retrofit2.v;
import yf0.l;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: WeeklyReportRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006J\u0006\u0010\t\u001a\u00020\u0007J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001a\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\"\u0010\u001d\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u001b\u0010\u0013\"\u0004\b\u001c\u0010\u0015R(\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001f\u001a\u0004\b\u0017\u0010 \"\u0004\b!\u0010\"¨\u0006("}, d2 = {"Lcom/tplink/iot/weeklyreport/WeeklyReportRepository;", "Lcom/tplink/libiotcloud/repository/AppUrlRepository;", "", Location.TIMEZONE, "Lze0/a;", "v", "Lze0/q;", "", "m", "q", "r", "Ldz/a;", "n", "Ldz/a;", "mWeeklyReportApi", "", "o", "I", "getTotalSize", "()I", "u", "(I)V", "totalSize", "p", "l", "t", "nowSize", "k", "s", "nextPage", "", "Ljava/util/List;", "()Ljava/util/List;", "setWeeklyReportHistoryList", "(Ljava/util/List;)V", "weeklyReportHistoryList", "Lzp/a;", "accountContext", "<init>", "(Lzp/a;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WeeklyReportRepository extends AppUrlRepository {

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final dz.a mWeeklyReportApi;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int totalSize;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int nowSize;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int nextPage;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private List<String> weeklyReportHistoryList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WeeklyReportRepository(zp.a accountContext) {
        super(accountContext);
        j.h(accountContext, "accountContext");
        this.totalSize = Integer.MAX_VALUE;
        this.weeklyReportHistoryList = new ArrayList();
        Object objW1 = accountContext.p().w1(dz.a.class);
        j.g(objW1, "accountContext.ioTCloudC…klyReportApi::class.java)");
        this.mWeeklyReportApi = (dz.a) objW1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t n(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t o(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e w(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getNextPage() {
        return this.nextPage;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getNowSize() {
        return this.nowSize;
    }

    public final q<Boolean> m() {
        q<String> qVarR0 = f().R0(jf0.a.c());
        final l<String, t<? extends v<WeeklyReport>>> lVar = new l<String, t<? extends v<WeeklyReport>>>() { // from class: com.tplink.iot.weeklyreport.WeeklyReportRepository$getWeeklyReportDates$1
            {
                super(1);
            }

            @Override // yf0.l
            public final t<? extends v<WeeklyReport>> invoke(String it) {
                j.h(it, "it");
                return this.this$0.mWeeklyReportApi.a(it, this.this$0.getNextPage(), NotificationMsgParam.MessageQueryDirection.DESC);
            }
        };
        q<R> qVarP = qVarR0.P(new df0.l() { // from class: com.tplink.iot.weeklyreport.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return WeeklyReportRepository.n(lVar, obj);
            }
        });
        final l<v<WeeklyReport>, t<? extends Boolean>> lVar2 = new l<v<WeeklyReport>, t<? extends Boolean>>() { // from class: com.tplink.iot.weeklyreport.WeeklyReportRepository$getWeeklyReportDates$2
            {
                super(1);
            }

            @Override // yf0.l
            public final t<? extends Boolean> invoke(v<WeeklyReport> it) {
                j.h(it, "it");
                WeeklyReport weeklyReportA = it.a();
                if (weeklyReportA == null) {
                    return q.h0(Boolean.FALSE);
                }
                WeeklyReportRepository weeklyReportRepository = this.this$0;
                String total = weeklyReportA.getTotal();
                j.g(total, "weeklyReport.total");
                weeklyReportRepository.u(Integer.parseInt(total));
                WeeklyReportRepository weeklyReportRepository2 = this.this$0;
                int nowSize = weeklyReportRepository2.getNowSize();
                String pageSize = weeklyReportA.getPageSize();
                j.g(pageSize, "weeklyReport.pageSize");
                weeklyReportRepository2.t(nowSize + Integer.parseInt(pageSize));
                WeeklyReportRepository weeklyReportRepository3 = this.this$0;
                weeklyReportRepository3.s(weeklyReportRepository3.getNextPage() + 1);
                List<String> listP = this.this$0.p();
                List<String> data = weeklyReportA.getData();
                j.g(data, "weeklyReport.data");
                listP.addAll(data);
                return q.h0(Boolean.TRUE);
            }
        };
        q<Boolean> qVarP2 = qVarP.P(new df0.l() { // from class: com.tplink.iot.weeklyreport.h
            @Override // df0.l
            public final Object apply(Object obj) {
                return WeeklyReportRepository.o(lVar2, obj);
            }
        });
        j.g(qVarP2, "fun getWeeklyReportDates…}\n                }\n    }");
        return qVarP2;
    }

    public final List<String> p() {
        return this.weeklyReportHistoryList;
    }

    public final boolean q() {
        return this.nowSize >= this.totalSize;
    }

    public final q<Boolean> r() {
        this.totalSize = Integer.MAX_VALUE;
        this.nextPage = 0;
        this.nowSize = 0;
        this.weeklyReportHistoryList.clear();
        return m();
    }

    public final void s(int i11) {
        this.nextPage = i11;
    }

    public final void t(int i11) {
        this.nowSize = i11;
    }

    public final void u(int i11) {
        this.totalSize = i11;
    }

    public final ze0.a v(String timezone) {
        if (timezone == null) {
            ze0.a aVarP = ze0.a.p(new Exception("Params 'timezone' is null."));
            j.g(aVarP, "error(Exception(\"Params 'timezone' is null.\"))");
            return aVarP;
        }
        final WeeklyReportTimezoneParams weeklyReportTimezoneParams = new WeeklyReportTimezoneParams();
        weeklyReportTimezoneParams.setTimezone(timezone);
        q<String> qVarR0 = f().R0(jf0.a.c());
        final l<String, ze0.e> lVar = new l<String, ze0.e>() { // from class: com.tplink.iot.weeklyreport.WeeklyReportRepository$updateWeeklyReportTimezone$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(String it) {
                j.h(it, "it");
                return this.this$0.mWeeklyReportApi.b(it, weeklyReportTimezoneParams);
            }
        };
        ze0.a aVarT = qVarR0.T(new df0.l() { // from class: com.tplink.iot.weeklyreport.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return WeeklyReportRepository.w(lVar, obj);
            }
        });
        j.g(aVarT, "fun updateWeeklyReportTi… null.\"))\n        }\n    }");
        return aVarT;
    }
}
