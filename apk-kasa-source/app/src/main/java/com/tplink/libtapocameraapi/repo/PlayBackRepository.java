package com.tplink.libtapocameraapi.repo;

import android.os.Build;
import android.util.Pair;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import com.tplink.libtapocameraapi.repo.PlayBackRepository;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.business.model.PlayBackEventType;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ClockStatus;
import com.tplink.libtapocameranetwork.model.ClockTimezoneDstStatus;
import com.tplink.libtapocameranetwork.model.ClockTimezoneInfo;
import com.tplink.libtapocameranetwork.model.DailyPlaybackItem;
import com.tplink.libtapocameranetwork.model.DailyPlaybackList;
import com.tplink.libtapocameranetwork.model.DetectionList;
import com.tplink.libtapocameranetwork.model.DstInfo;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.SnapshotPlaybackItem;
import com.tplink.libtapocameranetwork.model.Timezone;
import com.tplink.libtapocameranetwork.model.VodUserId;
import com.tplink.libtapocameranetwork.model.YearlyPlaybackItem;
import com.tplink.libtapocameranetwork.net.CameraException;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class PlayBackRepository extends CameraRepository {
    private n20.s A;
    private a B;
    private boolean C;
    private boolean D;
    private TimeZone E;
    private final SimpleDateFormat F;
    private final AtomicBoolean G;
    private final Object H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f66134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableLiveData<Boolean> f66135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MutableLiveData<Boolean> f66136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final MutableLiveData<p20.a<n20.t>> f66137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final MutableLiveData<p20.a<Long>> f66138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final MutableLiveData<n20.u> f66139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final MutableLiveData<n20.v> f66140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final MutableLiveData<List<n20.l>> f66141i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final MutableLiveData<p20.a<Integer>> f66142j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final MutableLiveData<p20.a<Boolean>> f66143k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final MutableLiveData<p20.a<List<PlayBackEventType>>> f66144l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map<String, List<n20.l>> f66145m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List<DailyPlaybackItem> f66146n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List<SnapshotPlaybackItem> f66147o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Set<String> f66148p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List<DailyPlaybackItem> f66149q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List<SnapshotPlaybackItem> f66150r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f66151s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f66152t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Calendar f66153u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Calendar f66154v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f66155w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f66156x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f66157y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int[] f66158z;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f66159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f66160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Set<PlayBackEventType> f66161c;

        public a(int i11, int i12, Set<PlayBackEventType> set) {
            this.f66159a = i11;
            this.f66160b = i12;
            this.f66161c = set;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f66162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f66163b;

        public b(int i11, long j11) {
            this.f66163b = i11;
            this.f66162a = j11;
        }
    }

    public PlayBackRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66134b = "PlayBackRepository";
        this.f66135c = new MutableLiveData<>();
        this.f66136d = new MutableLiveData<>();
        this.f66137e = new MutableLiveData<>();
        this.f66138f = new MutableLiveData<>();
        this.f66139g = new MutableLiveData<>();
        this.f66140h = new MutableLiveData<>();
        this.f66141i = new MutableLiveData<>();
        this.f66142j = new MutableLiveData<>();
        this.f66143k = new MutableLiveData<>();
        this.f66144l = new MutableLiveData<>();
        this.f66145m = new HashMap();
        this.f66146n = new ArrayList();
        this.f66147o = new ArrayList();
        this.f66148p = new HashSet();
        this.f66149q = new ArrayList();
        this.f66150r = new ArrayList();
        this.f66151s = -1;
        this.f66152t = false;
        this.f66153u = Calendar.getInstance();
        this.f66154v = Calendar.getInstance();
        this.F = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        this.G = new AtomicBoolean(false);
        this.H = new Object();
        Q1();
    }

    private boolean A0(long j11, List<n20.l> list) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        Y2(calendar);
        Calendar calendar2 = Calendar.getInstance();
        for (n20.l lVar : list) {
            calendar2.set(1, lVar.c());
            calendar2.set(2, lVar.b());
            calendar2.set(5, lVar.a());
            Y2(calendar2);
            if (W1(calendar2, calendar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean A2(Throwable th2) throws Exception {
        if (!(th2 instanceof CameraException) || ((CameraException) th2).getErrorCode() != -71103) {
            return false;
        }
        S1();
        return true;
    }

    private boolean B0(long j11) {
        if (this.A.p()) {
            long jH = this.A.h(j11, 0);
            long jG = this.A.g(j11, 0);
            boolean z11 = jH < jG;
            if (z11 && this.A.q(j11, jH, jG)) {
                return true;
            }
            if (!z11 && this.A.r(j11, jH, jG)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List B2(List list, List list2) throws Exception {
        list.addAll(list2);
        return list;
    }

    private void C0() {
        this.f66148p.clear();
        this.f66149q.clear();
        this.f66150r.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List C2(List list, List list2) throws Exception {
        list.addAll(list2);
        return list;
    }

    private void D0() {
        this.f66146n.clear();
        this.f66147o.clear();
        C0();
    }

    private ze0.q<Response<DetectionList>> D1(final TimeZone timeZone, n20.k kVar) {
        return ze0.q.h0(kVar).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.if
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66444a.s2(timeZone, (n20.k) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t D2(CameraComponent cameraComponent, Response response) throws Exception {
        VodUserId vodUserId = (VodUserId) response.getResult();
        int errorCode = response.getErrorCode();
        if (vodUserId != null && vodUserId.getId() > 0) {
            this.f66151s = vodUserId.getId();
        }
        if (this.f66151s > 0) {
            return i3(cameraComponent, new n20.l(this.f66153u.get(1), this.f66153u.get(2), this.f66153u.get(5)), this.f66151s);
        }
        return ze0.q.L(new CameraException(errorCode, "" + response));
    }

    private List<n20.l> E0(List<YearlyPlaybackItem> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<YearlyPlaybackItem> it = list.iterator();
            while (it.hasNext()) {
                Date date = new SimpleDateFormat("yyyyMMdd", Locale.US).parse(it.next().getDate(), new ParsePosition(0));
                if (date != null) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(date);
                    arrayList.add(new n20.l(calendar.get(1), calendar.get(2), calendar.get(5)));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E1, reason: merged with bridge method [inline-methods] */
    public void N2(TimeZone timeZone, final n20.k kVar, final ze0.r<DetectionList> rVar) {
        final ArrayList arrayList = new ArrayList();
        final boolean[] zArr = {false};
        D1(timeZone, kVar).w0(new df0.e() { // from class: com.tplink.libtapocameraapi.repo.ff
            @Override // df0.e
            public final boolean a() {
                return PlayBackRepository.t2(kVar, arrayList, zArr, rVar);
            }
        }).R0(jf0.a.c()).N0(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.gf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                PlayBackRepository.u2(zArr, arrayList, kVar, (Response) obj);
            }
        }, new df0.g() { // from class: com.tplink.libtapocameraapi.repo.hf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                PlayBackRepository.v2(arrayList, rVar, zArr, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t E2(final CameraComponent cameraComponent, Integer num) throws Exception {
        return this.f66151s > 0 ? i3(cameraComponent, new n20.l(this.f66153u.get(1), this.f66153u.get(2), this.f66153u.get(5)), this.f66151s) : J1().P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.me
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66521a.D2(cameraComponent, (Response) obj);
            }
        });
    }

    private Date F0(n20.l lVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, lVar.c());
        calendar.set(2, lVar.b());
        calendar.set(5, lVar.a());
        return calendar.getTime();
    }

    private long F1(int i11, boolean z11) {
        Calendar calendar = this.f66153u;
        if (calendar == null) {
            return -1L;
        }
        long jM = this.A.m(calendar.get(1), this.f66153u.get(2), this.f66153u.get(5), i11 / 3600, (i11 / 60) % 60, i11 % 60);
        return z11 ? jM - ((long) (this.A.k() / 1000)) : jM;
    }

    private List<DailyPlaybackItem> G0(DailyPlaybackItem dailyPlaybackItem, long j11, Calendar calendar) {
        ArrayList arrayList = new ArrayList();
        DailyPlaybackItem dailyPlaybackItem2 = new DailyPlaybackItem(dailyPlaybackItem.getStartTime(), j11 - 1, dailyPlaybackItem.getType());
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(dailyPlaybackItem2.getStartTime() * 1000);
        Y2(calendar2);
        if (W1(calendar2, calendar)) {
            arrayList.add(dailyPlaybackItem2);
        }
        DailyPlaybackItem dailyPlaybackItem3 = new DailyPlaybackItem(j11, dailyPlaybackItem.getEndTime(), dailyPlaybackItem.getType());
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTimeInMillis(dailyPlaybackItem3.getStartTime() * 1000);
        Y2(calendar3);
        if (W1(calendar3, calendar)) {
            arrayList.add(dailyPlaybackItem3);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G2(int i11, List list) throws Exception {
        this.f66152t = true;
        L1(i11, list);
    }

    private List<SnapshotPlaybackItem> H0(SnapshotPlaybackItem snapshotPlaybackItem, long j11, Calendar calendar) {
        ArrayList arrayList = new ArrayList();
        SnapshotPlaybackItem snapshotPlaybackItem2 = new SnapshotPlaybackItem(snapshotPlaybackItem.getStartTime(), j11 - 1, snapshotPlaybackItem.getType());
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(snapshotPlaybackItem2.getStartTime() * 1000);
        Y2(calendar2);
        if (W1(calendar2, calendar)) {
            arrayList.add(snapshotPlaybackItem2);
        }
        SnapshotPlaybackItem snapshotPlaybackItem3 = new SnapshotPlaybackItem(j11 + 1, snapshotPlaybackItem.getEndTime(), snapshotPlaybackItem.getType(), String.valueOf(snapshotPlaybackItem.getStartTime()));
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTimeInMillis(snapshotPlaybackItem3.getStartTime() * 1000);
        Y2(calendar3);
        if (W1(calendar3, calendar)) {
            arrayList.add(snapshotPlaybackItem3);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean H2(List list) throws Exception {
        return Boolean.TRUE;
    }

    private ze0.q<Boolean> I0() {
        return t().j4().k(t20.m.i()).R0(jf0.a.c()).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.re
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66606a.Z1((Timezone) obj);
            }
        }).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.se
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66626a.a2((DetectionList) obj);
            }
        }).o0(bf0.a.a()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.te
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlayBackRepository.b2((DetectionList) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ue
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66664a.c2((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I2(Throwable th2) throws Exception {
        this.f66137e.postValue(new p20.a<>(n20.t.d()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public ze0.q<n20.s> o2(ClockTimezoneDstStatus clockTimezoneDstStatus, long j11) {
        DstInfo dstInfo = clockTimezoneDstStatus.getDstInfo();
        return (dstInfo != null && "1".equals(dstInfo.getSynced()) && ("1".equals(dstInfo.getHasRule()) || ExifInterface.GPS_MEASUREMENT_2D.equals(dstInfo.getHasRule()))) ? K0(true, new ClockTimezoneInfo(clockTimezoneDstStatus.getClockStatus(), clockTimezoneDstStatus.getTimezone()), j11) : K0(false, new ClockTimezoneInfo(clockTimezoneDstStatus.getClockStatus(), clockTimezoneDstStatus.getTimezone()), j11);
    }

    private ze0.q<Response<VodUserId>> J1() {
        if (this.G.get()) {
            return ze0.q.h0(1).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ke
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f66481a.w2((Integer) obj);
                }
            });
        }
        int i11 = this.f66151s;
        return i11 > 0 ? ze0.q.h0(new Response(0, "getUserID", new VodUserId(i11))) : t().q4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J2(List list) throws Exception {
        List<n20.l> listE0 = E0(list);
        if (listE0.isEmpty()) {
            this.f66141i.postValue(new ArrayList());
            return;
        }
        this.f66145m.put(f1(listE0.get(0)), listE0);
        Iterator<Map.Entry<String, List<n20.l>>> it = this.f66145m.entrySet().iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getValue());
        }
        this.f66141i.postValue(arrayList);
    }

    private ze0.q<n20.s> K0(boolean z11, ClockTimezoneInfo clockTimezoneInfo, long j11) {
        ClockStatus clockStatus = clockTimezoneInfo.getClockStatus();
        final Timezone timezone = clockTimezoneInfo.getTimezone();
        final n20.s sVar = (clockStatus == null || clockStatus.getSeconds() <= 0) ? new n20.s(0, j11) : new n20.s((int) (this.F.parse(clockStatus.getLocalTime(), new ParsePosition(0)).getTime() - (clockStatus.getSeconds() * 1000)), clockStatus.getSeconds() * 1000);
        if (!z11 || timezone == null) {
            if (timezone != null) {
                sVar.u(timezone.getZoneId(), timezone.getTimezone());
            }
            return ze0.q.h0(sVar);
        }
        if (Build.VERSION.SDK_INT < 26) {
            return a30.c.d().g(timezone.getZoneId()).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.le
                @Override // df0.l
                public final Object apply(Object obj) {
                    return PlayBackRepository.d2(sVar, timezone, (Map) obj);
                }
            });
        }
        sVar.d(timezone.getZoneId(), timezone.getTimezone());
        return ze0.q.h0(sVar);
    }

    private ze0.q<List<YearlyPlaybackItem>> K1(q20.a aVar, Date date, Date date2) {
        return aVar.a(date, date2).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.xd
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlayBackRepository.x2((Response) obj);
            }
        }).t0(new ArrayList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean K2(List list) throws Exception {
        return Boolean.TRUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private n20.u L0(java.util.List<com.tplink.libtapocameranetwork.model.DailyPlaybackItem> r29, java.util.Calendar r30) {
        /*
            Method dump skipped, instruction units count: 598
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapocameraapi.repo.PlayBackRepository.L0(java.util.List, java.util.Calendar):n20.u");
    }

    private void L1(int i11, List<DailyPlaybackItem> list) {
        DailyPlaybackItem dailyPlaybackItem;
        if (list == null || list.isEmpty()) {
            this.f66137e.postValue(new p20.a<>(n20.t.d()));
            return;
        }
        Collections.sort(list, new Comparator() { // from class: com.tplink.libtapocameraapi.repo.df
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return PlayBackRepository.y2((DailyPlaybackItem) obj, (DailyPlaybackItem) obj2);
            }
        });
        D0();
        if (this.B != null) {
            this.f66146n.addAll(list);
            N1();
            this.f66144l.postValue(new p20.a<>(x0()));
            this.f66139g.postValue(L0(this.f66149q, this.f66153u));
        } else {
            n20.u uVarL0 = L0(list, this.f66153u);
            this.f66146n.addAll(uVarL0.e());
            this.f66149q.addAll(this.f66146n);
            this.f66144l.postValue(new p20.a<>(x0()));
            this.f66139g.postValue(uVarL0);
        }
        if (this.f66149q.isEmpty()) {
            this.f66137e.postValue(new p20.a<>(n20.t.d()));
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(this.A.f());
        Y2(calendar);
        if (W1(calendar, this.f66153u)) {
            dailyPlaybackItem = this.f66149q.get(r6.size() - 1);
        } else {
            dailyPlaybackItem = this.f66149q.get(0);
        }
        long startTime = dailyPlaybackItem.getStartTime();
        int[] iArrH1 = h1();
        long j11 = startTime * 1000;
        n20.t tVarB = n20.t.b(i11, j11, iArrH1, this.D);
        this.f66157y = j11;
        this.f66158z = iArrH1;
        this.f66137e.postValue(new p20.a<>(tVarB));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t L2(Response response) throws Exception {
        VodUserId vodUserId = (VodUserId) response.getResult();
        int errorCode = response.getErrorCode();
        if (vodUserId != null && vodUserId.getId() > 0) {
            this.f66151s = vodUserId.getId();
        }
        if (this.f66151s > 0) {
            return I0();
        }
        return ze0.q.L(new CameraException(errorCode, "" + response));
    }

    private void M1(Throwable th2) {
        int errorCode;
        if ((th2 instanceof CameraException) && ((errorCode = ((CameraException) th2).getErrorCode()) == -71101 || errorCode == -71102 || errorCode == -71103)) {
            S1();
            this.f66142j.postValue(new p20.a<>(Integer.valueOf(errorCode)));
        }
        this.f66137e.postValue(new p20.a<>(n20.t.d()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t M2(Integer num) throws Exception {
        return this.f66151s > 0 ? I0() : J1().P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ie
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66443a.L2((Response) obj);
            }
        });
    }

    private List<DailyPlaybackItem> N0(long j11, long j12, List<DailyPlaybackItem> list) {
        ArrayList arrayList = new ArrayList();
        for (DailyPlaybackItem dailyPlaybackItem : list) {
            if (j11 > 0 && j12 > 0 && dailyPlaybackItem.getStartTime() >= j11 && dailyPlaybackItem.getEndTime() <= j12) {
                arrayList.add(dailyPlaybackItem);
            } else if (j11 <= 0 && j12 > 0 && dailyPlaybackItem.getEndTime() <= j12) {
                arrayList.add(dailyPlaybackItem);
            } else if (j11 <= 0 || dailyPlaybackItem.getStartTime() < j11) {
                arrayList.add(dailyPlaybackItem);
            } else {
                arrayList.add(dailyPlaybackItem);
            }
        }
        return arrayList;
    }

    private void N1() {
        a aVar = this.B;
        if (aVar != null) {
            Set<PlayBackEventType> set = aVar.f66161c;
            int i11 = aVar.f66159a;
            int i12 = aVar.f66160b;
            if (set == null || set.isEmpty()) {
                this.f66148p.clear();
                this.f66148p.add(PlayBackEventType.TIMING.getName());
            } else {
                this.f66148p.clear();
                Iterator<PlayBackEventType> it = set.iterator();
                while (it.hasNext()) {
                    this.f66148p.add(it.next().getName());
                }
            }
            List<DailyPlaybackItem> listI1 = i1(i11 > 0 ? F1(i11, false) : -1L, i12 > 0 ? F1(i12, false) : -1L);
            this.f66149q.clear();
            this.f66149q.addAll(listI1);
        }
    }

    private void O0() {
        if (this.f66149q.isEmpty()) {
            this.f66137e.postValue(new p20.a<>(n20.t.d()));
            return;
        }
        long jP3 = p3(this.f66157y / 1000);
        if (jP3 < 0) {
            jP3 = this.f66149q.get(0).getStartTime();
        }
        int[] iArrH1 = h1();
        long j11 = jP3 * 1000;
        n20.t tVarA = n20.t.a(this.f66151s, j11, iArrH1, this.D);
        this.f66157y = j11;
        this.f66158z = iArrH1;
        this.f66137e.postValue(new p20.a<>(tVarA));
    }

    private void O1(List<DailyPlaybackItem> list, long j11) {
        if (list == null || list.isEmpty()) {
            this.f66137e.postValue(new p20.a<>(n20.t.d()));
            return;
        }
        Collections.sort(list, new Comparator() { // from class: com.tplink.libtapocameraapi.repo.yd
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return PlayBackRepository.z2((DailyPlaybackItem) obj, (DailyPlaybackItem) obj2);
            }
        });
        D0();
        if (this.B != null) {
            this.f66146n.addAll(list);
            N1();
            this.f66144l.postValue(new p20.a<>(x0()));
            this.f66139g.postValue(L0(this.f66149q, this.f66153u));
        } else {
            n20.u uVarL0 = L0(list, this.f66153u);
            this.f66146n.addAll(uVarL0.e());
            this.f66149q.addAll(this.f66146n);
            this.f66144l.postValue(new p20.a<>(x0()));
            this.f66139g.postValue(uVarL0);
        }
        if (this.f66149q.isEmpty()) {
            this.f66137e.postValue(new p20.a<>(n20.t.d()));
            return;
        }
        long startTime = this.f66149q.get(r5.size() - 1).getStartTime();
        int[] iArrH1 = h1();
        if (j11 > 0) {
            startTime = p3(j11);
        }
        long j12 = startTime * 1000;
        n20.t tVarB = n20.t.b(this.f66151s, j12, iArrH1, this.D);
        this.f66157y = j12;
        this.f66158z = iArrH1;
        this.f66137e.postValue(new p20.a<>(tVarB));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean O2(Throwable th2) throws Exception {
        if (!(th2 instanceof CameraException) || ((CameraException) th2).getErrorCode() != -71103) {
            return false;
        }
        S1();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private n20.v P0(java.util.List<com.tplink.libtapocameranetwork.model.SnapshotPlaybackItem> r27, boolean r28, java.util.Calendar r29, long r30) {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapocameraapi.repo.PlayBackRepository.P0(java.util.List, boolean, java.util.Calendar, long):n20.v");
    }

    private void P1() {
        a aVar = this.B;
        if (aVar != null) {
            Set<PlayBackEventType> set = aVar.f66161c;
            int i11 = aVar.f66159a;
            int i12 = aVar.f66160b;
            if (set == null || set.isEmpty()) {
                this.f66148p.clear();
                this.f66148p.add(PlayBackEventType.TIMING.getName());
            } else {
                this.f66148p.clear();
                Iterator<PlayBackEventType> it = set.iterator();
                while (it.hasNext()) {
                    this.f66148p.add(it.next().getName());
                }
            }
            List<SnapshotPlaybackItem> listJ1 = j1(i11 > 0 ? F1(i11, false) : -1L, i12 > 0 ? F1(i12, false) : -1L);
            this.f66150r.clear();
            this.f66150r.addAll(listJ1);
            this.f66140h.postValue(P0(this.f66150r, this.C, this.f66153u, 0L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t P2(long j11, n20.s sVar) throws Exception {
        this.A = sVar;
        long jF = sVar.f();
        this.f66155w = jF;
        this.f66138f.postValue(new p20.a<>(Long.valueOf(jF)));
        this.f66153u.setTimeInMillis(sVar.f());
        this.f66154v.setTimeInMillis(sVar.f());
        Y2(this.f66153u);
        Y2(this.f66154v);
        return o3(jF, j11);
    }

    private List<SnapshotPlaybackItem> Q0(long j11, long j12, List<SnapshotPlaybackItem> list) {
        ArrayList arrayList = new ArrayList();
        for (SnapshotPlaybackItem snapshotPlaybackItem : list) {
            if (j11 > 0 && j12 > 0 && snapshotPlaybackItem.getStartTime() >= j11 && snapshotPlaybackItem.getEndTime() <= j12) {
                arrayList.add(snapshotPlaybackItem);
            } else if (j11 <= 0 && j12 > 0 && snapshotPlaybackItem.getEndTime() <= j12) {
                arrayList.add(snapshotPlaybackItem);
            } else if (j11 <= 0 || snapshotPlaybackItem.getStartTime() < j11) {
                arrayList.add(snapshotPlaybackItem);
            } else {
                arrayList.add(snapshotPlaybackItem);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t Q2(CameraComponent cameraComponent, b bVar) throws Exception {
        int i11 = bVar.f66163b;
        Calendar calendar = Calendar.getInstance();
        if (this.A.l() != null) {
            calendar.setTimeZone(this.A.l());
        }
        calendar.setTimeInMillis(bVar.f66162a);
        return f3(cameraComponent, new n20.l(calendar.get(1), calendar.get(2), calendar.get(5)), i11);
    }

    private long R0(long j11, List<DailyPlaybackItem> list) {
        boolean z11;
        if (list.isEmpty()) {
            return j11;
        }
        Iterator<DailyPlaybackItem> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = false;
                break;
            }
            DailyPlaybackItem next = it.next();
            if (j11 >= next.getStartTime() && j11 < next.getEndTime()) {
                z11 = true;
                break;
            }
        }
        if (z11) {
            return j11;
        }
        Iterator<DailyPlaybackItem> it2 = list.iterator();
        while (it2.hasNext()) {
            DailyPlaybackItem next2 = it2.next();
            if (j11 < next2.getStartTime()) {
                return next2.getStartTime();
            }
            if (!it2.hasNext()) {
                j11 = next2.getStartTime();
            }
        }
        return j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean R2(Throwable th2) throws Exception {
        if (!(th2 instanceof CameraException) || ((CameraException) th2).getErrorCode() != -71103) {
            return false;
        }
        S1();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S2(long j11, List list) throws Exception {
        this.f66152t = true;
        O1(list, j11);
    }

    private boolean T1(long j11, long j12, List<DailyPlaybackItem> list) {
        if (j11 >= j12) {
            return false;
        }
        for (DailyPlaybackItem dailyPlaybackItem : list) {
            if ((dailyPlaybackItem.getStartTime() <= j11 && dailyPlaybackItem.getEndTime() > j11) || ((dailyPlaybackItem.getStartTime() <= j12 && dailyPlaybackItem.getEndTime() > j12) || (dailyPlaybackItem.getStartTime() > j11 && dailyPlaybackItem.getEndTime() < j12))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t T2(Throwable th2) throws Exception {
        M1(th2);
        return ze0.q.h0(new ArrayList());
    }

    private long U0(long j11, long j12, List<DailyPlaybackItem> list) {
        long startTime;
        long endTime = 0;
        for (DailyPlaybackItem dailyPlaybackItem : list) {
            if (j11 >= dailyPlaybackItem.getStartTime() && j12 <= dailyPlaybackItem.getEndTime()) {
                return (j12 - j11) + 1;
            }
            if (j11 >= dailyPlaybackItem.getStartTime() && j11 < dailyPlaybackItem.getEndTime() && j12 >= dailyPlaybackItem.getEndTime()) {
                startTime = dailyPlaybackItem.getEndTime() - j11;
            } else if (j11 < dailyPlaybackItem.getStartTime() && j12 > dailyPlaybackItem.getEndTime()) {
                endTime += dailyPlaybackItem.getEndTime() - dailyPlaybackItem.getStartTime();
            } else if (j11 < dailyPlaybackItem.getStartTime() && j12 > dailyPlaybackItem.getStartTime() && j12 <= dailyPlaybackItem.getEndTime()) {
                startTime = j12 - dailyPlaybackItem.getStartTime();
            }
            endTime += startTime;
        }
        return endTime;
    }

    private boolean V1(long j11, long j12) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j12);
        Y2(calendar);
        Y2(calendar2);
        return W1(calendar, calendar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ b V2(long j11, long j12, List list, Response response) throws Exception {
        VodUserId vodUserId = (VodUserId) response.getResult();
        int errorCode = response.getErrorCode();
        if (vodUserId != null && vodUserId.getId() > 0) {
            this.f66151s = vodUserId.getId();
        }
        List<n20.l> listE0 = E0(list);
        if (listE0.isEmpty()) {
            this.f66141i.postValue(new ArrayList());
        } else {
            this.f66145m.put(f1(listE0.get(0)), listE0);
            Iterator<Map.Entry<String, List<n20.l>>> it = this.f66145m.entrySet().iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                arrayList.addAll(it.next().getValue());
            }
            this.f66141i.postValue(arrayList);
        }
        if (this.f66151s <= 0) {
            throw new CameraException(errorCode, "" + response);
        }
        if (j11 > 0) {
            long j13 = j11 * 1000;
            this.f66156x = j13;
            this.f66136d.postValue(Boolean.TRUE);
            this.f66135c.postValue(Boolean.valueOf(A0(j13, listE0)));
        } else {
            this.f66156x = j12;
            this.f66135c.postValue(Boolean.valueOf(A0(j12, listE0)));
        }
        return j11 > 0 ? new b(this.f66151s, j11 * 1000) : new b(this.f66151s, j12);
    }

    private boolean W1(Calendar calendar, Calendar calendar2) {
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean W2(Throwable th2) throws Exception {
        if (!(th2 instanceof CameraException) || ((CameraException) th2).getErrorCode() != -71103) {
            return false;
        }
        S1();
        return true;
    }

    private boolean X1(n20.l lVar, Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, lVar.c());
        calendar.set(2, lVar.b());
        calendar.set(5, lVar.a());
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        return W1(calendar, calendar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t Z1(Timezone timezone) throws Exception {
        this.E = TimeZone.getTimeZone(timezone.getZoneId());
        n20.k kVar = new n20.k();
        kVar.c(0);
        kVar.d(100);
        return l3(kVar, this.E);
    }

    private void Z2(Calendar calendar, int i11) {
        if (calendar != null) {
            int i12 = i11 / 1000;
            int i13 = i12 / 3600;
            calendar.add(11, i13);
            calendar.add(12, (i12 - (i13 * 3600)) / 60);
        }
    }

    private ze0.q<Response<List<DailyPlaybackItem>>> a1(CameraComponent cameraComponent, n20.l lVar, int i11, n20.k kVar) {
        if (!cameraComponent.isSupportUtcDst()) {
            return b1(String.format(Locale.US, "%1$d%2$02d%3$02d", Integer.valueOf(lVar.c()), Integer.valueOf(lVar.b() + 1), Integer.valueOf(lVar.a())), i11, kVar);
        }
        Pair<Long, Long> pairI = this.A.i(lVar.c(), lVar.b(), lVar.a());
        return c1(((Long) pairI.first).longValue(), ((Long) pairI.second).longValue(), i11, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a2(DetectionList detectionList) throws Exception {
        long endTime;
        List<SnapshotPlaybackItem> detectionList2 = detectionList.getDetectionList();
        this.C = detectionList.getSnapshotEnable() != null && detectionList.getSnapshotEnable().booleanValue();
        if (this.f66146n.isEmpty()) {
            endTime = 0;
        } else {
            List<DailyPlaybackItem> list = this.f66146n;
            endTime = list.get(list.size() - 1).getEndTime();
        }
        long j11 = endTime;
        if (detectionList2 == null) {
            this.f66140h.setValue(new n20.v());
            return;
        }
        if (this.B != null) {
            this.f66147o.addAll(detectionList2);
            P1();
            return;
        }
        n20.v vVarP0 = P0(detectionList2, this.C, this.f66153u, j11);
        if (vVarP0.a().getDetectionList() != null) {
            this.f66147o.addAll(vVarP0.a().getDetectionList());
            this.f66150r.addAll(vVarP0.a().getDetectionList());
        }
        this.f66140h.postValue(vVarP0);
    }

    private ze0.q<Response<List<DailyPlaybackItem>>> b1(final String str, final int i11, n20.k kVar) {
        return ze0.q.h0(kVar).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.bf
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66233a.i2(i11, str, (n20.k) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean b2(DetectionList detectionList) throws Exception {
        return Boolean.TRUE;
    }

    private ze0.q<Response<List<DailyPlaybackItem>>> c1(final long j11, final long j12, final int i11, n20.k kVar) {
        return ze0.q.h0(kVar).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.we
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66700a.k2(i11, j11, j12, (n20.k) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c2(Throwable th2) throws Exception {
        this.f66137e.postValue(new p20.a<>(n20.t.d()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public void F2(CameraComponent cameraComponent, n20.l lVar, int i11, final n20.k kVar, final ze0.r<List<DailyPlaybackItem>> rVar) {
        final ArrayList arrayList = new ArrayList();
        a1(cameraComponent, lVar, i11, kVar).w0(new df0.e() { // from class: com.tplink.libtapocameraapi.repo.oe
            @Override // df0.e
            public final boolean a() {
                return PlayBackRepository.l2(kVar, arrayList, rVar);
            }
        }).R0(jf0.a.c()).N0(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.pe
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                PlayBackRepository.m2(arrayList, kVar, (Response) obj);
            }
        }, new df0.g() { // from class: com.tplink.libtapocameraapi.repo.qe
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                PlayBackRepository.n2(arrayList, rVar, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ n20.s d2(n20.s sVar, Timezone timezone, Map map) throws Exception {
        sVar.e(timezone.getZoneId(), timezone.getTimezone(), map);
        return sVar;
    }

    private String e1(Date date) {
        return new SimpleDateFormat("yyyyMM", Locale.US).format(date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer e2(Response response) throws Exception {
        VodUserId vodUserId = (VodUserId) response.getResult();
        if (vodUserId != null && vodUserId.getId() > 0) {
            this.f66151s = vodUserId.getId();
        }
        return Integer.valueOf(this.f66151s);
    }

    private String f1(n20.l lVar) {
        return new SimpleDateFormat("yyyyMM", Locale.US).format(F0(lVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f2(io.reactivex.disposables.b bVar) throws Exception {
        this.G.set(true);
    }

    private ze0.q<List<DailyPlaybackItem>> f3(CameraComponent cameraComponent, n20.l lVar, int i11) {
        if (cameraComponent.isSupportUtcDst()) {
            return h3(cameraComponent, lVar, i11, new n20.k(0, 100));
        }
        Calendar calendar = Calendar.getInstance();
        if (this.A.l() != null) {
            calendar.setTimeZone(this.A.l());
        }
        calendar.set(1, lVar.c());
        calendar.set(2, lVar.b());
        calendar.set(5, lVar.a());
        calendar.set(11, 12);
        calendar.set(12, 0);
        calendar.set(13, 0);
        long timeInMillis = calendar.getTimeInMillis();
        if (this.A.p() && this.A.o()) {
            if (!B0(timeInMillis)) {
                calendar.add(5, 1);
                return h3(cameraComponent, lVar, i11, new n20.k(0, 100)).s1(h3(cameraComponent, new n20.l(calendar.get(1), calendar.get(2), calendar.get(5)), i11, new n20.k(0, 100)).t0(new ArrayList()), new df0.c() { // from class: com.tplink.libtapocameraapi.repo.of
                    @Override // df0.c
                    public final Object apply(Object obj, Object obj2) {
                        return PlayBackRepository.B2((List) obj, (List) obj2);
                    }
                });
            }
        } else if (this.A.p() && !this.A.o() && B0(timeInMillis)) {
            calendar.add(5, -1);
            return h3(cameraComponent, lVar, i11, new n20.k(0, 100)).s1(h3(cameraComponent, new n20.l(calendar.get(1), calendar.get(2), calendar.get(5)), i11, new n20.k(0, 100)).t0(new ArrayList()), new df0.c() { // from class: com.tplink.libtapocameraapi.repo.sd
                @Override // df0.c
                public final Object apply(Object obj, Object obj2) {
                    return PlayBackRepository.C2((List) obj, (List) obj2);
                }
            });
        }
        return h3(cameraComponent, lVar, i11, new n20.k(0, 100));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g2() throws Exception {
        this.G.set(false);
        synchronized (this.H) {
            this.H.notifyAll();
        }
    }

    private ze0.q<Boolean> g3(final CameraComponent cameraComponent) {
        return ze0.q.h0(1).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ee
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66358a.E2(cameraComponent, (Integer) obj);
            }
        });
    }

    private int[] h1() {
        int i11 = 0;
        if (this.f66148p.isEmpty()) {
            return new int[]{PlayBackEventType.TIMING.getValue(), PlayBackEventType.MOTION.getValue()};
        }
        int[] iArr = new int[this.f66148p.size()];
        Iterator<String> it = this.f66148p.iterator();
        while (it.hasNext()) {
            iArr[i11] = Integer.parseInt(it.next());
            i11++;
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response h2(Response response) throws Exception {
        if (response.getErrorCode() == 0) {
            return response;
        }
        throw new CameraException(response.getErrorCode(), response.toString());
    }

    private ze0.q<List<DailyPlaybackItem>> h3(final CameraComponent cameraComponent, final n20.l lVar, final int i11, final n20.k kVar) {
        return ze0.q.o(new ze0.s() { // from class: com.tplink.libtapocameraapi.repo.je
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) throws Exception {
                this.f66461a.F2(cameraComponent, lVar, i11, kVar, rVar);
            }
        });
    }

    private List<DailyPlaybackItem> i1(long j11, long j12) {
        if (this.f66148p.isEmpty()) {
            return N0(j11, j12, this.f66146n);
        }
        ArrayList arrayList = new ArrayList();
        for (DailyPlaybackItem dailyPlaybackItem : this.f66146n) {
            if (this.f66148p.contains(dailyPlaybackItem.getType())) {
                arrayList.add(dailyPlaybackItem);
            }
        }
        return N0(j11, j12, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t i2(int i11, String str, n20.k kVar) throws Exception {
        return t().P2(i11, str, kVar.a(), (kVar.a() + kVar.b()) - 1).z0(1L).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ef
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlayBackRepository.h2((Response) obj);
            }
        });
    }

    private ze0.q<Boolean> i3(CameraComponent cameraComponent, n20.l lVar, final int i11) {
        return f3(cameraComponent, lVar, i11).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.xe
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66723a.G2(i11, (List) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ze
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlayBackRepository.H2((List) obj);
            }
        }).E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.af
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66208a.I2((Throwable) obj);
            }
        });
    }

    private List<SnapshotPlaybackItem> j1(long j11, long j12) {
        if (this.f66148p.isEmpty()) {
            return Q0(j11, j12, this.f66147o);
        }
        ArrayList arrayList = new ArrayList();
        for (SnapshotPlaybackItem snapshotPlaybackItem : this.f66147o) {
            if (this.f66148p.contains(String.valueOf(snapshotPlaybackItem.getType()))) {
                arrayList.add(snapshotPlaybackItem);
            }
        }
        return Q0(j11, j12, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Response j2(Response response) throws Exception {
        if (response.getErrorCode() != 0) {
            throw new CameraException(response.getErrorCode(), response.toString());
        }
        boolean z11 = response.getResult() != null && org.apache.commons.lang.b.d(((DailyPlaybackList) response.getResult()).getFilterEnable());
        this.D = z11;
        this.f66143k.postValue(new p20.a<>(Boolean.valueOf(z11)));
        return new Response(response.getErrorCode(), response.getMethod(), ((DailyPlaybackList) response.getResult()).getPlaybackItemList());
    }

    private Date k1(long j11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        calendar.set(5, 1);
        return new Date(calendar.getTimeInMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t k2(int i11, long j11, long j12, n20.k kVar) throws Exception {
        return t().Q2(i11, j11, j12, kVar.a(), (kVar.a() + kVar.b()) - 1).z0(1L).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.cf
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66317a.j2((Response) obj);
            }
        });
    }

    private ze0.q<Boolean> k3() {
        return ze0.q.h0(1).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.de
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66335a.M2((Integer) obj);
            }
        });
    }

    private Date l1(long j11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        calendar.set(5, 1);
        calendar.add(2, 1);
        calendar.add(5, -1);
        return new Date(calendar.getTimeInMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean l2(n20.k kVar, List list, ze0.r rVar) throws Exception {
        boolean z11 = kVar.a() > list.size() || kVar.a() > 12288;
        if (z11) {
            rVar.onNext(list);
            rVar.onComplete();
        }
        return z11;
    }

    private ze0.q<DetectionList> l3(final n20.k kVar, final TimeZone timeZone) {
        return ze0.q.o(new ze0.s() { // from class: com.tplink.libtapocameraapi.repo.ve
            @Override // ze0.s
            public final void subscribe(ze0.r rVar) throws Exception {
                this.f66683a.N2(timeZone, kVar, rVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void m2(List list, n20.k kVar, Response response) throws Exception {
        List list2 = (List) response.getResult();
        if (list2 != null) {
            list.addAll(list2);
        }
        kVar.c(kVar.a() + kVar.b());
    }

    private long n1(long j11) {
        return o1(j11, this.f66149q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n2(List list, ze0.r rVar, Throwable th2) throws Exception {
        if (list.isEmpty()) {
            rVar.onError(th2);
        } else {
            rVar.onNext(list);
            rVar.onComplete();
        }
    }

    private long o1(long j11, List<DailyPlaybackItem> list) {
        boolean z11;
        if (list.isEmpty()) {
            return -1L;
        }
        Iterator<DailyPlaybackItem> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = false;
                break;
            }
            DailyPlaybackItem next = it.next();
            if (j11 > next.getStartTime() && j11 <= next.getEndTime()) {
                z11 = true;
                break;
            }
        }
        if (z11) {
            return j11;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            DailyPlaybackItem dailyPlaybackItem = list.get(size);
            if (j11 > dailyPlaybackItem.getEndTime()) {
                return dailyPlaybackItem.getEndTime();
            }
            if (size == 0) {
                j11 = dailyPlaybackItem.getEndTime();
            }
        }
        return j11;
    }

    private ze0.q<b> o3(final long j11, final long j12) {
        Date dateK1 = k1(j11);
        Date dateL1 = l1(j11);
        if (j12 > 0) {
            long j13 = 1000 * j12;
            if (j13 <= j11) {
                dateK1 = k1(j13);
                dateL1 = l1(j11);
            } else {
                Date dateK12 = k1(j11);
                dateL1 = l1(j13);
                dateK1 = dateK12;
            }
        }
        return K1(t(), dateK1, dateL1).s1(J1(), new df0.c() { // from class: com.tplink.libtapocameraapi.repo.ae
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return this.f66205a.V2(j12, j11, (List) obj, (Response) obj2);
            }
        }).A0(1L, new df0.n() { // from class: com.tplink.libtapocameraapi.repo.be
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f66232a.W2((Throwable) obj);
            }
        });
    }

    private long p1(long j11) {
        return q1(j11, this.f66149q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void p2(long j11, ze0.v vVar) {
        vVar.onNext(new n20.s(0, j11));
    }

    private long p3(long j11) {
        return R0(j11, this.f66149q);
    }

    private long q1(long j11, List<DailyPlaybackItem> list) {
        boolean z11;
        if (list.isEmpty()) {
            return -1L;
        }
        Iterator<DailyPlaybackItem> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z11 = false;
                break;
            }
            DailyPlaybackItem next = it.next();
            if (j11 >= next.getStartTime() && j11 < next.getEndTime()) {
                z11 = true;
                break;
            }
        }
        if (z11) {
            return j11;
        }
        Iterator<DailyPlaybackItem> it2 = list.iterator();
        while (it2.hasNext()) {
            DailyPlaybackItem next2 = it2.next();
            if (j11 < next2.getStartTime()) {
                return next2.getStartTime();
            }
            if (!it2.hasNext()) {
                j11 = next2.getStartTime();
            }
        }
        return j11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t q2(long j11, ClockTimezoneInfo clockTimezoneInfo) throws Exception {
        return K0(true, clockTimezoneInfo, j11);
    }

    private ze0.q<n20.s> r1(CameraComponent cameraComponent, final long j11) {
        return cameraComponent.isSupportUtcDst() ? t().J2().k(t20.m.i()).R0(jf0.a.c()).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.td
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66645a.o2(j11, (ClockTimezoneDstStatus) obj);
            }
        }).r0(new ze0.t() { // from class: com.tplink.libtapocameraapi.repo.ud
            @Override // ze0.t
            public final void subscribe(ze0.v vVar) {
                PlayBackRepository.p2(j11, vVar);
            }
        }) : t().K2().k(t20.m.i()).R0(jf0.a.c()).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.vd
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66681a.q2(j11, (ClockTimezoneInfo) obj);
            }
        }).r0(new ze0.t() { // from class: com.tplink.libtapocameraapi.repo.wd
            @Override // ze0.t
            public final void subscribe(ze0.v vVar) {
                PlayBackRepository.r2(j11, vVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r2(long j11, ze0.v vVar) {
        vVar.onNext(new n20.s(0, j11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t s2(TimeZone timeZone, n20.k kVar) throws Exception {
        int iA = kVar.a();
        int iA2 = (kVar.a() + kVar.b()) - 1;
        Calendar calendar = Calendar.getInstance();
        calendar.set(this.f66153u.get(1), this.f66153u.get(2), this.f66153u.get(5), 0, 0, 0);
        calendar.setTimeZone(timeZone);
        long timeInMillis = calendar.getTimeInMillis() / 1000;
        calendar.add(6, 1);
        return t().f4(timeInMillis, (calendar.getTimeInMillis() / 1000) - 1, iA, iA2).z0(1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean t2(n20.k kVar, List list, boolean[] zArr, ze0.r rVar) throws Exception {
        boolean z11 = kVar.a() > list.size() || kVar.a() > 12288;
        if (z11) {
            rVar.onNext(new DetectionList(Boolean.valueOf(zArr[0]), list));
            rVar.onComplete();
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u2(boolean[] zArr, List list, n20.k kVar, Response response) throws Exception {
        List<SnapshotPlaybackItem> detectionList = ((DetectionList) response.getResult()).getDetectionList();
        if (((DetectionList) response.getResult()).getSnapshotEnable() != null) {
            zArr[0] = ((DetectionList) response.getResult()).getSnapshotEnable().booleanValue();
        }
        if (detectionList != null) {
            list.addAll(detectionList);
        }
        kVar.c(kVar.a() + kVar.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v2(List list, ze0.r rVar, boolean[] zArr, Throwable th2) throws Exception {
        if (list.isEmpty()) {
            rVar.onError(th2);
        } else {
            rVar.onNext(new DetectionList(Boolean.valueOf(zArr[0]), list));
            rVar.onComplete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Response w2(Integer num) throws Exception {
        qb0.a.f("PlayBackRepository", "userIdRequesting wait");
        if (this.G.get()) {
            synchronized (this.H) {
                this.H.wait(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
            }
        }
        qb0.a.f("PlayBackRepository", "userIdRequesting user id: " + this.f66151s);
        return new Response(0, "getUserID", new VodUserId(this.f66151s));
    }

    private List<PlayBackEventType> x0() {
        Iterator<DailyPlaybackItem> it = this.f66149q.iterator();
        while (it.hasNext()) {
            this.f66148p.add(it.next().getType());
        }
        ArrayList arrayList = new ArrayList();
        if (!this.f66148p.isEmpty()) {
            Iterator<String> it2 = this.f66148p.iterator();
            while (it2.hasNext()) {
                PlayBackEventType playBackEventTypeFromName = PlayBackEventType.fromName(it2.next());
                if (playBackEventTypeFromName != null) {
                    arrayList.add(playBackEventTypeFromName);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List x2(Response response) throws Exception {
        if (response.getErrorCode() == 0) {
            return (List) response.getResult();
        }
        throw new CameraException(response.getErrorCode(), response.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int y2(DailyPlaybackItem dailyPlaybackItem, DailyPlaybackItem dailyPlaybackItem2) {
        return Long.compare(dailyPlaybackItem.getEndTime(), dailyPlaybackItem2.getEndTime());
    }

    private boolean z0(Date date) {
        return this.f66145m.containsKey(e1(date));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int z2(DailyPlaybackItem dailyPlaybackItem, DailyPlaybackItem dailyPlaybackItem2) {
        return Long.compare(dailyPlaybackItem.getEndTime(), dailyPlaybackItem2.getEndTime());
    }

    public MutableLiveData<List<n20.l>> A1() {
        return this.f66141i;
    }

    public MutableLiveData<Boolean> B1() {
        return this.f66136d;
    }

    public MutableLiveData<n20.v> C1() {
        return this.f66140h;
    }

    public long G1(int i11, boolean z11) {
        if (this.f66153u != null) {
            return F1(i11, z11);
        }
        return -1L;
    }

    public Calendar H1() {
        return this.f66154v;
    }

    public int I1() {
        return this.f66151s;
    }

    public void M0(int i11, int i12, Set<PlayBackEventType> set) {
        a aVar = this.B;
        if (aVar == null) {
            this.B = new a(i11, i12, set);
        } else {
            aVar.f66159a = i11;
            aVar.f66160b = i12;
            aVar.f66161c = set;
        }
        if (set == null || set.isEmpty()) {
            this.f66148p.clear();
            this.f66148p.add(PlayBackEventType.TIMING.getName());
        } else {
            this.f66148p.clear();
            Iterator<PlayBackEventType> it = set.iterator();
            while (it.hasNext()) {
                this.f66148p.add(it.next().getName());
            }
        }
        long jF1 = i11 > 0 ? F1(i11, false) : -1L;
        long jF12 = i12 > 0 ? F1(i12, false) : -1L;
        List<DailyPlaybackItem> listI1 = i1(jF1, jF12);
        this.f66149q.clear();
        this.f66149q.addAll(listI1);
        this.f66139g.postValue(L0(this.f66149q, this.f66153u));
        List<SnapshotPlaybackItem> listJ1 = j1(jF1, jF12);
        this.f66150r.clear();
        this.f66150r.addAll(listJ1);
        this.f66140h.postValue(P0(this.f66150r, this.C, this.f66153u, 0L));
        O0();
    }

    public void Q1() {
        this.f66153u.setTimeInMillis(System.currentTimeMillis());
        this.f66154v.setTimeInMillis(this.f66153u.getTimeInMillis());
        this.f66157y = System.currentTimeMillis();
        this.f66155w = System.currentTimeMillis();
        this.f66156x = System.currentTimeMillis();
        this.A = new n20.s();
        this.B = null;
        this.f66145m.clear();
        D0();
        this.C = false;
        this.D = false;
        this.f66139g.setValue(new n20.u());
        this.f66140h.setValue(new n20.v());
        this.f66141i.setValue(new ArrayList());
    }

    public void R1() {
        this.f66152t = false;
    }

    public ze0.q<Integer> S0() {
        S1();
        return t().q4().i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.fe
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66381a.e2((Response) obj);
            }
        }).H(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ge
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66399a.f2((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: com.tplink.libtapocameraapi.repo.he
            @Override // df0.a
            public final void run() throws Exception {
                this.f66423a.g2();
            }
        });
    }

    public void S1() {
        this.f66151s = -1;
    }

    public long T0(long j11, long j12) {
        if (j11 < 0 || j12 < 0 || j11 > j12) {
            return -1L;
        }
        return U0(j11, j12, this.f66149q);
    }

    public boolean U1(long j11, long j12) {
        return T1(j11, j12, this.f66149q);
    }

    public long V0(int i11, boolean z11) {
        if (this.f66153u != null) {
            return n1(F1(i11, z11));
        }
        return -1L;
    }

    public long W0(int i11, boolean z11) {
        if (this.f66153u != null) {
            return p1(F1(i11, z11));
        }
        return -1L;
    }

    public int[] X0() {
        return this.f66158z;
    }

    public boolean X2(long j11) {
        if (!this.A.p()) {
            return false;
        }
        long jG = this.A.g(j11, 0);
        return j11 > jG - ((long) this.A.k()) && j11 <= jG;
    }

    public long Y0() {
        return this.f66156x;
    }

    public boolean Y1() {
        return this.f66151s != -1 && this.f66152t;
    }

    public void Y2(Calendar calendar) {
        int iK;
        int iJ = this.A.j();
        if (this.A.p()) {
            long jH = this.A.h(calendar.getTimeInMillis(), 0);
            long jG = this.A.g(calendar.getTimeInMillis(), 0);
            boolean z11 = jH < jG;
            if (z11 && this.A.q(calendar.getTimeInMillis(), jH, jG)) {
                if (!this.A.o()) {
                    iK = this.A.k();
                    iJ += iK;
                }
            } else if (z11 || !this.A.r(calendar.getTimeInMillis(), jH, jG)) {
                if (this.A.o()) {
                    iJ -= this.A.k();
                }
            } else if (!this.A.o()) {
                iK = this.A.k();
                iJ += iK;
            }
        }
        Z2(calendar, iJ);
    }

    public Calendar Z0() {
        return this.f66153u;
    }

    public int a3(long j11) {
        if (this.A.p()) {
            long jG = this.A.g(j11, 0);
            long j12 = j11 - jG;
            if (j12 > 0 && j12 < 86400000 && V1(j11, jG)) {
                return this.A.k() / 1000;
            }
        }
        return 0;
    }

    public void b3() {
        C0();
        this.B = null;
        this.f66149q.addAll(this.f66146n);
        x0();
        this.f66150r.addAll(this.f66147o);
        this.f66139g.postValue(L0(this.f66149q, this.f66153u));
        this.f66140h.postValue(P0(this.f66150r, this.C, this.f66153u, 0L));
        O0();
    }

    public void c3() {
        d3(-1L);
    }

    public void d3(long j11) {
        if (this.f66158z == null) {
            this.f66158z = h1();
        }
        if (j11 > 0 && j11 != this.f66157y) {
            this.f66157y = j11 * 1000;
        }
        this.f66137e.postValue(new p20.a<>(n20.t.b(this.f66151s, this.f66157y, this.f66158z, this.D)));
    }

    public ze0.q<Boolean> e3(CameraComponent cameraComponent) {
        D0();
        return g3(cameraComponent).A0(1L, new df0.n() { // from class: com.tplink.libtapocameraapi.repo.zd
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f66756a.A2((Throwable) obj);
            }
        });
    }

    public TimeZone g1() {
        n20.s sVar = this.A;
        TimeZone timeZoneL = sVar != null ? sVar.l() : null;
        return timeZoneL != null ? timeZoneL : this.E;
    }

    public ze0.q<Boolean> j3(long j11) {
        return z0(new Date(j11)) ? ze0.q.h0(Boolean.TRUE) : K1(t(), k1(j11), l1(j11)).R0(jf0.a.c()).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ce
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66316a.J2((List) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ne
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlayBackRepository.K2((List) obj);
            }
        }).E(new bb.d());
    }

    public long m1() {
        return this.f66155w;
    }

    public ze0.q<Boolean> m3() {
        return k3().A0(1L, new df0.n() { // from class: com.tplink.libtapocameraapi.repo.rd
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f66605a.O2((Throwable) obj);
            }
        });
    }

    public ze0.q<CameraComponent> n3(final CameraComponent cameraComponent, long j11, final long j12) {
        return r1(cameraComponent, j11).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ye
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66739a.P2(j12, (n20.s) obj);
            }
        }).P(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.jf
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66466a.Q2(cameraComponent, (PlayBackRepository.b) obj);
            }
        }).A0(1L, new df0.n() { // from class: com.tplink.libtapocameraapi.repo.kf
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f66482a.R2((Throwable) obj);
            }
        }).o0(bf0.a.a()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.lf
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f66506a.S2(j12, (List) obj);
            }
        }).q0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.mf
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f66523a.T2((Throwable) obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.nf
            @Override // df0.l
            public final Object apply(Object obj) {
                return PlayBackRepository.U2(cameraComponent, (List) obj);
            }
        });
    }

    public void q3(int i11, boolean z11) {
        if (this.f66153u != null) {
            long jP3 = p3(F1(i11, z11)) * 1000;
            n20.t tVarC = n20.t.c(this.f66151s, jP3);
            this.f66157y = jP3;
            this.f66137e.postValue(new p20.a<>(tVarC));
        }
    }

    public void r3(long j11) {
        long jP3 = p3(j11) * 1000;
        n20.t tVarC = n20.t.c(this.f66151s, jP3);
        this.f66157y = jP3;
        this.f66137e.postValue(new p20.a<>(tVarC));
    }

    public n20.s s1() {
        return this.A;
    }

    public void s3(int i11, int i12, int i13) {
        this.f66153u.set(1, i11);
        this.f66153u.set(2, i12);
        this.f66153u.set(5, i13);
    }

    public MutableLiveData<Boolean> t1() {
        return this.f66135c;
    }

    public void t3(long j11) {
        this.f66157y = j11;
    }

    public MutableLiveData<n20.u> u1() {
        return this.f66139g;
    }

    public MutableLiveData<p20.a<Long>> v1() {
        return this.f66138f;
    }

    public MutableLiveData<p20.a<n20.t>> w1() {
        return this.f66137e;
    }

    public MutableLiveData<p20.a<Integer>> x1() {
        return this.f66142j;
    }

    public boolean y0(Date date) {
        List<n20.l> list;
        String strE1 = e1(date);
        if (!this.f66145m.containsKey(strE1) || (list = this.f66145m.get(strE1)) == null) {
            return false;
        }
        Iterator<n20.l> it = list.iterator();
        while (it.hasNext()) {
            if (X1(it.next(), date)) {
                return true;
            }
        }
        return false;
    }

    public MutableLiveData<p20.a<Boolean>> y1() {
        return this.f66143k;
    }

    public MutableLiveData<p20.a<List<PlayBackEventType>>> z1() {
        return this.f66144l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ CameraComponent U2(CameraComponent cameraComponent, List list) throws Exception {
        return cameraComponent;
    }
}
