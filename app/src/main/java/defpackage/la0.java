package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class la0 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ wf5 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;
    public final /* synthetic */ Object e0;
    public final /* synthetic */ j93 f0;

    public /* synthetic */ la0(x83 x83Var, lu4 lu4Var, boolean z, mo6 mo6Var, fa0 fa0Var, ja0 ja0Var, w50 w50Var, wf5 wf5Var, o93 o93Var, int i, int i2) {
        this.U = 0;
        this.a0 = x83Var;
        this.V = lu4Var;
        this.X = z;
        this.b0 = mo6Var;
        this.c0 = fa0Var;
        this.d0 = ja0Var;
        this.e0 = w50Var;
        this.W = wf5Var;
        this.f0 = o93Var;
        this.Y = i;
        this.Z = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        int i2 = this.Y;
        j93 j93Var = this.f0;
        Object obj3 = this.e0;
        Object obj4 = this.d0;
        Object obj5 = this.c0;
        Object obj6 = this.b0;
        Object obj7 = this.a0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                x7a.a((x83) obj7, this.V, this.X, (mo6) obj6, (fa0) obj5, (ja0) obj4, (w50) obj3, this.W, (o93) j93Var, (ra3) obj, iJ, this.Z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                s8a.b(this.V, (v94) obj7, this.W, (ks) obj6, (a30) obj5, (v03) obj4, this.X, (ie) obj3, (z83) j93Var, (ra3) obj, iJ2, this.Z);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(i2 | 1);
                s8a.a(this.V, (v94) obj7, this.W, (ms) obj6, (z20) obj5, (v03) obj4, this.X, (ie) obj3, (z83) j93Var, (ra3) obj, iJ3, this.Z);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ la0(lu4 lu4Var, v94 v94Var, wf5 wf5Var, Object obj, Object obj2, v03 v03Var, boolean z, ie ieVar, z83 z83Var, int i, int i2, int i3) {
        this.U = i3;
        this.V = lu4Var;
        this.a0 = v94Var;
        this.W = wf5Var;
        this.b0 = obj;
        this.c0 = obj2;
        this.d0 = v03Var;
        this.X = z;
        this.e0 = ieVar;
        this.f0 = z83Var;
        this.Y = i;
        this.Z = i2;
    }
}
