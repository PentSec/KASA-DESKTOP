package od;

import android.content.Context;
import android.content.res.Resources;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.deviceavailability.category.AddDeviceCategory;
import com.tplink.hellotp.features.device.deviceavailability.preconfigureddevices.PreconfiguredDevicesViewModel;
import com.tplink.hellotp.features.device.region.KasaUserFormFactors;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.collections.r;
import md.AddDeviceCategoryViewModel;

/* JADX INFO: compiled from: AddDeviceViewModelFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lod/j;", "", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f84076b = u7.j.view_works_with_kasa_item;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f84077c = u7.j.view_add_device_category_item;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f84078d = u7.j.view_add_device_category_installed_item;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f84079e = u7.j.view_add_kasa_device_item;

    /* JADX INFO: renamed from: od.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AddDeviceViewModelFactory.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b'\u0010(J$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J1\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J6\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\bR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u0017\u0010#\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 R\u0017\u0010%\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010 ¨\u0006)"}, d2 = {"Lod/j$a;", "", "", "isSR20Installed", "Lcom/tplink/hellotp/features/device/region/KasaUserFormFactors;", "kasaUserFormFactors", "Landroid/content/Context;", "context", "", "Lmd/h;", "c", "Lcom/tplink/hellotp/features/device/deviceavailability/category/AddDeviceCategory;", "addDeviceCategory", "Lod/i;", "a", "addDeviceViewModels", "Landroid/content/res/Resources;", "resources", "", "Lcom/tplink/hellotp/ui/adapter/SimpleSectionedRecyclerViewAdapter$c;", "b", "(Lcom/tplink/hellotp/features/device/deviceavailability/category/AddDeviceCategory;Ljava/util/List;Landroid/content/res/Resources;)[Lcom/tplink/hellotp/ui/adapter/SimpleSectionedRecyclerViewAdapter$c;", "Lcom/tplinkra/iot/devices/DeviceContext;", "tpDevices", "ffsDevices", "gssDevices", "Lcom/tplink/hellotp/features/device/deviceavailability/preconfigureddevices/g;", "d", "", "VIEW_TYPE_WORKS_WITH_KASA", "I", "h", "()I", "VIEW_TYPE_KASA_DEVICE_CATEGORY", "f", "VIEW_TYPE_KASA_DEVICE_CATEGORY_INSTALLED", "g", "VIEW_TYPE_ADD_DEVICE", "e", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {

        /* JADX INFO: renamed from: od.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AddDeviceViewModelFactory.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class C0635a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f84080a;

            static {
                int[] iArr = new int[AddDeviceCategory.values().length];
                try {
                    iArr[AddDeviceCategory.DOOR_BELL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AddDeviceCategory.IP_CAMERA.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AddDeviceCategory.SMART_PLUG.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AddDeviceCategory.SMART_BULB.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AddDeviceCategory.SMART_SWITCH.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AddDeviceCategory.RANGE_EXTENDER.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[AddDeviceCategory.SENSOR.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[AddDeviceCategory.SMART_HUB.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[AddDeviceCategory.SMART_THERMOSTAT.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[AddDeviceCategory.WORKS_WITH_KASA.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[AddDeviceCategory.WORKS_WITH_KASA_INTRODUCTION.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                f84080a = iArr;
            }
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final List<AddDeviceViewModel> a(AddDeviceCategory addDeviceCategory, KasaUserFormFactors kasaUserFormFactors, Context context) {
            kotlin.jvm.internal.j.h(addDeviceCategory, "addDeviceCategory");
            kotlin.jvm.internal.j.h(kasaUserFormFactors, "kasaUserFormFactors");
            kotlin.jvm.internal.j.h(context, "context");
            switch (C0635a.f84080a[addDeviceCategory.ordinal()]) {
                case 1:
                    return q.d(new AddDeviceViewModel(AddDeviceViewType.DEVICE_CAMERA_DOORBELL, Boolean.FALSE, 0, 0, 0, 28, null));
                case 2:
                    int i11 = 0;
                    int i12 = 0;
                    int i13 = 0;
                    int i14 = 0;
                    int i15 = 0;
                    int i16 = 0;
                    return r.l(new AddDeviceViewModel(AddDeviceViewType.DEVICE_SPOT_CAMERA, null, i11, i12, 0, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SPOT_PAN_TILT_CAMERA, null, i13, i14, 0, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_IP_CAMERA, null, i15, i11, i12, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_OUTDOOR_CAMERA, null, i16, i13, i14, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_OUTDOOR_CAMERA_KC420WS, null, 0, 0, i15, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_CAMERA_HUB, null, 0, 0, i16, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_CAMERA_HUB_LITE, null, 0, 0, 0, 30, null));
                case 3:
                    int i17 = 0;
                    int i18 = 0;
                    AddDeviceViewType addDeviceViewType = AddDeviceViewType.DEVICE_SMART_PLUG_MINI;
                    int i19 = 0;
                    int i21 = 0;
                    int i22 = 0;
                    int i23 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = 30;
                    kotlin.jvm.internal.f fVar = null;
                    Boolean bool = null;
                    int i27 = 0;
                    int i28 = 0;
                    int i29 = 30;
                    kotlin.jvm.internal.f fVar2 = null;
                    return r.l(new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_PLUG, null, i17, i18, 0, 30, null), new AddDeviceViewModel(addDeviceViewType, null, kasaUserFormFactors.getImageResourceId(addDeviceViewType.getPrimaryImageResId(), context), kasaUserFormFactors.getStringResourceId(addDeviceViewType.getPrimaryDisplayStringResId(), context), addDeviceViewType.getSecondaryDisplayStringResId(), 2, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_PLUG_EP25, null, i19, i17, i18, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_PLUG_KP125M, null, i21, 0, 0, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_PLUG_TWO_OUTLET, null, i22, 0, i19, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_INDOOR_POWER_OUTLET, null, i23, 0, i21, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_POWER_STRIP, null, i24, i25, i22, i26, fVar), new AddDeviceViewModel(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG, bool, i27, i28, i23, i29, fVar2), new AddDeviceViewModel(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET, 0 == true ? 1 : 0, i24, i25, i22, i26, fVar), new AddDeviceViewModel(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40A, bool, i27, i28, i23, i29, fVar2), new AddDeviceViewModel(AddDeviceViewType.DEVICE_OUTDOOR_SMART_PLUG_TWO_OUTLET_EP40M, null, 0, 0, 0, 30, 0 == true ? 1 : 0));
                case 4:
                    int i31 = 0;
                    int i32 = 0;
                    int i33 = 0;
                    int i34 = 0;
                    int i35 = 0;
                    int i36 = 0;
                    return r.l(new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_BULB, null, i31, i32, 0, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_BULB_LB100_SERIES, null, i33, i34, 0, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_BULB_200_SERIES, null, i35, i31, i32, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_BULB_FILAMENT_SERIES, null, i36, i33, i34, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_LIGHT_STRIP_400_SERIES, null, 0, 0, i35, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_LIGHT_STRIP_420_SERIES, null, 0, 0, i36, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_LIGHT_STRIP, null, 0, 0, 0, 30, null));
                case 5:
                    int i37 = 0;
                    int i38 = 0;
                    int i39 = 0;
                    int i41 = 0;
                    int i42 = 0;
                    int i43 = 0;
                    int i44 = 0;
                    int i45 = 0;
                    int i46 = 0;
                    int i47 = 0;
                    int i48 = 30;
                    kotlin.jvm.internal.f fVar3 = null;
                    Boolean bool2 = null;
                    int i49 = 0;
                    int i51 = 0;
                    int i52 = 30;
                    kotlin.jvm.internal.f fVar4 = null;
                    return r.l(new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_SWITCH_HS200, null, i37, i38, 0, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_SWITCH_210_SERIES, null, i39, i41, 0, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEViCE_SMART_SWITCH_KS200, null, i42, i37, i38, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_SWITCH_WITH_SENSOR, null, i43, i39, i41, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_SWITCH_KS205, null, i44, 0, i42, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_SWITCH_HS220, null, i45, 0, i43, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_DIMMER_KS230, null, i46, i47, i44, i48, fVar3), new AddDeviceViewModel(AddDeviceViewType.DEViCE_SMART_DIMMER_KS220, bool2, i49, i51, i45, i52, fVar4), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_DIMMER_KS220M, 0 == true ? 1 : 0, i46, i47, i44, i48, fVar3), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_SWITCH_KS225, bool2, i49, i51, i45, i52, fVar4), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_SWITCH_KS240, null, 0, 0, 0, 30, 0 == true ? 1 : 0));
                case 6:
                    return r.l(new AddDeviceViewModel(AddDeviceViewType.DEVICE_EXTENDER_SMART_PLUG, null, 0, 0, 0, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_RANGE_EXTENDER, null, 0, 0, 0, 30, null));
                case 7:
                    return r.l(new AddDeviceViewModel(AddDeviceViewType.DEVICE_MOTION_SENSOR_100_ENABLED, null, 0, 0, 0, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_CONTACT_SENSOR_100_ENABLED, null, 0, 0, 0, 30, null));
                case 8:
                    return q.d(new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_HUB_KH100, null, 0, 0, 0, 30, null));
                case 9:
                    return r.l(new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_THERMOSTAT_KE100, null, 0, 0, 0, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_SMART_THERMOSTAT_KE110, null, 0, 0, 0, 30, null));
                case 10:
                    int i53 = 0;
                    int i54 = 0;
                    int i55 = 0;
                    return r.l(new AddDeviceViewModel(AddDeviceViewType.AMAZON_ALEXA, null, 0, i53, i54, 30, null), new AddDeviceViewModel(AddDeviceViewType.GOOGLE_ASSISTANT, null, i55, 0, 0, 30, null), new AddDeviceViewModel(AddDeviceViewType.DEVICE_IFTTT, null, i53, i54, 0, 30, null), new AddDeviceViewModel(AddDeviceViewType.SAMSUNG_SMARTTHINGS, null, 0, 0, i55, 30, null));
                case 11:
                    int i56 = 0;
                    int i57 = 0;
                    return r.l(new AddDeviceViewModel(AddDeviceViewType.AMAZON_ALEXA, null, 0, i56, i57, 30, null), new AddDeviceViewModel(AddDeviceViewType.GOOGLE_ASSISTANT, null, 0, 0, 0, 30, null), new AddDeviceViewModel(AddDeviceViewType.SAMSUNG_SMARTTHINGS, null, i56, i57, 0, 30, null));
                default:
                    return r.i();
            }
        }

        public final SimpleSectionedRecyclerViewAdapter.c[] b(AddDeviceCategory addDeviceCategory, List<AddDeviceViewModel> addDeviceViewModels, Resources resources) {
            kotlin.jvm.internal.j.h(addDeviceCategory, "addDeviceCategory");
            kotlin.jvm.internal.j.h(addDeviceViewModels, "addDeviceViewModels");
            kotlin.jvm.internal.j.h(resources, "resources");
            int i11 = C0635a.f84080a[addDeviceCategory.ordinal()];
            if (i11 != 3 && i11 != 5) {
                return new SimpleSectionedRecyclerViewAdapter.c[0];
            }
            com.tplink.hellotp.features.device.deviceavailability.b bVar = new com.tplink.hellotp.features.device.deviceavailability.b(resources);
            bVar.e(addDeviceViewModels);
            List<SimpleSectionedRecyclerViewAdapter.c> listB = bVar.b();
            kotlin.jvm.internal.j.g(listB, "addDeviceSections.buildSections()");
            return (SimpleSectionedRecyclerViewAdapter.c[]) listB.toArray(new SimpleSectionedRecyclerViewAdapter.c[0]);
        }

        public final List<AddDeviceCategoryViewModel> c(boolean isSR20Installed, KasaUserFormFactors kasaUserFormFactors, Context context) {
            kotlin.jvm.internal.j.h(kasaUserFormFactors, "kasaUserFormFactors");
            kotlin.jvm.internal.j.h(context, "context");
            AddDeviceCategory addDeviceCategory = AddDeviceCategory.SMART_PLUG;
            Boolean bool = null;
            Boolean bool2 = null;
            Boolean bool3 = null;
            int i11 = 0;
            int i12 = 14;
            kotlin.jvm.internal.f fVar = null;
            return r.l(new AddDeviceCategoryViewModel(AddDeviceCategory.DOOR_BELL, null, null, 0, 14, null), new AddDeviceCategoryViewModel(AddDeviceCategory.IP_CAMERA, null, null, 0, 14, null), new AddDeviceCategoryViewModel(addDeviceCategory, bool, null, kasaUserFormFactors.getImageResourceId(addDeviceCategory.getPrimaryImageResId(), context), 6, null), new AddDeviceCategoryViewModel(AddDeviceCategory.SMART_BULB, bool2, bool, 0, 14, null), new AddDeviceCategoryViewModel(AddDeviceCategory.SMART_SWITCH, bool3, bool2, i11, i12, fVar), new AddDeviceCategoryViewModel(AddDeviceCategory.SMART_HUB, bool3, bool2, i11, i12, fVar), new AddDeviceCategoryViewModel(AddDeviceCategory.SMART_THERMOSTAT, bool3, bool2, i11, i12, fVar), new AddDeviceCategoryViewModel(AddDeviceCategory.SMART_ROUTER, bool3, Boolean.valueOf(isSR20Installed), i11, 10, fVar), new AddDeviceCategoryViewModel(AddDeviceCategory.RANGE_EXTENDER, bool3, null, i11, 14, fVar));
        }

        public final List<PreconfiguredDevicesViewModel> d(List<? extends DeviceContext> tpDevices, List<? extends DeviceContext> ffsDevices, List<? extends DeviceContext> gssDevices) {
            kotlin.jvm.internal.j.h(tpDevices, "tpDevices");
            kotlin.jvm.internal.j.h(ffsDevices, "ffsDevices");
            kotlin.jvm.internal.j.h(gssDevices, "gssDevices");
            ArrayList arrayList = new ArrayList();
            if (!ffsDevices.isEmpty()) {
                Iterator<? extends DeviceContext> it = ffsDevices.iterator();
                while (it.hasNext()) {
                    arrayList.add(new PreconfiguredDevicesViewModel(it.next(), 1, 0, 4, null));
                }
            }
            if (!gssDevices.isEmpty()) {
                Iterator<? extends DeviceContext> it2 = gssDevices.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new PreconfiguredDevicesViewModel(it2.next(), 2, 0, 4, null));
                }
            }
            Iterator<? extends DeviceContext> it3 = tpDevices.iterator();
            while (it3.hasNext()) {
                arrayList.add(new PreconfiguredDevicesViewModel(it3.next(), 0, 0, 4, null));
            }
            return arrayList;
        }

        public final int e() {
            return j.f84079e;
        }

        public final int f() {
            return j.f84077c;
        }

        public final int g() {
            return j.f84078d;
        }

        public final int h() {
            return j.f84076b;
        }

        private Companion() {
        }
    }
}
