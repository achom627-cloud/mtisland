package defpackage;

import com.pryshedko.mtisland.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i8 implements n93 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ i8(rt0 rt0Var, boolean z, m85 m85Var, long j, long j2) {
        this.Y = rt0Var;
        this.V = z;
        this.Z = m85Var;
        this.W = j;
        this.X = j2;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lo8 lo8Var = wk1.a;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        switch (i) {
            case 0:
                k21 k21Var = (k21) obj4;
                gi5 gi5Var = (gi5) obj3;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    lu4 lu4VarK = ze9.k(nt6.c, 20.0f, 0.0f, 2);
                    ArrayList arrayListH = iv7.h(gi5Var.a());
                    x83 x83VarL = iv7.l(gi5Var.a(), 6, this.X, ra3Var);
                    Object objO = ra3Var.O();
                    if (objO == lo8Var) {
                        objO = new gg1(2);
                        ra3Var.k0(objO);
                    }
                    x83 x83Var = (x83) objO;
                    Object objO2 = ra3Var.O();
                    if (objO2 == lo8Var) {
                        objO2 = new gg1(2);
                        ra3Var.k0(objO2);
                    }
                    x83 x83Var2 = (x83) objO2;
                    g77 g77Var = k21.h1;
                    iv7.d(lu4VarK, this.V, k21Var, this.W, arrayListH, x83VarL, x83Var, x83Var2, ra3Var, 14156288);
                }
                break;
            default:
                rt0 rt0Var = (rt0) obj4;
                m85 m85Var = (m85) obj3;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
                    int iHashCode = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL = ra3Var2.l();
                    lu4 lu4VarD = x29.d(ra3Var2, iu4.b);
                    qk1.h.getClass();
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(u64.M0);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(m7a.a0, ra3Var2, hh1VarA);
                    t58.e(m7a.Z, ra3Var2, qk5VarL);
                    t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                    t58.d(ra3Var2);
                    t58.e(m7a.Y, ra3Var2, lu4VarD);
                    String strC = p6a.c(R.string.capsule_demo_notification_app, ra3Var2);
                    String strC2 = p6a.c(R.string.capsule_demo_person, ra3Var2);
                    String strC3 = p6a.c(R.string.capsule_demo_message, ra3Var2);
                    boolean zF = ra3Var2.f(rt0Var) | ra3Var2.f(strC) | ra3Var2.f(strC2) | ra3Var2.f(strC3);
                    Object objO3 = ra3Var2.O();
                    if (zF || objO3 == lo8Var) {
                        hr0 hr0Var = new hr0(rt0Var, new us6(strC, strC2, strC3, null, 1045883));
                        ra3Var2.k0(hr0Var);
                        objO3 = hr0Var;
                    }
                    hr0 hr0Var2 = (hr0) objO3;
                    int iA = ((Integer) m85Var.o.getValue()) == null ? m85Var.m.a() : 2;
                    boolean zH = ra3Var2.h(m85Var);
                    Object objO4 = ra3Var2.O();
                    if (zH || objO4 == lo8Var) {
                        objO4 = new s21(m85Var, 9);
                        ra3Var2.k0(objO4);
                    }
                    z83 z83Var = (z83) objO4;
                    er3 er3VarH = rt0Var.h(true);
                    er3 er3VarH2 = rt0Var.h(false);
                    gr3 gr3VarG = rt0Var.g(true);
                    gr3 gr3VarG2 = rt0Var.g(false);
                    boolean z = rt0Var.m;
                    pq3 pq3Var = pq3.U;
                    pq3 pq3Var2 = !z ? pq3Var : rt0Var.z;
                    if (z) {
                        pq3Var = rt0Var.A;
                    }
                    pq3 pq3Var3 = pq3Var;
                    boolean z2 = this.V;
                    oj9.a(z2, iA, z83Var, R.drawable.ic_android_medium, R.drawable.ic_contact_icon, this.W, this.X, er3VarH, er3VarH2, gr3VarG, gr3VarG2, pq3Var2, pq3Var3, i29.c(-1361266872, new a6(hr0Var2, z2, 3), ra3Var2), cs4.g(hr0Var2, z2, ra3Var2), hr0Var2, null, false, ra3Var2, 0, 265216, 196608);
                    ra3Var2.p(true);
                }
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ i8(boolean z, k21 k21Var, long j, gi5 gi5Var, long j2) {
        this.V = z;
        this.Y = k21Var;
        this.W = j;
        this.Z = gi5Var;
        this.X = j2;
    }
}
