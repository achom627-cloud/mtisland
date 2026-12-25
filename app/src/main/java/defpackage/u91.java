package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u91 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ lu4 Y;
    public final /* synthetic */ int Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ u91(Object obj, long j, int i, s86 s86Var, lu4 lu4Var, int i2, int i3) {
        this.U = i3;
        this.a0 = obj;
        this.V = j;
        this.W = i;
        this.X = s86Var;
        this.Y = lu4Var;
        this.Z = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = this.Z;
        int i3 = this.W;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.X;
        Object obj4 = this.a0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                f58.a((u20) obj4, this.V, this.W, (s86) obj3, this.Y, (ra3) obj, iJ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                f58.o((x91) obj4, this.V, this.W, (s86) obj3, this.Y, (ra3) obj, iJ2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(i3 | 1);
                uq3.a((kt3) obj4, (String) obj3, this.Y, this.V, (ra3) obj, iJ3, this.Z);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ4 = hv9.j(i3 | 1);
                uq3.b((zg5) obj4, (String) obj3, this.Y, this.V, (ra3) obj, iJ4, this.Z);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ u91(Object obj, String str, lu4 lu4Var, long j, int i, int i2, int i3) {
        this.U = i3;
        this.a0 = obj;
        this.X = str;
        this.Y = lu4Var;
        this.V = j;
        this.W = i;
        this.Z = i2;
    }
}
