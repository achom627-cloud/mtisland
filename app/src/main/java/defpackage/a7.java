package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a7 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ qz6 V;
    public final /* synthetic */ j7 W;
    public final /* synthetic */ dt7 X;
    public final /* synthetic */ qz6 Y;
    public final /* synthetic */ pg1 Z;
    public final /* synthetic */ oy4 a0;

    public /* synthetic */ a7(oy4 oy4Var, qz6 qz6Var, j7 j7Var, dt7 dt7Var, qz6 qz6Var2, pg1 pg1Var) {
        this.a0 = oy4Var;
        this.V = qz6Var;
        this.W = j7Var;
        this.X = dt7Var;
        this.Y = qz6Var2;
        this.Z = pg1Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(1 & iIntValue, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    oy4 oy4Var = this.a0;
                    i69.a(((n31) oy4Var.getValue()).f, 0, i29.c(1513387103, new a7(this.V, this.W, this.X, this.Y, this.Z, oy4Var), ra3Var), ra3Var, 384);
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    qz6 qz6Var = this.Y;
                    oy4 oy4Var2 = this.a0;
                    j7 j7Var = this.W;
                    qz6 qz6Var2 = this.V;
                    pg1 pg1Var = this.Z;
                    ij1 ij1VarC = i29.c(1379253279, new c7(qz6Var, oy4Var2, j7Var, qz6Var2, pg1Var), ra3Var2);
                    lu4 lu4VarP = nt6.p(x79.f(nt6.c(iu4.b, 1.0f), 22.0f, 0.0f, 0.0f, 14), 3);
                    int i2 = st6.a;
                    wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, 98.0f + ((sd6) ra3Var2.j(xq7.d)).j, 7);
                    boolean zF = ra3Var2.f(qz6Var2) | ra3Var2.h(j7Var);
                    dt7 dt7Var = this.X;
                    boolean zH = ra3Var2.h(dt7Var) | zF | ra3Var2.f(qz6Var) | ra3Var2.h(pg1Var);
                    Object objO = ra3Var2.O();
                    if (zH || objO == wk1.a) {
                        i4 i4Var = new i4(qz6Var2, j7Var, dt7Var, qz6Var, pg1Var, 2);
                        ra3Var2.k0(i4Var);
                        objO = i4Var;
                    }
                    gf5.b(ij1VarC, lu4VarP, wf5VarD, (z83) objO, ra3Var2, 6);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ a7(qz6 qz6Var, j7 j7Var, dt7 dt7Var, qz6 qz6Var2, pg1 pg1Var, oy4 oy4Var) {
        this.V = qz6Var;
        this.W = j7Var;
        this.X = dt7Var;
        this.Y = qz6Var2;
        this.Z = pg1Var;
        this.a0 = oy4Var;
    }
}
