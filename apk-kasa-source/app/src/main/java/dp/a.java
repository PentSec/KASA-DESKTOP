package dp;

import com.tplink.iot.aclauth.model.AclAuthResultEnum;
import com.tplink.iot.aclauth.model.CancelAclAuthResultEnum;
import g20.b;
import g80.u;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AclAuthModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000\u001a\u0014\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¨\u0006\u0007"}, d2 = {"Lg20/b;", "", "dataWrapper", "Lcom/tplink/iot/aclauth/model/AclAuthResultEnum;", "a", "Lcom/tplink/iot/aclauth/model/CancelAclAuthResultEnum;", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final AclAuthResultEnum a(b<Boolean> dataWrapper) {
        j.h(dataWrapper, "dataWrapper");
        if (j.c(dataWrapper.a(), Boolean.TRUE)) {
            return AclAuthResultEnum.SUCCESS;
        }
        int iA = u.a(dataWrapper.b());
        AclAuthResultEnum aclAuthResultEnum = AclAuthResultEnum.ACCOUNT_ALREADY_AUTHORIZED;
        return iA == aclAuthResultEnum.getCode() ? aclAuthResultEnum : AclAuthResultEnum.COMMON_FAIL;
    }

    public static final CancelAclAuthResultEnum b(b<Boolean> dataWrapper) {
        j.h(dataWrapper, "dataWrapper");
        if (j.c(dataWrapper.a(), Boolean.TRUE)) {
            return CancelAclAuthResultEnum.SUCCESS;
        }
        int iA = u.a(dataWrapper.b());
        CancelAclAuthResultEnum cancelAclAuthResultEnum = CancelAclAuthResultEnum.ACCOUNT_NOT_AUTHORIZED;
        return iA == cancelAclAuthResultEnum.getCode() ? cancelAclAuthResultEnum : CancelAclAuthResultEnum.COMMON_FAIL;
    }
}
