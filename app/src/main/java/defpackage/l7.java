package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l7 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ sd6 W;
    public final /* synthetic */ qz6 X;
    public final /* synthetic */ w7 Y;
    public final /* synthetic */ qz6 Z;
    public final /* synthetic */ pg1 a0;

    public /* synthetic */ l7(oy4 oy4Var, sd6 sd6Var, qz6 qz6Var, w7 w7Var, qz6 qz6Var2, pg1 pg1Var) {
        this.V = oy4Var;
        this.W = sd6Var;
        this.X = qz6Var;
        this.Y = w7Var;
        this.Z = qz6Var2;
        this.a0 = pg1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    oy4 oy4Var = this.V;
                    w7 w7Var = this.Y;
                    qz6 qz6Var = this.X;
                    pg1 pg1Var = this.a0;
                    ij1 ij1VarC = i29.c(1672988487, new m7(oy4Var, w7Var, qz6Var, pg1Var), ra3Var);
                    lu4 lu4VarE = x79.e(nt6.p(nt6.c(iu4.b, 1.0f), 3), 22.0f, 0.0f, 0.0f, ra3Var, 14);
                    int i2 = st6.a;
                    wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, 98.0f + this.W.j, 7);
                    boolean zF = ra3Var.f(qz6Var) | ra3Var.h(w7Var);
                    qz6 qz6Var2 = this.Z;
                    boolean zF2 = zF | ra3Var.f(qz6Var2) | ra3Var.h(pg1Var);
                    Object objO = ra3Var.O();
                    if (zF2 || objO == wk1.a) {
                        objO = new n7(qz6Var, w7Var, qz6Var2, pg1Var);
                        ra3Var.k0(objO);
                    }
                    gf5.b(ij1VarC, lu4VarE, wf5VarD, (z83) objO, ra3Var, 6);
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    oy4 oy4Var2 = this.V;
                    i69.a(((n31) oy4Var2.getValue()).f, 0, i29.c(-1411850361, new l7(this.W, this.X, this.Y, this.Z, this.a0, oy4Var2), ra3Var2), ra3Var2, 384);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ l7(sd6 sd6Var, qz6 qz6Var, w7 w7Var, qz6 qz6Var2, pg1 pg1Var, oy4 oy4Var) {
        this.W = sd6Var;
        this.X = qz6Var;
        this.Y = w7Var;
        this.Z = qz6Var2;
        this.a0 = pg1Var;
        this.V = oy4Var;
    }
}
