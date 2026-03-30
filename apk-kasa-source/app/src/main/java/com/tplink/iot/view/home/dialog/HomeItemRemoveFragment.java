package com.tplink.iot.view.home.dialog;

import android.os.Bundle;
import android.view.View;
import com.tplink.iot.databinding.FragmentDeviceRemoveBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: HomeItemRemoveFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002#$B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0004H\u0016J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\u0004R\u0016\u0010\u0018\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006%"}, d2 = {"Lcom/tplink/iot/view/home/dialog/HomeItemRemoveFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentDeviceRemoveBinding;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "Zc", "gd", "cd", "", "getLayoutId", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "initView", "Landroid/view/View;", "v", "onClick", "", "getTagName", "Lcom/tplink/iot/view/home/dialog/HomeItemRemoveFragment$b;", "callback", "pd", "kd", "g", "Ljava/lang/String;", "mDeviceOrGroupId", "", "i", "Z", "mIsGroup", "k", "Lcom/tplink/iot/view/home/dialog/HomeItemRemoveFragment$b;", "mOnItemRemoveCallback", "<init>", "()V", "p", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HomeItemRemoveFragment extends BaseBottomSheetFragment<FragmentDeviceRemoveBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mIsGroup;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private b mOnItemRemoveCallback;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f50776o = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mDeviceOrGroupId = "";

    /* JADX INFO: renamed from: com.tplink.iot.view.home.dialog.HomeItemRemoveFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: HomeItemRemoveFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/view/home/dialog/HomeItemRemoveFragment$a;", "", "", "deviceIdOrGroupId", "", "isGroup", "Lcom/tplink/iot/view/home/dialog/HomeItemRemoveFragment;", "a", "ARG_DEVICE_ID_OR_GROUP_ID", "Ljava/lang/String;", "ARG_IS_GROUP", "TAG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final HomeItemRemoveFragment a(String deviceIdOrGroupId, boolean isGroup) {
            j.h(deviceIdOrGroupId, "deviceIdOrGroupId");
            HomeItemRemoveFragment homeItemRemoveFragment = new HomeItemRemoveFragment();
            Bundle bundle = new Bundle();
            bundle.putString("device_id_or_group_id", deviceIdOrGroupId);
            bundle.putBoolean("is_group", isGroup);
            homeItemRemoveFragment.setArguments(bundle);
            return homeItemRemoveFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: HomeItemRemoveFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/home/dialog/HomeItemRemoveFragment$b;", "", "", "isGroup", "", "homeBeanId", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(boolean z11, String str);
    }

    private final void Zc() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("device_id_or_group_id", "") : null;
        this.mDeviceOrGroupId = string != null ? string : "";
        Bundle arguments2 = getArguments();
        boolean z11 = false;
        if (arguments2 != null && arguments2.getBoolean("is_group", false)) {
            z11 = true;
        }
        this.mIsGroup = z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void cd() {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.view.home.dialog.HomeItemRemoveFragment.cd():void");
    }

    private final void gd() {
        getMBinding().f32604o.setText(getString(R.string.home_group_device_empty_remove));
        getMBinding().f32603k.setText(getString(R.string.remove_group_instr));
        getMBinding().f32603k.setVisibility(0);
        getMBinding().f32599e.setVisibility(8);
        getMBinding().f32602i.setVisibility(8);
        getMBinding().f32598d.setVisibility(8);
        getMBinding().f32597c.setVisibility(8);
        getMBinding().f32600f.setVisibility(8);
    }

    public static final HomeItemRemoveFragment jd(String str, boolean z11) {
        return INSTANCE.a(str, z11);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f50776o.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_device_remove;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(true).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public String getTagName() {
        return "DeviceRemoveFragment";
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        getMBinding().d(this);
        Zc();
        if (this.mIsGroup) {
            gd();
        } else {
            cd();
        }
    }

    public final void kd() {
        String strH = ac0.a.h(this.mDeviceOrGroupId);
        zb0.a aVar = new zb0.a(getContext(), "CameraLiveConfig");
        if (j.c(aVar.f(strH, ""), "")) {
            return;
        }
        aVar.k(strH, "");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.img_close) {
            dismissAllowingStateLoss();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_remove_device) {
            b bVar = this.mOnItemRemoveCallback;
            if (bVar != null) {
                bVar.a(this.mIsGroup, this.mDeviceOrGroupId);
            }
            dismissAllowingStateLoss();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void pd(b callback) {
        j.h(callback, "callback");
        this.mOnItemRemoveCallback = callback;
    }
}
