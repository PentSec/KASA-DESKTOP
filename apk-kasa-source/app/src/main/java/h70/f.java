package h70;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.engine.h;
import com.google.android.gms.common.util.CollectionUtils;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.RatingContext;
import com.tplink.libtpinappmessaging.core.repository.IAMRepository;
import com.tplink.libtpinappmessaging.model.IAMException;
import com.tplink.libtpinappmessaging.view.ModalDialogFragment;
import com.tplink.libtpinappmessaging.view.RatingDialogFragment;
import com.tplink.libtpinappmessaging.view.TPFunctionRateCardView;
import com.tplink.libtpinappmessaging.view.banner.BannerView;
import com.tplink.libtpmediastatistics.SSLClient;
import j70.j;
import j70.k;
import j70.l;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.Set;
import l70.i;
import yf0.p;
import ze0.v;

/* JADX INFO: compiled from: IAMDisplayImp.java */
/* JADX INFO: loaded from: classes6.dex */
public class f implements j70.g {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f77070n = j70.g.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l f77071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f77072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f77073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Application f77074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LayoutInflater f77075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CountDownTimer f77076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WeakReference<Activity> f77077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f77078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WeakReference<View> f77079i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k70.a f77080j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f77081k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ViewGroup f77082l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IAMRepository f77083m;

    /* JADX INFO: compiled from: IAMDisplayImp.java */
    class a implements v<k70.d> {
        a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
        @Override // ze0.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onNext(k70.d r5) {
            /*
                r4 = this;
                boolean r0 = r5 instanceof k70.h
                if (r0 == 0) goto Lb
                h70.f r0 = h70.f.this
                com.tplink.libtpinappmessaging.windowmanager.a r0 = h70.f.l(r0, r5)
                goto L52
            Lb:
                boolean r0 = r5 instanceof k70.e
                if (r0 == 0) goto L19
                h70.f r0 = h70.f.this
                r1 = r5
                k70.e r1 = (k70.e) r1
                com.tplink.libtpinappmessaging.windowmanager.a r0 = h70.f.v(r0, r1)
                goto L52
            L19:
                boolean r0 = r5 instanceof k70.f
                if (r0 == 0) goto L37
                r1 = r5
                k70.f r1 = (k70.f) r1
                com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.RatingContext r2 = r1.i()
                java.lang.String r2 = r2.getTemplate()
                java.lang.String r3 = "satisfiedModal"
                boolean r2 = java.util.Objects.equals(r2, r3)
                if (r2 == 0) goto L37
                h70.f r0 = h70.f.this
                com.tplink.libtpinappmessaging.windowmanager.a r0 = h70.f.w(r0, r1)
                goto L52
            L37:
                if (r0 == 0) goto L51
                r0 = r5
                k70.f r0 = (k70.f) r0
                com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.RatingContext r1 = r0.i()
                java.lang.String r1 = r1.getTemplate()
                java.lang.String r2 = "scoreCard"
                boolean r1 = java.util.Objects.equals(r1, r2)
                if (r1 == 0) goto L51
                h70.f r1 = h70.f.this
                h70.f.x(r1, r0)
            L51:
                r0 = 0
            L52:
                if (r0 == 0) goto L7f
                com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager$a r1 = com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager.INSTANCE
                com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager r1 = r1.a()
                com.tplink.libtpinappmessaging.windowmanager.c$a r2 = new com.tplink.libtpinappmessaging.windowmanager.c$a
                r2.<init>()
                int r5 = r5.b()
                com.tplink.libtpinappmessaging.windowmanager.c$a r5 = r2.h(r5)
                com.tplink.libtpinappmessaging.windowmanager.c$a r5 = r5.k(r0)
                java.lang.String r0 = r0.Q4()
                com.tplink.libtpinappmessaging.windowmanager.c$a r5 = r5.j(r0)
                r0 = 1
                com.tplink.libtpinappmessaging.windowmanager.c$a r5 = r5.i(r0)
                com.tplink.libtpinappmessaging.windowmanager.c r5 = r5.a()
                r1.d(r5)
            L7f:
                l70.a r5 = l70.a.b()
                java.lang.ref.WeakReference r5 = r5.c()
                java.lang.Object r5 = r5.get()
                androidx.fragment.app.FragmentActivity r5 = (androidx.fragment.app.FragmentActivity) r5
                com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager$a r0 = com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager.INSTANCE
                com.tplink.libtpinappmessaging.windowmanager.WindowTaskManager r0 = r0.a()
                androidx.fragment.app.FragmentManager r1 = r5.getSupportFragmentManager()
                r0.e(r5, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: h70.f.a.onNext(k70.d):void");
        }

        @Override // ze0.v
        public void onComplete() {
            Log.d(f.f77070n, "onComplete: ");
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            Log.e(f.f77070n, "onError: ", th2);
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
            Log.d(f.f77070n, "onSubscribe: ");
        }
    }

    /* JADX INFO: compiled from: IAMDisplayImp.java */
    class e implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k70.f f77089a;

