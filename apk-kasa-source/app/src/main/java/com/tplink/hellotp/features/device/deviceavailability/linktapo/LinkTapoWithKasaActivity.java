package com.tplink.hellotp.features.device.deviceavailability.linktapo;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.View;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.databinding.ActivityLinkTapoWithKasaBinding;
import com.tplink.hellotp.features.device.deviceavailability.linktapo.LinkTapoWithKasaActivity;
import com.tplink.hellotp.ui.web.WebViewerActivity;
import com.tplink.libbaseui.base.core.BaseActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import u7.p;

/* JADX INFO: compiled from: LinkTapoWithKasaActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0012\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/tplink/hellotp/features/device/deviceavailability/linktapo/LinkTapoWithKasaActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lpf0/j;", "initView", "jh", "ih", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Lcom/tplink/hellotp/databinding/ActivityLinkTapoWithKasaBinding;", "a", "Lcom/tplink/hellotp/databinding/ActivityLinkTapoWithKasaBinding;", "mBinding", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LinkTapoWithKasaActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ActivityLinkTapoWithKasaBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f14766b = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gh(LinkTapoWithKasaActivity this$0, View view) {
        j.h(this$0, "this$0");
        this$0.ih();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hh(LinkTapoWithKasaActivity this$0, View view) {
        j.h(this$0, "this$0");
        WebViewerActivity.qh(this$0, "https://www.tapo.com");
    }

    private final void ih() {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://download-app.tp-link.com/tapo"));
        intent.addCategory("android.intent.category.BROWSABLE");
        startActivity(intent);
    }

    private final void initView() {
        jh();
        ActivityLinkTapoWithKasaBinding activityLinkTapoWithKasaBinding = this.mBinding;
        ActivityLinkTapoWithKasaBinding activityLinkTapoWithKasaBinding2 = null;
        if (activityLinkTapoWithKasaBinding == null) {
            j.y("mBinding");
            activityLinkTapoWithKasaBinding = null;
        }
        activityLinkTapoWithKasaBinding.f10831a.setOnClickListener(new View.OnClickListener() { // from class: pd.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkTapoWithKasaActivity.gh(this.f86458a, view);
            }
        });
        ActivityLinkTapoWithKasaBinding activityLinkTapoWithKasaBinding3 = this.mBinding;
        if (activityLinkTapoWithKasaBinding3 == null) {
            j.y("mBinding");
        } else {
            activityLinkTapoWithKasaBinding2 = activityLinkTapoWithKasaBinding3;
        }
        activityLinkTapoWithKasaBinding2.f10834d.setOnClickListener(new View.OnClickListener() { // from class: pd.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkTapoWithKasaActivity.hh(this.f86459a, view);
            }
        });
    }

    private final void jh() {
        try {
            String string = getString(p.tip2_link_tapo_with_kasa_highlight);
            j.g(string, "getString(R.string.tip2_…tapo_with_kasa_highlight)");
            String string2 = getString(p.tip2_link_tapo_with_kasa);
            j.g(string2, "getString(R.string.tip2_link_tapo_with_kasa)");
            int iQ = StringsKt__StringsKt.Q(string2, string, 0, false, 6, null);
            int length = string.length() + iQ;
            SpannableString spannableString = new SpannableString(string2);
            boolean z11 = false;
            if (iQ >= 0 && iQ < length) {
                z11 = true;
            }
            if (z11) {
                spannableString.setSpan(new StyleSpan(1), iQ, length, 33);
            }
            ActivityLinkTapoWithKasaBinding activityLinkTapoWithKasaBinding = this.mBinding;
            if (activityLinkTapoWithKasaBinding == null) {
                j.y("mBinding");
                activityLinkTapoWithKasaBinding = null;
            }
            activityLinkTapoWithKasaBinding.f10832b.setContent(spannableString);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, u7.j.activity_link_tapo_with_kasa);
        j.g(contentView, "setContentView(this, R.l…vity_link_tapo_with_kasa)");
        this.mBinding = (ActivityLinkTapoWithKasaBinding) contentView;
        initView();
    }
}
