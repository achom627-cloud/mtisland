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
public final class w68 {
    public static final w68 V;
    public static final w68 W;
    public static final w68[] X;
    public static final /* synthetic */ w68[] Y;
    public final int U;

    /* JADX INFO: Fake field, exist only in values array */
    w68 EF0;

    static {
        m78 m78Var = m78.Y;
        w68 w68Var = new w68("DOUBLE", 0, 0, 1, m78Var);
        m78 m78Var2 = m78.X;
        w68 w68Var2 = new w68("FLOAT", 1, 1, 1, m78Var2);
        m78 m78Var3 = m78.W;
        w68 w68Var3 = new w68("INT64", 2, 2, 1, m78Var3);
        w68 w68Var4 = new w68("UINT64", 3, 3, 1, m78Var3);
        m78 m78Var4 = m78.V;
        w68 w68Var5 = new w68("INT32", 4, 4, 1, m78Var4);
        w68 w68Var6 = new w68("FIXED64", 5, 5, 1, m78Var3);
        w68 w68Var7 = new w68("FIXED32", 6, 6, 1, m78Var4);
        m78 m78Var5 = m78.Z;
        w68 w68Var8 = new w68("BOOL", 7, 7, 1, m78Var5);
        m78 m78Var6 = m78.a0;
        w68 w68Var9 = new w68("STRING", 8, 8, 1, m78Var6);
        m78 m78Var7 = m78.d0;
        w68 w68Var10 = new w68("MESSAGE", 9, 9, 1, m78Var7);
        m78 m78Var8 = m78.b0;
        w68 w68Var11 = new w68("BYTES", 10, 10, 1, m78Var8);
        w68 w68Var12 = new w68("UINT32", 11, 11, 1, m78Var4);
        m78 m78Var9 = m78.c0;
        w68 w68Var13 = new w68("ENUM", 12, 12, 1, m78Var9);
        w68 w68Var14 = new w68("SFIXED32", 13, 13, 1, m78Var4);
        w68 w68Var15 = new w68("SFIXED64", 14, 14, 1, m78Var3);
        w68 w68Var16 = new w68("SINT32", 15, 15, 1, m78Var4);
        w68 w68Var17 = new w68("SINT64", 16, 16, 1, m78Var3);
        w68 w68Var18 = new w68("GROUP", 17, 17, 1, m78Var7);
        w68 w68Var19 = new w68("DOUBLE_LIST", 18, 18, 2, m78Var);
        w68 w68Var20 = new w68("FLOAT_LIST", 19, 19, 2, m78Var2);
        w68 w68Var21 = new w68("INT64_LIST", 20, 20, 2, m78Var3);
        w68 w68Var22 = new w68("UINT64_LIST", 21, 21, 2, m78Var3);
        w68 w68Var23 = new w68("INT32_LIST", 22, 22, 2, m78Var4);
        w68 w68Var24 = new w68("FIXED64_LIST", 23, 23, 2, m78Var3);
        w68 w68Var25 = new w68("FIXED32_LIST", 24, 24, 2, m78Var4);
        w68 w68Var26 = new w68("BOOL_LIST", 25, 25, 2, m78Var5);
        w68 w68Var27 = new w68("STRING_LIST", 26, 26, 2, m78Var6);
        w68 w68Var28 = new w68("MESSAGE_LIST", 27, 27, 2, m78Var7);
        w68 w68Var29 = new w68("BYTES_LIST", 28, 28, 2, m78Var8);
        w68 w68Var30 = new w68("UINT32_LIST", 29, 29, 2, m78Var4);
        w68 w68Var31 = new w68("ENUM_LIST", 30, 30, 2, m78Var9);
        w68 w68Var32 = new w68("SFIXED32_LIST", 31, 31, 2, m78Var4);
        w68 w68Var33 = new w68("SFIXED64_LIST", 32, 32, 2, m78Var3);
        w68 w68Var34 = new w68("SINT32_LIST", 33, 33, 2, m78Var4);
        w68 w68Var35 = new w68("SINT64_LIST", 34, 34, 2, m78Var3);
        w68 w68Var36 = new w68("DOUBLE_LIST_PACKED", 35, 35, 3, m78Var);
        V = w68Var36;
        w68 w68Var37 = new w68("FLOAT_LIST_PACKED", 36, 36, 3, m78Var2);
        w68 w68Var38 = new w68("INT64_LIST_PACKED", 37, 37, 3, m78Var3);
        w68 w68Var39 = new w68("UINT64_LIST_PACKED", 38, 38, 3, m78Var3);
        w68 w68Var40 = new w68("INT32_LIST_PACKED", 39, 39, 3, m78Var4);
        w68 w68Var41 = new w68("FIXED64_LIST_PACKED", 40, 40, 3, m78Var3);
        w68 w68Var42 = new w68("FIXED32_LIST_PACKED", 41, 41, 3, m78Var4);
        w68 w68Var43 = new w68("BOOL_LIST_PACKED", 42, 42, 3, m78Var5);
        w68 w68Var44 = new w68("UINT32_LIST_PACKED", 43, 43, 3, m78Var4);
        w68 w68Var45 = new w68("ENUM_LIST_PACKED", 44, 44, 3, m78Var9);
        w68 w68Var46 = new w68("SFIXED32_LIST_PACKED", 45, 45, 3, m78Var4);
        w68 w68Var47 = new w68("SFIXED64_LIST_PACKED", 46, 46, 3, m78Var3);
        w68 w68Var48 = new w68("SINT32_LIST_PACKED", 47, 47, 3, m78Var4);
        w68 w68Var49 = new w68("SINT64_LIST_PACKED", 48, 48, 3, m78Var3);
        W = w68Var49;
        Y = new w68[]{w68Var, w68Var2, w68Var3, w68Var4, w68Var5, w68Var6, w68Var7, w68Var8, w68Var9, w68Var10, w68Var11, w68Var12, w68Var13, w68Var14, w68Var15, w68Var16, w68Var17, w68Var18, w68Var19, w68Var20, w68Var21, w68Var22, w68Var23, w68Var24, w68Var25, w68Var26, w68Var27, w68Var28, w68Var29, w68Var30, w68Var31, w68Var32, w68Var33, w68Var34, w68Var35, w68Var36, w68Var37, w68Var38, w68Var39, w68Var40, w68Var41, w68Var42, w68Var43, w68Var44, w68Var45, w68Var46, w68Var47, w68Var48, w68Var49, new w68("GROUP_LIST", 49, 49, 2, m78Var7), new w68("MAP", 50, 50, 4, m78.U)};
        w68[] w68VarArrValues = values();
        X = new w68[w68VarArrValues.length];
        for (w68 w68Var50 : w68VarArrValues) {
            X[w68Var50.U] = w68Var50;
        }
    }

    public w68(String str, int i, int i2, int i3, m78 m78Var) {
        super(str, i);
        this.U = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            m78Var.getClass();
        }
        if (i3 == 1) {
            m78 m78Var2 = m78.U;
            m78Var.ordinal();
        }
    }

    public static w68[] values() {
        return (w68[]) Y.clone();
    }
}