        e(k70.f fVar) {
            this.f77089a = fVar;
        }

        @Override // j70.k
        public void a(String str, String str2) {
            f.this.f77073c.a(str, str2);
            l70.f.f().k(this.f77089a.d(), this.f77089a.c(), this.f77089a.a());
        }

        @Override // j70.k
        public void b(String str, String str2, int i11, String str3, @Nullable Set<String> set, @Nullable String str4) {
            f.this.f77073c.b(str, str2, i11, str3, set, str4);
            l70.f.f().h(this.f77089a.d(), this.f77089a.c(), this.f77089a.a());
        }
    }

    /* JADX INFO: renamed from: h70.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IAMDisplayImp.java */
    class C0511f implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TPFunctionRateCardView f77091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k70.f f77092b;

        C0511f(TPFunctionRateCardView tPFunctionRateCardView, k70.f fVar) {
            this.f77091a = tPFunctionRateCardView;
            this.f77092b = fVar;
        }

        @Override // j70.k
        public void a(String str, String str2) {
            f.this.f77073c.a(str, str2);
            f.this.f77082l.removeView(this.f77091a);
            f.this.f77082l.setVisibility(8);
            f.this.f77083m.j2(this.f77092b.d(), IAMRepository.H.intValue());
            l70.f.f().k(this.f77092b.d(), this.f77092b.c(), this.f77092b.a());
        }

