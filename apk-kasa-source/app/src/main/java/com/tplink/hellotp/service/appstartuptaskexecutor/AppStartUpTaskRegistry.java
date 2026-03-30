package com.tplink.hellotp.service.appstartuptaskexecutor;

import android.content.Context;
import com.tplink.hellotp.features.activitycenterold.setting.overheatsetting.OverheatNotificationSettingCreateService;
import com.tplink.hellotp.features.kasacare.expirednotification.KasaCareExpiredNotificationSettingCreateService;
import com.tplink.hellotp.service.appstartuptaskexecutor.AppStartUpTaskRegistry;
import com.tplink.hellotp.util.r;
import java.util.ArrayList;
import java.util.List;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class AppStartUpTaskRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f21895a = "AppStartUpTaskRegistry";

    static List<b> b(Context context) {
        return new AnonymousClass1(context);
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.service.appstartuptaskexecutor.AppStartUpTaskRegistry$1, reason: invalid class name */
    class AnonymousClass1 extends ArrayList<com.tplink.hellotp.service.appstartuptaskexecutor.b> {
        final /* synthetic */ Context val$context;

        /* JADX INFO: renamed from: com.tplink.hellotp.service.appstartuptaskexecutor.AppStartUpTaskRegistry$1$a */
        class a implements com.tplink.hellotp.service.appstartuptaskexecutor.b {
            a() {
            }

            @Override // com.tplink.hellotp.service.appstartuptaskexecutor.b
            public void a() {
                com.tplink.hellotp.features.kasacare.d dVar = (com.tplink.hellotp.features.kasacare.d) i.u().h().get(com.tplink.hellotp.features.kasacare.d.class);
                dVar.b(io.b.d(io.b.c()));
                try {
                    dVar.d();
                } catch (Exception e11) {
                    r.b(AppStartUpTaskRegistry.f21895a, r.d(e11));
                }
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.service.appstartuptaskexecutor.AppStartUpTaskRegistry$1$b */
        class b implements com.tplink.hellotp.service.appstartuptaskexecutor.b {
            b() {
            }

            @Override // com.tplink.hellotp.service.appstartuptaskexecutor.b
            public void a() {
                zd0.a aVarS = zd0.a.s(AnonymousClass1.this.val$context);
                if (aVarS.c0() && aVarS.k0() && !ba.a.a(AnonymousClass1.this.val$context).c(aVarS.E()).booleanValue()) {
                    OverheatNotificationSettingCreateService.j(AnonymousClass1.this.val$context);
                }
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.service.appstartuptaskexecutor.AppStartUpTaskRegistry$1$c */
        class c implements com.tplink.hellotp.service.appstartuptaskexecutor.b {
            c() {
            }

            @Override // com.tplink.hellotp.service.appstartuptaskexecutor.b
            public void a() {
                zd0.a aVarS = zd0.a.s(AnonymousClass1.this.val$context);
                if (aVarS.c0() && aVarS.k0()) {
                    nh.a aVarA = nh.a.a(AnonymousClass1.this.val$context);
                    if (aVarA.c(aVarS.E()).booleanValue() || aVarA.e(aVarS.E()).booleanValue() || aVarA.d(aVarS.E()).booleanValue()) {
                        return;
                    }
                    KasaCareExpiredNotificationSettingCreateService.n(AnonymousClass1.this.val$context);
                }
            }
        }

        AnonymousClass1(final Context context) {
            this.val$context = context;
            add(new a());
            add(new b());
            add(new c());
            add(new d());
            add(new com.tplink.hellotp.service.appstartuptaskexecutor.b() { // from class: com.tplink.hellotp.service.appstartuptaskexecutor.a
                @Override // com.tplink.hellotp.service.appstartuptaskexecutor.b
                public final void a() {
                    AppStartUpTaskRegistry.AnonymousClass1.f(context);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void f(Context context) {
            try {
                zd0.a aVarS = zd0.a.s(context);
                if (aVarS.c0() && aVarS.k0()) {
                    com.tplink.hellotp.domain.lightingeffects.d dVar = (com.tplink.hellotp.domain.lightingeffects.d) i.u().h().get(com.tplink.hellotp.domain.lightingeffects.d.class);
                    dVar.c(io.b.d(io.b.c()));
                    dVar.u(true);
                }
            } catch (Exception e11) {
                r.b(AppStartUpTaskRegistry.f21895a, r.d(e11));
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.service.appstartuptaskexecutor.AppStartUpTaskRegistry$1$d */
        class d implements com.tplink.hellotp.service.appstartuptaskexecutor.b {
            d() {
            }

            @Override // com.tplink.hellotp.service.appstartuptaskexecutor.b
            public void a() {
            }
        }
    }
}
