package com.tplink.iot.devicecommon.feature;

import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.iot.devicecommon.feature.NextEventFeature;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: NextEventFeature.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 !2\u00020\u0001:\u0002\u0011\u0015B\u001b\b\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u000e\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tJ\b\u0010\f\u001a\u00020\u0002H\u0007J\b\u0010\r\u001a\u00020\u0002H\u0007J\b\u0010\u000e\u001a\u00020\u0002H\u0007J\b\u0010\u000f\u001a\u00020\u0002H\u0007R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lcom/tplink/iot/devicecommon/feature/NextEventFeature;", "Landroidx/lifecycle/LifecycleObserver;", "Lpf0/j;", "m", "o", "h", "", NotificationCompat.CATEGORY_MESSAGE, "g", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "helper", "l", "onCreate", "onResume", "onPause", "onDestroy", "Landroidx/lifecycle/LifecycleOwner;", "a", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lcom/tplink/libbaseui/base/widget/businessview/ThingNextEventView;", "b", "Lcom/tplink/libbaseui/base/widget/businessview/ThingNextEventView;", "thingNextEventView", "Lio/reactivex/disposables/b;", "c", "Lio/reactivex/disposables/b;", "mNextEventTimerDisposable", "d", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "mHelper", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Lcom/tplink/libbaseui/base/widget/businessview/ThingNextEventView;)V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NextEventFeature implements LifecycleObserver {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LifecycleOwner owner;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ThingNextEventView thingNextEventView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private io.reactivex.disposables.b mNextEventTimerDisposable;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private b mHelper;

    /* JADX INFO: renamed from: com.tplink.iot.devicecommon.feature.NextEventFeature$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NextEventFeature.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/NextEventFeature$a;", "", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Lcom/tplink/libbaseui/base/widget/businessview/ThingNextEventView;", "thingNextEventView", "Lcom/tplink/iot/devicecommon/feature/NextEventFeature;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final NextEventFeature a(LifecycleOwner owner, ThingNextEventView thingNextEventView) {
            kotlin.jvm.internal.j.h(owner, "owner");
            return new NextEventFeature(owner, thingNextEventView, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: NextEventFeature.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\u0010\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H&J\b\u0010\b\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0007H&¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devicecommon/feature/NextEventFeature$b;", "", "", "d", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/iot/cloud/bean/thing/common/NextEvent;", "b", "Lpf0/j;", "c", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a();

        LiveData<NextEvent> b();

        void c();

        String d();
    }

    public /* synthetic */ NextEventFeature(LifecycleOwner lifecycleOwner, ThingNextEventView thingNextEventView, kotlin.jvm.internal.f fVar) {
        this(lifecycleOwner, thingNextEventView);
    }

    public static final NextEventFeature f(LifecycleOwner lifecycleOwner, ThingNextEventView thingNextEventView) {
        return INSTANCE.a(lifecycleOwner, thingNextEventView);
    }

    private final void g(String str) {
        qb0.a.q("NextEventFeature", str);
    }

    private final void h() {
        g("nextEventEndTaskRefreshStrategy");
        ze0.q<Long> qVarG0 = ze0.q.g0(1L, 3L, 0L, 2L, TimeUnit.SECONDS, jf0.a.c());
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.NextEventFeature$nextEventEndTaskRefreshStrategy$1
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
                NextEventFeature.b bVar = this.this$0.mHelper;
                if (bVar != null) {
                    bVar.c();
                }
                NextEventFeature.b bVar2 = this.this$0.mHelper;
                if (bVar2 != null) {
                    bVar2.a();
                }
            }
        };
        qVarG0.G(new df0.g() { // from class: com.tplink.iot.devicecommon.feature.z
            @Override // df0.g
            public final void accept(Object obj) {
                NextEventFeature.i(lVar, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(NextEventFeature this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(NextEventFeature this$0, NextEvent nextEvent) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ThingNextEventView thingNextEventView = this$0.thingNextEventView;
        if (thingNextEventView != null) {
            b bVar = this$0.mHelper;
            thingNextEventView.s(nextEvent, bVar != null ? bVar.d() : null);
        }
    }

    private final void m() {
        o();
        ze0.q<Long> qVarG0 = ze0.q.g0(1L, 2L, 0L, 3L, TimeUnit.SECONDS, jf0.a.c());
        final yf0.l<Long, pf0.j> lVar = new yf0.l<Long, pf0.j>() { // from class: com.tplink.iot.devicecommon.feature.NextEventFeature$startNextEventRefreshTimer$1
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
                NextEventFeature.b bVar = this.this$0.mHelper;
                if (bVar != null) {
                    bVar.c();
                }
            }
        };
        this.mNextEventTimerDisposable = qVarG0.M0(new df0.g() { // from class: com.tplink.iot.devicecommon.feature.y
            @Override // df0.g
            public final void accept(Object obj) {
                NextEventFeature.n(lVar, obj);
            }
        });
        g("startNextEventRefreshTimer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void o() {
        g("stopNextEventRefreshTimer");
        io.reactivex.disposables.b bVar = this.mNextEventTimerDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public final void l(b helper) {
        kotlin.jvm.internal.j.h(helper, "helper");
        this.mHelper = helper;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        LiveData<NextEvent> liveDataB;
        g("onCreate: " + this.owner.getLifecycle().getCurrentState());
        ThingNextEventView thingNextEventView = this.thingNextEventView;
        if (thingNextEventView != null) {
            thingNextEventView.setOnNextEventCallback(new ThingNextEventView.d() { // from class: com.tplink.iot.devicecommon.feature.w
                @Override // com.tplink.libbaseui.base.widget.businessview.ThingNextEventView.d
                public final void a() {
                    NextEventFeature.j(this.f39122a);
                }
            });
        }
        b bVar = this.mHelper;
        if (bVar == null || (liveDataB = bVar.b()) == null) {
            return;
        }
        liveDataB.observe(this.owner, new Observer() { // from class: com.tplink.iot.devicecommon.feature.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NextEventFeature.k(this.f39123a, (NextEvent) obj);
            }
        });
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        g("onDestroy");
        ThingNextEventView thingNextEventView = this.thingNextEventView;
        if (thingNextEventView != null) {
            thingNextEventView.g();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        g("onPause");
        o();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        g("onResume");
        m();
    }

    private NextEventFeature(LifecycleOwner lifecycleOwner, ThingNextEventView thingNextEventView) {
        this.owner = lifecycleOwner;
        this.thingNextEventView = thingNextEventView;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
