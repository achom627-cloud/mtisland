package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class le7 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ long V;
    public final /* synthetic */ long W;
    public final /* synthetic */ int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ le7(lu4 lu4Var, String str, long j, long j2, int i) {
        this.Y = lu4Var;
        this.Z = str;
        this.V = j;
        this.W = j2;
        this.X = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.X;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                taa.a((lu4) obj4, (String) obj3, this.V, this.W, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).intValue();
                int iJ2 = hv9.j(i2 | 1);
                taa.b((mo6) obj4, this.V, this.W, (ef1) obj3, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ le7(mo6 mo6Var, long j, long j2, ef1 ef1Var, int i) {
        this.Y = mo6Var;
        this.V = j;
        this.W = j2;
        this.Z = ef1Var;
        this.X = i;
    }
}
