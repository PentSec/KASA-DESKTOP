package com.tplink.libtpnetwork.IoTNetwork.repository;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.cloud.define.CloudException;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.family.common.FamilyInfo;
import com.tplink.iot.cloud.bean.family.common.RoomInfo;
import com.tplink.iot.cloud.bean.family.common.RoomOrderInfo;
import com.tplink.iot.cloud.bean.family.common.RoomThingsOrder;
import com.tplink.iot.cloud.bean.family.params.FamilyCategoryOrderParams;
import com.tplink.iot.cloud.bean.family.params.FamilyRoomThingOrderParams;
import com.tplink.iot.cloud.bean.family.params.ThingFamilyParams;
import com.tplink.iot.cloud.bean.family.result.FamilyCategoryOrderResult;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libiotcloud.bean.common.params.FamilyListParams;
import com.tplink.libiotcloud.bean.familymanager.DeviceBean;
import com.tplink.libiotcloud.bean.familymanager.FamilyBean;
import com.tplink.libiotcloud.bean.familymanager.RoomBean;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository;
import com.tplink.libtpnetwork.TPCloudNetwork.bean.familymanager.FamilyClassifyBean;
import com.tplink.libtpnetwork.TPCloudNetwork.bean.familymanager.FamilyRoomSortBean;
import com.tplink.libtpnetwork.enumerate.EnumClassifyType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import ze0.t;

