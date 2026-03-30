package com.tplink.hellotp.features.onboarding.dimmercalibration;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.j;
import java.util.regex.Pattern;
import u7.f;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class FlickeringHelpFragment extends TPFragment {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f18740k = "FlickeringHelpFragment";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ui.a f18741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f18742g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnClickListener f18743i = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (FlickeringHelpFragment.this.getActivity() == null) {
                return;
            }
            FlickeringHelpFragment.this.getActivity().onBackPressed();
        }
    }

    class b implements j.b {
        b() {
        }

        @Override // com.tplink.hellotp.ui.j.b
        public void a(String str) {
            FlickeringHelpFragment.this.Ad();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ad() {
        this.f18741f.la();
    }

    private void ud() {
        String string = getString(p.hs220_qig_visiting_support);
        this.f18742g.setText(String.format(getString(p.hs220_qig_i_need_help_message), string));
        new j().a(Pattern.compile(string), ContextCompat.getColor(getContext(), f.text_bullet_body), new b()).d(this.f18742g);
    }

    public static FlickeringHelpFragment yd() {
        return new FlickeringHelpFragment();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof ui.a) {
            this.f18741f = (ui.a) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(u7.j.fragment_flickering_help, viewGroup, false);
        this.f21518b = viewInflate;
        this.f18742g = (TextView) viewInflate.findViewById(i.text_bullet_three_text);
        ud();
        return this.f21518b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f21518b.findViewById(i.image_close).setOnClickListener(this.f18743i);
    }
}
