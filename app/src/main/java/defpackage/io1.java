package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class io1 extends e67 implements n93 {
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ jo1 a0;
    public final /* synthetic */ bo7 b0;
    public final /* synthetic */ m80 c0;
    public final /* synthetic */ long d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io1(jo1 jo1Var, bo7 bo7Var, m80 m80Var, long j, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = jo1Var;
        this.b0 = bo7Var;
        this.c0 = m80Var;
        this.d0 = j;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        return ((io1) v((rp1) obj2, (gr1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        io1 io1Var = new io1(this.a0, this.b0, this.c0, this.d0, rp1Var);
        io1Var.Z = obj;
        return io1Var;
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        jo1 jo1Var = this.a0;
        d80 d80Var = jo1Var.n0;
        int i = this.Y;
        try {
            try {
                if (i == 0) {
                    fy9.e(obj);
                    t04 t04VarE = u6a.e(((gr1) this.Z).g());
                    jo1Var.q0 = true;
                    wf6 wf6Var = jo1Var.j0;
                    vy4 vy4Var = vy4.U;
                    ho1 ho1Var = new ho1(this.b0, jo1Var, this.c0, this.d0, t04VarE, null);
                    this.Y = 1;
                    Object objG = wf6Var.g(vy4Var, ho1Var, this);
                    hr1 hr1Var = hr1.U;
                    if (objG == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                d80Var.b();
                jo1Var.q0 = false;
                d80Var.a(null);
                jo1Var.o0 = false;
                return mm7.a;
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th) {
            jo1Var.q0 = false;
            d80Var.a(null);
            jo1Var.o0 = false;
            throw th;
        }
    }
}
