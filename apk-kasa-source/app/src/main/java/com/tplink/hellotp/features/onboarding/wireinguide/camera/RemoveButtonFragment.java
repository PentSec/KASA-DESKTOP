package com.tplink.hellotp.features.onboarding.wireinguide.camera;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.e;
import com.airbnb.lottie.o;
import com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment;
import com.tplink.hellotp.ui.lottie.KasaLottieAnimationView;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class RemoveButtonFragment extends PagerStaticPageFragment {

    class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ KasaLottieAnimationView f20012a;

        a(KasaLottieAnimationView kasaLottieAnimationView) {
            this.f20012a = kasaLottieAnimationView;
        }

        @Override // com.airbnb.lottie.o
        public void a(@Nullable e eVar) {
            this.f20012a.h();
            this.f20012a.setProgress(0.0f);
            this.f20012a.setComposition(eVar);
            this.f20012a.q();
            this.f20012a.setVisibility(0);
        }
    }

    public static RemoveButtonFragment Od() {
        Bundle bundle = new Bundle();
        RemoveButtonFragment removeButtonFragment = new RemoveButtonFragment();
        removeButtonFragment.setArguments(bundle);
        return removeButtonFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r3, @androidx.annotation.Nullable android.view.ViewGroup r4, @androidx.annotation.Nullable android.os.Bundle r5) {
        /*
            r2 = this;
            com.tplink.hellotp.features.onboarding.wireinguide.camera.DoorbellButtonDataModel r5 = com.tplink.hellotp.features.onboarding.wireinguide.camera.DoorbellButtonDataModel.b()
            com.tplink.hellotp.features.onboarding.wireinguide.camera.DoorbellButtonDataModel$ButtonMode r5 = r5.a()
            com.tplink.hellotp.features.onboarding.wireinguide.camera.DoorbellButtonDataModel$ButtonMode r0 = com.tplink.hellotp.features.onboarding.wireinguide.camera.DoorbellButtonDataModel.ButtonMode.NONE
            if (r5 != r0) goto Ld
            goto L19
        Ld:
            com.tplink.hellotp.features.onboarding.wireinguide.camera.DoorbellButtonDataModel$ButtonMode r0 = com.tplink.hellotp.features.onboarding.wireinguide.camera.DoorbellButtonDataModel.ButtonMode.ONE_OR_MORE
            java.lang.String r1 = "lottie/wireinguide/doorbell/remove_button_2.json"
            if (r5 != r0) goto L14
            goto L1b
        L14:
            com.tplink.hellotp.features.onboarding.wireinguide.camera.DoorbellButtonDataModel$ButtonMode r0 = com.tplink.hellotp.features.onboarding.wireinguide.camera.DoorbellButtonDataModel.ButtonMode.INTEGRATE
            if (r5 != r0) goto L19
            goto L1b
        L19:
            java.lang.String r1 = "lottie/wireinguide/doorbell/remove_button_1.json"
        L1b:
            xk.b$b r5 = new xk.b$b
            r5.<init>()
            int r0 = u7.p.kd_wire_guide_remove_button_title
            java.lang.String r0 = r2.getString(r0)
            xk.b$b r5 = r5.f0(r0)
            int r0 = u7.p.kd_wire_guide_remove_button_message_1
            java.lang.String r0 = r2.getString(r0)
            xk.b$b r5 = r5.c0(r0)
            int r0 = u7.p.button_next
            java.lang.String r0 = r2.getString(r0)
            xk.b$b r5 = r5.V(r0)
            xk.b$b r5 = r5.F(r1)
            int r0 = u7.h.ic_arrow_back
            xk.b$b r5 = r5.S(r0)
            int r0 = u7.h.ic_close_cross
            xk.b$b r5 = r5.O(r0)
            xk.b r5 = r5.E()
            ti.c$b r0 = new ti.c$b
            r0.<init>()
            ti.c$b r5 = r0.i(r5)
            com.tplink.hellotp.features.onboarding.common.pager.navigation.b$b r0 = new com.tplink.hellotp.features.onboarding.common.pager.navigation.b$b
            r0.<init>()
            com.tplink.hellotp.features.onboarding.common.pager.navigation.b r0 = r0.e()
            ti.c$b r5 = r5.h(r0)
            ti.c r5 = r5.e()
            r2.f18693g = r5
            int r5 = u7.j.fragment_common_page_with_animation_template
            r0 = 0
            android.view.View r3 = r3.inflate(r5, r4, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.onboarding.wireinguide.camera.RemoveButtonFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // com.tplink.hellotp.features.onboarding.common.pager.page.PagerStaticPageFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        e.b.a(getContext(), this.f18693g.b().a(), new a((KasaLottieAnimationView) view.findViewById(i.view_animation)));
    }
}
