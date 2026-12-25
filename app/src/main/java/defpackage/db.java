package defpackage;

import java.io.InputStream;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class db extends e67 implements o93 {
    public final /* synthetic */ int Y;
    public int Z;
    public /* synthetic */ Object a0;
    public /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db(fw3 fw3Var, hf hfVar, rp1 rp1Var) {
        super(3, rp1Var);
        this.Y = 0;
        this.a0 = fw3Var;
        this.b0 = hfVar;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.Y;
        int i2 = 3;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return new db((fw3) this.a0, (hf) this.b0, (rp1) obj3).x(mm7Var);
            case 1:
                db dbVar = new db((y31) this.b0, (rp1) obj3, 1);
                dbVar.a0 = (u13) obj;
                return dbVar.x(mm7Var);
            case 2:
                db dbVar2 = new db(i2, 2, (rp1) obj3);
                dbVar2.a0 = (u13) obj;
                dbVar2.b0 = obj2;
                return dbVar2.x(mm7Var);
            case 3:
                db dbVar3 = new db(i2, i2, (rp1) obj3);
                dbVar3.a0 = (ll5) obj;
                dbVar3.b0 = obj2;
                return dbVar3.x(mm7Var);
            case 4:
                db dbVar4 = new db(i2, 4, (rp1) obj3);
                dbVar4.a0 = (ll5) obj;
                dbVar4.b0 = (vo3) obj2;
                return dbVar4.x(mm7Var);
            case 5:
                db dbVar5 = new db((cn3) this.b0, (rp1) obj3, 5);
                dbVar5.a0 = (ll5) obj;
                return dbVar5.x(mm7Var);
            case 6:
                db dbVar6 = new db((n93) this.b0, (rp1) obj3, 6);
                dbVar6.a0 = (ll5) obj;
                return dbVar6.x(mm7Var);
            case 7:
                db dbVar7 = new db((q93) this.b0, (rp1) obj3, 7);
                dbVar7.a0 = (ll5) obj;
                return dbVar7.x(mm7Var);
            default:
                db dbVar8 = new db(i2, 8, (rp1) obj3);
                dbVar8.a0 = (u13) obj;
                dbVar8.b0 = (Throwable) obj2;
                return dbVar8.x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        be5 wa2Var;
        db dbVar;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 != 0) {
                    if (i2 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                eb ebVar = (eb) ((fw3) this.a0).V;
                hf hfVar = (hf) this.b0;
                this.Z = 1;
                return hfVar.k(ebVar, this) == hr1Var ? hr1Var : mm7Var;
            case 1:
                u13 u13Var = (u13) this.a0;
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                ch5 ch5Var = new ch5(new Long(((y31) this.b0).a.a), Boolean.FALSE);
                this.a0 = null;
                this.Z = 1;
                return u13Var.b(ch5Var, this) == hr1Var ? hr1Var : mm7Var;
            case 2:
                u13 u13Var2 = (u13) this.a0;
                Object obj2 = this.b0;
                int i4 = this.Z;
                if (i4 != 0) {
                    if (i4 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                t13 t13VarN = ((Boolean) obj2).booleanValue() ? pz9.n(new tw0(9, new s25(2, null)), af2.a) : new tw0(7, null);
                this.a0 = null;
                this.b0 = null;
                this.Z = 1;
                return pz9.j(u13Var2, t13VarN, this) == hr1Var ? hr1Var : mm7Var;
            case 3:
                ll5 ll5Var = (ll5) this.a0;
                Object obj3 = this.b0;
                int i5 = this.Z;
                if (i5 != 0) {
                    if (i5 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                Object obj4 = ll5Var.U;
                if (((no3) obj4).c.s("Accept") == null) {
                    ((no3) obj4).c.h("Accept", "*/*");
                }
                gp1 gp1VarB = k4a.b((xn3) obj4);
                if (obj3 instanceof String) {
                    String str = (String) obj3;
                    if (gp1VarB == null) {
                        gp1VarB = fp1.a;
                    }
                    wa2Var = new m97(str, gp1VarB);
                } else if (obj3 instanceof byte[]) {
                    wa2Var = new va2(gp1VarB, obj3);
                } else if (obj3 instanceof ob0) {
                    wa2Var = new wa2(ll5Var, gp1VarB, obj3);
                } else if (obj3 instanceof be5) {
                    wa2Var = (be5) obj3;
                } else {
                    no3 no3Var = (no3) obj4;
                    no3Var.getClass();
                    obj3.getClass();
                    wa2Var = obj3 instanceof InputStream ? new wa2(no3Var, gp1VarB, obj3) : null;
                }
                if ((wa2Var != null ? wa2Var.b() : null) == null) {
                    return mm7Var;
                }
                no3 no3Var2 = (no3) obj4;
                ij3 ij3Var = no3Var2.c;
                ij3Var.getClass();
                ((Map) ij3Var.b).remove("Content-Type");
                eg4 eg4Var = ya2.a;
                if (dba.a(eg4Var)) {
                    eg4Var.f("Transformed with default transformers request body for " + no3Var2.a + " from " + m26.a(obj3.getClass()));
                }
                this.a0 = null;
                this.b0 = null;
                this.Z = 1;
                return ll5Var.d(this, wa2Var) == hr1Var ? hr1Var : mm7Var;
            case 4:
                ll5 ll5Var2 = (ll5) this.a0;
                vo3 vo3Var = (vo3) this.b0;
                int i6 = this.Z;
                if (i6 != 0) {
                    if (i6 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                pj7 pj7Var = vo3Var.a;
                Object obj5 = vo3Var.b;
                if (!(obj5 instanceof ob0) || !pj7Var.a.equals(m26.a(InputStream.class))) {
                    return mm7Var;
                }
                vo3 vo3Var2 = new vo3(pj7Var, new gb0((ob0) obj5, u6a.e(((en3) ll5Var2.U).g())));
                this.a0 = null;
                this.b0 = null;
                this.Z = 1;
                return ll5Var2.d(this, vo3Var2) == hr1Var ? hr1Var : mm7Var;
            case 5:
                ll5 ll5Var3 = (ll5) this.a0;
                int i7 = this.Z;
                try {
                    if (i7 == 0) {
                        fy9.e(obj);
                        this.a0 = ll5Var3;
                        this.Z = 1;
                        obj = ll5Var3.c(this);
                        if (obj == hr1Var) {
                            return hr1Var;
                        }
                    } else {
                        if (i7 != 1) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        fy9.e(obj);
                    }
                    return mm7Var;
                } catch (Throwable th) {
                    i86 i86Var = ((cn3) this.b0).c0;
                    ((en3) ll5Var3.U).d();
                    i86Var.getClass();
                    kq5.z(((vp1) i86Var.V).a(v58.d));
                    throw th;
                }
            case 6:
                ll5 ll5Var4 = (ll5) this.a0;
                int i8 = this.Z;
                if (i8 != 0) {
                    if (i8 == 1) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                n93 n93Var = (n93) this.b0;
                Object obj6 = ll5Var4.U;
                this.a0 = null;
                this.Z = 1;
                return n93Var.k(obj6, this) == hr1Var ? hr1Var : mm7Var;
            case 7:
                ll5 ll5Var5 = (ll5) this.a0;
                int i9 = this.Z;
                if (i9 == 0) {
                    fy9.e(obj);
                    q93 q93Var = (q93) this.b0;
                    rh7 rh7Var = new rh7();
                    Object obj7 = ll5Var5.U;
                    Object objB = ll5Var5.b();
                    pj7 pj7Var2 = (pj7) ((no3) ll5Var5.U).f.d(q46.a);
                    this.a0 = ll5Var5;
                    this.Z = 1;
                    dbVar = this;
                    obj = q93Var.o(rh7Var, obj7, objB, pj7Var2, dbVar);
                    if (obj != hr1Var) {
                    }
                    return hr1Var;
                }
                if (i9 != 1) {
                    if (i9 == 2) {
                        fy9.e(obj);
                        return mm7Var;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                dbVar = this;
                be5 be5Var = (be5) obj;
                if (be5Var == null) {
                    return mm7Var;
                }
                dbVar.a0 = null;
                dbVar.Z = 2;
                if (ll5Var5.d(dbVar, be5Var) != hr1Var) {
                    return mm7Var;
                }
                return hr1Var;
            default:
                int i10 = this.Z;
                fy9.e(obj);
                if (i10 != 0) {
                    return mm7Var;
                }
                u13 u13Var3 = (u13) this.a0;
                xg2 xg2Var = new xg2(new xa3((Throwable) this.b0));
                this.a0 = null;
                this.Z = 1;
                return u13Var3.b(xg2Var, this) == hr1Var ? hr1Var : mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ db(int i, int i2, rp1 rp1Var) {
        super(i, rp1Var);
        this.Y = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ db(Object obj, rp1 rp1Var, int i) {
        super(3, rp1Var);
        this.Y = i;
        this.b0 = obj;
    }
}
