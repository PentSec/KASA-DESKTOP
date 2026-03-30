package com.tplink.hellotp.service.appstartuptaskexecutor;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.tplink.hellotp.service.AppJobIntentService;
import com.tplink.hellotp.util.r;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class AppStartUpTaskExecutor extends AppJobIntentService {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f21891r = b.class.getSimpleName();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f21892s = com.tplink.hellotp.service.b.a();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f21893a;

        a(b bVar) {
            this.f21893a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f21893a.a();
        }
    }

    public static void k(Context context) {
        AppJobIntentService.e(context, AppStartUpTaskExecutor.class, f21892s, new Intent(context, (Class<?>) AppStartUpTaskExecutor.class));
    }

    @Override // com.tplink.hellotp.service.AppJobIntentService
    protected void h(@NonNull Intent intent) {
        try {
            ExecutorService executorService = (ExecutorService) i.u().g();
            Iterator<b> it = AppStartUpTaskRegistry.b(this).iterator();
            while (it.hasNext()) {
                executorService.submit(new a(it.next()));
            }
        } catch (Exception e11) {
            r.c(f21891r, "Failed to excute work", e11);
        }
    }
}
