package f70;

import android.text.TextUtils;
import android.util.Log;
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
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: SplashMessageModule.java */
/* JADX INFO: loaded from: classes6.dex */
public class f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f75706c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IAMRepository f75707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l70.l f75708b;

    public f0(IAMRepository iAMRepository, int i11) {
        this.f75707a = iAMRepository;
        this.f75708b = new l70.l(i11);
    }

    private void i() {
        l70.i.g(new IAMException(-1, "no cache hit!"));
        v();
    }

    private void j(k70.b bVar) {
        HitTask hitTask;
        List<Task> taskList;
        if (bVar == null || !bVar.c() || f75706c || (hitTask = this.f75707a.Y0().get(0)) == null || (taskList = hitTask.getTaskList()) == null || taskList.isEmpty()) {
            return;
        }
        for (Task task : taskList) {
            if (bVar.b().equals(task.getMaterialId()) && task.isShow() && !TextUtils.isEmpty(bVar.a()) && l70.d.b(bVar.a())) {
                k70.g gVar = new k70.g();
                gVar.l(bVar.a());
                gVar.m(task.getMaterial().getWebPageUrl());
                gVar.k(task.getMaterial().getDeepLinkUrl());
                gVar.g(task.getTaskId());
                gVar.e(task.getBusinessType());
                gVar.f(hitTask.getPushType());
                Iterator<j70.d> it = this.f75707a.S0().iterator();
                while (it.hasNext()) {
                    if (it.next().a(gVar)) {
                        break;
                    }
                }
                f75706c = true;
                this.f75708b.cancel();
                l70.i.h(gVar);
                this.f75707a.l2(task.getTaskId());
                return;
            }
        }
    }

    private void l(final boolean z11) {
        if (TextUtils.isEmpty(this.f75707a.L0()) || !this.f75707a.X0().contains("splash") || TextUtils.isEmpty(this.f75707a.U0())) {
            if (z11) {
                return;
            }
            l70.i.g(new IAMException(-3, "cached AccountId empty!"));
        } else {
            if (!z11) {
                this.f75708b.start();
            }
            this.f75707a.X1().P(new df0.l() { // from class: f70.z
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f75742a.q(z11, (Boolean) obj);
                }
            }).P(new df0.l() { // from class: f70.a0
                @Override // df0.l
                public final Object apply(Object obj) {
                    return this.f75699a.r((Task) obj);
                }
            }).G(new df0.g() { // from class: f70.b0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f75700a.s(z11, (k70.b) obj);
                }
            }).E(new df0.g() { // from class: f70.c0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f75702a.t(z11, (Throwable) obj);
                }
            }).R0(jf0.a.b(i70.a.a())).L0();
        }
    }

    private void m(List<Task> list, Map<String, String> map, String str, List<String> list2) {
        String webPageUrl;
        String deepLinkUrl;
        if (list.isEmpty()) {
            return;
        }
        Collections.sort(list, new Comparator() { // from class: f70.e0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return f0.u((Task) obj, (Task) obj2);
            }
        });
        for (Task task : list) {
            if (task.isShow()) {
                String materialId = task.getMaterialId();
                String str2 = map.get(materialId);
                if (task.getMaterial() != null) {
                    webPageUrl = task.getMaterial().getWebPageUrl();
                    deepLinkUrl = task.getMaterial().getDeepLinkUrl();
                } else {
                    webPageUrl = "";
                    deepLinkUrl = "";
                }
                if (!l70.d.b(str2)) {
                    list2.add(materialId);
                } else {
                    if (!TextUtils.isEmpty(str2)) {
                        k70.g gVar = new k70.g();
                        gVar.l(str2);
                        gVar.m(webPageUrl);
                        gVar.k(deepLinkUrl);
                        gVar.g(task.getTaskId());
                        gVar.e(task.getBusinessType());
                        gVar.f(str);
                        Iterator<j70.d> it = this.f75707a.S0().iterator();
                        while (it.hasNext()) {
                            if (it.next().a(gVar)) {
                                break;
                            }
                        }
                        f75706c = true;
                        this.f75708b.cancel();
                        l70.i.h(gVar);
                        this.f75707a.l2(task.getTaskId());
                        return;
                    }
                    continue;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            l(false);
        } else {
            i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(Throwable th2) throws Exception {
        i();
        l70.g.a(Log.getStackTraceString(th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int p(Task task, Task task2) {
        return task.getPriority() - task2.getPriority();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t q(boolean z11, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            Map<String, String> mapP0 = this.f75707a.P0();
            List<HitTask> listY0 = this.f75707a.Y0();
            if (listY0.isEmpty()) {
                this.f75707a.z0();
            } else {
                HitTask hitTask = listY0.get(0);
                List<Task> taskList = hitTask.getTaskList();
                if (taskList != null) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<Task> arrayList3 = new ArrayList();
                    for (Task task : taskList) {
                        if (mapP0.containsKey(task.getMaterialId())) {
                            arrayList.add(task);
                        } else {
                            arrayList3.add(task);
                        }
                    }
                    for (String str : mapP0.keySet()) {
                        Iterator<Task> it = taskList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                arrayList2.add(str);
                                break;
                            }
                            if (it.next().getMaterialId().equals(str)) {
                                break;
                            }
                        }
                    }
                    if (!z11) {
                        m(arrayList, mapP0, hitTask.getPushType(), arrayList2);
                    }
                    if (!arrayList2.isEmpty()) {
                        this.f75707a.A0(arrayList2);
                    }
                    Collections.sort(arrayList3, new Comparator() { // from class: f70.d0
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return f0.p((Task) obj, (Task) obj2);
                        }
                    });
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    for (Task task2 : arrayList3) {
                        if (task2.isShow()) {
                            arrayList4.add(task2);
                        } else {
                            arrayList5.add(task2);
                        }
                    }
                    if (!z11 && arrayList4.isEmpty() && !f75706c) {
                        this.f75708b.cancel();
                        f75706c = true;
                        l70.i.g(new IAMException(-1, "need download res task list empty!"));
                    }
                    arrayList4.addAll(arrayList5);
                    return ze0.q.a0(arrayList4);
                }
            }
        }
        return ze0.q.L(new IAMException(-1, "have no active task"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t r(Task task) throws Exception {
        return (TextUtils.isEmpty(task.getMaterialId()) || task.getMaterial() == null || TextUtils.isEmpty(task.getMaterial().getImageUrl())) ? ze0.q.L(new IAMException(-1, "task param error")) : this.f75707a.J0(task.getMaterialId(), task.getMaterial().getImageUrl(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(boolean z11, k70.b bVar) throws Exception {
        if (z11) {
            return;
        }
        j(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(boolean z11, Throwable th2) throws Exception {
        l70.g.a(Log.getStackTraceString(th2));
        if (z11) {
            return;
        }
        this.f75708b.cancel();
        l70.i.g(new IAMException(-1, th2.getMessage()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int u(Task task, Task task2) {
        return task.getPriority() - task2.getPriority();
    }

    public void k() {
        ze0.q.h0(Boolean.valueOf(this.f75707a.s0())).c1(300L, TimeUnit.MILLISECONDS).G(new df0.g() { // from class: f70.x
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75740a.n((Boolean) obj);
            }
        }).E(new df0.g() { // from class: f70.y
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75741a.o((Throwable) obj);
            }
        }).L0();
    }

    public void v() {
        l(true);
    }
}
