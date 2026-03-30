package com.tplink.hellotp.features.lightingeffects.createedit.base;

import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import java.util.List;
import kotlin.Metadata;
import xc.ColorCursor;

/* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c;", "Llo/b;", "<init>", "()V", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$a;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$b;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$c;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$d;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$e;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$f;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$g;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$h;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$i;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$j;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$k;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$l;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class c implements lo.b {

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.c$a, reason: from toString */
    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u0014\u001a\u00020\b\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\f\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$a;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "", "", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "colorHSV", "Z", "c", "()Z", "lastFromUser", "Lxc/a;", "Lxc/a;", "()Lxc/a;", "colorCursor", "<init>", "(Ljava/util/List;ZLxc/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class ColorCursorValueChange extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<Float> colorHSV;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean lastFromUser;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final ColorCursor colorCursor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ColorCursorValueChange(List<Float> colorHSV, boolean z11, ColorCursor colorCursor) {
            super(null);
            kotlin.jvm.internal.j.h(colorHSV, "colorHSV");
            kotlin.jvm.internal.j.h(colorCursor, "colorCursor");
            this.colorHSV = colorHSV;
            this.lastFromUser = z11;
            this.colorCursor = colorCursor;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorCursor getColorCursor() {
            return this.colorCursor;
        }

        public final List<Float> b() {
            return this.colorHSV;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getLastFromUser() {
            return this.lastFromUser;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ColorCursorValueChange)) {
                return false;
            }
            ColorCursorValueChange colorCursorValueChange = (ColorCursorValueChange) other;
            return kotlin.jvm.internal.j.c(this.colorHSV, colorCursorValueChange.colorHSV) && this.lastFromUser == colorCursorValueChange.lastFromUser && kotlin.jvm.internal.j.c(this.colorCursor, colorCursorValueChange.colorCursor);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5 */
        public int hashCode() {
            int iHashCode = this.colorHSV.hashCode() * 31;
            boolean z11 = this.lastFromUser;
            ?? r12 = z11;
            if (z11) {
                r12 = 1;
            }
            return ((iHashCode + r12) * 31) + this.colorCursor.hashCode();
        }

        public String toString() {
            return "ColorCursorValueChange(colorHSV=" + this.colorHSV + ", lastFromUser=" + this.lastFromUser + ", colorCursor=" + this.colorCursor + ')';
        }
    }

    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$b;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f18001a = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$c;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class C0302c extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0302c f18002a = new C0302c();

        private C0302c() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$d;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f18003a = new d();

        private d() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.c$e, reason: from toString */
    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$e;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "currentName", "<init>", "(Ljava/lang/String;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class EffectNameRowSelected extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final String currentName;

        public EffectNameRowSelected(String str) {
            super(null);
            this.currentName = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCurrentName() {
            return this.currentName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EffectNameRowSelected) && kotlin.jvm.internal.j.c(this.currentName, ((EffectNameRowSelected) other).currentName);
        }

        public int hashCode() {
            String str = this.currentName;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return "EffectNameRowSelected(currentName=" + this.currentName + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.c$f, reason: from toString */
    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$f;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "Z", "()Z", "shouldConfirm", "<init>", "(Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class ExitScreen extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean shouldConfirm;

        public ExitScreen() {
            this(false, 1, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getShouldConfirm() {
            return this.shouldConfirm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExitScreen) && this.shouldConfirm == ((ExitScreen) other).shouldConfirm;
        }

        public int hashCode() {
            boolean z11 = this.shouldConfirm;
            if (z11) {
                return 1;
            }
            return z11 ? 1 : 0;
        }

        public String toString() {
            return "ExitScreen(shouldConfirm=" + this.shouldConfirm + ')';
        }

        public ExitScreen(boolean z11) {
            super(null);
            this.shouldConfirm = z11;
        }

        public /* synthetic */ ExitScreen(boolean z11, int i11, kotlin.jvm.internal.f fVar) {
            this((i11 & 1) != 0 ? false : z11);
        }
    }

    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$g;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class g extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f18006a = new g();

        private g() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.c$h, reason: from toString */
    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$h;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "a", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "b", "()Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "viewModelData", "Z", "()Z", "previewEffect", "<init>", "(Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class Loaded extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final CustomEffectViewModelData viewModelData;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final boolean previewEffect;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loaded(CustomEffectViewModelData viewModelData, boolean z11) {
            super(null);
            kotlin.jvm.internal.j.h(viewModelData, "viewModelData");
            this.viewModelData = viewModelData;
            this.previewEffect = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getPreviewEffect() {
            return this.previewEffect;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final CustomEffectViewModelData getViewModelData() {
            return this.viewModelData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loaded)) {
                return false;
            }
            Loaded loaded = (Loaded) other;
            return kotlin.jvm.internal.j.c(this.viewModelData, loaded.viewModelData) && this.previewEffect == loaded.previewEffect;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public int hashCode() {
            int iHashCode = this.viewModelData.hashCode() * 31;
            boolean z11 = this.previewEffect;
            ?? r12 = z11;
            if (z11) {
                r12 = 1;
            }
            return iHashCode + r12;
        }

        public String toString() {
            return "Loaded(viewModelData=" + this.viewModelData + ", previewEffect=" + this.previewEffect + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.c$i, reason: from toString */
    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$i;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "I", "()I", "numColors", "<init>", "(I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class RandomColorClicked extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final int numColors;

        public RandomColorClicked(int i11) {
            super(null);
            this.numColors = i11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getNumColors() {
            return this.numColors;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RandomColorClicked) && this.numColors == ((RandomColorClicked) other).numColors;
        }

        public int hashCode() {
            return Integer.hashCode(this.numColors);
        }

        public String toString() {
            return "RandomColorClicked(numColors=" + this.numColors + ')';
        }
    }

    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$j;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class j extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f18010a = new j();

        private j() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.c$k, reason: from toString */
    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$k;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "a", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "getEffect", "()Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "effect", "<init>", "(Lcom/tplinkra/lightingeffects/model/CustomizedEffect;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class SaveSuccessful extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final CustomizedEffect effect;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SaveSuccessful(CustomizedEffect effect) {
            super(null);
            kotlin.jvm.internal.j.h(effect, "effect");
            this.effect = effect;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SaveSuccessful) && kotlin.jvm.internal.j.c(this.effect, ((SaveSuccessful) other).effect);
        }

        public int hashCode() {
            return this.effect.hashCode();
        }

        public String toString() {
            return "SaveSuccessful(effect=" + this.effect + ')';
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.base.c$l, reason: from toString */
    /* JADX INFO: compiled from: CreateEditCustomEffectCommonContract.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c$l;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/c;", "", "toString", "", "hashCode", "", "other", "", "equals", "a", "I", "()I", "speed", "<init>", "(I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class SpeedSeekbarOnFinalValue extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final int speed;

        public SpeedSeekbarOnFinalValue(int i11) {
            super(null);
            this.speed = i11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getSpeed() {
            return this.speed;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SpeedSeekbarOnFinalValue) && this.speed == ((SpeedSeekbarOnFinalValue) other).speed;
        }

        public int hashCode() {
            return Integer.hashCode(this.speed);
        }

        public String toString() {
            return "SpeedSeekbarOnFinalValue(speed=" + this.speed + ')';
        }
    }

    public /* synthetic */ c(kotlin.jvm.internal.f fVar) {
        this();
    }

    private c() {
    }
}
