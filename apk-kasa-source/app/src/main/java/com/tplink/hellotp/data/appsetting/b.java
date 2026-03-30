package com.tplink.hellotp.data.appsetting;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.appsetting.impl.RetrieveAppSettingResponse;
import com.tplinkra.appsetting.model.AppSetting;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AppSettingRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u0006\u0012\u0002\b\u00030\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplinkra/iot/IOTResponse;", "Ljava/lang/Class;", "clazz", "b", "(Lcom/tplinkra/iot/IOTResponse;Ljava/lang/Class;)Ljava/lang/Object;", "Lcom/tplinkra/appsetting/model/AppSetting;", "a", "(Lcom/tplinkra/appsetting/model/AppSetting;Ljava/lang/Class;)Ljava/lang/Object;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final <T> T a(AppSetting appSetting, Class<T> clazz) {
        j.h(appSetting, "<this>");
        j.h(clazz, "clazz");
        return (T) JsonUtils.b(appSetting.getSettings(), clazz);
    }

    public static final <T> T b(IOTResponse<?> iOTResponse, Class<T> clazz) {
        AppSetting appSetting;
        j.h(iOTResponse, "<this>");
        j.h(clazz, "clazz");
        Object data = iOTResponse.getData();
        RetrieveAppSettingResponse retrieveAppSettingResponse = data instanceof RetrieveAppSettingResponse ? (RetrieveAppSettingResponse) data : null;
        if (retrieveAppSettingResponse == null || (appSetting = retrieveAppSettingResponse.getAppSetting()) == null) {
            return null;
        }
        return (T) a(appSetting, clazz);
    }
}
