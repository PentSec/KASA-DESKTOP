package com.tplink.hellotp.features.accountmanagement.logout.postlogout;

import android.content.Context;
import com.tplink.hellotp.features.accountmanagement.logout.postlogout.PostLogoutTasksRegistry;
import com.tplink.hellotp.util.r;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import x7.i;

/* JADX INFO: compiled from: PostLogoutTasksRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/tplink/hellotp/features/accountmanagement/logout/postlogout/PostLogoutTasksRegistry;", "", "<init>", "()V", "a", "Companion", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PostLogoutTasksRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f11480b;

    /* JADX INFO: compiled from: PostLogoutTasksRegistry.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/accountmanagement/logout/postlogout/PostLogoutTasksRegistry$Companion;", "", "Landroid/content/Context;", "context", "", "Ljava/lang/Runnable;", "d", "", "TAG", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e() {
            try {
                com.tplink.hellotp.data.lightingeffects.b bVar = (com.tplink.hellotp.data.lightingeffects.b) i.u().h().get(com.tplink.hellotp.data.lightingeffects.b.class);
                j0 j0VarE = io.b.e(null, 1, null);
                bVar.c(j0VarE);
                l.d(j0VarE, null, null, new PostLogoutTasksRegistry$Companion$getTasks$1$1(bVar, null), 3, null);
            } catch (Exception e11) {
                r.b(PostLogoutTasksRegistry.INSTANCE.c(), r.d(e11));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f() {
            try {
                com.tplink.hellotp.data.kasacare.b bVar = (com.tplink.hellotp.data.kasacare.b) i.u().h().get(com.tplink.hellotp.data.kasacare.b.class);
                j0 j0VarE = io.b.e(null, 1, null);
                bVar.c(j0VarE);
                l.d(j0VarE, null, null, new PostLogoutTasksRegistry$Companion$getTasks$2$1(bVar, null), 3, null);
            } catch (Exception e11) {
                r.b(PostLogoutTasksRegistry.INSTANCE.c(), r.d(e11));
            }
        }

        public final String c() {
            return PostLogoutTasksRegistry.f11480b;
        }

        public final List<Runnable> d(Context context) {
            j.h(context, "context");
            return kotlin.collections.r.l(new Runnable() { // from class: com.tplink.hellotp.features.accountmanagement.logout.postlogout.a
                @Override // java.lang.Runnable
                public final void run() {
                    PostLogoutTasksRegistry.Companion.e();
                }
            }, new Runnable() { // from class: com.tplink.hellotp.features.accountmanagement.logout.postlogout.b
                @Override // java.lang.Runnable
                public final void run() {
                    PostLogoutTasksRegistry.Companion.f();
                }
            });
        }

        private Companion() {
        }
    }

    static {
        String simpleName = PostLogoutTasksRegistry.class.getSimpleName();
        j.g(simpleName, "PostLogoutTasksRegistry::class.java.simpleName");
        f11480b = simpleName;
    }
}
