package com.tplink.hellotp.features.lightingeffects.createedit.setname;

import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.features.lightingeffects.createedit.setname.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: SetEffectNamePresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001dB\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ\"\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u001c\u0010\r\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/setname/SetEffectNamePresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/setname/c;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/setname/b;", "", "currentName", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "data", "", "editMode", "Lpf0/j;", "M5", "desiredName", "E5", "Lcom/tplink/hellotp/data/lightingeffects/b;", "c", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/c;", "d", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/c;", "sanitizeEffectNameInteractor", "", "e", "Ljava/util/List;", "existingNames", "<init>", "(Lcom/tplink/hellotp/data/lightingeffects/b;Lcom/tplink/hellotp/domain/lightingeffects/createedit/c;)V", "f", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SetEffectNamePresenter extends com.tplink.hellotp.ui.mvp.e<c> implements b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f18149g;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.createedit.c sanitizeEffectNameInteractor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<String> existingNames;

    static {
        String simpleName = SetEffectNamePresenter.class.getSimpleName();
        j.g(simpleName, "SetEffectNamePresenter::class.java.simpleName");
        f18149g = simpleName;
    }

    public SetEffectNamePresenter(com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository, com.tplink.hellotp.domain.lightingeffects.createedit.c sanitizeEffectNameInteractor) {
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        j.h(sanitizeEffectNameInteractor, "sanitizeEffectNameInteractor");
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.sanitizeEffectNameInteractor = sanitizeEffectNameInteractor;
        lightingEffectsRepository.c(this);
        sanitizeEffectNameInteractor.c(this);
        this.existingNames = new ArrayList();
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.setname.b
    public void E5(String str, String str2) {
        l.d(this, null, null, new SetEffectNamePresenter$validateInput$1(this, str, str2, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.setname.b
    public void M5(String str, CustomEffectViewModelData data, boolean z11) {
        j.h(data, "data");
        c cVar = (c) B8();
        if (cVar != null) {
            cVar.Xc(new d.LoadingState(true));
        }
        l.d(this, null, null, new SetEffectNamePresenter$changeName$1(data, z11, str, this, null), 3, null);
        c cVar2 = (c) B8();
        if (cVar2 != null) {
            cVar2.Xc(new d.LoadingState(false));
        }
    }
}
