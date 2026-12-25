package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g9 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ float V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ j93 X;

    public /* synthetic */ g9(float f, x83 x83Var, z83 z83Var, int i) {
        this.V = f;
        this.W = x83Var;
        this.X = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        j93 j93Var = this.X;
        Object obj3 = this.W;
        float f = this.V;
        switch (i) {
            case 0:
                d64 d64Var = (d64) obj3;
                ij1 ij1Var = (ij1) j93Var;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    e0a.b(null, new ls(8.0f, true, new ev2(2)), new ls(f, true, new ev2(2)), null, 0, 0, i29.c(879927511, new d71(7, d64Var, ij1Var), ra3Var), ra3Var, 1572864, 57);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                l5a.a(f, (x83) obj3, (z83) j93Var, (ra3) obj, hv9.j(49));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ g9(float f, d64 d64Var, ij1 ij1Var) {
        this.V = f;
        this.W = d64Var;
        this.X = ij1Var;
    }
}
