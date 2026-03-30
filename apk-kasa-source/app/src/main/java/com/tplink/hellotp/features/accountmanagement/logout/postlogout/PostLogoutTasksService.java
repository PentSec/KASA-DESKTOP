package com.tplink.hellotp.features.accountmanagement.logout.postlogout;

import android.content.Context;
import android.content.Intent;
import androidx.core.app.JobIntentService;
import com.tplink.hellotp.service.AppJobIntentService;
import com.tplink.hellotp.util.r;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import x7.i;

/* JADX INFO: compiled from: PostLogoutTasksService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/accountmanagement/logout/postlogout/PostLogoutTasksService;", "Lcom/tplink/hellotp/service/AppJobIntentService;", "Ljava/util/concurrent/ExecutorService;", "executor", "", "Ljava/lang/Runnable;", "tasks", "Lpf0/j;", "l", "Landroid/content/Intent;", "intent", "h", "<init>", "()V", "r", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PostLogoutTasksService extends AppJobIntentService {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f11482s = PostLogoutTasksService.class.getSimpleName();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f11483v = com.tplink.hellotp.service.b.a();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.accountmanagement.logout.postlogout.PostLogoutTasksService$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PostLogoutTasksService.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002R\u001a\u0010\u000b\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/accountmanagement/logout/postlogout/PostLogoutTasksService$a;", "", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "c", "work", "Lpf0/j;", "b", "a", "", "JOB_ID", "I", "d", "()I", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final void b(Context context, Intent intent) {
            JobIntentService.enqueueWork(context, (Class<?>) PostLogoutTasksService.class, d(), intent);
        }

        private final Intent c(Context context) {
            return new Intent(context, (Class<?>) PostLogoutTasksService.class);
        }

        public final void a(Context context) {
            j.h(context, "context");
            Context applicationContext = context.getApplicationContext();
            j.g(applicationContext, "context.applicationContext");
            Intent intentC = c(applicationContext);
            Context applicationContext2 = context.getApplicationContext();
            j.g(applicationContext2, "context.applicationContext");
            b(applicationContext2, intentC);
        }

        public final int d() {
            return PostLogoutTasksService.f11483v;
        }

        private Companion() {
        }
    }

    private final void l(ExecutorService executorService, List<? extends Runnable> list) {
        Iterator<? extends Runnable> it = list.iterator();
        while (it.hasNext()) {
            try {
                executorService.submit(it.next());
            } catch (Exception e11) {
                r.b(f11482s, "Failed to execute work");
                r.b(f11482s, r.d(e11));
            }
        }
    }

    @Override // com.tplink.hellotp.service.AppJobIntentService
    protected void h(Intent intent) {
        j.h(intent, "intent");
        r.a(f11482s, "onHandleWork");
        Executor executorG = i.u().g();
        j.f(executorG, "null cannot be cast to non-null type java.util.concurrent.ExecutorService");
        try {
            l((ExecutorService) executorG, PostLogoutTasksRegistry.INSTANCE.d(this));
        } catch (Exception e11) {
            String str = f11482s;
            r.b(str, "Failed to get tasks");
            r.b(str, r.d(e11));
        }
    }
}
