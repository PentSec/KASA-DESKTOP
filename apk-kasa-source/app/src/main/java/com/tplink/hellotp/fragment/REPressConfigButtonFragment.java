package com.tplink.hellotp.fragment;

import android.app.Activity;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplink.hellotp.util.r;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class REPressConfigButtonFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f21435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f21436g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            REPressConfigButtonFragment.this.f21436g.Ed();
        }
    }

    public interface b {
        void Ed();
    }

    private void ud() {
        ((TextView) this.f21435f.findViewById(i.guide_title)).setText(p.re_install_press_config_button_title);
        ((TextView) this.f21435f.findViewById(i.guide_text)).setText(Html.fromHtml(getString(p.re_install_press_config_button_desc)));
        ImageView imageView = (ImageView) this.f21435f.findViewById(i.guide_image);
        AnimationDrawable animationDrawable = new AnimationDrawable();
        animationDrawable.addFrame(getResources().getDrawable(h.press_app_config_on), 200);
        animationDrawable.addFrame(getResources().getDrawable(h.press_app_config_light_off), 200);
        animationDrawable.setOneShot(false);
        imageView.setImageDrawable(animationDrawable);
        animationDrawable.start();
        ((Button) this.f21435f.findViewById(i.install_guide_next_button)).setOnClickListener(new a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21436g = (b) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21435f = layoutInflater.inflate(j.view_install_guide_item, viewGroup, false);
        ud();
        return this.f21435f;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f21435f = null;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        r.a("REPressConfigButtonFragment", "on resume");
        super.onResume();
    }
}
