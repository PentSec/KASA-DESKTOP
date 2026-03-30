package f9;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.accountmanagement.electiveconsent.ElectiveConsentType;
import com.tplink.hellotp.features.legalconsent.ConsentSource;
import com.tplink.hellotp.features.legalconsent.ConsentStatus;
import com.tplinkra.legalese.model.ConsentEntry;
import com.tplinkra.legalese.model.UserConsent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ElectiveConsentHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static List<ConsentEntry> a(Map<ElectiveConsentType, Boolean> map, zd0.a aVar) {
        ArrayList arrayList = new ArrayList();
        for (ElectiveConsentType electiveConsentType : map.keySet()) {
            arrayList.add(b(electiveConsentType, map.get(electiveConsentType).booleanValue(), aVar));
        }
        return arrayList;
    }

    public static ConsentEntry b(ElectiveConsentType electiveConsentType, boolean z11, zd0.a aVar) {
        return ConsentEntry.builder().name(electiveConsentType.getValue()).status((z11 ? ConsentStatus.ACCEPTED : ConsentStatus.DECLINED).getValue()).timestamp(Long.valueOf(System.currentTimeMillis())).source(ConsentSource.APP.getValue()).terminalId(aVar.X()).build();
    }

    @Nullable
    public static ConsentEntry c(UserConsent userConsent, ElectiveConsentType electiveConsentType) {
        List<ConsentEntry> consentEntries;
        if (userConsent == null || (consentEntries = userConsent.getConsentEntries()) == null) {
            return null;
        }
        for (ConsentEntry consentEntry : consentEntries) {
            if (electiveConsentType.getValue().equalsIgnoreCase(consentEntry.getName())) {
                return consentEntry;
            }
        }
        return null;
    }

    public static boolean d(ConsentEntry consentEntry) {
        return consentEntry != null && ConsentStatus.ACCEPTED.getValue().equalsIgnoreCase(consentEntry.getStatus());
    }
}
