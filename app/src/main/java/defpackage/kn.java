package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.AppActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kn implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    public /* synthetic */ kn(lu4 lu4Var, ye yeVar, String str, String str2, sq1 sq1Var, boolean z, z83 z83Var, int i) {
        this.U = 3;
        this.W = lu4Var;
        this.X = yeVar;
        this.Y = str;
        this.Z = str2;
        this.a0 = sq1Var;
        this.V = z;
        this.b0 = z83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        Object xdVar;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.b0;
        Object obj4 = this.a0;
        Object obj5 = this.Z;
        Object obj6 = this.Y;
        Object obj7 = this.X;
        Object obj8 = this.W;
        int i2 = 1;
        switch (i) {
            case 0:
                oy4 oy4Var = (oy4) obj8;
                oy4 oy4Var2 = (oy4) obj7;
                qz6 qz6Var = (qz6) obj6;
                qz6 qz6Var2 = (qz6) obj5;
                final AppActivity appActivity = (AppActivity) obj4;
                Context context = (Context) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i3 = AppActivity.z0;
                int i4 = 2;
                final byte b = 0;
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    boolean zBooleanValue = ((Boolean) oy4Var.getValue()).booleanValue();
                    lo8 lo8Var = wk1.a;
                    if (zBooleanValue) {
                        ra3Var.a0(-1300415821);
                        Object objO = ra3Var.O();
                        if (objO == lo8Var) {
                            objO = new rh(oy4Var, i2);
                            ra3Var.k0(objO);
                        }
                        zy9.a((x83) objO, ra3Var, 6);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(-1658079075);
                        ra3Var.p(false);
                    }
                    if (((Boolean) oy4Var2.getValue()).booleanValue()) {
                        ra3Var.a0(-1300410079);
                        Object objO2 = ra3Var.O();
                        if (objO2 == lo8Var) {
                            objO2 = new rh(oy4Var2, i4);
                            ra3Var.k0(objO2);
                        }
                        dz9.a((x83) objO2, ra3Var, 6);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(-1657887619);
                        ra3Var.p(false);
                    }
                    int i5 = 8;
                    if (qz6Var.getValue() == oy3.V && ((Boolean) qz6Var2.getValue()).booleanValue()) {
                        ra3Var.a0(-1300402479);
                        boolean zH = ra3Var.h(appActivity) | ra3Var.h(context);
                        Object objO3 = ra3Var.O();
                        if (zH || objO3 == lo8Var) {
                            objO3 = new p3(i5, appActivity, context);
                            ra3Var.k0(objO3);
                        }
                        x83 x83Var = (x83) objO3;
                        boolean zH2 = ra3Var.h(appActivity);
                        Object objO4 = ra3Var.O();
                        if (zH2 || objO4 == lo8Var) {
                            objO4 = new x83() { // from class: ln
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i6 = b;
                                    mm7 mm7Var2 = mm7.a;
                                    AppActivity appActivity2 = appActivity;
                                    switch (i6) {
                                        case 0:
                                            int i7 = AppActivity.z0;
                                            xj4 xj4VarX = appActivity2.x();
                                            xq7.I(xj4VarX, new uj4(xj4VarX, null, 1));
                                            tz6 tz6Var = appActivity2.x().g;
                                            Boolean bool = Boolean.FALSE;
                                            tz6Var.getClass();
                                            tz6Var.l(null, bool);
                                            break;
                                        default:
                                            int i8 = AppActivity.z0;
                                            xj4 xj4VarX2 = appActivity2.x();
                                            xq7.I(xj4VarX2, new uj4(xj4VarX2, null, 2));
                                            break;
                                    }
                                    return mm7Var2;
                                }
                            };
                            ra3Var.k0(objO4);
                        }
                        u9a.a(x83Var, (x83) objO4, ra3Var, 0);
                        ra3Var.p(false);
                    } else {
                        ra3Var.a0(-1657359875);
                        ra3Var.p(false);
                    }
                    lu4 lu4VarF = iw9.f(r48.d(nt6.c, ((hn4) ra3Var.j(jn4.a)).a.F, ej9.a), iw9.c);
                    sn4 sn4VarD = o70.d(ro3.V, false);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarF);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, sn4VarD);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    yl xy6Var = new xy6(7, null);
                    int i6 = 4;
                    if ((4 & 2) != 0) {
                        xy6Var = mt4.a;
                    }
                    Object objO5 = ra3Var.O();
                    if (objO5 == lo8Var) {
                        objO5 = new ib4(13);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var = (z83) objO5;
                    boolean z = (4 & 8) == 0;
                    dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
                    du4 du4Var = du4.V;
                    ra3Var.Y(-1222944377, du4Var);
                    Object[] objArr = {du4Var, xy6Var, Boolean.valueOf(z), z83Var, dc2Var};
                    xj1 xj1Var = new xj1(28, b);
                    wg wgVar = new wg(2, dc2Var, z83Var, xy6Var, z);
                    boolean z2 = z;
                    e26 e26Var = new e26(i6, xj1Var, wgVar);
                    boolean zF = ra3Var.f(dc2Var) | ra3Var.f(z83Var) | ra3Var.h(xy6Var) | ((((3126 & 7168) ^ 3072) > 2048 && ra3Var.g(z2)) || (3126 & 3072) == 2048);
                    Object objO6 = ra3Var.O();
                    if (zF || objO6 == lo8Var) {
                        qt4 qt4Var = new qt4(du4Var, dc2Var, z83Var, xy6Var, z2);
                        ra3Var.k0(qt4Var);
                        objO6 = qt4Var;
                    }
                    cu4 cu4Var = (cu4) iw9.d(objArr, e26Var, (x83) objO6, ra3Var, 0);
                    ra3Var.p(false);
                    cu4Var.getClass();
                    boolean zF2 = ra3Var.f(cu4Var);
                    Object objO7 = ra3Var.O();
                    if (zF2 || objO7 == lo8Var) {
                        objO7 = new d70(cu4Var);
                        ra3Var.k0(objO7);
                    }
                    d70 d70Var = (d70) objO7;
                    boolean z3 = false;
                    q05 q05VarD = i29.d(new s15[]{d70Var}, ra3Var);
                    Object objO8 = ra3Var.O();
                    if (objO8 == lo8Var) {
                        objO8 = a5a.k(Boolean.TRUE);
                        ra3Var.k0(objO8);
                    }
                    oy4 oy4Var3 = (oy4) objO8;
                    boolean zH3 = ra3Var.h(q05VarD) | ra3Var.h(appActivity);
                    boolean z4 = this.V;
                    boolean zG = zH3 | ra3Var.g(z4);
                    Object objO9 = ra3Var.O();
                    if (zG || objO9 == lo8Var) {
                        on onVar = new on(q05VarD, z4, appActivity, oy4Var3, (rp1) null);
                        ra3Var.k0(onVar);
                        objO9 = onVar;
                    }
                    f79.c((n93) objO9, ra3Var, mm7Var);
                    oy4 oy4VarC = a5a.c(g55.b, ra3Var);
                    Object value = oy4VarC.getValue();
                    boolean zF3 = ra3Var.f(oy4VarC) | ra3Var.h(q05VarD);
                    Object objO10 = ra3Var.O();
                    if (zF3 || objO10 == lo8Var) {
                        objO10 = new q(oy4VarC, q05VarD, null, i5);
                        ra3Var.k0(objO10);
                    }
                    f79.c((n93) objO10, ra3Var, value);
                    boolean zH4 = ra3Var.h(appActivity) | ra3Var.h(q05VarD) | ra3Var.h(context);
                    Object objO11 = ra3Var.O();
                    if (zH4 || objO11 == lo8Var) {
                        xdVar = new xd(appActivity, q05VarD, context, oy4Var2, 1);
                        ra3Var.k0(xdVar);
                    } else {
                        xdVar = objO11;
                    }
                    xq7.c((x83) xdVar, ra3Var, z3);
                    boolean zH5 = ra3Var.h(appActivity);
                    Object objO12 = ra3Var.O();
                    if (zH5 || objO12 == lo8Var) {
                        final int i7 = 1;
                        objO12 = new x83() { // from class: ln
                            @Override // defpackage.x83
                            public final Object c() {
                                int i8 = i7;
                                mm7 mm7Var2 = mm7.a;
                                AppActivity appActivity2 = appActivity;
                                switch (i8) {
                                    case 0:
                                        int i9 = AppActivity.z0;
                                        xj4 xj4VarX = appActivity2.x();
                                        xq7.I(xj4VarX, new uj4(xj4VarX, null, 1));
                                        tz6 tz6Var = appActivity2.x().g;
                                        Boolean bool = Boolean.FALSE;
                                        tz6Var.getClass();
                                        tz6Var.l(null, bool);
                                        break;
                                    default:
                                        int i10 = AppActivity.z0;
                                        xj4 xj4VarX2 = appActivity2.x();
                                        xq7.I(xj4VarX2, new uj4(xj4VarX2, null, 2));
                                        break;
                                }
                                return mm7Var2;
                            }
                        };
                        ra3Var.k0(objO12);
                    }
                    xq7.b((x83) objO12, ra3Var, z3);
                    e39.a(af4.a.a(q05VarD), i29.c(2006318571, new gn(d70Var, q05VarD, z3), ra3Var), ra3Var, 48);
                    ra3Var.p(true);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                x7a.d((x83) obj8, (lu4) obj7, this.V, (mo6) obj6, (fa0) obj5, (wf5) obj4, (ij1) obj3, (ra3) obj, hv9.j(805306369));
                break;
            case 2:
                ((Integer) obj2).getClass();
                sj8.a((lu4) obj8, (sx7) obj7, this.V, (zf) obj6, (m04) obj5, (x83) obj4, (z83) obj3, (ra3) obj, hv9.j(65));
                break;
            default:
                ((Integer) obj2).getClass();
                m2a.b((lu4) obj8, (ye) obj7, (String) obj6, (String) obj5, (sq1) obj4, this.V, (z83) obj3, (ra3) obj, hv9.j(1));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ kn(oy4 oy4Var, oy4 oy4Var2, qz6 qz6Var, qz6 qz6Var2, AppActivity appActivity, Context context, boolean z) {
        this.U = 0;
        this.W = oy4Var;
        this.X = oy4Var2;
        this.Y = qz6Var;
        this.Z = qz6Var2;
        this.a0 = appActivity;
        this.b0 = context;
        this.V = z;
    }

    public /* synthetic */ kn(Object obj, Object obj2, boolean z, Object obj3, Object obj4, Object obj5, j93 j93Var, int i, int i2) {
        this.U = i2;
        this.W = obj;
        this.X = obj2;
        this.V = z;
        this.Y = obj3;
        this.Z = obj4;
        this.a0 = obj5;
        this.b0 = j93Var;
    }
}
