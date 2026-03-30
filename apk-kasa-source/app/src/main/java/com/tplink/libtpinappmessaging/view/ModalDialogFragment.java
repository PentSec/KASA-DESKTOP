package com.tplink.libtpinappmessaging.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplinkra.db.android.model.LocalDBScene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: ModalDialogFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001\u001dB\u0007¢\u0006\u0004\b+\u0010,J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J&\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J \u0010\u0011\u001a\u00020\u00052\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\rJ\b\u0010\u0012\u001a\u00020\u000eH\u0016J\u0018\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0018H\u0016J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0016R\u0016\u0010\u001f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010$\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R*\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006."}, d2 = {"Lcom/tplink/libtpinappmessaging/view/ModalDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Lcom/tplink/libtpinappmessaging/windowmanager/a;", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "Lkotlin/Function2;", "", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Tc", "Q4", "Landroid/app/Activity;", "activity", "Landroidx/fragment/app/FragmentManager;", "manager", "Z9", "Lcom/tplink/libtpinappmessaging/windowmanager/b;", "Y5", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "a", "Ljava/lang/String;", LocalDBScene.IMAGEURL, "b", "jumpUrl", "c", "Z", "isWebpageUrl", "d", "Lyf0/p;", "modalListener", "e", "Lcom/tplink/libtpinappmessaging/windowmanager/b;", "onWindowDismissListener", "<init>", "()V", "g", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class ModalDialogFragment extends DialogFragment implements com.tplink.libtpinappmessaging.windowmanager.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private yf0.p<? super String, ? super Boolean, pf0.j> modalListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private com.tplink.libtpinappmessaging.windowmanager.b onWindowDismissListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f69709f = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String imageUrl = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String jumpUrl = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isWebpageUrl = true;

    /* JADX INFO: renamed from: com.tplink.libtpinappmessaging.view.ModalDialogFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ModalDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/ModalDialogFragment$a;", "", "", "imageFilePath", "jumpUrl", "", "isWebpageUrl", "Lcom/tplink/libtpinappmessaging/view/ModalDialogFragment;", "a", "KEY_IS_WEB_PAGE_URL", "Ljava/lang/String;", "KEY_JUMP_URL", "KEY_URL", "<init>", "()V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final ModalDialogFragment a(String imageFilePath, String jumpUrl, boolean isWebpageUrl) {
            ModalDialogFragment modalDialogFragment = new ModalDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("image_file_path", imageFilePath);
            bundle.putString("jump_url", jumpUrl);
            bundle.putBoolean("is_web_page_url", isWebpageUrl);
            modalDialogFragment.setArguments(bundle);
            return modalDialogFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pc(ModalDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        yf0.p<? super String, ? super Boolean, pf0.j> pVar = this$0.modalListener;
        if (pVar != null) {
            pVar.mo6invoke(this$0.jumpUrl, Boolean.valueOf(this$0.isWebpageUrl));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rc(ModalDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Dialog dialog = this$0.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // com.tplink.libtpinappmessaging.windowmanager.a
    public String Q4() {
        String simpleName = ModalDialogFragment.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "ModalDialogFragment::class.java.simpleName");
        return simpleName;
    }

    public final void Tc(yf0.p<? super String, ? super Boolean, pf0.j> listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.modalListener = listener;
    }

    @Override // com.tplink.libtpinappmessaging.windowmanager.a
    public void Y5(com.tplink.libtpinappmessaging.windowmanager.b listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.onWindowDismissListener = listener;
    }

    @Override // com.tplink.libtpinappmessaging.windowmanager.a
    public void Z9(Activity activity, FragmentManager manager) {
        kotlin.jvm.internal.j.h(activity, "activity");
        kotlin.jvm.internal.j.h(manager, "manager");
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        show(manager, Q4());
    }

    public void _$_clearFindViewByIdCache() {
        this.f69709f.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("image_file_path") : null;
        String str = string == null ? "" : string;
        this.imageUrl = str;
        this.imageUrl = (String) CollectionsKt___CollectionsKt.L(StringsKt__StringsKt.m0(str, new String[]{"?"}, false, 0, 6, null));
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("jump_url") : null;
        this.jumpUrl = string2 != null ? string2 : "";
        Bundle arguments3 = getArguments();
        this.isWebpageUrl = arguments3 != null ? arguments3.getBoolean("is_web_page_url") : true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        kotlin.jvm.internal.j.h(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        View viewInflate = inflater.inflate(a70.d.layout_modal, container, false);
        RoundCornerImageView roundCornerImageView = (RoundCornerImageView) viewInflate.findViewById(a70.c.iv_modal);
        roundCornerImageView.setRadius(14.0f);
        roundCornerImageView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ModalDialogFragment.Pc(this.f69766a, view);
            }
        });
        com.bumptech.glide.c.u(roundCornerImageView.getContext()).v(this.imageUrl).p0(false).j(com.bumptech.glide.load.engine.h.f2865b).f0((int) r70.a.a(316.0f), (int) r70.a.a(420.0f)).I0(roundCornerImageView);
        viewInflate.findViewById(a70.c.layout_delete).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ModalDialogFragment.Rc(this.f69767a, view);
            }
        });
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        kotlin.jvm.internal.j.h(dialog, "dialog");
        super.onDismiss(dialog);
        com.tplink.libtpinappmessaging.windowmanager.b bVar = this.onWindowDismissListener;
        if (bVar != null) {
            bVar.onDismiss();
        }
    }
}
