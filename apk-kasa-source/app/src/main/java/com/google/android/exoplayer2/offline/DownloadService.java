package com.google.android.exoplayer2.offline;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import c3.d;
import com.google.android.exoplayer2.offline.a;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class DownloadService extends Service {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final HashMap<Class<? extends DownloadService>, b> f5043o = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final String f5044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @StringRes
    private final int f5045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @StringRes
    private final int f5046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.exoplayer2.offline.a f5047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f5050g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5051i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f5052k;

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements a.InterfaceC0077a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f5053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.offline.a f5054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f5055c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Class<? extends DownloadService> f5056d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        private DownloadService f5057e;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g(DownloadService downloadService) {
            downloadService.h(this.f5054b.c());
        }

        private void h() {
            if (this.f5055c) {
                s0.L0(this.f5053a, DownloadService.e(this.f5053a, this.f5056d, "com.google.android.exoplayer.downloadService.action.RESTART"));
            } else {
                try {
                    this.f5053a.startService(DownloadService.e(this.f5053a, this.f5056d, "com.google.android.exoplayer.downloadService.action.INIT"));
                } catch (IllegalStateException unused) {
                    s.h("DownloadService", "Failed to restart DownloadService (process is idle).");
                }
            }
        }

        private boolean i() {
            DownloadService downloadService = this.f5057e;
            return downloadService == null || downloadService.g();
        }

        @Override // com.google.android.exoplayer2.offline.a.InterfaceC0077a
        public void b(com.google.android.exoplayer2.offline.a downloadManager, boolean waitingForRequirements) {
            if (!waitingForRequirements && !downloadManager.d() && i()) {
                List<b3.a> listC = downloadManager.c();
                int i11 = 0;
                while (true) {
                    if (i11 >= listC.size()) {
                        break;
                    }
                    if (listC.get(i11).f997a == 0) {
                        h();
                        break;
                    }
                    i11++;
                }
            }
            j();
        }

        public void e(final DownloadService downloadService) {
            com.google.android.exoplayer2.util.a.g(this.f5057e == null);
            this.f5057e = downloadService;
            if (this.f5054b.f()) {
                s0.y().postAtFrontOfQueue(new Runnable() { // from class: com.google.android.exoplayer2.offline.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f5072a.g(downloadService);
                    }
                });
            }
        }

        public void f(DownloadService downloadService) {
            com.google.android.exoplayer2.util.a.g(this.f5057e == downloadService);
            this.f5057e = null;
        }

        private b(Context context, com.google.android.exoplayer2.offline.a downloadManager, boolean foregroundAllowed, @Nullable d scheduler, Class<? extends DownloadService> serviceClass) {
            this.f5053a = context;
            this.f5054b = downloadManager;
            this.f5055c = foregroundAllowed;
            this.f5056d = serviceClass;
            downloadManager.b(this);
            j();
        }

        private void j() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Intent e(Context context, Class<? extends DownloadService> clazz, String action) {
        return new Intent(context, clazz).setAction(action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        return this.f5051i;
    }

    private void i() {
        if (s0.f6669a >= 28 || !this.f5050g) {
            this.f5051i |= stopSelfResult(this.f5048e);
        } else {
            stopSelf();
            this.f5051i = true;
        }
    }

    protected abstract com.google.android.exoplayer2.offline.a d();

    @Nullable
    protected abstract d f();

    @Override // android.app.Service
    @Nullable
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = this.f5044a;
        if (str != null) {
            b0.a(this, str, this.f5045b, this.f5046c, 2);
        }
        Class<?> cls = getClass();
        HashMap<Class<? extends DownloadService>, b> map = f5043o;
        b bVar = map.get(cls);
        if (bVar == null) {
            com.google.android.exoplayer2.offline.a aVarD = d();
            this.f5047d = aVarD;
            aVarD.l();
            bVar = new b(getApplicationContext(), this.f5047d, false, null, cls);
            map.put((Class<? extends DownloadService>) cls, bVar);
        } else {
            this.f5047d = bVar.f5054b;
        }
        bVar.e(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f5052k = true;
        ((b) com.google.android.exoplayer2.util.a.e(f5043o.get(getClass()))).f(this);
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
        String action;
        String stringExtra;
        com.google.android.exoplayer2.offline.a aVar;
        this.f5048e = startId;
        this.f5050g = false;
        if (intent != null) {
            action = intent.getAction();
            stringExtra = intent.getStringExtra("content_id");
            this.f5049f |= intent.getBooleanExtra("foreground", false) || "com.google.android.exoplayer.downloadService.action.RESTART".equals(action);
        } else {
            action = null;
            stringExtra = null;
        }
        if (action == null) {
            action = "com.google.android.exoplayer.downloadService.action.INIT";
        }
        aVar = (com.google.android.exoplayer2.offline.a) com.google.android.exoplayer2.util.a.e(this.f5047d);
        switch (action) {
            case "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD":
                DownloadRequest downloadRequest = (DownloadRequest) ((Intent) com.google.android.exoplayer2.util.a.e(intent)).getParcelableExtra("download_request");
                if (downloadRequest != null) {
                    aVar.a(downloadRequest, intent.getIntExtra("stop_reason", 0));
                    break;
                } else {
                    s.c("DownloadService", "Ignored ADD_DOWNLOAD: Missing download_request extra");
                    break;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS":
                aVar.l();
                break;
            case "com.google.android.exoplayer.downloadService.action.RESTART":
            case "com.google.android.exoplayer.downloadService.action.INIT":
                break;
            case "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS":
                aVar.j();
                break;
            case "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS":
                Requirements requirements = (Requirements) ((Intent) com.google.android.exoplayer2.util.a.e(intent)).getParcelableExtra("requirements");
                if (requirements != null) {
                    f();
                    aVar.n(requirements);
                    break;
                } else {
                    s.c("DownloadService", "Ignored SET_REQUIREMENTS: Missing requirements extra");
                    break;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS":
                aVar.i();
                break;
            case "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON":
                if (!((Intent) com.google.android.exoplayer2.util.a.e(intent)).hasExtra("stop_reason")) {
                    s.c("DownloadService", "Ignored SET_STOP_REASON: Missing stop_reason extra");
                    break;
                } else {
                    aVar.o(stringExtra, intent.getIntExtra("stop_reason", 0));
                    break;
                }
                break;
            case "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD":
                if (stringExtra != null) {
                    aVar.k(stringExtra);
                    break;
                } else {
                    s.c("DownloadService", "Ignored REMOVE_DOWNLOAD: Missing content_id extra");
                    break;
                }
                break;
            default:
                s.c("DownloadService", action.length() != 0 ? "Ignored unrecognized action: ".concat(action) : new String("Ignored unrecognized action: "));
                break;
        }
        if (s0.f6669a >= 26) {
            boolean z11 = this.f5049f;
        }
        this.f5051i = false;
        if (aVar.e()) {
            i();
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        this.f5050g = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(List<b3.a> downloads) {
    }
}
