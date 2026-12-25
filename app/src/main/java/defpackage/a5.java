package defpackage;

import android.app.Activity;
import com.pryshedko.mtisland.R;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a5 implements n93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    public /* synthetic */ a5(lu4 lu4Var, ye yeVar, ye yeVar2, String str, String str2, zf zfVar, sq1 sq1Var, x83 x83Var, int i) {
        this.V = lu4Var;
        this.W = yeVar;
        this.X = yeVar2;
        this.Y = str;
        this.Z = str2;
        this.a0 = zfVar;
        this.b0 = sq1Var;
        this.c0 = x83Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.c0;
        Object obj4 = this.b0;
        Object obj5 = this.a0;
        Object obj6 = this.Z;
        Object obj7 = this.Y;
        Object obj8 = this.X;
        Object obj9 = this.W;
        Object obj10 = this.V;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                zz9.b((lu4) obj10, (ye) obj9, (ye) obj8, (String) obj7, (String) obj6, (zf) obj5, (sq1) obj4, (x83) obj3, (ra3) obj, hv9.j(1));
                break;
            default:
                final q05 q05Var = (q05) obj10;
                qz6 qz6Var = (qz6) obj9;
                final qz6 qz6Var2 = (qz6) obj8;
                final qz6 qz6Var3 = (qz6) obj7;
                final qz6 qz6Var4 = (qz6) obj6;
                final dt7 dt7Var = (dt7) obj5;
                final b47 b47Var = (b47) obj4;
                final Activity activity = (Activity) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, iu4.b);
                    qk1.h.getClass();
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(u64.M0);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(m7a.a0, ra3Var, hh1VarA);
                    t58.e(m7a.Z, ra3Var, qk5VarL);
                    t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                    t58.d(ra3Var);
                    t58.e(m7a.Y, ra3Var, lu4VarD);
                    boolean zH = ra3Var.h(q05Var);
                    Object objO = ra3Var.O();
                    if (zH || objO == wk1.a) {
                        objO = new ak4(q05Var, 22);
                        ra3Var.k0(objO);
                    }
                    yg7.c(R.drawable.ic_leave_tip, R.string.support_screen_title, (x83) objO, ra3Var, 6);
                    ln4.b(qz6Var.getValue(), null, null, null, "support_thanks", null, i29.c(-1931667945, new p93() { // from class: a47
                        @Override // defpackage.p93
                        public final Object s(Object obj11, Object obj12, Object obj13, Object obj14) {
                            qz6 qz6Var5;
                            qz6 qz6Var6;
                            b47 b47Var2;
                            boolean zBooleanValue = ((Boolean) obj12).booleanValue();
                            ra3 ra3Var2 = (ra3) obj13;
                            int iIntValue2 = ((Integer) obj14).intValue();
                            ((lk) obj11).getClass();
                            if ((iIntValue2 & 48) == 0) {
                                iIntValue2 |= ra3Var2.g(zBooleanValue) ? 32 : 16;
                            }
                            if (ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                lo8 lo8Var = wk1.a;
                                if (zBooleanValue) {
                                    ra3Var2.a0(1947095739);
                                    q05 q05Var2 = q05Var;
                                    boolean zH2 = ra3Var2.h(q05Var2);
                                    Object objO2 = ra3Var2.O();
                                    if (zH2 || objO2 == lo8Var) {
                                        objO2 = new ak4(q05Var2, 23);
                                        ra3Var2.k0(objO2);
                                    }
                                    f7a.f((x83) objO2, ra3Var2, 0);
                                    ra3Var2.p(false);
                                } else {
                                    ra3Var2.a0(1947277740);
                                    hh1 hh1VarA2 = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                                    int iHashCode2 = Long.hashCode(ra3Var2.T);
                                    qk5 qk5VarL2 = ra3Var2.l();
                                    lu4 lu4VarD2 = x29.d(ra3Var2, iu4.b);
                                    qk1.h.getClass();
                                    ra3Var2.e0();
                                    if (ra3Var2.S) {
                                        ra3Var2.k(u64.M0);
                                    } else {
                                        ra3Var2.n0();
                                    }
                                    t58.e(m7a.a0, ra3Var2, hh1VarA2);
                                    t58.e(m7a.Z, ra3Var2, qk5VarL2);
                                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode2));
                                    t58.d(ra3Var2);
                                    k74 k74VarE = j33.e(ra3Var2, lu4VarD2, m7a.Y, 1.0f, false);
                                    z20 z20Var = ro3.i0;
                                    qz6 qz6Var7 = qz6Var2;
                                    boolean zF = ra3Var2.f(qz6Var7);
                                    qz6 qz6Var8 = qz6Var3;
                                    boolean zF2 = zF | ra3Var2.f(qz6Var8);
                                    qz6 qz6Var9 = qz6Var4;
                                    boolean zF3 = zF2 | ra3Var2.f(qz6Var9);
                                    dt7 dt7Var2 = dt7Var;
                                    boolean zH3 = zF3 | ra3Var2.h(dt7Var2);
                                    b47 b47Var3 = b47Var;
                                    boolean zH4 = zH3 | ra3Var2.h(b47Var3);
                                    Object objO3 = ra3Var2.O();
                                    if (zH4 || objO3 == lo8Var) {
                                        qz6Var5 = qz6Var7;
                                        qz6Var6 = qz6Var9;
                                        objO3 = new i4(qz6Var5, qz6Var8, qz6Var6, dt7Var2, b47Var3, 10);
                                        b47Var2 = b47Var3;
                                        ra3Var2.k0(objO3);
                                    } else {
                                        qz6Var5 = qz6Var7;
                                        qz6Var6 = qz6Var9;
                                        b47Var2 = b47Var3;
                                    }
                                    s8a.a(k74VarE, null, null, null, z20Var, null, false, null, (z83) objO3, ra3Var2, 196608, 478);
                                    if (((Collection) qz6Var5.getValue()).isEmpty()) {
                                        ra3Var2.a0(1105401317);
                                        ra3Var2.p(false);
                                    } else {
                                        ra3Var2.a0(1105133198);
                                        boolean z = qz6Var6.getValue() != null;
                                        Activity activity2 = activity;
                                        boolean zH5 = ra3Var2.h(activity2) | ra3Var2.h(b47Var2);
                                        Object objO4 = ra3Var2.O();
                                        if (zH5 || objO4 == lo8Var) {
                                            objO4 = new ga5(20, activity2, b47Var2);
                                            ra3Var2.k0(objO4);
                                        }
                                        f7a.d(R.string.support_screen_button, z, (x83) objO4, ra3Var2, 0);
                                        ra3Var2.p(false);
                                    }
                                    ra3Var2.p(true);
                                    ra3Var2.p(false);
                                }
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 1597440, 46);
                    ra3Var.p(true);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ a5(q05 q05Var, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, oy4 oy4Var4, dt7 dt7Var, b47 b47Var, Activity activity) {
        this.V = q05Var;
        this.W = oy4Var;
        this.X = oy4Var2;
        this.Y = oy4Var3;
        this.Z = oy4Var4;
        this.a0 = dt7Var;
        this.b0 = b47Var;
        this.c0 = activity;
    }
}
