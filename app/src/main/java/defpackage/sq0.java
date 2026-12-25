package defpackage;

import android.content.ComponentName;
import android.media.session.MediaSessionManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sq0 extends e67 implements n93 {
    public final /* synthetic */ int Y = 2;
    public int Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;
    public final /* synthetic */ Object d0;
    public final /* synthetic */ Object e0;
    public final /* synthetic */ Object f0;
    public /* synthetic */ Object g0;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;
    public final /* synthetic */ Object k0;
    public final /* synthetic */ Object l0;
    public final /* synthetic */ Object m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq0(oy4 oy4Var, oy4 oy4Var2, qx0 qx0Var, oy4 oy4Var3, oy4 oy4Var4, oy4 oy4Var5, ed0 ed0Var, oy4 oy4Var6, gr1 gr1Var, an0 an0Var, z83 z83Var, qz6 qz6Var, dt7 dt7Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = oy4Var;
        this.b0 = oy4Var2;
        this.c0 = qx0Var;
        this.g0 = oy4Var3;
        this.h0 = oy4Var4;
        this.i0 = oy4Var5;
        this.d0 = ed0Var;
        this.j0 = oy4Var6;
        this.k0 = gr1Var;
        this.e0 = an0Var;
        this.l0 = z83Var;
        this.f0 = qz6Var;
        this.m0 = dt7Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((sq0) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.e0;
        Object obj3 = this.m0;
        Object obj4 = this.l0;
        Object obj5 = this.k0;
        Object obj6 = this.d0;
        Object obj7 = this.c0;
        Object obj8 = this.j0;
        Object obj9 = this.i0;
        Object obj10 = this.h0;
        Object obj11 = this.f0;
        Object obj12 = this.b0;
        Object obj13 = this.a0;
        switch (i) {
            case 0:
                sq0 sq0Var = new sq0((oy4) obj13, (qz6) obj11, (dc2) obj8, (qz6) obj10, (qz6) obj9, (qx0) obj7, (ed0) obj6, (fi5) obj5, (fi5) obj4, (oy4) obj12, (an0) obj2, (fi5) obj3, rp1Var);
                sq0Var.g0 = obj;
                return sq0Var;
            case 1:
                return new sq0((oy4) obj13, (oy4) obj12, (qx0) obj7, (oy4) this.g0, (oy4) obj10, (oy4) obj9, (ed0) obj6, (oy4) obj8, (gr1) obj5, (an0) obj2, (z83) obj4, (qz6) obj11, (dt7) obj3, rp1Var);
            default:
                sq0 sq0Var2 = new sq0((he0) obj13, (s33) obj12, (pp4) obj11, (MediaSessionManager) obj10, (ComponentName) obj9, (j26) obj8, (xo4) obj7, (j26) obj6, (ez4) obj5, (j26) obj4, (cv5) obj3, (oo4) obj2, rp1Var);
                sq0Var2.g0 = obj;
                return sq0Var2;
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        boolean zA;
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.e0;
        Object obj3 = this.m0;
        Object obj4 = this.l0;
        Object obj5 = this.k0;
        Object obj6 = this.d0;
        Object obj7 = this.c0;
        Object obj8 = this.i0;
        Object obj9 = this.b0;
        hr1 hr1Var = hr1.U;
        Object obj10 = this.j0;
        Object obj11 = this.h0;
        Object obj12 = this.f0;
        Object obj13 = this.a0;
        switch (i) {
            case 0:
                gr1 gr1Var = (gr1) this.g0;
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    t13 t13VarI = pz9.i(a5a.o(new xd((oy4) obj13, (qz6) obj12, (dc2) obj10, (qz6) obj11, 5)));
                    rq0 rq0Var = new rq0((qz6) obj8, (oy4) obj13, (qx0) obj7, (ed0) obj6, (fi5) obj5, gr1Var, (qz6) obj12, (dc2) obj10, (qz6) obj11, (fi5) obj4, (oy4) obj9, (an0) obj2, (fi5) obj3);
                    this.g0 = null;
                    this.Z = 1;
                    if (t13VarI.a(rq0Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            case 1:
                oy4 oy4Var = (oy4) this.g0;
                oy4 oy4Var2 = (oy4) obj9;
                ed0 ed0Var = (ed0) obj6;
                qx0 qx0Var = (qx0) obj7;
                g06 g06Var = qx0Var.G0;
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    z83 z83Var = (z83) obj4;
                    er0 er0Var = (er0) ((oy4) obj13).getValue();
                    if (er0Var == null) {
                        zA = false;
                    } else {
                        ch5 ch5Var = (ch5) z83Var.n(er0Var);
                        zA = ed0Var.A(((Number) ch5Var.U).floatValue(), ((Number) ch5Var.V).floatValue());
                    }
                    if (zA) {
                        oy4Var2.setValue(Boolean.TRUE);
                    }
                    if (((Boolean) oy4Var2.getValue()).booleanValue()) {
                        if (((Boolean) g06Var.U.getValue()).booleanValue() && !((Boolean) oy4Var.getValue()).booleanValue()) {
                            oq0 oq0Var = new oq0(2, 1, null);
                            this.Z = 1;
                            if (pz9.l(g06Var, oq0Var, this) == hr1Var) {
                                return hr1Var;
                            }
                        }
                    }
                    return mm7Var;
                }
                if (i3 != 1) {
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                Object value = ((oy4) obj11).getValue();
                yz0 yz0Var = yz0.a;
                if (oz3.d(value, yz0Var) && oz3.d(((oy4) obj8).getValue(), yz0Var)) {
                    oy4Var2.setValue(Boolean.FALSE);
                    ed0Var.a((ie3) ((oy4) obj10).getValue());
                    ed0Var.g(yz0Var);
                    qx0Var.v(true);
                    oy4Var.setValue(Boolean.TRUE);
                    ro0.g((gr1) obj5, new xl(yz0Var, ed0Var, (an0) obj2, 0.0f), new rp0((qz6) obj12, (dt7) obj3, 4), new hq0(oy4Var, qx0Var, 2));
                }
                return mm7Var;
            default:
                gr1 gr1Var2 = (gr1) this.g0;
                int i4 = this.Z;
                if (i4 == 0) {
                    fy9.e(obj);
                    pp4 pp4Var = (pp4) obj12;
                    vo4 vo4Var = new vo4(pz9.h(new x72((he0) obj13, (s33) obj9, new lu0(3, 2, null), 2), 800L), gr1Var2, pp4Var, (MediaSessionManager) obj11, (ComponentName) obj8, 0);
                    ro4 ro4Var = new ro4((j26) obj10, (xo4) obj7, pp4Var, (j26) obj6, (ez4) obj5, (j26) obj4, (cv5) obj3, (oo4) obj2);
                    this.g0 = null;
                    this.Z = 1;
                    if (vo4Var.a(ro4Var, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i4 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq0(he0 he0Var, s33 s33Var, pp4 pp4Var, MediaSessionManager mediaSessionManager, ComponentName componentName, j26 j26Var, xo4 xo4Var, j26 j26Var2, ez4 ez4Var, j26 j26Var3, cv5 cv5Var, oo4 oo4Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = he0Var;
        this.b0 = s33Var;
        this.f0 = pp4Var;
        this.h0 = mediaSessionManager;
        this.i0 = componentName;
        this.j0 = j26Var;
        this.c0 = xo4Var;
        this.d0 = j26Var2;
        this.k0 = ez4Var;
        this.l0 = j26Var3;
        this.m0 = cv5Var;
        this.e0 = oo4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq0(oy4 oy4Var, qz6 qz6Var, dc2 dc2Var, qz6 qz6Var2, qz6 qz6Var3, qx0 qx0Var, ed0 ed0Var, fi5 fi5Var, fi5 fi5Var2, oy4 oy4Var2, an0 an0Var, fi5 fi5Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.a0 = oy4Var;
        this.f0 = qz6Var;
        this.j0 = dc2Var;
        this.h0 = qz6Var2;
        this.i0 = qz6Var3;
        this.c0 = qx0Var;
        this.d0 = ed0Var;
        this.k0 = fi5Var;
        this.l0 = fi5Var2;
        this.b0 = oy4Var2;
        this.e0 = an0Var;
        this.m0 = fi5Var3;
    }
}
