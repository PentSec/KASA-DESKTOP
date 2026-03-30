package com.tplink.libtapocameranetwork.model.camerahub;

import com.google.gson.j;
import com.tplink.libbasenetwork.bean.sub.common.IoTSubResponse;
import com.tplink.libbasenetwork.bean.sub.common.SubMultipleResponse;
import com.tplink.libtapocameranetwork.model.Response;
import com.tplink.libtapocameranetwork.model.Wrappers;
import com.tplink.libutility.enumerate.EnumDeviceType;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraHubModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"com/tplink/libtapocameranetwork/model/camerahub/CameraHubModel__CameraHubModelAdapterKt"}, k = 4, mv = {1, 7, 1}, xi = 48)
public final class CameraHubModel {
    public static final ChildDeviceComponentList getChildDeviceComponentListFromWrappers(Wrappers wrappers) {
        return CameraHubModel__CameraHubModelAdapterKt.getChildDeviceComponentListFromWrappers(wrappers);
    }

    public static final GenericChildDeviceList getChildDeviceListFromWrappers(Wrappers wrappers) {
        return CameraHubModel__CameraHubModelAdapterKt.getChildDeviceListFromWrappers(wrappers);
    }

    public static final <T> Response<T> getControlChildResponseFromWrappers(Wrappers wrappers, Class<T> cls) {
        return CameraHubModel__CameraHubModelAdapterKt.getControlChildResponseFromWrappers(wrappers, cls);
    }

    public static final boolean isChildCameraType(j jVar) {
        return CameraHubModel__CameraHubModelAdapterKt.isChildCameraType(jVar);
    }

    public static final EnumDeviceType resolveChildDeviceType(j jVar) {
        return CameraHubModel__CameraHubModelAdapterKt.resolveChildDeviceType(jVar);
    }

    public static final <T> IoTSubResponse<T> resolveFirstResponseOrNull(Response<SubMultipleResponse> response, Class<T> cls) {
        return CameraHubModel__CameraHubModelAdapterKt.resolveFirstResponseOrNull(response, cls);
    }

    public static final <T> Response<T> resolveIoTSubFirstMethodResponseOrNull(Wrappers wrappers, Class<T> cls) {
        return CameraHubModel__CameraHubModelAdapterKt.resolveIoTSubFirstMethodResponseOrNull(wrappers, cls);
    }

    public static final <T> IoTSubResponse<T> resolveResponseOrNull(Response<SubMultipleResponse> response, String str, Class<T> cls) {
        return CameraHubModel__CameraHubModelAdapterKt.resolveResponseOrNull(response, str, cls);
    }

    public static final ChildBasicInfo transformIntoChildBasicInfo(j jVar) {
        return CameraHubModel__CameraHubModelAdapterKt.transformIntoChildBasicInfo(jVar);
    }
}
