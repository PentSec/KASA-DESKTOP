package com.tplink.hellotp.features.lightingeffects.createedit;

import android.content.Intent;
import com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteEffectResult;
import com.tplink.hellotp.util.o;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CreateEditCustomEffectArgs.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/a;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f17978b = pn.a.a();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: CreateEditCustomEffectArgs.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/a$a;", "", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/d;", "deleteEffectResult", "Landroid/content/Intent;", "c", "intent", "a", "", "REQUEST_CODE", "I", "b", "()I", "", "EXTRA_KEY_DELETE_EFFECT_RESULT", "Ljava/lang/String;", "EXTRA_KEY_DEVICE_ID", "EXTRA_KEY_EDIT_MODE", "EXTRA_KEY_EFFECT_ID", "EXTRA_KEY_GROUP_ID", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final DeleteEffectResult a(Intent intent) {
            return (DeleteEffectResult) o.a(intent, "delete_effect_result", DeleteEffectResult.class);
        }

        public final int b() {
            return a.f17978b;
        }

        public final Intent c(DeleteEffectResult deleteEffectResult) {
            j.h(deleteEffectResult, "deleteEffectResult");
            Intent intent = new Intent();
            o.f(intent, "delete_effect_result", deleteEffectResult);
            return intent;
        }

        private Companion() {
        }
    }
}
