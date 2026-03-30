package com.tplink.iot.view.quicksetup.sub;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.FragmentSubGPairingModeGuideBinding;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGBaseViewModel;
import com.tplink.kasa_android.R;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.libpag.PAGFile;
import org.libpag.PAGView;
import sx.k;

/* JADX INFO: compiled from: SubGPairingModeFirstGuideFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\f\u0018\u0000 \u001f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001 B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\bH\u0002J\u001a\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0006\u0010\u0010\u001a\u00020\u0006J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/SubGPairingModeFirstGuideFragment;", "Lcom/tplink/iot/view/quicksetup/sub/SubGBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubGPairingModeGuideBinding;", "Lcom/tplink/iot/viewmodel/quicksetup/subg/SubGBaseViewModel;", "", "animationPath", "Lpf0/j;", "Dd", "", "imageId", "Ed", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "Cd", "v", "onClick", "getLayoutId", "cd", "", "e", "J", "getLastClickTime", "()J", "setLastClickTime", "(J)V", "lastClickTime", "<init>", "()V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubGPairingModeFirstGuideFragment extends SubGBaseFragment<FragmentSubGPairingModeGuideBinding, SubGBaseViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long lastClickTime;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<Integer, View> f56546f = new LinkedHashMap();

    /* JADX INFO: compiled from: SubGPairingModeFirstGuideFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56547a;

        static {
            int[] iArr = new int[SubDeviceModel.values().length];
            try {
                iArr[SubDeviceModel.SENSOR_T100.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubDeviceModel.SENSOR_T110.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SubDeviceModel.SENSOR_T310.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f56547a = iArr;
        }
    }

    private final void Dd(String str) {
        ImageView imageView = ((FragmentSubGPairingModeGuideBinding) this.f56515a).f35238d;
        kotlin.jvm.internal.j.g(imageView, "binding.ivDeviceImage");
        imageView.setVisibility(8);
        PAGView setupAnimationPagView$lambda$1 = ((FragmentSubGPairingModeGuideBinding) this.f56515a).f35241g;
        kotlin.jvm.internal.j.g(setupAnimationPagView$lambda$1, "setupAnimationPagView$lambda$1");
        setupAnimationPagView$lambda$1.setVisibility(0);
        Context context = setupAnimationPagView$lambda$1.getContext();
        setupAnimationPagView$lambda$1.setComposition(PAGFile.Load(context != null ? context.getAssets() : null, str));
        setupAnimationPagView$lambda$1.setRepeatCount(0);
        setupAnimationPagView$lambda$1.play();
    }

    private final void Ed(@DrawableRes int i11) {
        PAGView pAGView = ((FragmentSubGPairingModeGuideBinding) this.f56515a).f35241g;
        kotlin.jvm.internal.j.g(pAGView, "binding.pagView");
        pAGView.setVisibility(8);
        ImageView setupStaticImageView$lambda$2 = ((FragmentSubGPairingModeGuideBinding) this.f56515a).f35238d;
        kotlin.jvm.internal.j.g(setupStaticImageView$lambda$2, "setupStaticImageView$lambda$2");
        setupStaticImageView$lambda$2.setVisibility(0);
        setupStaticImageView$lambda$2.setImageResource(i11);
    }

    public final void Cd() {
        FragmentSubGPairingModeGuideBinding fragmentSubGPairingModeGuideBinding = (FragmentSubGPairingModeGuideBinding) this.f56515a;
        fragmentSubGPairingModeGuideBinding.f35248s.setTextColor(-1);
        fragmentSubGPairingModeGuideBinding.f35248s.setEnabled(true);
        fragmentSubGPairingModeGuideBinding.f35244o.setText(R.string.subg_qs_remove_cover);
        TextView textView = ((FragmentSubGPairingModeGuideBinding) this.f56515a).f35236b;
        kotlin.jvm.internal.j.g(textView, "binding.btnVideo");
        textView.setVisibility(sx.f.h(this.f56518d.J0()) ^ true ? 4 : 0);
        int i11 = b.f56547a[this.f56518d.J0().ordinal()];
        if (i11 == 1) {
            fragmentSubGPairingModeGuideBinding.f35245p.setText(getString(R.string.subg_qs_remove_cover_t100_a));
            fragmentSubGPairingModeGuideBinding.f35246q.setText(getString(R.string.subg_qs_remove_cover_t100_b));
            fragmentSubGPairingModeGuideBinding.f35247r.setText(getString(R.string.subg_qs_remove_cover_t100_c));
            Dd(com.tplink.libbaseui.base.core.m.i() ? "subg/t100_open_kasaui.pag" : "subg/t100_open.pag");
            return;
        }
        if (i11 == 2) {
            fragmentSubGPairingModeGuideBinding.f35245p.setText(getString(R.string.subg_qs_remove_cover_t110));
            fragmentSubGPairingModeGuideBinding.f35246q.setVisibility(8);
            fragmentSubGPairingModeGuideBinding.f35247r.setVisibility(8);
            Dd("subg/t110_open.pag");
            return;
        }
        if (i11 != 3) {
            return;
        }
        TextView textView2 = fragmentSubGPairingModeGuideBinding.f35245p;
        k.a aVar = k.a.f89479a;
        textView2.setText(aVar.x());
        fragmentSubGPairingModeGuideBinding.f35246q.setVisibility(8);
        fragmentSubGPairingModeGuideBinding.f35247r.setVisibility(8);
        Ed(aVar.r());
    }

    public void _$_clearFindViewByIdCache() {
        this.f56546f.clear();
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public SubGBaseViewModel cd() {
        return (SubGBaseViewModel) new ViewModelProvider(this).get(SubGBaseViewModel.class);
    }

    @Override // com.tplink.iot.view.quicksetup.sub.SubGBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_g_pairing_mode_guide;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View v11) {
        kotlin.jvm.internal.j.h(v11, "v");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastClickTime >= 200) {
            this.lastClickTime = jCurrentTimeMillis;
            int id2 = v11.getId();
            if (id2 == R.id.btn_next) {
                uo.y.P(this.f56518d.J0().value());
                this.f56517c.Od("SubGPairingModeSecondGuideFragment.TAG", null);
            } else if (id2 == R.id.btn_video) {
                uo.y.L(this.f56518d.J0().value());
                sx.f.n(getActivity(), this.f56518d.J0());
            } else {
                if (id2 != R.id.img_back) {
                    return;
                }
                this.f56518d.z2(TDPDefine.TDP_SERVER_PORT);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        Cd();
    }
}
