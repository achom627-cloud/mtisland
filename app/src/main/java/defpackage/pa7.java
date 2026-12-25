package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pa7 {
    public static final String a = y27.q("H", 10);

    public static long a(hd7 hd7Var, dc2 dc2Var, m53 m53Var) {
        uf ufVarB = b(hd7Var, dc2Var, m53Var, 1, false);
        return (((long) i9a.b(ufVarB.a.b())) << 32) | (((long) i9a.b(ufVarB.f)) & 4294967295L);
    }

    public static final uf b(hd7 hd7Var, dc2 dc2Var, m53 m53Var, int i, boolean z) {
        String strO = df1.O(xu9.i(0, i), "\n", null, null, new ri6(24), 30);
        kr2 kr2Var = kr2.U;
        return new uf(new yf(strO, hd7Var, kr2Var, kr2Var, m53Var, dc2Var, z), i, 1, jn1.b(0, 0, 0, 0, 15));
    }
}
