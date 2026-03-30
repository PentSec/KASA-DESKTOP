package y70;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpmediaother.database.model.FileMemoryInfo;
import com.tplink.libtpmediaother.database.model.FileMemoryInfoDao;
import com.tplink.libtpmediaother.memory.MemoryBean;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import org.greenrobot.greendao.query.QueryBuilder;
import org.greenrobot.greendao.query.WhereCondition;

/* JADX INFO: compiled from: MemoryManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class r {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f93155f = "r";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static r f93156g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<WeakReference<s>> f93157a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<WeakReference<t>> f93158b = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<MemoryBean> f93160d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f93161e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ExecutorService f93159c = Executors.newSingleThreadExecutor(new a());

    /* JADX INFO: compiled from: MemoryManager.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f93162a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("pool-MemoryManager.executorService-" + this.f93162a.incrementAndGet());
            return thread;
        }
    }

    /* JADX INFO: compiled from: MemoryManager.java */
    public interface b {
        void a(t tVar);
    }

    /* JADX INFO: compiled from: MemoryManager.java */
    public interface c {
        void a(s sVar);
    }

    /* JADX INFO: compiled from: MemoryManager.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f93164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<String> f93165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f93166c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f93167d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f93168e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Boolean f93169f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Boolean f93170g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Boolean f93171h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Boolean f93172i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Boolean f93173j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Boolean f93174k;

        public d a(String str) {
            this.f93167d = str;
            return this;
        }

        public QueryBuilder b(int i11, int i12) {
            boolean z11;
            boolean z12;
            StringBuilder sb2 = new StringBuilder();
            if (this.f93164a != null) {
                sb2.append("UTC_TIMESTAMP = ");
                sb2.append("'");
                sb2.append(this.f93164a);
                sb2.append("'");
                z11 = true;
            } else {
                z11 = false;
            }
            if (this.f93166c != null) {
                if (z11) {
                    sb2.append(" AND ");
                }
                sb2.append(" DEVICE_ID_MD5 = ");
                sb2.append("'");
                sb2.append(this.f93166c);
                sb2.append("'");
                z11 = true;
            }
            if (this.f93167d != null) {
                if (z11) {
                    sb2.append(" AND ");
                }
                sb2.append(" ASSOCIATED_ACCOUNT IN (");
                sb2.append("'");
                sb2.append(this.f93167d);
                sb2.append("','");
                sb2.append(RtspHeaders.Names.PUBLIC);
                sb2.append("')");
                z11 = true;
            }
            Boolean bool = this.f93168e;
            if ((bool != null || this.f93169f != null) && ((org.apache.commons.lang.b.d(bool) && !org.apache.commons.lang.b.d(this.f93169f)) || (!org.apache.commons.lang.b.d(this.f93168e) && org.apache.commons.lang.b.d(this.f93169f)))) {
                if (z11) {
                    sb2.append(" AND ");
                }
                if (org.apache.commons.lang.b.d(this.f93168e)) {
                    sb2.append(" IS_FAVORITE = ");
                    sb2.append(1);
                } else {
                    sb2.append(" IS_FAVORITE = ");
                    sb2.append(0);
                }
                z11 = true;
            }
            Boolean bool2 = this.f93171h;
            if ((bool2 != null || this.f93170g != null || this.f93172i != null || this.f93173j != null) && (!org.apache.commons.lang.b.d(bool2) || !org.apache.commons.lang.b.d(this.f93170g) || !org.apache.commons.lang.b.d(this.f93172i) || !org.apache.commons.lang.b.d(this.f93173j))) {
                if (org.apache.commons.lang.b.d(this.f93171h)) {
                    if (z11) {
                        sb2.append(" AND (");
                    }
                    sb2.append(" FILE_ABSOLUTE_PATH LIKE ");
                    sb2.append("'");
                    sb2.append("%.jpg");
                    sb2.append("'");
                    z11 = true;
                }
                if (org.apache.commons.lang.b.d(this.f93170g) || org.apache.commons.lang.b.d(this.f93172i) || org.apache.commons.lang.b.d(this.f93173j)) {
                    if (z11) {
                        if (org.apache.commons.lang.b.d(this.f93171h)) {
                            sb2.append(" OR ");
                        } else {
                            sb2.append(" AND ");
                        }
                    }
                    sb2.append("(");
                    if (org.apache.commons.lang.b.d(this.f93170g)) {
                        sb2.append(" FILE_CATEGORY == ");
                        sb2.append(FileMemoryInfo.FileCategory.RECORD_VIDEO.value());
                        sb2.append(" AND ");
                        sb2.append(" FILE_ABSOLUTE_PATH NOT LIKE ");
                        sb2.append("'");
                        sb2.append("%cloudvideo%");
                        sb2.append("'");
                        sb2.append(" AND ");
                        sb2.append(" FILE_ABSOLUTE_PATH LIKE ");
                        sb2.append("'");
                        sb2.append("%.mp4");
                        sb2.append("'");
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (org.apache.commons.lang.b.d(this.f93172i)) {
                        if (z12) {
                            sb2.append(" OR ");
                        }
                        sb2.append("(");
                        sb2.append(" FILE_CATEGORY == ");
                        sb2.append(FileMemoryInfo.FileCategory.CATEGORY_CLOUD_VIDEO.value());
                        sb2.append(" OR ");
                        sb2.append(" FILE_ABSOLUTE_PATH LIKE ");
                        sb2.append("'");
                        sb2.append("%cloudvideo%");
                        sb2.append("'");
                        sb2.append(")");
                        sb2.append(" AND ");
                        sb2.append(" FILE_ABSOLUTE_PATH LIKE ");
                        sb2.append("'");
                        sb2.append("%.mp4");
                        sb2.append("'");
                        z12 = true;
                    }
                    if (org.apache.commons.lang.b.d(this.f93173j)) {
                        if (z12) {
                            sb2.append(" OR ");
                        }
                        sb2.append(" FILE_CATEGORY == ");
                        sb2.append(FileMemoryInfo.FileCategory.CATEGORY_SUMMARY_VIDEO.value());
                        sb2.append(" AND ");
                        sb2.append(" FILE_ABSOLUTE_PATH LIKE ");
                        sb2.append("'");
                        sb2.append("%.mp4");
                        sb2.append("'");
                    }
                    sb2.append(")");
                }
                if (org.apache.commons.lang.b.d(this.f93171h) && z11) {
                    sb2.append(" ) ");
                }
                z11 = true;
            }
            List<String> list = this.f93165b;
            if (list != null && list.size() > 0) {
                if (z11) {
                    sb2.append(" AND ");
                }
                sb2.append(" DEVICE_ALIAS IN (");
                for (int i13 = 0; i13 < this.f93165b.size(); i13++) {
                    String str = this.f93165b.get(i13);
                    if (i13 != 0) {
                        sb2.append(SSLClient.COMMA);
                    }
                    sb2.append("'");
                    sb2.append(str);
                    sb2.append("'");
                }
                sb2.append(")");
                z11 = true;
            }
            if (this.f93174k != null) {
                if (z11) {
                    sb2.append(" AND ");
                }
                if (org.apache.commons.lang.b.d(this.f93174k)) {
                    sb2.append(" IS_DELETED_BY_USER = ");
                    sb2.append(1);
                } else {
                    sb2.append(" IS_DELETED_BY_USER = ");
                    sb2.append(0);
                }
            }
            QueryBuilder<FileMemoryInfo> queryBuilder = z70.d.a().b().queryBuilder();
            if (!z70.s.a(sb2.toString())) {
                queryBuilder.where(new WhereCondition.StringCondition(sb2.toString()), new WhereCondition[0]);
            }
            if (i11 != -1 && i12 != -1) {
                int i14 = i11 * i12;
                if (i14 < 0) {
                    i14 = 0;
                }
                queryBuilder.offset(i14).limit(i12);
            }
            queryBuilder.orderDesc(FileMemoryInfoDao.Properties.UtcTimestamp);
            return queryBuilder;
        }

        public d c(List<String> list) {
            this.f93165b = list;
            return this;
        }

        public d d(String str) {
            this.f93166c = str;
            return this;
        }

        public d e(Boolean bool) {
            this.f93172i = bool;
            return this;
        }

        public d f(Boolean bool) {
            this.f93168e = bool;
            return this;
        }

        public d g(Boolean bool) {
            this.f93171h = bool;
            return this;
        }

        public d h(Boolean bool) {
            this.f93173j = bool;
            return this;
        }

        public d i(Boolean bool) {
            this.f93169f = bool;
            return this;
        }

        public d j(Boolean bool) {
            this.f93170g = bool;
            return this;
        }
    }

    private r() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(final List list) {
        p(this.f93158b, new b() { // from class: y70.h
            @Override // y70.r.b
            public final void a(t tVar) {
                tVar.a(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void B(t tVar) {
        tVar.a(new ArrayList(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        p(this.f93158b, new b() { // from class: y70.g
            @Override // y70.r.b
            public final void a(t tVar) {
                r.B(tVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() {
        List<FileMemoryInfo> listQueryRaw;
        try {
            final ArrayList arrayList = new ArrayList();
            try {
                listQueryRaw = z70.d.a().b().queryRaw(" WHERE DEVICE_ID_MD5 IS NOT NULL GROUP BY DEVICE_ALIAS ", new String[0]);
            } catch (Throwable th2) {
                qb0.a.f(f93155f, Log.getStackTraceString(th2));
                listQueryRaw = null;
            }
            if (listQueryRaw != null && listQueryRaw.size() > 0) {
                for (FileMemoryInfo fileMemoryInfo : listQueryRaw) {
                    y70.a aVar = new y70.a();
                    aVar.d(fileMemoryInfo.c());
                    aVar.f(v(fileMemoryInfo, fileMemoryInfo.c()));
                    aVar.g(u(fileMemoryInfo, fileMemoryInfo.c()));
                    aVar.h(fileMemoryInfo.k());
                    aVar.e(fileMemoryInfo.d());
                    arrayList.add(aVar);
                }
            }
            this.f93161e.post(new Runnable() { // from class: y70.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f93142a.A(arrayList);
                }
            });
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f93161e.post(new Runnable() { // from class: y70.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f93144a.C();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(final List list) {
        x(this.f93157a, new c() { // from class: y70.f
            @Override // y70.r.c
            public final void a(s sVar) {
                sVar.c(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(QueryBuilder queryBuilder) {
        List<FileMemoryInfo> list = queryBuilder.list();
        final ArrayList arrayList = new ArrayList();
        for (FileMemoryInfo fileMemoryInfo : list) {
            MemoryBean memoryBean = new MemoryBean();
            memoryBean.setTimestamp(Long.valueOf(fileMemoryInfo.m()).longValue());
            memoryBean.setMark(fileMemoryInfo.i());
            memoryBean.setDeviceAlias(v(fileMemoryInfo, fileMemoryInfo.c()));
            memoryBean.setVideoLength(fileMemoryInfo.n());
            memoryBean.setLocationName(u(fileMemoryInfo, fileMemoryInfo.c()));
            memoryBean.setFileCategory(fileMemoryInfo.f());
            memoryBean.setViewRatio(fileMemoryInfo.o());
            memoryBean.setImageAngle(fileMemoryInfo.g());
            String strE = fileMemoryInfo.e();
            if (strE.endsWith(".mp4")) {
                memoryBean.setVideoPath(strE);
                if (z70.s.a(fileMemoryInfo.l())) {
                    memoryBean.setThumbnailPath(strE);
                } else {
                    memoryBean.setThumbnailPath(fileMemoryInfo.l());
                }
            } else {
                memoryBean.setThumbnailPath(strE);
            }
            memoryBean.setDeviceAvatarUrl(fileMemoryInfo.k());
            arrayList.add(memoryBean);
        }
        this.f93161e.post(new Runnable() { // from class: y70.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f93152a.F(arrayList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void H(FileMemoryInfo fileMemoryInfo) {
        fileMemoryInfo.x(true);
        File file = new File(fileMemoryInfo.e());
        if (file.exists()) {
            file.delete();
        }
        if (z70.s.a(fileMemoryInfo.l())) {
            return;
        }
        File file2 = new File(fileMemoryInfo.l());
        File parentFile = file2.getParentFile();
        if (file2.exists()) {
            file2.delete();
        }
        if (parentFile.exists() && parentFile.list().length == 0) {
            parentFile.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            z70.o.m(((MemoryBean) it.next()).getTimestamp(), new h80.b() { // from class: y70.p
                @Override // h80.b
                public final void a(Object obj) {
                    r.H((FileMemoryInfo) obj);
                }
            });
        }
        x(this.f93157a, new c() { // from class: y70.q
            @Override // y70.r.c
            public final void a(s sVar) {
                sVar.a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void J(MemoryBean memoryBean, FileMemoryInfo fileMemoryInfo) {
        fileMemoryInfo.y(memoryBean.isMark());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final MemoryBean memoryBean = (MemoryBean) it.next();
            z70.o.I(memoryBean.getTimestamp(), new h80.b() { // from class: y70.l
                @Override // h80.b
                public final void a(Object obj) {
                    r.J(memoryBean, (FileMemoryInfo) obj);
                }
            });
        }
        x(this.f93157a, new c() { // from class: y70.m
            @Override // y70.r.c
            public final void a(s sVar) {
                sVar.b();
            }
        });
    }

    private void M(final QueryBuilder<FileMemoryInfo> queryBuilder) {
        this.f93159c.submit(new Runnable() { // from class: y70.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f93149a.G(queryBuilder);
            }
        });
    }

    private String u(FileMemoryInfo fileMemoryInfo, String str) {
        if (z70.r.a(str)) {
            TPIoTClientManager.W0(str);
        }
        return fileMemoryInfo.j();
    }

    private String v(FileMemoryInfo fileMemoryInfo, String str) {
        BaseALIoTDevice baseALIoTDeviceW0;
        return (!z70.r.a(str) || (baseALIoTDeviceW0 = TPIoTClientManager.W0(str)) == null) ? fileMemoryInfo.b() : baseALIoTDeviceW0.getDeviceName();
    }

    public static r w() {
        if (f93156g == null) {
            synchronized (r.class) {
                if (f93156g == null) {
                    f93156g = new r();
                }
            }
        }
        return f93156g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean y(List list) throws Exception {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MemoryBean memoryBean = (MemoryBean) it.next();
            String videoPath = memoryBean.getVideoPath();
            if (memoryBean.getVideoPath() == null) {
                videoPath = memoryBean.getThumbnailPath();
            }
            File file = new File(videoPath);
            String name = file.getName();
            if (file.exists()) {
                if (memoryBean.getVideoPath() == null) {
                    a80.d.M(videoPath, name);
                } else {
                    a80.d.L(videoPath, name);
                }
            }
        }
        return Boolean.TRUE;
    }

    public void L() {
        this.f93159c.submit(new Runnable() { // from class: y70.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f93154a.D();
            }
        });
    }

    public void N(d dVar) {
        if (dVar != null) {
            M(dVar.b(-1, -1));
        }
    }

    public void O(MemoryBean memoryBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(memoryBean);
        P(arrayList);
    }

    public void P(final List<MemoryBean> list) {
        this.f93159c.submit(new Runnable() { // from class: y70.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f93140a.I(list);
            }
        });
    }

    public void Q(MemoryBean memoryBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(memoryBean);
        R(arrayList);
    }

    public void R(final List<MemoryBean> list) {
        this.f93159c.submit(new Runnable() { // from class: y70.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f93147a.K(list);
            }
        });
    }

    public void S(t tVar) {
        if (tVar != null) {
            for (int size = this.f93158b.size() - 1; size >= 0; size--) {
                if (tVar.equals(this.f93158b.get(size).get())) {
                    this.f93158b.set(size, new WeakReference<>(null));
                    return;
                }
            }
        }
    }

    public void T(s sVar) {
        if (sVar != null) {
            for (int size = this.f93157a.size() - 1; size >= 0; size--) {
                if (sVar.equals(this.f93157a.get(size).get())) {
                    this.f93157a.set(size, new WeakReference<>(null));
                    return;
                }
            }
        }
    }

    public void U(List<MemoryBean> list) {
        this.f93160d.clear();
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f93160d.addAll(list);
    }

    public void n(t tVar) {
        if (tVar != null) {
            for (int size = this.f93158b.size() - 1; size >= 0; size--) {
                t tVar2 = this.f93158b.get(size).get();
                if (tVar2 != null && tVar2.equals(tVar)) {
                    return;
                }
            }
            this.f93158b.add(new WeakReference<>(tVar));
        }
    }

    public void o(s sVar) {
        if (sVar != null) {
            for (int size = this.f93157a.size() - 1; size >= 0; size--) {
                s sVar2 = this.f93157a.get(size).get();
                if (sVar2 != null && sVar2.equals(sVar)) {
                    return;
                }
            }
            this.f93157a.add(new WeakReference<>(sVar));
        }
    }

    public void p(ArrayList<WeakReference<t>> arrayList, b bVar) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        int i11 = 0;
        while (i11 < arrayList.size()) {
            WeakReference<t> weakReference = arrayList.get(i11);
            if (weakReference.get() != null) {
                bVar.a(weakReference.get());
                i11++;
            } else {
                arrayList.remove(i11);
            }
        }
    }

    public void q() {
        this.f93160d.clear();
    }

    public ze0.q<Boolean> r(List<MemoryBean> list) {
        return ze0.q.h0(list).i0(new df0.l() { // from class: y70.k
            @Override // df0.l
            public final Object apply(Object obj) {
                return r.y((List) obj);
            }
        }).R0(jf0.a.b(this.f93159c)).o0(bf0.a.a());
    }

    public ze0.q<Boolean> s(MemoryBean memoryBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(memoryBean);
        return r(arrayList);
    }

    public List<MemoryBean> t() {
        return this.f93160d;
    }

    public void x(ArrayList<WeakReference<s>> arrayList, c cVar) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        int i11 = 0;
        while (i11 < arrayList.size()) {
            WeakReference<s> weakReference = arrayList.get(i11);
            if (weakReference.get() != null) {
                cVar.a(weakReference.get());
                i11++;
            } else {
                arrayList.remove(i11);
            }
        }
    }
}
