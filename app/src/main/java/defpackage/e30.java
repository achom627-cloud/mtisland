package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e30 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ lu4 V;
    public final /* synthetic */ int W;
    public final /* synthetic */ long X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ s86 Z;
    public final /* synthetic */ x83 a0;
    public final /* synthetic */ Serializable b0;

    public /* synthetic */ e30(lu4 lu4Var, int i, ArrayList arrayList, long j, long j2, s86 s86Var, x83 x83Var, int i2) {
        this.V = lu4Var;
        this.W = i;
        this.b0 = arrayList;
        this.X = j;
        this.Y = j2;
        this.Z = s86Var;
        this.a0 = x83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Serializable serializable = this.b0;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iJ = hv9.j(1);
                z5a.b(this.V, (Integer) serializable, this.W, this.X, this.Y, this.Z, this.a0, (ra3) obj, iJ);
                break;
            default:
                ((Integer) obj2).getClass();
                int iJ2 = hv9.j(1);
                d55.a(this.V, this.W, (ArrayList) serializable, this.X, this.Y, this.Z, this.a0, (ra3) obj, iJ2);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ e30(lu4 lu4Var, Integer num, int i, long j, long j2, s86 s86Var, x83 x83Var, int i2) {
        this.V = lu4Var;
        this.b0 = num;
        this.W = i;
        this.X = j;
        this.Y = j2;
        this.Z = s86Var;
        this.a0 = x83Var;
    }
}
