package com.tplink.iot.widget.bottomsheet;

import android.os.Bundle;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: BottomSheetOptions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b#\u0010$J\u0010\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002J\u0010\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0002J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002J\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0002J\u0006\u0010\u0011\u001a\u00020\u0010J\u0010\u0010\u0013\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010J\b\u0010\u0015\u001a\u00020\u0014H\u0016R$\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R$\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R$\u0010\t\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u001f\u0010\u0019R$\u0010\f\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b \u0010\u0019R$\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0017\u001a\u0004\b!\u0010\u0019R$\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\"\u0010\u0019¨\u0006'"}, d2 = {"Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "Ljava/io/Serializable;", "", "noDim", "make", "topRoundCorner", "fullscreen", "", "pixels", "topSpacedPixels", "able", "cancelable", "hideable", "skip", "skipCollapsed", "draggable", "Landroid/os/Bundle;", "toBundle", "bundle", "mergeBundle", "", "toString", "<set-?>", "Z", "getNoDim", "()Z", "getTopRoundCorner", "getFullscreen", "I", "getTopSpacedPixels", "()I", "getCancelable", "getHideable", "getSkipCollapsed", "getDraggable", "<init>", "()V", "Companion", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class BottomSheetOptions implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String OPTION_KEY_CANCELABLE = "Cancelable";
    private static final String OPTION_KEY_DRAGGABLE = "Draggable";
    private static final String OPTION_KEY_FULLSCREEN = "Fullscreen";
    private static final String OPTION_KEY_HIDEABLE = "Hideable";
    private static final String OPTION_KEY_NO_DIM = "NoDim";
    private static final String OPTION_KEY_SKIP_COLLAPSED = "SkipCollapsed";
    private static final String OPTION_KEY_TOP_ROUND_CORNER = "TopRoundCorner";
    private static final String OPTION_KEY_TOP_SPACED_PIXELS = "TopSpacedPixels";
    private boolean fullscreen;
    private boolean noDim;
    private boolean skipCollapsed;
    private int topSpacedPixels;
    private boolean topRoundCorner = true;
    private boolean cancelable = true;
    private boolean hideable = true;
    private boolean draggable = true;

    /* JADX INFO: renamed from: com.tplink.iot.widget.bottomsheet.BottomSheetOptions$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BottomSheetOptions.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\bR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions$a;", "", "Landroid/os/Bundle;", "bundle", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "a", "", "OPTION_KEY_CANCELABLE", "Ljava/lang/String;", "OPTION_KEY_DRAGGABLE", "OPTION_KEY_FULLSCREEN", "OPTION_KEY_HIDEABLE", "OPTION_KEY_NO_DIM", "OPTION_KEY_SKIP_COLLAPSED", "OPTION_KEY_TOP_ROUND_CORNER", "OPTION_KEY_TOP_SPACED_PIXELS", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final BottomSheetOptions a(Bundle bundle) {
            BottomSheetOptions bottomSheetOptions = new BottomSheetOptions();
            if (bundle == null) {
                return bottomSheetOptions;
            }
            bottomSheetOptions.noDim = bundle.getBoolean(BottomSheetOptions.OPTION_KEY_NO_DIM, bottomSheetOptions.getNoDim());
            bottomSheetOptions.topRoundCorner = bundle.getBoolean(BottomSheetOptions.OPTION_KEY_TOP_ROUND_CORNER, bottomSheetOptions.getTopRoundCorner());
            bottomSheetOptions.fullscreen = bundle.getBoolean(BottomSheetOptions.OPTION_KEY_FULLSCREEN, bottomSheetOptions.getFullscreen());
            bottomSheetOptions.topSpacedPixels = bundle.getInt(BottomSheetOptions.OPTION_KEY_TOP_SPACED_PIXELS, bottomSheetOptions.getTopSpacedPixels());
            bottomSheetOptions.cancelable = bundle.getBoolean(BottomSheetOptions.OPTION_KEY_CANCELABLE, bottomSheetOptions.getCancelable());
            bottomSheetOptions.hideable = bundle.getBoolean(BottomSheetOptions.OPTION_KEY_HIDEABLE, bottomSheetOptions.getHideable());
            bottomSheetOptions.skipCollapsed = bundle.getBoolean(BottomSheetOptions.OPTION_KEY_SKIP_COLLAPSED, bottomSheetOptions.getSkipCollapsed());
            bottomSheetOptions.draggable = bundle.getBoolean(BottomSheetOptions.OPTION_KEY_DRAGGABLE, bottomSheetOptions.getDraggable());
            return bottomSheetOptions;
        }

        private Companion() {
        }
    }

    public static /* synthetic */ BottomSheetOptions fullscreen$default(BottomSheetOptions bottomSheetOptions, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return bottomSheetOptions.fullscreen(z11);
    }

    public static /* synthetic */ BottomSheetOptions noDim$default(BottomSheetOptions bottomSheetOptions, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return bottomSheetOptions.noDim(z11);
    }

    public static /* synthetic */ BottomSheetOptions topRoundCorner$default(BottomSheetOptions bottomSheetOptions, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return bottomSheetOptions.topRoundCorner(z11);
    }

    public final BottomSheetOptions cancelable(boolean able) {
        this.cancelable = able;
        return this;
    }

    public final BottomSheetOptions draggable(boolean able) {
        this.draggable = able;
        return this;
    }

    public final BottomSheetOptions fullscreen(boolean make) {
        this.fullscreen = make;
        return this;
    }

    public final boolean getCancelable() {
        return this.cancelable;
    }

    public final boolean getDraggable() {
        return this.draggable;
    }

    public final boolean getFullscreen() {
        return this.fullscreen;
    }

    public final boolean getHideable() {
        return this.hideable;
    }

    public final boolean getNoDim() {
        return this.noDim;
    }

    public final boolean getSkipCollapsed() {
        return this.skipCollapsed;
    }

    public final boolean getTopRoundCorner() {
        return this.topRoundCorner;
    }

    public final int getTopSpacedPixels() {
        return this.topSpacedPixels;
    }

    public final BottomSheetOptions hideable(boolean able) {
        this.hideable = able;
        return this;
    }

    public final Bundle mergeBundle(Bundle bundle) {
        Bundle bundle2 = toBundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        return bundle2;
    }

    public final BottomSheetOptions noDim(boolean noDim) {
        this.noDim = noDim;
        return this;
    }

    public final BottomSheetOptions skipCollapsed(boolean skip) {
        this.skipCollapsed = skip;
        return this;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(OPTION_KEY_NO_DIM, this.noDim);
        bundle.putBoolean(OPTION_KEY_TOP_ROUND_CORNER, this.topRoundCorner);
        bundle.putBoolean(OPTION_KEY_FULLSCREEN, this.fullscreen);
        bundle.putInt(OPTION_KEY_TOP_SPACED_PIXELS, this.topSpacedPixels);
        bundle.putBoolean(OPTION_KEY_CANCELABLE, this.cancelable);
        bundle.putBoolean(OPTION_KEY_HIDEABLE, this.hideable);
        bundle.putBoolean(OPTION_KEY_SKIP_COLLAPSED, this.skipCollapsed);
        bundle.putBoolean(OPTION_KEY_DRAGGABLE, this.draggable);
        return bundle;
    }

    public String toString() {
        return StringsKt__IndentKt.h("BottomSheetOptions(\n            |noDim = " + this.noDim + ", topRoundCorner = " + this.topRoundCorner + ", fullscreen = " + this.fullscreen + ", \n            |topSpacedPixels = " + this.topSpacedPixels + ", cancelable = " + this.cancelable + ", hideable = " + this.hideable + ", \n            |skipCollapsed = " + this.skipCollapsed + ", draggable = " + this.draggable + ",\n            |)\n        ", null, 1, null);
    }

    public final BottomSheetOptions topRoundCorner(boolean make) {
        this.topRoundCorner = make;
        return this;
    }

    public final BottomSheetOptions topSpacedPixels(int pixels) {
        this.topSpacedPixels = pixels;
        return this;
    }
}
