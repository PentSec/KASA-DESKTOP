package com.tplink.hellotp.ui.bottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PersistentBottomSheetView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000bB\u0011\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!B\u001b\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b \u0010$B#\b\u0016\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\u0006\u0010%\u001a\u00020\u0004¢\u0006\u0004\b \u0010&J\b\u0010\u0003\u001a\u00020\u0002H\u0014J\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0002J\u0006\u0010\t\u001a\u00020\u0002R\u001a\u0010\r\u001a\u0006\u0012\u0002\b\u00030\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\fR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006'"}, d2 = {"Lcom/tplink/hellotp/ui/bottomsheet/PersistentBottomSheetView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lpf0/j;", "onAttachedToWindow", "", "getState", DefaultStatesBean.KEY_STATE, "setState", "y", "w", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "a", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheet", "Lcom/tplink/hellotp/ui/bottomsheet/PersistentBottomSheetView$a;", "b", "Lcom/tplink/hellotp/ui/bottomsheet/PersistentBottomSheetView$a;", "getListener", "()Lcom/tplink/hellotp/ui/bottomsheet/PersistentBottomSheetView$a;", "setListener", "(Lcom/tplink/hellotp/ui/bottomsheet/PersistentBottomSheetView$a;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "c", "Z", "getDraggingEnabled", "()Z", "setDraggingEnabled", "(Z)V", "draggingEnabled", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "attributeSetId", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PersistentBottomSheetView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private BottomSheetBehavior<?> bottomSheet;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a listener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean draggingEnabled;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f22348d;

    /* JADX INFO: compiled from: PersistentBottomSheetView.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH&¨\u0006\u000b"}, d2 = {"Lcom/tplink/hellotp/ui/bottomsheet/PersistentBottomSheetView$a;", "", "Landroid/view/View;", "bottomSheet", "", "slideOffset", "Lpf0/j;", ExifInterface.LONGITUDE_EAST, "", "newState", "k", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void E(View view, float f11);

        void k(View view, int i11);
    }

    /* JADX INFO: compiled from: PersistentBottomSheetView.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/hellotp/ui/bottomsheet/PersistentBottomSheetView$b", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$BottomSheetCallback;", "Landroid/view/View;", "bottomSheet", "", "slideOffset", "Lpf0/j;", "onSlide", "", "newState", "onStateChanged", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends BottomSheetBehavior.BottomSheetCallback {
        b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onSlide(View bottomSheet, float f11) {
            j.h(bottomSheet, "bottomSheet");
            a listener = PersistentBottomSheetView.this.getListener();
            if (listener != null) {
                listener.E(bottomSheet, f11);
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
        public void onStateChanged(View bottomSheet, int i11) {
            j.h(bottomSheet, "bottomSheet");
            if (!PersistentBottomSheetView.this.getDraggingEnabled()) {
                if (i11 == 1) {
                    PersistentBottomSheetView.this.setState(3);
                }
            } else {
                a listener = PersistentBottomSheetView.this.getListener();
                if (listener != null) {
                    listener.k(bottomSheet, i11);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersistentBottomSheetView(Context context) {
        super(context);
        j.h(context, "context");
        this.f22348d = new LinkedHashMap();
    }

    public final boolean getDraggingEnabled() {
        return this.draggingEnabled;
    }

    public final a getListener() {
        return this.listener;
    }

    public final int getState() {
        BottomSheetBehavior<?> bottomSheetBehavior = this.bottomSheet;
        if (bottomSheetBehavior == null) {
            j.y("bottomSheet");
            bottomSheetBehavior = null;
        }
        return bottomSheetBehavior.getState();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        BottomSheetBehavior<?> bottomSheetBehaviorFrom = BottomSheetBehavior.from(this);
        j.g(bottomSheetBehaviorFrom, "from(this)");
        this.bottomSheet = bottomSheetBehaviorFrom;
        if (bottomSheetBehaviorFrom == null) {
            j.y("bottomSheet");
            bottomSheetBehaviorFrom = null;
        }
        bottomSheetBehaviorFrom.setBottomSheetCallback(new b());
    }

    public final void setDraggingEnabled(boolean z11) {
        this.draggingEnabled = z11;
    }

    public final void setListener(a aVar) {
        this.listener = aVar;
    }

    public final void setState(int i11) {
        BottomSheetBehavior<?> bottomSheetBehavior = this.bottomSheet;
        if (bottomSheetBehavior == null) {
            j.y("bottomSheet");
            bottomSheetBehavior = null;
        }
        bottomSheetBehavior.setState(i11);
    }

    public final void w() {
        setState(4);
    }

    public final void y() {
        setState(3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersistentBottomSheetView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f22348d = new LinkedHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PersistentBottomSheetView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f22348d = new LinkedHashMap();
    }
}
