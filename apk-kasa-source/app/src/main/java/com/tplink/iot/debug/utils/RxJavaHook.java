package com.tplink.iot.debug.utils;

import com.tplink.iot.debug.floatingwindow.DebugFloatingWindow;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import kotlin.Metadata;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: RxJavaHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0007¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/debug/utils/RxJavaHook;", "", "Lpf0/j;", "b", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RxJavaHook {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RxJavaHook f38996a = new RxJavaHook();

    private RxJavaHook() {
    }

    public static final void b() {
        final RxJavaHook$init$1 rxJavaHook$init$1 = new l<Throwable, j>() { // from class: com.tplink.iot.debug.utils.RxJavaHook$init$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ j invoke(Throwable th2) {
                invoke2(th2);
                return j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(final Throwable th2) {
                qb0.a.f("RxJavaHook", "Error handler throwable: " + th2);
                if (th2 instanceof OnErrorNotImplementedException) {
                    DebugFloatingWindow.f38917p.c(new l<DebugFloatingWindow, j>() { // from class: com.tplink.iot.debug.utils.RxJavaHook$init$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // yf0.l
                        public /* bridge */ /* synthetic */ j invoke(DebugFloatingWindow debugFloatingWindow) {
                            invoke2(debugFloatingWindow);
                            return j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(DebugFloatingWindow it) {
                            kotlin.jvm.internal.j.h(it, "it");
                            it.y().f(th2.getCause());
                        }
                    });
                } else {
                    DebugFloatingWindow.f38917p.c(new l<DebugFloatingWindow, j>() { // from class: com.tplink.iot.debug.utils.RxJavaHook$init$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // yf0.l
                        public /* bridge */ /* synthetic */ j invoke(DebugFloatingWindow debugFloatingWindow) {
                            invoke2(debugFloatingWindow);
                            return j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(DebugFloatingWindow it) {
                            kotlin.jvm.internal.j.h(it, "it");
                            it.y().f(th2);
                        }
                    });
                }
            }
        };
        if0.a.B(new df0.g() { // from class: com.tplink.iot.debug.utils.i
            @Override // df0.g
            public final void accept(Object obj) {
                RxJavaHook.c(rxJavaHook$init$1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }
}
