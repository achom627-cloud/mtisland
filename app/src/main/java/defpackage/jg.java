package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jg implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ jg(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2, int i3) {
        this.U = i3;
        this.X = obj;
        this.Y = obj2;
        this.Z = obj3;
        this.a0 = obj4;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = this.V;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.a0;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                pg.a((or5) obj6, (x83) obj5, (pr5) obj4, (ij1) obj3, (ra3) obj, hv9.j(i2 | 1), this.W);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(this.W | 1);
                k58.b((hs4) obj6, (a01) obj5, (a01) obj4, (ht0) obj3, this.V, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                s69.b((v85) obj6, (lu4) obj5, (a01) obj4, (ef1) obj3, (ra3) obj, hv9.j(i2 | 1), this.W);
                break;
        }
        return mm7Var;
    }
}
