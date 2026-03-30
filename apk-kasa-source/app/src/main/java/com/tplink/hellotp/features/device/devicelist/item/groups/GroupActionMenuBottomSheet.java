package com.tplink.hellotp.features.device.devicelist.item.groups;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.hellotp.features.groups.manage.delete.RemoveGroupActivity;
import com.tplink.hellotp.features.groups.manage.troubleshoot.GroupTroubleshootingDialogFragment;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.libtpnetwork.IoTNetwork.repository.GroupRepository;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class GroupActionMenuBottomSheet extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f15041p = "GroupActionMenuBottomSheet";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static String f15042q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static ActionType f15043r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View.OnClickListener f15044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f15045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f15046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    View f15047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    View f15048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    GroupRepository f15049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View.OnClickListener f15050g = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnClickListener f15051i = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View.OnClickListener f15052k = new c();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f15053o = new d();

    public enum ActionType {
        REMOVE_DEVICE,
        VIEW_REPORT,
        TROUBLESHOOTING,
        EMPTY_GROUP
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (GroupActionMenuBottomSheet.this.getDialog() != null) {
                GroupActionMenuBottomSheet.this.getDialog().dismiss();
            }
            l00.b.d();
            GroupTroubleshootingDialogFragment.Jc(GroupActionMenuBottomSheet.f15042q).Pc(GroupActionMenuBottomSheet.this.getActivity());
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (GroupActionMenuBottomSheet.this.getDialog() != null) {
                GroupActionMenuBottomSheet.this.getDialog().dismiss();
            }
            w00.a.f(GroupActionMenuBottomSheet.this.getActivity(), GroupActionMenuBottomSheet.f15042q);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (GroupActionMenuBottomSheet.this.getDialog() != null) {
                GroupActionMenuBottomSheet.this.getDialog().dismiss();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (GroupActionMenuBottomSheet.this.getDialog() != null) {
                GroupActionMenuBottomSheet.this.getDialog().dismiss();
            }
            if (GroupActionMenuBottomSheet.this.getActivity() != null) {
                RemoveGroupActivity.rh(GroupActionMenuBottomSheet.this.getActivity(), GroupActionMenuBottomSheet.f15042q);
            }
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15058a;

        static {
            int[] iArr = new int[ActionType.values().length];
            f15058a = iArr;
            try {
                iArr[ActionType.REMOVE_DEVICE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15058a[ActionType.TROUBLESHOOTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15058a[ActionType.EMPTY_GROUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void Lc() {
        this.f15047d.setVisibility(8);
        this.f15045b.setText(p.device_list_group_not_responding_empty_group);
        this.f15046c.setText(p.device_list_group_no_devices_in_group);
    }

    private void Pc() {
        this.f15047d.setVisibility(8);
        GroupInfo groupInfoH = this.f15049f.H(f15042q);
        if (groupInfoH == null) {
            return;
        }
        this.f15045b.setText(groupInfoH.getName());
        this.f15046c.setText(p.group_delete_prompt_message);
    }

    private void Rc() {
        if (g80.e.E(f15042q)) {
            this.f15048e.setVisibility(0);
        }
        this.f15045b.setText(p.device_list_group_not_responding_title);
        this.f15046c.setText(p.device_list_group_not_responding_msg);
    }

    public static GroupActionMenuBottomSheet Tc(String str, ActionType actionType) {
        f15042q = str;
        f15043r = actionType;
        return new GroupActionMenuBottomSheet();
    }

    public static GroupActionMenuBottomSheet Uc(String str, ActionType actionType, View.OnClickListener onClickListener) {
        f15042q = str;
        f15043r = actionType;
        GroupActionMenuBottomSheet groupActionMenuBottomSheet = new GroupActionMenuBottomSheet();
        groupActionMenuBottomSheet.Vc(onClickListener);
        return groupActionMenuBottomSheet;
    }

    public void Vc(View.OnClickListener onClickListener) {
        this.f15044a = onClickListener;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @SuppressLint({"RestrictedApi"})
    public void setupDialog(Dialog dialog, int i11) {
        super.setupDialog(dialog, i11);
        View viewInflate = View.inflate(getContext(), j.fragment_bottom_sheet_group_action_menu, null);
        this.f15045b = (TextView) viewInflate.findViewById(i.title);
        this.f15046c = (TextView) viewInflate.findViewById(i.message);
        View viewFindViewById = viewInflate.findViewById(i.troubleshooting_panel);
        this.f15047d = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f15050g);
        View viewFindViewById2 = viewInflate.findViewById(i.view_report_panel);
        this.f15048e = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f15051i);
        viewInflate.findViewById(i.cancel_panel).setOnClickListener(this.f15052k);
        View viewFindViewById3 = viewInflate.findViewById(i.remove_group_panel);
        viewFindViewById3.setOnClickListener(this.f15053o);
        this.f15049f = (GroupRepository) s7.b.a(u10.a.g(), GroupRepository.class);
        int i12 = e.f15058a[f15043r.ordinal()];
        if (i12 == 1) {
            View.OnClickListener onClickListener = this.f15044a;
            if (onClickListener != null) {
                viewFindViewById3.setOnClickListener(onClickListener);
            }
            Pc();
        } else if (i12 == 2) {
            View.OnClickListener onClickListener2 = this.f15044a;
            if (onClickListener2 != null) {
                viewFindViewById3.setOnClickListener(onClickListener2);
            }
            Rc();
        } else if (i12 == 3) {
            View.OnClickListener onClickListener3 = this.f15044a;
            if (onClickListener3 != null) {
                viewFindViewById3.setOnClickListener(onClickListener3);
            }
            Lc();
        }
        dialog.setContentView(viewInflate);
    }
}
