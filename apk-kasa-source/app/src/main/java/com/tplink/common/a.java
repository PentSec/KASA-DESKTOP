package com.tplink.common;

import android.os.Build;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidTerminalUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/common/a;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.tplink.common.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: AndroidTerminalUtil.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u0006\u0010\u0007\u001a\u00020\u0002R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/common/a$a;", "", "", "d", "c", "b", "e", "a", "TERMINAL_META", "Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return "Android " + e();
        }

        public final String b() {
            return c() + ' ' + d();
        }

        public final String c() {
            String MANUFACTURER = Build.MANUFACTURER;
            kotlin.jvm.internal.j.g(MANUFACTURER, "MANUFACTURER");
            return MANUFACTURER;
        }

        public final String d() {
            String MODEL = Build.MODEL;
            kotlin.jvm.internal.j.g(MODEL, "MODEL");
            return MODEL;
        }

        public final String e() {
            String RELEASE = Build.VERSION.RELEASE;
            kotlin.jvm.internal.j.g(RELEASE, "RELEASE");
            return RELEASE;
        }

        private Companion() {
        }
    }
}
