package f70;

import android.text.TextUtils;
import com.google.android.gms.common.util.CollectionUtils;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Task;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import com.tplink.libtpinappmessaging.model.IAMException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ModalMessageModule.java */
/* JADX INFO: loaded from: classes6.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IAMRepository f75724a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, String> f75727d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Integer> f75725b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<HitTask> f75726c = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f75728e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f75729f = "";

    public s(IAMRepository iAMRepository) {
        this.f75724a = iAMRepository;
    }

    private boolean h(String str) {
        return this.f75725b.get(str) == null || this.f75725b.get(str).intValue() < this.f75728e;
    }

    private k70.e j(Task task, String str) {
        String webPageUrl = task.getMaterial().getWebPageUrl();
        String deepLinkUrl = task.getMaterial().getDeepLinkUrl();
        boolean zIsEmpty = TextUtils.isEmpty(webPageUrl);
        if (zIsEmpty) {
            webPageUrl = deepLinkUrl;
        }
        boolean z11 = !zIsEmpty;
        k70.e eVar = new k70.e();
        eVar.k(str);
        eVar.l(webPageUrl);
        eVar.m(z11);
        eVar.g(task.getTaskId());
        eVar.e(task.getBusinessType());
        eVar.f(HitTask.PushType.MODAL);
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        ze0.q.a0(this.f75726c).G(new df0.g() { // from class: f70.q
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75723a.n((HitTask) obj);
            }
        }).E(new df0.g() { // from class: f70.r
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                s.o((Throwable) obj);
            }
        }).R0(jf0.a.b(i70.a.a())).L0();
    }

    private void m() {
        this.f75724a.W0().P(new df0.l() { // from class: f70.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f75720a.p((List) obj);
            }
        }).P(new df0.l() { // from class: f70.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return s.q((HitTask) obj);
            }
        }).N(new c()).G(new df0.g() { // from class: f70.n
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75721a.r((Task) obj);
            }
        }).E(new df0.g() { // from class: f70.o
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                s.s((Throwable) obj);
            }
        }).B(new df0.a() { // from class: f70.p
            @Override // df0.a
            public final void run() {
                this.f75722a.k();
            }
        }).R0(jf0.a.b(i70.a.a())).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(HitTask hitTask) throws Exception {
        this.f75727d = this.f75724a.O0();
        List<Task> taskList = hitTask.getTaskList();
        if (CollectionUtils.isEmpty(taskList)) {
            return;
        }
        for (Task task : taskList) {
            this.f75724a.H0(task.getMaterialId(), task.getMaterial().getImageUrl(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void o(Throwable th2) throws Exception {
        l70.i.d(new IAMException(-1, th2.getMessage()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t p(List list) throws Exception {
        this.f75726c.clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HitTask hitTask = (HitTask) it.next();
            if (HitTask.PushType.MODAL.equals(hitTask.getPushType())) {
                this.f75726c.add(hitTask);
            }
        }
        return ze0.q.a0(this.f75726c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ze0.t q(HitTask hitTask) throws Exception {
        return ze0.q.a0(hitTask.getTaskList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(Task task) throws Exception {
        Map<String, String> mapO0 = this.f75724a.O0();
        this.f75727d = mapO0;
        if (mapO0.containsKey(task.getMaterialId())) {
            t(task);
            return;
        }
        if (task.getMaterial() == null || task.getPageList() == null || !task.getPageList().contains(this.f75729f)) {
            return;
        }
        String imageUrl = task.getMaterial().getImageUrl();
        if (TextUtils.isEmpty(imageUrl)) {
            return;
        }
        k70.e eVarJ = j(task, imageUrl);
        Iterator<j70.d> it = this.f75724a.S0().iterator();
        while (it.hasNext()) {
            if (it.next().a(eVarJ)) {
                return;
            }
        }
        l70.i.f(eVarJ);
        this.f75724a.l2(task.getTaskId());
        u(this.f75729f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void s(Throwable th2) throws Exception {
        l70.i.d(new IAMException(-1, th2.getMessage()));
    }

    private void t(Task task) {
        if (task.getMaterial() == null || task.getPageList() == null || !task.getPageList().contains(this.f75729f)) {
            return;
        }
        String str = this.f75727d.get(task.getMaterialId());
        if (!l70.d.b(str) || TextUtils.isEmpty(str)) {
            return;
        }
        k70.e eVarJ = j(task, str);
        Iterator<j70.d> it = this.f75724a.S0().iterator();
        while (it.hasNext()) {
            if (it.next().a(eVarJ)) {
                return;
            }
        }
        l70.i.f(eVarJ);
        this.f75724a.l2(task.getTaskId());
        u(this.f75729f);
    }

    private void u(String str) {
        if (this.f75725b.get(str) == null) {
            this.f75725b.put(str, 1);
        } else {
            this.f75725b.put(str, Integer.valueOf(this.f75725b.get(str).intValue() + 1));
        }
    }

    public void i() {
        this.f75726c.clear();
    }

    public void l(String str) {
        if (!TextUtils.isEmpty(this.f75724a.L0()) && h(str)) {
            this.f75729f = str;
            m();
        }
    }
}
