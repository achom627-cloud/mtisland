package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ur1 implements n93 {
    public final /* synthetic */ int U = 2;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ j93 b0;

    public /* synthetic */ ur1(lu4 lu4Var, int i, hf1 hf1Var, boolean z, List list, x83 x83Var, int i2) {
        this.V = lu4Var;
        this.X = i;
        this.Z = hf1Var;
        this.W = z;
        this.a0 = list;
        this.b0 = x83Var;
        this.Y = i2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        j93 j93Var = this.b0;
        Object obj3 = this.a0;
        Object obj4 = this.Z;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(49);
                u69.a(this.V, this.W, (mo6) obj4, this.X, this.Y, (String) obj3, (z83) j93Var, (ra3) obj, iJ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(this.X | 1);
                gf5.e(this.V, this.W, (lu4) obj4, (ij1) obj3, (ij1) j93Var, (ra3) obj, iJ2, this.Y);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(this.Y | 1);
                h1a.a(this.V, this.X, (hf1) obj4, this.W, (List) obj3, (x83) j93Var, (ra3) obj, iJ3);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ ur1(lu4 lu4Var, boolean z, lu4 lu4Var2, ij1 ij1Var, ij1 ij1Var2, int i, int i2) {
        this.V = lu4Var;
        this.W = z;
        this.Z = lu4Var2;
        this.a0 = ij1Var;
        this.b0 = ij1Var2;
        this.X = i;
        this.Y = i2;
    }

    public /* synthetic */ ur1(lu4 lu4Var, boolean z, mo6 mo6Var, int i, int i2, String str, z83 z83Var, int i3) {
        this.V = lu4Var;
        this.W = z;
        this.Z = mo6Var;
        this.X = i;
        this.Y = i2;
        this.a0 = str;
        this.b0 = z83Var;
    }
}
