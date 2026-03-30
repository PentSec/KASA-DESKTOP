package com.tplink.iot.view.smart.utils;

import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartReferAction;
import com.tplink.iot.cloud.bean.smart.common.SmartScheduleSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.enumerate.EnumIoTCategory;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartTemplateUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007J\u001c\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u001c\u0010\r\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007J\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/view/smart/utils/c;", "", "", "category", "", "c", "Lcom/tplink/iot/cloud/bean/thing/common/ThingInfo;", "thingInfo", "d", "Lcom/tplink/libbasenetwork/base/BaseALIoTDevice;", "device", "e", "f", "g", "Lcom/tplink/iot/cloud/bean/smart/common/SmartTrigger;", "originSmartTrigger", "b", "Lcom/tplink/iot/cloud/bean/smart/common/SmartAction;", "originSmartAction", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f57762a = new c();

    private c() {
    }

    public static final SmartAction a(SmartAction originSmartAction) {
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (originSmartAction == null) {
            return null;
        }
        SmartAction smartAction = new SmartAction();
        List<SmartReferAction> smarts = originSmartAction.getSmarts();
        if (smarts != null) {
            j.g(smarts, "smarts");
            arrayList = new ArrayList(smarts);
        } else {
            arrayList = null;
        }
        smartAction.setSmarts(arrayList);
        List<SmartThingAction> things = originSmartAction.getThings();
        if (things != null) {
            j.g(things, "things");
            arrayList2 = new ArrayList();
            for (Object obj : things) {
                if (b.DeviceActionCategoryList.contains(((SmartThingAction) obj).getCategory())) {
                    arrayList2.add(obj);
                }
            }
        }
        smartAction.setThings(arrayList2);
        return smartAction;
    }

    public static final SmartTrigger b(SmartTrigger originSmartTrigger) {
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (originSmartTrigger == null) {
            return null;
        }
        SmartTrigger smartTrigger = new SmartTrigger();
        smartTrigger.setManual(originSmartTrigger.isManual());
        smartTrigger.setCondition(originSmartTrigger.getCondition());
        List<SmartScheduleSetting> schedules = originSmartTrigger.getSchedules();
        if (schedules != null) {
            j.g(schedules, "schedules");
            arrayList = new ArrayList(schedules);
        } else {
            arrayList = null;
        }
        smartTrigger.setSchedules(arrayList);
        List<SmartThingTrigger> things = originSmartTrigger.getThings();
        if (things != null) {
            j.g(things, "things");
            arrayList2 = new ArrayList();
            for (Object obj : things) {
                if (b.DeviceTriggerCategoryList.contains(((SmartThingTrigger) obj).getCategory())) {
                    arrayList2.add(obj);
                }
            }
        }
        smartTrigger.setThings(arrayList2);
        return smartTrigger;
    }

    public static final boolean c(String category) {
        if (category == null) {
            return false;
        }
        return j.c(EnumIoTCategory.LIGHT.value(), category) || j.c(EnumIoTCategory.LIGHT_STRIP.value(), category);
    }

    public static final boolean d(ThingInfo thingInfo) {
        if (thingInfo == null) {
            return true;
        }
        boolean z11 = false;
        if ((yc0.c.j(thingInfo.getDeviceType()) || j.c(thingInfo.getDeviceType(), EnumDeviceType.KASA_CAMERA.getDeviceType())) && thingInfo.getRole() == 1) {
            z11 = true;
        }
        return !z11;
    }

    public static final boolean e(BaseALIoTDevice device) {
        if (device == null) {
            return true;
        }
        return !(device.isCamera() && device.isUserRoleTypeDevice());
    }

    public static final boolean f(String category, ThingInfo thingInfo) {
        return category != null && thingInfo != null && j.c(h.m(category), h.m(thingInfo.getCategory())) && d(thingInfo);
    }

    public static final boolean g(String category, BaseALIoTDevice device) {
        return category != null && device != null && j.c(h.m(category), h.m(device.getCategory())) && e(device);
    }
}
