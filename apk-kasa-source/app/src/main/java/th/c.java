package th;

import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: ColorPaintingPaintToolsContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lth/c;", "", "<init>", "()V", "a", "b", "c", "Lth/c$a;", "Lth/c$b;", "Lth/c$c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class c {

    /* JADX INFO: renamed from: th.c$a, reason: from toString */
    /* JADX INFO: compiled from: ColorPaintingPaintToolsContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lth/c$a;", "Lth/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Z", "()Z", "active", "<init>", "(Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class OffPaintToolSelectedState extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean active;

        public OffPaintToolSelectedState(boolean z11) {
            super(null);
            this.active = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getActive() {
            return this.active;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OffPaintToolSelectedState) && this.active == ((OffPaintToolSelectedState) other).active;
        }

        public int hashCode() {
            boolean z11 = this.active;
            if (z11) {
                return 1;
            }
            return z11 ? 1 : 0;
        }

        public String toString() {
            return "OffPaintToolSelectedState(active=" + this.active + ')';
        }
    }

    /* JADX INFO: renamed from: th.c$b, reason: from toString */
    /* JADX INFO: compiled from: ColorPaintingPaintToolsContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lth/c$b;", "Lth/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Z", "()Z", "active", "<init>", "(Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class RgbPaintToolActiveState extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean active;

        public RgbPaintToolActiveState(boolean z11) {
            super(null);
            this.active = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getActive() {
            return this.active;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RgbPaintToolActiveState) && this.active == ((RgbPaintToolActiveState) other).active;
        }

        public int hashCode() {
            boolean z11 = this.active;
            if (z11) {
                return 1;
            }
            return z11 ? 1 : 0;
        }

        public String toString() {
            return "RgbPaintToolActiveState(active=" + this.active + ')';
        }
    }

    /* JADX INFO: renamed from: th.c$c, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: ColorPaintingPaintToolsContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u0011"}, d2 = {"Lth/c$c;", "Lth/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplinkra/iot/devices/common/LightState;", "a", "Lcom/tplinkra/iot/devices/common/LightState;", "()Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "<init>", "(Lcom/tplinkra/iot/devices/common/LightState;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class RgbPaintToolSelectedState extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final LightState lightState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RgbPaintToolSelectedState(LightState lightState) {
            super(null);
            j.h(lightState, "lightState");
            this.lightState = lightState;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final LightState getLightState() {
            return this.lightState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RgbPaintToolSelectedState) && j.c(this.lightState, ((RgbPaintToolSelectedState) other).lightState);
        }

        public int hashCode() {
            return this.lightState.hashCode();
        }

        public String toString() {
            return "RgbPaintToolSelectedState(lightState=" + this.lightState + ')';
        }
    }

    public /* synthetic */ c(f fVar) {
        this();
    }

    private c() {
    }
}
