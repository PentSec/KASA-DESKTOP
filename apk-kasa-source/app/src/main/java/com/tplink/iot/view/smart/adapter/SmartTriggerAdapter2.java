package com.tplink.iot.view.smart.adapter;

import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ay.d;
import ay.e;
import ay.h;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.cloud.bean.smart.common.SmartScheduleSetting;
import com.tplink.iot.cloud.bean.smart.common.SmartTerminalTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import com.tplink.iot.view.smart.adapter.SmartTriggerAdapter2;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.iot.view.smart.utils.g;
import com.tplink.iot.view.smart.utils.i;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import com.tplinkra.common.utils.Utils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.m;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import pf0.f;

/* JADX INFO: compiled from: SmartTriggerAdapter2.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 -2\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0003\u0011\u0016.B\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b+\u0010,J\u001c\u0010\u0007\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001c\u0010\u000b\u001a\u00020\n2\n\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0012\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006/"}, d2 = {"Lcom/tplink/iot/view/smart/adapter/SmartTriggerAdapter2;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tplink/iot/view/smart/adapter/SmartTriggerAdapter2$TriggerHolder;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "holder", "position", "Lpf0/j;", "s", "getItemCount", "Lcom/tplink/iot/cloud/bean/smart/common/SmartTrigger;", "smartTrigger", "v", "Landroidx/fragment/app/FragmentActivity;", "a", "Landroidx/fragment/app/FragmentActivity;", "mActivity", "", "Lay/h;", "b", "Ljava/util/List;", "mItems", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "c", "Lpf0/f;", "q", "()Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "mActionSetupViewModel", "Lcom/tplink/iot/view/smart/utils/SmartThingTriggerUtils$a;", "d", "Lcom/tplink/iot/view/smart/utils/SmartThingTriggerUtils$a;", "mTextHelper", "Lcom/tplink/iot/view/smart/adapter/SmartTriggerAdapter2$b;", "e", "Lcom/tplink/iot/view/smart/adapter/SmartTriggerAdapter2$b;", "r", "()Lcom/tplink/iot/view/smart/adapter/SmartTriggerAdapter2$b;", "u", "(Lcom/tplink/iot/view/smart/adapter/SmartTriggerAdapter2$b;)V", "triggerItemClickListener", "<init>", "(Landroidx/fragment/app/FragmentActivity;)V", "f", "TriggerHolder", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartTriggerAdapter2 extends RecyclerView.Adapter<TriggerHolder> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f57598g = {R.string.tip_device_offline, R.string.smart_action_double_click_disabled, R.string.smart_action_tapo_care_not_applied_to_device_hint, R.string.smart_action_tapo_care_subscription_expired_hint, R.string.live_list_camera_state_local, R.string.smart_lighting_mode_enabled};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final FragmentActivity mActivity;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<h> mItems;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f mActionSetupViewModel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final SmartThingTriggerUtils.a mTextHelper;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private b triggerItemClickListener;

    /* JADX INFO: compiled from: SmartTriggerAdapter2.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u00109\u001a\u000206¢\u0006\u0004\b:\u0010;J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0006H\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\bH\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\nH\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\fH\u0002J\u0018\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u0004H\u0002J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010\u0018\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0019H\u0002J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0019H\u0002J\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0019R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010&R\u0016\u0010/\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010&R\u0016\u00101\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010&R\u0016\u00103\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010 R\u0016\u00105\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010&R\u0016\u00108\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u00107¨\u0006<"}, d2 = {"Lcom/tplink/iot/view/smart/adapter/SmartTriggerAdapter2$TriggerHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lay/c;", "item", "Lpf0/j;", "o", "Lay/b;", "n", "Lay/f;", "r", "Lay/e;", "q", "Lay/d;", "p", "", "avatarUrl", "", "isShortcut", "z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/iot/cloud/bean/smart/common/SmartTerminalTrigger;", "smartTerminalTrigger", "t", "text", "u", "Lay/h;", "v", "x", "s", "m", "Landroid/widget/ImageView;", "a", "Landroid/widget/ImageView;", "mTaskIcon", "b", "mRightImage", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "mWithOneTap", "Landroid/widget/LinearLayout;", "d", "Landroid/widget/LinearLayout;", "mTriggerTimeLl", "e", "mItemTitleHint", "f", "mDescription", "g", "mTimeSchedule", "i", "mTriggerIconsImageView", "k", "mCurrentTerminalNotTrigger", "Landroid/view/View;", "Landroid/view/View;", "mBottomDivider", "view", "<init>", "(Lcom/tplink/iot/view/smart/adapter/SmartTriggerAdapter2;Landroid/view/View;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class TriggerHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private ImageView mTaskIcon;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private ImageView mRightImage;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private TextView mWithOneTap;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private LinearLayout mTriggerTimeLl;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private TextView mItemTitleHint;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private TextView mDescription;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private TextView mTimeSchedule;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private ImageView mTriggerIconsImageView;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private TextView mCurrentTerminalNotTrigger;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private View mBottomDivider;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ SmartTriggerAdapter2 f57614p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TriggerHolder(SmartTriggerAdapter2 smartTriggerAdapter2, View view) {
            super(view);
            j.h(view, "view");
            this.f57614p = smartTriggerAdapter2;
            View viewFindViewById = this.itemView.findViewById(R.id.iv_item_trigger_icon);
            j.g(viewFindViewById, "itemView.findViewById(R.id.iv_item_trigger_icon)");
            this.mTaskIcon = (ImageView) viewFindViewById;
            View viewFindViewById2 = this.itemView.findViewById(R.id.iv_item_right_icon);
            j.g(viewFindViewById2, "itemView.findViewById(R.id.iv_item_right_icon)");
            this.mRightImage = (ImageView) viewFindViewById2;
            View viewFindViewById3 = this.itemView.findViewById(R.id.item_with_one_tap);
            j.g(viewFindViewById3, "itemView.findViewById(R.id.item_with_one_tap)");
            this.mWithOneTap = (TextView) viewFindViewById3;
            View viewFindViewById4 = this.itemView.findViewById(R.id.ll_item_text);
            j.g(viewFindViewById4, "itemView.findViewById(R.id.ll_item_text)");
            this.mTriggerTimeLl = (LinearLayout) viewFindViewById4;
            View viewFindViewById5 = this.itemView.findViewById(R.id.item_title_hint);
            j.g(viewFindViewById5, "itemView.findViewById(R.id.item_title_hint)");
            this.mItemTitleHint = (TextView) viewFindViewById5;
            View viewFindViewById6 = this.itemView.findViewById(R.id.item_time_and_offset);
            j.g(viewFindViewById6, "itemView.findViewById(R.id.item_time_and_offset)");
            this.mDescription = (TextView) viewFindViewById6;
            View viewFindViewById7 = this.itemView.findViewById(R.id.item_time_schedule);
            j.g(viewFindViewById7, "itemView.findViewById(R.id.item_time_schedule)");
            this.mTimeSchedule = (TextView) viewFindViewById7;
            View viewFindViewById8 = this.itemView.findViewById(R.id.iv_trigger_icons);
            j.g(viewFindViewById8, "itemView.findViewById(R.id.iv_trigger_icons)");
            this.mTriggerIconsImageView = (ImageView) viewFindViewById8;
            View viewFindViewById9 = this.itemView.findViewById(R.id.current_terminal_not_enabled);
            j.g(viewFindViewById9, "itemView.findViewById(R.…ent_terminal_not_enabled)");
            this.mCurrentTerminalNotTrigger = (TextView) viewFindViewById9;
            View viewFindViewById10 = this.itemView.findViewById(R.id.bottom_divider);
            j.g(viewFindViewById10, "itemView.findViewById(R.id.bottom_divider)");
            this.mBottomDivider = viewFindViewById10;
        }

        private final void A() {
            this.mDescription.setCompoundDrawablesWithIntrinsicBounds(u(this.mDescription.getText().toString()) ? ResourcesCompat.getDrawable(this.f57614p.mActivity.getResources(), R.mipmap.smart_warning_icon, null) : null, (Drawable) null, (Drawable) null, (Drawable) null);
        }

        private final void n(ay.b bVar) {
            this.mWithOneTap.setVisibility(8);
            this.mTriggerTimeLl.setVisibility(0);
            this.mTimeSchedule.setVisibility(8);
            this.mTriggerIconsImageView.setVisibility(8);
            this.mItemTitleHint.setText(i.d(this.f57614p.mActivity, bVar.getScheduleSetting()));
            this.mDescription.setText(i.c(this.f57614p.mActivity, bVar.getScheduleSetting()));
            String[] AUTOMATION_AVATARS = SmartRepository.F;
            j.g(AUTOMATION_AVATARS, "AUTOMATION_AVATARS");
            Object objS = m.s(AUTOMATION_AVATARS);
            j.g(objS, "AUTOMATION_AVATARS.first()");
            z((String) objS, false);
            v(bVar);
            x(bVar);
        }

        private final void o(ay.c cVar) {
            this.mWithOneTap.setVisibility(0);
            this.mTriggerTimeLl.setVisibility(8);
            this.mTriggerIconsImageView.setVisibility(8);
            String[] SHORTCUT_AVATARS = SmartRepository.G;
            j.g(SHORTCUT_AVATARS, "SHORTCUT_AVATARS");
            Object objS = m.s(SHORTCUT_AVATARS);
            j.g(objS, "SHORTCUT_AVATARS.first()");
            z((String) objS, true);
            x(cVar);
        }

        private final void p(d dVar) {
            this.mTimeSchedule.setVisibility(8);
            this.mDescription.setVisibility(8);
            this.mItemTitleHint.setText(s(dVar.getTerminalTrigger()));
            this.mCurrentTerminalNotTrigger.setVisibility(!Utils.O(this.f57614p.q().f62209p4.getValue(), false) || !t(dVar.getTerminalTrigger()) ? 0 : 8);
            String str = SmartRepository.F[3];
            j.g(str, "SmartRepository.AUTOMATION_AVATARS[3]");
            z(str, false);
            v(dVar);
            x(dVar);
        }

        private final void q(e eVar) {
            this.mWithOneTap.setVisibility(8);
            this.mTriggerTimeLl.setVisibility(0);
            this.mTimeSchedule.setVisibility(8);
            this.mTriggerIconsImageView.setVisibility(8);
            List<SmartThingTrigger> listC = eVar.c();
            BaseALIoTDevice baseALIoTDeviceO = this.f57614p.q().O(eVar.getThingName());
            SmartThingTrigger smartThingTrigger = (SmartThingTrigger) CollectionsKt___CollectionsKt.N(listC);
            this.mItemTitleHint.setText(smartThingTrigger != null ? com.tplink.iot.view.smart.utils.f.h(smartThingTrigger, this.f57614p.mActivity, baseALIoTDeviceO) : null);
            q.y(this.f57614p.mActivity, baseALIoTDeviceO, this.mTaskIcon);
            this.mDescription.setText(SmartThingTriggerUtils.f57747a.G(listC, baseALIoTDeviceO, new SmartThingTriggerUtils.b().b(true), this.f57614p.mTextHelper, this.mTriggerIconsImageView));
            v(eVar);
            x(eVar);
        }

        private final void r(ay.f fVar) {
            this.mWithOneTap.setVisibility(8);
            this.mTriggerTimeLl.setVisibility(0);
            this.mTimeSchedule.setVisibility(8);
            this.mTriggerIconsImageView.setVisibility(8);
            SmartThingTrigger thingTrigger = fVar.getThingTrigger();
            BaseALIoTDevice baseALIoTDeviceO = this.f57614p.q().O(thingTrigger.getThingName());
            this.mItemTitleHint.setText(com.tplink.iot.view.smart.utils.f.h(thingTrigger, this.f57614p.mActivity, baseALIoTDeviceO));
            q.y(this.f57614p.mActivity, baseALIoTDeviceO, this.mTaskIcon);
            this.mDescription.setText(SmartThingTriggerUtils.H(thingTrigger, baseALIoTDeviceO, new SmartThingTriggerUtils.b().b(true), this.f57614p.mTextHelper));
            ThingEventParams event = thingTrigger.getEvent();
            if (j.c("smartSingleClick", event != null ? event.getName() : null)) {
                this.mRightImage.setVisibility(8);
                return;
            }
            this.mRightImage.setVisibility(0);
            v(fVar);
            x(fVar);
        }

        private final String s(SmartTerminalTrigger smartTerminalTrigger) {
            String str;
            j.e(smartTerminalTrigger);
            if (j.c(smartTerminalTrigger.getPlaceCondition().getEventType(), "ENTER")) {
                str = "[" + this.f57614p.mActivity.getString(R.string.geofencing_smart_trigger_arrive_title);
            } else {
                str = "[" + this.f57614p.mActivity.getString(R.string.geofencing_smart_trigger_leave_title);
            }
            return (str + "] ") + smartTerminalTrigger.getPlaceCondition().getPlaceInfo().getName();
        }

        private final boolean t(SmartTerminalTrigger smartTerminalTrigger) {
            if (smartTerminalTrigger == null || smartTerminalTrigger.getPlaceCondition() == null || smartTerminalTrigger.getPlaceCondition().getTerminalIds() == null) {
                return false;
            }
            return smartTerminalTrigger.getPlaceCondition().getTerminalIds().contains(com.tplink.libbaseui.base.core.h.f64140b);
        }

        private final boolean u(String text) {
            for (int i11 : SmartTriggerAdapter2.f57598g) {
                if (j.c(this.f57614p.mActivity.getString(i11), text)) {
                    return true;
                }
            }
            return false;
        }

        private final void v(final h hVar) {
            View view = this.itemView;
            final SmartTriggerAdapter2 smartTriggerAdapter2 = this.f57614p;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.adapter.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SmartTriggerAdapter2.TriggerHolder.w(smartTriggerAdapter2, hVar, this, view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void w(SmartTriggerAdapter2 this$0, h item, TriggerHolder this$1, View view) {
            j.h(this$0, "this$0");
            j.h(item, "$item");
            j.h(this$1, "this$1");
            b triggerItemClickListener = this$0.getTriggerItemClickListener();
            if (triggerItemClickListener != null) {
                triggerItemClickListener.Ba(item, this$1.getBindingAdapterPosition());
            }
        }

        private final void x(final h hVar) {
            ImageView imageView = this.mRightImage;
            final SmartTriggerAdapter2 smartTriggerAdapter2 = this.f57614p;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SmartTriggerAdapter2.TriggerHolder.y(smartTriggerAdapter2, hVar, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void y(SmartTriggerAdapter2 this$0, h item, View view) {
            j.h(this$0, "this$0");
            j.h(item, "$item");
            b triggerItemClickListener = this$0.getTriggerItemClickListener();
            if (triggerItemClickListener != null) {
                triggerItemClickListener.C9(item);
            }
        }

        private final void z(String str, boolean z11) {
            g.f(this.mTaskIcon, str, z11);
        }

        public final void m(h item) {
            j.h(item, "item");
            this.itemView.setOnClickListener(null);
            this.mRightImage.setVisibility(0);
            this.mDescription.setVisibility(0);
            this.mCurrentTerminalNotTrigger.setVisibility(8);
            this.mTaskIcon.setActivated(true);
            if (item instanceof ay.c) {
                o((ay.c) item);
            } else if (item instanceof ay.b) {
                n((ay.b) item);
            } else if (item instanceof ay.f) {
                r((ay.f) item);
            } else if (item instanceof e) {
                q((e) item);
            } else if (item instanceof d) {
                p((d) item);
            }
            A();
        }
    }

    /* JADX INFO: compiled from: SmartTriggerAdapter2.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\t"}, d2 = {"Lcom/tplink/iot/view/smart/adapter/SmartTriggerAdapter2$b;", "", "Lay/h;", "triggerItem", "Lpf0/j;", "C9", "", "position", "Ba", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void Ba(h hVar, int i11);

        void C9(h hVar);
    }

    /* JADX INFO: compiled from: SmartTriggerAdapter2.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/view/smart/adapter/SmartTriggerAdapter2$c", "Lcom/tplink/iot/view/smart/utils/SmartThingTriggerUtils$a;", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements SmartThingTriggerUtils.a {
        c() {
        }

        @Override // com.tplink.iot.view.smart.utils.SmartThingTriggerUtils.a
        public boolean a() {
            return SmartTriggerAdapter2.this.q().V0();
        }
    }

    public SmartTriggerAdapter2(final FragmentActivity mActivity) {
        j.h(mActivity, "mActivity");
        this.mActivity = mActivity;
        this.mItems = new ArrayList();
        final yf0.a aVar = null;
        this.mActionSetupViewModel = new ViewModelLazy(kotlin.jvm.internal.m.b(ActionSetupViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.view.smart.adapter.SmartTriggerAdapter2$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = mActivity.getViewModelStore();
                j.g(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.view.smart.adapter.SmartTriggerAdapter2$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = mActivity.getDefaultViewModelProviderFactory();
                j.g(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }, new yf0.a<CreationExtras>() { // from class: com.tplink.iot.view.smart.adapter.SmartTriggerAdapter2$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                yf0.a aVar2 = aVar;
                if (aVar2 != null && (creationExtras = (CreationExtras) aVar2.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = mActivity.getDefaultViewModelCreationExtras();
                j.g(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        });
        this.mTextHelper = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActionSetupViewModel q() {
        return (ActionSetupViewModel) this.mActionSetupViewModel.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mItems.size();
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final b getTriggerItemClickListener() {
        return this.triggerItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(TriggerHolder holder, int i11) {
        j.h(holder, "holder");
        holder.m(this.mItems.get(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public TriggerHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.layout_item_smart_trigger2, parent, false);
        j.g(itemView, "itemView");
        return new TriggerHolder(this, itemView);
    }

    public final void u(b bVar) {
        this.triggerItemClickListener = bVar;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void v(SmartTrigger smartTrigger) {
        this.mItems.clear();
        if (smartTrigger == null) {
            notifyDataSetChanged();
            return;
        }
        if (smartTrigger.isManual()) {
            this.mItems.add(new ay.c());
        } else {
            List<SmartScheduleSetting> schedules = smartTrigger.getSchedules();
            if (schedules == null) {
                schedules = r.i();
            }
            List<SmartThingTrigger> things = smartTrigger.getThings();
            if (things == null) {
                things = r.i();
            }
            List<SmartTerminalTrigger> terminals = smartTrigger.getTerminals();
            if (terminals == null) {
                terminals = r.i();
            }
            for (SmartScheduleSetting scheduleSetting : schedules) {
                List<h> list = this.mItems;
                j.g(scheduleSetting, "scheduleSetting");
                list.add(new ay.b(scheduleSetting));
            }
            Iterator<Map.Entry<String, ay.g>> it = com.tplink.iot.view.smart.utils.f.a(things).entrySet().iterator();
            while (it.hasNext()) {
                this.mItems.addAll(it.next().getValue().b());
            }
            for (SmartTerminalTrigger terminalTrigger : terminals) {
                List<h> list2 = this.mItems;
                j.g(terminalTrigger, "terminalTrigger");
                list2.add(new d(terminalTrigger));
            }
        }
        notifyDataSetChanged();
    }
}
