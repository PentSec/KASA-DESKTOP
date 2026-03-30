package com.tplink.hellotp.domain.lightingeffects.createedit;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: SanitizeEffectNameInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u001aB\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u001e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0002J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016J%\u0010\u0010\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0003H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/SanitizeEffectNameInteractorImpl;", "Lv8/a;", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/c;", "", "desiredName", "", "existingNames", "T0", "currentName", "", "S0", "(Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "P", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "E0", "Lcom/tplink/hellotp/data/lightingeffects/b;", "l", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "<init>", "(Lcom/tplink/hellotp/data/lightingeffects/b;)V", "m", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SanitizeEffectNameInteractorImpl extends v8.a implements c {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f11368n;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.lightingeffects.createedit.SanitizeEffectNameInteractorImpl$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SanitizeEffectNameInteractor.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/SanitizeEffectNameInteractorImpl$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return SanitizeEffectNameInteractorImpl.f11368n;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = SanitizeEffectNameInteractorImpl.class.getSimpleName();
        j.g(simpleName, "SanitizeEffectNameIntera…pl::class.java.simpleName");
        f11368n = simpleName;
    }

    public SanitizeEffectNameInteractorImpl(com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository) {
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        this.lightingEffectsRepository = lightingEffectsRepository;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object S0(String str, kotlin.coroutines.c<? super List<String>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new SanitizeEffectNameInteractorImpl$getExistingEffectNames$2(this, str, null), cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String T0(String desiredName, List<String> existingNames) {
        String string;
        int i11 = 0;
        String str = desiredName;
        while (existingNames.contains(str)) {
            i11++;
            str = desiredName + ' ' + i11;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(desiredName);
        if (i11 > 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(' ');
            sb3.append(i11);
            string = sb3.toString();
        } else {
            string = "";
        }
        sb2.append(string);
        return sb2.toString();
    }

    @Override // com.tplink.hellotp.domain.lightingeffects.createedit.c
    public Object E0(String str, kotlin.coroutines.c<? super List<String>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new SanitizeEffectNameInteractorImpl$getExistingNames$2(this, str, null), cVar);
    }

    @Override // com.tplink.hellotp.domain.lightingeffects.createedit.c
    public Object P(String str, String str2, kotlin.coroutines.c<? super String> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new SanitizeEffectNameInteractorImpl$execute$2(this, str, str2, null), cVar);
    }

    @Override // v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.lightingEffectsRepository.c(scope);
    }
}
