package com.tplink.hellotp.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tplinkra.common.utils.TextUtils;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class InstallInfoFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f21308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f21309g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f21310i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f21311k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f21312o;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (InstallInfoFragment.this.f21308f != null) {
                InstallInfoFragment.this.f21308f.j();
            }
        }
    }

    public interface b {
        void j();
    }

    public static InstallInfoFragment ud(Bundle bundle) {
        InstallInfoFragment installInfoFragment = new InstallInfoFragment();
        installInfoFragment.setArguments(bundle);
        return installInfoFragment;
    }

    private void yd() {
        ((TextView) this.f21518b.findViewById(i.guide_title)).setText(this.f21309g);
        ((TextView) this.f21518b.findViewById(i.guide_text)).setText(this.f21310i);
        ImageView imageView = (ImageView) this.f21518b.findViewById(i.guide_image);
        int i11 = this.f21311k;
        if (i11 != -1) {
            imageView.setImageResource(i11);
        }
        Button button = (Button) this.f21518b.findViewById(i.install_guide_next_button);
        if (!TextUtils.a(this.f21312o)) {
            button.setText(this.f21312o);
        }
        button.setOnClickListener(new a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof b) {
            this.f21308f = (b) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f21309g = arguments.getString("InstallInfoFragment.ARGS_TITLE");
            this.f21310i = arguments.getString("InstallInfoFragment.ARGS_MESSAGE");
            this.f21311k = arguments.getInt("InstallInfoFragment.ARGS_RES_ID", -1);
            this.f21312o = arguments.getString("InstallInfoFragment.ARGS_BUTTON_TEXT");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.view_install_guide_item, viewGroup, false);
        yd();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f21518b = null;
    }
}
