package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bi6 implements o93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ long V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ dt7 X;
    public final /* synthetic */ n93 Y;
    public final /* synthetic */ boolean Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;

    public /* synthetic */ bi6(long j, boolean z, dt7 dt7Var, n93 n93Var, boolean z2, q05 q05Var, oy4 oy4Var, gr1 gr1Var, Context context) {
        this.V = j;
        this.W = z;
        this.X = dt7Var;
        this.Y = n93Var;
        this.Z = z2;
        this.a0 = q05Var;
        this.b0 = oy4Var;
        this.c0 = gr1Var;
        this.d0 = context;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.d0;
        Object obj5 = this.c0;
        Object obj6 = this.b0;
        Object obj7 = this.a0;
        switch (i) {
            case 0:
                q05 q05Var = (q05) obj7;
                oy4 oy4Var = (oy4) obj6;
                gr1 gr1Var = (gr1) obj5;
                Context context = (Context) obj4;
                ih5 ih5Var = (ih5) obj;
                ra3 ra3Var = (ra3) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ih5Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ra3Var.f(ih5Var) : ra3Var.h(ih5Var) ? 4 : 2;
                }
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                    ra3Var.U();
                } else {
                    g1a.c(this.V, this.W, this.X, this.Y, this.Z, q05Var, oy4Var, gr1Var, context, ih5Var, ra3Var);
                }
                break;
            default:
                List list = (List) obj7;
                x83 x83Var = (x83) obj6;
                z83 z83Var = (z83) obj5;
                z83 z83Var2 = (z83) obj4;
                int iIntValue2 = ((Integer) obj).intValue();
                ra3 ra3Var2 = (ra3) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ra3Var2.d(iIntValue2) ? 4 : 2;
                }
                if (!ra3Var2.R(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    ra3Var2.U();
                } else {
                    i1a.b(this.V, this.W, this.X, this.Y, this.Z, x83Var, z83Var, z83Var2, (ih5) df1.I(iIntValue2, list), ra3Var2);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ bi6(List list, long j, boolean z, dt7 dt7Var, n93 n93Var, boolean z2, x83 x83Var, z83 z83Var, z83 z83Var2) {
        this.a0 = list;
        this.V = j;
        this.W = z;
        this.X = dt7Var;
        this.Y = n93Var;
        this.Z = z2;
        this.b0 = x83Var;
        this.c0 = z83Var;
        this.d0 = z83Var2;
    }
}
