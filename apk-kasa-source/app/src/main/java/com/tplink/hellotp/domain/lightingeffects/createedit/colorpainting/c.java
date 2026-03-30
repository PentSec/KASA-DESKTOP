package com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting;

import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: SaveColorPaintingEffectInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u000b2\u00020\u0001:\u0001\fJ3\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/c;", "Lv8/b;", "", "effectId", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "inputData", "", "editMode", "Lcom/tplinkra/iot/IOTResponse;", "d", "(Ljava/lang/String;Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "h", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface c extends v8.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f11385a;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SaveColorPaintingEffectInteractor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u001f\u0010\b\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/c$a;", "", "", "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "TAG", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f11385a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final String TAG = c.class.getSimpleName();

        private Companion() {
        }

        public final String a() {
            return TAG;
        }
    }

    Object d(String str, CustomEffectViewModelData customEffectViewModelData, boolean z11, kotlin.coroutines.c<? super IOTResponse<?>> cVar);
}
