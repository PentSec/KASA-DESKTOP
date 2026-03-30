package com.tplink.hellotp.features.cvrsetting.formatsdcard;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.common.d;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.web.WebViewerActivity;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: FormatSDCardFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 52\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u000267B\u0007¢\u0006\u0004\b3\u00104J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002J&\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0016\u001a\u00020\u0003H\u0016J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\tH\u0016J\b\u0010\u001c\u001a\u00020\u0004H\u0016J\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0017H\u0016R\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R$\u00102\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00068"}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/formatsdcard/FormatSDCardFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lcom/tplink/hellotp/features/cvrsetting/formatsdcard/b;", "Lcom/tplink/hellotp/features/cvrsetting/formatsdcard/a;", "Lpf0/j;", "Ke", "de", "xe", "pe", "", NotificationCompat.CATEGORY_MESSAGE, "ne", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "ce", "", "isCardIllegalPotential", "N5", "errorMsg", "Oc", "c4", "illegal", "m7", "Lie/a;", "i", "Lie/a;", "cameraCommonPersistence", "Lcom/tplink/hellotp/ui/lottie/KasaLottieAnimationView;", "k", "Lcom/tplink/hellotp/ui/lottie/KasaLottieAnimationView;", "animationView", "Lcom/tplinkra/iot/devices/DeviceContext;", "o", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/cvrsetting/formatsdcard/FormatSDCardFragment$b;", "p", "Lcom/tplink/hellotp/features/cvrsetting/formatsdcard/FormatSDCardFragment$b;", "getListener", "()Lcom/tplink/hellotp/features/cvrsetting/formatsdcard/FormatSDCardFragment$b;", "me", "(Lcom/tplink/hellotp/features/cvrsetting/formatsdcard/FormatSDCardFragment$b;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "()V", "r", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class FormatSDCardFragment extends AbstractMvpFragment<com.tplink.hellotp.features.cvrsetting.formatsdcard.b, a> implements com.tplink.hellotp.features.cvrsetting.formatsdcard.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f12502s = "FormatSDCardFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ie.a cameraCommonPersistence;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private KasaLottieAnimationView animationView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private b listener;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f12507q = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.hellotp.features.cvrsetting.formatsdcard.FormatSDCardFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FormatSDCardFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\nR\u0014\u0010\u0012\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/formatsdcard/FormatSDCardFragment$a;", "", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/features/cvrsetting/formatsdcard/FormatSDCardFragment$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/tplink/hellotp/features/cvrsetting/formatsdcard/FormatSDCardFragment;", "b", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "ANIMATION_PATH", "KEY_DEVICE_ID", "SD_CARD_ILLEGAL_DIALOG", "SD_CARD_ILLEGAL_UNUSABLE_DIALOG", "SD_CARD_POTENTIAL_ILLEGAL_DIALOG", "SVG_PATH", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return FormatSDCardFragment.f12502s;
        }

        public final FormatSDCardFragment b(DeviceContext deviceContext, b listener) {
            j.h(listener, "listener");
            FormatSDCardFragment formatSDCardFragment = new FormatSDCardFragment();
            formatSDCardFragment.me(listener);
            if (deviceContext != null) {
                Bundle bundle = new Bundle();
                bundle.putString("KEY_DEVICE_ID", deviceContext.getDeviceId());
                formatSDCardFragment.setArguments(bundle);
            }
            return formatSDCardFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FormatSDCardFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/formatsdcard/FormatSDCardFragment$b;", "", "Lpf0/j;", "uc", "Tc", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void Tc();

        void uc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(FormatSDCardFragment this$0, DialogInterface dialogInterface, int i11) {
        j.h(this$0, "this$0");
        b bVar = this$0.listener;
        if (bVar != null) {
            bVar.uc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fe(FormatSDCardFragment this$0, FragmentActivity activity, DialogInterface dialogInterface, int i11) {
        j.h(this$0, "this$0");
        j.h(activity, "$activity");
        b bVar = this$0.listener;
        if (bVar != null) {
            bVar.uc();
        }
        WebViewerActivity.qh(activity, "https://www.tp-link.com/en/support/faq/2592/");
    }

    private final void Ke() {
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            TextViewPlus textViewPlus = (TextViewPlus) _$_findCachedViewById(u7.i.button_primary);
            if (textViewPlus != null) {
                textViewPlus.setVisibility(4);
            }
            KasaLottieAnimationView kasaLottieAnimationView = this.animationView;
            if (kasaLottieAnimationView != null) {
                kasaLottieAnimationView.setAnimation("lottie/common/common_loading_animation.json");
            }
            TextViewPlus textViewPlus2 = (TextViewPlus) _$_findCachedViewById(u7.i.text_title);
            if (textViewPlus2 != null) {
                textViewPlus2.setText(getString(p.camera_cvr_formating_SD_card_title));
            }
            TextViewPlus textViewPlus3 = (TextViewPlus) _$_findCachedViewById(u7.i.text_subtitle);
            if (textViewPlus3 != null) {
                textViewPlus3.setText(getString(p.camera_cvr_formating_SD_card_detail));
            }
            ((a) this.f22611g).L5(deviceContext);
        }
    }

    private final void de() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("KEY_DEVICE_ID") : null;
        if (string != null) {
            this.deviceContext = this.f21517a.c().z(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fe(FormatSDCardFragment this$0, DialogInterface dialogInterface, int i11) {
        j.h(this$0, "this$0");
        DeviceContext deviceContext = this$0.deviceContext;
        if (deviceContext != null) {
            ((a) this$0.f22611g).L5(deviceContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void je(FormatSDCardFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Ke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void le(FormatSDCardFragment this$0, View view) {
        j.h(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    private final void ne(String str) {
        View view = getView();
        if (view != null) {
            Snackbar.make(view, str, -1).show();
        }
    }

    private final void pe() {
        final FragmentActivity activity = getActivity();
        Context context = getContext();
        if (activity == null || context == null) {
            return;
        }
        d.b bVar = new d.b();
        String string = context.getString(p.format_sd_card_fail_abnormal_title);
        j.g(string, "context.getString(R.stri…card_fail_abnormal_title)");
        d.b bVarH = bVar.l(string).g(context.getString(p.vod_setting_sd_card_abnormal_tips)).k(context.getString(p.button_ok)).j(new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.cvrsetting.formatsdcard.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                FormatSDCardFragment.re(this.f12514a, dialogInterface, i11);
            }
        }).i(context.getString(p.button_learn_more)).h(new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.cvrsetting.formatsdcard.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                FormatSDCardFragment.ve(this.f12515a, activity, dialogInterface, i11);
            }
        });
        if (this.f21519c) {
            com.tplink.common.d.INSTANCE.a(activity, bVarH, "SD_CARD_ILLEGAL_UNUSABLE_DIALOG");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void re(FormatSDCardFragment this$0, DialogInterface dialogInterface, int i11) {
        j.h(this$0, "this$0");
        b bVar = this$0.listener;
        if (bVar != null) {
            bVar.Tc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ve(FormatSDCardFragment this$0, FragmentActivity activity, DialogInterface dialogInterface, int i11) {
        j.h(this$0, "this$0");
        j.h(activity, "$activity");
        b bVar = this$0.listener;
        if (bVar != null) {
            bVar.Tc();
        }
        WebViewerActivity.qh(activity, "https://www.tp-link.com/en/support/faq/2592/");
    }

    private final void xe() {
        final FragmentActivity activity = getActivity();
        Context context = getContext();
        if (activity == null || context == null) {
            return;
        }
        d.b bVarH = new d.b().g(context.getString(p.vod_setting_sd_card_abnormal_tips)).k(context.getString(p.button_ok)).j(new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.cvrsetting.formatsdcard.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                FormatSDCardFragment.De(this.f12518a, dialogInterface, i11);
            }
        }).i(context.getString(p.button_learn_more)).h(new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.cvrsetting.formatsdcard.i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                FormatSDCardFragment.Fe(this.f12519a, activity, dialogInterface, i11);
            }
        });
        if (this.f21519c) {
            ie.a aVar = this.cameraCommonPersistence;
            if (aVar == null) {
                j.y("cameraCommonPersistence");
                aVar = null;
            }
            DeviceContext deviceContext = this.deviceContext;
            aVar.g(deviceContext != null ? deviceContext.getDeviceId() : null, true);
            com.tplink.common.d.INSTANCE.a(activity, bVarH, "SD_CARD_POTENTIAL_ILLEGAL_DIALOG");
        }
    }

    @Override // com.tplink.hellotp.features.cvrsetting.formatsdcard.b
    public void N5(boolean z11) {
        if (z11) {
            ie.a aVar = this.cameraCommonPersistence;
            if (aVar == null) {
                j.y("cameraCommonPersistence");
                aVar = null;
            }
            DeviceContext deviceContext = this.deviceContext;
            if (!aVar.c(deviceContext != null ? deviceContext.getDeviceId() : null)) {
                xe();
                return;
            }
        }
        b bVar = this.listener;
        if (bVar != null) {
            bVar.uc();
        }
    }

    @Override // com.tplink.hellotp.features.cvrsetting.formatsdcard.b
    public void Oc(String errorMsg) {
        j.h(errorMsg, "errorMsg");
        String string = getString(p.camera_cvr_something_went_wrong_detail);
        j.g(string, "getString(R.string.camer…ething_went_wrong_detail)");
        ne(string);
        b bVar = this.listener;
        if (bVar != null) {
            bVar.Tc();
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f12507q.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f12507q;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.hellotp.features.cvrsetting.formatsdcard.b
    public void c4() {
        pe();
        ie.a aVar = this.cameraCommonPersistence;
        if (aVar == null) {
            j.y("cameraCommonPersistence");
            aVar = null;
        }
        DeviceContext deviceContext = this.deviceContext;
        aVar.f(deviceContext != null ? deviceContext.getDeviceId() : null, true);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: ce, reason: merged with bridge method [inline-methods] */
    public a i1() {
        zd0.a appConfig = zd0.a.t(this.f21517a);
        com.tplink.hellotp.domain.sdcardsetting.formatsdcard.a formatSDCardInteractor = (com.tplink.hellotp.domain.sdcardsetting.formatsdcard.a) this.f21517a.h().get(com.tplink.hellotp.domain.sdcardsetting.formatsdcard.a.class);
        com.tplink.hellotp.data.cvr.cvrstatus.a cameraCVRStatusRepository = (com.tplink.hellotp.data.cvr.cvrstatus.a) this.f21517a.h().get(com.tplink.hellotp.data.cvr.cvrstatus.a.class);
        j.g(appConfig, "appConfig");
        j.g(formatSDCardInteractor, "formatSDCardInteractor");
        j.g(cameraCVRStatusRepository, "cameraCVRStatusRepository");
        return new FormatSDCardPresenter(appConfig, formatSDCardInteractor, cameraCVRStatusRepository);
    }

    @Override // com.tplink.hellotp.features.cvrsetting.formatsdcard.b
    public void m7(boolean z11) {
        ie.a aVar = this.cameraCommonPersistence;
        if (aVar == null) {
            j.y("cameraCommonPersistence");
            aVar = null;
        }
        DeviceContext deviceContext = this.deviceContext;
        if (!aVar.b(deviceContext != null ? deviceContext.getDeviceId() : null) && z11) {
            TextViewPlus textViewPlus = (TextViewPlus) _$_findCachedViewById(u7.i.button_primary);
            boolean z12 = false;
            if (textViewPlus != null && textViewPlus.getVisibility() == 0) {
                z12 = true;
            }
            if (z12) {
                FragmentActivity activity = getActivity();
                Context context = getContext();
                if (activity == null || context == null) {
                    return;
                }
                d.b bVarJ = new d.b().g(context.getString(p.format_sd_card_abnormal_tips)).k(context.getString(p.button_got_it)).j(new DialogInterface.OnClickListener() { // from class: com.tplink.hellotp.features.cvrsetting.formatsdcard.g
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i11) {
                        FormatSDCardFragment.fe(this.f12517a, dialogInterface, i11);
                    }
                });
                if (this.f21519c) {
                    com.tplink.common.d.INSTANCE.a(activity, bVarJ, "SD_CARD_ILLEGAL_DIALOG");
                    ie.a aVar2 = this.cameraCommonPersistence;
                    if (aVar2 == null) {
                        j.y("cameraCommonPersistence");
                        aVar2 = null;
                    }
                    DeviceContext deviceContext2 = this.deviceContext;
                    aVar2.f(deviceContext2 != null ? deviceContext2.getDeviceId() : null, true);
                }
            }
        }
    }

    public final void me(b bVar) {
        this.listener = bVar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        View viewInflate = inflater.inflate(u7.j.fragment_common_page_multi_layer_template, container, false);
        viewInflate.setClickable(true);
        viewInflate.setFocusable(true);
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        ie.a aVarD = ie.a.d(getContext());
        j.g(aVarD, "newInstance(context)");
        this.cameraCommonPersistence = aVarD;
        de();
        this.animationView = (KasaLottieAnimationView) _$_findCachedViewById(u7.i.view_animation);
        xk.a aVar = new xk.a(view);
        b.C0802b c0802b = new b.C0802b();
        int i11 = p.camera_cvr_format_SD_card_title;
        aVar.d(c0802b.f0(getString(i11)).c0(getString(p.camera_cvr_format_SD_card_detail)).V(getString(i11)).U(u7.j.widget_style_floating_button_negative_with_border).T(new View.OnClickListener() { // from class: com.tplink.hellotp.features.cvrsetting.formatsdcard.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FormatSDCardFragment.je(this.f12512a, view2);
            }
        }).S(u7.h.ic_arrow_back).R(new View.OnClickListener() { // from class: com.tplink.hellotp.features.cvrsetting.formatsdcard.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FormatSDCardFragment.le(this.f12513a, view2);
            }
        }).W("svg/sdcardsetting/format_sd_card_background.svg").E());
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            ie.a aVar2 = this.cameraCommonPersistence;
            if (aVar2 == null) {
                j.y("cameraCommonPersistence");
                aVar2 = null;
            }
            if (aVar2.b(deviceContext.getDeviceId())) {
                return;
            }
            ((a) this.f22611g).Q(deviceContext);
        }
    }
}
