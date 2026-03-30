package j1;

import com.cronutils.model.Cron;
import com.cronutils.model.definition.CronDefinition;
import com.cronutils.model.field.definition.FieldDefinition;
import com.google.common.collect.ImmutableList;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CronParser.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Integer, List<b>> f79718a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CronDefinition f79719b;

    public a(CronDefinition cronDefinition) {
        this.f79719b = (CronDefinition) k1.a.b(cronDefinition, "CronDefinition must not be null");
        a(cronDefinition);
    }

    private void a(CronDefinition cronDefinition) {
        ArrayList<b> arrayList = new ArrayList();
        for (FieldDefinition fieldDefinition : cronDefinition.getFieldDefinitions()) {
            arrayList.add(new b(fieldDefinition.getFieldName(), fieldDefinition.getConstraints(), fieldDefinition.isOptional()));
        }
        Collections.sort(arrayList, b.a());
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (b bVar : arrayList) {
            if (bVar.c()) {
                ImmutableList immutableListK = aVarBuilder.k();
                this.f79718a.put(Integer.valueOf(immutableListK.size()), immutableListK);
            }
            aVarBuilder.a(bVar);
        }
        ImmutableList immutableListK2 = aVarBuilder.k();
        this.f79718a.put(Integer.valueOf(immutableListK2.size()), immutableListK2);
    }

    public Cron b(String str) {
        k1.a.b(str, "Expression must not be null");
        String strTrim = str.replaceAll("\\s+", SSLClient.WHITE_SPACE).trim();
        if (k1.b.b(strTrim)) {
            throw new IllegalArgumentException("Empty expression!");
        }
        String[] strArrSplit = strTrim.toUpperCase().split(SSLClient.WHITE_SPACE);
        int length = strArrSplit.length;
        List<b> list = this.f79718a.get(Integer.valueOf(length));
        if (list == null) {
            throw new IllegalArgumentException(String.format("Cron expression contains %s parts but we expect one of %s", Integer.valueOf(length), this.f79718a.keySet()));
        }
        try {
            int size = list.size();
            ArrayList arrayList = new ArrayList(size + 1);
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(list.get(i11).d(strArrSplit[i11]));
            }
            return new Cron(this.f79719b, arrayList).validate();
        } catch (IllegalArgumentException e11) {
            throw new IllegalArgumentException(String.format("Failed to parse '%s'. %s", str, e11.getMessage()), e11);
        }
    }
}
