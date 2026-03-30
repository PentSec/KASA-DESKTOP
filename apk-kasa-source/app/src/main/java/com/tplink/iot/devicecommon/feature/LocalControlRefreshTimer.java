package com.tplink.iot.devicecommon.feature;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocalControlRefreshTimer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00062\u00020\u0001:\u0002\u000b\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\b\u0010\u0007\u001a\u00020\u0002H\u0007J\b\u0010\b\u001a\u00020\u0002H\u0007J\u0006\u0010\t\u001a\u00020\u0002R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/LocalControlRefreshTimer;", "Landroidx/lifecycle/LifecycleObserver;", "Lpf0/j;", "e", "", "interval", "d", "onResume", "onPause", "g", "Lcom/tplink/iot/devicecommon/feature/LocalControlRefreshTimer$b;", "a", "Lcom/tplink/iot/devicecommon/feature/LocalControlRefreshTimer$b;", "mHelper", "Lio/reactivex/disposables/b;", "b", "Lio/reactivex/disposables/b;", "mTimerDisposable", "c", "I", "mRefreshInterval", "Landroidx/lifecycle/LifecycleOwner;", "owner", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Lcom/tplink/iot/devicecommon/feature/LocalControlRefreshTimer$b;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LocalControlRefreshTimer implements LifecycleObserver {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b mHelper;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mTimerDisposable;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mRefreshInterval;

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.feature.LocalControlRefreshTimer$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocalControlRefreshTimer.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007R\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/LocalControlRefreshTimer$a;", "", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lcom/tplink/iot/devicecommon/feature/LocalControlRefreshTimer$b;", "helper", "", "refreshInterval", "Lcom/tplink/iot/devicecommon/feature/LocalControlRefreshTimer;", "a", "DEFAULT_REFRESH_INTERVAL", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final LocalControlRefreshTimer a(LifecycleOwner owner, b helper, int refreshInterval) {
            kotlin.jvm.internal.j.h(owner, "owner");
            kotlin.jvm.internal.j.h(helper, "helper");
            LocalControlRefreshTimer localControlRefreshTimer = new LocalControlRefreshTimer(owner, helper, null);
            localControlRefreshTimer.d(refreshInterval);
            return localControlRefreshTimer;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LocalControlRefreshTimer.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0004H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/LocalControlRefreshTimer$b;", "", "", "a", "Lpf0/j;", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        boolean a();

        void b();
    }

    public /* synthetic */ LocalControlRefreshTimer(LifecycleOwner lifecycleOwner, b bVar, kotlin.jvm.internal.f fVar) {
        this(lifecycleOwner, bVar);
    }

    private final void e() {
        g();
        if (!this.mHelper.a()) {
            this.mHelper.b();
            return;
        }
        ze0.q<Long> qVarC0 = ze0.q.c0(0L, this.mRefreshInterval, TimeUnit.SECONDS);
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.LocalControlRefreshTimer$startRefreshTimer$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Long l11) {
                invoke2(l11);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Long l11) {
                if (this.this$0.mHelper.a()) {
                    qb0.a.q("LocalControlRefreshTimer", "refreshDeviceInfoWhenLocal");
                    this.this$0.mHelper.b();
                } else {
                    io.reactivex.disposables.b bVar = this.this$0.mTimerDisposable;
                    if (bVar != null) {
                        bVar.dispose();
                    }
                }
            }
        };
        this.mTimerDisposable = qVarC0.M0(new df0.g() { // from class: com.tplink.iot.devicecommon.feature.o
            @Override // df0.g
            public final void accept(Object obj) {
                LocalControlRefreshTimer.f(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void d(int i11) {
        this.mRefreshInterval = i11;
    }

    public final void g() {
        io.reactivex.disposables.b bVar = this.mTimerDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        qb0.a.q("LocalControlRefreshTimer", "onPause stopRefreshTimer");
        g();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        qb0.a.q("LocalControlRefreshTimer", "onResume startRefreshTimer");
        e();
    }

    private LocalControlRefreshTimer(LifecycleOwner lifecycleOwner, b bVar) {
        this.mHelper = bVar;
        this.mRefreshInterval = 20;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
