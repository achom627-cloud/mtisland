package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g90 implements dw7 {
    public Object U = q90.p;
    public wl0 V;
    public final /* synthetic */ o90 W;

    public g90(o90 o90Var) {
        this.W = o90Var;
    }

    public final Object a(sp1 sp1Var) throws Throwable {
        d91 d91VarT;
        Boolean bool;
        Object obj = this.U;
        boolean z = true;
        if (obj == q90.p || obj == q90.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = o90.c0;
            o90 o90Var = this.W;
            d91 d91Var = (d91) atomicReferenceFieldUpdater.get(o90Var);
            while (!o90Var.F()) {
                long andIncrement = o90.Y.getAndIncrement(o90Var);
                long j = q90.b;
                long j2 = andIncrement / j;
                int i = (int) (andIncrement % j);
                if (d91Var.Y != j2) {
                    d91VarT = o90Var.t(j2, d91Var);
                    if (d91VarT == null) {
                        continue;
                    }
                } else {
                    d91VarT = d91Var;
                }
                Object objT = o90Var.T(d91VarT, i, andIncrement, null);
                v2 v2Var = q90.m;
                d71 d71Var = null;
                if (objT == v2Var) {
                    ev2.r("unreachable");
                    return null;
                }
                v2 v2Var2 = q90.o;
                if (objT == v2Var2) {
                    if (andIncrement < o90Var.z()) {
                        d91VarT.b();
                    }
                    d91Var = d91VarT;
                } else {
                    if (objT == q90.n) {
                        o90 o90Var2 = this.W;
                        wl0 wl0VarD = jaa.d(o6a.c(sp1Var));
                        try {
                            this.V = wl0VarD;
                            Object objT2 = o90Var2.T(d91VarT, i, andIncrement, this);
                            z83 z83Var = o90Var2.V;
                            if (objT2 != v2Var) {
                                if (objT2 == v2Var2) {
                                    if (andIncrement < o90Var2.z()) {
                                        d91VarT.b();
                                    }
                                    d91 d91Var2 = (d91) o90.c0.get(o90Var2);
                                    while (true) {
                                        if (o90Var2.F()) {
                                            wl0 wl0Var = this.V;
                                            wl0Var.getClass();
                                            this.V = null;
                                            this.U = q90.l;
                                            Throwable thV = o90Var.v();
                                            if (thV != null) {
                                                wl0Var.j(new g66(thV));
                                                break;
                                            }
                                            wl0Var.j(Boolean.FALSE);
                                            break;
                                        }
                                        long andIncrement2 = o90.Y.getAndIncrement(o90Var2);
                                        long j3 = q90.b;
                                        long j4 = andIncrement2 / j3;
                                        int i2 = (int) (andIncrement2 % j3);
                                        if (d91Var2.Y != j4) {
                                            d91 d91VarT2 = o90Var2.t(j4, d91Var2);
                                            if (d91VarT2 != null) {
                                                d91Var2 = d91VarT2;
                                            }
                                        }
                                        Object objT3 = o90Var2.T(d91Var2, i2, andIncrement2, this);
                                        if (objT3 == q90.m) {
                                            b(d91Var2, i2);
                                            break;
                                        }
                                        if (objT3 == q90.o) {
                                            if (andIncrement2 < o90Var2.z()) {
                                                d91Var2.b();
                                            }
                                        } else {
                                            if (objT3 == q90.n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            d91Var2.b();
                                            this.U = objT3;
                                            this.V = null;
                                            bool = Boolean.TRUE;
                                            if (z83Var != null) {
                                                d71Var = new d71(8, z83Var, objT3);
                                            }
                                        }
                                    }
                                } else {
                                    d91VarT.b();
                                    this.U = objT2;
                                    this.V = null;
                                    bool = Boolean.TRUE;
                                    if (z83Var != null) {
                                        d71Var = new d71(8, z83Var, objT2);
                                    }
                                }
                                wl0VarD.l(bool, d71Var);
                                break;
                            }
                            b(d91VarT, i);
                            return wl0VarD.v();
                        } catch (Throwable th) {
                            wl0VarD.E();
                            throw th;
                        }
                    }
                    d91VarT.b();
                    this.U = objT;
                }
            }
            this.U = q90.l;
            Throwable thV2 = o90Var.v();
            if (thV2 != null) {
                int i3 = zy6.a;
                throw thV2;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.dw7
    public final void b(og6 og6Var, int i) {
        wl0 wl0Var = this.V;
        if (wl0Var != null) {
            wl0Var.b(og6Var, i);
        }
    }

    public final Object c() throws Throwable {
        Object obj = this.U;
        v2 v2Var = q90.p;
        if (obj == v2Var) {
            ev2.r("`hasNext()` has not been invoked");
            return null;
        }
        this.U = v2Var;
        if (obj != q90.l) {
            return obj;
        }
        Throwable thX = this.W.x();
        int i = zy6.a;
        throw thX;
    }
}
