package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q31 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ q31(qx0 qx0Var, lu4 lu4Var, y31 y31Var, boolean z, int i, int i2) {
        this.U = 3;
        this.Z = qx0Var;
        this.a0 = lu4Var;
        this.V = y31Var;
        this.W = z;
        this.X = i;
        this.Y = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = this.X;
        Object obj3 = this.Z;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.V;
        Object obj5 = this.a0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(1);
                p58.e(this.X, (List) obj3, this.Y, this.W, (x83) obj5, (z83) obj4, (ra3) obj, iJ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(i2 | 1);
                x79.b(this.Z, (z83) obj4, this.W, (ij1) obj5, (ra3) obj, iJ2, this.Y);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(1);
                k2a.a(this.X, (dx2) obj3, this.Y, this.W, (sq1) obj5, (z83) obj4, (ra3) obj, iJ3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ4 = hv9.j(i2 | 1);
                wt6.a((qx0) obj3, (lu4) obj5, (y31) obj4, this.W, (ra3) obj, iJ4, this.Y);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ q31(int i, Object obj, int i2, boolean z, Object obj2, z83 z83Var, int i3, int i4) {
        this.U = i4;
        this.X = i;
        this.Z = obj;
        this.Y = i2;
        this.W = z;
        this.a0 = obj2;
        this.V = z83Var;
    }

    public /* synthetic */ q31(Object obj, z83 z83Var, boolean z, ij1 ij1Var, int i, int i2) {
        this.U = 1;
        this.Z = obj;
        this.V = z83Var;
        this.W = z;
        this.a0 = ij1Var;
        this.X = i;
        this.Y = i2;
    }
}
