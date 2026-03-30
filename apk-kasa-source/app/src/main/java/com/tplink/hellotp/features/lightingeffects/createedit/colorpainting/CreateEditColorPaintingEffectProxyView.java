package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.lightingeffects.createedit.base.c;
import com.tplink.hellotp.features.lightingeffects.createedit.base.e;
import com.tplink.hellotp.features.lightingeffects.createedit.base.h;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.ColorPaintingConfirmExitBottomSheet;
import com.tplink.hellotp.ui.Size;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.a0;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import pf0.f;
import th.a;
import u7.g;
import u7.i;
import u7.p;
import u7.q;
import uh.a;

/* JADX INFO: compiled from: CreateEditColorPaintingEffectProxyView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 O2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0001PB\u0019\u0012\u0006\u0010'\u001a\u00020$\u0012\b\b\u0002\u0010*\u001a\u00020\u000f¢\u0006\u0004\bM\u0010NJ\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\nH\u0002J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\bH\u0002J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\bH\u0002J\b\u0010\u0013\u001a\u00020\bH\u0002J\u0012\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u001aH\u0016J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u001cH\u0016J\u0010\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016J\u0010\u0010!\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016J\u0010\u0010#\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\"H\u0016R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010*\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u0004\u0018\u00010+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010,R\u0016\u00100\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010;\u001a\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010;\u001a\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006Q"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/CreateEditColorPaintingEffectProxyView;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/h;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/b;", "Lth/b;", "Luh/b;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet$b;", "Luh/a;", NotificationCompat.CATEGORY_EVENT, "Lpf0/j;", "P1", "Lth/a;", "L1", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet$c;", "I1", "S1", "", "show", "W1", "T1", "U1", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/e;", "viewState", "X3", "Luh/c;", "B8", "Lth/c;", "bb", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/d;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "R1", "Y1", "Llo/b;", "onEvent", "Landroid/view/ViewGroup;", "r", "Landroid/view/ViewGroup;", "container", "s", "Z", "isEditMode", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "saveButton", "w", "Landroid/view/View;", "deleteButton", "Luh/d;", "x", "Luh/d;", "selectorView", "Lth/d;", "y", "Lth/d;", "paintToolsView", "Lcom/google/android/material/snackbar/Snackbar;", "z", "Lpf0/f;", "C1", "()Lcom/google/android/material/snackbar/Snackbar;", "segmentDisabledPrompt", "Lcom/tplink/hellotp/ui/dialog/AlertStyleDialogFragment;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "y1", "()Lcom/tplink/hellotp/ui/dialog/AlertStyleDialogFragment;", "deleteConfirmPrompt", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet;", "B", "w1", "()Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet;", "confirmExitPrompt", "Landroid/content/DialogInterface$OnClickListener;", "H", "Landroid/content/DialogInterface$OnClickListener;", "deletePromptClickListener", "<init>", "(Landroid/view/ViewGroup;Z)V", "I", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CreateEditColorPaintingEffectProxyView extends h implements b, th.b, uh.b, ColorPaintingConfirmExitBottomSheet.b {
    private static final String L;
    private static final String M;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final f deleteConfirmPrompt;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final f confirmExitPrompt;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final DialogInterface.OnClickListener deletePromptClickListener;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final ViewGroup container;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final boolean isEditMode;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final TextView saveButton;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final View deleteButton;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final uh.d selectorView;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final th.d paintToolsView;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final f segmentDisabledPrompt;

    static {
        String simpleName = CreateEditColorPaintingEffectProxyView.class.getSimpleName();
        L = simpleName;
        M = simpleName + "_DIALOG";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateEditColorPaintingEffectProxyView(ViewGroup container, boolean z11) {
        super(container, z11);
        j.h(container, "container");
        this.container = container;
        this.isEditMode = z11;
        TextView textView = (TextView) G(i.text_nav_action);
        this.saveButton = textView;
        View viewG = G(i.button_action_sheet);
        this.deleteButton = viewG;
        View viewFindViewById = container.findViewById(i.component_color_painting_selector);
        j.g(viewFindViewById, "container.findViewById(R…_color_painting_selector)");
        uh.d dVar = new uh.d((ViewGroup) viewFindViewById);
        this.selectorView = dVar;
        View viewFindViewById2 = container.findViewById(i.layout_container_paint_tools);
        j.g(viewFindViewById2, "container.findViewById(R…ut_container_paint_tools)");
        th.d dVar2 = new th.d((ViewGroup) viewFindViewById2);
        this.paintToolsView = dVar2;
        this.segmentDisabledPrompt = kotlin.b.b(new yf0.a<Snackbar>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectProxyView$segmentDisabledPrompt$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final Snackbar invoke() {
                Snackbar snackbarMake = Snackbar.make(this.this$0.container, this.this$0.M(p.lighting_effects_color_painting_longer_strip_error_message), -1);
                j.g(snackbarMake, "make(container\n         … , Snackbar.LENGTH_SHORT)");
                return snackbarMake;
            }
        });
        this.deleteConfirmPrompt = kotlin.b.b(new yf0.a<AlertStyleDialogFragment>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectProxyView$deleteConfirmPrompt$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final AlertStyleDialogFragment invoke() {
                AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(this.this$0.M(p.lighting_effects_confirm_delete_title), this.this$0.M(p.lighting_effects_confirm_delete_text), AlertStyleDialogFragment.Pc(this.this$0.K(), q.AppAlertDialog).setNegativeButton(this.this$0.M(p.button_cancel_uppercase), this.this$0.deletePromptClickListener).setPositiveButton(this.this$0.M(p.button_delete_uppercase), this.this$0.deletePromptClickListener));
                alertStyleDialogFragmentGd.setCancelable(true);
                return alertStyleDialogFragmentGd;
            }
        });
        this.confirmExitPrompt = kotlin.b.b(new yf0.a<ColorPaintingConfirmExitBottomSheet>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectProxyView$confirmExitPrompt$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ColorPaintingConfirmExitBottomSheet invoke() {
                ColorPaintingConfirmExitBottomSheet colorPaintingConfirmExitBottomSheet = new ColorPaintingConfirmExitBottomSheet();
                colorPaintingConfirmExitBottomSheet.Va(this.this$0);
                return colorPaintingConfirmExitBottomSheet;
            }
        });
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        if (viewG != null) {
            viewG.setOnClickListener(this);
        }
        dVar.Va(this);
        dVar2.Va(this);
        W1(z11);
        this.deletePromptClickListener = new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                CreateEditColorPaintingEffectProxyView.q1(this.f18068a, dialogInterface, i11);
            }
        };
    }

    private final Snackbar C1() {
        return (Snackbar) this.segmentDisabledPrompt.getValue();
    }

    private final void I1(ColorPaintingConfirmExitBottomSheet.c cVar) {
        if (cVar instanceof ColorPaintingConfirmExitBottomSheet.c.C0304c) {
            c.j jVar = c.j.f18010a;
            Iterator<com.tplink.hellotp.features.lightingeffects.createedit.base.d> it = getListeners().iterator();
            while (it.hasNext()) {
                it.next().onEvent(jVar);
            }
            w1().dismiss();
            return;
        }
        if (!(cVar instanceof ColorPaintingConfirmExitBottomSheet.c.b)) {
            if (cVar instanceof ColorPaintingConfirmExitBottomSheet.c.a) {
                w1().dismiss();
            }
        } else {
            c.ExitScreen exitScreen = new c.ExitScreen(false, 1, null);
            Iterator<com.tplink.hellotp.features.lightingeffects.createedit.base.d> it2 = getListeners().iterator();
            while (it2.hasNext()) {
                it2.next().onEvent(exitScreen);
            }
            w1().dismiss();
        }
    }

    private final void L1(th.a aVar) {
        if (aVar instanceof a.d) {
            W1(false);
        } else if (aVar instanceof a.C0739a) {
            W1(true);
        }
    }

    private final void P1(uh.a aVar) {
        if (aVar instanceof a.ClickDisabledSegment) {
            S1();
        }
    }

    private final void S1() {
        if (C1().isShown()) {
            return;
        }
        C1().show();
    }

    private final void T1() {
        Activity activityG = a0.g(K());
        FragmentActivity fragmentActivity = activityG instanceof FragmentActivity ? (FragmentActivity) activityG : null;
        if (fragmentActivity != null) {
            y1().sd(fragmentActivity, M);
        }
    }

    private final void U1() {
        FragmentManager supportFragmentManager;
        Activity activityG = a0.g(K());
        FragmentActivity fragmentActivity = activityG instanceof FragmentActivity ? (FragmentActivity) activityG : null;
        if (w1().isAdded() || fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
            return;
        }
        w1().show(supportFragmentManager, ColorPaintingConfirmExitBottomSheet.INSTANCE.a());
    }

    private final void W1(boolean z11) {
        Size size = new Size(-1, this.isEditMode && z11 ? K().getResources().getDimensionPixelSize(g.button_full_bleed_height) : 0, 0, 4, null);
        View view = this.deleteButton;
        gn.c cVarC = view != null ? gn.b.c(gn.b.f76734a, view, null, size, 0L, 10, null) : null;
        if (cVarC != null) {
            cVarC.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q1(CreateEditColorPaintingEffectProxyView this$0, DialogInterface dialogInterface, int i11) {
        j.h(this$0, "this$0");
        if (i11 == -2) {
            dialogInterface.dismiss();
            return;
        }
        if (i11 != -1) {
            return;
        }
        c.b bVar = c.b.f18001a;
        Iterator<com.tplink.hellotp.features.lightingeffects.createedit.base.d> it = this$0.getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(bVar);
        }
        dialogInterface.dismiss();
    }

    private final ColorPaintingConfirmExitBottomSheet w1() {
        return (ColorPaintingConfirmExitBottomSheet) this.confirmExitPrompt.getValue();
    }

    private final AlertStyleDialogFragment y1() {
        Object value = this.deleteConfirmPrompt.getValue();
        j.g(value, "<get-deleteConfirmPrompt>(...)");
        return (AlertStyleDialogFragment) value;
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.b
    public void B8(uh.c viewState) {
        j.h(viewState, "viewState");
        this.selectorView.B8(viewState);
    }

    @Override // rn.a, lo.a
    /* JADX INFO: renamed from: R1, reason: merged with bridge method [inline-methods] */
    public void Va(com.tplink.hellotp.features.lightingeffects.createedit.base.d listener) {
        j.h(listener, "listener");
        super.Va(listener);
        this.selectorView.Va((uh.b) listener);
        this.paintToolsView.Va((th.b) listener);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.h, com.tplink.hellotp.features.lightingeffects.createedit.base.b
    public void X3(e viewState) {
        j.h(viewState, "viewState");
        if (viewState instanceof e.a) {
            U1();
        }
        super.X3(viewState);
    }

    @Override // rn.a, lo.a
    /* JADX INFO: renamed from: Y1, reason: merged with bridge method [inline-methods] */
    public void fc(com.tplink.hellotp.features.lightingeffects.createedit.base.d listener) {
        j.h(listener, "listener");
        super.fc(listener);
        this.selectorView.fc((uh.b) listener);
        this.paintToolsView.fc((th.b) listener);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.b
    public void bb(th.c viewState) {
        j.h(viewState, "viewState");
        this.paintToolsView.bb(viewState);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.h, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i11 = i.text_nav_action;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            c.j jVar = c.j.f18010a;
            Iterator<com.tplink.hellotp.features.lightingeffects.createedit.base.d> it = getListeners().iterator();
            while (it.hasNext()) {
                it.next().onEvent(jVar);
            }
            return;
        }
        int i12 = i.button_action_sheet;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            T1();
        }
        super.onClick(view);
    }

    @Override // th.b, lo.d
    public void onEvent(lo.b event) {
        j.h(event, "event");
        if (event instanceof uh.a) {
            P1((uh.a) event);
        } else if (event instanceof th.a) {
            L1((th.a) event);
        } else if (event instanceof ColorPaintingConfirmExitBottomSheet.c) {
            I1((ColorPaintingConfirmExitBottomSheet.c) event);
        }
    }
}