        @Override // j70.k
        public void b(String str, String str2, int i11, String str3, @Nullable Set<String> set, @Nullable String str4) {
            f.this.f77073c.b(str, str2, i11, str3, set, str4);
            f.this.f77082l.removeView(this.f77091a);
            f.this.f77082l.setVisibility(8);
            f.this.f77083m.j2(this.f77092b.d(), IAMRepository.H.intValue());
            l70.f.f().h(this.f77092b.d(), this.f77092b.c(), this.f77092b.a());
        }
    }

    /* JADX INFO: compiled from: IAMDisplayImp.java */
    class g implements q70.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f77094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ BannerView f77095b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k70.a f77096c;

        g(ViewGroup viewGroup, BannerView bannerView, j70.a aVar, k70.a aVar2) {
            this.f77094a = viewGroup;
            this.f77095b = bannerView;
            this.f77096c = aVar2;
        }

        @Override // q70.a
        public void a(BannerMaterial bannerMaterial, int i11) {
            if (TextUtils.isEmpty(bannerMaterial.getJumpUrl())) {
                return;
            }
            l70.f.f().i(this.f77096c.d(), this.f77096c.h().get(i11).getMaterialId(), this.f77096c.c(), this.f77096c.a());
            if (!bannerMaterial.isJumpWebpage()) {
                String deepLinkUrl = bannerMaterial.getDeepLinkUrl();
                if (deepLinkUrl == null || f.this.f77072b == null) {
                    return;
                }
                f.this.f77072b.a(deepLinkUrl);
                return;
            }
            Uri uri = Uri.parse(bannerMaterial.getJumpUrl());
            if (!bannerMaterial.getJumpUrl().contains("https")) {
                uri = Uri.parse(SSLClient.HTTPS_PREFIX + bannerMaterial.getJumpUrl());
            }
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            try {
                l70.g.b(f.f77070n + " banner try to jump url: " + bannerMaterial.getJumpUrl());
                f.this.f77074d.startActivity(intent);
            } catch (ActivityNotFoundException e11) {
                l70.g.b(f.f77070n + " banner jump failed");
                e11.printStackTrace();
            }
        }

        @Override // q70.a
        public void b(int i11) {
            this.f77094a.removeView(this.f77095b);
            this.f77094a.setVisibility(8);
            if (i11 < 0 || i11 >= this.f77096c.h().size()) {
                return;
            }
            l70.f.f().j(this.f77096c.d(), this.f77096c.h().get(i11).getMaterialId());
        }
    }

    public f(Application application, boolean z11, String str, IAMRepository iAMRepository) {
        this.f77074d = application;
        this.f77078h = z11;
        this.f77075e = (LayoutInflater) application.getSystemService("layout_inflater");
        this.f77081k = str;
        this.f77083m = iAMRepository;
        S();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(ViewGroup viewGroup, k70.a aVar) {
        F(viewGroup, aVar, null, null);
    }

    private void F(final ViewGroup viewGroup, final k70.a aVar, final Long l11, final j70.a aVar2) {
        if (viewGroup == null) {
            return;
        }
        l70.g.a("IAC -> displayBannerMessage: " + aVar.toString());
        viewGroup.post(new Runnable(viewGroup, aVar, l11, aVar2) { // from class: h70.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ViewGroup f77067b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ k70.a f77068c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ Long f77069d;

            @Override // java.lang.Runnable
            public final void run() {
                this.f77066a.M(this.f77067b, this.f77068c, this.f77069d, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(final k70.f fVar) {
        if (this.f77082l != null && Objects.equals(fVar.i().getTemplate(), RatingContext.RatingTemplate.SCORE_CARD)) {
            l70.g.a("IAC -> displayRateMessage: " + fVar.toString());
            this.f77082l.post(new Runnable() { // from class: h70.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77064a.N(fVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.tplink.libtpinappmessaging.windowmanager.a H(final k70.e eVar) {
        l70.g.b(f77070n + " rev \n[ModalMessage]");
        FragmentActivity fragmentActivity = (FragmentActivity) l70.a.b().c().get();
        if (fragmentActivity == null || fragmentActivity.isDestroyed()) {
            return null;
        }
        final ModalDialogFragment modalDialogFragmentA = ModalDialogFragment.INSTANCE.a(eVar.h(), eVar.i(), eVar.j());
        modalDialogFragmentA.Tc(new p() { // from class: h70.c
            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public final Object mo6invoke(Object obj, Object obj2) {
                return this.f77061a.O(eVar, modalDialogFragmentA, (String) obj, (Boolean) obj2);
            }
        });
        l70.f.f().k(eVar.d(), eVar.c(), eVar.a());
        return modalDialogFragmentA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.tplink.libtpinappmessaging.windowmanager.a I(k70.f fVar) {
        l70.g.b(f77070n + " rev \n[RateMessage]");
        FragmentActivity fragmentActivity = (FragmentActivity) l70.a.b().c().get();
        if (fragmentActivity == null || fragmentActivity.isDestroyed()) {
            return null;
        }
        RatingDialogFragment ratingDialogFragmentA = RatingDialogFragment.INSTANCE.a(fVar.h(), fVar.i().getTitle(), fVar.i().getSatisfiedContent(), fVar.i().getUnsatisfiedContent());
        ratingDialogFragmentA.Ed(new e(fVar));
        return ratingDialogFragmentA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(final k70.d dVar) {
        if (this.f77077g.get() == null) {
            L();
            return;
        }
        l70.f.f().k(dVar.d(), dVar.c(), dVar.a());
        Window window = this.f77077g.get().getWindow();
        if (window == null) {
            L();
            return;
        }
        View viewFindViewById = window.getDecorView().findViewById(R.id.content);
        if (!(viewFindViewById instanceof ViewGroup)) {
            L();
            return;
        }
        View viewInflate = this.f77075e.inflate(a70.d.layout_splash, (ViewGroup) null);
        this.f77079i = new WeakReference<>(viewInflate);
        ((ViewGroup) viewFindViewById).addView(viewInflate);
        viewInflate.setVisibility(0);
        viewInflate.setAlpha(0.0f);
        viewInflate.animate().alpha(1.0f).setDuration(300L).start();
        ImageView imageView = (ImageView) viewInflate.findViewById(a70.c.iv_splash);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(a70.c.iv_close);
        if (dVar instanceof k70.g) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f77070n);
            sb2.append(" rev \n[SplashMessage]:");
            k70.g gVar = (k70.g) dVar;
            sb2.append(gVar.i());
            l70.g.b(sb2.toString());
            com.bumptech.glide.c.v(imageView).s(new File(gVar.i())).p0(true).j(h.f2865b).I0(imageView);
            this.f77076f = new d(5000L, 1000L).start();
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: h70.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f77058a.P(view);
                }
            });
            imageView.setOnClickListener(new View.OnClickListener() { // from class: h70.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f77059a.Q(dVar, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.tplink.libtpinappmessaging.windowmanager.a K(k70.d dVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f77070n);
        sb2.append(" rev \n[WebMessage]:");
        k70.h hVar = (k70.h) dVar;
        sb2.append(hVar.h());
        l70.g.b(sb2.toString());
        Activity activity = l70.a.b().c().get();
        if (activity == null || activity.isDestroyed()) {
            return null;
        }
        com.tplink.libtpinappmessaging.view.v vVar = new com.tplink.libtpinappmessaging.view.v(activity, hVar.h(), this.f77081k);
        l70.f.f().k(dVar.d(), dVar.c(), dVar.a());
        return vVar;
    }

    private void L() {
        l lVar = this.f77071a;
        if (lVar != null) {
            lVar.onFinish();
            this.f77071a = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(ViewGroup viewGroup, k70.a aVar, Long l11, j70.a aVar2) {
        l70.g.b(f77070n + " receive [BannerMessage]");
        viewGroup.removeAllViews();
        if (CollectionUtils.isEmpty(aVar.h())) {
            return;
        }
        BannerView bannerView = new BannerView(viewGroup.getContext());
        bannerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        viewGroup.addView(bannerView);
        viewGroup.setVisibility(0);
        bannerView.g(aVar.h(), l11);
        if (aVar2 != null) {
            aVar2.a(true);
        }
        bannerView.setBannerListener(new g(viewGroup, bannerView, aVar2, aVar));
        l70.f.f().k(aVar.d(), aVar.c(), aVar.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(k70.f fVar) {
        l70.g.b(f77070n + " receive [RateMessage]");
        this.f77082l.removeAllViews();
        TPFunctionRateCardView tPFunctionRateCardView = new TPFunctionRateCardView(this.f77082l.getContext());
        tPFunctionRateCardView.setRatingContext(fVar.i(), fVar.h());
        tPFunctionRateCardView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        tPFunctionRateCardView.setParentView(this.f77082l);
        this.f77082l.addView(tPFunctionRateCardView);
        this.f77082l.setVisibility(0);
        tPFunctionRateCardView.setRatingSubmitListener(new C0511f(tPFunctionRateCardView, fVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ pf0.j O(k70.e eVar, ModalDialogFragment modalDialogFragment, String str, Boolean bool) {
        l70.f.f().h(eVar.d(), eVar.c(), eVar.a());
        StringBuilder sb2 = new StringBuilder();
        String str2 = f77070n;
        sb2.append(str2);
        sb2.append(" clickModalDialog, JumpUrl: ");
        sb2.append(str);
        sb2.append(" isWebPageUrl: ");
        sb2.append(bool);
        l70.g.b(sb2.toString());
        if (bool.booleanValue()) {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(uri);
            intent.addFlags(268435456);
            try {
                l70.g.b(str2 + " modal try to jump to: " + str);
                this.f77074d.startActivity(intent);
            } catch (ActivityNotFoundException e11) {
                l70.g.b(f77070n + " modal jump failed");
                e11.printStackTrace();
            }
        } else {
            j jVar = this.f77072b;
            if (jVar != null) {
                jVar.a(str);
                l70.g.b(str2 + " deepLink url:" + str);
            }
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        modalDialogFragment.dismiss();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(View view) {
        CountDownTimer countDownTimer = this.f77076f;
        if (countDownTimer != null) {
            countDownTimer.onFinish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(k70.d dVar, View view) {
        k70.g gVar = (k70.g) dVar;
        if (!TextUtils.isEmpty(gVar.j())) {
            l70.f.f().h(dVar.d(), dVar.c(), dVar.a());
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(((k70.g) dVar).j()));
            intent.addFlags(268435456);
            try {
                if (this.f77071a != null) {
                    CountDownTimer countDownTimer = this.f77076f;
                    if (countDownTimer != null) {
                        countDownTimer.cancel();
                    }
                    WeakReference<View> weakReference = this.f77079i;
                    if (weakReference != null && weakReference.get() != null) {
                        this.f77079i.get().setVisibility(8);
                    }
                    this.f77071a.onFinish();
                    this.f77071a = null;
                }
                l70.g.b(f77070n + " splash try to jump to: " + ((k70.g) dVar).j());
                this.f77074d.startActivity(intent);
                return;
            } catch (ActivityNotFoundException e11) {
                l70.g.b(f77070n + " splash jump failed");
                e11.printStackTrace();
                return;
            }
        }
        if (TextUtils.isEmpty(gVar.h())) {
            return;
        }
        l70.f.f().h(dVar.d(), dVar.c(), dVar.a());
        try {
            if (this.f77071a != null) {
                CountDownTimer countDownTimer2 = this.f77076f;
                if (countDownTimer2 != null) {
                    countDownTimer2.cancel();
                }
                WeakReference<View> weakReference2 = this.f77079i;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f77079i.get().setVisibility(8);
                }
                this.f77071a.onFinish();
                this.f77071a = null;
            }
            l70.g.b(f77070n + " splash try to jump to:" + ((k70.g) dVar).h());
            j jVar = this.f77072b;
            if (jVar != null) {
                jVar.a(((k70.g) dVar).h());
            }
        } catch (ActivityNotFoundException e12) {
            l70.g.b(f77070n + " splash jump failed");
            e12.printStackTrace();
        }
    }

    private void R(ViewGroup viewGroup) {
        i.a().o0(jf0.a.b(i70.c.a())).E(new bb.d()).E0(new c(viewGroup));
    }

    private void S() {
        i.b().o0(jf0.a.b(i70.c.a())).E(new bb.d()).E0(new a());
    }

    private void T() {
        i.c().o0(jf0.a.b(i70.c.a())).E0(new b());
    }

    @Override // j70.g
    public void a() {
        WeakReference<View> weakReference;
        if (!this.f77078h || (weakReference = this.f77079i) == null || weakReference.get() == null) {
            return;
        }
        this.f77079i.get().setVisibility(8);
    }

    @Override // j70.g
    public void b(j jVar) {
        this.f77072b = jVar;
    }

    @Override // j70.g
    public void c(Activity activity) {
        this.f77077g = new WeakReference<>(activity);
    }

    @Override // j70.g
    public void d(l lVar) {
        this.f77071a = lVar;
        T();
    }

    @Override // j70.g
    public void e(ViewGroup viewGroup) {
        R(viewGroup);
    }

    /* JADX INFO: compiled from: IAMDisplayImp.java */
    class b implements v<k70.d> {
        b() {
        }

        @Override // ze0.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(k70.d dVar) {
            f.this.J(dVar);
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
            if (th2 instanceof IAMException) {
                IAMException iAMException = (IAMException) th2;
                int errorCode = iAMException.getErrorCode();
                l70.g.a(f.f77070n + "Splash onError \n[msg]:" + iAMException.getMessage());
                if ((errorCode == -2 || errorCode == -3 || errorCode == -1) && f.this.f77071a != null) {
                    f.this.f77071a.onFinish();
                    f.this.f77071a = null;
                }
            }
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
        }

        @Override // ze0.v
        public void onComplete() {
        }
    }

    /* JADX INFO: compiled from: IAMDisplayImp.java */
    class c implements v<k70.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f77086a;

        c(ViewGroup viewGroup) {
            this.f77086a = viewGroup;
        }

        @Override // ze0.v
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(k70.d dVar) {
            k70.a aVar = (k70.a) dVar;
            if (aVar.equals(f.this.f77080j)) {
                return;
            }
            f.this.E(this.f77086a, aVar);
            l70.g.a("IAC -> subscribeBannerMessage: " + aVar.toString());
            f.this.f77080j = aVar;
        }

        @Override // ze0.v
        public void onError(Throwable th2) {
        }

        @Override // ze0.v
        public void onSubscribe(io.reactivex.disposables.b bVar) {
        }

        @Override // ze0.v
        public void onComplete() {
        }
    }

    /* JADX INFO: compiled from: IAMDisplayImp.java */
    class d extends CountDownTimer {
        d(long j11, long j12) {
            super(j11, j12);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (f.this.f77071a != null) {
                if (!f.this.f77078h && f.this.f77079i != null && f.this.f77079i.get() != null) {
                    ((View) f.this.f77079i.get()).setVisibility(8);
                }
                f.this.f77071a.onFinish();
                f.this.f77071a = null;
            }
            if (f.this.f77076f != null) {
                f.this.f77076f.cancel();
                f.this.f77076f = null;
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
        }
    }
}
