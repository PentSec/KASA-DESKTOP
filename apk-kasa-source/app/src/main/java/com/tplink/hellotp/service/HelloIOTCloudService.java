package com.tplink.hellotp.service;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.core.app.JobIntentService;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.authentication.impl.HelloIotCloudResponse;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;
import kotlinx.coroutines.r1;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class HelloIOTCloudService extends JobIntentService implements j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f21870b = "HelloIOTCloudService";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f21871c = HelloIOTCloudService.class.getSimpleName() + "_KEY_CHECK_APP_FORCE_UPDATE";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f21872d = b.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o1 f21873a;

    private static void a(Context context, Intent intent) {
        JobIntentService.enqueueWork(context, (Class<?>) HelloIOTCloudService.class, f21872d, intent);
    }

    public static void b(Context context, boolean z11) {
        a(context.getApplicationContext(), c(context.getApplicationContext(), z11));
    }

    private static Intent c(Context context, boolean z11) {
        Intent intent = new Intent(context, (Class<?>) HelloIOTCloudService.class);
        intent.putExtra(f21871c, z11);
        return intent;
    }

    private boolean d(Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            return false;
        }
        return intent.getExtras().getBoolean(f21871c, false);
    }

    private void e(HelloIotCloudResponse helloIotCloudResponse) {
        r.a(f21870b, "Launching Post Hello IOT Tasks");
        Executor executorG = i.u().g();
        for (final com.tplink.hellotp.service.appstartuptaskexecutor.b bVar : h.INSTANCE.g(getApplicationContext(), helloIotCloudResponse)) {
            Objects.requireNonNull(bVar);
            executorG.execute(new Runnable() { // from class: com.tplink.hellotp.service.a
                @Override // java.lang.Runnable
                public final void run() {
                    bVar.a();
                }
            });
        }
    }

    @Override // kotlinx.coroutines.j0
    public CoroutineContext getCoroutineContext() {
        return io.b.d(this.f21873a).getCoroutineContext();
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.f21873a = io.b.c();
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        r1.f(this.f21873a, new CancellationException("onDestroy"));
    }

    @Override // androidx.core.app.JobIntentService
    protected void onHandleWork(@NonNull Intent intent) {
        try {
            HelloIOTCloudandAccountSettingInteractor helloIOTCloudandAccountSettingInteractor = (HelloIOTCloudandAccountSettingInteractor) i.u().h().get(HelloIOTCloudandAccountSettingInteractor.class);
            helloIOTCloudandAccountSettingInteractor.c(this);
            IOTResponse<?> iOTResponse = helloIOTCloudandAccountSettingInteractor.R0(d(intent)).get();
            if (td0.c.c(iOTResponse, HelloIotCloudResponse.class)) {
                e((HelloIotCloudResponse) iOTResponse.getData());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
