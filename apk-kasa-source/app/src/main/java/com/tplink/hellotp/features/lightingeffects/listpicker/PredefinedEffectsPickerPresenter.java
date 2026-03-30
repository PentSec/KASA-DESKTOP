package com.tplink.hellotp.features.lightingeffects.listpicker;

import com.tplink.hellotp.ui.mvp.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;
import yh.LightingEffectItemViewModel;

/* JADX INFO: compiled from: PredefinedEffectsPickerPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/listpicker/PredefinedEffectsPickerPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/lightingeffects/listpicker/b;", "Lcom/tplink/hellotp/features/lightingeffects/listpicker/a;", "", "Lyh/a;", "existingViewModels", "Lpf0/j;", "X5", "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/data/lightingeffects/b;", "d", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/data/lightingeffects/b;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PredefinedEffectsPickerPresenter extends e<b> implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    public PredefinedEffectsPickerPresenter(zd0.a appConfig, com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository) {
        j.h(appConfig, "appConfig");
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        this.appConfig = appConfig;
        this.lightingEffectsRepository = lightingEffectsRepository;
    }

    @Override // com.tplink.hellotp.features.lightingeffects.listpicker.a
    public void X5(List<LightingEffectItemViewModel> existingViewModels) {
        j.h(existingViewModels, "existingViewModels");
        l.d(this, null, null, new PredefinedEffectsPickerPresenter$loadPredefinedEffects$1(this, existingViewModels, null), 3, null);
    }
}
