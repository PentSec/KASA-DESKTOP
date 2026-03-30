package th;

import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ColorPaintingPaintToolsContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lth/a;", "Llo/b;", "<init>", "()V", "a", "b", "c", "d", "Lth/a$a;", "Lth/a$b;", "Lth/a$c;", "Lth/a$d;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class a implements lo.b {

    /* JADX INFO: renamed from: th.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ColorPaintingPaintToolsContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lth/a$a;", "Lth/a;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0739a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0739a f90103a = new C0739a();

        private C0739a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: th.a$b, reason: from toString */
    /* JADX INFO: compiled from: ColorPaintingPaintToolsContract.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0015"}, d2 = {"Lth/a$b;", "Lth/a;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Z", "()Z", "active", "Lcom/tplinkra/iot/devices/common/LightState;", "b", "Lcom/tplinkra/iot/devices/common/LightState;", "()Lcom/tplinkra/iot/devices/common/LightState;", "previousPaintValue", "<init>", "(ZLcom/tplinkra/iot/devices/common/LightState;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class OffColorSelected extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean active;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final LightState previousPaintValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OffColorSelected(boolean z11, LightState previousPaintValue) {
            super(null);
            j.h(previousPaintValue, "previousPaintValue");
            this.active = z11;
            this.previousPaintValue = previousPaintValue;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getActive() {
            return this.active;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final LightState getPreviousPaintValue() {
            return this.previousPaintValue;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OffColorSelected)) {
                return false;
            }
            OffColorSelected offColorSelected = (OffColorSelected) other;
            return this.active == offColorSelected.active && j.c(this.previousPaintValue, offColorSelected.previousPaintValue);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z11 = this.active;
            ?? r02 = z11;
            if (z11) {
                r02 = 1;
            }
            return (r02 * 31) + this.previousPaintValue.hashCode();
        }

        public String toString() {
            return "OffColorSelected(active=" + this.active + ", previousPaintValue=" + this.previousPaintValue + ')';
        }
    }

    /* JADX INFO: renamed from: th.a$c, reason: from toString */
    /* JADX INFO: compiled from: ColorPaintingPaintToolsContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011¨\u0006\u0015"}, d2 = {"Lth/a$c;", "Lth/a;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplinkra/iot/devices/common/LightState;", "a", "Lcom/tplinkra/iot/devices/common/LightState;", "b", "()Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "Z", "()Z", "lastFromUser", "<init>", "(Lcom/tplinkra/iot/devices/common/LightState;Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class RgbColorSelected extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final LightState lightState;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean lastFromUser;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RgbColorSelected(LightState lightState, boolean z11) {
            super(null);
            j.h(lightState, "lightState");
            this.lightState = lightState;
            this.lastFromUser = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getLastFromUser() {
            return this.lastFromUser;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final LightState getLightState() {
            return this.lightState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RgbColorSelected)) {
                return false;
            }
            RgbColorSelected rgbColorSelected = (RgbColorSelected) other;
            return j.c(this.lightState, rgbColorSelected.lightState) && this.lastFromUser == rgbColorSelected.lastFromUser;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public int hashCode() {
            int iHashCode = this.lightState.hashCode() * 31;
            boolean z11 = this.lastFromUser;
            ?? r12 = z11;
            if (z11) {
                r12 = 1;
            }
            return iHashCode + r12;
        }

        public String toString() {
            return "RgbColorSelected(lightState=" + this.lightState + ", lastFromUser=" + this.lastFromUser + ')';
        }
    }

    /* JADX INFO: compiled from: ColorPaintingPaintToolsContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lth/a$d;", "Lth/a;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f90108a = new d();

        private d() {
            super(null);
        }
    }

    public /* synthetic */ a(f fVar) {
        this();
    }

    private a() {
    }
}
