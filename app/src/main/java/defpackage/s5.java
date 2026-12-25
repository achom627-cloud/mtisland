package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s5 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ long W;
    public final /* synthetic */ qz6 X;
    public final /* synthetic */ e6 Y;
    public final /* synthetic */ cl4 Z;
    public final /* synthetic */ qz6 a0;
    public final /* synthetic */ pg1 b0;

    public /* synthetic */ s5(long j, qz6 qz6Var, e6 e6Var, cl4 cl4Var, qz6 qz6Var2, pg1 pg1Var, oy4 oy4Var) {
        this.W = j;
        this.X = qz6Var;
        this.Y = e6Var;
        this.Z = cl4Var;
        this.a0 = qz6Var2;
        this.b0 = pg1Var;
        this.V = oy4Var;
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
                    e6 e6Var = this.Y;
                    qz6 qz6Var = this.X;
                    pg1 pg1Var = this.b0;
                    ij1 ij1VarC = i29.c(-1041210983, new vq3(oy4Var, e6Var, qz6Var, pg1Var), ra3Var);
                    lu4 lu4VarC = nt6.c(iu4.b, 1.0f);
                    long j = this.W;
                    boolean zE = ra3Var.e(j);
                    Object objO = ra3Var.O();
                    lo8 lo8Var = wk1.a;
                    if (zE || objO == lo8Var) {
                        objO = new v5(0, j);
                        ra3Var.k0(objO);
                    }
                    lu4 lu4VarP = nt6.p(d79.d(lu4VarC, (z83) objO), 3);
                    int i2 = st6.a;
                    wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var) + 98.0f, 7);
                    boolean zF = ra3Var.f(qz6Var) | ra3Var.h(e6Var);
                    cl4 cl4Var = this.Z;
                    boolean zH = zF | ra3Var.h(cl4Var);
                    qz6 qz6Var2 = this.a0;
                    boolean zF2 = ra3Var.f(qz6Var2) | zH | ra3Var.h(pg1Var);
                    Object objO2 = ra3Var.O();
                    if (zF2 || objO2 == lo8Var) {
                        i4 i4Var = new i4(qz6Var, e6Var, cl4Var, qz6Var2, pg1Var, 1);
                        ra3Var.k0(i4Var);
                        objO2 = i4Var;
                    }
                    gf5.b(ij1VarC, lu4VarP, wf5VarD, (z83) objO2, ra3Var, 6);
                }
                break;
            default:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    oy4 oy4Var2 = this.V;
                    i69.a(((n31) oy4Var2.getValue()).f, 0, i29.c(1732991449, new s5(this.W, this.X, this.Y, this.Z, this.a0, this.b0, oy4Var2), ra3Var2), ra3Var2, 384);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ s5(oy4 oy4Var, long j, qz6 qz6Var, e6 e6Var, cl4 cl4Var, qz6 qz6Var2, pg1 pg1Var) {
        this.V = oy4Var;
        this.W = j;
        this.X = qz6Var;
        this.Y = e6Var;
        this.Z = cl4Var;
        this.a0 = qz6Var2;
        this.b0 = pg1Var;
    }
}
