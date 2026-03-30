package com.tplink.hellotp.domain.lightingeffects.createedit;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SanitizeEffectNameInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J'\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H¦@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/c;", "Lv8/b;", "", "currentName", "desiredName", "P", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "", "E0", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface c extends v8.b {

    /* JADX INFO: compiled from: SanitizeEffectNameInteractor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a {
        public static /* synthetic */ Object a(c cVar, String str, String str2, kotlin.coroutines.c cVar2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
            }
            if ((i11 & 1) != 0) {
                str = null;
            }
            return cVar.P(str, str2, cVar2);
        }
    }

    Object E0(String str, kotlin.coroutines.c<? super List<String>> cVar);

    Object P(String str, String str2, kotlin.coroutines.c<? super String> cVar);
}