/* JADX INFO: loaded from: classes6.dex */
public class FamilyManagerRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private yp.g f70293j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Map<String, FamilyInfo> f70294k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private FamilyInfo f70295l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private MutableLiveData<List<FamilyInfo>> f70296m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private MutableLiveData<FamilyInfo> f70297n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final MutableLiveData<List<String>> f70298o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private s f70299p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map<String, Map<String, FamilyRoomSortBean>> f70300q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final MutableLiveData<List<EnumClassifyType>> f70301r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Map<String, FamilyClassifyBean> f70302s;

    class a implements df0.n<Throwable> {
        a() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                CloudException cloudException = (CloudException) th2;
                if (-2 == cloudException.getErrCode() && "DATA_RETRY".equals(cloudException.getMsg())) {
                    return true;
                }
            }
            return false;
        }
    }

    class b implements df0.l<PageListResult<FamilyInfo>, List<FamilyInfo>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f70304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FamilyListParams f70305b;

        b(List list, FamilyListParams familyListParams) {
            this.f70304a = list;
            this.f70305b = familyListParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<FamilyInfo> apply(PageListResult<FamilyInfo> pageListResult) throws Exception {
            if (pageListResult == null) {
                throw new IoTException(-1, "");
            }
            long total = pageListResult.getTotal();
            if (total == 0) {
                return new ArrayList();
            }
            if (this.f70304a.size() >= total) {
                return this.f70304a;
            }
            List<FamilyInfo> data = pageListResult.getData();
            if (data != null && !data.isEmpty()) {
                this.f70304a.addAll(data);
            }
            if (this.f70304a.size() >= total) {
                return this.f70304a;
            }
            this.f70305b.setPage(pageListResult.getPage() + 1);
            throw new CloudException(-2, "DATA_RETRY");
        }
    }

    class c implements df0.l<String, t<PageListResult<FamilyInfo>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FamilyListParams f70307a;

        class a implements df0.l<FamilyListParams, t<PageListResult<FamilyInfo>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f70309a;

            a(String str) {
                this.f70309a = str;
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public t<PageListResult<FamilyInfo>> apply(FamilyListParams familyListParams) throws Exception {
                return FamilyManagerRepository.this.f70293j.M(this.f70309a, c.this.f70307a.getPage(), 20);
            }
        }

        c(FamilyListParams familyListParams) {
            this.f70307a = familyListParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<PageListResult<FamilyInfo>> apply(String str) throws Exception {
            return ze0.q.h0(this.f70307a).P(new a(str)).R0(jf0.a.c());
        }
    }

    class d implements ze0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f70311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f70312b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f70313c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f70314d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List f70315e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f70316f;

        class a implements df0.g<Throwable> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ze0.b f70318a;

            a(ze0.b bVar) {
                this.f70318a = bVar;
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Throwable th2) throws Exception {
                this.f70318a.onError(th2);
            }
        }

        class b implements df0.g<String> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ ze0.b f70320a;

            class a implements df0.g<Throwable> {
                a() {
                }

                @Override // df0.g
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void accept(Throwable th2) throws Exception {
                    b.this.f70320a.onError(th2);
                }
            }

            /* JADX INFO: renamed from: com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository$d$b$b, reason: collision with other inner class name */
            class C0420b implements df0.a {
                C0420b() {
                }

                @Override // df0.a
                public void run() throws Exception {
                    b.this.f70320a.onComplete();
                }
            }

            b(ze0.b bVar) {
                this.f70320a = bVar;
            }

            @Override // df0.g
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(String str) throws Exception {
                d dVar = d.this;
                FamilyManagerRepository.this.V0(dVar.f70315e, dVar.f70312b, str, dVar.f70316f).l(new C0420b()).m(new a()).C();
            }
        }

        class c implements df0.l<Boolean, t<String>> {
            c() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public t<String> apply(Boolean bool) throws Exception {
                if (bool.booleanValue()) {
                    d dVar = d.this;
                    return FamilyManagerRepository.this.P(dVar.f70312b, dVar.f70313c, dVar.f70314d);
                }
                qb0.a.f("setDeviceFamilyRoom", "房间已存在");
                return ze0.q.h0(d.this.f70313c);
            }
        }

        /* JADX INFO: renamed from: com.tplink.libtpnetwork.IoTNetwork.repository.FamilyManagerRepository$d$d, reason: collision with other inner class name */
        class CallableC0421d implements Callable<Boolean> {
            CallableC0421d() {
            }

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Boolean call() throws Exception {
                return Boolean.valueOf(d.this.f70311a);
            }
        }

        d(boolean z11, String str, String str2, String str3, List list, boolean z12) {
            this.f70311a = z11;
            this.f70312b = str;
            this.f70313c = str2;
            this.f70314d = str3;
            this.f70315e = list;
            this.f70316f = z12;
        }

        @Override // ze0.d
        public void a(ze0.b bVar) throws Exception {
            ze0.q.Z(new CallableC0421d()).P(new c()).G(new b(bVar)).E(new a(bVar)).L0();
        }
    }

    class e implements df0.l<RoomBean, t<String>> {
        e() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<String> apply(RoomBean roomBean) throws Exception {
            if (roomBean == null || TextUtils.isEmpty(roomBean.getRoomId())) {
                throw new CloudException();
            }
            qb0.a.f("setDeviceFamilyRoom", "addNewRoom success");
            return ze0.q.h0(roomBean.getRoomId());
        }
    }

    class g implements df0.n<Throwable> {
        g() {
        }

        @Override // df0.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Throwable th2) throws Exception {
            if (th2 instanceof CloudException) {
                CloudException cloudException = (CloudException) th2;
                if (-2 == cloudException.getErrCode() && "DATA_RETRY".equals(cloudException.getMsg())) {
                    return true;
                }
            }
            return false;
        }
    }

    class h implements df0.l<PageListResult<RoomThingsOrder>, List<RoomThingsOrder>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f70329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FamilyListParams f70330b;

        h(List list, FamilyListParams familyListParams) {
            this.f70329a = list;
            this.f70330b = familyListParams;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<RoomThingsOrder> apply(PageListResult<RoomThingsOrder> pageListResult) throws Exception {
            if (pageListResult == null) {
                throw new IoTException(-1, "");
            }
            long total = pageListResult.getTotal();
            if (total == 0) {
                return new ArrayList();
            }
            if (this.f70329a.size() >= total) {
                return this.f70329a;
            }
            List<RoomThingsOrder> data = pageListResult.getData();
            if (data != null && !data.isEmpty()) {
                this.f70329a.addAll(data);
            }
            if (this.f70329a.size() >= total) {
                return this.f70329a;
            }
            this.f70330b.setPage(pageListResult.getPage() + 1);
            throw new CloudException(-2, "DATA_RETRY");
        }
    }

    class i implements df0.l<String, t<PageListResult<RoomThingsOrder>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FamilyListParams f70332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f70333b;

        class a implements df0.l<FamilyListParams, t<PageListResult<RoomThingsOrder>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f70335a;

            a(String str) {
                this.f70335a = str;
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public t<PageListResult<RoomThingsOrder>> apply(FamilyListParams familyListParams) throws Exception {
                yp.g gVar = FamilyManagerRepository.this.f70293j;
                String str = this.f70335a;
                i iVar = i.this;
                return gVar.h(str, iVar.f70333b, iVar.f70332a.getPage(), 20, null);
            }
        }

        i(FamilyListParams familyListParams, String str) {
            this.f70332a = familyListParams;
            this.f70333b = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<PageListResult<RoomThingsOrder>> apply(String str) throws Exception {
            return ze0.q.h0(this.f70332a).P(new a(str)).R0(jf0.a.c());
        }
    }

    class j implements df0.l<List<FamilyInfo>, List<FamilyInfo>> {
        j() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<FamilyInfo> apply(List<FamilyInfo> list) throws Exception {
            FamilyManagerRepository.this.f70294k.clear();
            if (list != null && !list.isEmpty()) {
                for (FamilyInfo familyInfo : list) {
                    FamilyManagerRepository.this.f70294k.put(familyInfo.getId(), familyInfo);
                }
            }
            FamilyManagerRepository.this.v1();
            return list;
        }
    }

    class k implements df0.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70338a;

        k(String str) {
            this.f70338a = str;
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th2) throws Exception {
            FamilyManagerRepository familyManagerRepository = FamilyManagerRepository.this;
            familyManagerRepository.f70295l = familyManagerRepository.e0(this.f70338a);
            FamilyManagerRepository.this.d1();
            FamilyManagerRepository.this.g1();
            FamilyManagerRepository.this.f1();
            FamilyManagerRepository.this.f0();
            FamilyManagerRepository.this.e1();
            FamilyManagerRepository.this.Y();
        }
    }

    class l implements df0.l<List<FamilyInfo>, FamilyInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70340a;

        l(String str) {
            this.f70340a = str;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public FamilyInfo apply(List<FamilyInfo> list) throws Exception {
            FamilyManagerRepository familyManagerRepository = FamilyManagerRepository.this;
            familyManagerRepository.f70295l = familyManagerRepository.e0(this.f70340a);
            FamilyManagerRepository.this.d1();
            FamilyManagerRepository.this.g1();
            FamilyManagerRepository.this.f1();
            FamilyManagerRepository.this.f0();
            FamilyManagerRepository.this.e1();
            FamilyManagerRepository.this.Y();
            return FamilyManagerRepository.this.f70295l;
        }
    }

    class m implements df0.l<String, t<FamilyBean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FamilyInfo f70342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f70343b;

        class a implements df0.l<FamilyInfo, FamilyBean> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public FamilyBean apply(FamilyInfo familyInfo) throws Throwable {
                FamilyBean familyBean = new FamilyBean();
                if (familyInfo != null) {
                    if (m.this.f70343b) {
                        familyBean.setFamilyId(familyInfo.getId());
                        familyBean.setFamilyName(familyInfo.getName());
                    } else {
                        familyBean.setFamilyName(familyInfo.getName());
                    }
                    m mVar = m.this;
                    FamilyManagerRepository.this.t1(familyInfo, mVar.f70343b);
                }
                return familyBean;
            }
        }

        m(FamilyInfo familyInfo, boolean z11) {
            this.f70342a = familyInfo;
            this.f70343b = z11;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<FamilyBean> apply(String str) throws Exception {
            return FamilyManagerRepository.this.f70293j.L0(str, this.f70342a).R0(jf0.a.c()).i0(new a());
        }
    }

    class n implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70346a;

        n(String str) {
            this.f70346a = str;
        }

        @Override // df0.a
        public void run() throws Exception {
            FamilyManagerRepository.this.f70294k.remove(this.f70346a);
            FamilyManagerRepository.this.v1();
        }
    }

    class o implements df0.l<String, t<RoomBean>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RoomInfo f70349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f70350c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f70351d;

        class a implements df0.l<RoomInfo, RoomBean> {
            a() {
            }

            @Override // df0.l
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public RoomBean apply(RoomInfo roomInfo) throws Throwable {
                RoomBean roomBean = new RoomBean();
                if (roomInfo != null) {
                    o oVar = o.this;
                    if (oVar.f70350c) {
                        roomBean.setRoomId(roomInfo.getId());
                        roomBean.setRoomName(roomInfo.getName());
                        roomBean.setAvatarUrl(roomInfo.getAvatarUrl());
                    } else {
                        roomBean.setRoomName(oVar.f70351d);
                    }
                    o oVar2 = o.this;
                    FamilyManagerRepository.this.A1(oVar2.f70348a, roomInfo, oVar2.f70350c);
                }
                return roomBean;
            }
        }

        o(String str, RoomInfo roomInfo, boolean z11, String str2) {
            this.f70348a = str;
            this.f70349b = roomInfo;
            this.f70350c = z11;
            this.f70351d = str2;
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public t<RoomBean> apply(String str) throws Exception {
            return FamilyManagerRepository.this.f70293j.C0(str, this.f70348a, this.f70349b).R0(jf0.a.c()).i0(new a());
        }
    }

    class p implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f70355b;

        p(String str, String str2) {
            this.f70354a = str;
            this.f70355b = str2;
        }

        @Override // df0.a
        public void run() {
            FamilyManagerRepository.this.U(this.f70354a, this.f70355b);
        }
    }

    class q implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f70357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f70358b;

        q(String str, List list) {
            this.f70357a = str;
            this.f70358b = list;
        }

        @Override // df0.a
        public void run() {
            FamilyManagerRepository.this.C1(this.f70357a, this.f70358b);
        }
    }

    class r implements Comparator<RoomInfo> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f70360a;

        r(List list) {
            this.f70360a = list;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(RoomInfo roomInfo, RoomInfo roomInfo2) {
            return this.f70360a.indexOf(roomInfo.getId()) - this.f70360a.indexOf(roomInfo2.getId());
        }
    }

    public interface s {
        void b(@NonNull List<String> list);

        void l(@NonNull List<String> list);

        void n();
    }

    public FamilyManagerRepository(zp.a aVar) {
        super(aVar);
        this.f70294k = new LinkedHashMap();
        this.f70296m = new MutableLiveData<>();
        this.f70297n = new MutableLiveData<>();
        this.f70298o = new MutableLiveData<>();
        this.f70300q = new HashMap();
        this.f70301r = new MutableLiveData<>();
        this.f70302s = new ConcurrentHashMap();
        this.f70293j = (yp.g) aVar.p().w1(yp.g.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A0(FamilyCategoryOrderResult familyCategoryOrderResult) throws Exception {
        List<String> categories;
        if (familyCategoryOrderResult == null || (categories = familyCategoryOrderResult.getCategories()) == null || categories.size() <= 0) {
            return;
        }
        k1(categories);
        e1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A1(String str, RoomInfo roomInfo, boolean z11) throws Throwable {
        FamilyInfo familyInfo = this.f70294k.get(str);
        if (familyInfo != null) {
            List<RoomInfo> rooms = familyInfo.getRooms();
            if (z11) {
                if (rooms == null) {
                    rooms = new ArrayList<>();
                }
                rooms.add(roomInfo);
                familyInfo.setRooms(rooms);
                this.f70294k.put(str, familyInfo);
            } else if (rooms != null) {
                Iterator<RoomInfo> it = rooms.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    RoomInfo next = it.next();
                    if (next.getId().equals(roomInfo.getId())) {
                        next.setName(roomInfo.getName());
                        break;
                    }
                }
            }
        }
        v1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B0(Throwable th2) throws Exception {
        qb0.a.f("Classify", "getClassify error:" + th2.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean C0(String str, List list) throws Exception {
        R0(str, list);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C1(String str, List<String> list) {
        FamilyInfo familyInfo = this.f70294k.get(str);
        if (familyInfo == null || familyInfo.getRooms() == null) {
            return;
        }
        Collections.sort(familyInfo.getRooms(), new r(list));
        h1();
        S(familyInfo.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0(Boolean bool) throws Exception {
        f1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E0(Throwable th2) throws Exception {
        f1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void F0(boolean z11) throws Exception {
        qb0.a.f("setDeviceFamilyRoom2", "设置设备房间成功 + isFromOnBoarding=" + z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G0(Integer num) throws Exception {
        a1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H0(Throwable th2) throws Exception {
        qb0.a.d("Classify", "storeAllFamilyClassifyToLocalCache error:" + th2.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.a I0(FamilyCategoryOrderParams familyCategoryOrderParams, String str) throws Exception {
        return this.f70293j.i(str, this.f70295l.getId(), familyCategoryOrderParams).G(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void J0(Throwable th2) throws Exception {
        qb0.a.f("Classify", "updateClassify error:" + th2.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e K0(ThingFamilyParams thingFamilyParams, String str) throws Exception {
        return this.f70293j.y0(str, thingFamilyParams).G(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e M0(ThingFamilyParams thingFamilyParams, final List list, final String str, final String str2, String str3) throws Exception {
        return this.f70293j.y0(str3, thingFamilyParams).G(jf0.a.c()).l(new df0.a() { // from class: f80.u
            @Override // df0.a
            public final void run() throws Exception {
                this.f75873a.L0(list, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e O0(ThingFamilyParams thingFamilyParams, final List list, final String str, final String str2, String str3) throws Exception {
        return this.f70293j.V(str3, thingFamilyParams).G(jf0.a.c()).l(new df0.a() { // from class: f80.a0
            @Override // df0.a
            public final void run() throws Exception {
                this.f75746a.N0(list, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.q<String> P(String str, String str2, String str3) {
        return z1(str, str2, str3, true).P(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e P0(List list, String str, String str2, String str3) throws Exception {
        return this.f70293j.A(str3, str, str2, new FamilyRoomThingOrderParams(list)).G(jf0.a.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e Q0(String str, RoomOrderInfo roomOrderInfo, List list, String str2) throws Exception {
        return this.f70293j.Q0(str2, str, roomOrderInfo).G(jf0.a.c()).l(new q(str, list));
    }

    private void R0(String str, @Nullable List<RoomThingsOrder> list) throws Throwable {
        qb0.a.q("HomeSort", String.format("mergeLocalAndCloudSortList local: %s\ncloud: %s", xc0.b.k(this.f70300q.get(str)), xc0.b.k(list)));
        Map<String, FamilyInfo> map = this.f70294k;
        if (map != null && map.size() > 0) {
            Set<String> setKeySet = this.f70294k.keySet();
            for (String str2 : this.f70300q.keySet()) {
                if (!setKeySet.contains(str2)) {
                    this.f70300q.remove(str2);
                    qb0.a.q("HomeSort", "mergeLocalAndCloudSortList remove local family:" + str2);
                }
            }
        }
        Map<String, FamilyRoomSortBean> map2 = this.f70300q.get(str);
        FamilyInfo familyInfo = this.f70295l;
        if (familyInfo != null && map2 != null) {
            List<RoomInfo> rooms = familyInfo.getRooms();
            ArrayList arrayList = new ArrayList();
            Iterator<RoomInfo> it = rooms.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getId());
            }
            for (String str3 : map2.keySet()) {
                if (!FamilyRoomSortBean.ROOM_ID_FAVORITE.equals(str3) && !arrayList.contains(str3)) {
                    map2.remove(str3);
                    qb0.a.q("HomeSort", "mergeLocalAndCloudSortList remove local room:" + str3);
                }
            }
        }
        if (list != null && list.size() > 0) {
            for (RoomThingsOrder roomThingsOrder : list) {
                String roomId = roomThingsOrder.getRoomId();
                if (map2 == null) {
                    map2 = new HashMap<>();
                    this.f70300q.put(str, map2);
                }
                FamilyRoomSortBean familyRoomSortBean = map2.get(roomId);
                if (familyRoomSortBean == null) {
                    y1(str, roomThingsOrder);
                } else if (familyRoomSortBean.getRecordTimestamp() > (roomThingsOrder.getRecordTimestamp() != null ? roomThingsOrder.getRecordTimestamp().longValue() : 0L)) {
                    x1(str, roomId, familyRoomSortBean.getSortList()).C();
                } else {
                    y1(str, roomThingsOrder);
                }
            }
        }
        b1();
    }

    private void S(String str) {
        FamilyInfo familyInfo = this.f70295l;
        if (familyInfo == null || str == null || !str.equals(familyInfo.getId())) {
            return;
        }
        g1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U(String str, String str2) {
        FamilyInfo familyInfo = this.f70294k.get(str);
        if (familyInfo != null) {
            Iterator<RoomInfo> it = familyInfo.getRooms().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (str2.equals(it.next().getId())) {
                    it.remove();
                    break;
                }
            }
            h1();
            S(familyInfo.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.a V0(List<String> list, String str, String str2, final boolean z11) {
        qb0.a.f("setDeviceFamilyRoom1", "deviceIds=" + xc0.b.g(list) + ", familyId=" + str + ", roomId=" + str2);
        return (z11 ? p1(str, str2, list) : o1(str, str2, list)).l(new df0.a() { // from class: f80.c0
            @Override // df0.a
            public final void run() throws Exception {
                FamilyManagerRepository.F0(z11);
            }
        });
    }

    private String W() {
        return w10.b.a(8);
    }

    private void a1() throws Throwable {
        qb0.a.q("Classify", "saveAllFamilyClassifyListLocalCache: " + xc0.b.g(this.f70302s.values()));
        w10.d.m(ac0.a.h(this.f88749b.e().getCloudUserName()), new ArrayList(this.f70302s.values()), "all_family_classify_list", "all_family_classify_list");
    }

    private ze0.q<List<FamilyInfo>> b0(FamilyListParams familyListParams) {
        return l0(familyListParams).i0(new b(new ArrayList(), familyListParams)).B0(new a());
    }

    private void b1() throws Throwable {
        qb0.a.q("HomeSort", "saveAllFamilyRoomSortListLocalCache: " + xc0.b.g(this.f70300q));
        ArrayList arrayList = new ArrayList();
        for (Map<String, FamilyRoomSortBean> map : this.f70300q.values()) {
            if (map != null) {
                arrayList.addAll(map.values());
            }
        }
        w10.d.m(ac0.a.h(this.f88749b.e().getCloudUserName()), arrayList, "all_family_room_sort_list", "all_family_room_sort_list");
    }

    private void c1() throws Throwable {
        w10.d.m(ac0.a.h(this.f88749b.e().getCloudUserName()), new ArrayList(this.f70294k.values()), "all_family_list_key", "all_family_list_key");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d1() throws Throwable {
        FamilyInfo familyInfo = this.f70295l;
        if (familyInfo == null || familyInfo.getId() == null) {
            return;
        }
        w10.d.m(ac0.a.h(this.f88749b.e().getCloudUserName()), this.f70295l, "current_family_key", "current_family_key");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FamilyInfo e0(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (FamilyInfo familyInfo : this.f70294k.values()) {
                if (str.equals(familyInfo.getId())) {
                    return familyInfo;
                }
            }
        }
        for (FamilyInfo familyInfo2 : this.f70294k.values()) {
            if (familyInfo2.isDefault()) {
                return familyInfo2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e1() {
        FamilyClassifyBean familyClassifyBean;
        qb0.a.q("Classify", "sendCurrentFamilyClassifyListEvent currentFamily: " + xc0.b.g(this.f70295l));
        FamilyInfo familyInfo = this.f70295l;
        if (familyInfo == null || (familyClassifyBean = this.f70302s.get(familyInfo.getId())) == null || familyClassifyBean.isClassifyListEmpty()) {
            this.f70301r.postValue(EnumClassifyType.defaultClassifyData());
            return;
        }
        List<String> classifyList = familyClassifyBean.getClassifyList();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = classifyList.iterator();
        while (it.hasNext()) {
            arrayList.add(EnumClassifyType.fromType(it.next()));
        }
        this.f70301r.postValue(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f1() {
        FamilyRoomSortBean familyRoomSortBean;
        qb0.a.q("HomeSort", "sendCurrentFamilyCommonSortListEvent currentFamily: " + xc0.b.g(this.f70295l));
        FamilyInfo familyInfo = this.f70295l;
        if (familyInfo != null) {
            Map<String, FamilyRoomSortBean> map = this.f70300q.get(familyInfo.getId());
            this.f70298o.postValue((map == null || (familyRoomSortBean = map.get(FamilyRoomSortBean.ROOM_ID_FAVORITE)) == null) ? null : familyRoomSortBean.getSortList());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g1() {
        this.f70297n.postValue(this.f70295l);
    }

    private void h1() {
        this.f70296m.postValue(new ArrayList(this.f70294k.values()));
    }

    private void k1(List<String> list) {
        FamilyClassifyBean familyClassifyBean = this.f70302s.get(this.f70295l.getId());
        if (familyClassifyBean != null) {
            familyClassifyBean.setClassifyList(list);
        } else {
            this.f70302s.put(this.f70295l.getId(), new FamilyClassifyBean(this.f70295l.getId(), list));
        }
        Map<String, FamilyInfo> map = this.f70294k;
        if (map != null && map.size() > 0) {
            Set<String> setKeySet = this.f70294k.keySet();
            for (String str : this.f70302s.keySet()) {
                if (!setKeySet.contains(str)) {
                    this.f70302s.remove(str);
                    qb0.a.q("Classify", "storeAllFamilyClassifyToLocalCache remove local family:" + str);
                }
            }
        }
        ze0.q.h0(1).G(new df0.g() { // from class: f80.v
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75881a.G0((Integer) obj);
            }
        }).R0(jf0.a.c()).E(new df0.g() { // from class: f80.w
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                FamilyManagerRepository.H0((Throwable) obj);
            }
        }).L0();
    }

    private ze0.q<PageListResult<FamilyInfo>> l0(FamilyListParams familyListParams) {
        return e().P(new c(familyListParams));
    }

    private ze0.q<List<RoomThingsOrder>> m0(FamilyListParams familyListParams, String str) {
        return o0(familyListParams, str).i0(new h(new ArrayList(), familyListParams)).B0(new g());
    }

    private void m1() {
        FamilyInfo familyInfo = this.f70295l;
        if (familyInfo == null || familyInfo.getId() == null) {
            this.f70295l = e0(null);
        } else if (this.f70295l.getId() != null) {
            this.f70295l = e0(this.f70295l.getId());
        }
    }

    private ze0.q<PageListResult<RoomThingsOrder>> o0(FamilyListParams familyListParams, String str) {
        return e().P(new i(familyListParams, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void N0(List<String> list, String str, String str2) {
        ThingInfo thingInfo;
        if (list == null || list.isEmpty()) {
            return;
        }
        TPIoTClientManager tPIoTClientManager = (TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class);
        new HashMap();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            BaseALIoTDevice baseALIoTDeviceS1 = tPIoTClientManager.s1(ac0.a.h(it.next()));
            ThingDevice thingDevice = baseALIoTDeviceS1 instanceof ALIoTDevice ? ((ALIoTDevice) baseALIoTDeviceS1).getThingDevice() : baseALIoTDeviceS1 instanceof ALKasaDevice ? ((ALKasaDevice) baseALIoTDeviceS1).getThingDevice() : null;
            if (thingDevice != null && (thingInfo = thingDevice.getThingInfo()) != null) {
                thingInfo.setFamilyId(str);
                thingInfo.setRoomId(str2);
            }
        }
        tPIoTClientManager.b3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t1(FamilyInfo familyInfo, boolean z11) throws Throwable {
        if (z11) {
            this.f70294k.put(familyInfo.getId(), familyInfo);
        } else {
            FamilyInfo familyInfo2 = this.f70294k.get(familyInfo.getId());
            if (familyInfo2 != null) {
                familyInfo2.setName(familyInfo.getName());
                this.f70294k.put(familyInfo.getId(), familyInfo2);
            }
        }
        v1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v1() throws Throwable {
        m1();
        d1();
        c1();
        h1();
        g1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e x0(String str, String str2) throws Exception {
        return this.f70293j.D(str2, str).G(jf0.a.c()).l(new n(str));
    }

    private ze0.a x1(final String str, final String str2, final List<String> list) {
        return e().T(new df0.l() { // from class: f80.i0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75801a.P0(list, str, str2, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.e y0(String str, String str2, String str3) throws Exception {
        return this.f70293j.i1(str3, str, str2).G(jf0.a.c()).l(new p(str, str2));
    }

    private void y1(String str, RoomThingsOrder roomThingsOrder) {
        if (roomThingsOrder == null || str == null) {
            return;
        }
        Map<String, FamilyRoomSortBean> map = this.f70300q.get(str);
        if (map == null) {
            map = new HashMap<>();
            this.f70300q.put(str, map);
        }
        FamilyRoomSortBean familyRoomSortBean = map.get(roomThingsOrder.getRoomId());
        String roomId = FamilyRoomSortBean.ROOM_ID_FAVORITE;
        if (familyRoomSortBean == null) {
            familyRoomSortBean = new FamilyRoomSortBean();
            map.put(roomThingsOrder.isFavorite() ? FamilyRoomSortBean.ROOM_ID_FAVORITE : roomThingsOrder.getRoomId(), familyRoomSortBean);
        }
        familyRoomSortBean.setFamilyId(str);
        familyRoomSortBean.setSortList(roomThingsOrder.getThingOrders());
        familyRoomSortBean.setRecordTimestamp(roomThingsOrder.getRecordTimestamp().longValue());
        if (!roomThingsOrder.isFavorite()) {
            roomId = roomThingsOrder.getRoomId();
        }
        familyRoomSortBean.setRoomId(roomId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.q z0(String str) throws Exception {
        return this.f70293j.N0(str, this.f70295l.getId()).R0(jf0.a.c());
    }

    public ze0.a B1(final String str, final List<String> list) {
        final RoomOrderInfo roomOrderInfo = new RoomOrderInfo();
        roomOrderInfo.setRoomIds(list);
        return e().T(new df0.l() { // from class: f80.h0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75792a.Q0(str, roomOrderInfo, list, (String) obj);
            }
        });
    }

    public ze0.a Q(List<String> list, String str, String str2, String str3, boolean z11, boolean z12) {
        return ze0.a.g(new d(z11, str, str2, str3, list, z12)).G(jf0.a.c());
    }

    public ze0.q<FamilyInfo> R(String str) {
        return a0().i0(new l(str)).E(new k(str));
    }

    public void S0() {
        s sVar = this.f70299p;
        if (sVar != null) {
            sVar.n();
        }
    }

    public ze0.a T(final String str) {
        return e().T(new df0.l() { // from class: f80.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75859a.x0(str, (String) obj);
            }
        });
    }

    public void T0(@Nullable List<String> list) {
        if (this.f70299p == null || list == null || list.isEmpty()) {
            return;
        }
        this.f70299p.l(list);
    }

    public void U0(@Nullable List<String> list) {
        if (this.f70299p == null || list == null || list.isEmpty()) {
            return;
        }
        this.f70299p.b(list);
    }

    public ze0.a V(final String str, final String str2) {
        return e().T(new df0.l() { // from class: f80.f0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75776a.y0(str, str2, (String) obj);
            }
        });
    }

    public void W0() {
        List<FamilyClassifyBean> arrayList;
        try {
            arrayList = w10.d.e(ac0.a.h(this.f88749b.e().getCloudUserName()), "all_family_classify_list", "all_family_classify_list", FamilyClassifyBean.class);
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        this.f70302s.clear();
        if (arrayList != null && !arrayList.isEmpty()) {
            for (FamilyClassifyBean familyClassifyBean : arrayList) {
                this.f70302s.put(familyClassifyBean.getFamilyId(), familyClassifyBean);
            }
        }
        qb0.a.q("Classify", "restoreAllFamilyClassifyListLocalCache: " + xc0.b.g(this.f70302s));
        e1();
    }

    public List<FamilyInfo> X() {
        return this.f70294k == null ? new ArrayList() : new ArrayList(this.f70294k.values());
    }

    public void X0() {
        List<FamilyRoomSortBean> arrayList;
        try {
            arrayList = w10.d.e(ac0.a.h(this.f88749b.e().getCloudUserName()), "all_family_room_sort_list", "all_family_room_sort_list", FamilyRoomSortBean.class);
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        this.f70300q.clear();
        if (arrayList != null && !arrayList.isEmpty()) {
            for (FamilyRoomSortBean familyRoomSortBean : arrayList) {
                if (familyRoomSortBean != null) {
                    Map<String, FamilyRoomSortBean> map = this.f70300q.get(familyRoomSortBean.getFamilyId());
                    if (map == null) {
                        map = new HashMap<>();
                        this.f70300q.put(familyRoomSortBean.getFamilyId(), map);
                    }
                    map.put(familyRoomSortBean.getRoomId(), familyRoomSortBean);
                }
            }
        }
        qb0.a.q("HomeSort", "restoreAllFamilyRoomListLocalCache: " + xc0.b.g(this.f70300q));
        f1();
    }

    public void Y() {
        if (this.f70295l != null) {
            e().P(new df0.l() { // from class: f80.x
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f75886a.z0((String) obj);
                }
            }).G(new df0.g() { // from class: f80.y
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f75891a.A0((FamilyCategoryOrderResult) obj);
                }
            }).E(new df0.g() { // from class: f80.z
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    FamilyManagerRepository.B0((Throwable) obj);
                }
            }).L0();
        }
    }

    public void Y0() {
        List<FamilyInfo> arrayList;
        try {
            arrayList = w10.d.e(ac0.a.h(this.f88749b.e().getCloudUserName()), "all_family_list_key", "all_family_list_key", FamilyInfo.class);
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        this.f70294k.clear();
        if (arrayList != null && !arrayList.isEmpty()) {
            for (FamilyInfo familyInfo : arrayList) {
                this.f70294k.put(familyInfo.getId(), familyInfo);
            }
        }
        h1();
    }

    public LiveData<List<EnumClassifyType>> Z() {
        return this.f70301r;
    }

    public void Z0() {
        FamilyInfo familyInfo = (FamilyInfo) w10.d.d(ac0.a.h(this.f88749b.e().getCloudUserName()), "current_family_key", "current_family_key", FamilyInfo.class);
        if (familyInfo == null || familyInfo.getId() == null) {
            return;
        }
        this.f70295l = familyInfo;
        g1();
    }

    public ze0.q<List<FamilyInfo>> a0() {
        xc0.g.a();
        return b0(new FamilyListParams(0)).i0(new j());
    }

    public ze0.q<Boolean> c0(final String str) {
        qb0.a.q("HomeSort", "getCommonDeviceGroupSortList");
        return n0(str).i0(new df0.l() { // from class: f80.b0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75755a.C0(str, (List) obj);
            }
        }).t0(Boolean.FALSE);
    }

    public FamilyInfo d0() {
        return this.f70295l;
    }

    public void f0() {
        qb0.a.q("HomeSort", "getCurrentFamilyCommonOrderAndSend currentFamily: " + xc0.b.g(this.f70295l));
        FamilyInfo familyInfo = this.f70295l;
        if (familyInfo != null) {
            c0(familyInfo.getId()).G(new df0.g() { // from class: f80.j0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f75808a.D0((Boolean) obj);
                }
            }).E(new df0.g() { // from class: f80.k0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f75814a.E0((Throwable) obj);
                }
            }).L0();
        }
    }

    public MutableLiveData<List<String>> g0() {
        return this.f70298o;
    }

    @Nullable
    public List<String> h0() {
        Map<String, FamilyRoomSortBean> map;
        FamilyRoomSortBean familyRoomSortBean;
        FamilyInfo familyInfo = this.f70295l;
        if (familyInfo == null || (map = this.f70300q.get(familyInfo.getId())) == null || (familyRoomSortBean = map.get(FamilyRoomSortBean.ROOM_ID_FAVORITE)) == null) {
            return null;
        }
        return familyRoomSortBean.getSortList();
    }

    public MutableLiveData<FamilyInfo> i0() {
        return this.f70297n;
    }

    public void i1(s sVar) {
        this.f70299p = sVar;
    }

    @Nullable
    public Map<String, FamilyRoomSortBean> j0() {
        FamilyInfo familyInfo = this.f70295l;
        if (familyInfo != null) {
            return this.f70300q.get(familyInfo.getId());
        }
        return null;
    }

    public ze0.a j1(String str, String str2, String str3, String str4, boolean z11, boolean z12) {
        return Q(Collections.singletonList(str), str2, str3, str4, z11, z12);
    }

    public MutableLiveData<List<FamilyInfo>> k0() {
        return this.f70296m;
    }

    public void l1(List<EnumClassifyType> list) {
        if (this.f70295l != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<EnumClassifyType> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getClassifyType());
            }
            k1(arrayList);
            e1();
            final FamilyCategoryOrderParams familyCategoryOrderParams = new FamilyCategoryOrderParams(arrayList);
            e().T(new df0.l() { // from class: f80.d0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f75767a.I0(familyCategoryOrderParams, (String) obj);
                }
            }).m(new df0.g() { // from class: f80.e0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    FamilyManagerRepository.J0((Throwable) obj);
                }
            }).C();
        }
    }

    public ze0.q<List<RoomThingsOrder>> n0(String str) {
        return m0(new FamilyListParams(0), str).i0(new f());
    }

    public ze0.a n1(String str, String str2, List<DeviceBean> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<DeviceBean> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getDeviceId());
        }
        final ThingFamilyParams thingFamilyParams = new ThingFamilyParams(str, str2, arrayList);
        return e().T(new df0.l() { // from class: f80.r
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75854a.K0(thingFamilyParams, (String) obj);
            }
        });
    }

    public ze0.a o1(final String str, final String str2, final List<String> list) {
        final ThingFamilyParams thingFamilyParams = new ThingFamilyParams(str, str2, list);
        return e().T(new df0.l() { // from class: f80.g0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75782a.M0(thingFamilyParams, list, str, str2, (String) obj);
            }
        });
    }

    public String p0(String str, String str2) {
        FamilyInfo familyInfo;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (familyInfo = this.f70294k.get(str)) != null) {
            for (RoomInfo roomInfo : familyInfo.getRooms()) {
                if (str2.equals(roomInfo.getId())) {
                    return roomInfo.getName();
                }
            }
        }
        return null;
    }

    public ze0.a p1(final String str, final String str2, final List<String> list) {
        final ThingFamilyParams thingFamilyParams = new ThingFamilyParams(str, str2, list);
        return e().T(new df0.l() { // from class: f80.t
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75866a.O0(thingFamilyParams, list, str, str2, (String) obj);
            }
        });
    }

    public boolean q0(FamilyInfo familyInfo) {
        if (this.f70295l == null || familyInfo == null) {
            return false;
        }
        return TextUtils.isEmpty(familyInfo.getId()) ? this.f70295l.isDefault() : familyInfo.getId().equals(this.f70295l.getId());
    }

    public boolean r0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals(this.f70295l.getId());
    }

    public void r1(List<String> list, String str, String str2) {
        N0(list, str, str2);
    }

    public boolean s0(boolean z11, boolean z12, boolean z13, String str) {
        if (z11) {
            return z13;
        }
        if (!z12 || this.f70295l == null) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return this.f70295l.isDefault() && z13;
        }
        if (str.equals(this.f70295l.getId()) && z13) {
            return true;
        }
        return !this.f70294k.containsKey(str) && z13 && this.f70295l.isDefault();
    }

    public ze0.q<FamilyBean> s1(String str, String str2, boolean z11) {
        if (str == null) {
            str = W();
        }
        return e().P(new m(new FamilyInfo(str, str2), z11));
    }

    public boolean t0(boolean z11, String str) {
        if (this.f70295l == null) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return this.f70295l.isDefault() && z11;
        }
        if (str.equals(this.f70295l.getId()) && z11) {
            return true;
        }
        return !this.f70294k.containsKey(str) && z11 && this.f70295l.isDefault();
    }

    public boolean u0(boolean z11, boolean z12, String str) {
        if (z11 || !z12 || this.f70295l == null) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return this.f70295l.isDefault();
        }
        if (str.equals(this.f70295l.getId())) {
            return true;
        }
        return !this.f70294k.containsKey(str) && this.f70295l.isDefault();
    }

    public ze0.a u1(String str, List<String> list) {
        return w1(str, FamilyRoomSortBean.ROOM_ID_FAVORITE, list);
    }

    public boolean v0(String str) {
        if (this.f70295l == null) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return this.f70295l.isDefault();
        }
        if (str.equals(this.f70295l.getId())) {
            return true;
        }
        return !this.f70294k.containsKey(str) && this.f70295l.isDefault();
    }

    public boolean w0() {
        Map<String, FamilyInfo> map = this.f70294k;
        return map == null || map.isEmpty();
    }

    public ze0.a w1(String str, String str2, List<String> list) throws Throwable {
        Map<String, FamilyRoomSortBean> map = this.f70300q.get(str);
        if (map == null) {
            map = new HashMap<>();
            this.f70300q.put(str, map);
        }
        FamilyRoomSortBean familyRoomSortBean = map.get(str2);
        if (familyRoomSortBean == null) {
            map.put(str2, new FamilyRoomSortBean(str, str2, list, System.currentTimeMillis()));
        } else {
            familyRoomSortBean.updateRecordTimestampNow();
            familyRoomSortBean.setSortList(list);
        }
        b1();
        return x1(str, str2, list);
    }

    public ze0.q<RoomBean> z1(@Nullable String str, String str2, @Nullable String str3, boolean z11) {
        if (str2 == null) {
            str2 = W();
        }
        RoomInfo roomInfo = new RoomInfo();
        roomInfo.setId(str2);
        roomInfo.setName(str3);
        return e().P(new o(str, roomInfo, z11, str3));
    }

    class f implements df0.l<List<RoomThingsOrder>, List<RoomThingsOrder>> {
        f() {
        }

        @Override // df0.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<RoomThingsOrder> apply(List<RoomThingsOrder> list) throws Exception {
            return list;
        }
    }
}
