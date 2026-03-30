package com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.ui.CustomTypefaceSpan;
import com.tplink.hellotp.ui.o;
import com.tplink.iot.databinding.FragmentWifiSwitchInstallGuideCommonKasaStyleBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.StringsKt__StringsKt;
import ux.WiFiSwitchInstallGuideKasaViewData;

/* JADX INFO: compiled from: WifiSwitchInstallGuideKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallIdentifyLineAndLoadKasaStyleFragment;", "Lcom/tplink/iot/view/quicksetup/wifiswitch/installguide/pages/WiFiSwitchInstallGuideCommonKasaStyleFragment;", "Lpf0/j;", "td", "initView", "Lux/a;", "yd", "()Lux/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class WiFiSwitchInstallIdentifyLineAndLoadKasaStyleFragment extends WiFiSwitchInstallGuideCommonKasaStyleFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56848q = new LinkedHashMap();

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56848q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        String string = getString(R.string.hs220_qig_line_wires_highlighted);
        j.g(string, "getString(R.string.hs220…g_line_wires_highlighted)");
        String string2 = getString(R.string.hs220_qig_load_wires_highlighted);
        j.g(string2, "getString(R.string.hs220…g_load_wires_highlighted)");
        String string3 = getString(R.string.hs220_qig_identity_line_load_detail, string, string2);
        j.g(string3, "getString(R.string.hs220…             formatData2)");
        int color = ContextCompat.getColor(requireContext(), R.color.text_body);
        int iQ = StringsKt__StringsKt.Q(string3, string, 0, false, 6, null);
        int length = string.length() + iQ;
        int iQ2 = StringsKt__StringsKt.Q(string3, string2, 0, false, 6, null);
        int length2 = string2.length() + iQ2;
        SpannableString spannableString = new SpannableString(string3);
        spannableString.setSpan(new ForegroundColorSpan(color), iQ, length, 33);
        spannableString.setSpan(new ForegroundColorSpan(color), iQ2, length2, 33);
        Typeface typefaceA = o.a(getContext(), "Roboto/Roboto-Medium.ttf");
        CustomTypefaceSpan customTypefaceSpan = new CustomTypefaceSpan("", typefaceA);
        customTypefaceSpan.c("Roboto/Roboto-Medium.ttf");
        spannableString.setSpan(customTypefaceSpan, iQ, length, 33);
        CustomTypefaceSpan customTypefaceSpan2 = new CustomTypefaceSpan("", typefaceA);
        customTypefaceSpan2.c("Roboto/Roboto-Medium.ttf");
        spannableString.setSpan(customTypefaceSpan2, iQ2, length2, 33);
        ((FragmentWifiSwitchInstallGuideCommonKasaStyleBinding) getMBinding()).f36082i.setText(spannableString);
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment, com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment
    public void td() {
        BasePageFragment.Vc(this, WiFiSwitchLabelWiresKasaStyleFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.wifiswitch.installguide.pages.WiFiSwitchInstallGuideCommonKasaStyleFragment
    @SuppressLint({"ResourceType"})
    /* JADX INFO: renamed from: yd */
    protected WiFiSwitchInstallGuideKasaViewData getMViewData() {
        return new WiFiSwitchInstallGuideKasaViewData(R.string.hs220_qig_identity_line_load, R.string.hs220_qig_identity_line_load_detail, R.string.hs220_qig_wires_identified, null, null, "svg/wireinguide/dimmer/wsd_10_2.svg", null, 88, null);
    }
}
