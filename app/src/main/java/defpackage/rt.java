package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rt implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    public /* synthetic */ rt(lu4 lu4Var, int i, x83 x83Var, String str, Integer num, String str2, int i2) {
        this.U = 1;
        this.V = lu4Var;
        this.W = i;
        this.Y = x83Var;
        this.Z = str;
        this.a0 = num;
        this.b0 = str2;
        this.X = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = this.X;
        int i3 = this.W;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.b0;
        Object obj4 = this.a0;
        Object obj5 = this.Z;
        Object obj6 = this.V;
        Object obj7 = this.Y;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                e4a.a((cu) obj7, (lu4) obj6, (z83) obj5, (o9) obj4, (zo1) obj3, (ra3) obj, hv9.j(i3 | 1), hv9.j(i2));
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                paa.e((lu4) obj6, this.W, (x83) obj7, (String) obj5, (Integer) obj4, (String) obj3, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                jn4.a((fg1) obj7, (gv4) obj6, (tp6) obj5, (ck7) obj4, (ij1) obj3, (ra3) obj, hv9.j(i3 | 1), this.X);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ rt(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, int i2, int i3) {
        this.U = i3;
        this.Y = obj;
        this.V = obj2;
        this.Z = obj3;
        this.a0 = obj4;
        this.b0 = obj5;
        this.W = i;
        this.X = i2;
    }
}
