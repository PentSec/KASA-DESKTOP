package com.tplink.hellotp.features.lightingeffects.createedit.base;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.features.lightingeffects.createedit.base.b;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J$\u0010\f\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H&J,\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&J\u0018\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H&¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/a;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/b;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lcom/tplink/hellotp/ui/mvp/b;", "", "effectId", "", "editMode", "Lpf0/j;", "a5", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "viewModelData", "q0", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "L0", "S6", "", "numColors", "P0", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a<V extends b> extends com.tplink.hellotp.ui.mvp.b<V> {
    void L0(DeviceContext deviceContext, String str);

    void P0(CustomEffectViewModelData customEffectViewModelData, int i11);

    void S6(DeviceContext deviceContext, String str, CustomEffectViewModelData customEffectViewModelData, boolean z11);

    void a5(String str, boolean z11);

    void q0(String str, CustomEffectViewModelData customEffectViewModelData, boolean z11);
}
