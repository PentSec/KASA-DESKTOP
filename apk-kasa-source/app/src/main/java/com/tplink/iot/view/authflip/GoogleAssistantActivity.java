package com.tplink.iot.view.authflip;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppType;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkNetworkType;
import com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtpgoogleassistant.config.AppType;
import com.tplink.libtpnetwork.libwss.bean.LinkingInfoResult;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: GoogleAssistantActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\u0012\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\b\u0010\r\u001a\u00020\u0002H\u0014R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/tplink/iot/view/authflip/GoogleAssistantActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "rh", "initView", "xh", "", "deepLinkUrl", "qh", "vh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onRestart", "Lcom/tplink/iot/viewmodel/thirdpartlink/ThirdPartLinkViewModel;", "a", "Lcom/tplink/iot/viewmodel/thirdpartlink/ThirdPartLinkViewModel;", "mViewModel", "Landroid/view/View;", "b", "Landroid/view/View;", "layoutAuthorized", "c", "layoutUnauthorized", "Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkAppType;", "d", "Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkAppType;", "appType", "Lcom/tplink/libtpnetwork/libwss/bean/LinkingInfoResult;", "e", "Lcom/tplink/libtpnetwork/libwss/bean/LinkingInfoResult;", "linkInfoResult", "<init>", "()V", "g", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GoogleAssistantActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ThirdPartLinkViewModel mViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private View layoutAuthorized;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private View layoutUnauthorized;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ThirdPartLinkAppType appType;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private LinkingInfoResult linkInfoResult;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f49378f = new LinkedHashMap();

    /* JADX INFO: compiled from: GoogleAssistantActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49379a;

        static {
            int[] iArr = new int[ThirdPartLinkAppType.values().length];
            try {
                iArr[ThirdPartLinkAppType.TAPO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ThirdPartLinkAppType.KASA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f49379a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.layout_authorized);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.layout_authorized)");
        this.layoutAuthorized = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.layout_unauthorized);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.layout_unauthorized)");
        this.layoutUnauthorized = viewFindViewById2;
        setToolbarTitle(R.string.google_assistant);
        findViewById(R.id.btn_go_google).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.authflip.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GoogleAssistantActivity.sh(this.f49413a, view);
            }
        });
        findViewById(R.id.btn_unbind).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.authflip.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GoogleAssistantActivity.th(this.f49414a, view);
            }
        });
        cp.a aVar = cp.a.f74026a;
        ThirdPartLinkAppType thirdPartLinkAppType = this.appType;
        ThirdPartLinkAppType thirdPartLinkAppType2 = null;
        if (thirdPartLinkAppType == null) {
            kotlin.jvm.internal.j.y("appType");
            thirdPartLinkAppType = null;
        }
        Drawable drawableA = aVar.a(this, thirdPartLinkAppType);
        View view = this.layoutAuthorized;
        if (view == null) {
            kotlin.jvm.internal.j.y("layoutAuthorized");
            view = null;
        }
        ((ImageView) view.findViewById(R.id.iv_app_icon)).setImageDrawable(drawableA);
        View view2 = this.layoutUnauthorized;
        if (view2 == null) {
            kotlin.jvm.internal.j.y("layoutUnauthorized");
            view2 = null;
        }
        ((ImageView) view2.findViewById(R.id.iv_app_icon)).setImageDrawable(drawableA);
        View view3 = this.layoutAuthorized;
        if (view3 == null) {
            kotlin.jvm.internal.j.y("layoutAuthorized");
            view3 = null;
        }
        TextView textView = (TextView) view3.findViewById(R.id.tv_content);
        View view4 = this.layoutUnauthorized;
        if (view4 == null) {
            kotlin.jvm.internal.j.y("layoutUnauthorized");
            view4 = null;
        }
        TextView textView2 = (TextView) view4.findViewById(R.id.tv_tips);
        View view5 = this.layoutAuthorized;
        if (view5 == null) {
            kotlin.jvm.internal.j.y("layoutAuthorized");
            view5 = null;
        }
        TextView textView3 = (TextView) view5.findViewById(R.id.tv_link_hint);
        View view6 = this.layoutUnauthorized;
        if (view6 == null) {
            kotlin.jvm.internal.j.y("layoutUnauthorized");
            view6 = null;
        }
        TextView textView4 = (TextView) view6.findViewById(R.id.tv_link_hint);
        ThirdPartLinkAppType thirdPartLinkAppType3 = this.appType;
        if (thirdPartLinkAppType3 == null) {
            kotlin.jvm.internal.j.y("appType");
        } else {
            thirdPartLinkAppType2 = thirdPartLinkAppType3;
        }
        int i11 = b.f49379a[thirdPartLinkAppType2.ordinal()];
        if (i11 == 1) {
            textView.setText(R.string.google_assistant_linked_instr);
            textView2.setText(R.string.google_assistant_link_tips);
            textView3.setText(R.string.google_link_want_kasa);
            textView4.setText(R.string.google_link_want_kasa);
        } else if (i11 == 2) {
            textView.setText(R.string.google_assistant_linked_instr_kasa);
            textView2.setText(R.string.kasa_link_google_des);
            textView3.setText(R.string.google_link_want_tapo);
            textView4.setText(R.string.google_link_want_tapo);
        }
        TextView textView5 = (TextView) findViewById(R.id.tv_cannot_link_google_tips);
        String string = getString(R.string.google_home_cannot_link_tips);
        kotlin.jvm.internal.j.g(string, "getString(R.string.google_home_cannot_link_tips)");
        w0.g(textView5, string, string, ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.authflip.k
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                GoogleAssistantActivity.uh(this.f49415a);
            }
        });
    }

    private final void qh(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(268435456);
        startActivity(intent);
    }

    private final void rh() {
        Serializable serializableExtra = getIntent().getSerializableExtra("app_type");
        if (serializableExtra == null) {
            serializableExtra = ThirdPartLinkAppType.TAPO;
        }
        kotlin.jvm.internal.j.f(serializableExtra, "null cannot be cast to non-null type com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppType");
        this.appType = (ThirdPartLinkAppType) serializableExtra;
        Serializable serializableExtra2 = getIntent().getSerializableExtra("link_info");
        if (serializableExtra2 != null) {
            this.linkInfoResult = (LinkingInfoResult) serializableExtra2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sh(GoogleAssistantActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ThirdPartLinkAppType thirdPartLinkAppType = this$0.appType;
        if (thirdPartLinkAppType == null) {
            kotlin.jvm.internal.j.y("appType");
            thirdPartLinkAppType = null;
        }
        String strH = q60.a.h(AppType.fromValue(thirdPartLinkAppType.getValue()));
        kotlin.jvm.internal.j.g(strH, "getDeepLinkUrlByAppType(…fromValue(appType.value))");
        this$0.qh(strH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(GoogleAssistantActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.vh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uh(GoogleAssistantActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.tp-link.com/support/faq/2779/"));
        intent.addFlags(268435456);
        this$0.startActivity(intent);
    }

    private final void vh() {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).j(getString(R.string.unlink_third_party_tips)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.action_unlink, R.color.common_iot_red, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.authflip.l
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                GoogleAssistantActivity.wh(this.f49416a, view);
            }
        }).g(8, 8).setCancelable(false).c(false).create();
        kotlin.jvm.internal.j.g(tPMaterialDialogV2Create, "builder\n            .set…se)\n            .create()");
        tPMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(GoogleAssistantActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ThirdPartLinkViewModel thirdPartLinkViewModel = this$0.mViewModel;
        ThirdPartLinkAppType thirdPartLinkAppType = null;
        if (thirdPartLinkViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            thirdPartLinkViewModel = null;
        }
        ThirdPartLinkAppType thirdPartLinkAppType2 = this$0.appType;
        if (thirdPartLinkAppType2 == null) {
            kotlin.jvm.internal.j.y("appType");
        } else {
            thirdPartLinkAppType = thirdPartLinkAppType2;
        }
        thirdPartLinkViewModel.s0(thirdPartLinkAppType);
    }

    private final void xh() {
        ThirdPartLinkViewModel thirdPartLinkViewModel = this.mViewModel;
        ThirdPartLinkViewModel thirdPartLinkViewModel2 = null;
        if (thirdPartLinkViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            thirdPartLinkViewModel = null;
        }
        SingleLiveEvent<Boolean> singleLiveEventE0 = thirdPartLinkViewModel.e0();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.authflip.GoogleAssistantActivity$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                if (org.apache.commons.lang.b.d(bool)) {
                    f0.w(this.this$0);
                } else {
                    f0.j();
                }
            }
        };
        singleLiveEventE0.observe(this, new Observer() { // from class: com.tplink.iot.view.authflip.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GoogleAssistantActivity.Ah(lVar, obj);
            }
        });
        ThirdPartLinkViewModel thirdPartLinkViewModel3 = this.mViewModel;
        if (thirdPartLinkViewModel3 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            thirdPartLinkViewModel3 = null;
        }
        MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> mutableLiveDataW = thirdPartLinkViewModel3.W();
        final yf0.l<Map<ThirdPartLinkAppType, LinkingInfoResult>, pf0.j> lVar2 = new yf0.l<Map<ThirdPartLinkAppType, LinkingInfoResult>, pf0.j>() { // from class: com.tplink.iot.view.authflip.GoogleAssistantActivity$subscribeViewModel$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Map<ThirdPartLinkAppType, LinkingInfoResult> map) {
                invoke2(map);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Map<ThirdPartLinkAppType, LinkingInfoResult> map) {
                f0.j();
                GoogleAssistantActivity googleAssistantActivity = this.this$0;
                ThirdPartLinkAppType thirdPartLinkAppType = googleAssistantActivity.appType;
                View view = null;
                if (thirdPartLinkAppType == null) {
                    kotlin.jvm.internal.j.y("appType");
                    thirdPartLinkAppType = null;
                }
                googleAssistantActivity.linkInfoResult = map.get(thirdPartLinkAppType);
                LinkingInfoResult linkingInfoResult = this.this$0.linkInfoResult;
                if (org.apache.commons.lang.b.d(linkingInfoResult != null ? Boolean.valueOf(linkingInfoResult.getLinkStatus()) : null)) {
                    View view2 = this.this$0.layoutAuthorized;
                    if (view2 == null) {
                        kotlin.jvm.internal.j.y("layoutAuthorized");
                        view2 = null;
                    }
                    view2.setVisibility(0);
                    View view3 = this.this$0.layoutUnauthorized;
                    if (view3 == null) {
                        kotlin.jvm.internal.j.y("layoutUnauthorized");
                    } else {
                        view = view3;
                    }
                    view.setVisibility(8);
                } else {
                    View view4 = this.this$0.layoutAuthorized;
                    if (view4 == null) {
                        kotlin.jvm.internal.j.y("layoutAuthorized");
                        view4 = null;
                    }
                    view4.setVisibility(8);
                    View view5 = this.this$0.layoutUnauthorized;
                    if (view5 == null) {
                        kotlin.jvm.internal.j.y("layoutUnauthorized");
                    } else {
                        view = view5;
                    }
                    view.setVisibility(0);
                }
                this.this$0.setResult(-1);
            }
        };
        mutableLiveDataW.observe(this, new Observer() { // from class: com.tplink.iot.view.authflip.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GoogleAssistantActivity.yh(lVar2, obj);
            }
        });
        ThirdPartLinkViewModel thirdPartLinkViewModel4 = this.mViewModel;
        if (thirdPartLinkViewModel4 == null) {
            kotlin.jvm.internal.j.y("mViewModel");
        } else {
            thirdPartLinkViewModel2 = thirdPartLinkViewModel4;
        }
        SingleLiveEvent<Integer> singleLiveEventF0 = thirdPartLinkViewModel2.f0();
        final yf0.l<Integer, pf0.j> lVar3 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.authflip.GoogleAssistantActivity$subscribeViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                invoke2(num);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (iIntValue == -100) {
                        f0.w(this.this$0);
                        return;
                    }
                    if (iIntValue == -1) {
                        f0.A(this.this$0, R.string.general_failed);
                    } else if (iIntValue != 1) {
                        f0.A(this.this$0, R.string.general_failed);
                    } else {
                        f0.O(this.this$0, R.string.wss_success, null);
                        this.this$0.setResult(-1, new Intent());
                    }
                }
            }
        };
        singleLiveEventF0.observe(this, new Observer() { // from class: com.tplink.iot.view.authflip.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GoogleAssistantActivity.zh(lVar3, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        pf0.j jVar;
        super.onCreate(bundle);
        setContentView(R.layout.activity_google_assistant);
        rh();
        this.mViewModel = (ThirdPartLinkViewModel) new ViewModelProvider(this).get(ThirdPartLinkViewModel.class);
        initView();
        LinkingInfoResult linkingInfoResult = this.linkInfoResult;
        ThirdPartLinkAppType thirdPartLinkAppType = null;
        if (linkingInfoResult != null) {
            ThirdPartLinkViewModel thirdPartLinkViewModel = this.mViewModel;
            if (thirdPartLinkViewModel == null) {
                kotlin.jvm.internal.j.y("mViewModel");
                thirdPartLinkViewModel = null;
            }
            MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> mutableLiveDataW = thirdPartLinkViewModel.W();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ThirdPartLinkAppType thirdPartLinkAppType2 = this.appType;
            if (thirdPartLinkAppType2 == null) {
                kotlin.jvm.internal.j.y("appType");
                thirdPartLinkAppType2 = null;
            }
            linkedHashMap.put(thirdPartLinkAppType2, linkingInfoResult);
            mutableLiveDataW.setValue(linkedHashMap);
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            ThirdPartLinkViewModel thirdPartLinkViewModel2 = this.mViewModel;
            if (thirdPartLinkViewModel2 == null) {
                kotlin.jvm.internal.j.y("mViewModel");
                thirdPartLinkViewModel2 = null;
            }
            ThirdPartLinkNetworkType thirdPartLinkNetworkType = ThirdPartLinkNetworkType.GOOGLE;
            ThirdPartLinkAppType thirdPartLinkAppType3 = this.appType;
            if (thirdPartLinkAppType3 == null) {
                kotlin.jvm.internal.j.y("appType");
            } else {
                thirdPartLinkAppType = thirdPartLinkAppType3;
            }
            thirdPartLinkViewModel2.c0(thirdPartLinkNetworkType, thirdPartLinkAppType);
        }
        xh();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        ThirdPartLinkViewModel thirdPartLinkViewModel = this.mViewModel;
        ThirdPartLinkAppType thirdPartLinkAppType = null;
        if (thirdPartLinkViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            thirdPartLinkViewModel = null;
        }
        ThirdPartLinkNetworkType thirdPartLinkNetworkType = ThirdPartLinkNetworkType.GOOGLE;
        ThirdPartLinkAppType thirdPartLinkAppType2 = this.appType;
        if (thirdPartLinkAppType2 == null) {
            kotlin.jvm.internal.j.y("appType");
        } else {
            thirdPartLinkAppType = thirdPartLinkAppType2;
        }
        thirdPartLinkViewModel.c0(thirdPartLinkNetworkType, thirdPartLinkAppType);
    }
}
