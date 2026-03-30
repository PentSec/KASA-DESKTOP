package com.tplink.iot.view.quicksetup.camera.c720installguide.pages;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.databinding.FragmentCameraInstallGuideCommonBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.iot.view.quicksetup.camera.c720installguide.viewmodel.CameraC720InstallGuideViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.PointTextView;
import java.util.LinkedHashMap;
import java.util.Map;
import jx.CameraC720InstallGuideViewData;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraC720InstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720SafetyNoticeFragment;", "Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720InstallGuideCommonFragment;", "Lpf0/j;", "initView", "pd", "Ljx/a;", "yd", "()Ljx/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraC720SafetyNoticeFragment extends CameraC720InstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56102q = new LinkedHashMap();

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56102q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        Drawable drawable = ContextCompat.getDrawable(requireActivity(), 2131236119);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        }
        k kVar = drawable != null ? new k(drawable) : null;
        SpannableString spannableString = new SpannableString("1");
        spannableString.setSpan(kVar, 0, spannableString.length(), 17);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).B.setText(spannableString);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).B.append(requireActivity().getString(R.string.camera_before_install_safety_title));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = com.tplink.iot.Utils.j.a(requireActivity(), 8.0f);
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31732k.setLayoutParams(layoutParams);
        TextView textView = new TextView(requireActivity());
        textView.setText(R.string.camera_before_install_safety_content_start);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.bottomMargin = com.tplink.iot.Utils.j.a(requireActivity(), 12.0f);
        layoutParams2.setMarginStart(com.tplink.iot.Utils.j.a(requireActivity(), 24.0f));
        layoutParams2.setMarginEnd(com.tplink.iot.Utils.j.a(requireActivity(), 24.0f));
        textView.setLayoutParams(layoutParams2);
        textView.setTextSize(14.0f);
        Context context = getContext();
        if (context != null) {
            textView.setTextColor(ContextCompat.getColor(context, R.color.common_iot_light_black));
        }
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(textView);
        for (int i11 = 1; i11 < 4; i11++) {
            PointTextView pointTextView = new PointTextView(requireActivity());
            CameraC720InstallGuideViewModel cameraC720InstallGuideViewModelGd = gd();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            pointTextView.setContent(cameraC720InstallGuideViewModelGd.K(i11, fragmentActivityRequireActivity));
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.bottomMargin = com.tplink.iot.Utils.j.a(requireActivity(), 12.0f);
            layoutParams3.setMarginStart(com.tplink.iot.Utils.j.a(requireActivity(), 24.0f));
            layoutParams3.setMarginEnd(com.tplink.iot.Utils.j.a(requireActivity(), 24.0f));
            pointTextView.setLayoutParams(layoutParams3);
            ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(pointTextView);
        }
        TextView textView2 = new TextView(requireActivity());
        textView2.setText(R.string.camera_before_install_safety_content_end);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.bottomMargin = com.tplink.iot.Utils.j.a(requireActivity(), 12.0f);
        layoutParams4.setMarginStart(com.tplink.iot.Utils.j.a(requireActivity(), 24.0f));
        layoutParams4.setMarginEnd(com.tplink.iot.Utils.j.a(requireActivity(), 24.0f));
        textView2.setLayoutParams(layoutParams4);
        textView2.setTextSize(14.0f);
        Context context2 = getContext();
        if (context2 != null) {
            textView2.setTextColor(ContextCompat.getColor(context2, R.color.camera_live_toolbar));
        }
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(textView2);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    public void pd() {
        BasePageFragment.Vc(this, CameraC720PositionGuideFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    /* JADX INFO: renamed from: yd */
    protected CameraC720InstallGuideViewData getMViewData() {
        return new CameraC720InstallGuideViewData(R.string.camera_before_install_safety_title, null, Integer.valueOf(R.mipmap.safety_explain_image), R.string.get_started, null, null, 50, null);
    }
}
