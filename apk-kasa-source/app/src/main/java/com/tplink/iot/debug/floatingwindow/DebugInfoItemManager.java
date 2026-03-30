package com.tplink.iot.debug.floatingwindow;

import android.content.Context;
import com.tplink.iot.debug.utils.RxJavaHook;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: DebugInfoItemManager.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0002\u0003 B\u000f\u0012\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002J\u0006\u0010\n\u001a\u00020\u0002J\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\f\u001a\u00020\u000bJ\u001e\u0010\u0011\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001c¨\u0006!"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/DebugInfoItemManager;", "", "Lpf0/j;", "a", "", "Lcom/tplink/iot/debug/floatingwindow/DebugInfoItemManager$ItemType;", "Lcom/tplink/iot/debug/floatingwindow/h;", "itemMap", "", "c", "d", "Lcom/tplink/iot/debug/floatingwindow/k;", "setting", "b", "", "activityName", "fragmentName", "e", "", "reason", "f", "Landroid/content/Context;", "Landroid/content/Context;", "mContext", "", "Ljava/util/Map;", "mDebugInfoItemMap", "", "Z", "mInit", "<init>", "(Landroid/content/Context;)V", "ItemType", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DebugInfoItemManager {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context mContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Map<ItemType, h> mDebugInfoItemMap;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean mInit;

    /* JADX INFO: compiled from: DebugInfoItemManager.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/DebugInfoItemManager$ItemType;", "", "value", "", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getValue", "CURRENT_PAGE", "DEVICE_OFFLINE_REASON", "ENTER_TAPO_DEBUG_PAGE", "REQUEST_ERROR_REASON", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ItemType {
        CURRENT_PAGE("DebugInfo.CurrentPageItem", "当前页面"),
        DEVICE_OFFLINE_REASON("DebugInfo.DeviceOfflineReasonItem", "设备离线原因"),
        ENTER_TAPO_DEBUG_PAGE("DebugInfo.EnterTapoDebugPageItem", "进入Tapo调试页面"),
        REQUEST_ERROR_REASON("DebugInfo.RequestErrorReasonItem", "请求失败原因");

        private final String title;
        private final String value;

        ItemType(String str, String str2) {
            this.value = str;
            this.title = str2;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.debug.floatingwindow.DebugInfoItemManager$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DebugInfoItemManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/tplink/iot/debug/floatingwindow/DebugInfoItemManager$a;", "", "", "Lcom/tplink/iot/debug/floatingwindow/DebugInfoItemManager$ItemType;", "a", "", "ITEM_CURRENT_PAGE", "Ljava/lang/String;", "ITEM_DEVICE_OFFLINE_REASON", "ITEM_ENTER_TAPO_DEBUG_PAGE", "ITEM_REQUEST_ERROR_REASON", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final List<ItemType> a() {
            return kotlin.collections.m.N(ItemType.values());
        }

        private Companion() {
        }
    }

    public DebugInfoItemManager(Context mContext) {
        kotlin.jvm.internal.j.h(mContext, "mContext");
        this.mContext = mContext;
        this.mDebugInfoItemMap = new LinkedHashMap();
    }

    private final void a() {
        if (this.mInit) {
            return;
        }
        d();
    }

    private final List<h> c(Map<ItemType, ? extends h> itemMap) {
        List<ItemType> listA = INSTANCE.a();
        ArrayList arrayList = new ArrayList();
        Iterator<ItemType> it = listA.iterator();
        while (it.hasNext()) {
            h hVar = itemMap.get(it.next());
            if (hVar != null) {
                arrayList.add(hVar);
            }
        }
        return arrayList;
    }

    public final List<h> b(k setting) {
        h hVar;
        kotlin.jvm.internal.j.h(setting, "setting");
        a();
        Map<ItemType, Boolean> mapC = setting.c();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ItemType itemType : INSTANCE.a()) {
            if (kotlin.jvm.internal.j.c(mapC.get(itemType), Boolean.TRUE) && (hVar = this.mDebugInfoItemMap.get(itemType)) != null) {
                linkedHashMap.put(itemType, hVar);
            }
        }
        return c(linkedHashMap);
    }

    public final void d() {
        if (this.mInit) {
            return;
        }
        this.mInit = true;
        RxJavaHook.b();
        this.mDebugInfoItemMap.clear();
        int i11 = 2;
        this.mDebugInfoItemMap.put(ItemType.CURRENT_PAGE, new a(this.mContext, null, i11, 0 == true ? 1 : 0));
        this.mDebugInfoItemMap.put(ItemType.DEVICE_OFFLINE_REASON, new l(this.mContext, 0 == true ? 1 : 0, i11, 0 == true ? 1 : 0));
        this.mDebugInfoItemMap.put(ItemType.ENTER_TAPO_DEBUG_PAGE, new n(this.mContext, 0 == true ? 1 : 0, i11, 0 == true ? 1 : 0));
        this.mDebugInfoItemMap.put(ItemType.REQUEST_ERROR_REASON, new p(this.mContext, 0 == true ? 1 : 0, i11, 0 == true ? 1 : 0));
    }

    public final void e(String str, String str2) {
        h hVar = this.mDebugInfoItemMap.get(ItemType.CURRENT_PAGE);
        if (hVar != null) {
            hVar.e(str, str2);
        }
    }

    public final void f(Throwable th2) {
        h hVar = this.mDebugInfoItemMap.get(ItemType.REQUEST_ERROR_REASON);
        if (hVar != null) {
            hVar.e(th2);
        }
    }
}
