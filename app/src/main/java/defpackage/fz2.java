package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fz2 {
    public static final fz2 V;
    public static final fz2 W;
    public static final fz2[] X;
    public static final /* synthetic */ fz2[] Y;
    public final int U;

    /* JADX INFO: Fake field, exist only in values array */
    fz2 EF0;

    static {
        r04 r04Var = r04.Y;
        fz2 fz2Var = new fz2("DOUBLE", 0, 0, 1, r04Var);
        r04 r04Var2 = r04.X;
        fz2 fz2Var2 = new fz2("FLOAT", 1, 1, 1, r04Var2);
        r04 r04Var3 = r04.W;
        fz2 fz2Var3 = new fz2("INT64", 2, 2, 1, r04Var3);
        fz2 fz2Var4 = new fz2("UINT64", 3, 3, 1, r04Var3);
        r04 r04Var4 = r04.V;
        fz2 fz2Var5 = new fz2("INT32", 4, 4, 1, r04Var4);
        fz2 fz2Var6 = new fz2("FIXED64", 5, 5, 1, r04Var3);
        fz2 fz2Var7 = new fz2("FIXED32", 6, 6, 1, r04Var4);
        r04 r04Var5 = r04.Z;
        fz2 fz2Var8 = new fz2("BOOL", 7, 7, 1, r04Var5);
        r04 r04Var6 = r04.a0;
        fz2 fz2Var9 = new fz2("STRING", 8, 8, 1, r04Var6);
        r04 r04Var7 = r04.d0;
        fz2 fz2Var10 = new fz2("MESSAGE", 9, 9, 1, r04Var7);
        r04 r04Var8 = r04.b0;
        fz2 fz2Var11 = new fz2("BYTES", 10, 10, 1, r04Var8);
        fz2 fz2Var12 = new fz2("UINT32", 11, 11, 1, r04Var4);
        r04 r04Var9 = r04.c0;
        fz2 fz2Var13 = new fz2("ENUM", 12, 12, 1, r04Var9);
        fz2 fz2Var14 = new fz2("SFIXED32", 13, 13, 1, r04Var4);
        fz2 fz2Var15 = new fz2("SFIXED64", 14, 14, 1, r04Var3);
        fz2 fz2Var16 = new fz2("SINT32", 15, 15, 1, r04Var4);
        fz2 fz2Var17 = new fz2("SINT64", 16, 16, 1, r04Var3);
        fz2 fz2Var18 = new fz2("GROUP", 17, 17, 1, r04Var7);
        fz2 fz2Var19 = new fz2("DOUBLE_LIST", 18, 18, 2, r04Var);
        fz2 fz2Var20 = new fz2("FLOAT_LIST", 19, 19, 2, r04Var2);
        fz2 fz2Var21 = new fz2("INT64_LIST", 20, 20, 2, r04Var3);
        fz2 fz2Var22 = new fz2("UINT64_LIST", 21, 21, 2, r04Var3);
        fz2 fz2Var23 = new fz2("INT32_LIST", 22, 22, 2, r04Var4);
        fz2 fz2Var24 = new fz2("FIXED64_LIST", 23, 23, 2, r04Var3);
        fz2 fz2Var25 = new fz2("FIXED32_LIST", 24, 24, 2, r04Var4);
        fz2 fz2Var26 = new fz2("BOOL_LIST", 25, 25, 2, r04Var5);
        fz2 fz2Var27 = new fz2("STRING_LIST", 26, 26, 2, r04Var6);
        fz2 fz2Var28 = new fz2("MESSAGE_LIST", 27, 27, 2, r04Var7);
        fz2 fz2Var29 = new fz2("BYTES_LIST", 28, 28, 2, r04Var8);
        fz2 fz2Var30 = new fz2("UINT32_LIST", 29, 29, 2, r04Var4);
        fz2 fz2Var31 = new fz2("ENUM_LIST", 30, 30, 2, r04Var9);
        fz2 fz2Var32 = new fz2("SFIXED32_LIST", 31, 31, 2, r04Var4);
        fz2 fz2Var33 = new fz2("SFIXED64_LIST", 32, 32, 2, r04Var3);
        fz2 fz2Var34 = new fz2("SINT32_LIST", 33, 33, 2, r04Var4);
        fz2 fz2Var35 = new fz2("SINT64_LIST", 34, 34, 2, r04Var3);
        fz2 fz2Var36 = new fz2("DOUBLE_LIST_PACKED", 35, 35, 3, r04Var);
        V = fz2Var36;
        fz2 fz2Var37 = new fz2("FLOAT_LIST_PACKED", 36, 36, 3, r04Var2);
        fz2 fz2Var38 = new fz2("INT64_LIST_PACKED", 37, 37, 3, r04Var3);
        fz2 fz2Var39 = new fz2("UINT64_LIST_PACKED", 38, 38, 3, r04Var3);
        fz2 fz2Var40 = new fz2("INT32_LIST_PACKED", 39, 39, 3, r04Var4);
        fz2 fz2Var41 = new fz2("FIXED64_LIST_PACKED", 40, 40, 3, r04Var3);
        fz2 fz2Var42 = new fz2("FIXED32_LIST_PACKED", 41, 41, 3, r04Var4);
        fz2 fz2Var43 = new fz2("BOOL_LIST_PACKED", 42, 42, 3, r04Var5);
        fz2 fz2Var44 = new fz2("UINT32_LIST_PACKED", 43, 43, 3, r04Var4);
        fz2 fz2Var45 = new fz2("ENUM_LIST_PACKED", 44, 44, 3, r04Var9);
        fz2 fz2Var46 = new fz2("SFIXED32_LIST_PACKED", 45, 45, 3, r04Var4);
        fz2 fz2Var47 = new fz2("SFIXED64_LIST_PACKED", 46, 46, 3, r04Var3);
        fz2 fz2Var48 = new fz2("SINT32_LIST_PACKED", 47, 47, 3, r04Var4);
        fz2 fz2Var49 = new fz2("SINT64_LIST_PACKED", 48, 48, 3, r04Var3);
        W = fz2Var49;
        Y = new fz2[]{fz2Var, fz2Var2, fz2Var3, fz2Var4, fz2Var5, fz2Var6, fz2Var7, fz2Var8, fz2Var9, fz2Var10, fz2Var11, fz2Var12, fz2Var13, fz2Var14, fz2Var15, fz2Var16, fz2Var17, fz2Var18, fz2Var19, fz2Var20, fz2Var21, fz2Var22, fz2Var23, fz2Var24, fz2Var25, fz2Var26, fz2Var27, fz2Var28, fz2Var29, fz2Var30, fz2Var31, fz2Var32, fz2Var33, fz2Var34, fz2Var35, fz2Var36, fz2Var37, fz2Var38, fz2Var39, fz2Var40, fz2Var41, fz2Var42, fz2Var43, fz2Var44, fz2Var45, fz2Var46, fz2Var47, fz2Var48, fz2Var49, new fz2("GROUP_LIST", 49, 49, 2, r04Var7), new fz2("MAP", 50, 50, 4, r04.U)};
        fz2[] fz2VarArrValues = values();
        X = new fz2[fz2VarArrValues.length];
        for (fz2 fz2Var50 : fz2VarArrValues) {
            X[fz2Var50.U] = fz2Var50;
        }
    }

    public fz2(String str, int i, int i2, int i3, r04 r04Var) {
        super(str, i);
        this.U = i2;
        int iD = uq1.D(i3);
        if (iD == 1 || iD == 3) {
            r04Var.getClass();
        }
        if (i3 == 1) {
            r04Var.ordinal();
        }
    }

    public static fz2 valueOf(String str) {
        return (fz2) Enum.valueOf(fz2.class, str);
    }

    public static fz2[] values() {
        return (fz2[]) Y.clone();
    }
}
