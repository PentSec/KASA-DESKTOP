package com.tplink.iot.view.ipcamera.play;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.Observable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.ViewModelProviders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.view.ipcamera.play.OperationShellFragment;
import com.tplink.iot.view.ipcamera.sound.QuickResponseFragment;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;

/* JADX INFO: compiled from: OperationShellFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b+\u0010,J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J&\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R$\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u0016j\b\u0012\u0004\u0012\u00020\u0017`\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR$\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020 0\u0016j\b\u0012\u0004\u0012\u00020 `\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/tplink/iot/view/ipcamera/play/OperationShellFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Lpf0/j;", "qd", "Landroid/os/Bundle;", "args", "kd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "savedInstanceState", "Landroid/view/View;", "onCreateView", "Lnet/lucode/hackware/magicindicator/MagicIndicator;", "c", "Lnet/lucode/hackware/magicindicator/MagicIndicator;", "magicIndicator", "Lcom/tplink/iot/view/ipcamera/play/EasyViewPager;", "d", "Lcom/tplink/iot/view/ipcamera/play/EasyViewPager;", "viewPager", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "Lkotlin/collections/ArrayList;", "e", "Ljava/util/ArrayList;", "fragments", "Landroidx/fragment/app/FragmentPagerAdapter;", "f", "Landroidx/fragment/app/FragmentPagerAdapter;", "adapter", "", "g", "titles", "", "i", "Z", PreviewAudio.AUDIO_ENABLE, "Lcom/tplink/iot/viewmodel/ipcamera/play/VideoPlayViewModel;", "k", "Lcom/tplink/iot/viewmodel/ipcamera/play/VideoPlayViewModel;", "videoPlayViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class OperationShellFragment extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private MagicIndicator magicIndicator;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private EasyViewPager viewPager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private FragmentPagerAdapter adapter;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private VideoPlayViewModel videoPlayViewModel;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f52302o = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<Fragment> fragments = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<String> titles = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean enable = true;

    /* JADX INFO: compiled from: OperationShellFragment.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\u0012\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/view/ipcamera/play/OperationShellFragment$a", "Lpg0/a;", "Landroid/content/Context;", "context", "", FirebaseAnalytics.Param.INDEX, "Lpg0/d;", "c", "a", "Lpg0/c;", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends pg0.a {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void j(OperationShellFragment this$0, int i11, View view) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            if (this$0.enable) {
                EasyViewPager easyViewPager = this$0.viewPager;
                if (easyViewPager == null) {
                    kotlin.jvm.internal.j.y("viewPager");
                    easyViewPager = null;
                }
                easyViewPager.setCurrentItem(i11);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k(OperationShellFragment this$0, int i11, View view) {
            kotlin.jvm.internal.j.h(this$0, "this$0");
            if (this$0.enable) {
                EasyViewPager easyViewPager = this$0.viewPager;
                if (easyViewPager == null) {
                    kotlin.jvm.internal.j.y("viewPager");
                    easyViewPager = null;
                }
                easyViewPager.setCurrentItem(i11);
            }
        }

        @Override // pg0.a
        public int a() {
            return OperationShellFragment.this.fragments.size();
        }

        @Override // pg0.a
        public pg0.c b(Context context) {
            LinePagerIndicator linePagerIndicator = new LinePagerIndicator(OperationShellFragment.this.getContext());
            linePagerIndicator.setMode(2);
            linePagerIndicator.setColors(Integer.valueOf(Color.parseColor("#FF66B3FF")));
            linePagerIndicator.setLineWidth(wb0.a.a(linePagerIndicator.getContext(), 20.0f));
            linePagerIndicator.setRoundRadius(wb0.a.a(linePagerIndicator.getContext(), 0.5f));
            return linePagerIndicator;
        }

        @Override // pg0.a
        public pg0.d c(Context context, final int index) {
            if (!(OperationShellFragment.this.fragments.get(index) instanceof CloudTerracePanoramicFragment)) {
                ColorTransitionPagerTitleView colorTransitionPagerTitleView = new ColorTransitionPagerTitleView(context);
                colorTransitionPagerTitleView.setNormalColor(Color.parseColor("#66666666"));
                colorTransitionPagerTitleView.setSelectedColor(Color.parseColor("#FF66B3FF"));
                colorTransitionPagerTitleView.setText((CharSequence) OperationShellFragment.this.titles.get(index));
                colorTransitionPagerTitleView.setTextSize(15.0f);
                final OperationShellFragment operationShellFragment = OperationShellFragment.this;
                colorTransitionPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.f2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        OperationShellFragment.a.k(operationShellFragment, index, view);
                    }
                });
                return colorTransitionPagerTitleView;
            }
            CommonPagerTitleView commonPagerTitleView = new CommonPagerTitleView(context);
            CustomPagerTitle customPagerTitle = new CustomPagerTitle(context);
            customPagerTitle.setNormalColor(Color.parseColor("#66666666"));
            customPagerTitle.setSelectedColor(Color.parseColor("#FF66B3FF"));
            commonPagerTitleView.setOnPagerTitleChangeListener(customPagerTitle);
            commonPagerTitleView.setContentView(customPagerTitle);
            final OperationShellFragment operationShellFragment2 = OperationShellFragment.this;
            commonPagerTitleView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.e2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OperationShellFragment.a.j(operationShellFragment2, index, view);
                }
            });
            return commonPagerTitleView;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void kd(Bundle bundle) {
        if (bundle != null) {
            String string = bundle.getString("first_operation_fragment_tag");
            if (string != null) {
                switch (string.hashCode()) {
                    case -1582446178:
                        if (string.equals("QuickResponseFragment")) {
                            this.titles.add(getString(R.string.quick_response));
                            this.fragments.add(new QuickResponseFragment());
                        }
                        break;
                    case -989769983:
                        if (string.equals("VideoPlay.VoiceCallFragment")) {
                            this.titles.add(getString(R.string.video_control_voice_call));
                            this.fragments.add(new VoiceCallFragment());
                        }
                        break;
                    case -662580069:
                        if (string.equals("VideoPlay.TalkFragment")) {
                            this.titles.add(getString(R.string.video_control_talk));
                            this.fragments.add(new TalkFragment());
                        }
                        break;
                    case 723559217:
                        if (string.equals("VideoPlay.CloudTerraceControlFragment")) {
                            this.titles.add(getString(R.string.cloud_terrace_control_pan));
                            ArrayList<Fragment> arrayList = this.fragments;
                            CloudTerraceControlFragment cloudTerraceControlFragment = new CloudTerraceControlFragment();
                            Bundle bundle2 = new Bundle();
                            bundle2.putBoolean("cloud_terrace_feature_visible", true);
                            cloudTerraceControlFragment.setArguments(bundle2);
                            arrayList.add(cloudTerraceControlFragment);
                        }
                        break;
                }
            }
            String string2 = bundle.getString("second_operation_fragment_tag");
            if (string2 != null) {
                int iHashCode = string2.hashCode();
                if (iHashCode != 723559217) {
                    if (iHashCode == 768612715 && string2.equals("VideoPlay.CloudTerracePresetFragment")) {
                        this.titles.add(getString(R.string.cloud_terrace_control_mark_v2));
                        this.fragments.add(new CloudTerracePresetFragment());
                    }
                } else if (string2.equals("VideoPlay.CloudTerraceControlFragment")) {
                    this.titles.add(getString(R.string.cloud_terrace_control_pan));
                    this.fragments.add(new CloudTerraceControlFragment());
                }
            }
            String string3 = bundle.getString("third_operation_fragment_tag");
            if (string3 != null && string3.hashCode() == 1523688794 && string3.equals("VideoPlay.CloudTerracePanoramicFragment")) {
                this.titles.add(getString(R.string.panorama_label_text));
                this.fragments.add(new CloudTerracePanoramicFragment());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(OperationShellFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        VideoPlayViewModel videoPlayViewModel = this$0.videoPlayViewModel;
        VideoPlayViewModel videoPlayViewModel2 = null;
        if (videoPlayViewModel == null) {
            kotlin.jvm.internal.j.y("videoPlayViewModel");
            videoPlayViewModel = null;
        }
        if (videoPlayViewModel.f59435p0.get()) {
            this$0.qd();
            return;
        }
        VideoPlayViewModel videoPlayViewModel3 = this$0.videoPlayViewModel;
        if (videoPlayViewModel3 == null) {
            kotlin.jvm.internal.j.y("videoPlayViewModel");
        } else {
            videoPlayViewModel2 = videoPlayViewModel3;
        }
        videoPlayViewModel2.g0("VideoPlay.VideoControlPanelFragment");
    }

    private final void qd() {
        new UniversalDialog.a().r(getString(R.string.panorama_loading_to_stop_exit)).v(getString(R.string.panorama_stop_panorama)).t(getString(R.string.common_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.play.d2
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                OperationShellFragment.rd(this.f52521a);
            }
        }).m().show(getParentFragmentManager(), "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(OperationShellFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        VideoPlayViewModel videoPlayViewModel = this$0.videoPlayViewModel;
        if (videoPlayViewModel == null) {
            kotlin.jvm.internal.j.y("videoPlayViewModel");
            videoPlayViewModel = null;
        }
        videoPlayViewModel.g0("VideoPlay.VideoControlPanelFragment");
    }

    public void _$_clearFindViewByIdCache() {
        this.f52302o.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        kd(getArguments());
        View viewInflate = inflater.inflate(R.layout.fragment_operation_shell, container, false);
        ArrayList<Fragment> arrayList = this.fragments;
        ArrayList<String> arrayList2 = this.titles;
        FragmentManager childFragmentManager = getChildFragmentManager();
        kotlin.jvm.internal.j.g(childFragmentManager, "childFragmentManager");
        this.adapter = new g2(arrayList, arrayList2, childFragmentManager);
        EasyViewPager easyViewPager = (EasyViewPager) viewInflate.findViewById(oo.a.view_pager);
        kotlin.jvm.internal.j.g(easyViewPager, "rootView.view_pager");
        this.viewPager = easyViewPager;
        VideoPlayViewModel videoPlayViewModel = null;
        if (easyViewPager == null) {
            kotlin.jvm.internal.j.y("viewPager");
            easyViewPager = null;
        }
        FragmentPagerAdapter fragmentPagerAdapter = this.adapter;
        if (fragmentPagerAdapter == null) {
            kotlin.jvm.internal.j.y("adapter");
            fragmentPagerAdapter = null;
        }
        easyViewPager.setAdapter(fragmentPagerAdapter);
        MagicIndicator magicIndicator = (MagicIndicator) viewInflate.findViewById(oo.a.magic_indicator);
        kotlin.jvm.internal.j.g(magicIndicator, "rootView.magic_indicator");
        this.magicIndicator = magicIndicator;
        CommonNavigator commonNavigator = new CommonNavigator(getContext());
        commonNavigator.setAdapter(new a());
        MagicIndicator magicIndicator2 = this.magicIndicator;
        if (magicIndicator2 == null) {
            kotlin.jvm.internal.j.y("magicIndicator");
            magicIndicator2 = null;
        }
        magicIndicator2.setNavigator(commonNavigator);
        commonNavigator.setAdjustMode(this.titles.size() > 1);
        MagicIndicator magicIndicator3 = this.magicIndicator;
        if (magicIndicator3 == null) {
            kotlin.jvm.internal.j.y("magicIndicator");
            magicIndicator3 = null;
        }
        EasyViewPager easyViewPager2 = this.viewPager;
        if (easyViewPager2 == null) {
            kotlin.jvm.internal.j.y("viewPager");
            easyViewPager2 = null;
        }
        mg0.e.a(magicIndicator3, easyViewPager2);
        this.videoPlayViewModel = (VideoPlayViewModel) ViewModelProviders.of(requireActivity()).get(VideoPlayViewModel.class);
        ((ImageView) viewInflate.findViewById(oo.a.back_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.play.c2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OperationShellFragment.pd(this.f52512a, view);
            }
        });
        VideoPlayViewModel videoPlayViewModel2 = this.videoPlayViewModel;
        if (videoPlayViewModel2 == null) {
            kotlin.jvm.internal.j.y("videoPlayViewModel");
        } else {
            videoPlayViewModel = videoPlayViewModel2;
        }
        videoPlayViewModel.f59435p0.addOnPropertyChangedCallback(new Observable.OnPropertyChangedCallback() { // from class: com.tplink.iot.view.ipcamera.play.OperationShellFragment.onCreateView.3
            @Override // androidx.databinding.Observable.OnPropertyChangedCallback
            public void onPropertyChanged(Observable observable, int i11) {
                OperationShellFragment operationShellFragment = OperationShellFragment.this;
                VideoPlayViewModel videoPlayViewModel3 = operationShellFragment.videoPlayViewModel;
                EasyViewPager easyViewPager3 = null;
                if (videoPlayViewModel3 == null) {
                    kotlin.jvm.internal.j.y("videoPlayViewModel");
                    videoPlayViewModel3 = null;
                }
                operationShellFragment.enable = !videoPlayViewModel3.f59435p0.get();
                EasyViewPager easyViewPager4 = OperationShellFragment.this.viewPager;
                if (easyViewPager4 == null) {
                    kotlin.jvm.internal.j.y("viewPager");
                } else {
                    easyViewPager3 = easyViewPager4;
                }
                easyViewPager3.setScroll(OperationShellFragment.this.enable);
            }
        });
        return viewInflate;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
