package com.tplink.iot.view.quicksetup.camera.installguide.pages;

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
import com.tplink.iot.view.quicksetup.camera.installguide.viewmodel.CameraInstallGuideViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kx.CameraInstallGuideViewData;

/* JADX INFO: compiled from: CameraInstallGuideFragments.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/view/quicksetup/camera/installguide/pages/CameraC500WaysSelectFragment;", "Lcom/tplink/iot/view/quicksetup/camera/installguide/pages/CameraInstallGuideCommonFragment;", "Lpf0/j;", "initView", "jd", "Lkx/a;", "td", "()Lkx/a;", "mViewData", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraC500WaysSelectFragment extends CameraInstallGuideCommonFragment {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f56130q = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(int i11, CameraC500WaysSelectFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i11 == 1) {
            this$0.gd().f0(1);
            this$0.gd().R().postValue(1);
        } else if (i11 == 2) {
            this$0.gd().f0(2);
            this$0.gd().R().postValue(2);
        } else {
            if (i11 != 3) {
                return;
            }
            this$0.gd().f0(3);
            this$0.gd().R().postValue(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56130q.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void initView() {
        super.initView();
        for (final int i11 = 1; i11 < 4; i11++) {
            View viewInflate = View.inflate(getContext(), R.layout.fragment_camera_install_guide_select_item_layout, null);
            final ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_check_status);
            TextView textView = (TextView) viewInflate.findViewById(R.id.tv_title);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_content);
            ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.iv_content);
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.quicksetup.camera.installguide.pages.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CameraC500WaysSelectFragment.Cd(i11, this, view);
                }
            });
            MutableLiveData<Integer> mutableLiveDataR = gd().R();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            final yf0.l<Integer, pf0.j> lVar = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraC500WaysSelectFragment.initView.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    if (num != null && num.intValue() == 1) {
                        int i12 = i11;
                        if (i12 == 1) {
                            ImageView imageView3 = imageView;
                            Context context = this.getContext();
                            imageView3.setBackground(context != null ? ContextCompat.getDrawable(context, R.drawable.ic_radio_checked) : null);
                            return;
                        } else if (i12 == 2) {
                            ImageView imageView4 = imageView;
                            Context context2 = this.getContext();
                            imageView4.setBackground(context2 != null ? ContextCompat.getDrawable(context2, R.drawable.ic_radio_unchecked) : null);
                            return;
                        } else {
                            if (i12 != 3) {
                                return;
                            }
                            ImageView imageView5 = imageView;
                            Context context3 = this.getContext();
                            imageView5.setBackground(context3 != null ? ContextCompat.getDrawable(context3, R.drawable.ic_radio_unchecked) : null);
                            return;
                        }
                    }
                    if (num != null && num.intValue() == 2) {
                        int i13 = i11;
                        if (i13 == 1) {
                            ImageView imageView6 = imageView;
                            Context context4 = this.getContext();
                            imageView6.setBackground(context4 != null ? ContextCompat.getDrawable(context4, R.drawable.ic_radio_unchecked) : null);
                            return;
                        } else if (i13 == 2) {
                            ImageView imageView7 = imageView;
                            Context context5 = this.getContext();
                            imageView7.setBackground(context5 != null ? ContextCompat.getDrawable(context5, R.drawable.ic_radio_checked) : null);
                            return;
                        } else {
                            if (i13 != 3) {
                                return;
                            }
                            ImageView imageView8 = imageView;
                            Context context6 = this.getContext();
                            imageView8.setBackground(context6 != null ? ContextCompat.getDrawable(context6, R.drawable.ic_radio_unchecked) : null);
                            return;
                        }
                    }
                    if (num != null && num.intValue() == 3) {
                        int i14 = i11;
                        if (i14 == 1) {
                            ImageView imageView9 = imageView;
                            Context context7 = this.getContext();
                            imageView9.setBackground(context7 != null ? ContextCompat.getDrawable(context7, R.drawable.ic_radio_unchecked) : null);
                        } else if (i14 == 2) {
                            ImageView imageView10 = imageView;
                            Context context8 = this.getContext();
                            imageView10.setBackground(context8 != null ? ContextCompat.getDrawable(context8, R.drawable.ic_radio_unchecked) : null);
                        } else {
                            if (i14 != 3) {
                                return;
                            }
                            ImageView imageView11 = imageView;
                            Context context9 = this.getContext();
                            imageView11.setBackground(context9 != null ? ContextCompat.getDrawable(context9, R.drawable.ic_radio_checked) : null);
                        }
                    }
                }
            };
            mutableLiveDataR.observe(fragmentActivityRequireActivity, new Observer() { // from class: com.tplink.iot.view.quicksetup.camera.installguide.pages.b
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CameraC500WaysSelectFragment.Dd(lVar, obj);
                }
            });
            CameraInstallGuideViewModel cameraInstallGuideViewModelGd = gd();
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity2, "requireActivity()");
            textView.setText(cameraInstallGuideViewModelGd.K(i11, fragmentActivityRequireActivity2));
            textView2.setVisibility(8);
            imageView2.setImageResource(gd().L(i11));
            ((FragmentCameraInstallGuideCommonBinding) getMBinding()).f31736r.addView(viewInflate);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment
    public void jd() {
        BasePageFragment.Vc(this, CameraMountToTheWallFragment.class, null, 2, null);
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment, com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideBaseFragment, com.tplink.iot.devicecommon.view.pager.BasePageFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.quicksetup.camera.installguide.pages.CameraInstallGuideCommonFragment
    /* JADX INFO: renamed from: td */
    protected CameraInstallGuideViewData getMViewData() {
        return new CameraInstallGuideViewData(R.string.onboarding_sub_camera_doorbell_install_mounting_option_title, null, null, R.string.common_next, null, null, 54, null);
    }
}
