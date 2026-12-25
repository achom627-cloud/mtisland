package defpackage;

import com.pryshedko.mtisland.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ik4 implements p93 {
    public final /* synthetic */ dt7 U;
    public final /* synthetic */ oy4 V;
    public final /* synthetic */ al4 W;
    public final /* synthetic */ oy4 X;
    public final /* synthetic */ oy4 Y;
    public final /* synthetic */ nk4 Z;
    public final /* synthetic */ List a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ q05 c0;
    public final /* synthetic */ List d0;
    public final /* synthetic */ List e0;
    public final /* synthetic */ qz6 f0;

    public ik4(dt7 dt7Var, oy4 oy4Var, al4 al4Var, oy4 oy4Var2, oy4 oy4Var3, nk4 nk4Var, List list, boolean z, q05 q05Var, List list2, List list3, qz6 qz6Var) {
        this.U = dt7Var;
        this.V = oy4Var;
        this.W = al4Var;
        this.X = oy4Var2;
        this.Y = oy4Var3;
        this.Z = nk4Var;
        this.a0 = list;
        this.b0 = z;
        this.c0 = q05Var;
        this.d0 = list2;
        this.e0 = list3;
        this.f0 = qz6Var;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        al4 al4Var;
        p36 p36Var = (p36) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ra3 ra3Var = (ra3) obj3;
        int iIntValue = ((Number) obj4).intValue();
        p36Var.getClass();
        if ((iIntValue & 6) == 0) {
            i = (ra3Var.f(p36Var) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= ra3Var.g(zBooleanValue) ? 32 : 16;
        }
        if (ra3Var.R(i & 1, (i & 147) != 146)) {
            qz6 qz6VarB = wj.b(zBooleanValue ? 1.0f : 0.0f, zBooleanValue ? bl2.b : bl2.c, "sectionLift", ra3Var, 3072, 20);
            boolean zF = ra3Var.f(qz6VarB);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zF || objO == lo8Var) {
                objO = new kr(qz6VarB, 1);
                ra3Var.k0(objO);
            }
            lu4 lu4VarB = j89.b(iu4.b, (z83) objO);
            dt7 dt7Var = this.U;
            boolean zH = ra3Var.h(dt7Var);
            Object objO2 = ra3Var.O();
            oy4 oy4Var = this.X;
            if (zH || objO2 == lo8Var) {
                objO2 = new i5(22, dt7Var, oy4Var);
                ra3Var.k0(objO2);
            }
            z83 z83Var = (z83) objO2;
            boolean zH2 = ra3Var.h(dt7Var);
            oy4 oy4Var2 = this.V;
            boolean zF2 = zH2 | ra3Var.f(oy4Var2);
            al4 al4Var2 = this.W;
            boolean zH3 = zF2 | ra3Var.h(al4Var2);
            Object objO3 = ra3Var.O();
            if (zH3 || objO3 == lo8Var) {
                objO3 = new hk4(this.U, oy4Var, this.Y, al4Var2, oy4Var2);
                al4Var = al4Var2;
                ra3Var.k0(objO3);
            } else {
                al4Var = al4Var2;
            }
            x83 x83Var = (x83) objO3;
            lu4VarB.getClass();
            z83Var.getClass();
            x83Var.getClass();
            lu4 lu4VarA = x29.a(lu4VarB, new o36(p36Var, z83Var, x83Var));
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarA);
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
            boolean zF3 = ra3Var.f(qz6VarB);
            Object objO4 = ra3Var.O();
            if (zF3 || objO4 == lo8Var) {
                objO4 = new g5(2, qz6VarB);
                ra3Var.k0(objO4);
            }
            x83 x83Var2 = (x83) objO4;
            s86 s86Var = lk4.a;
            int iOrdinal = this.Z.ordinal();
            boolean z = this.b0;
            q05 q05Var = this.c0;
            if (iOrdinal == 0) {
                ra3Var.a0(-1127403695);
                dx2 dx2Var = dx2.CYAN;
                long jC = dx2Var.c(z);
                long jA = dx2Var.a(z);
                boolean zH4 = ra3Var.h(q05Var);
                Object objO5 = ra3Var.O();
                if (zH4 || objO5 == lo8Var) {
                    objO5 = new ak4(q05Var, 0);
                    ra3Var.k0(objO5);
                }
                x83 x83Var3 = (x83) objO5;
                boolean zH5 = ra3Var.h(al4Var);
                Object objO6 = ra3Var.O();
                if (zH5 || objO6 == lo8Var) {
                    objO6 = new bk4(al4Var, 0);
                    ra3Var.k0(objO6);
                }
                lk4.a(R.string.main_screen_mini_capsule_events, this.a0, jC, jA, x83Var3, (x83) objO6, x83Var2, ra3Var, 0);
                ra3Var.p(false);
            } else if (iOrdinal == 1) {
                ra3Var.a0(-1127388777);
                dx2 dx2Var2 = dx2.BURGUNDY;
                long jC2 = dx2Var2.c(z);
                long jA2 = dx2Var2.a(z);
                boolean zH6 = ra3Var.h(q05Var);
                Object objO7 = ra3Var.O();
                if (zH6 || objO7 == lo8Var) {
                    objO7 = new ak4(q05Var, 1);
                    ra3Var.k0(objO7);
                }
                x83 x83Var4 = (x83) objO7;
                boolean zH7 = ra3Var.h(al4Var);
                Object objO8 = ra3Var.O();
                if (zH7 || objO8 == lo8Var) {
                    objO8 = new bk4(al4Var, 1);
                    ra3Var.k0(objO8);
                }
                lk4.a(R.string.main_screen_dynamic_card_title, this.d0, jC2, jA2, x83Var4, (x83) objO8, x83Var2, ra3Var, 0);
                ra3Var.p(false);
            } else if (iOrdinal == 2) {
                ra3Var.a0(-1127373860);
                dx2 dx2Var3 = dx2.ORANGE;
                long jC3 = dx2Var3.c(z);
                long jA3 = dx2Var3.a(z);
                boolean zH8 = ra3Var.h(q05Var);
                Object objO9 = ra3Var.O();
                if (zH8 || objO9 == lo8Var) {
                    objO9 = new ak4(q05Var, 2);
                    ra3Var.k0(objO9);
                }
                x83 x83Var5 = (x83) objO9;
                boolean zH9 = ra3Var.h(al4Var);
                Object objO10 = ra3Var.O();
                if (zH9 || objO10 == lo8Var) {
                    objO10 = new bk4(al4Var, 2);
                    ra3Var.k0(objO10);
                }
                lk4.a(R.string.main_screen_gestures, this.e0, jC3, jA3, x83Var5, (x83) objO10, x83Var2, ra3Var, 0);
                ra3Var.p(false);
            } else if (iOrdinal == 3) {
                ra3Var.a0(-1127359631);
                boolean zBooleanValue2 = ((Boolean) this.f0.getValue()).booleanValue();
                dx2 dx2Var4 = dx2.MINT;
                long jC4 = dx2Var4.c(z);
                long jA4 = dx2Var4.a(z);
                boolean zH10 = ra3Var.h(q05Var);
                Object objO11 = ra3Var.O();
                if (zH10 || objO11 == lo8Var) {
                    objO11 = new ak4(q05Var, 3);
                    ra3Var.k0(objO11);
                }
                x83 x83Var6 = (x83) objO11;
                boolean zH11 = ra3Var.h(al4Var);
                Object objO12 = ra3Var.O();
                if (zH11 || objO12 == lo8Var) {
                    objO12 = new bk4(al4Var, 3);
                    ra3Var.k0(objO12);
                }
                lk4.d(zBooleanValue2, jC4, jA4, x83Var6, (x83) objO12, x83Var2, ra3Var, 0);
                ra3Var = ra3Var;
                ra3Var.p(false);
            } else {
                if (iOrdinal != 4) {
                    throw j33.c(-1127403524, ra3Var, false);
                }
                ra3Var.a0(-1127341569);
                dx2 dx2Var5 = dx2.CORAL;
                long jC5 = dx2Var5.c(z);
                long jA5 = dx2Var5.a(z);
                boolean zH12 = ra3Var.h(q05Var);
                Object objO13 = ra3Var.O();
                if (zH12 || objO13 == lo8Var) {
                    objO13 = new ak4(q05Var, 4);
                    ra3Var.k0(objO13);
                }
                x83 x83Var7 = (x83) objO13;
                boolean zH13 = ra3Var.h(al4Var);
                Object objO14 = ra3Var.O();
                if (zH13 || objO14 == lo8Var) {
                    objO14 = new bk4(al4Var, 4);
                    ra3Var.k0(objO14);
                }
                b59.a(jC5, jA5, x83Var7, (x83) objO14, x83Var2, ra3Var, 0);
                ra3Var.p(false);
            }
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        return mm7.a;
    }
}
