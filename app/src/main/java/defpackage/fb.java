package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fb {
    public final h84 a;
    public final ea b;
    public final yl c;
    public final z83 d;
    public final ji5 g;
    public final fi5 k;
    public final ji5 l;
    public final ji5 m;
    public final bb n;
    public final bz3 e = new bz3();
    public final fw3 f = new fw3(this);
    public final mc2 h = a5a.e(new ua(this, 0));
    public final mc2 i = a5a.e(new ua(this, 1));
    public final fi5 j = new fi5(Float.NaN);

    public fb(du4 du4Var, h84 h84Var, ea eaVar, yl ylVar, z83 z83Var) {
        this.a = h84Var;
        this.b = eaVar;
        this.c = ylVar;
        this.d = z83Var;
        this.g = a5a.k(du4Var);
        a5a.f(new ua(this, 2), z09.b0);
        this.k = new fi5(0.0f);
        this.l = a5a.k(null);
        this.m = a5a.k(new ll4(lr2.U));
        this.n = new bb(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(vy4 vy4Var, db dbVar, sp1 sp1Var) {
        wa waVar;
        if (sp1Var instanceof wa) {
            waVar = (wa) sp1Var;
            int i = waVar.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                waVar.Z = i - Integer.MIN_VALUE;
            } else {
                waVar = new wa(this, sp1Var);
            }
        } else {
            waVar = new wa(this, sp1Var);
        }
        Object obj = waVar.X;
        int i2 = waVar.Z;
        fi5 fi5Var = this.j;
        z83 z83Var = this.d;
        try {
            if (i2 == 0) {
                fy9.e(obj);
                bz3 bz3Var = this.e;
                rp1 rp1Var = null;
                xa xaVar = new xa(this, dbVar, rp1Var, 0);
                waVar.Z = 1;
                bz3Var.getClass();
                Object objD = l69.d(new dr0(vy4Var, bz3Var, xaVar, rp1Var, 3), waVar);
                hr1 hr1Var = hr1.U;
                if (objD == hr1Var) {
                    return hr1Var;
                }
            } else {
                if (i2 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
            }
            Object objA = d().a(fi5Var.i());
            if (objA != null && Math.abs(fi5Var.i() - d().d(objA)) <= 0.5f && ((Boolean) z83Var.n(objA)).booleanValue()) {
                g(objA);
            }
            return mm7.a;
        } catch (Throwable th) {
            Object objA2 = d().a(fi5Var.i());
            if (objA2 == null || Math.abs(fi5Var.i() - d().d(objA2)) > 0.5f || !((Boolean) z83Var.n(objA2)).booleanValue()) {
                throw th;
            }
            g(objA2);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object b(Object obj, vy4 vy4Var, ha haVar, sp1 sp1Var) throws Throwable {
        ya yaVar;
        if (sp1Var instanceof ya) {
            yaVar = (ya) sp1Var;
            int i = yaVar.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                yaVar.Z = i - Integer.MIN_VALUE;
            } else {
                yaVar = new ya(this, sp1Var);
            }
        } else {
            yaVar = new ya(this, sp1Var);
        }
        ya yaVar2 = yaVar;
        Object obj2 = yaVar2.X;
        int i2 = yaVar2.Z;
        fi5 fi5Var = this.j;
        z83 z83Var = this.d;
        rp1 rp1Var = null;
        try {
            if (i2 == 0) {
                fy9.e(obj2);
                if (d().a.containsKey(obj)) {
                    bz3 bz3Var = this.e;
                    try {
                        ab abVar = new ab(this, obj, haVar, rp1Var, 0);
                        yaVar2.Z = 1;
                        bz3Var.getClass();
                        Object objD = l69.d(new dr0(vy4Var, bz3Var, abVar, rp1Var, 3), yaVar2);
                        hr1 hr1Var = hr1.U;
                        if (objD == hr1Var) {
                            return hr1Var;
                        }
                    } catch (Throwable th) {
                        th = th;
                        rp1Var = null;
                        h(rp1Var);
                        Object objA = d().a(fi5Var.i());
                        if (objA != null && Math.abs(fi5Var.i() - d().d(objA)) <= 0.5f && ((Boolean) z83Var.n(objA)).booleanValue()) {
                            g(objA);
                        }
                        throw th;
                    }
                } else {
                    g(obj);
                }
                return mm7.a;
            }
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(obj2);
            h(null);
            Object objA2 = d().a(fi5Var.i());
            if (objA2 != null && Math.abs(fi5Var.i() - d().d(objA2)) <= 0.5f && ((Boolean) z83Var.n(objA2)).booleanValue()) {
                g(objA2);
            }
            return mm7.a;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final Object c(float f, float f2, Object obj) {
        ll4 ll4VarD = d();
        float fD = ll4VarD.d(obj);
        float fFloatValue = ((Number) this.b.c()).floatValue();
        if (fD != f && !Float.isNaN(fD)) {
            h84 h84Var = this.a;
            if (fD < f) {
                if (f2 >= fFloatValue) {
                    Object objB = ll4VarD.b(f, true);
                    objB.getClass();
                    return objB;
                }
                Object objB2 = ll4VarD.b(f, true);
                objB2.getClass();
                if (f >= Math.abs(Math.abs(((Number) h84Var.n(Float.valueOf(Math.abs(ll4VarD.d(objB2) - fD)))).floatValue()) + fD)) {
                    return objB2;
                }
            } else {
                if (f2 <= (-fFloatValue)) {
                    Object objB3 = ll4VarD.b(f, false);
                    objB3.getClass();
                    return objB3;
                }
                Object objB4 = ll4VarD.b(f, false);
                objB4.getClass();
                float fAbs = Math.abs(fD - Math.abs(((Number) h84Var.n(Float.valueOf(Math.abs(fD - ll4VarD.d(objB4))))).floatValue()));
                if (f >= 0.0f ? f <= fAbs : Math.abs(f) >= fAbs) {
                    return objB4;
                }
            }
        }
        return obj;
    }

    public final ll4 d() {
        return (ll4) this.m.getValue();
    }

    public final float e(float f) {
        Float fValueOf;
        fi5 fi5Var = this.j;
        float fI = (Float.isNaN(fi5Var.i()) ? 0.0f : fi5Var.i()) + f;
        float fC = d().c();
        Collection collectionValues = d().a.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        if (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
            }
            fValueOf = Float.valueOf(fFloatValue);
        } else {
            fValueOf = null;
        }
        return xu9.b(fI, fC, fValueOf != null ? fValueOf.floatValue() : Float.NaN);
    }

    public final float f() {
        fi5 fi5Var = this.j;
        if (!Float.isNaN(fi5Var.i())) {
            return fi5Var.i();
        }
        ev2.r("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        return 0.0f;
    }

    public final void g(Object obj) {
        this.g.setValue(obj);
    }

    public final void h(Object obj) {
        this.l.setValue(obj);
    }

    public final Object i(float f, sp1 sp1Var) {
        Object value = this.g.getValue();
        Object objC = c(f(), f, value);
        boolean zBooleanValue = ((Boolean) this.d.n(objC)).booleanValue();
        hr1 hr1Var = hr1.U;
        if (zBooleanValue) {
            Object objB = t1a.b(this, objC, f, sp1Var);
            if (objB == hr1Var) {
                return objB;
            }
        } else {
            Object objB2 = t1a.b(this, value, f, sp1Var);
            if (objB2 == hr1Var) {
                return objB2;
            }
        }
        return mm7.a;
    }
}
