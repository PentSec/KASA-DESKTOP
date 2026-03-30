package com.tplink.hellotp.features.lightingeffects.overview.colorpainting;

import android.app.Activity;
import android.view.ViewGroup;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectActivity;
import com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionComponent;
import com.tplink.hellotp.util.a0;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import w8.b;
import w8.e;
import xh.a;

/* JADX INFO: compiled from: ColorPaintingEffectsSectionComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/colorpainting/ColorPaintingEffectsSectionComponent;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/CustomizedEffectsSectionComponent;", "Landroid/view/ViewGroup;", "container", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b;", "b", "", "effectId", "Lpf0/j;", "f", "p", "Landroid/view/ViewGroup;", "", "q", "Z", "pickerMode", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lw8/e;", "filter", "<init>", "(Landroid/view/ViewGroup;Lcom/tplinkra/iot/devices/DeviceContext;ZLw8/e;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorPaintingEffectsSectionComponent extends CustomizedEffectsSectionComponent {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final ViewGroup container;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean pickerMode;

    public /* synthetic */ ColorPaintingEffectsSectionComponent(ViewGroup viewGroup, DeviceContext deviceContext, boolean z11, e eVar, int i11, f fVar) {
        this(viewGroup, deviceContext, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? new b(null, null, 3, null) : eVar);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionComponent
    public com.tplink.hellotp.features.lightingeffects.overview.customized.b b(ViewGroup container) {
        j.h(container, "container");
        return new a(container);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionComponent
    protected void f(String str) {
        Activity activityG = a0.g(this.container.getContext());
        DeviceContext deviceContext = getDeviceContext();
        if (activityG == null || deviceContext == null) {
            return;
        }
        CreateEditColorPaintingEffectActivity.INSTANCE.a(activityG, deviceContext, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorPaintingEffectsSectionComponent(ViewGroup container, DeviceContext deviceContext, boolean z11, e filter) {
        super(container, deviceContext, z11, filter, null, 16, null);
        j.h(container, "container");
        j.h(filter, "filter");
        this.container = container;
        this.pickerMode = z11;
    }
}
