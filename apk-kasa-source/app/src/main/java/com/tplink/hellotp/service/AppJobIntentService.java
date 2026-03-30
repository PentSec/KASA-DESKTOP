package com.tplink.hellotp.service;

import android.annotation.TargetApi;
import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AppJobIntentService extends Service {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f21790i = "AppJobIntentService";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Object f21791k = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final HashMap<ComponentName, h> f21792o = new HashMap<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final Long f21793p = 60000L;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final Long f21794q = 600000L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Looper f21795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile a f21796b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    b f21798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    h f21799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f21800f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f21801g = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f21797c = getClass().getSimpleName();

    final class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String str = AppJobIntentService.f21790i;
            Log.d(str, "--Background Execution on " + Thread.currentThread());
            if (Build.VERSION.SDK_INT < 26) {
                d dVar = AppJobIntentService.this.new d((Intent) message.obj, message.arg1);
                if (dVar.getIntent() != null) {
                    AppJobIntentService.this.h(dVar.getIntent());
                }
                AppJobIntentService.this.j(dVar, message);
                Log.d(str, "Handled message was: obj->" + dVar + " arg1-> " + message.arg1);
                return;
            }
            JobParameters jobParameters = (JobParameters) message.obj;
            while (true) {
                try {
                    JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                    if (jobWorkItemDequeueWork == null) {
                        Log.d(AppJobIntentService.f21790i, "All task has completed now OS will stop this Job with id -->" + message.arg1);
                        return;
                    }
                    if (jobWorkItemDequeueWork.getIntent() != null) {
                        AppJobIntentService.this.h(jobWorkItemDequeueWork.getIntent());
                        String str2 = AppJobIntentService.f21790i;
                        Log.d(str2, "Handled message was: intent->" + jobWorkItemDequeueWork.getIntent() + " arg1-> " + message.arg1);
                        jobParameters.completeWork(jobWorkItemDequeueWork);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Done with: ");
                        sb2.append(jobWorkItemDequeueWork);
                        Log.d(str2, sb2.toString());
                    }
                } catch (IllegalArgumentException | SecurityException e11) {
                    Log.e(AppJobIntentService.f21790i, Log.getStackTraceString(e11));
                    return;
                }
            }
        }
    }

    interface b {
        IBinder compatGetBinder();
    }

    static final class c extends h {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Context f21803d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final PowerManager.WakeLock f21804e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final PowerManager.WakeLock f21805f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f21806g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f21807h;

        c(Context context, ComponentName componentName) {
            super(context, componentName);
            this.f21803d = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f21804e = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f21805f = wakeLockNewWakeLock2;
            wakeLockNewWakeLock2.setReferenceCounted(false);
        }

        @Override // com.tplink.hellotp.service.AppJobIntentService.h
        void a(Intent intent) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent(this.f21817a);
            String str = AppJobIntentService.f21790i;
            Log.d(str, "Starting service for work: " + intent);
            if (this.f21803d.startService(intent2) != null) {
                synchronized (this) {
                    if (!this.f21806g) {
                        this.f21806g = true;
                        if (!this.f21807h) {
                            Log.d(str, "Wake_Lock Acquire for 1 min");
                            this.f21804e.acquire(AppJobIntentService.f21793p.longValue());
                        }
                    }
                }
            }
        }

        @Override // com.tplink.hellotp.service.AppJobIntentService.h
        public void c() {
            synchronized (this) {
                if (this.f21807h) {
                    if (this.f21806g) {
                        Log.d(AppJobIntentService.f21790i, "Wake_Lock Acquire for 1 min");
                        this.f21804e.acquire(AppJobIntentService.f21793p.longValue());
                    }
                    this.f21807h = false;
                    this.f21805f.release();
                    Log.d(AppJobIntentService.f21790i, "Wake_Lock released");
                }
            }
        }

        @Override // com.tplink.hellotp.service.AppJobIntentService.h
        public void d() {
            synchronized (this) {
                if (!this.f21807h) {
                    this.f21807h = true;
                    String str = AppJobIntentService.f21790i;
                    Log.d(str, "Wake_Lock Acquire for 10 min");
                    this.f21805f.acquire(AppJobIntentService.f21794q.longValue());
                    this.f21804e.release();
                    Log.d(str, "Launch_Lock released");
                }
            }
        }

        @Override // com.tplink.hellotp.service.AppJobIntentService.h
        public void e() {
            synchronized (this) {
                this.f21806g = false;
            }
        }
    }

    final class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Intent f21808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f21809b;

        d(Intent intent, int i11) {
            this.f21808a = intent;
            this.f21809b = i11;
        }

        @Override // com.tplink.hellotp.service.AppJobIntentService.e
        public void complete() {
            Log.d(AppJobIntentService.f21790i, "Stopping self: #" + this.f21809b);
            AppJobIntentService.this.stopSelf(this.f21809b);
        }

        @Override // com.tplink.hellotp.service.AppJobIntentService.e
        public Intent getIntent() {
            return this.f21808a;
        }
    }

    interface e {
        void complete();

        Intent getIntent();
    }

    @TargetApi(26)
    public static final class f extends JobServiceEngine implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AppJobIntentService f21811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object f21812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        JobParameters f21813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final a f21814d;

        f(AppJobIntentService appJobIntentService, a aVar) {
            super(appJobIntentService);
            this.f21812b = new Object();
            this.f21811a = appJobIntentService;
            this.f21814d = aVar;
        }

        @Override // com.tplink.hellotp.service.AppJobIntentService.b
        public IBinder compatGetBinder() {
            return getBinder();
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            Log.d(AppJobIntentService.f21790i, "onStartJob: " + jobParameters);
            this.f21813c = jobParameters;
            Message messageObtainMessage = this.f21814d.obtainMessage();
            messageObtainMessage.arg1 = jobParameters.getJobId();
            messageObtainMessage.obj = jobParameters;
            this.f21814d.sendMessage(messageObtainMessage);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            Log.d(AppJobIntentService.f21790i, "onStopJob: " + jobParameters);
            boolean zC = this.f21811a.c();
            synchronized (this.f21812b) {
                this.f21813c = null;
            }
            return zC;
        }
    }

    @TargetApi(26)
    static final class g extends h {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final JobInfo f21815d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final JobScheduler f21816e;

        g(Context context, ComponentName componentName, int i11) {
            super(context, componentName);
            b(i11);
            this.f21815d = new JobInfo.Builder(i11, this.f21817a).setOverrideDeadline(0L).build();
            this.f21816e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // com.tplink.hellotp.service.AppJobIntentService.h
        void a(Intent intent) {
            Log.d(AppJobIntentService.f21790i, "Enqueueing work: " + intent);
            this.f21816e.enqueue(this.f21815d, new JobWorkItem(intent));
        }
    }

    private static void d(@NonNull Context context, @NonNull ComponentName componentName, int i11, @NonNull Intent intent) {
        if (intent == null) {
            throw new IllegalArgumentException("work must not be null");
        }
        synchronized (f21791k) {
            h hVarG = g(context, componentName, true, i11);
            hVarG.b(i11);
            hVarG.a(intent);
        }
    }

    public static void e(@NonNull Context context, @NonNull Class cls, int i11, @NonNull Intent intent) {
        d(context, new ComponentName(context, (Class<?>) cls), i11, intent);
    }

    private void f(boolean z11) {
        h hVar;
        String str = f21790i;
        Log.d(str, "ensureProcessorRunningLocked");
        if (this.f21796b == null || (hVar = this.f21799e) == null || !z11) {
            return;
        }
        hVar.d();
        Log.d(str, "Starting handler with WAKE_LOCK: " + this.f21796b);
    }

    static h g(Context context, ComponentName componentName, boolean z11, int i11) {
        h cVar;
        HashMap<ComponentName, h> map = f21792o;
        h hVar = map.get(componentName);
        if (hVar != null) {
            return hVar;
        }
        if (Build.VERSION.SDK_INT < 26) {
            cVar = new c(context, componentName);
        } else {
            if (!z11) {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            cVar = new g(context, componentName, i11);
        }
        h hVar2 = cVar;
        map.put(componentName, hVar2);
        return hVar2;
    }

    boolean c() {
        this.f21800f = true;
        return i();
    }

    protected abstract void h(@NonNull Intent intent);

    public boolean i() {
        return true;
    }

    public void j(e eVar, Message message) {
        Log.d(f21790i, "Calling work complete for given Job task");
        eVar.complete();
    }

    @Override // android.app.Service
    public IBinder onBind(@NonNull Intent intent) {
        b bVar = this.f21798d;
        if (bVar == null) {
            return null;
        }
        IBinder iBinderCompatGetBinder = bVar.compatGetBinder();
        Log.d(f21790i, "Returning engine: " + iBinderCompatGetBinder);
        return iBinderCompatGetBinder;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = new HandlerThread("Service[" + this.f21797c + "]");
        handlerThread.start();
        this.f21795a = handlerThread.getLooper();
        this.f21796b = new a(this.f21795a);
        Log.d(f21790i, "CREATING: " + this);
        if (Build.VERSION.SDK_INT >= 26) {
            this.f21798d = new f(this, this.f21796b);
            this.f21799e = null;
        } else {
            this.f21798d = null;
            this.f21799e = g(this, new ComponentName(this, getClass()), false, 0);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Log.d(f21790i, "Quitting the Looper of handler thread");
        this.f21795a.quit();
        this.f21801g = true;
        h hVar = this.f21799e;
        if (hVar != null) {
            hVar.c();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i11, int i12) {
        if (this.f21796b == null) {
            Log.d(f21790i, "Ignoring start command: " + intent);
            return 2;
        }
        if (this.f21799e == null) {
            this.f21798d = null;
            this.f21799e = g(this, new ComponentName(this, getClass()), false, 0);
        }
        this.f21799e.e();
        Log.d(f21790i, "Received compat start command #" + i12 + ": " + intent);
        Message messageObtainMessage = this.f21796b.obtainMessage();
        messageObtainMessage.arg1 = i12;
        messageObtainMessage.obj = intent;
        this.f21796b.sendMessage(messageObtainMessage);
        f(true);
        return 3;
    }

    static abstract class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ComponentName f21817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f21818b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f21819c;

        h(Context context, ComponentName componentName) {
            this.f21817a = componentName;
        }

        abstract void a(Intent intent);

        void b(int i11) {
            if (!this.f21818b) {
                this.f21818b = true;
                this.f21819c = i11;
            } else {
                if (this.f21819c == i11) {
                    return;
                }
                throw new IllegalArgumentException("Given job ID " + i11 + " is different than previous " + this.f21819c);
            }
        }

        public void c() {
        }

        public void d() {
        }

        public void e() {
        }
    }
}
