package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zk extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ Object a0;
    public long b0;
    public /* synthetic */ long c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zk(lj ljVar, long j, long j2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = ljVar;
        this.b0 = j;
        this.c0 = j2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((zk) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 1:
                return ((zk) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                long j = ((ns7) obj).a;
                zk zkVar = new zk((wf6) this.a0, (rp1) obj2);
                zkVar.c0 = j;
                return zkVar.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.a0;
        switch (i) {
            case 0:
                return new zk((lj) obj2, this.b0, this.c0, rp1Var, 0);
            case 1:
                return new zk((lj) obj2, this.b0, this.c0, rp1Var, 1);
            default:
                zk zkVar = new zk((wf6) obj2, rp1Var);
                zkVar.c0 = ((ns7) obj).a;
                return zkVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        long j;
        Object objB;
        Object objA;
        long j2;
        long j3;
        long j4;
        Object objA2;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        Object obj2 = this.a0;
        switch (i) {
            case 0:
                lj ljVar = (lj) obj2;
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    ef1 ef1Var = new ef1(this.b0);
                    xy6 xy6VarE = u2a.e(0.0f, 0.0f, null, 7);
                    this.Z = 1;
                    if (lj.c(ljVar, ef1Var, xy6VarE, null, null, this, 12) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                ef1 ef1Var2 = new ef1(this.c0);
                xy6 xy6VarE2 = u2a.e(0.0f, 0.0f, null, 7);
                this.Z = 2;
                if (lj.c(ljVar, ef1Var2, xy6VarE2, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            case 1:
                lj ljVar2 = (lj) obj2;
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    ef1 ef1Var3 = new ef1(this.b0);
                    xy6 xy6VarE3 = u2a.e(0.0f, 0.0f, null, 7);
                    this.Z = 1;
                    if (lj.c(ljVar2, ef1Var3, xy6VarE3, null, null, this, 12) != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                ef1 ef1Var4 = new ef1(this.c0);
                xy6 xy6VarE4 = u2a.e(0.0f, 0.0f, null, 7);
                this.Z = 2;
                if (lj.c(ljVar2, ef1Var4, xy6VarE4, null, null, this, 12) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            default:
                wf6 wf6Var = (wf6) obj2;
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        j = this.c0;
                        fy9.e(obj);
                        objB = obj;
                    } else if (i4 == 2) {
                        j3 = this.b0;
                        j2 = this.c0;
                        fy9.e(obj);
                        objA = obj;
                        long j5 = ((ns7) objA).a;
                        b25 b25Var = wf6Var.f;
                        long jD = ns7.d(j3, j5);
                        this.c0 = j2;
                        this.b0 = j5;
                        this.Z = 3;
                        j4 = j5;
                        objA2 = b25Var.a(jD, j4, this);
                        if (objA2 == hr1Var) {
                            return hr1Var;
                        }
                    } else {
                        if (i4 != 3) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        long j6 = this.b0;
                        long j7 = this.c0;
                        fy9.e(obj);
                        j2 = j7;
                        j4 = j6;
                        objA2 = obj;
                    }
                    return new ns7(ns7.d(j2, ns7.d(j4, ((ns7) objA2).a)));
                }
                fy9.e(obj);
                j = this.c0;
                b25 b25Var2 = wf6Var.f;
                this.c0 = j;
                this.Z = 1;
                objB = b25Var2.b(j, this);
                if (objB == hr1Var) {
                    return hr1Var;
                }
                long jD2 = ns7.d(j, ((ns7) objB).a);
                this.c0 = j;
                this.b0 = jD2;
                this.Z = 2;
                objA = wf6Var.a(jD2, this);
                if (objA == hr1Var) {
                    return hr1Var;
                }
                j2 = j;
                j3 = jD2;
                long j8 = ((ns7) objA).a;
                b25 b25Var3 = wf6Var.f;
                long jD3 = ns7.d(j3, j8);
                this.c0 = j2;
                this.b0 = j8;
                this.Z = 3;
                j4 = j8;
                objA2 = b25Var3.a(jD3, j4, this);
                if (objA2 == hr1Var) {
                    return hr1Var;
                }
                return new ns7(ns7.d(j2, ns7.d(j4, ((ns7) objA2).a)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk(wf6 wf6Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 2;
        this.a0 = wf6Var;
    }
}
