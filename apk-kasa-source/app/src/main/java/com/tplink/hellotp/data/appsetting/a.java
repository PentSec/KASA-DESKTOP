package com.tplink.hellotp.data.appsetting;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.appsetting.model.AppSetting;
import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppSettingRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J$\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH&J\u001a\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H&J\u001a\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u000f\u001a\u00020\u000eH&¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/data/appsetting/a;", "Lio/a;", "Lcom/tplinkra/appsetting/model/AppSetting;", "appSetting", "Ldo/b;", "Lcom/tplinkra/iot/IOTResponse;", "F", "", "key", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", ExifInterface.GPS_DIRECTION_TRUE, "get", "y0", "Lpf0/j;", "D", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends io.a {
    void D();

    p000do.b<IOTResponse<?>> F(AppSetting appSetting);

    p000do.b<IOTResponse<?>> T(String key, CachePolicy.Type cachePolicyType);

    p000do.b<IOTResponse<?>> get(String key);

    p000do.b<IOTResponse<?>> y0(AppSetting appSetting);
}
