package com.tplink.iot.view.about;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.FileProvider;
import androidx.databinding.library.baseAdapters.BR;
import com.andexert.library.RippleView;
import com.tplink.iot.debug.TapoDebugActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.StatusBarUtils;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV2;
import com.tplink.libbaseui.base.utils.debug.TapoDebugEntry;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.utils.g0;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class AboutFragment extends BaseFragment implements RippleView.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f49253c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ScrollView f49254d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f49255e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BaseActivity f49256f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f49257g = 0;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            AboutFragment.this.Dd();
            AboutFragment.this.f49253c.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AboutFragment.this.Lc();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AboutFragment.cd(AboutFragment.this);
            int unused = AboutFragment.this.f49257g;
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fD = wb0.a.d(AboutFragment.this.f49256f) * ((Float) valueAnimator.getAnimatedValue()).floatValue();
            AboutFragment.this.f49254d.setTranslationX(fD);
            AboutFragment.this.f49255e.setTranslationX(fD);
        }
    }

    class e implements Runnable {
        e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(String str) {
            f0.j();
            AboutFragment.this.Gd(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() {
            f0.D(AboutFragment.this.getActivity(), AboutFragment.this.getString(R.string.common_operation_failed), null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f() {
            f0.D(AboutFragment.this.getActivity(), AboutFragment.this.getString(R.string.common_operation_failed), null);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                final String strCd = AboutFragment.this.Cd(tb0.d.d(AboutFragment.this.getContext()).c().get(), "TPLINK", "Tapo");
                if (TextUtils.isEmpty(strCd)) {
                    AboutFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.tplink.iot.view.about.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f49294a.e();
                        }
                    });
                } else {
                    AboutFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.tplink.iot.view.about.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f49292a.d(strCd);
                        }
                    });
                }
            } catch (Throwable unused) {
                AboutFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.tplink.iot.view.about.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f49295a.f();
                    }
                });
            }
        }
    }

    class f implements TPMaterialDialogV2.d {
        f() {
        }

        @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
        public void onClick(View view) {
            AboutFragment.this.startActivityForResult(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + AboutFragment.this.getContext().getPackageName())), BR.liveTagLiveData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ad(String str, View view) {
        Ld(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String Cd(String str, String str2, String str3) throws FileNotFoundException {
        File externalFilesDir = Build.VERSION.SDK_INT >= 29 ? AppContext.f64084c.getExternalFilesDir("") : Environment.getExternalStorageDirectory();
        if (externalFilesDir == null) {
            throw new FileNotFoundException("dest path doesn't exit.");
        }
        String str4 = externalFilesDir.getAbsolutePath() + File.separatorChar + str2.toUpperCase() + File.separatorChar + str3.toUpperCase();
        File fileTd = td(str4, str3);
        if (fileTd != null) {
            new PrintStream(new FileOutputStream(fileTd)).println(str);
            return fileTd.getAbsolutePath();
        }
        throw new FileNotFoundException("Folder " + str4 + " doesn't exit.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Dd() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f49253c, AppEnvironment.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
    }

    private void Ed() {
        new TPMaterialDialogV2.Builder(getContext()).setTitle(R.string.login_deny_storage_permission_title).setMessage(R.string.login_deny_storage_permission_message).p(R.string.action_settings, new f()).l(R.string.common_cancel, R.color.common_iot_light_black, null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gd(final String str) {
        new TPMaterialDialogV2.Builder(requireContext()).t("App log file path").j(str).l(R.string.common_cancel, R.color.common_iot_light_gray, null).o(R.string.share_device_share, R.color.common_iot_main_blue, new TPMaterialDialogV2.d() { // from class: tu.b
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV2.d
            public final void onClick(View view) {
                this.f90206a.Ad(str, view);
            }
        }).c(false).show();
    }

    private void Ld(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                Toast.makeText(requireContext(), "App Log file not exists.", 0).show();
                return;
            }
            Uri uriForFile = FileProvider.getUriForFile(requireContext(), requireContext().getApplicationInfo().packageName + ".provider", file);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setFlags(3);
            intent.putExtra("android.intent.extra.STREAM", uriForFile);
            intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
            startActivity(Intent.createChooser(intent, "Share App Log File"));
        } catch (Exception unused) {
            Toast.makeText(requireContext(), "Failed to share app log.", 0).show();
        }
    }

    static /* synthetic */ int cd(AboutFragment aboutFragment) {
        int i11 = aboutFragment.f49257g;
        aboutFragment.f49257g = i11 + 1;
        return i11;
    }

    private void rd() {
        this.f49253c.startAnimation(sd());
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new d());
        valueAnimatorOfFloat.setDuration(350L);
        valueAnimatorOfFloat.start();
    }

    private Animation sd() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(500L);
        alphaAnimation.setFillAfter(true);
        return alphaAnimation;
    }

    @Nullable
    private File td(String str, String str2) {
        File file = new File(str);
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        return new File(file, String.format("%s_%s.txt", str2 + "_" + g0.d(getContext()), new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS", Locale.US).format(new Date(System.currentTimeMillis()))));
    }

    private void ud() {
        f0.w(getActivity());
        new Thread(new e()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void yd(View view) {
        TapoDebugActivity.ci(requireContext(), TapoDebugEntry.ABOUT);
    }

    @Override // com.andexert.library.RippleView.b
    public void Kb(RippleView rippleView) {
        switch (rippleView.getId()) {
            case R.id.licenses /* 2131365965 */:
                Pc(LicensesActivity.class);
                getActivity().overridePendingTransition(R.anim.translate_between_interface_right_in, R.anim.translate_between_interface_left_out);
                break;
            case R.id.privacy_policy /* 2131367192 */:
                Intent intent = new Intent(getActivity(), (Class<?>) AboutWebActivity.class);
                intent.putExtra("toolbar_title", getString(R.string.about_item_title_privacy));
                intent.putExtra("url", "https://www.tapo.com/app/privacy/?utm_source=tapo&utm_medium=app#privacy-policy");
                startActivity(intent);
                getActivity().overridePendingTransition(R.anim.translate_between_interface_right_in, R.anim.translate_between_interface_left_out);
                break;
            case R.id.privacy_setting /* 2131367194 */:
                Pc(PrivacySettingActivity.class);
                getActivity().overridePendingTransition(R.anim.translate_between_interface_right_in, R.anim.translate_between_interface_left_out);
                break;
            case R.id.terms_of_service /* 2131368495 */:
                Intent intent2 = new Intent(getActivity(), (Class<?>) AboutWebActivity.class);
                intent2.putExtra("toolbar_title", getString(R.string.about_item_title_terms));
                intent2.putExtra("url", "https://www.tapo.com/app/privacy/?utm_source=tapo&utm_medium=app#terms-of-use");
                startActivity(intent2);
                getActivity().overridePendingTransition(R.anim.translate_between_interface_right_in, R.anim.translate_between_interface_left_out);
                break;
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment
    public boolean Tc(Intent intent) {
        if (intent != null && (intent.getIntExtra("auto_reconnect_result", 0) != 0 || intent.getBooleanExtra("gateway_non_qualified", false))) {
            Lc();
        }
        return super.Tc(intent);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setHasOptionsMenu(true);
        this.f49256f = (BaseActivity) getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.clear();
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_about, viewGroup, false);
        this.f49253c = viewInflate;
        this.f49254d = (ScrollView) viewInflate.findViewById(R.id.about_content);
        this.f49255e = (TextView) this.f49253c.findViewById(R.id.about_copyright);
        ((TextView) this.f49253c.findViewById(R.id.app_version)).setText(String.format(getString(R.string.about_app_version), g0.d(getContext())));
        ((RippleView) this.f49253c.findViewById(R.id.terms_of_service)).setOnRippleCompleteListener(this);
        ((RippleView) this.f49253c.findViewById(R.id.privacy_policy)).setOnRippleCompleteListener(this);
        ((RippleView) this.f49253c.findViewById(R.id.licenses)).setOnRippleCompleteListener(this);
        ((RippleView) this.f49253c.findViewById(R.id.privacy_setting)).setOnRippleCompleteListener(this);
        this.f49253c.getViewTreeObserver().addOnPreDrawListener(new a());
        Toolbar toolbar = (Toolbar) this.f49253c.findViewById(R.id.toolbar);
        ((BaseActivity) getActivity()).setSupportActionBar(toolbar);
        ((TextView) this.f49253c.findViewById(R.id.toolbar_title)).setText(R.string.common_about);
        toolbar.setNavigationOnClickListener(new b());
        this.f49253c.findViewById(R.id.conceal_log).setOnClickListener(new c());
        this.f49255e.setText(getString(R.string.about_copyright, "2024"));
        if (q10.a.y()) {
            TextView textView = (TextView) this.f49253c.findViewById(R.id.tv_debug_page);
            this.f49253c.findViewById(R.id.cv_debug_page).setVisibility(0);
            textView.setOnClickListener(new View.OnClickListener() { // from class: tu.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f90205a.yd(view);
                }
            });
        }
        return this.f49253c;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        rd();
        super.onDestroyView();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        Lc();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        StatusBarUtils.a(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        boolean z11;
        if (i11 != 125) {
            super.onRequestPermissionsResult(i11, strArr, iArr);
            return;
        }
        int length = iArr.length;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                z11 = true;
                break;
            } else {
                if (iArr[i12] != 0) {
                    z11 = false;
                    break;
                }
                i12++;
            }
        }
        if (z11) {
            ud();
        } else {
            Ed();
        }
        r10.d.H0().h("is_first", false);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        StatusBarUtils.o(getActivity(), this.f49253c, getResources().getColor(R.color.common_colorPrimaryDark));
    }
}
