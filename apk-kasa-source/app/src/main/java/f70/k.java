package f70;

import android.text.TextUtils;
import com.google.android.gms.common.util.CollectionUtils;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Task;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import com.tplink.libtpinappmessaging.model.IAMException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: BannerMessageModule.java */
/* JADX INFO: loaded from: classes6.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IAMRepository f75717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f75718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<HitTask> f75719c = new ArrayList();

    public k(IAMRepository iAMRepository) {
        this.f75717a = iAMRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        ze0.q.a0(this.f75719c).G(new df0.g() { // from class: f70.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75713a.q((HitTask) obj);
            }
        }).E(new df0.g() { // from class: f70.i
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                k.r((Throwable) obj);
            }
        }).R0(jf0.a.b(i70.a.a())).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void u(k70.b bVar, Task task) {
        if (bVar == null || !bVar.c()) {
            return;
        }
        y(task);
    }

    private void n() {
        this.f75717a.W0().P(new df0.l() { // from class: f70.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75698a.s((List) obj);
            }
        }).P(new df0.l() { // from class: f70.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return k.t((HitTask) obj);
            }
        }).N(new c()).G(new df0.g() { // from class: f70.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75704a.v((Task) obj);
            }
        }).E(new df0.g() { // from class: f70.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                k.w((Throwable) obj);
            }
        }).B(new df0.a() { // from class: f70.f
            @Override // df0.a
            public final void run() {
                this.f75705a.k();
            }
        }).R0(jf0.a.b(i70.a.a())).L0();
    }

    private boolean o(Map<String, String> map, Task task) {
        List<BannerMaterial> materialList = task.getMaterialList();
        if (CollectionUtils.isEmpty(materialList)) {
            return false;
        }
        for (BannerMaterial bannerMaterial : materialList) {
            if (!map.containsKey(bannerMaterial.getMaterialId()) || p(bannerMaterial.getMaterialId(), bannerMaterial.getVersion())) {
                return false;
            }
        }
        return true;
    }

    private boolean p(String str, int i11) {
        if (i11 == 0) {
            return false;
        }
        Map<String, Integer> mapM0 = this.f75717a.M0();
        return mapM0.get(str) == null || mapM0.get(str).intValue() != i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(HitTask hitTask) throws Exception {
        this.f75718b = this.f75717a.O0();
        List<Task> taskList = hitTask.getTaskList();
        if (CollectionUtils.isEmpty(taskList)) {
            return;
        }
        Iterator<Task> it = taskList.iterator();
        while (it.hasNext()) {
            List<BannerMaterial> materialList = it.next().getMaterialList();
            if (!CollectionUtils.isEmpty(materialList)) {
                for (BannerMaterial bannerMaterial : materialList) {
                    l70.g.a("IAC -> handleAllMessages: " + bannerMaterial.toString());
                    if (!this.f75718b.containsKey(bannerMaterial.getMaterialId()) || p(bannerMaterial.getMaterialId(), bannerMaterial.getVersion())) {
                        this.f75717a.D0(bannerMaterial.getMaterialId(), bannerMaterial.getImageUrl(), bannerMaterial.getVersion());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(Throwable th2) throws Exception {
        IAMException iAMException = new IAMException(-1, th2.getMessage());
        l70.g.a("IAC -> handleAllMessages:doOnError=" + th2.getMessage());
        l70.i.d(iAMException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t s(List list) throws Exception {
        l70.g.a("BannerMessageModule: handleShowMessage filter bannerTask");
        this.f75719c.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HitTask hitTask = (HitTask) it.next();
            if (HitTask.PushType.BANNER.equals(hitTask.getPushType())) {
                this.f75719c.add(hitTask);
            }
        }
        if (this.f75719c.isEmpty() || CollectionUtils.isEmpty(this.f75719c.get(0).getTaskList())) {
            l70.i.e(new k70.a());
        }
        return ze0.q.a0(this.f75719c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t t(HitTask hitTask) throws Exception {
        return ze0.q.a0(hitTask.getTaskList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(final Task task) throws Exception {
        l70.g.a("BannerMessageModule: handleShowMessage filter show task");
        this.f75718b = this.f75717a.O0();
        List<BannerMaterial> materialList = task.getMaterialList();
        if (CollectionUtils.isEmpty(materialList)) {
            return;
        }
        if (o(this.f75718b, task)) {
            l70.g.b("BannerMessageModule: hasAllDone ok");
            y(task);
            return;
        }
        for (BannerMaterial bannerMaterial : materialList) {
            if (!this.f75718b.containsKey(bannerMaterial.getMaterialId()) || p(bannerMaterial.getMaterialId(), bannerMaterial.getVersion())) {
                this.f75717a.F0(bannerMaterial.getMaterialId(), bannerMaterial.getImageUrl(), bannerMaterial.getVersion()).G(new df0.g() { // from class: f70.g
                    @Override // df0.g
                    public final void accept(Object obj) throws Exception {
                        this.f75709a.u(task, (k70.b) obj);
                    }
                }).R0(jf0.a.b(i70.a.a())).L0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void w(Throwable th2) throws Exception {
        l70.i.d(new IAMException(-1, th2.getMessage()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int x(BannerMaterial bannerMaterial, BannerMaterial bannerMaterial2) {
        return bannerMaterial.getSequence() - bannerMaterial2.getSequence();
    }

    private void y(Task task) {
        List<BannerMaterial> materialList = task.getMaterialList();
        Collections.sort(materialList, new Comparator() { // from class: f70.j
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return k.x((BannerMaterial) obj, (BannerMaterial) obj2);
            }
        });
        if (CollectionUtils.isEmpty(materialList)) {
            return;
        }
        for (BannerMaterial bannerMaterial : materialList) {
            String str = this.f75718b.get(bannerMaterial.getMaterialId());
            l70.g.b("BannerMessageModule: showBanner toShowFileName=" + str);
            if (!l70.d.b(str)) {
                l70.g.c("BannerMessageModule: showBanner fileIsExists=false");
                return;
            }
            bannerMaterial.setFilePath(str);
            String webpageUrl = bannerMaterial.getWebpageUrl();
            String deepLinkUrl = bannerMaterial.getDeepLinkUrl();
            boolean zIsEmpty = TextUtils.isEmpty(webpageUrl);
            if (zIsEmpty) {
                webpageUrl = deepLinkUrl;
            }
            bannerMaterial.setJumpUrl(webpageUrl);
            bannerMaterial.setJumpWebpage(!zIsEmpty);
        }
        k70.a aVar = new k70.a();
        aVar.g(task.getTaskId());
        aVar.e(HitTask.PushType.BANNER);
        aVar.e(task.getBusinessType());
        aVar.i(materialList);
        aVar.j(task.getPageList());
        Iterator<j70.d> it = this.f75717a.S0().iterator();
        while (it.hasNext()) {
            if (it.next().a(aVar)) {
                return;
            }
        }
        l70.i.e(aVar);
    }

    public void j() {
        this.f75719c.clear();
    }

    public void l() {
        l70.g.a("BannerMessageModule: handleBannerMessage");
        n();
    }
}
