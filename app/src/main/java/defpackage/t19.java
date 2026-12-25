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
public final class t19 {
    public static final t19 V;
    public static final t19 W;
    public static final t19[] X;
    public static final /* synthetic */ t19[] Y;
    public final int U;

    /* JADX INFO: Fake field, exist only in values array */
    t19 EF0;

    static {
        g49 g49Var = g49.Y;
        t19 t19Var = new t19("DOUBLE", 0, 0, 1, g49Var);
        g49 g49Var2 = g49.X;
        t19 t19Var2 = new t19("FLOAT", 1, 1, 1, g49Var2);
        g49 g49Var3 = g49.W;
        t19 t19Var3 = new t19("INT64", 2, 2, 1, g49Var3);
        t19 t19Var4 = new t19("UINT64", 3, 3, 1, g49Var3);
        g49 g49Var4 = g49.V;
        t19 t19Var5 = new t19("INT32", 4, 4, 1, g49Var4);
        t19 t19Var6 = new t19("FIXED64", 5, 5, 1, g49Var3);
        t19 t19Var7 = new t19("FIXED32", 6, 6, 1, g49Var4);
        g49 g49Var5 = g49.Z;
        t19 t19Var8 = new t19("BOOL", 7, 7, 1, g49Var5);
        g49 g49Var6 = g49.a0;
        t19 t19Var9 = new t19("STRING", 8, 8, 1, g49Var6);
        g49 g49Var7 = g49.d0;
        t19 t19Var10 = new t19("MESSAGE", 9, 9, 1, g49Var7);
        g49 g49Var8 = g49.b0;
        t19 t19Var11 = new t19("BYTES", 10, 10, 1, g49Var8);
        t19 t19Var12 = new t19("UINT32", 11, 11, 1, g49Var4);
        g49 g49Var9 = g49.c0;
        t19 t19Var13 = new t19("ENUM", 12, 12, 1, g49Var9);
        t19 t19Var14 = new t19("SFIXED32", 13, 13, 1, g49Var4);
        t19 t19Var15 = new t19("SFIXED64", 14, 14, 1, g49Var3);
        t19 t19Var16 = new t19("SINT32", 15, 15, 1, g49Var4);
        t19 t19Var17 = new t19("SINT64", 16, 16, 1, g49Var3);
        t19 t19Var18 = new t19("GROUP", 17, 17, 1, g49Var7);
        t19 t19Var19 = new t19("DOUBLE_LIST", 18, 18, 2, g49Var);
        t19 t19Var20 = new t19("FLOAT_LIST", 19, 19, 2, g49Var2);
        t19 t19Var21 = new t19("INT64_LIST", 20, 20, 2, g49Var3);
        t19 t19Var22 = new t19("UINT64_LIST", 21, 21, 2, g49Var3);
        t19 t19Var23 = new t19("INT32_LIST", 22, 22, 2, g49Var4);
        t19 t19Var24 = new t19("FIXED64_LIST", 23, 23, 2, g49Var3);
        t19 t19Var25 = new t19("FIXED32_LIST", 24, 24, 2, g49Var4);
        t19 t19Var26 = new t19("BOOL_LIST", 25, 25, 2, g49Var5);
        t19 t19Var27 = new t19("STRING_LIST", 26, 26, 2, g49Var6);
        t19 t19Var28 = new t19("MESSAGE_LIST", 27, 27, 2, g49Var7);
        t19 t19Var29 = new t19("BYTES_LIST", 28, 28, 2, g49Var8);
        t19 t19Var30 = new t19("UINT32_LIST", 29, 29, 2, g49Var4);
        t19 t19Var31 = new t19("ENUM_LIST", 30, 30, 2, g49Var9);
        t19 t19Var32 = new t19("SFIXED32_LIST", 31, 31, 2, g49Var4);
        t19 t19Var33 = new t19("SFIXED64_LIST", 32, 32, 2, g49Var3);
        t19 t19Var34 = new t19("SINT32_LIST", 33, 33, 2, g49Var4);
        t19 t19Var35 = new t19("SINT64_LIST", 34, 34, 2, g49Var3);
        t19 t19Var36 = new t19("DOUBLE_LIST_PACKED", 35, 35, 3, g49Var);
        V = t19Var36;
        t19 t19Var37 = new t19("FLOAT_LIST_PACKED", 36, 36, 3, g49Var2);
        t19 t19Var38 = new t19("INT64_LIST_PACKED", 37, 37, 3, g49Var3);
        t19 t19Var39 = new t19("UINT64_LIST_PACKED", 38, 38, 3, g49Var3);
        t19 t19Var40 = new t19("INT32_LIST_PACKED", 39, 39, 3, g49Var4);
        t19 t19Var41 = new t19("FIXED64_LIST_PACKED", 40, 40, 3, g49Var3);
        t19 t19Var42 = new t19("FIXED32_LIST_PACKED", 41, 41, 3, g49Var4);
        t19 t19Var43 = new t19("BOOL_LIST_PACKED", 42, 42, 3, g49Var5);
        t19 t19Var44 = new t19("UINT32_LIST_PACKED", 43, 43, 3, g49Var4);
        t19 t19Var45 = new t19("ENUM_LIST_PACKED", 44, 44, 3, g49Var9);
        t19 t19Var46 = new t19("SFIXED32_LIST_PACKED", 45, 45, 3, g49Var4);
        t19 t19Var47 = new t19("SFIXED64_LIST_PACKED", 46, 46, 3, g49Var3);
        t19 t19Var48 = new t19("SINT32_LIST_PACKED", 47, 47, 3, g49Var4);
        t19 t19Var49 = new t19("SINT64_LIST_PACKED", 48, 48, 3, g49Var3);
        W = t19Var49;
        Y = new t19[]{t19Var, t19Var2, t19Var3, t19Var4, t19Var5, t19Var6, t19Var7, t19Var8, t19Var9, t19Var10, t19Var11, t19Var12, t19Var13, t19Var14, t19Var15, t19Var16, t19Var17, t19Var18, t19Var19, t19Var20, t19Var21, t19Var22, t19Var23, t19Var24, t19Var25, t19Var26, t19Var27, t19Var28, t19Var29, t19Var30, t19Var31, t19Var32, t19Var33, t19Var34, t19Var35, t19Var36, t19Var37, t19Var38, t19Var39, t19Var40, t19Var41, t19Var42, t19Var43, t19Var44, t19Var45, t19Var46, t19Var47, t19Var48, t19Var49, new t19("GROUP_LIST", 49, 49, 2, g49Var7), new t19("MAP", 50, 50, 4, g49.U)};
        t19[] t19VarArrValues = values();
        X = new t19[t19VarArrValues.length];
        for (t19 t19Var50 : t19VarArrValues) {
            X[t19Var50.U] = t19Var50;
        }
    }

    public t19(String str, int i, int i2, int i3, g49 g49Var) {
        super(str, i);
        this.U = i2;
        int i4 = i3 - 1;
        if (i4 == 1 || i4 == 3) {
            g49Var.getClass();
        }
        if (i3 == 1) {
            g49 g49Var2 = g49.U;
            g49Var.ordinal();
        }
    }

    public static t19[] values() {
        return (t19[]) Y.clone();
    }
}
