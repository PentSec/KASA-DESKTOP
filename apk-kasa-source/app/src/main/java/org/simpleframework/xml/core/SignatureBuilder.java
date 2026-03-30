package org.simpleframework.xml.core;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
class SignatureBuilder {
    private final Constructor factory;
    private final ParameterTable table = new ParameterTable();

    private static class ParameterList extends ArrayList<Parameter> {
        public ParameterList() {
        }

        public ParameterList(ParameterList parameterList) {
            super(parameterList);
        }
    }

    private static class ParameterTable extends ArrayList<ParameterList> {
        /* JADX INFO: Access modifiers changed from: private */
        public int height() {
            if (width() > 0) {
                return get(0).size();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int width() {
            return size();
        }

        public void insert(Parameter parameter, int i11) {
            ParameterList parameterList = get(i11);
            if (parameterList != null) {
                parameterList.add(parameter);
            }
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
        public ParameterList get(int i11) {
            for (int size = size(); size <= i11; size++) {
                add(new ParameterList());
            }
            return (ParameterList) super.get(i11);
        }

        public Parameter get(int i11, int i12) {
            return get(i11).get(i12);
        }
    }

    public SignatureBuilder(Constructor constructor) {
        this.factory = constructor;
    }

    private List<Signature> create() throws Exception {
        ArrayList arrayList = new ArrayList();
        Signature signature = new Signature(this.factory);
        if (isValid()) {
            arrayList.add(signature);
        }
        return arrayList;
    }

    private void populate(ParameterTable parameterTable, ParameterList parameterList, int i11) {
        ParameterList parameterList2 = this.table.get(i11);
        int size = parameterList.size();
        int size2 = parameterList2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            for (int i13 = 0; i13 < size; i13++) {
                parameterTable.get(i13).add(parameterList.get(i13));
            }
            parameterTable.get(i11).add(parameterList2.get(i12));
        }
    }

    public List<Signature> build() throws Exception {
        return build(new ParameterTable());
    }

    public void insert(Parameter parameter, int i11) {
        this.table.insert(parameter, i11);
    }

    public boolean isValid() {
        return this.factory.getParameterTypes().length == this.table.width();
    }

    private List<Signature> build(ParameterTable parameterTable) throws Exception {
        if (this.table.isEmpty()) {
            return create();
        }
        build(parameterTable, 0);
        return create(parameterTable);
    }

    private List<Signature> create(ParameterTable parameterTable) throws Exception {
        ArrayList arrayList = new ArrayList();
        int iHeight = parameterTable.height();
        int iWidth = parameterTable.width();
        for (int i11 = 0; i11 < iHeight; i11++) {
            Signature signature = new Signature(this.factory);
            for (int i12 = 0; i12 < iWidth; i12++) {
                Parameter parameter = parameterTable.get(i12, i11);
                String path = parameter.getPath();
                if (!signature.contains(parameter.getKey())) {
                    signature.add(parameter);
                } else {
                    throw new ConstructorException("Parameter '%s' is a duplicate in %s", path, this.factory);
                }
            }
            arrayList.add(signature);
        }
        return arrayList;
    }

    private void build(ParameterTable parameterTable, int i11) {
        build(parameterTable, new ParameterList(), i11);
    }

    private void build(ParameterTable parameterTable, ParameterList parameterList, int i11) {
        ParameterList parameterList2 = this.table.get(i11);
        int size = parameterList2.size();
        if (this.table.width() - 1 <= i11) {
            populate(parameterTable, parameterList, i11);
            return;
        }
        for (int i12 = 0; i12 < size; i12++) {
            ParameterList parameterList3 = new ParameterList(parameterList);
            if (parameterList != null) {
                parameterList3.add(parameterList2.get(i12));
                build(parameterTable, parameterList3, i11 + 1);
            }
        }
    }
}
