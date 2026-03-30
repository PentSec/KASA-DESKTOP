package com.tplink.libtapocameranetwork.model;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.h0;
import kotlin.collections.s;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u001a\u0010\u0003\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00020\u0004\u0018\u00010\u0001\u001a\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t\u001a\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\t\u001a\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\t\u001a\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\b\u001a\u00020\t\u001a\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\b\u001a\u00020\t\u001a\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\b\u001a\u00020\t\u001a\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\b\u001a\u00020\t\u001a\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\t\u001a\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\b\u001a\u00020\t\u001a(\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00020\u00040\u0001\u001a\u0010\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0001*\u00020\t\u001a\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0001*\u00020\t\u001a\u0010\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0001*\u00020\t\u001a'\u0010!\u001a\u0004\u0018\u0001H\"\"\u0004\b\u0000\u0010\"*\u00020\t2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&¢\u0006\u0002\u0010'\u001a%\u0010!\u001a\u0004\u0018\u0001H\"\"\u0004\b\u0000\u0010\"*\u00020\t2\f\u0010(\u001a\b\u0012\u0004\u0012\u0002H\"0)¢\u0006\u0002\u0010*\u001a%\u0010+\u001a\u0004\u0018\u0001H\"\"\u0004\b\u0000\u0010\"*\u00020\t2\f\u0010,\u001a\b\u0012\u0004\u0012\u0002H\"0)¢\u0006\u0002\u0010*\u001a5\u0010-\u001a\u0004\u0018\u0001H\"\"\u0004\b\u0000\u0010\"*\u00020\t2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\f\u0010,\u001a\b\u0012\u0004\u0012\u0002H\"0)¢\u0006\u0002\u0010.\u001a%\u0010-\u001a\u0004\u0018\u0001H\"\"\u0004\b\u0000\u0010\"*\u00020\t2\f\u0010,\u001a\b\u0012\u0004\u0012\u0002H\"0)¢\u0006\u0002\u0010*\u001a\u001e\u0010/\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001010\u000100*\b\u0012\u0004\u0012\u00020\t00\u001a,\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\"00\"\u0004\b\u0000\u0010\"*\b\u0012\u0004\u0012\u00020\t002\f\u0010(\u001a\b\u0012\u0004\u0012\u0002H\"0)\u001aF\u00102\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00010\u000403\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u00104\u001a\u00020\u0005\u001a0\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00020\u00040\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u00106\u001a\u00020\u0005¨\u00067"}, d2 = {"extractMapList", "", ExifInterface.GPS_DIRECTION_TRUE, "origin", "", "", "getAESEncryptKeyFromWrapper", "Lcom/tplink/libtapocameranetwork/model/AESEncryptKey;", "wrappers", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "getDiagnoseStateFromWrapper", "Lcom/tplink/libtapocameranetwork/model/DiagnoseStatus;", "getMarkPositionConfirmInfoFromWrapper", "Lcom/tplink/libtapocameranetwork/model/MarkPositionConfirmInfo;", "getNetworkInfoFromWrapper", "Lcom/tplink/libtapocameranetwork/model/NetworkInfo;", "getP2PSharePasswordFromWrapper", "Lcom/tplink/libtapocameranetwork/model/P2PSharePwd;", "getResetSupportInfoFromWrapper", "Lcom/tplink/libtapocameranetwork/model/ResetSupportInfo;", "getSdCardFormatProgressFromWrapper", "Lcom/tplink/libtapocameranetwork/model/SdCardFormatProgress;", "getStartFirmUpdateInfoFromWrapper", "Lcom/tplink/libtapocameranetwork/model/StartUpdateFirmwareInfo;", "getVodUserIdFromWrapper", "Lcom/tplink/libtapocameranetwork/model/VodUserId;", "extractFromMapList", "toComponentList", "Lcom/tplink/libtapocameranetwork/model/ComponentBean;", "toOsdList", "Lcom/tplink/libtapocameranetwork/model/OsdElement;", "toWifiList", "Lcom/tplink/libtapocameranetwork/model/Wifi;", "typeCast", "R", "module", "Lcom/tplink/libtapocameranetwork/model/Module;", "section", "Lcom/tplink/libtapocameranetwork/model/Section;", "(Lcom/tplink/libtapocameranetwork/model/Wrappers;Lcom/tplink/libtapocameranetwork/model/Module;Lcom/tplink/libtapocameranetwork/model/Section;)Ljava/lang/Object;", "clz", "Ljava/lang/Class;", "(Lcom/tplink/libtapocameranetwork/model/Wrappers;Ljava/lang/Class;)Ljava/lang/Object;", "typeCastFromWrappers", "clazz", "typeCastJson", "(Lcom/tplink/libtapocameranetwork/model/Wrappers;Lcom/tplink/libtapocameranetwork/model/Module;Lcom/tplink/libtapocameranetwork/model/Section;Ljava/lang/Class;)Ljava/lang/Object;", "unwrap", "Lcom/tplink/libtapocameranetwork/model/Response;", "", "wrapper", "Lcom/tplink/libtapocameranetwork/model/Wrapper;", "key", "wrapperToMapList", "keyPrefix", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 5, mv = {1, 7, 1}, xi = 48, xs = "com/tplink/libtapocameranetwork/model/Model")
final /* synthetic */ class Model__ModelAdapterKt {
    public static final <T> List<T> extractFromMapList(List<? extends Map<String, ? extends T>> list) {
        j.h(list, "<this>");
        List<? extends Map<String, ? extends T>> list2 = list;
        ArrayList arrayList = new ArrayList(s.s(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(CollectionsKt___CollectionsKt.K(((Map) it.next()).values()));
        }
        return arrayList;
    }

    public static final <T> List<T> extractMapList(List<? extends Map<String, ? extends T>> list) {
        if (list != null) {
            return Model.extractFromMapList(list);
        }
        return null;
    }

    public static final AESEncryptKey getAESEncryptKeyFromWrapper(Wrappers wrappers) {
        j.h(wrappers, "wrappers");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (wrapper.getData() instanceof h) {
                return (AESEncryptKey) TypeDispatcher.INSTANCE.fromJson((h) wrapper.getData(), AESEncryptKey.class);
            }
        }
        return null;
    }

    public static final DiagnoseStatus getDiagnoseStateFromWrapper(Wrappers wrappers) {
        j.h(wrappers, "wrappers");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (wrapper.getData() instanceof h) {
                return (DiagnoseStatus) TypeDispatcher.INSTANCE.fromJson((h) wrapper.getData(), DiagnoseStatus.class);
            }
        }
        return null;
    }

    public static final MarkPositionConfirmInfo getMarkPositionConfirmInfoFromWrapper(Wrappers wrappers) {
        j.h(wrappers, "wrappers");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (wrapper.getData() instanceof h) {
                TypeDispatcher typeDispatcher = TypeDispatcher.INSTANCE;
                Object data = wrapper.getData();
                j.f(data, "null cannot be cast to non-null type com.google.gson.JsonElement");
                return (MarkPositionConfirmInfo) typeDispatcher.fromJson((h) data, MarkPositionConfirmInfo.class);
            }
        }
        return null;
    }

    public static final NetworkInfo getNetworkInfoFromWrapper(Wrappers wrappers) {
        j.h(wrappers, "wrappers");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (wrapper.getData() instanceof h) {
                TypeDispatcher typeDispatcher = TypeDispatcher.INSTANCE;
                Object data = wrapper.getData();
                j.f(data, "null cannot be cast to non-null type com.google.gson.JsonElement");
                return (NetworkInfo) typeDispatcher.fromJson((h) data, NetworkInfo.class);
            }
        }
        return null;
    }

    public static final P2PSharePwd getP2PSharePasswordFromWrapper(Wrappers wrappers) {
        j.h(wrappers, "wrappers");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (wrapper.getData() instanceof h) {
                return (P2PSharePwd) TypeDispatcher.INSTANCE.fromJson((h) wrapper.getData(), P2PSharePwd.class);
            }
        }
        return null;
    }

    public static final ResetSupportInfo getResetSupportInfoFromWrapper(Wrappers wrappers) {
        j.h(wrappers, "wrappers");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (wrapper.getData() instanceof h) {
                TypeDispatcher typeDispatcher = TypeDispatcher.INSTANCE;
                Object data = wrapper.getData();
                j.f(data, "null cannot be cast to non-null type com.google.gson.JsonElement");
                return (ResetSupportInfo) typeDispatcher.fromJson((h) data, ResetSupportInfo.class);
            }
        }
        return null;
    }

    public static final SdCardFormatProgress getSdCardFormatProgressFromWrapper(Wrappers wrappers) {
        j.h(wrappers, "wrappers");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (wrapper.getData() instanceof com.google.gson.j) {
                TypeDispatcher typeDispatcher = TypeDispatcher.INSTANCE;
                Object data = wrapper.getData();
                j.f(data, "null cannot be cast to non-null type com.google.gson.JsonElement");
                return (SdCardFormatProgress) typeDispatcher.fromJson((h) data, SdCardFormatProgress.class);
            }
        }
        return null;
    }

    public static final StartUpdateFirmwareInfo getStartFirmUpdateInfoFromWrapper(Wrappers wrappers) {
        j.h(wrappers, "wrappers");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (wrapper.getData() instanceof h) {
                TypeDispatcher typeDispatcher = TypeDispatcher.INSTANCE;
                Object data = wrapper.getData();
                j.f(data, "null cannot be cast to non-null type com.google.gson.JsonElement");
                return (StartUpdateFirmwareInfo) typeDispatcher.fromJson((h) data, StartUpdateFirmwareInfo.class);
            }
        }
        return new StartUpdateFirmwareInfo(null);
    }

    public static final VodUserId getVodUserIdFromWrapper(Wrappers wrappers) {
        j.h(wrappers, "wrappers");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (wrapper.getData() instanceof h) {
                TypeDispatcher typeDispatcher = TypeDispatcher.INSTANCE;
                Object data = wrapper.getData();
                j.f(data, "null cannot be cast to non-null type com.google.gson.JsonElement");
                return (VodUserId) typeDispatcher.fromJson((h) data, VodUserId.class);
            }
        }
        return null;
    }

    public static final List<ComponentBean> toComponentList(Wrappers wrappers) {
        j.h(wrappers, "<this>");
        ArrayList arrayList = new ArrayList();
        CameraComponent cameraComponent = (CameraComponent) Model.typeCast(wrappers, Module.APP_COMPONENT, Section.APP_COMPONENT_LIST);
        if (cameraComponent != null) {
            arrayList.addAll(cameraComponent.getComponentList());
        }
        return arrayList;
    }

    public static final List<OsdElement> toOsdList(Wrappers wrappers) {
        j.h(wrappers, "<this>");
        ArrayList arrayList = new ArrayList();
        List list = (List) Model.typeCast(wrappers, Module.OSD, Section.OSD_LABEL_INFO);
        if (list != null) {
            List list2 = list;
            ArrayList arrayList2 = new ArrayList(s.s(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add((OsdElement) CollectionsKt___CollectionsKt.K(((Map) it.next()).values()));
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    public static final List<Wifi> toWifiList(Wrappers wrappers) {
        j.h(wrappers, "<this>");
        ArrayList arrayList = new ArrayList();
        WifiList wifiList = (WifiList) Model.typeCast(wrappers, Module.ON_BOARDING, Section.SCAN);
        if (wifiList != null) {
            arrayList.addAll(wifiList.getWifiList());
        }
        return arrayList;
    }

    public static final <R> R typeCast(Wrappers wrappers, Class<R> clz) {
        j.h(wrappers, "<this>");
        j.h(clz, "clz");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (j.c(TypeDispatcher.INSTANCE.getRawType(wrapper.getModule(), wrapper.getSection()), clz)) {
                R r11 = (R) wrapper.getData();
                if (r11 == null) {
                    return null;
                }
                return r11;
            }
        }
        return null;
    }

    public static final <R> R typeCastFromWrappers(Wrappers wrappers, Class<R> clazz) {
        j.h(wrappers, "<this>");
        j.h(clazz, "clazz");
        Iterator<Wrapper<?>> it = wrappers.getWrapperList().iterator();
        if (it.hasNext()) {
            return (R) xc0.b.b(xc0.b.g(it.next().getData()), clazz);
        }
        return null;
    }

    public static final <R> R typeCastJson(Wrappers wrappers, Module module, Section section, Class<R> clazz) {
        j.h(wrappers, "<this>");
        j.h(module, "module");
        j.h(section, "section");
        j.h(clazz, "clazz");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (j.c(wrapper.getModule(), module.getValue()) && j.c(wrapper.getSection(), section.getValue()) && (wrapper.getData() instanceof h)) {
                return (R) TypeDispatcher.INSTANCE.fromJson((h) wrapper.getData(), (Class) clazz);
            }
        }
        return null;
    }

    public static final <R> Response<R> unwrap(Response<Wrappers> response, Class<R> clz) {
        j.h(response, "<this>");
        j.h(clz, "clz");
        return response.repack(Model.typeCast(response.getResult(), clz));
    }

    public static final <T> Wrapper<Map<String, List<T>>> wrapper(List<? extends T> list, Module module, Section section, String key) {
        j.h(list, "<this>");
        j.h(module, "module");
        j.h(section, "section");
        j.h(key, "key");
        return new Wrapper<>(module, section, h0.d(pf0.h.a(key, list)));
    }

    public static final <T> List<Map<String, T>> wrapperToMapList(List<? extends T> list, String keyPrefix) {
        j.h(list, "<this>");
        j.h(keyPrefix, "keyPrefix");
        List<? extends T> list2 = list;
        ArrayList arrayList = new ArrayList(s.s(list2, 10));
        for (T t11 : list2) {
            arrayList.add(h0.d(new Pair(keyPrefix + list.indexOf(t11) + '1', t11)));
        }
        return arrayList;
    }

    public static final Response<List<Object>> unwrap(Response<Wrappers> response) {
        j.h(response, "<this>");
        List<Wrapper<?>> wrapperList = response.getResult().getWrapperList();
        ArrayList arrayList = new ArrayList(s.s(wrapperList, 10));
        Iterator<T> it = wrapperList.iterator();
        while (it.hasNext()) {
            arrayList.add(((Wrapper) it.next()).getData());
        }
        return response.repack(arrayList);
    }

    public static final <R> R typeCast(Wrappers wrappers, Module module, Section section) {
        j.h(wrappers, "<this>");
        j.h(module, "module");
        j.h(section, "section");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (j.c(wrapper.getModule(), module.getValue()) && j.c(wrapper.getSection(), section.getValue())) {
                R r11 = (R) wrapper.getData();
                if (r11 == null) {
                    return null;
                }
                return r11;
            }
        }
        return null;
    }

    public static final <R> R typeCastJson(Wrappers wrappers, Class<R> clazz) {
        j.h(wrappers, "<this>");
        j.h(clazz, "clazz");
        for (Wrapper<?> wrapper : wrappers.getWrapperList()) {
            if (wrapper.getData() instanceof h) {
                return (R) TypeDispatcher.INSTANCE.fromJson((h) wrapper.getData(), (Class) clazz);
            }
        }
        return null;
    }
}
