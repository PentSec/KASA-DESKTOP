package com.tplink.libtapocameranetwork.model.camerahub;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.h;
import com.google.gson.reflect.a;
import com.tplink.libbasenetwork.bean.sub.common.IoTSubResponse;
import com.tplink.libbasenetwork.bean.sub.common.SubMultipleResponse;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.TypeDispatcher;
import com.tplink.libtapocameranetwork.model.Wrapper;
import com.tplink.libtapocameranetwork.model.Wrappers;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.lang.reflect.Type;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import xc0.b;
import yc0.c;

/* JADX INFO: compiled from: CameraHubModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u0000\u001a*\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u001a6\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000f\"\u0004\b\u0000\u0010\u0006*\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u001a.\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000f\"\u0004\b\u0000\u0010\u0006*\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u001a(\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t\"\u0004\b\u0000\u0010\u0006*\u0004\u0018\u00010\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u001a\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013\u001a\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0013\u001a\n\u0010\u001a\u001a\u00020\u0019*\u00020\u0013¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/Wrappers;", "wrappers", "Lcom/tplink/libtapocameranetwork/model/camerahub/GenericChildDeviceList;", "getChildDeviceListFromWrappers", "Lcom/tplink/libtapocameranetwork/model/camerahub/ChildDeviceComponentList;", "getChildDeviceComponentListFromWrappers", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "clazz", "Lcom/tplink/libtapocameranetwork/model/Response;", "getControlChildResponseFromWrappers", "Lcom/tplink/libbasenetwork/bean/sub/common/SubMultipleResponse;", "", FirebaseAnalytics.Param.METHOD, "resultClz", "Lcom/tplink/libbasenetwork/bean/sub/common/IoTSubResponse;", "resolveResponseOrNull", "resolveFirstResponseOrNull", "resolveIoTSubFirstMethodResponseOrNull", "Lcom/google/gson/j;", "jsonObject", "Lcom/tplink/libutility/enumerate/EnumDeviceType;", "resolveChildDeviceType", "", "isChildCameraType", "Lcom/tplink/libtapocameranetwork/model/camerahub/ChildBasicInfo;", "transformIntoChildBasicInfo", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 5, mv = {1, 7, 1}, xs = "com/tplink/libtapocameranetwork/model/camerahub/CameraHubModel")
final /* synthetic */ class CameraHubModel__CameraHubModelAdapterKt {
    public static final ChildDeviceComponentList getChildDeviceComponentListFromWrappers(Wrappers wrappers) {
        j.h(wrappers, "wrappers");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (wrapper.getData() instanceof h) {
                return (ChildDeviceComponentList) TypeDispatcher.INSTANCE.fromJson((h) wrapper.getData(), ChildDeviceComponentList.class);
            }
        }
        return null;
    }

    public static final GenericChildDeviceList getChildDeviceListFromWrappers(Wrappers wrappers) {
        j.h(wrappers, "wrappers");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (wrapper.getData() instanceof h) {
                return (GenericChildDeviceList) TypeDispatcher.INSTANCE.fromJson((h) wrapper.getData(), GenericChildDeviceList.class);
            }
        }
        return null;
    }

    public static final <T> Response<T> getControlChildResponseFromWrappers(Wrappers wrappers, Class<T> clazz) {
        j.h(wrappers, "wrappers");
        j.h(clazz, "clazz");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (wrapper.getData() instanceof h) {
                Type type = new a<ControlChildResponseData<Response<h>>>() { // from class: com.tplink.libtapocameranetwork.model.camerahub.CameraHubModel__CameraHubModelAdapterKt$getControlChildResponseFromWrappers$type$1
                }.getType();
                TypeDispatcher typeDispatcher = TypeDispatcher.INSTANCE;
                h hVar = (h) wrapper.getData();
                j.g(type, "type");
                Response response = (Response) ((ControlChildResponseData) typeDispatcher.fromJson(hVar, type)).getResponseData();
                return response.repack(typeDispatcher.fromJsonByWrapperGson((h) response.getResult(), (Class) clazz));
            }
        }
        return null;
    }

    public static final boolean isChildCameraType(com.google.gson.j jsonObject) {
        j.h(jsonObject, "jsonObject");
        return c.i(CameraHubModel.resolveChildDeviceType(jsonObject));
    }

    public static final EnumDeviceType resolveChildDeviceType(com.google.gson.j jsonObject) {
        j.h(jsonObject, "jsonObject");
        try {
            if (jsonObject.v("device_type")) {
                EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(jsonObject.s("device_type").j());
                j.g(enumDeviceTypeFromType, "fromType(jsonObject.get(deviceTypeKey1).asString)");
                return enumDeviceTypeFromType;
            }
            if (!jsonObject.v("type")) {
                return EnumDeviceType.TAPO_CAMERA;
            }
            EnumDeviceType enumDeviceTypeFromType2 = EnumDeviceType.fromType(jsonObject.s("type").j());
            j.g(enumDeviceTypeFromType2, "fromType(jsonObject.get(deviceTypeKey2).asString)");
            return enumDeviceTypeFromType2;
        } catch (Exception unused) {
            return EnumDeviceType.TAPO_CAMERA;
        }
    }

    public static final <T> IoTSubResponse<T> resolveFirstResponseOrNull(Response<SubMultipleResponse> response, Class<T> resultClz) {
        IoTSubResponse ioTSubResponse;
        j.h(resultClz, "resultClz");
        if (response == null || (ioTSubResponse = (IoTSubResponse) CollectionsKt___CollectionsKt.N(response.getResult().getResponses())) == null) {
            return null;
        }
        if (j.c(resultClz, Boolean.class)) {
            return new IoTSubResponse<>(ioTSubResponse.getErrorCode(), ioTSubResponse.getMethod(), Boolean.valueOf(ioTSubResponse.isSuccess()));
        }
        TypeDispatcher typeDispatcher = TypeDispatcher.INSTANCE;
        return new IoTSubResponse<>(ioTSubResponse.getErrorCode(), ioTSubResponse.getMethod(), typeDispatcher.fromJson(typeDispatcher.toJson(ioTSubResponse.getResult()), resultClz));
    }

    public static final <T> Response<T> resolveIoTSubFirstMethodResponseOrNull(Wrappers wrappers, Class<T> resultClz) {
        IoTSubResponse ioTSubResponseResolveFirstResponseOrNull;
        j.h(resultClz, "resultClz");
        if (wrappers == null || (ioTSubResponseResolveFirstResponseOrNull = CameraHubModel.resolveFirstResponseOrNull(CameraHubModel.getControlChildResponseFromWrappers(wrappers, SubMultipleResponse.class), resultClz)) == null) {
            return null;
        }
        return new Response<>(ioTSubResponseResolveFirstResponseOrNull.getErrorCode(), ioTSubResponseResolveFirstResponseOrNull.getMethod(), ioTSubResponseResolveFirstResponseOrNull.getResult());
    }

    public static final <T> IoTSubResponse<T> resolveResponseOrNull(Response<SubMultipleResponse> response, String method, Class<T> resultClz) {
        T next;
        j.h(method, "method");
        j.h(resultClz, "resultClz");
        if (response == null) {
            return null;
        }
        Iterator<T> it = response.getResult().getResponses().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = (T) null;
                break;
            }
            next = it.next();
            if (j.c(((IoTSubResponse) next).getMethod(), method)) {
                break;
            }
        }
        IoTSubResponse ioTSubResponse = next;
        if (ioTSubResponse == null) {
            return null;
        }
        TypeDispatcher typeDispatcher = TypeDispatcher.INSTANCE;
        return new IoTSubResponse<>(ioTSubResponse.getErrorCode(), ioTSubResponse.getMethod(), typeDispatcher.fromJson(typeDispatcher.toJson(ioTSubResponse.getResult()), resultClz));
    }

    public static final ChildBasicInfo transformIntoChildBasicInfo(com.google.gson.j jVar) {
        j.h(jVar, "<this>");
        Object objA = b.a(jVar, ChildBasicInfo.class);
        j.g(objA, "fromJson(this, ChildBasicInfo::class.java)");
        return (ChildBasicInfo) objA;
    }
}
