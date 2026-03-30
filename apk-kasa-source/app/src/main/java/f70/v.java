package f70;

import android.text.TextUtils;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Task;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import java.util.List;

/* JADX INFO: compiled from: NotificationMessageModule.java */
/* JADX INFO: loaded from: classes6.dex */
public class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f75733b = "v";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IAMRepository f75734a;

    public v(IAMRepository iAMRepository) {
        this.f75734a = iAMRepository;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0004, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void c(java.util.List<com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask> r7, java.lang.String r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f70.v.c(java.util.List, java.lang.String, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int f(Task task, Task task2) {
        return task.getPriority() - task2.getPriority();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(String str, boolean z11, List list) throws Exception {
        l70.g.b(f75733b + " filterMessage hitTasks: " + l70.e.f81742a.u(list) + " taskId: " + str);
        c(list, str, z11);
    }

    public void d(String str) {
        e(str, true);
    }

    public void e(final String str, final boolean z11) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(this.f75734a.L0())) {
            return;
        }
        l70.g.b(f75733b + "handleNotificationMessage taskId:" + str);
        (!this.f75734a.y0(str) ? this.f75734a.T1() : this.f75734a.W0()).G(new df0.g() { // from class: f70.t
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f75730a.g(str, z11, (List) obj);
            }
        }).E(new bb.d()).L0();
    }
}
