package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lv3 {
    public final ty4 a = new ty4(new jv3[16]);
    public final ji5 b = a5a.k(Boolean.FALSE);
    public long c = Long.MIN_VALUE;
    public final ji5 d = a5a.k(Boolean.TRUE);

    public final void a(int i, ra3 ra3Var) {
        ra3Var.c0(-318043801);
        int i2 = (ra3Var.h(this) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            Object objO = ra3Var.O();
            rp1 rp1Var = null;
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(null);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            if (((Boolean) this.d.getValue()).booleanValue() || ((Boolean) this.b.getValue()).booleanValue()) {
                ra3Var.a0(-144841960);
                boolean zH = ra3Var.h(this);
                Object objO2 = ra3Var.O();
                if (zH || objO2 == lo8Var) {
                    objO2 = new hf(oy4Var, this, rp1Var, 14);
                    ra3Var.k0(objO2);
                }
                f79.c((n93) objO2, ra3Var, this);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-143455237);
                ra3Var.p(false);
            }
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new a0(this, i, 25);
        }
    }
}
