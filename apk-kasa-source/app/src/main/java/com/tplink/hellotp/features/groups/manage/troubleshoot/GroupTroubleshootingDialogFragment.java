package com.tplink.hellotp.features.groups.manage.troubleshoot;

import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.util.r;
import g80.e;
import u7.h;
import u7.i;
import u7.j;
import u7.p;
import u7.q;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class GroupTroubleshootingDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f17782c = "GroupTroubleshootingDialogFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17783a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View.OnClickListener f17784b = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            GroupTroubleshootingDialogFragment.this.dismiss();
        }
    }

    public static GroupTroubleshootingDialogFragment Jc(String str) {
        GroupTroubleshootingDialogFragment groupTroubleshootingDialogFragment = new GroupTroubleshootingDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("GROUP_ID", str);
        groupTroubleshootingDialogFragment.setArguments(bundle);
        return groupTroubleshootingDialogFragment;
    }

    private void Lc(View view) {
        TextView textView = (TextView) view.findViewById(i.text_bullet_one_title);
        TextView textView2 = (TextView) view.findViewById(i.text_bullet_one_text);
        TextView textView3 = (TextView) view.findViewById(i.text_bullet_two_title);
        TextView textView4 = (TextView) view.findViewById(i.text_bullet_two_text);
        View viewFindViewById = view.findViewById(i.image_bullet_three_icon);
        View viewFindViewById2 = view.findViewById(i.text_bullet_three_title);
        View viewFindViewById3 = view.findViewById(i.text_bullet_three_text);
        viewFindViewById.setVisibility(8);
        viewFindViewById2.setVisibility(8);
        viewFindViewById3.setVisibility(8);
        textView.setText(p.group_troubleshoot_bullet_point_one_title);
        if (e.E(this.f17783a)) {
            textView2.setText(p.group_view_report_message_1);
        } else {
            textView2.setText(p.group_troubleshoot_bullet_point_one_message);
        }
        textView3.setText(p.group_troubleshoot_bullet_point_two_title);
        textView4.setText(p.group_troubleshoot_bullet_point_two_message);
    }

    public void Pc(FragmentActivity fragmentActivity) {
        if (isAdded()) {
            return;
        }
        try {
            show(fragmentActivity.getSupportFragmentManager(), f17782c);
        } catch (IllegalStateException e11) {
            r.g(f17782c, Log.getStackTraceString(e11));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.getWindow().requestFeature(1);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_template, viewGroup, false);
        if (getArguments() != null && getArguments().containsKey("GROUP_ID")) {
            this.f17783a = getArguments().getString("GROUP_ID");
        }
        xk.a aVar = new xk.a(viewInflate);
        aVar.d(new b.C0802b().f0(getString(p.button_troubleshooting)).I(j.common_bullet_points_content).S(h.ic_arrow_back).R(this.f17784b).E());
        View viewG = aVar.g();
        if (viewG != null) {
            Lc(viewG);
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.getWindow().setLayout(-1, -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }
}
