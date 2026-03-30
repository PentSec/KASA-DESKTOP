package com.google.protobuf;

import com.google.protobuf.DescriptorProtos;
import com.google.protobuf.TextFormat;
import com.google.protobuf.WireFormat;
import com.google.protobuf.e0;
import com.google.protobuf.f0;
import com.google.protobuf.v;
import com.google.protobuf.w;
import io.netty.util.internal.StringUtil;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class Descriptors {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f8641a = Logger.getLogger(Descriptors.class.getName());

    private static final class DescriptorPool {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f8643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<String, e> f8644c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map<a, FieldDescriptor> f8645d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Map<a, d> f8646e = new HashMap();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<FileDescriptor> f8642a = new HashSet();

        enum SearchFilter {
            TYPES_ONLY,
            AGGREGATES_ONLY,
            ALL_SYMBOLS
        }

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final e f8648a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f8649b;

            a(e eVar, int i11) {
                this.f8648a = eVar;
                this.f8649b = i11;
            }

            public boolean equals(Object obj) {
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f8648a == aVar.f8648a && this.f8649b == aVar.f8649b;
            }

            public int hashCode() {
                return (this.f8648a.hashCode() * 65535) + this.f8649b;
            }
        }

        private static final class b extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f8650a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f8651b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final FileDescriptor f8652c;

            b(String str, String str2, FileDescriptor fileDescriptor) {
                this.f8652c = fileDescriptor;
                this.f8651b = str2;
                this.f8650a = str;
            }

            @Override // com.google.protobuf.Descriptors.e
            public FileDescriptor a() {
                return this.f8652c;
            }

            @Override // com.google.protobuf.Descriptors.e
            public String b() {
                return this.f8651b;
            }

            @Override // com.google.protobuf.Descriptors.e
            public e0 c() {
                return this.f8652c.c();
            }

            @Override // com.google.protobuf.Descriptors.e
            public String getName() {
                return this.f8650a;
            }
        }

        DescriptorPool(FileDescriptor[] fileDescriptorArr, boolean z11) {
            this.f8643b = z11;
            for (int i11 = 0; i11 < fileDescriptorArr.length; i11++) {
                this.f8642a.add(fileDescriptorArr[i11]);
                i(fileDescriptorArr[i11]);
            }
            for (FileDescriptor fileDescriptor : this.f8642a) {
                try {
                    e(fileDescriptor.n(), fileDescriptor);
                } catch (DescriptorValidationException e11) {
                    throw new AssertionError(e11);
                }
            }
        }

        private void i(FileDescriptor fileDescriptor) {
            for (FileDescriptor fileDescriptor2 : fileDescriptor.p()) {
                if (this.f8642a.add(fileDescriptor2)) {
                    i(fileDescriptor2);
                }
            }
        }

        static void m(e eVar) throws DescriptorValidationException {
            String name = eVar.getName();
            a aVar = null;
            if (name.length() == 0) {
                throw new DescriptorValidationException(eVar, "Missing name.", aVar);
            }
            boolean z11 = true;
            for (int i11 = 0; i11 < name.length(); i11++) {
                char cCharAt = name.charAt(i11);
                if (cCharAt >= 128) {
                    z11 = false;
                }
                if (!Character.isLetter(cCharAt) && cCharAt != '_' && (!Character.isDigit(cCharAt) || i11 <= 0)) {
                    z11 = false;
                }
            }
            if (z11) {
                return;
            }
            throw new DescriptorValidationException(eVar, StringUtil.DOUBLE_QUOTE + name + "\" is not a valid identifier.", aVar);
        }

        void c(d dVar) {
            a aVar = new a(dVar.g(), dVar.getNumber());
            d dVarPut = this.f8646e.put(aVar, dVar);
            if (dVarPut != null) {
                this.f8646e.put(aVar, dVarPut);
            }
        }

        void d(FieldDescriptor fieldDescriptor) throws DescriptorValidationException {
            a aVar = new a(fieldDescriptor.l(), fieldDescriptor.getNumber());
            FieldDescriptor fieldDescriptorPut = this.f8645d.put(aVar, fieldDescriptor);
            if (fieldDescriptorPut == null) {
                return;
            }
            this.f8645d.put(aVar, fieldDescriptorPut);
            throw new DescriptorValidationException(fieldDescriptor, "Field number " + fieldDescriptor.getNumber() + " has already been used in \"" + fieldDescriptor.l().b() + "\" by field \"" + fieldDescriptorPut.getName() + "\".", (a) null);
        }

        void e(String str, FileDescriptor fileDescriptor) throws DescriptorValidationException {
            String strSubstring;
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf == -1) {
                strSubstring = str;
            } else {
                e(str.substring(0, iLastIndexOf), fileDescriptor);
                strSubstring = str.substring(iLastIndexOf + 1);
            }
            e eVarPut = this.f8644c.put(str, new b(strSubstring, str, fileDescriptor));
            if (eVarPut != null) {
                this.f8644c.put(str, eVarPut);
                if (eVarPut instanceof b) {
                    return;
                }
                throw new DescriptorValidationException(fileDescriptor, StringUtil.DOUBLE_QUOTE + strSubstring + "\" is already defined (as something other than a package) in file \"" + eVarPut.a().getName() + "\".", (a) null);
            }
        }

        void f(e eVar) throws DescriptorValidationException {
            m(eVar);
            String strB = eVar.b();
            int iLastIndexOf = strB.lastIndexOf(46);
            e eVarPut = this.f8644c.put(strB, eVar);
            if (eVarPut != null) {
                this.f8644c.put(strB, eVarPut);
                a aVar = null;
                if (eVar.a() != eVarPut.a()) {
                    throw new DescriptorValidationException(eVar, StringUtil.DOUBLE_QUOTE + strB + "\" is already defined in file \"" + eVarPut.a().getName() + "\".", aVar);
                }
                if (iLastIndexOf == -1) {
                    throw new DescriptorValidationException(eVar, StringUtil.DOUBLE_QUOTE + strB + "\" is already defined.", aVar);
                }
                throw new DescriptorValidationException(eVar, StringUtil.DOUBLE_QUOTE + strB.substring(iLastIndexOf + 1) + "\" is already defined in \"" + strB.substring(0, iLastIndexOf) + "\".", aVar);
            }
        }

        e g(String str) {
            return h(str, SearchFilter.ALL_SYMBOLS);
        }

        e h(String str, SearchFilter searchFilter) {
            e eVar = this.f8644c.get(str);
            if (eVar != null && (searchFilter == SearchFilter.ALL_SYMBOLS || ((searchFilter == SearchFilter.TYPES_ONLY && k(eVar)) || (searchFilter == SearchFilter.AGGREGATES_ONLY && j(eVar))))) {
                return eVar;
            }
            Iterator<FileDescriptor> it = this.f8642a.iterator();
            while (it.hasNext()) {
                e eVar2 = it.next().f8673i.f8644c.get(str);
                if (eVar2 != null && (searchFilter == SearchFilter.ALL_SYMBOLS || ((searchFilter == SearchFilter.TYPES_ONLY && k(eVar2)) || (searchFilter == SearchFilter.AGGREGATES_ONLY && j(eVar2))))) {
                    return eVar2;
                }
            }
            return null;
        }

        boolean j(e eVar) {
            return (eVar instanceof b) || (eVar instanceof c) || (eVar instanceof b) || (eVar instanceof h);
        }

        boolean k(e eVar) {
            return (eVar instanceof b) || (eVar instanceof c);
        }

        e l(String str, e eVar, SearchFilter searchFilter) throws DescriptorValidationException {
            e eVarH;
            String string;
            if (str.startsWith(".")) {
                string = str.substring(1);
                eVarH = h(string, searchFilter);
            } else {
                int iIndexOf = str.indexOf(46);
                String strSubstring = iIndexOf == -1 ? str : str.substring(0, iIndexOf);
                StringBuilder sb2 = new StringBuilder(eVar.b());
                while (true) {
                    int iLastIndexOf = sb2.lastIndexOf(".");
                    if (iLastIndexOf == -1) {
                        eVarH = h(str, searchFilter);
                        string = str;
                        break;
                    }
                    int i11 = iLastIndexOf + 1;
                    sb2.setLength(i11);
                    sb2.append(strSubstring);
                    e eVarH2 = h(sb2.toString(), SearchFilter.AGGREGATES_ONLY);
                    if (eVarH2 != null) {
                        if (iIndexOf != -1) {
                            sb2.setLength(i11);
                            sb2.append(str);
                            eVarH = h(sb2.toString(), searchFilter);
                        } else {
                            eVarH = eVarH2;
                        }
                        string = sb2.toString();
                    } else {
                        sb2.setLength(iLastIndexOf);
                    }
                }
            }
            if (eVarH != null) {
                return eVarH;
            }
            if (!this.f8643b || searchFilter != SearchFilter.TYPES_ONLY) {
                throw new DescriptorValidationException(eVar, StringUtil.DOUBLE_QUOTE + str + "\" is not defined.", (a) null);
            }
            Descriptors.f8641a.warning("The descriptor for message type \"" + str + "\" can not be found and a placeholder is created for it");
            b bVar = new b(string);
            this.f8642a.add(bVar.a());
            return bVar;
        }
    }

    public static class DescriptorValidationException extends Exception {
        private static final long serialVersionUID = 5750205775490483148L;
        private final String description;
        private final String name;
        private final e0 proto;

        /* synthetic */ DescriptorValidationException(FileDescriptor fileDescriptor, String str, a aVar) {
            this(fileDescriptor, str);
        }

        public String getDescription() {
            return this.description;
        }

        public e0 getProblemProto() {
            return this.proto;
        }

        public String getProblemSymbolName() {
            return this.name;
        }

        /* synthetic */ DescriptorValidationException(e eVar, String str, a aVar) {
            this(eVar, str);
        }

        /* synthetic */ DescriptorValidationException(e eVar, String str, Throwable th2, a aVar) {
            this(eVar, str, th2);
        }

        private DescriptorValidationException(e eVar, String str) {
            super(eVar.b() + ": " + str);
            this.name = eVar.b();
            this.proto = eVar.c();
            this.description = str;
        }

        private DescriptorValidationException(e eVar, String str, Throwable th2) {
            this(eVar, str);
            initCause(th2);
        }

        private DescriptorValidationException(FileDescriptor fileDescriptor, String str) {
            super(fileDescriptor.getName() + ": " + str);
            this.name = fileDescriptor.getName();
            this.proto = fileDescriptor.c();
            this.description = str;
        }
    }

    public static final class FieldDescriptor extends e implements Comparable<FieldDescriptor>, v.b<FieldDescriptor> {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final WireFormat.FieldType[] f8653r = WireFormat.FieldType.values();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f8654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DescriptorProtos.FieldDescriptorProto f8655b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f8656c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f8657d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final FileDescriptor f8658e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final b f8659f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Type f8660g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private b f8661i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private b f8662k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private g f8663o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private c f8664p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Object f8665q;

        public enum JavaType {
            INT(0),
            LONG(0L),
            FLOAT(Float.valueOf(0.0f)),
            DOUBLE(Double.valueOf(0.0d)),
            BOOLEAN(Boolean.FALSE),
            STRING(""),
            BYTE_STRING(ByteString.EMPTY),
            ENUM(null),
            MESSAGE(null);

            private final Object defaultDefault;

            JavaType(Object obj) {
                this.defaultDefault = obj;
            }
        }

        /* JADX WARN: Enum visitor error
        jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT64' uses external variables
        	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
        	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
        	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
        	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
         */
        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        public static final class Type {
            private static final /* synthetic */ Type[] $VALUES;
            public static final Type BOOL;
            public static final Type BYTES;
            public static final Type DOUBLE;
            public static final Type ENUM;
            public static final Type FIXED32;
            public static final Type FIXED64;
            public static final Type FLOAT;
            public static final Type GROUP;
            public static final Type INT32;
            public static final Type INT64;
            public static final Type MESSAGE;
            public static final Type SFIXED32;
            public static final Type SFIXED64;
            public static final Type SINT32;
            public static final Type SINT64;
            public static final Type STRING;
            public static final Type UINT32;
            public static final Type UINT64;
            private JavaType javaType;

            static {
                Type type = new Type("DOUBLE", 0, JavaType.DOUBLE);
                DOUBLE = type;
                Type type2 = new Type("FLOAT", 1, JavaType.FLOAT);
                FLOAT = type2;
                JavaType javaType = JavaType.LONG;
                Type type3 = new Type("INT64", 2, javaType);
                INT64 = type3;
                Type type4 = new Type("UINT64", 3, javaType);
                UINT64 = type4;
                JavaType javaType2 = JavaType.INT;
                Type type5 = new Type("INT32", 4, javaType2);
                INT32 = type5;
                Type type6 = new Type("FIXED64", 5, javaType);
                FIXED64 = type6;
                Type type7 = new Type("FIXED32", 6, javaType2);
                FIXED32 = type7;
                Type type8 = new Type("BOOL", 7, JavaType.BOOLEAN);
                BOOL = type8;
                Type type9 = new Type("STRING", 8, JavaType.STRING);
                STRING = type9;
                JavaType javaType3 = JavaType.MESSAGE;
                Type type10 = new Type("GROUP", 9, javaType3);
                GROUP = type10;
                Type type11 = new Type("MESSAGE", 10, javaType3);
                MESSAGE = type11;
                Type type12 = new Type("BYTES", 11, JavaType.BYTE_STRING);
                BYTES = type12;
                Type type13 = new Type("UINT32", 12, javaType2);
                UINT32 = type13;
                Type type14 = new Type("ENUM", 13, JavaType.ENUM);
                ENUM = type14;
                Type type15 = new Type("SFIXED32", 14, javaType2);
                SFIXED32 = type15;
                Type type16 = new Type("SFIXED64", 15, javaType);
                SFIXED64 = type16;
                Type type17 = new Type("SINT32", 16, javaType2);
                SINT32 = type17;
                Type type18 = new Type("SINT64", 17, javaType);
                SINT64 = type18;
                $VALUES = new Type[]{type, type2, type3, type4, type5, type6, type7, type8, type9, type10, type11, type12, type13, type14, type15, type16, type17, type18};
            }

            private Type(String str, int i11, JavaType javaType) {
                this.javaType = javaType;
            }

            public static Type valueOf(String str) {
                return (Type) java.lang.Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }

            public JavaType getJavaType() {
                return this.javaType;
            }

            public DescriptorProtos.FieldDescriptorProto.Type toProto() {
                return DescriptorProtos.FieldDescriptorProto.Type.forNumber(ordinal() + 1);
            }

            public static Type valueOf(DescriptorProtos.FieldDescriptorProto.Type type) {
                return values()[type.getNumber() - 1];
            }
        }

        static {
            if (Type.values().length != DescriptorProtos.FieldDescriptorProto.Type.values().length) {
                throw new RuntimeException("descriptor.proto has a new declared type but Descriptors.java wasn't updated.");
            }
        }

        /* synthetic */ FieldDescriptor(DescriptorProtos.FieldDescriptorProto fieldDescriptorProto, FileDescriptor fileDescriptor, b bVar, int i11, boolean z11, a aVar) throws DescriptorValidationException {
            this(fieldDescriptorProto, fileDescriptor, bVar, i11, z11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void F(DescriptorProtos.FieldDescriptorProto fieldDescriptorProto) {
            this.f8655b = fieldDescriptorProto;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public void h() throws DescriptorValidationException {
            a aVar = null;
            if (this.f8655b.hasExtendee()) {
                e eVarL = this.f8658e.f8673i.l(this.f8655b.getExtendee(), this, DescriptorPool.SearchFilter.TYPES_ONLY);
                if (!(eVarL instanceof b)) {
                    throw new DescriptorValidationException(this, StringUtil.DOUBLE_QUOTE + this.f8655b.getExtendee() + "\" is not a message type.", aVar);
                }
                this.f8661i = (b) eVarL;
                if (!l().t(getNumber())) {
                    throw new DescriptorValidationException(this, StringUtil.DOUBLE_QUOTE + l().b() + "\" does not declare " + getNumber() + " as an extension number.", aVar);
                }
            }
            if (this.f8655b.hasTypeName()) {
                e eVarL2 = this.f8658e.f8673i.l(this.f8655b.getTypeName(), this, DescriptorPool.SearchFilter.TYPES_ONLY);
                if (!this.f8655b.hasType()) {
                    if (eVarL2 instanceof b) {
                        this.f8660g = Type.MESSAGE;
                    } else {
                        if (!(eVarL2 instanceof c)) {
                            throw new DescriptorValidationException(this, StringUtil.DOUBLE_QUOTE + this.f8655b.getTypeName() + "\" is not a type.", aVar);
                        }
                        this.f8660g = Type.ENUM;
                    }
                }
                if (t() == JavaType.MESSAGE) {
                    if (!(eVarL2 instanceof b)) {
                        throw new DescriptorValidationException(this, StringUtil.DOUBLE_QUOTE + this.f8655b.getTypeName() + "\" is not a message type.", aVar);
                    }
                    this.f8662k = (b) eVarL2;
                    if (this.f8655b.hasDefaultValue()) {
                        throw new DescriptorValidationException(this, "Messages can't have default values.", aVar);
                    }
                } else {
                    if (t() != JavaType.ENUM) {
                        throw new DescriptorValidationException(this, "Field with primitive type has type_name.", aVar);
                    }
                    if (!(eVarL2 instanceof c)) {
                        throw new DescriptorValidationException(this, StringUtil.DOUBLE_QUOTE + this.f8655b.getTypeName() + "\" is not an enum type.", aVar);
                    }
                    this.f8664p = (c) eVarL2;
                }
            } else if (t() == JavaType.MESSAGE || t() == JavaType.ENUM) {
                throw new DescriptorValidationException(this, "Field with message or enum type missing type_name.", aVar);
            }
            if (this.f8655b.getOptions().getPacked() && !C()) {
                throw new DescriptorValidationException(this, "[packed = true] can only be specified for repeated primitive fields.", aVar);
            }
            if (this.f8655b.hasDefaultValue()) {
                if (Q()) {
                    throw new DescriptorValidationException(this, "Repeated fields cannot have default values.", aVar);
                }
                try {
                    switch (a.f8674a[w().ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                            this.f8665q = Integer.valueOf(TextFormat.i(this.f8655b.getDefaultValue()));
                            break;
                        case 4:
                        case 5:
                            this.f8665q = Integer.valueOf(TextFormat.l(this.f8655b.getDefaultValue()));
                            break;
                        case 6:
                        case 7:
                        case 8:
                            this.f8665q = Long.valueOf(TextFormat.j(this.f8655b.getDefaultValue()));
                            break;
                        case 9:
                        case 10:
                            this.f8665q = Long.valueOf(TextFormat.m(this.f8655b.getDefaultValue()));
                            break;
                        case 11:
                            if (this.f8655b.getDefaultValue().equals("inf")) {
                                this.f8665q = Float.valueOf(Float.POSITIVE_INFINITY);
                            } else if (this.f8655b.getDefaultValue().equals("-inf")) {
                                this.f8665q = Float.valueOf(Float.NEGATIVE_INFINITY);
                            } else if (!this.f8655b.getDefaultValue().equals("nan")) {
                                this.f8665q = Float.valueOf(this.f8655b.getDefaultValue());
                            } else {
                                this.f8665q = Float.valueOf(Float.NaN);
                            }
                            break;
                        case 12:
                            if (this.f8655b.getDefaultValue().equals("inf")) {
                                this.f8665q = Double.valueOf(Double.POSITIVE_INFINITY);
                            } else if (this.f8655b.getDefaultValue().equals("-inf")) {
                                this.f8665q = Double.valueOf(Double.NEGATIVE_INFINITY);
                            } else if (!this.f8655b.getDefaultValue().equals("nan")) {
                                this.f8665q = Double.valueOf(this.f8655b.getDefaultValue());
                            } else {
                                this.f8665q = Double.valueOf(Double.NaN);
                            }
                            break;
                        case 13:
                            this.f8665q = Boolean.valueOf(this.f8655b.getDefaultValue());
                            break;
                        case 14:
                            this.f8665q = this.f8655b.getDefaultValue();
                            break;
                        case 15:
                            try {
                                this.f8665q = TextFormat.s(this.f8655b.getDefaultValue());
                            } catch (TextFormat.InvalidEscapeSequenceException e11) {
                                throw new DescriptorValidationException(this, "Couldn't parse default value: " + e11.getMessage(), e11, aVar);
                            }
                            break;
                        case 16:
                            d dVarF = this.f8664p.f(this.f8655b.getDefaultValue());
                            this.f8665q = dVarF;
                            if (dVarF == null) {
                                throw new DescriptorValidationException(this, "Unknown enum default value: \"" + this.f8655b.getDefaultValue() + StringUtil.DOUBLE_QUOTE, aVar);
                            }
                            break;
                            break;
                        case 17:
                        case 18:
                            throw new DescriptorValidationException(this, "Message type had default value.", aVar);
                    }
                } catch (NumberFormatException e12) {
                    throw new DescriptorValidationException(this, "Could not parse default value: \"" + this.f8655b.getDefaultValue() + StringUtil.DOUBLE_QUOTE, e12, aVar);
                }
            } else if (Q()) {
                this.f8665q = Collections.emptyList();
            } else {
                int i11 = a.f8675b[t().ordinal()];
                if (i11 == 1) {
                    this.f8665q = this.f8664p.i().get(0);
                } else if (i11 != 2) {
                    this.f8665q = t().defaultDefault;
                } else {
                    this.f8665q = null;
                }
            }
            if (!x()) {
                this.f8658e.f8673i.d(this);
            }
            b bVar = this.f8661i;
            if (bVar == null || !bVar.r().getMessageSetWireFormat()) {
                return;
            }
            if (!x()) {
                throw new DescriptorValidationException(this, "MessageSets cannot have fields, only extensions.", aVar);
            }
            if (!B() || w() != Type.MESSAGE) {
                throw new DescriptorValidationException(this, "Extensions of MessageSets must be optional messages.", aVar);
            }
        }

        private static String i(String str) {
            StringBuilder sb2 = new StringBuilder(str.length());
            boolean z11 = false;
            for (int i11 = 0; i11 < str.length(); i11++) {
                Character chValueOf = Character.valueOf(str.charAt(i11));
                if (chValueOf.charValue() == '_') {
                    z11 = true;
                } else if (z11) {
                    sb2.append(Character.toUpperCase(chValueOf.charValue()));
                    z11 = false;
                } else {
                    sb2.append(chValueOf);
                }
            }
            return sb2.toString();
        }

        public boolean B() {
            return this.f8655b.getLabel() == DescriptorProtos.FieldDescriptorProto.Label.LABEL_OPTIONAL;
        }

        public boolean C() {
            return Q() && o().isPackable();
        }

        public boolean D() {
            return this.f8655b.getLabel() == DescriptorProtos.FieldDescriptorProto.Label.LABEL_REQUIRED;
        }

        public boolean E() {
            if (this.f8660g != Type.STRING) {
                return false;
            }
            if (l().r().getMapEntry() || a().q() == FileDescriptor.Syntax.PROTO3) {
                return true;
            }
            return a().l().getJavaStringCheckUtf8();
        }

        @Override // com.google.protobuf.Descriptors.e
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public DescriptorProtos.FieldDescriptorProto c() {
            return this.f8655b;
        }

        @Override // com.google.protobuf.v.b
        public boolean Q() {
            return this.f8655b.getLabel() == DescriptorProtos.FieldDescriptorProto.Label.LABEL_REPEATED;
        }

        @Override // com.google.protobuf.v.b
        public boolean Z() {
            if (C()) {
                return a().q() == FileDescriptor.Syntax.PROTO2 ? v().getPacked() : !v().hasPacked() || v().getPacked();
            }
            return false;
        }

        @Override // com.google.protobuf.Descriptors.e
        public FileDescriptor a() {
            return this.f8658e;
        }

        @Override // com.google.protobuf.Descriptors.e
        public String b() {
            return this.f8656c;
        }

        @Override // com.google.protobuf.v.b
        public f0.a e(f0.a aVar, f0 f0Var) {
            return ((e0.a) aVar).x((e0) f0Var);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int compareTo(FieldDescriptor fieldDescriptor) {
            if (fieldDescriptor.f8661i == this.f8661i) {
                return getNumber() - fieldDescriptor.getNumber();
            }
            throw new IllegalArgumentException("FieldDescriptors can only be compared to other FieldDescriptors for fields of the same message type.");
        }

        @Override // com.google.protobuf.Descriptors.e
        public String getName() {
            return this.f8655b.getName();
        }

        @Override // com.google.protobuf.v.b
        public int getNumber() {
            return this.f8655b.getNumber();
        }

        public g k() {
            return this.f8663o;
        }

        public b l() {
            return this.f8661i;
        }

        public Object n() {
            if (t() != JavaType.MESSAGE) {
                return this.f8665q;
            }
            throw new UnsupportedOperationException("FieldDescriptor.getDefaultValue() called on an embedded message field.");
        }

        @Override // com.google.protobuf.v.b
        public WireFormat.FieldType o() {
            return f8653r[this.f8660g.ordinal()];
        }

        public c p() {
            if (t() == JavaType.ENUM) {
                return this.f8664p;
            }
            throw new UnsupportedOperationException("This field is not of enum type.");
        }

        public b q() {
            if (x()) {
                return this.f8659f;
            }
            throw new UnsupportedOperationException("This field is not an extension.");
        }

        public int r() {
            return this.f8654a;
        }

        public JavaType t() {
            return this.f8660g.getJavaType();
        }

        public String toString() {
            return b();
        }

        public b u() {
            if (t() == JavaType.MESSAGE) {
                return this.f8662k;
            }
            throw new UnsupportedOperationException("This field is not of message type.");
        }

        public DescriptorProtos.FieldOptions v() {
            return this.f8655b.getOptions();
        }

        public Type w() {
            return this.f8660g;
        }

        public boolean x() {
            return this.f8655b.hasExtendee();
        }

        @Override // com.google.protobuf.v.b
        public WireFormat.JavaType y() {
            return o().getJavaType();
        }

        public boolean z() {
            return w() == Type.MESSAGE && Q() && u().r().getMapEntry();
        }

        private FieldDescriptor(DescriptorProtos.FieldDescriptorProto fieldDescriptorProto, FileDescriptor fileDescriptor, b bVar, int i11, boolean z11) throws DescriptorValidationException {
            this.f8654a = i11;
            this.f8655b = fieldDescriptorProto;
            this.f8656c = Descriptors.c(fileDescriptor, bVar, fieldDescriptorProto.getName());
            this.f8658e = fileDescriptor;
            if (fieldDescriptorProto.hasJsonName()) {
                this.f8657d = fieldDescriptorProto.getJsonName();
            } else {
                this.f8657d = i(fieldDescriptorProto.getName());
            }
            if (fieldDescriptorProto.hasType()) {
                this.f8660g = Type.valueOf(fieldDescriptorProto.getType());
            }
            a aVar = null;
            if (getNumber() <= 0) {
                throw new DescriptorValidationException(this, "Field numbers must be positive integers.", aVar);
            }
            if (z11) {
                if (!fieldDescriptorProto.hasExtendee()) {
                    throw new DescriptorValidationException(this, "FieldDescriptorProto.extendee not set for extension field.", aVar);
                }
                this.f8661i = null;
                if (bVar != null) {
                    this.f8659f = bVar;
                } else {
                    this.f8659f = null;
                }
                if (fieldDescriptorProto.hasOneofIndex()) {
                    throw new DescriptorValidationException(this, "FieldDescriptorProto.oneof_index set for extension field.", aVar);
                }
                this.f8663o = null;
            } else {
                if (fieldDescriptorProto.hasExtendee()) {
                    throw new DescriptorValidationException(this, "FieldDescriptorProto.extendee set for non-extension field.", aVar);
                }
                this.f8661i = bVar;
                if (!fieldDescriptorProto.hasOneofIndex()) {
                    this.f8663o = null;
                } else {
                    if (fieldDescriptorProto.getOneofIndex() < 0 || fieldDescriptorProto.getOneofIndex() >= bVar.c().getOneofDeclCount()) {
                        throw new DescriptorValidationException(this, "FieldDescriptorProto.oneof_index is out of range for type " + bVar.getName(), aVar);
                    }
                    g gVar = bVar.q().get(fieldDescriptorProto.getOneofIndex());
                    this.f8663o = gVar;
                    g.d(gVar);
                }
                this.f8659f = null;
            }
            fileDescriptor.f8673i.f(this);
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8674a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f8675b;

        static {
            int[] iArr = new int[FieldDescriptor.JavaType.values().length];
            f8675b = iArr;
            try {
                iArr[FieldDescriptor.JavaType.ENUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8675b[FieldDescriptor.JavaType.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[FieldDescriptor.Type.values().length];
            f8674a = iArr2;
            try {
                iArr2[FieldDescriptor.Type.INT32.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8674a[FieldDescriptor.Type.SINT32.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8674a[FieldDescriptor.Type.SFIXED32.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8674a[FieldDescriptor.Type.UINT32.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8674a[FieldDescriptor.Type.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8674a[FieldDescriptor.Type.INT64.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8674a[FieldDescriptor.Type.SINT64.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8674a[FieldDescriptor.Type.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8674a[FieldDescriptor.Type.UINT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8674a[FieldDescriptor.Type.FIXED64.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f8674a[FieldDescriptor.Type.FLOAT.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f8674a[FieldDescriptor.Type.DOUBLE.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f8674a[FieldDescriptor.Type.BOOL.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f8674a[FieldDescriptor.Type.STRING.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f8674a[FieldDescriptor.Type.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f8674a[FieldDescriptor.Type.ENUM.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f8674a[FieldDescriptor.Type.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f8674a[FieldDescriptor.Type.GROUP.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    public static final class b extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f8676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DescriptorProtos.DescriptorProto f8677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f8678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final FileDescriptor f8679d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b f8680e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final b[] f8681f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final c[] f8682g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final FieldDescriptor[] f8683i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final FieldDescriptor[] f8684k;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final g[] f8685o;

        /* synthetic */ b(DescriptorProtos.DescriptorProto descriptorProto, FileDescriptor fileDescriptor, b bVar, int i11, a aVar) throws DescriptorValidationException {
            this(descriptorProto, fileDescriptor, bVar, i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() throws DescriptorValidationException {
            for (b bVar : this.f8681f) {
                bVar.g();
            }
            for (FieldDescriptor fieldDescriptor : this.f8683i) {
                fieldDescriptor.h();
            }
            for (FieldDescriptor fieldDescriptor2 : this.f8684k) {
                fieldDescriptor2.h();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void u(DescriptorProtos.DescriptorProto descriptorProto) {
            this.f8677b = descriptorProto;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                b[] bVarArr = this.f8681f;
                if (i12 >= bVarArr.length) {
                    break;
                }
                bVarArr[i12].u(descriptorProto.getNestedType(i12));
                i12++;
            }
            int i13 = 0;
            while (true) {
                g[] gVarArr = this.f8685o;
                if (i13 >= gVarArr.length) {
                    break;
                }
                gVarArr[i13].i(descriptorProto.getOneofDecl(i13));
                i13++;
            }
            int i14 = 0;
            while (true) {
                c[] cVarArr = this.f8682g;
                if (i14 >= cVarArr.length) {
                    break;
                }
                cVarArr[i14].k(descriptorProto.getEnumType(i14));
                i14++;
            }
            int i15 = 0;
            while (true) {
                FieldDescriptor[] fieldDescriptorArr = this.f8683i;
                if (i15 >= fieldDescriptorArr.length) {
                    break;
                }
                fieldDescriptorArr[i15].F(descriptorProto.getField(i15));
                i15++;
            }
            while (true) {
                FieldDescriptor[] fieldDescriptorArr2 = this.f8684k;
                if (i11 >= fieldDescriptorArr2.length) {
                    return;
                }
                fieldDescriptorArr2[i11].F(descriptorProto.getExtension(i11));
                i11++;
            }
        }

        @Override // com.google.protobuf.Descriptors.e
        public FileDescriptor a() {
            return this.f8679d;
        }

        @Override // com.google.protobuf.Descriptors.e
        public String b() {
            return this.f8678c;
        }

        @Override // com.google.protobuf.Descriptors.e
        public String getName() {
            return this.f8677b.getName();
        }

        public FieldDescriptor h(String str) {
            e eVarG = this.f8679d.f8673i.g(this.f8678c + '.' + str);
            if (eVarG == null || !(eVarG instanceof FieldDescriptor)) {
                return null;
            }
            return (FieldDescriptor) eVarG;
        }

        public FieldDescriptor i(int i11) {
            return (FieldDescriptor) this.f8679d.f8673i.f8645d.get(new DescriptorPool.a(this, i11));
        }

        public List<c> k() {
            return Collections.unmodifiableList(Arrays.asList(this.f8682g));
        }

        public List<FieldDescriptor> l() {
            return Collections.unmodifiableList(Arrays.asList(this.f8684k));
        }

        public List<FieldDescriptor> n() {
            return Collections.unmodifiableList(Arrays.asList(this.f8683i));
        }

        public List<b> p() {
            return Collections.unmodifiableList(Arrays.asList(this.f8681f));
        }

        public List<g> q() {
            return Collections.unmodifiableList(Arrays.asList(this.f8685o));
        }

        public DescriptorProtos.MessageOptions r() {
            return this.f8677b.getOptions();
        }

        public boolean t(int i11) {
            for (DescriptorProtos.DescriptorProto.ExtensionRange extensionRange : this.f8677b.getExtensionRangeList()) {
                if (extensionRange.getStart() <= i11 && i11 < extensionRange.getEnd()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.protobuf.Descriptors.e
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public DescriptorProtos.DescriptorProto c() {
            return this.f8677b;
        }

        b(String str) throws DescriptorValidationException {
            String strSubstring;
            String strSubstring2;
            int iLastIndexOf = str.lastIndexOf(46);
            if (iLastIndexOf != -1) {
                strSubstring2 = str.substring(iLastIndexOf + 1);
                strSubstring = str.substring(0, iLastIndexOf);
            } else {
                strSubstring = "";
                strSubstring2 = str;
            }
            this.f8676a = 0;
            this.f8677b = DescriptorProtos.DescriptorProto.newBuilder().D0(strSubstring2).Y(DescriptorProtos.DescriptorProto.ExtensionRange.newBuilder().o0(1).m0(536870912).build()).build();
            this.f8678c = str;
            this.f8680e = null;
            this.f8681f = new b[0];
            this.f8682g = new c[0];
            this.f8683i = new FieldDescriptor[0];
            this.f8684k = new FieldDescriptor[0];
            this.f8685o = new g[0];
            this.f8679d = new FileDescriptor(strSubstring, this);
        }

        private b(DescriptorProtos.DescriptorProto descriptorProto, FileDescriptor fileDescriptor, b bVar, int i11) throws DescriptorValidationException {
            this.f8676a = i11;
            this.f8677b = descriptorProto;
            this.f8678c = Descriptors.c(fileDescriptor, bVar, descriptorProto.getName());
            this.f8679d = fileDescriptor;
            this.f8680e = bVar;
            this.f8685o = new g[descriptorProto.getOneofDeclCount()];
            for (int i12 = 0; i12 < descriptorProto.getOneofDeclCount(); i12++) {
                this.f8685o[i12] = new g(descriptorProto.getOneofDecl(i12), fileDescriptor, this, i12, null);
            }
            this.f8681f = new b[descriptorProto.getNestedTypeCount()];
            for (int i13 = 0; i13 < descriptorProto.getNestedTypeCount(); i13++) {
                this.f8681f[i13] = new b(descriptorProto.getNestedType(i13), fileDescriptor, this, i13);
            }
            this.f8682g = new c[descriptorProto.getEnumTypeCount()];
            for (int i14 = 0; i14 < descriptorProto.getEnumTypeCount(); i14++) {
                this.f8682g[i14] = new c(descriptorProto.getEnumType(i14), fileDescriptor, this, i14, null);
            }
            this.f8683i = new FieldDescriptor[descriptorProto.getFieldCount()];
            for (int i15 = 0; i15 < descriptorProto.getFieldCount(); i15++) {
                this.f8683i[i15] = new FieldDescriptor(descriptorProto.getField(i15), fileDescriptor, this, i15, false, null);
            }
            this.f8684k = new FieldDescriptor[descriptorProto.getExtensionCount()];
            for (int i16 = 0; i16 < descriptorProto.getExtensionCount(); i16++) {
                this.f8684k[i16] = new FieldDescriptor(descriptorProto.getExtension(i16), fileDescriptor, this, i16, true, null);
            }
            for (int i17 = 0; i17 < descriptorProto.getOneofDeclCount(); i17++) {
                g gVar = this.f8685o[i17];
                gVar.f8712g = new FieldDescriptor[gVar.g()];
                this.f8685o[i17].f8711f = 0;
            }
            for (int i18 = 0; i18 < descriptorProto.getFieldCount(); i18++) {
                g gVarK = this.f8683i[i18].k();
                if (gVarK != null) {
                    gVarK.f8712g[g.d(gVarK)] = this.f8683i[i18];
                }
            }
            fileDescriptor.f8673i.f(this);
        }
    }

    public static final class c extends e implements w.b<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f8686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DescriptorProtos.EnumDescriptorProto f8687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f8688c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final FileDescriptor f8689d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b f8690e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d[] f8691f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final WeakHashMap<Integer, WeakReference<d>> f8692g;

        /* synthetic */ c(DescriptorProtos.EnumDescriptorProto enumDescriptorProto, FileDescriptor fileDescriptor, b bVar, int i11, a aVar) throws DescriptorValidationException {
            this(enumDescriptorProto, fileDescriptor, bVar, i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(DescriptorProtos.EnumDescriptorProto enumDescriptorProto) {
            this.f8687b = enumDescriptorProto;
            int i11 = 0;
            while (true) {
                d[] dVarArr = this.f8691f;
                if (i11 >= dVarArr.length) {
                    return;
                }
                dVarArr[i11].h(enumDescriptorProto.getValue(i11));
                i11++;
            }
        }

        @Override // com.google.protobuf.Descriptors.e
        public FileDescriptor a() {
            return this.f8689d;
        }

        @Override // com.google.protobuf.Descriptors.e
        public String b() {
            return this.f8688c;
        }

        public d f(String str) {
            e eVarG = this.f8689d.f8673i.g(this.f8688c + '.' + str);
            if (eVarG == null || !(eVarG instanceof d)) {
                return null;
            }
            return (d) eVarG;
        }

        public d g(int i11) {
            return (d) this.f8689d.f8673i.f8646e.get(new DescriptorPool.a(this, i11));
        }

        @Override // com.google.protobuf.Descriptors.e
        public String getName() {
            return this.f8687b.getName();
        }

        public d h(int i11) {
            d dVarG = g(i11);
            if (dVarG != null) {
                return dVarG;
            }
            synchronized (this) {
                Integer num = new Integer(i11);
                WeakReference<d> weakReference = this.f8692g.get(num);
                if (weakReference != null) {
                    dVarG = weakReference.get();
                }
                if (dVarG == null) {
                    dVarG = new d(this.f8689d, this, num, (a) null);
                    this.f8692g.put(num, new WeakReference<>(dVarG));
                }
            }
            return dVarG;
        }

        public List<d> i() {
            return Collections.unmodifiableList(Arrays.asList(this.f8691f));
        }

        @Override // com.google.protobuf.Descriptors.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public DescriptorProtos.EnumDescriptorProto c() {
            return this.f8687b;
        }

        private c(DescriptorProtos.EnumDescriptorProto enumDescriptorProto, FileDescriptor fileDescriptor, b bVar, int i11) throws DescriptorValidationException {
            this.f8692g = new WeakHashMap<>();
            this.f8686a = i11;
            this.f8687b = enumDescriptorProto;
            this.f8688c = Descriptors.c(fileDescriptor, bVar, enumDescriptorProto.getName());
            this.f8689d = fileDescriptor;
            this.f8690e = bVar;
            if (enumDescriptorProto.getValueCount() == 0) {
                throw new DescriptorValidationException(this, "Enums must contain at least one value.", (a) null);
            }
            this.f8691f = new d[enumDescriptorProto.getValueCount()];
            for (int i12 = 0; i12 < enumDescriptorProto.getValueCount(); i12++) {
                this.f8691f[i12] = new d(enumDescriptorProto.getValue(i12), fileDescriptor, this, i12, null);
            }
            fileDescriptor.f8673i.f(this);
        }
    }

    public static final class d extends e implements w.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f8693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DescriptorProtos.EnumValueDescriptorProto f8694b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f8695c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final FileDescriptor f8696d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final c f8697e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Integer f8698f;

        /* synthetic */ d(DescriptorProtos.EnumValueDescriptorProto enumValueDescriptorProto, FileDescriptor fileDescriptor, c cVar, int i11, a aVar) throws DescriptorValidationException {
            this(enumValueDescriptorProto, fileDescriptor, cVar, i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(DescriptorProtos.EnumValueDescriptorProto enumValueDescriptorProto) {
            this.f8694b = enumValueDescriptorProto;
        }

        @Override // com.google.protobuf.Descriptors.e
        public FileDescriptor a() {
            return this.f8696d;
        }

        @Override // com.google.protobuf.Descriptors.e
        public String b() {
            return this.f8695c;
        }

        public int f() {
            return this.f8693a;
        }

        public c g() {
            return this.f8697e;
        }

        @Override // com.google.protobuf.Descriptors.e
        public String getName() {
            return this.f8694b.getName();
        }

        @Override // com.google.protobuf.w.a
        public int getNumber() {
            return this.f8694b.getNumber();
        }

        @Override // com.google.protobuf.Descriptors.e
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public DescriptorProtos.EnumValueDescriptorProto c() {
            return this.f8694b;
        }

        public String toString() {
            return this.f8694b.getName();
        }

        /* synthetic */ d(FileDescriptor fileDescriptor, c cVar, Integer num, a aVar) {
            this(fileDescriptor, cVar, num);
        }

        private d(DescriptorProtos.EnumValueDescriptorProto enumValueDescriptorProto, FileDescriptor fileDescriptor, c cVar, int i11) throws DescriptorValidationException {
            this.f8693a = i11;
            this.f8694b = enumValueDescriptorProto;
            this.f8696d = fileDescriptor;
            this.f8697e = cVar;
            this.f8695c = cVar.b() + '.' + enumValueDescriptorProto.getName();
            fileDescriptor.f8673i.f(this);
            fileDescriptor.f8673i.c(this);
        }

        private d(FileDescriptor fileDescriptor, c cVar, Integer num) {
            DescriptorProtos.EnumValueDescriptorProto enumValueDescriptorProtoZ = DescriptorProtos.EnumValueDescriptorProto.newBuilder().n0("UNKNOWN_ENUM_VALUE_" + cVar.getName() + "_" + num).o0(num.intValue()).build();
            this.f8693a = -1;
            this.f8694b = enumValueDescriptorProtoZ;
            this.f8696d = fileDescriptor;
            this.f8697e = cVar;
            this.f8695c = cVar.b() + '.' + enumValueDescriptorProtoZ.getName();
            this.f8698f = num;
        }
    }

    public static abstract class e {
        public abstract FileDescriptor a();

        public abstract String b();

        public abstract e0 c();

        public abstract String getName();
    }

    public static final class f extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f8699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DescriptorProtos.MethodDescriptorProto f8700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f8701c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final FileDescriptor f8702d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final h f8703e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private b f8704f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private b f8705g;

        /* synthetic */ f(DescriptorProtos.MethodDescriptorProto methodDescriptorProto, FileDescriptor fileDescriptor, h hVar, int i11, a aVar) throws DescriptorValidationException {
            this(methodDescriptorProto, fileDescriptor, hVar, i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() throws DescriptorValidationException {
            DescriptorPool descriptorPool = this.f8702d.f8673i;
            String inputType = this.f8700b.getInputType();
            DescriptorPool.SearchFilter searchFilter = DescriptorPool.SearchFilter.TYPES_ONLY;
            e eVarL = descriptorPool.l(inputType, this, searchFilter);
            a aVar = null;
            if (!(eVarL instanceof b)) {
                throw new DescriptorValidationException(this, StringUtil.DOUBLE_QUOTE + this.f8700b.getInputType() + "\" is not a message type.", aVar);
            }
            this.f8704f = (b) eVarL;
            e eVarL2 = this.f8702d.f8673i.l(this.f8700b.getOutputType(), this, searchFilter);
            if (eVarL2 instanceof b) {
                this.f8705g = (b) eVarL2;
                return;
            }
            throw new DescriptorValidationException(this, StringUtil.DOUBLE_QUOTE + this.f8700b.getOutputType() + "\" is not a message type.", aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(DescriptorProtos.MethodDescriptorProto methodDescriptorProto) {
            this.f8700b = methodDescriptorProto;
        }

        @Override // com.google.protobuf.Descriptors.e
        public FileDescriptor a() {
            return this.f8702d;
        }

        @Override // com.google.protobuf.Descriptors.e
        public String b() {
            return this.f8701c;
        }

        @Override // com.google.protobuf.Descriptors.e
        public String getName() {
            return this.f8700b.getName();
        }

        @Override // com.google.protobuf.Descriptors.e
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public DescriptorProtos.MethodDescriptorProto c() {
            return this.f8700b;
        }

        private f(DescriptorProtos.MethodDescriptorProto methodDescriptorProto, FileDescriptor fileDescriptor, h hVar, int i11) throws DescriptorValidationException {
            this.f8699a = i11;
            this.f8700b = methodDescriptorProto;
            this.f8702d = fileDescriptor;
            this.f8703e = hVar;
            this.f8701c = hVar.b() + '.' + methodDescriptorProto.getName();
            fileDescriptor.f8673i.f(this);
        }
    }

    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f8706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DescriptorProtos.OneofDescriptorProto f8707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f8708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final FileDescriptor f8709d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private b f8710e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f8711f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private FieldDescriptor[] f8712g;

        /* synthetic */ g(DescriptorProtos.OneofDescriptorProto oneofDescriptorProto, FileDescriptor fileDescriptor, b bVar, int i11, a aVar) throws DescriptorValidationException {
            this(oneofDescriptorProto, fileDescriptor, bVar, i11);
        }

        static /* synthetic */ int d(g gVar) {
            int i11 = gVar.f8711f;
            gVar.f8711f = i11 + 1;
            return i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(DescriptorProtos.OneofDescriptorProto oneofDescriptorProto) {
            this.f8707b = oneofDescriptorProto;
        }

        public b f() {
            return this.f8710e;
        }

        public int g() {
            return this.f8711f;
        }

        public int h() {
            return this.f8706a;
        }

        private g(DescriptorProtos.OneofDescriptorProto oneofDescriptorProto, FileDescriptor fileDescriptor, b bVar, int i11) throws DescriptorValidationException {
            this.f8707b = oneofDescriptorProto;
            this.f8708c = Descriptors.c(fileDescriptor, bVar, oneofDescriptorProto.getName());
            this.f8709d = fileDescriptor;
            this.f8706a = i11;
            this.f8710e = bVar;
            this.f8711f = 0;
        }
    }

    public static final class h extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f8713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DescriptorProtos.ServiceDescriptorProto f8714b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f8715c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final FileDescriptor f8716d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private f[] f8717e;

        /* synthetic */ h(DescriptorProtos.ServiceDescriptorProto serviceDescriptorProto, FileDescriptor fileDescriptor, int i11, a aVar) throws DescriptorValidationException {
            this(serviceDescriptorProto, fileDescriptor, i11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() throws DescriptorValidationException {
            for (f fVar : this.f8717e) {
                fVar.g();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h(DescriptorProtos.ServiceDescriptorProto serviceDescriptorProto) {
            this.f8714b = serviceDescriptorProto;
            int i11 = 0;
            while (true) {
                f[] fVarArr = this.f8717e;
                if (i11 >= fVarArr.length) {
                    return;
                }
                fVarArr[i11].h(serviceDescriptorProto.getMethod(i11));
                i11++;
            }
        }

        @Override // com.google.protobuf.Descriptors.e
        public FileDescriptor a() {
            return this.f8716d;
        }

        @Override // com.google.protobuf.Descriptors.e
        public String b() {
            return this.f8715c;
        }

        @Override // com.google.protobuf.Descriptors.e
        public String getName() {
            return this.f8714b.getName();
        }

        @Override // com.google.protobuf.Descriptors.e
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public DescriptorProtos.ServiceDescriptorProto c() {
            return this.f8714b;
        }

        private h(DescriptorProtos.ServiceDescriptorProto serviceDescriptorProto, FileDescriptor fileDescriptor, int i11) throws DescriptorValidationException {
            this.f8713a = i11;
            this.f8714b = serviceDescriptorProto;
            this.f8715c = Descriptors.c(fileDescriptor, null, serviceDescriptorProto.getName());
            this.f8716d = fileDescriptor;
            this.f8717e = new f[serviceDescriptorProto.getMethodCount()];
            for (int i12 = 0; i12 < serviceDescriptorProto.getMethodCount(); i12++) {
                this.f8717e[i12] = new f(serviceDescriptorProto.getMethod(i12), fileDescriptor, this, i12, null);
            }
            fileDescriptor.f8673i.f(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(FileDescriptor fileDescriptor, b bVar, String str) {
        if (bVar != null) {
            return bVar.b() + '.' + str;
        }
        if (fileDescriptor.n().length() <= 0) {
            return str;
        }
        return fileDescriptor.n() + '.' + str;
    }

    public static final class FileDescriptor extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private DescriptorProtos.FileDescriptorProto f8666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b[] f8667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c[] f8668c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final h[] f8669d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final FieldDescriptor[] f8670e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final FileDescriptor[] f8671f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final FileDescriptor[] f8672g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final DescriptorPool f8673i;

        public enum Syntax {
            UNKNOWN("unknown"),
            PROTO2("proto2"),
            PROTO3("proto3");

            private final String name;

            Syntax(String str) {
                this.name = str;
            }
        }

        public interface a {
            q a(FileDescriptor fileDescriptor);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0071, code lost:
        
            throw new com.google.protobuf.Descriptors.DescriptorValidationException(r11, "Invalid public dependency index.", r4);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private FileDescriptor(com.google.protobuf.DescriptorProtos.FileDescriptorProto r12, com.google.protobuf.Descriptors.FileDescriptor[] r13, com.google.protobuf.Descriptors.DescriptorPool r14, boolean r15) throws com.google.protobuf.Descriptors.DescriptorValidationException {
            /*
                Method dump skipped, instruction units count: 272
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Descriptors.FileDescriptor.<init>(com.google.protobuf.DescriptorProtos$FileDescriptorProto, com.google.protobuf.Descriptors$FileDescriptor[], com.google.protobuf.Descriptors$DescriptorPool, boolean):void");
        }

        public static FileDescriptor f(DescriptorProtos.FileDescriptorProto fileDescriptorProto, FileDescriptor[] fileDescriptorArr, boolean z11) throws DescriptorValidationException {
            FileDescriptor fileDescriptor = new FileDescriptor(fileDescriptorProto, fileDescriptorArr, new DescriptorPool(fileDescriptorArr, z11), z11);
            fileDescriptor.g();
            return fileDescriptor;
        }

        private void g() throws DescriptorValidationException {
            for (b bVar : this.f8667b) {
                bVar.g();
            }
            for (h hVar : this.f8669d) {
                hVar.g();
            }
            for (FieldDescriptor fieldDescriptor : this.f8670e) {
                fieldDescriptor.h();
            }
        }

        public static void r(String[] strArr, FileDescriptor[] fileDescriptorArr, a aVar) {
            StringBuilder sb2 = new StringBuilder();
            for (String str : strArr) {
                sb2.append(str);
            }
            byte[] bytes = sb2.toString().getBytes(w.f9169b);
            try {
                DescriptorProtos.FileDescriptorProto from = DescriptorProtos.FileDescriptorProto.parseFrom(bytes);
                try {
                    FileDescriptor fileDescriptorF = f(from, fileDescriptorArr, true);
                    q qVarA = aVar.a(fileDescriptorF);
                    if (qVarA != null) {
                        try {
                            fileDescriptorF.t(DescriptorProtos.FileDescriptorProto.parseFrom(bytes, qVarA));
                        } catch (InvalidProtocolBufferException e11) {
                            throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e11);
                        }
                    }
                } catch (DescriptorValidationException e12) {
                    throw new IllegalArgumentException("Invalid embedded descriptor for \"" + from.getName() + "\".", e12);
                }
            } catch (InvalidProtocolBufferException e13) {
                throw new IllegalArgumentException("Failed to parse protocol buffer descriptor for generated code.", e13);
            }
        }

        private void t(DescriptorProtos.FileDescriptorProto fileDescriptorProto) {
            this.f8666a = fileDescriptorProto;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                b[] bVarArr = this.f8667b;
                if (i12 >= bVarArr.length) {
                    break;
                }
                bVarArr[i12].u(fileDescriptorProto.getMessageType(i12));
                i12++;
            }
            int i13 = 0;
            while (true) {
                c[] cVarArr = this.f8668c;
                if (i13 >= cVarArr.length) {
                    break;
                }
                cVarArr[i13].k(fileDescriptorProto.getEnumType(i13));
                i13++;
            }
            int i14 = 0;
            while (true) {
                h[] hVarArr = this.f8669d;
                if (i14 >= hVarArr.length) {
                    break;
                }
                hVarArr[i14].h(fileDescriptorProto.getService(i14));
                i14++;
            }
            while (true) {
                FieldDescriptor[] fieldDescriptorArr = this.f8670e;
                if (i11 >= fieldDescriptorArr.length) {
                    return;
                }
                fieldDescriptorArr[i11].F(fileDescriptorProto.getExtension(i11));
                i11++;
            }
        }

        @Override // com.google.protobuf.Descriptors.e
        public String b() {
            return this.f8666a.getName();
        }

        @Override // com.google.protobuf.Descriptors.e
        public String getName() {
            return this.f8666a.getName();
        }

        public FieldDescriptor h(String str) {
            if (str.indexOf(46) != -1) {
                return null;
            }
            if (n().length() > 0) {
                str = n() + '.' + str;
            }
            e eVarG = this.f8673i.g(str);
            if (eVarG != null && (eVarG instanceof FieldDescriptor) && eVarG.a() == this) {
                return (FieldDescriptor) eVarG;
            }
            return null;
        }

        public List<c> i() {
            return Collections.unmodifiableList(Arrays.asList(this.f8668c));
        }

        public List<b> k() {
            return Collections.unmodifiableList(Arrays.asList(this.f8667b));
        }

        public DescriptorProtos.FileOptions l() {
            return this.f8666a.getOptions();
        }

        public String n() {
            return this.f8666a.getPackage();
        }

        public List<FileDescriptor> p() {
            return Collections.unmodifiableList(Arrays.asList(this.f8672g));
        }

        public Syntax q() {
            Syntax syntax = Syntax.PROTO3;
            return syntax.name.equals(this.f8666a.getSyntax()) ? syntax : Syntax.PROTO2;
        }

        boolean u() {
            return q() == Syntax.PROTO3;
        }

        @Override // com.google.protobuf.Descriptors.e
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public DescriptorProtos.FileDescriptorProto c() {
            return this.f8666a;
        }

        @Override // com.google.protobuf.Descriptors.e
        public FileDescriptor a() {
            return this;
        }

        FileDescriptor(String str, b bVar) throws DescriptorValidationException {
            DescriptorPool descriptorPool = new DescriptorPool(new FileDescriptor[0], true);
            this.f8673i = descriptorPool;
            this.f8666a = DescriptorProtos.FileDescriptorProto.newBuilder().C0(bVar.b() + ".placeholder.proto").D0(str).Y(bVar.c()).build();
            this.f8671f = new FileDescriptor[0];
            this.f8672g = new FileDescriptor[0];
            this.f8667b = new b[]{bVar};
            this.f8668c = new c[0];
            this.f8669d = new h[0];
            this.f8670e = new FieldDescriptor[0];
            descriptorPool.e(str, this);
            descriptorPool.f(bVar);
        }
    }
}
