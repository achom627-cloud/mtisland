package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mp1 {
    public final tw6 a = new tw6();

    public static void b(mp1 mp1Var, n93 n93Var, ij1 ij1Var, x83 x83Var, int i) {
        if ((i & 8) != 0) {
            ij1Var = null;
        }
        mp1Var.a.add(new ij1(-1789283891, true, new e01(n93Var, mp1Var, ij1Var, x83Var)));
    }

    public final void a(lp1 lp1Var, ra3 ra3Var, int i) {
        ra3Var.c0(-798501095);
        int i2 = (ra3Var.f(lp1Var) ? 4 : 2) | i | (ra3Var.f(this) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            tw6 tw6Var = this.a;
            int size = tw6Var.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((o93) tw6Var.get(i3)).h(lp1Var, ra3Var, Integer.valueOf(i2 & 14));
            }
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, this, lp1Var, 19);
        }
    }
}
