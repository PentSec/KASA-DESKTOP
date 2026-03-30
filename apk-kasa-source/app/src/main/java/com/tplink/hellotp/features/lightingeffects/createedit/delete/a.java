package com.tplink.hellotp.features.lightingeffects.createedit.delete;

import kotlin.Metadata;

/* JADX INFO: compiled from: DeleteCustomizedEffectContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H&J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/a;", "Lcom/tplink/hellotp/ui/mvp/b;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/b;", "", "deletedEffectId", "replacementEffectId", "Lpf0/j;", "e3", "c0", "R0", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends com.tplink.hellotp.ui.mvp.b<b> {

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.delete.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeleteCustomizedEffectContract.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C0305a {
        public static /* synthetic */ void a(a aVar, String str, String str2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadEffect");
            }
            if ((i11 & 2) != 0) {
                str2 = null;
            }
            aVar.e3(str, str2);
        }
    }

    void R0(String str);

    void c0(String str, String str2);

    void e3(String str, String str2);
}
