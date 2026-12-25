package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p11 {
    public static final p11 U;
    public static final p11 V;
    public static final p11 W;
    public static final /* synthetic */ p11[] X;
    public static final /* synthetic */ ft2 Y;

    static {
        p11 p11Var = new p11("FILLED", 0);
        U = p11Var;
        p11 p11Var2 = new p11("TONAL", 1);
        V = p11Var2;
        p11 p11Var3 = new p11("OUTLINE", 2);
        W = p11Var3;
        p11[] p11VarArr = {p11Var, p11Var2, p11Var3};
        X = p11VarArr;
        Y = new ft2(p11VarArr);
    }

    public static p11 valueOf(String str) {
        return (p11) Enum.valueOf(p11.class, str);
    }

    public static p11[] values() {
        return (p11[]) X.clone();
    }

    public final o11 a(long j, long j2) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return new o11(j, j2, null);
        }
        if (iOrdinal == 1) {
            float f = gn1.a;
            return new o11(ef1.b(0.44f, j), j, null);
        }
        if (iOrdinal == 2) {
            return new o11(ef1.i, j, new w50(2.0f, new ex6(j)));
        }
        ev2.m();
        return null;
    }
}
