package com.tplink.iot.aclauth.utils;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.Utils.extension.l;
import com.tplink.iot.Utils.extension.u;
import com.tplink.iot.cloud.bean.aclauth.result.AclAuthResult;
import com.tplink.iot.cloud.bean.aclauth.result.AclAuthStatusResult;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.kasa_android.R;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import rf0.b;

/* JADX INFO: compiled from: AclAuthUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0000\u001a\u0012\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004\u001a\n\u0010\t\u001a\u00020\u0001*\u00020\b\u001a\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\b\u0012\u0004\u0012\u00020\u000b0\n\u001a\u0014\u0010\u0010\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u001a\u001e\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/cloud/bean/aclauth/result/AclAuthStatusResult;", "", "c", "e", "Landroid/content/Context;", "context", "", "a", "Lcom/tplink/iot/cloud/bean/aclauth/result/AclAuthResult;", "d", "", "Lcom/tplink/iot/cloud/bean/thing/common/ThingInfo;", "g", "Lkotlin/Function0;", "Lpf0/j;", "action", "b", "Landroidx/fragment/app/FragmentActivity;", "activity", "okAction", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class AclAuthUtilsKt {

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return b.a(((ThingInfo) t11).getNickname(), ((ThingInfo) t12).getNickname());
        }
    }

    public static final String a(AclAuthStatusResult aclAuthStatusResult, Context context) {
        j.h(aclAuthStatusResult, "<this>");
        j.h(context, "context");
        if (c(aclAuthStatusResult)) {
            String string = context.getString(R.string.auth_authorized);
            j.g(string, "{\n        context.getStr…ng.auth_authorized)\n    }");
            return string;
        }
        String string2 = context.getString(R.string.auth_unauthorized);
        j.g(string2, "{\n        context.getStr….auth_unauthorized)\n    }");
        return string2;
    }

    public static final void b(yf0.a<pf0.j> action) {
        j.h(action, "action");
    }

    public static final boolean c(AclAuthStatusResult aclAuthStatusResult) {
        j.h(aclAuthStatusResult, "<this>");
        return aclAuthStatusResult.getStatus() == 1;
    }

    public static final boolean d(AclAuthResult aclAuthResult) {
        j.h(aclAuthResult, "<this>");
        return aclAuthResult.getCode() == 0;
    }

    public static final boolean e(AclAuthStatusResult aclAuthStatusResult) {
        j.h(aclAuthStatusResult, "<this>");
        return aclAuthStatusResult.getStatus() == 0;
    }

    public static final void f(FragmentActivity fragmentActivity, final yf0.a<pf0.j> okAction) {
        j.h(okAction, "okAction");
        if (fragmentActivity != null) {
            l.I(fragmentActivity, new yf0.l<u, pf0.j>() { // from class: com.tplink.iot.aclauth.utils.AclAuthUtilsKt$showAclAuthMaybeLaterRemindDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(u uVar) {
                    invoke2(uVar);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(u showTPMaterialDialogV3) {
                    j.h(showTPMaterialDialogV3, "$this$showTPMaterialDialogV3");
                    showTPMaterialDialogV3.l(R.string.auth_authorize_later_hint_tapo);
                    int btnColorBlue = showTPMaterialDialogV3.getBtnColorBlue();
                    final yf0.a<pf0.j> aVar = okAction;
                    showTPMaterialDialogV3.i(R.string.common_ok, btnColorBlue, new yf0.a<pf0.j>() { // from class: com.tplink.iot.aclauth.utils.AclAuthUtilsKt$showAclAuthMaybeLaterRemindDialog$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // yf0.a
                        public /* bridge */ /* synthetic */ pf0.j invoke() {
                            invoke2();
                            return pf0.j.f86523a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            aVar.invoke();
                        }
                    });
                }
            });
        }
    }

    public static final List<ThingInfo> g(List<? extends ThingInfo> list) {
        j.h(list, "<this>");
        return CollectionsKt___CollectionsKt.i0(list, new a());
    }
}
