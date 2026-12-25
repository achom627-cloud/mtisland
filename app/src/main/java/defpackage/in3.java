package defpackage;

import java.util.ArrayList;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class in3 extends e67 implements o93 {
    public final /* synthetic */ int Y = 0;
    public int Z;
    public Object a0;
    public /* synthetic */ Object b0;
    public /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;
    public final /* synthetic */ Object e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in3(Long l, Long l2, Long l3, rp1 rp1Var) {
        super(3, rp1Var);
        this.c0 = l;
        this.d0 = l2;
        this.e0 = l3;
    }

    @Override // defpackage.o93
    public final Object h(Object obj, Object obj2, Object obj3) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj4 = this.e0;
        Object obj5 = this.d0;
        switch (i) {
            case 0:
                in3 in3Var = new in3((cn3) obj5, (ea5) obj4, (rp1) obj3);
                in3Var.b0 = (ll5) obj;
                in3Var.c0 = obj2;
                return in3Var.x(mm7Var);
            default:
                in3 in3Var2 = new in3((Long) this.c0, (Long) obj5, (Long) obj4, (rp1) obj3);
                in3Var2.a0 = (hl6) obj;
                in3Var2.b0 = (no3) obj2;
                return in3Var2.x(mm7Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0242  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea  */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        sj7 sj7VarC;
        uw uwVar;
        Object objX;
        sj7 sj7VarC2;
        en3 en3Var;
        pu puVar;
        Object obj2;
        Object obj3;
        int i = this.Y;
        boolean z = false;
        hr1 hr1Var = hr1.U;
        Object obj4 = this.d0;
        Object obj5 = this.e0;
        switch (i) {
            case 0:
                ea5 ea5Var = (ea5) obj5;
                cn3 cn3Var = (cn3) obj4;
                i86 i86Var = cn3Var.c0;
                ll5 ll5Var = (ll5) this.b0;
                Object obj6 = this.c0;
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    no3 no3Var = new no3();
                    no3 no3Var2 = (no3) ll5Var.U;
                    no3Var2.getClass();
                    no3Var.e = no3Var2.e;
                    no3Var.c(no3Var2);
                    if (obj6 != null) {
                        if (obj6 instanceof be5) {
                            no3Var.d = obj6;
                            no3Var.b(null);
                        } else {
                            no3Var.d = obj6;
                            pb1 pb1VarA = m26.a(Object.class);
                            try {
                                sj7VarC = m26.c(Object.class);
                            } catch (Throwable unused) {
                                sj7VarC = null;
                            }
                            no3Var.b(new pj7(pb1VarA, false, sj7VarC));
                        }
                        break;
                    } else {
                        no3Var.d = n85.a;
                        pb1 pb1VarA2 = m26.a(Object.class);
                        try {
                            sj7VarC2 = m26.c(Object.class);
                        } catch (Throwable unused2) {
                            sj7VarC2 = null;
                        }
                        no3Var.b(new pj7(pb1VarA2, false, sj7VarC2));
                        break;
                    }
                    i86Var.t(v58.b);
                    no7 no7VarB = no3Var.a.b();
                    yn3 yn3Var = no3Var.b;
                    lj3 lj3VarH = no3Var.c.H();
                    Object obj7 = no3Var.d;
                    be5 be5Var = obj7 instanceof be5 ? (be5) obj7 : null;
                    if (be5Var != null) {
                        y37 y37Var = no3Var.e;
                        wl1 wl1Var = no3Var.f;
                        uwVar = new uw(no7VarB, yn3Var, lj3VarH, be5Var, y37Var, wl1Var);
                        wl1Var.e(on3.b, cn3Var.d0);
                        Set setNames = lj3VarH.names();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj8 : setNames) {
                            if (sn3.a.contains((String) obj8)) {
                                arrayList.add(obj8);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            String string = arrayList.toString();
                            string.getClass();
                            throw new kr3("Header(s) " + string + " are controlled by the engine and cannot be set explicitly");
                        }
                        for (mn3 mn3Var : (Set) uwVar.h) {
                            if (!ea5Var.Z.contains(mn3Var)) {
                                e83.v(mn3Var, "Engine doesn't support ");
                            }
                        }
                        this.b0 = ll5Var;
                        this.c0 = null;
                        this.a0 = uwVar;
                        this.Z = 1;
                        objX = jn3.x(ea5Var, uwVar, this);
                        if (objX == hr1Var) {
                            return hr1Var;
                        }
                        wo3 wo3Var = (wo3) objX;
                        uwVar.getClass();
                        wo3Var.getClass();
                        en3Var = new en3(cn3Var);
                        en3Var.V = new j92(en3Var, uwVar);
                        en3Var.W = new k92(en3Var, wo3Var);
                        wl1 attributes = en3Var.getAttributes();
                        puVar = en3.Y;
                        attributes.getClass();
                        puVar.getClass();
                        attributes.c().remove(puVar);
                        obj2 = wo3Var.e;
                        if (!(obj2 instanceof ob0)) {
                            en3Var.getAttributes().e(puVar, obj2);
                        }
                        k92 k92VarD = en3Var.d();
                        i86Var.t(v58.c);
                        u6a.e(k92VarD.g()).b0(new ip1(23, cn3Var, k92VarD));
                        this.b0 = null;
                        this.c0 = null;
                        this.a0 = null;
                        this.Z = 2;
                        if (ll5Var.d(this, en3Var) == hr1Var) {
                            return hr1Var;
                        }
                    } else {
                        b66.c(no3Var.d, "No request transformation found: ");
                    }
                    return null;
                }
                if (i2 == 1) {
                    uw uwVar2 = (uw) this.a0;
                    fy9.e(obj);
                    uwVar = uwVar2;
                    objX = obj;
                    wo3 wo3Var2 = (wo3) objX;
                    uwVar.getClass();
                    wo3Var2.getClass();
                    en3Var = new en3(cn3Var);
                    en3Var.V = new j92(en3Var, uwVar);
                    en3Var.W = new k92(en3Var, wo3Var2);
                    wl1 attributes2 = en3Var.getAttributes();
                    puVar = en3.Y;
                    attributes2.getClass();
                    puVar.getClass();
                    attributes2.c().remove(puVar);
                    obj2 = wo3Var2.e;
                    if (!(obj2 instanceof ob0)) {
                        en3Var.getAttributes().e(puVar, obj2);
                    }
                    k92 k92VarD2 = en3Var.d();
                    i86Var.t(v58.c);
                    u6a.e(k92VarD2.g()).b0(new ip1(23, cn3Var, k92VarD2));
                    this.b0 = null;
                    this.c0 = null;
                    this.a0 = null;
                    this.Z = 2;
                    if (ll5Var.d(this, en3Var) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 2) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7.a;
            default:
                Long l = (Long) obj5;
                Long l2 = (Long) obj4;
                Long l3 = (Long) this.c0;
                hl6 hl6Var = (hl6) this.a0;
                no3 no3Var3 = (no3) this.b0;
                int i3 = this.Z;
                if (i3 != 0) {
                    if (i3 == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                eg4 eg4Var = mp3.a;
                al7 al7Var = no3Var3.a;
                wl1 wl1Var2 = no3Var3.f;
                cl7 cl7VarD = al7Var.d();
                cl7VarD.getClass();
                String str = cl7VarD.U;
                if (!str.equals("ws") && !str.equals("wss")) {
                    z = true;
                }
                pu puVar2 = nn3.a;
                Map map = (Map) wl1Var2.d(puVar2);
                rp1 rp1Var = null;
                jp3 jp3Var = jp3.a;
                kp3 kp3Var = (kp3) (map != null ? map.get(jp3Var) : null);
                if (kp3Var == null && ((z && l3 != null) || l2 != null || l != null)) {
                    kp3Var = new kp3();
                    ((Map) wl1Var2.a(puVar2, new tj2(20))).put(jp3Var, kp3Var);
                }
                if (kp3Var == null) {
                    obj3 = null;
                } else {
                    Long l4 = kp3Var.b;
                    if (l4 != null) {
                        l2 = l4;
                    }
                    kp3.a(l2);
                    kp3Var.b = l2;
                    Long l5 = kp3Var.c;
                    if (l5 != null) {
                        l = l5;
                    }
                    kp3.a(l);
                    kp3Var.c = l;
                    if (z) {
                        Long l6 = kp3Var.a;
                        Long l7 = l6 == null ? l3 : l6;
                        kp3.a(l7);
                        kp3Var.a = l7;
                        if (l7 == null || l7.longValue() == Long.MAX_VALUE) {
                            obj3 = null;
                        } else {
                            obj3 = null;
                            no3Var3.e.b0(new ip1(26, t7a.e(hl6Var, new cr1("request-timeout"), null, new cz1(l7, no3Var3, no3Var3.e, rp1Var, 16), 2)));
                        }
                    } else {
                        obj3 = null;
                    }
                }
                this.a0 = obj3;
                this.b0 = obj3;
                this.Z = 1;
                Object objA = hl6Var.U.a(no3Var3, this);
                return objA == hr1Var ? hr1Var : objA;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in3(cn3 cn3Var, ea5 ea5Var, rp1 rp1Var) {
        super(3, rp1Var);
        this.d0 = cn3Var;
        this.e0 = ea5Var;
    }
}
