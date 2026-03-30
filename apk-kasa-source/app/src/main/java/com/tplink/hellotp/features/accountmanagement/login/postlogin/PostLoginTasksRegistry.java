package com.tplink.hellotp.features.accountmanagement.login.postlogin;

import android.content.Context;
import com.tplink.hellotp.features.accountmanagement.login.postlogin.PostLoginTasksRegistry;
import com.tplink.hellotp.service.HelloIOTCloudService;
import com.tplink.hellotp.util.r;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import x7.i;

/* JADX INFO: compiled from: PostLoginTasksRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/accountmanagement/login/postlogin/PostLoginTasksRegistry;", "", "<init>", "()V", "a", "Companion", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PostLoginTasksRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f11474b;

    /* JADX INFO: compiled from: PostLoginTasksRegistry.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/accountmanagement/login/postlogin/PostLoginTasksRegistry$Companion;", "", "Landroid/content/Context;", "context", "", "Ljava/lang/Runnable;", "f", "", "TAG", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g() {
            try {
                zd0.a aVarR = zd0.a.r();
                if (zd0.b.h() && aVarR.k0()) {
                    com.tplink.hellotp.domain.lightingeffects.d dVar = (com.tplink.hellotp.domain.lightingeffects.d) i.u().h().get(com.tplink.hellotp.domain.lightingeffects.d.class);
                    j0 j0VarE = io.b.e(null, 1, null);
                    dVar.c(j0VarE);
                    l.d(j0VarE, null, null, new PostLoginTasksRegistry$Companion$getTasks$1$1(dVar, null), 3, null);
                }
            } catch (Exception e11) {
                r.b(PostLoginTasksRegistry.INSTANCE.e(), r.d(e11));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(Context context) {
            j.h(context, "$context");
            HelloIOTCloudService.b(context, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void i() {
            com.tplink.hellotp.features.kasacare.d dVar = (com.tplink.hellotp.features.kasacare.d) i.u().h().get(com.tplink.hellotp.features.kasacare.d.class);
            dVar.b(io.b.d(io.b.c()));
            try {
                dVar.d();
            } catch (Exception e11) {
                qb0.a.f(PostLoginTasksRegistry.INSTANCE.e(), e11.getMessage());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void j() {
            i.u().p().a().o(i.u().c().getCameraDevices(), td0.c.o(zd0.a.r()));
        }

        public final String e() {
            return PostLoginTasksRegistry.f11474b;
        }

        public final List<Runnable> f(final Context context) {
            j.h(context, "context");
            return kotlin.collections.r.l(new Runnable() { // from class: com.tplink.hellotp.features.accountmanagement.login.postlogin.a
                @Override // java.lang.Runnable
                public final void run() {
                    PostLoginTasksRegistry.Companion.g();
                }
            }, new Runnable() { // from class: com.tplink.hellotp.features.accountmanagement.login.postlogin.b
                @Override // java.lang.Runnable
                public final void run() {
                    PostLoginTasksRegistry.Companion.h(context);
                }
            }, new Runnable() { // from class: com.tplink.hellotp.features.accountmanagement.login.postlogin.c
                @Override // java.lang.Runnable
                public final void run() {
                    PostLoginTasksRegistry.Companion.i();
                }
            }, new Runnable() { // from class: com.tplink.hellotp.features.accountmanagement.login.postlogin.d
                @Override // java.lang.Runnable
                public final void run() {
                    PostLoginTasksRegistry.Companion.j();
                }
            });
        }

        private Companion() {
        }
    }

    static {
        String simpleName = PostLoginTasksRegistry.class.getSimpleName();
        j.g(simpleName, "PostLoginTasksRegistry::class.java.simpleName");
        f11474b = simpleName;
    }
}
