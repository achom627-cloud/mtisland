package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fu4 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ long W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ fu4(lu4 lu4Var, k21 k21Var, an5 an5Var, long j, int i) {
        this.U = 2;
        this.Y = lu4Var;
        this.Z = k21Var;
        this.X = an5Var;
        this.W = j;
        this.V = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = this.V;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.X;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(i2 | 1);
                ep8.a((x83) obj5, this.W, (au4) obj4, (ij1) obj3, (ra3) obj, iJ);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(24577);
                nh5.b((List) obj5, this.V, this.W, (z83) obj4, (ij1) obj3, (ra3) obj, iJ2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iJ3 = hv9.j(i2 | 1);
                ed9.a((lu4) obj5, (k21) obj4, (an5) obj3, this.W, (ra3) obj, iJ3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ4 = hv9.j(i2 | 1);
                iv7.b((iu0) obj5, this.W, (List) obj4, (lu4) obj3, (ra3) obj, iJ4);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ fu4(Object obj, long j, Object obj2, Object obj3, int i, int i2) {
        this.U = i2;
        this.Y = obj;
        this.W = j;
        this.Z = obj2;
        this.X = obj3;
        this.V = i;
    }

    public /* synthetic */ fu4(List list, int i, long j, z83 z83Var, ij1 ij1Var, int i2) {
        this.U = 1;
        this.Y = list;
        this.V = i;
        this.W = j;
        this.Z = z83Var;
        this.X = ij1Var;
    }
}
