package com.tplink.hellotp.features.lightingeffects.overview.colorpreset;

import com.tplink.hellotp.features.lightingeffects.overview.colorpreset.model.ColorPreset;
import com.tplink.hellotp.model.AppManager;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: ColorPresetSectionPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\u000e\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u0005H\u0016R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/ColorPresetSectionPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/c;", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/b;", "", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/model/ColorPreset;", "colors", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/a;", "G8", "Lpf0/j;", "p8", "colorPreset", "L4", "Lcom/tplink/hellotp/data/colorpreset/a;", "c", "Lcom/tplink/hellotp/data/colorpreset/a;", "colorPresetRepository", "Lcom/tplink/hellotp/domain/device/light/a;", "d", "Lcom/tplink/hellotp/domain/device/light/a;", "applyLightStateInteractor", "Lcom/tplink/hellotp/model/AppManager;", "e", "Lcom/tplink/hellotp/model/AppManager;", "appManager", "<init>", "(Lcom/tplink/hellotp/data/colorpreset/a;Lcom/tplink/hellotp/domain/device/light/a;Lcom/tplink/hellotp/model/AppManager;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorPresetSectionPresenter extends com.tplink.hellotp.ui.mvp.e<c> implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.colorpreset.a colorPresetRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.light.a applyLightStateInteractor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final AppManager appManager;

    public ColorPresetSectionPresenter(com.tplink.hellotp.data.colorpreset.a colorPresetRepository, com.tplink.hellotp.domain.device.light.a applyLightStateInteractor, AppManager appManager) {
        j.h(colorPresetRepository, "colorPresetRepository");
        j.h(applyLightStateInteractor, "applyLightStateInteractor");
        j.h(appManager, "appManager");
        this.colorPresetRepository = colorPresetRepository;
        this.applyLightStateInteractor = applyLightStateInteractor;
        this.appManager = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ColorPresetItemViewModel> G8(List<ColorPreset> colors, DeviceContext deviceContext) {
        ArrayList arrayList = new ArrayList();
        if (deviceContext != null) {
            Iterator<ColorPreset> it = colors.iterator();
            while (it.hasNext()) {
                arrayList.add(new ColorPresetItemViewModel(false, false, deviceContext, it.next(), 3, null));
            }
        }
        return arrayList;
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.colorpreset.b
    public void L4(DeviceContext deviceContext, ColorPreset colorPreset) {
        j.h(colorPreset, "colorPreset");
        l.d(this, null, null, new ColorPresetSectionPresenter$applyColorPreset$1(deviceContext, this, colorPreset, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.colorpreset.b
    public void p8(DeviceContext deviceContext) {
        l.d(this, null, null, new ColorPresetSectionPresenter$loadColorPresets$1(this, deviceContext, null), 3, null);
    }
}
