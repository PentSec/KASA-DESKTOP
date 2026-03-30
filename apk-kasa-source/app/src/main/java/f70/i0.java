package f70;

import android.text.TextUtils;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Task;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: WebMessageModule.java */
/* JADX INFO: loaded from: classes6.dex */
public class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IAMRepository f75714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Integer> f75715b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f75716c = 1;

    public i0(IAMRepository iAMRepository) {
        this.f75714a = iAMRepository;
    }

    private boolean c() {
        return !TextUtils.isEmpty(this.f75714a.L0());
    }

    private boolean d(String str) {
        return this.f75715b.get(str) == null || this.f75715b.get(str).intValue() < this.f75716c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int f(Task task, Task task2) {
        return task.getPriority() - task2.getPriority();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(String str, List list) throws Exception {
        List<Task> taskList;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HitTask hitTask = (HitTask) it.next();
            if ("webpage".equals(hitTask.getPushType()) && (taskList = hitTask.getTaskList()) != null && !taskList.isEmpty()) {
                Collections.sort(taskList, new Comparator() { // from class: f70.h0
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return i0.f((Task) obj, (Task) obj2);
                    }
                });
                for (Task task : taskList) {
                    if (task != null && task.getPageList() != null && task.getPageList().contains(str) && task.isShow()) {
                        if (task.getMaterial() != null) {
                            k70.h hVar = new k70.h();
                            hVar.i(task.getMaterial().getWebPageUrl());
                            hVar.g(task.getTaskId());
                            hVar.e(task.getBusinessType());
                            hVar.f(hitTask.getPushType());
                            Iterator<j70.d> it2 = this.f75714a.S0().iterator();
                            while (it2.hasNext()) {
                                if (it2.next().a(hVar)) {
                                    break;
                                }
                            }
                            l70.i.f(hVar);
                            this.f75714a.l2(task.getTaskId());
                            if (this.f75715b.get(str) == null) {
                                this.f75715b.put(str, 1);
                                return;
                            } else {
                                this.f75715b.put(str, Integer.valueOf(this.f75715b.get(str).intValue() + 1));
                                return;
                            }
                        }
                        return;
                    }
                }
            }
        }
    }

    public void e(final String str) {
        if (c() && d(str)) {
            this.f75714a.W0().G(new df0.g() { // from class: f70.g0
                @Override // df0.g
                public final void accept(Object obj) throws Exception {
                    this.f75711a.g(str, (List) obj);
                }
            }).E(new bb.d()).L0();
        }
    }
}
