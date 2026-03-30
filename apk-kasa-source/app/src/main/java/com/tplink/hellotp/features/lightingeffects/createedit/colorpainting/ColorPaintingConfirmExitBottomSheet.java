package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import lo.a;
import u7.i;

/* JADX INFO: compiled from: ColorPaintingConfirmExitBottomSheet.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0011\u0018\u0000 #2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004:\u0003\u0017\u001a\u001dB\u0007¢\u0006\u0004\b!\u0010\"J&\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013H\u0016J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000bH\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0016\u0010 \u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010\u001b¨\u0006$"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Llo/a;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet$b;", "Landroid/view/View$OnClickListener;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "Lpf0/j;", "onViewCreated", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lc", "Pc", "", "getListeners", "v", "onClick", "a", "Llo/a;", "observableDelegate", "b", "Landroid/view/View;", "buttonSave", "c", "buttonDontSave", "d", "buttonCancel", "<init>", "()V", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorPaintingConfirmExitBottomSheet extends BottomSheetDialogFragment implements lo.a<b>, View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f18034g = ColorPaintingConfirmExitBottomSheet.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private View buttonSave;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private View buttonDontSave;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private View buttonCancel;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f18039e = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final lo.a<b> observableDelegate = a.InterfaceC0601a.INSTANCE.a();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.ColorPaintingConfirmExitBottomSheet$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ColorPaintingConfirmExitBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return ColorPaintingConfirmExitBottomSheet.f18034g;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ColorPaintingConfirmExitBottomSheet.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet$b;", "Llo/d;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b extends lo.d {
        @Override // lo.d
        /* synthetic */ void onEvent(lo.b bVar);
    }

    /* JADX INFO: compiled from: ColorPaintingConfirmExitBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet$c;", "Llo/b;", "<init>", "()V", "a", "b", "c", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet$c$a;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet$c$b;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet$c$c;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static abstract class c implements lo.b {

        /* JADX INFO: compiled from: ColorPaintingConfirmExitBottomSheet.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet$c$a;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet$c;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class a extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f18040a = new a();

            private a() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: ColorPaintingConfirmExitBottomSheet.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet$c$b;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet$c;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class b extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f18041a = new b();

            private b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.ColorPaintingConfirmExitBottomSheet$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ColorPaintingConfirmExitBottomSheet.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet$c$c;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/ColorPaintingConfirmExitBottomSheet$c;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class C0304c extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0304c f18042a = new C0304c();

            private C0304c() {
                super(null);
            }
        }

        public /* synthetic */ c(f fVar) {
            this();
        }

        private c() {
        }
    }

    @Override // lo.a
    /* JADX INFO: renamed from: Lc, reason: merged with bridge method [inline-methods] */
    public void Va(b listener) {
        j.h(listener, "listener");
        this.observableDelegate.Va(listener);
    }

    @Override // lo.a
    /* JADX INFO: renamed from: Pc, reason: merged with bridge method [inline-methods] */
    public void fc(b listener) {
        j.h(listener, "listener");
        this.observableDelegate.fc(listener);
    }

    public void _$_clearFindViewByIdCache() {
        this.f18039e.clear();
    }

    @Override // lo.a
    public Set<b> getListeners() {
        return this.observableDelegate.getListeners();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        int id2 = v11.getId();
        if (id2 == i.button_save) {
            c.C0304c c0304c = c.C0304c.f18042a;
            Iterator<b> it = getListeners().iterator();
            while (it.hasNext()) {
                it.next().onEvent(c0304c);
            }
            return;
        }
        if (id2 == i.button_dont_save) {
            c.b bVar = c.b.f18041a;
            Iterator<b> it2 = getListeners().iterator();
            while (it2.hasNext()) {
                it2.next().onEvent(bVar);
            }
            return;
        }
        if (id2 == i.button_cancel) {
            c.a aVar = c.a.f18040a;
            Iterator<b> it3 = getListeners().iterator();
            while (it3.hasNext()) {
                it3.next().onEvent(aVar);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.bottom_sheet_color_painting_confirm_exit, container, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(i.button_save);
        j.g(viewFindViewById, "view.findViewById(R.id.button_save)");
        this.buttonSave = viewFindViewById;
        View view2 = null;
        if (viewFindViewById == null) {
            j.y("buttonSave");
            viewFindViewById = null;
        }
        viewFindViewById.setOnClickListener(this);
        View viewFindViewById2 = view.findViewById(i.button_dont_save);
        j.g(viewFindViewById2, "view.findViewById(R.id.button_dont_save)");
        this.buttonDontSave = viewFindViewById2;
        if (viewFindViewById2 == null) {
            j.y("buttonDontSave");
            viewFindViewById2 = null;
        }
        viewFindViewById2.setOnClickListener(this);
        View viewFindViewById3 = view.findViewById(i.button_cancel);
        j.g(viewFindViewById3, "view.findViewById(R.id.button_cancel)");
        this.buttonCancel = viewFindViewById3;
        if (viewFindViewById3 == null) {
            j.y("buttonCancel");
        } else {
            view2 = viewFindViewById3;
        }
        view2.setOnClickListener(this);
    }
}
