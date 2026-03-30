package sh;

import com.tplinkra.common.utils.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LegalUpdatesUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lsh/b;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: sh.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LegalUpdatesUtils.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u000b"}, d2 = {"Lsh/b$a;", "", "Lzd0/a;", "appConfig", "Le9/c;", "accountSettingPersistence", "", "b", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final boolean a(zd0.a appConfig, e9.c accountSettingPersistence) {
            j.h(appConfig, "appConfig");
            j.h(accountSettingPersistence, "accountSettingPersistence");
            if (!TextUtils.a(accountSettingPersistence.b()) && appConfig.c0() && appConfig.k0()) {
                return !appConfig.f0();
            }
            return false;
        }

        public final boolean b(zd0.a appConfig, e9.c accountSettingPersistence) {
            j.h(appConfig, "appConfig");
            j.h(accountSettingPersistence, "accountSettingPersistence");
            if (!TextUtils.a(accountSettingPersistence.b()) && appConfig.c0() && appConfig.k0()) {
                return !appConfig.i0();
            }
            return false;
        }

        private Companion() {
        }
    }
}
