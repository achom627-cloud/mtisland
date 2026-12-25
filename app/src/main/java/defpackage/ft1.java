package defpackage;

import com.pryshedko.mtisland.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'W' uses external variables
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
public final class ft1 {
    public static final fa6 V;
    public static final ft1 W;
    public static final ft1 X;
    public static final ft1 Y;
    public static final ft1 Z;
    public static final ft1 a0;
    public static final /* synthetic */ ft1[] b0;
    public final n53 U;

    static {
        n63 n63Var = n63.Z;
        m56 m56VarA = t0a.a(R.font.google_sans_flex_light, n63Var, 12);
        n63 n63Var2 = n63.a0;
        m56 m56VarA2 = t0a.a(R.font.google_sans_flex_regular, n63Var2, 12);
        n63 n63Var3 = n63.b0;
        m56 m56VarA3 = t0a.a(R.font.google_sans_flex_medium, n63Var3, 12);
        m56 m56VarA4 = t0a.a(R.font.google_sans_flex_semi_bold, n63.c0, 12);
        n63 n63Var4 = n63.d0;
        ft1 ft1Var = new ft1("OPEN_SANS", 0, s0a.a(m56VarA, m56VarA2, m56VarA3, m56VarA4, t0a.a(R.font.google_sans_flex_bold, n63Var4, 12), t0a.a(R.font.google_sans_flex_extrabold, n63.e0, 12)));
        W = ft1Var;
        ft1 ft1Var2 = new ft1("NUNITO", 1, s0a.a(t0a.a(R.font.nunito_light, n63Var, 12), t0a.a(R.font.nunito_regular, n63Var2, 12), t0a.a(R.font.nunito_italic, n63Var2, 8), t0a.a(R.font.nunito_medium, n63Var3, 12), t0a.a(R.font.nunito_bold, n63Var4, 12)));
        ft1 ft1Var3 = new ft1("INTER", 2, s0a.a(t0a.a(R.font.inter_light, n63Var, 12), t0a.a(R.font.inter_regular, n63Var2, 12), t0a.a(R.font.inter_italic, n63Var2, 8), t0a.a(R.font.inter_medium, n63Var3, 12), t0a.a(R.font.inter_regular, n63.Y, 12), t0a.a(R.font.inter_bold, n63Var4, 12)));
        X = ft1Var3;
        ft1 ft1Var4 = new ft1("RUBIK", 3, s0a.a(t0a.a(R.font.rubik_light, n63Var, 12), t0a.a(R.font.rubik_regular, n63Var2, 12), t0a.a(R.font.rubik_italik, n63Var2, 8), t0a.a(R.font.rubik_medium, n63Var3, 12), t0a.a(R.font.rubik_bold, n63Var4, 12)));
        Y = ft1Var4;
        ft1 ft1Var5 = new ft1("PIXEL", 4, s0a.a(t0a.a(R.font.product_light, n63Var, 12), t0a.a(R.font.product_regular, n63Var2, 12), t0a.a(R.font.product_italic, n63Var2, 8), t0a.a(R.font.product_medium, n63Var3, 12), t0a.a(R.font.product_bold, n63Var4, 12)));
        ft1 ft1Var6 = new ft1("GEIST", 5, s0a.a(t0a.a(R.font.geist_light, n63Var, 12), t0a.a(R.font.geist_regular, n63Var2, 12), t0a.a(R.font.geist_italic, n63Var2, 8), t0a.a(R.font.geist_medium, n63Var3, 12), t0a.a(R.font.geist_bold, n63Var4, 12)));
        ft1 ft1Var7 = new ft1("DM_SANS", 6, s0a.a(t0a.a(R.font.dm_sans_light, n63Var, 12), t0a.a(R.font.dm_sans_regular, n63Var2, 12), t0a.a(R.font.dm_sans_italic, n63Var2, 8), t0a.a(R.font.dm_sans_medium, n63Var3, 12), t0a.a(R.font.dm_sans_bold, n63Var4, 12)));
        ft1 ft1Var8 = new ft1("GOLOS", 7, s0a.a(t0a.a(R.font.golos_regular, n63Var, 12), t0a.a(R.font.golos_regular, n63Var2, 12), t0a.a(R.font.golos_regular, n63Var2, 8), t0a.a(R.font.golos_medium, n63Var3, 12), t0a.a(R.font.golos_bold, n63Var4, 12)));
        Z = ft1Var8;
        ft1 ft1Var9 = new ft1("SYSTEM", 8, n53.U);
        a0 = ft1Var9;
        b0 = new ft1[]{ft1Var, ft1Var2, ft1Var3, ft1Var4, ft1Var5, ft1Var6, ft1Var7, ft1Var8, ft1Var9};
        V = new fa6(14);
    }

    public ft1(String str, int i, n53 n53Var) {
        super(str, i);
        this.U = n53Var;
    }

    public static ft1 valueOf(String str) {
        return (ft1) Enum.valueOf(ft1.class, str);
    }

    public static ft1[] values() {
        return (ft1[]) b0.clone();
    }
}
