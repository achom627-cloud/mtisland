package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'X' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dn5 {
    public static final dn5 W;
    public static final dn5 X;
    public static final dn5 Y;
    public static final dn5 Z;
    public static final dn5 a0;
    public static final dn5 b0;
    public static final dn5 c0;
    public static final dn5 d0;
    public static final dn5 e0;
    public static final /* synthetic */ dn5[] f0;
    public static final /* synthetic */ ft2 g0;
    public final bn5 U;
    public final boolean V;

    static {
        dn5 dn5Var = new dn5("DESIGN_0", 0, bn5.U, false);
        W = dn5Var;
        bn5 bn5Var = bn5.V;
        dn5 dn5Var2 = new dn5("DESIGN_1", 1, bn5Var, true);
        X = dn5Var2;
        dn5 dn5Var3 = new dn5("DESIGN_2", 2, bn5Var, false);
        Y = dn5Var3;
        bn5 bn5Var2 = bn5.W;
        dn5 dn5Var4 = new dn5("DESIGN_3", 3, bn5Var2, true);
        Z = dn5Var4;
        dn5 dn5Var5 = new dn5("DESIGN_4", 4, bn5Var2, false);
        a0 = dn5Var5;
        bn5 bn5Var3 = bn5.X;
        dn5 dn5Var6 = new dn5("DESIGN_5", 5, bn5Var3, true);
        b0 = dn5Var6;
        dn5 dn5Var7 = new dn5("DESIGN_6", 6, bn5Var3, false);
        c0 = dn5Var7;
        bn5 bn5Var4 = bn5.Y;
        dn5 dn5Var8 = new dn5("DESIGN_7", 7, bn5Var4, true);
        d0 = dn5Var8;
        dn5 dn5Var9 = new dn5("DESIGN_8", 8, bn5Var4, false);
        e0 = dn5Var9;
        dn5[] dn5VarArr = {dn5Var, dn5Var2, dn5Var3, dn5Var4, dn5Var5, dn5Var6, dn5Var7, dn5Var8, dn5Var9};
        f0 = dn5VarArr;
        g0 = new ft2(dn5VarArr);
    }

    public dn5(String str, int i, bn5 bn5Var, boolean z) {
        super(str, i);
        this.U = bn5Var;
        this.V = z;
    }

    public static dn5 valueOf(String str) {
        return (dn5) Enum.valueOf(dn5.class, str);
    }

    public static dn5[] values() {
        return (dn5[]) f0.clone();
    }
}
