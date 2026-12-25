package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qu6 extends e67 implements o93 {
    public int Y;
    public /* synthetic */ Object Z;
    public /* synthetic */ long a0;
    public final /* synthetic */ nx4 b0;
    public final /* synthetic */ bv6 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu6(nx4 nx4Var, bv6 bv6Var, rp1 rp1Var) {
        super(3, rp1Var);
        this.b0 = nx4Var;
        this.c0 = bv6Var;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        long j = ((p95) obj2).a;
        qu6 qu6Var = new qu6(this.b0, this.c0, (rp1) obj3);
        qu6Var.Z = (ss5) obj;
        qu6Var.a0 = j;
        return qu6Var.x(mm7.a);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) throws Throwable {
        Throwable th;
        int i = this.Y;
        us5 us5Var = null;
        nx4 nx4Var = this.b0;
        hr1 hr1Var = hr1.U;
        try {
            if (i != 0) {
                if (i == 1) {
                    us5Var = (us5) this.Z;
                    fy9.e(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        th = (Throwable) this.Z;
                        fy9.e(obj);
                        throw th;
                    }
                    fy9.e(obj);
                }
                return mm7.a;
            }
            fy9.e(obj);
            ss5 ss5Var = (ss5) this.Z;
            long j = this.a0;
            us5 us5Var2 = new us5(j);
            try {
                nx4Var.b(us5Var2);
                this.c0.f(j);
                this.Z = us5Var2;
                this.Y = 1;
                obj = ss5Var.g(this);
                if (obj != hr1Var) {
                    us5Var = us5Var2;
                }
            } catch (Throwable th2) {
                th = th2;
                us5Var = us5Var2;
                if (us5Var == null) {
                    throw th;
                }
                ts5 ts5Var = new ts5(us5Var);
                this.Z = th;
                this.Y = 3;
                if (nx4Var.a(ts5Var, this) != hr1Var) {
                    th = th;
                    throw th;
                }
            }
            return hr1Var;
            nx4Var.b(((Boolean) obj).booleanValue() ? new vs5(us5Var) : new ts5(us5Var));
            return mm7.a;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
