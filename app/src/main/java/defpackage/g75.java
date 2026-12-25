package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g75 implements p93 {
    public final /* synthetic */ List U;
    public final /* synthetic */ b75 V;
    public final /* synthetic */ z83 W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ x83 Z;
    public final /* synthetic */ List a0;

    public g75(List list, b75 b75Var, z83 z83Var, Context context, boolean z, x83 x83Var, List list2) {
        this.U = list;
        this.V = b75Var;
        this.W = z83Var;
        this.X = context;
        this.Y = z;
        this.Z = x83Var;
        this.a0 = list2;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        q74 q74Var = (q74) obj;
        int iIntValue = ((Number) obj2).intValue();
        ra3 ra3Var = (ra3) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (ra3Var.f(q74Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ra3Var.d(iIntValue) ? 32 : 16;
        }
        if (ra3Var.R(i & 1, (i & 147) != 146)) {
            a75 a75Var = (a75) this.U.get(iIntValue);
            ra3Var.a0(-351052292);
            b75 b75Var = this.V;
            o11 o11VarA = b75Var.a(iIntValue);
            boolean zH = ra3Var.h(a75Var) | ra3Var.f(this.W) | ra3Var.h(this.X) | ra3Var.g(this.Y) | ra3Var.f(this.Z);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                e75 e75Var = new e75(a75Var, this.W, this.X, this.Y, this.Z);
                ra3Var.k0(e75Var);
                objO = e75Var;
            }
            x83 x83Var = (x83) objO;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = nt6.e(iu4Var, 40.0f);
            wf5 wf5Var = ga0.a;
            x7a.a(x83Var, lu4VarE, false, null, ga0.a(o11VarA.a, o11VarA.b, 0L, 0L, ra3Var, 12), null, o11VarA.c, new wf5(0.0f, 0.0f, 0.0f, 0.0f), i29.c(-2026764860, new f75(a75Var, b75Var), ra3Var), ra3Var, 817889328, 300);
            if (iIntValue != this.a0.size() - 1) {
                ra3Var.a0(-1535305272);
                h5a.b(ra3Var, nt6.n(iu4Var, 16.0f));
            } else {
                ra3Var.a0(-349773202);
            }
            ra3Var.p(false);
            ra3Var.p(false);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
