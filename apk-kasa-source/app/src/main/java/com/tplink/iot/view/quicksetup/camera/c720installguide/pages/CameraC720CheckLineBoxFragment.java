package com.tplink.iot.view.quicksetup.camera.c720installguide.pages;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.databinding.FragmentCameraInstallGuideCommonBinding;
import com.tplink.iot.devicecommon.view.pager.BasePageFragment;
import com.tplink.iot.view.quicksetup.camera.c720installguide.viewmodel.CameraC720InstallGuideViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import jx.CameraC720InstallGuideViewData;
import kotlin.Metadata;
import yf0.l;

/* JADX INFO: compiled from: CameraC720InstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016R\u0014\u0010\n\u001a\u00020\u00078TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720CheckLineBoxFragment;", "Lcom/tplink/iot/view/quicksetup/camera/c720installguide/pages/CameraC720InstallGuideCommonFragment;", "Lpf0/j;", "initView", "pd", "sd", "ud", "Ljx/a;", "yd", "()Ljx/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraC720CheckLineBoxFragment extends CameraC720InstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56087q = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(int i11, CameraC720CheckLineBoxFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i11 == 1) {
            this$0.gd().P(true);
            this$0.gd().H().postValue(Boolean.TRUE);
        } else {
            if (i11 != 2) {
                return;
            }
            this$0.gd().P(false);
            this$0.gd().H().postValue(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gd(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56087q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        ((FragmentCameraInstallGuideCommonBinding) getMBinding()).A.setPaintFlags(8);
        for (final int i11 = 1; i11 < 3; i11++) {
            View viewInflate = View.inflate(getContext(), R.layout.fragment_camera_install_guide_select_item_layout, null);
            final ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_check_status);
            TextView textView = (TextView) viewInflate.findViewById(R.id.tv_title);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_content);
            ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.iv_content);
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.quicksetup.camera.c720installguide.pages.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CameraC720CheckLineBoxFragment.Ed(i11, this, view);
                }
            });
            MutableLiveData<Boolean> mutableLiveDataH = gd().H();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            final l<Boolean, pf0.j> lVar = new l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720CheckLineBoxFragment.initView.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    kotlin.jvm.internal.j.g(it, "it");
                    if (it.booleanValue()) {
                        int i12 = i11;
                        if (i12 == 1) {
                            ImageView imageView3 = imageView;
                            Context context = this.getContext();
                            imageView3.setBackground(context != null ? ContextCompat.getDrawable(context, R.drawable.ic_radio_checked) : null);
                            return;
                        } else {
                            if (i12 == 2) {
                                ImageView imageView4 = imageView;
                                Context context2 = this.getContext();
                                imageView4.setBackground(context2 != null ? ContextCompat.getDrawable(context2, R.drawable.ic_radio_unchecked) : null);
                                return;
                            }
                            return;
                        }
                    }
                    int i13 = i11;
                    if (i13 == 1) {
                        ImageView imageView5 = imageView;
                        Context context3 = this.getContext();
                        imageView5.setBackground(context3 != null ? ContextCompat.getDrawable(context3, R.drawable.ic_radio_unchecked) : null);
                    } else if (i13 == 2) {
                        ImageView imageView6 = imageView;
                        Context context4 = this.getContext();
                        imageView6.setBackground(context4 != null ? ContextCompat.getDrawable(context4, R.drawable.ic_radio_checked) : null);
                    }
                }
            };
            mutableLiveDataH.observe(fragmentActivityRequireActivity, new Observer() { // from class: com.tplink.iot.view.quicksetup.camera.c720installguide.pages.b
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CameraC720CheckLineBoxFragment.Gd(lVar, obj);
                }
            });
            CameraC720InstallGuideViewModel cameraC720InstallGuideViewModelGd = gd();
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity2, "requireActivity()");
            textView.setText(cameraC720InstallGuideViewModelGd.q(i11, fragmentActivityRequireActivity2));
            CameraC720InstallGuideViewModel cameraC720InstallGuideViewModelGd2 = gd();
            FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity3, "requireActivity()");
            textView2.setText(cameraC720InstallGuideViewModelGd2.p(i11, fragmentActivityRequireActivity3));
            imageView2.setImageResource(gd().o(i11));
            ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    public void pd() {
        if (gd().getMHasLinesBox()) {
            BasePageFragment.Vc(this, CameraC720WaysSelectFragment.class, null, 2, null);
        } else {
            BasePageFragment.Vc(this, CameraC720WaysSelectFragment.class, null, 2, null);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    public void sd() {
        BasePageFragment.Vc(this, CameraC720DoubleCheckFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    public void ud() {
        BasePageFragment.Vc(this, CameraC720MissingSafetyFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.c720installguide.pages.CameraC720InstallGuideCommonFragment
    /* JADX INFO: renamed from: yd */
    protected CameraC720InstallGuideViewData getMViewData() {
        return new CameraC720InstallGuideViewData(R.string.onboarding_sub_camera_install_installation_option_title, null, null, R.string.common_next, null, Integer.valueOf(R.string.camera_before_install_check_line_box_third_tv), 22, null);
    }
}
