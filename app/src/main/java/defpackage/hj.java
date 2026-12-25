package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hj extends e67 implements z83 {
    public bm Y;
    public f26 Z;
    public int a0;
    public final /* synthetic */ lj b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ l87 d0;
    public final /* synthetic */ long e0;
    public final /* synthetic */ z83 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj(lj ljVar, Object obj, l87 l87Var, long j, z83 z83Var, rp1 rp1Var) {
        super(1, rp1Var);
        this.b0 = ljVar;
        this.c0 = obj;
        this.d0 = l87Var;
        this.e0 = j;
        this.f0 = z83Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        return ((hj) u((rp1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        return new hj(this.b0, this.c0, this.d0, this.e0, this.f0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        bm bmVar;
        f26 f26Var;
        l87 l87Var = this.d0;
        lj ljVar = this.b0;
        bm bmVar2 = ljVar.c;
        int i = this.a0;
        try {
            if (i == 0) {
                fy9.e(obj);
                bmVar2.W = (hm) ljVar.a.a.n(this.c0);
                ljVar.e.setValue(l87Var.c);
                ljVar.d.setValue(Boolean.TRUE);
                bm bmVar3 = new bm(bmVar2.U, bmVar2.V.getValue(), w2a.b(bmVar2.W), bmVar2.X, Long.MIN_VALUE, bmVar2.Z);
                f26 f26Var2 = new f26();
                long j = this.e0;
                n7 n7Var = new n7(ljVar, bmVar3, this.f0, f26Var2, 2);
                this.Y = bmVar3;
                this.Z = f26Var2;
                this.a0 = 1;
                Object objB = p7a.b(bmVar3, l87Var, j, n7Var, this);
                hr1 hr1Var = hr1.U;
                if (objB == hr1Var) {
                    return hr1Var;
                }
                bmVar = bmVar3;
                f26Var = f26Var2;
            } else {
                if (i != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                f26Var = this.Z;
                bmVar = this.Y;
                fy9.e(obj);
            }
            ql qlVar = f26Var.U ? ql.U : ql.V;
            lj.a(ljVar);
            return new vl(bmVar, qlVar);
        } catch (CancellationException e) {
            lj.a(ljVar);
            throw e;
        }
    }
}
