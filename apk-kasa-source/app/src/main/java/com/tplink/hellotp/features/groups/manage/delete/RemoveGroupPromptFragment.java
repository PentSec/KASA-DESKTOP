package com.tplink.hellotp.features.groups.manage.delete;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import i00.b;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RemoveGroupPromptFragment extends AbstractMvpFragment<Object, mh.a> {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f17773v = "RemoveGroupPromptFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextViewPlus f17774i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextViewPlus f17775k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private GroupRepository f17776o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    GroupInfo f17777p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ButtonWithProgress f17778q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f17779r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View.OnClickListener f17780s = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RemoveGroupPromptFragment.this.f17777p == null) {
                return;
            }
            b.a().b(RemoveGroupPromptFragment.this.f17777p.getId());
            if (!RemoveGroupPromptFragment.this.f17779r || RemoveGroupPromptFragment.this.getActivity() == null) {
                return;
            }
            RemoveGroupPromptFragment.this.getActivity().finish();
        }
    }

    private void Ed() {
        if (getArguments() != null) {
            String string = getArguments().getString("EXTRA_KEY_PARENT_DEVICE_ID");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            GroupRepository groupRepository = (GroupRepository) s7.b.a(u10.a.g(), GroupRepository.class);
            this.f17776o = groupRepository;
            this.f17777p = groupRepository.H(string);
        }
    }

    private void Gd() {
        GroupInfo groupInfo = this.f17777p;
        if (groupInfo == null) {
            return;
        }
        this.f17774i.setText(getString(p.remove_group_title, groupInfo.getName()));
        this.f17775k.setText(getString(p.remove_group_message, this.f17777p.getName()));
    }

    public static RemoveGroupPromptFragment Ld(String str) {
        RemoveGroupPromptFragment removeGroupPromptFragment = new RemoveGroupPromptFragment();
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_PARENT_DEVICE_ID", str);
        removeGroupPromptFragment.setArguments(bundle);
        return removeGroupPromptFragment;
    }

    private void Sd() {
        ButtonWithProgress buttonWithProgress = this.f17778q;
        if (buttonWithProgress != null) {
            buttonWithProgress.setOnClickListener(this.f17780s);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public mh.a i1() {
        return new mh.b(null, zd0.a.s(getActivity()));
    }

    public void Od(boolean z11) {
        this.f17779r = z11;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(j.fragment_remove_group_prompt, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Ed();
        this.f17774i = (TextViewPlus) view.findViewById(i.text_title);
        this.f17775k = (TextViewPlus) view.findViewById(i.text_desc);
        ButtonWithProgress buttonWithProgress = (ButtonWithProgress) view.findViewById(i.button_delete_group);
        this.f17778q = buttonWithProgress;
        buttonWithProgress.setOnClickListener(this.f17780s);
        Sd();
        Gd();
    }
}
