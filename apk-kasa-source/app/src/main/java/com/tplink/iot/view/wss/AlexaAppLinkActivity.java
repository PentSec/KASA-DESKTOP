package com.tplink.iot.view.wss;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.ActivityAlexaBindBinding;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppType;
import com.tplink.iot.view.thirdpartlink.ThirdPartLinkNetworkType;
import com.tplink.iot.viewmodel.thirdpartlink.ThirdPartLinkViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libcloud.utils.SingleLiveEvent;
import com.tplink.libtpnetwork.libwss.bean.LinkingInfoResult;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: AlexaAppLinkActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u0001\u001dB\u0007¢\u0006\u0004\b;\u0010<J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\u000f\u001a\u00020\u0003H\u0014J\b\u0010\u0010\u001a\u00020\u0003H\u0014J\"\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0014H\u0014J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0019H\u0016R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020 0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002000,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010.R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002030,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010.R\u001a\u00107\u001a\b\u0012\u0004\u0012\u0002030,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010.R\u0016\u0010:\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006>"}, d2 = {"Lcom/tplink/iot/view/wss/AlexaAppLinkActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "sh", "rh", "", "linkedStatus", "qh", "initData", "initView", "uh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onRestart", "onStop", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "intent", "onNewIntent", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkAppType;", "a", "Lcom/tplink/iot/view/thirdpartlink/ThirdPartLinkAppType;", "appType", "Lcom/tplink/libtpnetwork/libwss/bean/LinkingInfoResult;", "b", "Lcom/tplink/libtpnetwork/libwss/bean/LinkingInfoResult;", "linkInfoResult", "Lcom/tplink/iot/databinding/ActivityAlexaBindBinding;", "c", "Lcom/tplink/iot/databinding/ActivityAlexaBindBinding;", "dataBinding", "Lcom/tplink/iot/viewmodel/thirdpartlink/ThirdPartLinkViewModel;", "d", "Lcom/tplink/iot/viewmodel/thirdpartlink/ThirdPartLinkViewModel;", "thirdPartLinkViewModel", "Landroidx/lifecycle/MutableLiveData;", "e", "Landroidx/lifecycle/MutableLiveData;", "linkInfoLiveData", "Landroid/graphics/drawable/Drawable;", "f", "linkAppDrawable", "", "g", "linkHint1", "i", "linkHint2", "k", "Z", "hasLinkReturnIntent", "<init>", "()V", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AlexaAppLinkActivity extends BaseActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ThirdPartLinkAppType appType;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private LinkingInfoResult linkInfoResult;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ActivityAlexaBindBinding dataBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ThirdPartLinkViewModel thirdPartLinkViewModel;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean hasLinkReturnIntent;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f57847o = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<LinkingInfoResult> linkInfoLiveData = new MutableLiveData<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Drawable> linkAppDrawable = new MutableLiveData<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> linkHint1 = new MutableLiveData<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<String> linkHint2 = new MutableLiveData<>();

    /* JADX INFO: compiled from: AlexaAppLinkActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57848a;

        static {
            int[] iArr = new int[ThirdPartLinkAppType.values().length];
            try {
                iArr[ThirdPartLinkAppType.KASA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ThirdPartLinkAppType.TAPO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f57848a = iArr;
        }
    }

    private final void initData() {
        Serializable serializableExtra = getIntent().getSerializableExtra("app_type");
        if (serializableExtra == null) {
            serializableExtra = ThirdPartLinkAppType.TAPO;
        }
        j.f(serializableExtra, "null cannot be cast to non-null type com.tplink.iot.view.thirdpartlink.ThirdPartLinkAppType");
        this.appType = (ThirdPartLinkAppType) serializableExtra;
        Serializable serializableExtra2 = getIntent().getSerializableExtra("link_info");
        if (serializableExtra2 != null) {
            this.linkInfoResult = (LinkingInfoResult) serializableExtra2;
        }
        this.thirdPartLinkViewModel = (ThirdPartLinkViewModel) new ViewModelProvider(this).get(ThirdPartLinkViewModel.class);
        MutableLiveData<Drawable> mutableLiveData = this.linkAppDrawable;
        cp.a aVar = cp.a.f74026a;
        ThirdPartLinkAppType thirdPartLinkAppType = this.appType;
        if (thirdPartLinkAppType == null) {
            j.y("appType");
            thirdPartLinkAppType = null;
        }
        mutableLiveData.setValue(aVar.a(this, thirdPartLinkAppType));
    }

    private final void initView() {
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_alexa_bind);
        j.g(contentView, "setContentView(this, R.layout.activity_alexa_bind)");
        ActivityAlexaBindBinding activityAlexaBindBinding = (ActivityAlexaBindBinding) contentView;
        this.dataBinding = activityAlexaBindBinding;
        ActivityAlexaBindBinding activityAlexaBindBinding2 = null;
        if (activityAlexaBindBinding == null) {
            j.y("dataBinding");
            activityAlexaBindBinding = null;
        }
        activityAlexaBindBinding.setLifecycleOwner(this);
        activityAlexaBindBinding.h(this.linkInfoLiveData);
        activityAlexaBindBinding.d(this.linkAppDrawable);
        activityAlexaBindBinding.e(this.linkHint1);
        activityAlexaBindBinding.f(this.linkHint2);
        setToolbarTitle(R.string.amazon_alexa);
        String string = getString(R.string.amazon_alexa_cannot_link_tips);
        j.g(string, "getString(R.string.amazon_alexa_cannot_link_tips)");
        ActivityAlexaBindBinding activityAlexaBindBinding3 = this.dataBinding;
        if (activityAlexaBindBinding3 == null) {
            j.y("dataBinding");
            activityAlexaBindBinding3 = null;
        }
        w0.g(activityAlexaBindBinding3.f25553d, string, string, ContextCompat.getColor(this, R.color.common_iot_purple), new w0.i() { // from class: com.tplink.iot.view.wss.e
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                AlexaAppLinkActivity.ph(this.f57872a);
            }
        });
        ActivityAlexaBindBinding activityAlexaBindBinding4 = this.dataBinding;
        if (activityAlexaBindBinding4 == null) {
            j.y("dataBinding");
            activityAlexaBindBinding4 = null;
        }
        activityAlexaBindBinding4.f25550a.setOnClickListener(this);
        ActivityAlexaBindBinding activityAlexaBindBinding5 = this.dataBinding;
        if (activityAlexaBindBinding5 == null) {
            j.y("dataBinding");
        } else {
            activityAlexaBindBinding2 = activityAlexaBindBinding5;
        }
        activityAlexaBindBinding2.f25551b.setOnClickListener(this);
        f0.w(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(AlexaAppLinkActivity this$0) {
        j.h(this$0, "this$0");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.tp-link.com/support/faq/2780/"));
        intent.addFlags(268435456);
        this$0.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qh(boolean z11) {
        ThirdPartLinkAppType thirdPartLinkAppType = this.appType;
        ThirdPartLinkViewModel thirdPartLinkViewModel = null;
        if (thirdPartLinkAppType == null) {
            j.y("appType");
            thirdPartLinkAppType = null;
        }
        int i11 = b.f57848a[thirdPartLinkAppType.ordinal()];
        if (i11 == 1) {
            this.linkHint1.setValue(getString(org.apache.commons.lang.b.d(Boolean.valueOf(z11)) ? m.i() ? R.string.alexa_linked_hint_kasa_for_kasa_app : R.string.alexa_linked_hint_kasa : m.i() ? R.string.alexa_unlinked_hint_kasa_for_kasa_app : R.string.alexa_unlinked_hint_kasa));
            this.linkHint2.setValue(getString(R.string.alexa_link_want_tapo));
        } else {
            if (i11 != 2) {
                return;
            }
            this.linkHint1.setValue(getString(org.apache.commons.lang.b.d(Boolean.valueOf(z11)) ? R.string.alexa_linked_hint_tapo : R.string.alexa_unlinked_hint_tapo));
            MutableLiveData<String> mutableLiveData = this.linkHint2;
            ThirdPartLinkViewModel thirdPartLinkViewModel2 = this.thirdPartLinkViewModel;
            if (thirdPartLinkViewModel2 == null) {
                j.y("thirdPartLinkViewModel");
            } else {
                thirdPartLinkViewModel = thirdPartLinkViewModel2;
            }
            mutableLiveData.setValue(thirdPartLinkViewModel.I() ? getString(R.string.alexa_link_want_kasa) : "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rh() {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).j(getString(R.string.wss_alexa_unlink_go_alexa_app_tips)).o(R.string.action_got_it, R.color.common_iot_main_blue, null).g(8, 8).setCancelable(false).c(false).create();
        j.g(tPMaterialDialogV2Create, "builder\n            .set…se)\n            .create()");
        tPMaterialDialogV2Create.show();
    }

    private final void sh() {
        TPMaterialDialogV2 tPMaterialDialogV2Create = new TPMaterialDialogV2.Builder(this).j(getString(R.string.unlink_third_party_tips)).l(R.string.common_cancel, R.color.common_iot_light_black, null).o(R.string.action_unlink, R.color.common_iot_red, new TPMaterialDialogV2.d() { // from class: com.tplink.iot.view.wss.f
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                AlexaAppLinkActivity.th(this.f57873a, view);
            }
        }).g(8, 8).setCancelable(false).c(false).create();
        j.g(tPMaterialDialogV2Create, "builder\n            .set…se)\n            .create()");
        tPMaterialDialogV2Create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void th(AlexaAppLinkActivity this$0, View view) {
        j.h(this$0, "this$0");
        ThirdPartLinkViewModel thirdPartLinkViewModel = this$0.thirdPartLinkViewModel;
        ThirdPartLinkAppType thirdPartLinkAppType = null;
        if (thirdPartLinkViewModel == null) {
            j.y("thirdPartLinkViewModel");
            thirdPartLinkViewModel = null;
        }
        ThirdPartLinkAppType thirdPartLinkAppType2 = this$0.appType;
        if (thirdPartLinkAppType2 == null) {
            j.y("appType");
        } else {
            thirdPartLinkAppType = thirdPartLinkAppType2;
        }
        thirdPartLinkViewModel.j0(thirdPartLinkAppType);
    }

    private final void uh() {
        ThirdPartLinkViewModel thirdPartLinkViewModel = this.thirdPartLinkViewModel;
        ThirdPartLinkViewModel thirdPartLinkViewModel2 = null;
        if (thirdPartLinkViewModel == null) {
            j.y("thirdPartLinkViewModel");
            thirdPartLinkViewModel = null;
        }
        MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> mutableLiveDataW = thirdPartLinkViewModel.W();
        final l<Map<ThirdPartLinkAppType, LinkingInfoResult>, pf0.j> lVar = new l<Map<ThirdPartLinkAppType, LinkingInfoResult>, pf0.j>() { // from class: com.tplink.iot.view.wss.AlexaAppLinkActivity$subscribeViewModel$1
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
                ThirdPartLinkAppType thirdPartLinkAppType = this.this$0.appType;
                if (thirdPartLinkAppType == null) {
                    j.y("appType");
                    thirdPartLinkAppType = null;
                }
                LinkingInfoResult linkingInfoResult = map.get(thirdPartLinkAppType);
                if (linkingInfoResult != null) {
                    AlexaAppLinkActivity alexaAppLinkActivity = this.this$0;
                    f0.j();
                    alexaAppLinkActivity.linkInfoLiveData.setValue(linkingInfoResult);
                    alexaAppLinkActivity.qh(linkingInfoResult.getLinkStatus());
                }
                this.this$0.setResult(-1);
            }
        };
        mutableLiveDataW.observe(this, new Observer() { // from class: com.tplink.iot.view.wss.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlexaAppLinkActivity.xh(lVar, obj);
            }
        });
        ThirdPartLinkViewModel thirdPartLinkViewModel3 = this.thirdPartLinkViewModel;
        if (thirdPartLinkViewModel3 == null) {
            j.y("thirdPartLinkViewModel");
            thirdPartLinkViewModel3 = null;
        }
        SingleLiveEvent<Boolean> singleLiveEventE0 = thirdPartLinkViewModel3.e0();
        final l<Boolean, pf0.j> lVar2 = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.wss.AlexaAppLinkActivity$subscribeViewModel$2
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
        singleLiveEventE0.observe(this, new Observer() { // from class: com.tplink.iot.view.wss.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlexaAppLinkActivity.yh(lVar2, obj);
            }
        });
        ThirdPartLinkViewModel thirdPartLinkViewModel4 = this.thirdPartLinkViewModel;
        if (thirdPartLinkViewModel4 == null) {
            j.y("thirdPartLinkViewModel");
            thirdPartLinkViewModel4 = null;
        }
        SingleLiveEvent<Boolean> singleLiveEventX = thirdPartLinkViewModel4.X();
        final l<Boolean, pf0.j> lVar3 = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.wss.AlexaAppLinkActivity$subscribeViewModel$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                this.this$0.hasLinkReturnIntent = false;
                j.g(it, "it");
                if (!it.booleanValue()) {
                    f0.A(this.this$0, R.string.general_failed);
                } else {
                    f0.O(this.this$0, R.string.wss_success, null);
                    this.this$0.setResult(-1, new Intent());
                }
            }
        };
        singleLiveEventX.observe(this, new Observer() { // from class: com.tplink.iot.view.wss.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlexaAppLinkActivity.vh(lVar3, obj);
            }
        });
        ThirdPartLinkViewModel thirdPartLinkViewModel5 = this.thirdPartLinkViewModel;
        if (thirdPartLinkViewModel5 == null) {
            j.y("thirdPartLinkViewModel");
        } else {
            thirdPartLinkViewModel2 = thirdPartLinkViewModel5;
        }
        SingleLiveEvent<Integer> singleLiveEventF0 = thirdPartLinkViewModel2.f0();
        final l<Integer, pf0.j> lVar4 = new l<Integer, pf0.j>() { // from class: com.tplink.iot.view.wss.AlexaAppLinkActivity$subscribeViewModel$4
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
                f0.j();
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (iIntValue == -2) {
                        this.this$0.rh();
                        return;
                    }
                    if (iIntValue == -1) {
                        f0.A(this.this$0, R.string.general_failed);
                    } else if (iIntValue != 1) {
                        f0.A(this.this$0, R.string.general_failed);
                    } else {
                        f0.O(this.this$0, R.string.wss_success, null);
                        this.this$0.setResult(-1);
                    }
                }
            }
        };
        singleLiveEventF0.observe(this, new Observer() { // from class: com.tplink.iot.view.wss.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AlexaAppLinkActivity.wh(lVar4, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yh(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1 && i11 == 111) {
            ThirdPartLinkViewModel thirdPartLinkViewModel = this.thirdPartLinkViewModel;
            if (thirdPartLinkViewModel == null) {
                j.y("thirdPartLinkViewModel");
                thirdPartLinkViewModel = null;
            }
            ThirdPartLinkAppType thirdPartLinkAppType = this.appType;
            if (thirdPartLinkAppType == null) {
                j.y("appType");
                thirdPartLinkAppType = null;
            }
            thirdPartLinkViewModel.i0(thirdPartLinkAppType);
            f0.O(this, R.string.wss_success, null);
            setResult(-1, new Intent());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        int id2 = v11.getId();
        if (id2 != R.id.btn_bottom) {
            if (id2 != R.id.btn_unbind) {
                return;
            }
            sh();
            return;
        }
        if (com.tplink.hellotp.util.a.a(this)) {
            LinkingInfoResult value = this.linkInfoLiveData.getValue();
            if (!TextUtils.isEmpty(value != null ? value.getAndroidUrl() : null)) {
                LinkingInfoResult value2 = this.linkInfoLiveData.getValue();
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(value2 != null ? value2.getAndroidUrl() : null)));
                return;
            }
        }
        Intent intent = new Intent(this, (Class<?>) AlexaWebLinkActivity.class);
        ThirdPartLinkAppType thirdPartLinkAppType = this.appType;
        if (thirdPartLinkAppType == null) {
            j.y("appType");
            thirdPartLinkAppType = null;
        }
        intent.putExtra("app_type", thirdPartLinkAppType);
        LinkingInfoResult value3 = this.linkInfoLiveData.getValue();
        intent.putExtra("link_url", value3 != null ? value3.getAuthorizationUrl() : null);
        startActivityForResult(intent, 111);
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        pf0.j jVar;
        super.onCreate(bundle);
        initData();
        initView();
        uh();
        LinkingInfoResult linkingInfoResult = this.linkInfoResult;
        ThirdPartLinkAppType thirdPartLinkAppType = null;
        if (linkingInfoResult != null) {
            ThirdPartLinkViewModel thirdPartLinkViewModel = this.thirdPartLinkViewModel;
            if (thirdPartLinkViewModel == null) {
                j.y("thirdPartLinkViewModel");
                thirdPartLinkViewModel = null;
            }
            MutableLiveData<Map<ThirdPartLinkAppType, LinkingInfoResult>> mutableLiveDataW = thirdPartLinkViewModel.W();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ThirdPartLinkAppType thirdPartLinkAppType2 = this.appType;
            if (thirdPartLinkAppType2 == null) {
                j.y("appType");
                thirdPartLinkAppType2 = null;
            }
            linkedHashMap.put(thirdPartLinkAppType2, linkingInfoResult);
            mutableLiveDataW.setValue(linkedHashMap);
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            ThirdPartLinkViewModel thirdPartLinkViewModel2 = this.thirdPartLinkViewModel;
            if (thirdPartLinkViewModel2 == null) {
                j.y("thirdPartLinkViewModel");
                thirdPartLinkViewModel2 = null;
            }
            ThirdPartLinkNetworkType thirdPartLinkNetworkType = ThirdPartLinkNetworkType.AMAZON;
            ThirdPartLinkAppType thirdPartLinkAppType3 = this.appType;
            if (thirdPartLinkAppType3 == null) {
                j.y("appType");
            } else {
                thirdPartLinkAppType = thirdPartLinkAppType3;
            }
            thirdPartLinkViewModel2.c0(thirdPartLinkNetworkType, thirdPartLinkAppType);
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        ThirdPartLinkAppType thirdPartLinkAppType = null;
        if (j.c(intent != null ? intent.getAction() : null, "android.intent.action.VIEW")) {
            this.hasLinkReturnIntent = true;
            ThirdPartLinkViewModel thirdPartLinkViewModel = this.thirdPartLinkViewModel;
            if (thirdPartLinkViewModel == null) {
                j.y("thirdPartLinkViewModel");
                thirdPartLinkViewModel = null;
            }
            ThirdPartLinkAppType thirdPartLinkAppType2 = this.appType;
            if (thirdPartLinkAppType2 == null) {
                j.y("appType");
            } else {
                thirdPartLinkAppType = thirdPartLinkAppType2;
            }
            thirdPartLinkViewModel.g0(thirdPartLinkAppType, intent.getData());
        }
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        if (this.hasLinkReturnIntent) {
            return;
        }
        ThirdPartLinkViewModel thirdPartLinkViewModel = this.thirdPartLinkViewModel;
        ThirdPartLinkAppType thirdPartLinkAppType = null;
        if (thirdPartLinkViewModel == null) {
            j.y("thirdPartLinkViewModel");
            thirdPartLinkViewModel = null;
        }
        ThirdPartLinkNetworkType thirdPartLinkNetworkType = ThirdPartLinkNetworkType.AMAZON;
        ThirdPartLinkAppType thirdPartLinkAppType2 = this.appType;
        if (thirdPartLinkAppType2 == null) {
            j.y("appType");
        } else {
            thirdPartLinkAppType = thirdPartLinkAppType2;
        }
        thirdPartLinkViewModel.c0(thirdPartLinkNetworkType, thirdPartLinkAppType);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (f0.o()) {
            f0.j();
        }
    }
}
