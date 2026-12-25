package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z71 implements x83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ z71(vz vzVar, int i, int i2, x8a x8aVar, m74 m74Var) {
        this.X = vzVar;
        this.V = i;
        this.W = i2;
        this.Y = x8aVar;
        this.Z = m74Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        Object obj = this.Z;
        Object obj2 = this.Y;
        Object obj3 = this.X;
        switch (i) {
            case 0:
                ((x83) obj3).c();
                t7a.e((gr1) obj2, null, null, new b81((v94) obj, this.V, this.W, null, 0), 3);
                return mm7.a;
            default:
                vz vzVar = (vz) obj3;
                sc7 sc7Var = (sc7) vzVar.e;
                x8a x8aVar = (x8a) obj2;
                int iIntValue = ((Number) ((m74) obj).getValue()).intValue();
                boolean z = x8aVar.V;
                boolean z2 = x8aVar.p() == ks1.U;
                int i2 = this.V;
                long j = sc7Var.j(i2);
                vv4 vv4Var = sc7Var.b;
                int i3 = ad7.c;
                int iG = (int) (j >> 32);
                int iD = vv4Var.d(iG);
                int i4 = vv4Var.f;
                if (iD != iIntValue) {
                    iG = iIntValue >= i4 ? sc7Var.g(i4 - 1) : sc7Var.g(iIntValue);
                }
                int iC = (int) (j & 4294967295L);
                if (vv4Var.d(iC) != iIntValue) {
                    iC = iIntValue >= i4 ? vv4Var.c(i4 - 1, false) : vv4Var.c(iIntValue, false);
                }
                int i5 = this.W;
                if (iG == i5) {
                    return vzVar.a(iC);
                }
                if (iC == i5) {
                    return vzVar.a(iG);
                }
                if (!(z ^ z2) ? i2 >= iG : i2 > iC) {
                    iG = iC;
                }
                return vzVar.a(iG);
        }
    }

    public /* synthetic */ z71(x83 x83Var, gr1 gr1Var, v94 v94Var, int i, int i2) {
        this.X = x83Var;
        this.Y = gr1Var;
        this.Z = v94Var;
        this.V = i;
        this.W = i2;
    }
}
