package lb;

import com.tplinkra.devicecapability.actions.Action;
import com.tplinkra.devicecapability.traits.Trait;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.kasadevicecapability.KasaDeviceRegistry;
import com.tplinkra.kasadevicecapability.model.KasaDevice;
import com.tplinkra.kasadevicecapability.model.internal.DeviceMeta;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import lb.b;

/* JADX INFO: compiled from: AppKasaDeviceRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Llb/a;", "", "<init>", "()V", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f81769b;

    /* JADX INFO: renamed from: lb.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: AppKasaDeviceRegistry.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J$\u0010\t\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004H\u0002J$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011H\u0002J \u0010\u0016\u001a\u00020\u00152\b\u0010\u0013\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\"\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00170\u00042\u0006\u0010\u000e\u001a\u00020\rR\u0017\u0010\u0019\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Llb/a$a;", "", "Lpf0/j;", "f", "", "Lcom/tplinkra/devicecapability/traits/Trait;", "capabilities", "Lcom/tplinkra/kasadevicecapability/model/KasaDevice;", "devices", "i", "kasaDevice", "newCapabilities", "g", "", "capabilityId", "device", "h", "", "d", "model", "deviceType", "", "b", "Lcom/tplinkra/iot/context/DeviceContextImpl;", "c", "TAG", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final Set<KasaDevice> d() {
            Set<KasaDevice> kasaDevices = KasaDeviceRegistry.getKasaDevices();
            j.g(kasaDevices, "getKasaDevices()");
            return kasaDevices;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f() {
            Iterator it;
            ArrayList arrayList;
            String str;
            Iterator it2;
            ArrayList arrayList2;
            String str2;
            Iterator it3;
            ArrayList arrayList3;
            String str3;
            Iterator it4;
            ArrayList arrayList4;
            String str4;
            Iterator it5;
            ArrayList arrayList5;
            String str5;
            Iterator it6;
            ArrayList arrayList6;
            String str6;
            Iterator it7;
            ArrayList arrayList7;
            String str7;
            Iterator it8;
            ArrayList arrayList8;
            String str8;
            Iterator it9;
            ArrayList arrayList9;
            String str9;
            Iterator it10;
            ArrayList arrayList10;
            String str10;
            Iterator it11;
            ArrayList arrayList11;
            String str11;
            Iterator it12;
            ArrayList arrayList12;
            String str12;
            List<? extends Trait> list;
            Iterator it13;
            String str13;
            Iterator it14;
            ArrayList arrayList13;
            String str14;
            Iterator it15;
            ArrayList arrayList14;
            String str15;
            Iterator it16;
            ArrayList arrayList15;
            String str16;
            Iterator it17;
            ArrayList arrayList16;
            String str17;
            List<? extends Trait> list2;
            Iterator it18;
            String str18;
            Set<KasaDevice> setD = d();
            ArrayList arrayList17 = new ArrayList();
            for (Object obj : setD) {
                DeviceMeta meta = ((KasaDevice) obj).getMeta();
                if (j.c(meta != null ? meta.getModel() : null, DeviceRegistry.Light.KL430)) {
                    arrayList17.add(obj);
                }
            }
            b.Companion companion = b.INSTANCE;
            List<? extends Trait> listL = r.l(companion.i(), companion.j());
            Set<KasaDevice> setD2 = d();
            ArrayList arrayList18 = new ArrayList();
            for (Object obj2 : setD2) {
                DeviceMeta meta2 = ((KasaDevice) obj2).getMeta();
                if (j.c(meta2 != null ? meta2.getModel() : null, DeviceRegistry.Light.KL400L5)) {
                    arrayList18.add(obj2);
                }
            }
            b.Companion companion2 = b.INSTANCE;
            List<? extends Trait> listL2 = r.l(companion2.i(), companion2.j());
            Set<KasaDevice> setD3 = d();
            ArrayList arrayList19 = new ArrayList();
            for (Object obj3 : setD3) {
                DeviceMeta meta3 = ((KasaDevice) obj3).getMeta();
                if (j.c(meta3 != null ? meta3.getModel() : null, DeviceRegistry.Light.KL400L10)) {
                    arrayList19.add(obj3);
                }
            }
            b.Companion companion3 = b.INSTANCE;
            List<? extends Trait> listL3 = r.l(companion3.i(), companion3.j());
            Set<KasaDevice> setD4 = d();
            ArrayList arrayList20 = new ArrayList();
            for (Object obj4 : setD4) {
                DeviceMeta meta4 = ((KasaDevice) obj4).getMeta();
                if (j.c(meta4 != null ? meta4.getModel() : null, DeviceRegistry.Light.KL420L5)) {
                    arrayList20.add(obj4);
                }
            }
            b.Companion companion4 = b.INSTANCE;
            List<? extends Trait> listL4 = r.l(companion4.i(), companion4.j());
            Set<KasaDevice> setD5 = d();
            ArrayList arrayList21 = new ArrayList();
            for (Object obj5 : setD5) {
                DeviceMeta meta5 = ((KasaDevice) obj5).getMeta();
                if (j.c(meta5 != null ? meta5.getModel() : null, DeviceRegistry.IPCamera.KC110)) {
                    arrayList21.add(obj5);
                }
            }
            b.Companion companion5 = b.INSTANCE;
            List<? extends Trait> listL5 = r.l(companion5.d(), companion5.e(), companion5.f());
            Set<KasaDevice> setD6 = d();
            ArrayList arrayList22 = new ArrayList();
            for (Object obj6 : setD6) {
                DeviceMeta meta6 = ((KasaDevice) obj6).getMeta();
                if (j.c(meta6 != null ? meta6.getModel() : null, DeviceRegistry.IPCamera.KC200)) {
                    arrayList22.add(obj6);
                }
            }
            List<? extends Trait> listD = q.d(b.INSTANCE.h());
            Set<KasaDevice> setD7 = d();
            ArrayList arrayList23 = new ArrayList();
            Iterator it19 = setD7.iterator();
            while (it19.hasNext()) {
                Object next = it19.next();
                DeviceMeta meta7 = ((KasaDevice) next).getMeta();
                if (meta7 != null) {
                    String model = meta7.getModel();
                    list2 = listD;
                    it18 = it19;
                    str18 = model;
                } else {
                    list2 = listD;
                    it18 = it19;
                    str18 = null;
                }
                if (j.c(str18, "KC300")) {
                    arrayList23.add(next);
                }
                it19 = it18;
                listD = list2;
            }
            List<? extends Trait> list3 = listD;
            b.Companion companion6 = b.INSTANCE;
            List<? extends Trait> listL6 = r.l(companion6.h(), companion6.g());
            Set<KasaDevice> setD8 = d();
            ArrayList arrayList24 = new ArrayList();
            Iterator it20 = setD8.iterator();
            while (it20.hasNext()) {
                List<? extends Trait> list4 = listL6;
                Object next2 = it20.next();
                DeviceMeta meta8 = ((KasaDevice) next2).getMeta();
                if (meta8 != null) {
                    String model2 = meta8.getModel();
                    arrayList16 = arrayList23;
                    it17 = it20;
                    str17 = model2;
                } else {
                    it17 = it20;
                    arrayList16 = arrayList23;
                    str17 = null;
                }
                if (j.c(str17, DeviceRegistry.IPCamera.KC105)) {
                    arrayList24.add(next2);
                }
                listL6 = list4;
                it20 = it17;
                arrayList23 = arrayList16;
            }
            List<? extends Trait> list5 = listL6;
            ArrayList arrayList25 = arrayList23;
            List<? extends Trait> listD2 = q.d(b.INSTANCE.c());
            Set<KasaDevice> setD9 = d();
            ArrayList arrayList26 = new ArrayList();
            Iterator it21 = setD9.iterator();
            while (it21.hasNext()) {
                List<? extends Trait> list6 = listD2;
                Object next3 = it21.next();
                DeviceMeta meta9 = ((KasaDevice) next3).getMeta();
                if (meta9 != null) {
                    String model3 = meta9.getModel();
                    arrayList15 = arrayList24;
                    it16 = it21;
                    str16 = model3;
                } else {
                    it16 = it21;
                    arrayList15 = arrayList24;
                    str16 = null;
                }
                if (j.c(str16, DeviceRegistry.IPCamera.EC60)) {
                    arrayList26.add(next3);
                }
                listD2 = list6;
                it21 = it16;
                arrayList24 = arrayList15;
            }
            List<? extends Trait> list7 = listD2;
            ArrayList arrayList27 = arrayList24;
            List<? extends Trait> listD3 = q.d(b.INSTANCE.c());
            Set<KasaDevice> setD10 = d();
            ArrayList arrayList28 = new ArrayList();
            Iterator it22 = setD10.iterator();
            while (it22.hasNext()) {
                List<? extends Trait> list8 = listD3;
                Object next4 = it22.next();
                DeviceMeta meta10 = ((KasaDevice) next4).getMeta();
                if (meta10 != null) {
                    String model4 = meta10.getModel();
                    arrayList14 = arrayList26;
                    it15 = it22;
                    str15 = model4;
                } else {
                    it15 = it22;
                    arrayList14 = arrayList26;
                    str15 = null;
                }
                if (j.c(str15, DeviceRegistry.IPCamera.KC115)) {
                    arrayList28.add(next4);
                }
                listD3 = list8;
                it22 = it15;
                arrayList26 = arrayList14;
            }
            List<? extends Trait> list9 = listD3;
            ArrayList arrayList29 = arrayList26;
            b.Companion companion7 = b.INSTANCE;
            List<? extends Trait> listL7 = r.l(companion7.d(), companion7.e(), companion7.f(), companion7.c());
            Set<KasaDevice> setD11 = d();
            ArrayList arrayList30 = new ArrayList();
            Iterator it23 = setD11.iterator();
            while (it23.hasNext()) {
                List<? extends Trait> list10 = listL7;
                Object next5 = it23.next();
                DeviceMeta meta11 = ((KasaDevice) next5).getMeta();
                if (meta11 != null) {
                    String model5 = meta11.getModel();
                    arrayList13 = arrayList28;
                    it14 = it23;
                    str14 = model5;
                } else {
                    it14 = it23;
                    arrayList13 = arrayList28;
                    str14 = null;
                }
                if (j.c(str14, DeviceRegistry.IPCamera.KD110)) {
                    arrayList30.add(next5);
                }
                listL7 = list10;
                it23 = it14;
                arrayList28 = arrayList13;
            }
            List<? extends Trait> list11 = listL7;
            ArrayList arrayList31 = arrayList28;
            List<? extends Trait> listD4 = q.d(b.INSTANCE.c());
            Set<KasaDevice> setD12 = d();
            ArrayList arrayList32 = new ArrayList();
            Iterator it24 = setD12.iterator();
            while (it24.hasNext()) {
                ArrayList arrayList33 = arrayList30;
                Object next6 = it24.next();
                DeviceMeta meta12 = ((KasaDevice) next6).getMeta();
                if (meta12 != null) {
                    String model6 = meta12.getModel();
                    list = listD4;
                    it13 = it24;
                    str13 = model6;
                } else {
                    list = listD4;
                    it13 = it24;
                    str13 = null;
                }
                if (j.c(str13, DeviceRegistry.IPCamera.EC70)) {
                    arrayList32.add(next6);
                }
                arrayList30 = arrayList33;
                it24 = it13;
                listD4 = list;
            }
            ArrayList arrayList34 = arrayList30;
            List<? extends Trait> list12 = listD4;
            b.Companion companion8 = b.INSTANCE;
            List<? extends Trait> listL8 = r.l(companion8.d(), companion8.e(), companion8.f(), companion8.c());
            Set<KasaDevice> setD13 = d();
            ArrayList arrayList35 = new ArrayList();
            Iterator it25 = setD13.iterator();
            while (it25.hasNext()) {
                List<? extends Trait> list13 = listL8;
                Object next7 = it25.next();
                DeviceMeta meta13 = ((KasaDevice) next7).getMeta();
                if (meta13 != null) {
                    String model7 = meta13.getModel();
                    arrayList12 = arrayList32;
                    it12 = it25;
                    str12 = model7;
                } else {
                    it12 = it25;
                    arrayList12 = arrayList32;
                    str12 = null;
                }
                if (j.c(str12, DeviceRegistry.IPCamera.EC71)) {
                    arrayList35.add(next7);
                }
                listL8 = list13;
                it25 = it12;
                arrayList32 = arrayList12;
            }
            List<? extends Trait> list14 = listL8;
            ArrayList arrayList36 = arrayList32;
            b.Companion companion9 = b.INSTANCE;
            List<? extends Trait> listL9 = r.l(companion9.d(), companion9.e(), companion9.f(), companion9.c());
            Set<KasaDevice> setD14 = d();
            ArrayList arrayList37 = new ArrayList();
            Iterator it26 = setD14.iterator();
            while (it26.hasNext()) {
                List<? extends Trait> list15 = listL9;
                Object next8 = it26.next();
                DeviceMeta meta14 = ((KasaDevice) next8).getMeta();
                if (meta14 != null) {
                    String model8 = meta14.getModel();
                    arrayList11 = arrayList35;
                    it11 = it26;
                    str11 = model8;
                } else {
                    it11 = it26;
                    arrayList11 = arrayList35;
                    str11 = null;
                }
                if (j.c(str11, DeviceRegistry.IPCamera.KC125)) {
                    arrayList37.add(next8);
                }
                listL9 = list15;
                it26 = it11;
                arrayList35 = arrayList11;
            }
            List<? extends Trait> list16 = listL9;
            ArrayList arrayList38 = arrayList35;
            List<? extends Trait> listD5 = q.d(b.INSTANCE.c());
            Set<KasaDevice> setD15 = d();
            ArrayList arrayList39 = new ArrayList();
            Iterator it27 = setD15.iterator();
            while (it27.hasNext()) {
                List<? extends Trait> list17 = listD5;
                Object next9 = it27.next();
                DeviceMeta meta15 = ((KasaDevice) next9).getMeta();
                if (meta15 != null) {
                    String model9 = meta15.getModel();
                    arrayList10 = arrayList37;
                    it10 = it27;
                    str10 = model9;
                } else {
                    it10 = it27;
                    arrayList10 = arrayList37;
                    str10 = null;
                }
                if (j.c(str10, DeviceRegistry.IPCamera.KC310)) {
                    arrayList39.add(next9);
                }
                listD5 = list17;
                it27 = it10;
                arrayList37 = arrayList10;
            }
            List<? extends Trait> list18 = listD5;
            ArrayList arrayList40 = arrayList37;
            b.Companion companion10 = b.INSTANCE;
            List<? extends Trait> listL10 = r.l(companion10.h(), companion10.g());
            Set<KasaDevice> setD16 = d();
            ArrayList arrayList41 = new ArrayList();
            Iterator it28 = setD16.iterator();
            while (it28.hasNext()) {
                List<? extends Trait> list19 = listL10;
                Object next10 = it28.next();
                DeviceMeta meta16 = ((KasaDevice) next10).getMeta();
                if (meta16 != null) {
                    String model10 = meta16.getModel();
                    arrayList9 = arrayList39;
                    it9 = it28;
                    str9 = model10;
                } else {
                    it9 = it28;
                    arrayList9 = arrayList39;
                    str9 = null;
                }
                if (j.c(str9, DeviceRegistry.IPCamera.KC400)) {
                    arrayList41.add(next10);
                }
                listL10 = list19;
                it28 = it9;
                arrayList39 = arrayList9;
            }
            List<? extends Trait> list20 = listL10;
            ArrayList arrayList42 = arrayList39;
            List<? extends Trait> listD6 = q.d(b.INSTANCE.c());
            Set<KasaDevice> setD17 = d();
            ArrayList arrayList43 = new ArrayList();
            Iterator it29 = setD17.iterator();
            while (it29.hasNext()) {
                List<? extends Trait> list21 = listD6;
                Object next11 = it29.next();
                DeviceMeta meta17 = ((KasaDevice) next11).getMeta();
                if (meta17 != null) {
                    String model11 = meta17.getModel();
                    arrayList8 = arrayList41;
                    it8 = it29;
                    str8 = model11;
                } else {
                    it8 = it29;
                    arrayList8 = arrayList41;
                    str8 = null;
                }
                if (j.c(str8, DeviceRegistry.IPCamera.KC401)) {
                    arrayList43.add(next11);
                }
                listD6 = list21;
                it29 = it8;
                arrayList41 = arrayList8;
            }
            List<? extends Trait> list22 = listD6;
            ArrayList arrayList44 = arrayList41;
            List<? extends Trait> listD7 = q.d(b.INSTANCE.c());
            Set<KasaDevice> setD18 = d();
            ArrayList arrayList45 = new ArrayList();
            Iterator it30 = setD18.iterator();
            while (it30.hasNext()) {
                List<? extends Trait> list23 = listD7;
                Object next12 = it30.next();
                DeviceMeta meta18 = ((KasaDevice) next12).getMeta();
                if (meta18 != null) {
                    String model12 = meta18.getModel();
                    arrayList7 = arrayList43;
                    it7 = it30;
                    str7 = model12;
                } else {
                    it7 = it30;
                    arrayList7 = arrayList43;
                    str7 = null;
                }
                if (j.c(str7, DeviceRegistry.IPCamera.KC410S)) {
                    arrayList45.add(next12);
                }
                listD7 = list23;
                it30 = it7;
                arrayList43 = arrayList7;
            }
            List<? extends Trait> list24 = listD7;
            ArrayList arrayList46 = arrayList43;
            b.Companion companion11 = b.INSTANCE;
            List<? extends Trait> listL11 = r.l(companion11.d(), companion11.e(), companion11.f(), companion11.c());
            Set<KasaDevice> setD19 = d();
            ArrayList arrayList47 = new ArrayList();
            Iterator it31 = setD19.iterator();
            while (it31.hasNext()) {
                List<? extends Trait> list25 = listL11;
                Object next13 = it31.next();
                DeviceMeta meta19 = ((KasaDevice) next13).getMeta();
                if (meta19 != null) {
                    String model13 = meta19.getModel();
                    arrayList6 = arrayList45;
                    it6 = it31;
                    str6 = model13;
                } else {
                    it6 = it31;
                    arrayList6 = arrayList45;
                    str6 = null;
                }
                if (j.c(str6, DeviceRegistry.IPCamera.KC411S)) {
                    arrayList47.add(next13);
                }
                listL11 = list25;
                it31 = it6;
                arrayList45 = arrayList6;
            }
            List<? extends Trait> list26 = listL11;
            ArrayList arrayList48 = arrayList45;
            b.Companion companion12 = b.INSTANCE;
            List<? extends Trait> listL12 = r.l(companion12.d(), companion12.e(), companion12.f(), companion12.c());
            Set<KasaDevice> setD20 = d();
            ArrayList arrayList49 = new ArrayList();
            Iterator it32 = setD20.iterator();
            while (it32.hasNext()) {
                List<? extends Trait> list27 = listL12;
                Object next14 = it32.next();
                DeviceMeta meta20 = ((KasaDevice) next14).getMeta();
                if (meta20 != null) {
                    String model14 = meta20.getModel();
                    arrayList5 = arrayList47;
                    it5 = it32;
                    str5 = model14;
                } else {
                    it5 = it32;
                    arrayList5 = arrayList47;
                    str5 = null;
                }
                if (j.c(str5, DeviceRegistry.IPCamera.KC420WS)) {
                    arrayList49.add(next14);
                }
                listL12 = list27;
                it32 = it5;
                arrayList47 = arrayList5;
            }
            List<? extends Trait> list28 = listL12;
            ArrayList arrayList50 = arrayList47;
            b.Companion companion13 = b.INSTANCE;
            List<? extends Trait> listL13 = r.l(companion13.h(), companion13.c());
            Set<KasaDevice> setD21 = d();
            ArrayList arrayList51 = new ArrayList();
            Iterator it33 = setD21.iterator();
            while (it33.hasNext()) {
                List<? extends Trait> list29 = listL13;
                Object next15 = it33.next();
                DeviceMeta meta21 = ((KasaDevice) next15).getMeta();
                if (meta21 != null) {
                    String model15 = meta21.getModel();
                    arrayList4 = arrayList49;
                    it4 = it33;
                    str4 = model15;
                } else {
                    it4 = it33;
                    arrayList4 = arrayList49;
                    str4 = null;
                }
                if (j.c(str4, DeviceRegistry.Hub.KH300)) {
                    arrayList51.add(next15);
                }
                listL13 = list29;
                it33 = it4;
                arrayList49 = arrayList4;
            }
            List<? extends Trait> list30 = listL13;
            ArrayList arrayList52 = arrayList49;
            List<? extends Trait> listD8 = q.d(b.INSTANCE.b());
            Set<KasaDevice> setD22 = d();
            ArrayList arrayList53 = new ArrayList();
            Iterator it34 = setD22.iterator();
            while (it34.hasNext()) {
                List<? extends Trait> list31 = listD8;
                Object next16 = it34.next();
                DeviceMeta meta22 = ((KasaDevice) next16).getMeta();
                if (meta22 != null) {
                    String model16 = meta22.getModel();
                    arrayList3 = arrayList51;
                    it3 = it34;
                    str3 = model16;
                } else {
                    it3 = it34;
                    arrayList3 = arrayList51;
                    str3 = null;
                }
                if (j.c(str3, DeviceRegistry.SmartPlug.KS220M)) {
                    arrayList53.add(next16);
                }
                listD8 = list31;
                it34 = it3;
                arrayList51 = arrayList3;
            }
            List<? extends Trait> list32 = listD8;
            ArrayList arrayList54 = arrayList51;
            List<? extends Trait> listD9 = q.d(b.INSTANCE.k());
            Set<KasaDevice> setD23 = d();
            ArrayList arrayList55 = new ArrayList();
            Iterator it35 = setD23.iterator();
            while (it35.hasNext()) {
                List<? extends Trait> list33 = listD9;
                Object next17 = it35.next();
                DeviceMeta meta23 = ((KasaDevice) next17).getMeta();
                if (meta23 != null) {
                    String model17 = meta23.getModel();
                    arrayList2 = arrayList53;
                    it2 = it35;
                    str2 = model17;
                } else {
                    it2 = it35;
                    arrayList2 = arrayList53;
                    str2 = null;
                }
                if (j.c(str2, DeviceRegistry.SmartPlug.ES20M)) {
                    arrayList55.add(next17);
                }
                listD9 = list33;
                it35 = it2;
                arrayList53 = arrayList2;
            }
            List<? extends Trait> list34 = listD9;
            ArrayList arrayList56 = arrayList53;
            List<? extends Trait> listD10 = q.d(b.INSTANCE.k());
            Set<KasaDevice> setD24 = d();
            ArrayList arrayList57 = new ArrayList();
            Iterator it36 = setD24.iterator();
            while (it36.hasNext()) {
                List<? extends Trait> list35 = listD10;
                Object next18 = it36.next();
                DeviceMeta meta24 = ((KasaDevice) next18).getMeta();
                if (meta24 != null) {
                    String model18 = meta24.getModel();
                    arrayList = arrayList55;
                    it = it36;
                    str = model18;
                } else {
                    it = it36;
                    arrayList = arrayList55;
                    str = null;
                }
                if (j.c(str, DeviceRegistry.SmartPlug.KS200M)) {
                    arrayList57.add(next18);
                }
                listD10 = list35;
                it36 = it;
                arrayList55 = arrayList;
            }
            List<? extends Trait> listD11 = q.d(b.INSTANCE.k());
            i(listL, arrayList17);
            i(listL2, arrayList18);
            i(listL3, arrayList19);
            i(listL4, arrayList20);
            i(listL5, arrayList21);
            i(list3, arrayList22);
            i(list5, arrayList25);
            i(list7, arrayList27);
            i(list11, arrayList31);
            i(list12, arrayList34);
            i(list20, arrayList42);
            i(list32, arrayList54);
            i(list18, arrayList40);
            i(list9, arrayList29);
            i(list14, arrayList36);
            i(list16, arrayList38);
            i(list22, arrayList44);
            i(list24, arrayList46);
            i(list26, arrayList48);
            i(list28, arrayList50);
            i(list30, arrayList52);
            i(list34, arrayList56);
            i(listD10, arrayList55);
            i(listD11, arrayList57);
        }

        private final List<Trait> g(KasaDevice kasaDevice, List<? extends Trait> newCapabilities) {
            ArrayList arrayList = new ArrayList();
            List<Trait> traits = kasaDevice.getTraits();
            if (traits != null) {
                arrayList.addAll(traits);
            }
            arrayList.addAll(newCapabilities);
            return arrayList;
        }

        private final void h(String str, KasaDevice kasaDevice) {
            KasaDeviceRegistry.f(str, kasaDevice);
        }

        private final void i(List<? extends Trait> list, List<? extends KasaDevice> list2) {
            for (KasaDevice kasaDevice : list2) {
                kasaDevice.setTraits(g(kasaDevice, list));
                for (Trait trait : list) {
                    String id2 = trait.getId();
                    j.g(id2, "capability.id");
                    h(id2, kasaDevice);
                    List<Action> actions = trait.getActions();
                    if (actions != null) {
                        for (Action action : actions) {
                            if (action != null) {
                                j.g(action, "action");
                                Companion companion = a.INSTANCE;
                                String id3 = action.getId();
                                j.g(id3, "a.id");
                                companion.h(id3, kasaDevice);
                            }
                        }
                    }
                }
            }
        }

        public final boolean b(String model, String deviceType, String capabilityId) {
            j.h(deviceType, "deviceType");
            j.h(capabilityId, "capabilityId");
            try {
                Boolean boolA = KasaDeviceRegistry.a(model, deviceType, capabilityId);
                j.g(boolA, "checkIfDeviceSupportsCap…deviceType, capabilityId)");
                return boolA.booleanValue();
            } catch (Exception e11) {
                com.tplink.hellotp.util.r.b(e(), com.tplink.hellotp.util.r.d(e11));
                return false;
            }
        }

        public final List<DeviceContextImpl> c(List<? extends DeviceContextImpl> devices, String capabilityId) {
            j.h(devices, "devices");
            j.h(capabilityId, "capabilityId");
            List<DeviceContextImpl> listB = KasaDeviceRegistry.b(devices, capabilityId);
            j.g(listB, "filter(devices, capabilityId)");
            return listB;
        }

        public final String e() {
            return a.f81769b;
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        String simpleName = a.class.getSimpleName();
        j.g(simpleName, "AppKasaDeviceRegistry::class.java.simpleName");
        f81769b = simpleName;
        companion.f();
    }
}
