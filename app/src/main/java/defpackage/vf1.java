package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vf1 {
    public static final xy6 a = u2a.e(0.5f, 1500.0f, null, 4);
    public static final ArrayList b;

    static {
        ArrayList arrayList = new ArrayList(7);
        for (int i = 0; i < 7; i++) {
            int i2 = ef1.k;
            arrayList.add(new ef1(hu4.C((i * 60.0f) % 360.0f, 1.0f, 1.0f)));
        }
        b = arrayList;
    }

    public static final void a(final float f, final z83 z83Var, final lu4 lu4Var, float f2, final x83 x83Var, ra3 ra3Var, final int i) {
        final float f3;
        int i2;
        z83Var.getClass();
        ra3Var.c0(-1444782937);
        int i3 = i | (ra3Var.c(f) ? 4 : 2) | (ra3Var.h(z83Var) ? 32 : 16) | (ra3Var.f(lu4Var) ? 256 : 128) | 3072 | (ra3Var.h(x83Var) ? 16384 : 8192);
        if (ra3Var.R(i3 & 1, (i3 & 9363) != 9362)) {
            oy4 oy4VarN = a5a.n(z83Var, ra3Var);
            oy4 oy4VarN2 = a5a.n(x83Var, ra3Var);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            qz6 qz6VarB = wj.b(((Boolean) oy4Var.getValue()).booleanValue() ? 1.35f : 1.0f, a, "hueThumb", ra3Var, 3120, 20);
            int i4 = i3 & 14;
            boolean zF = (i4 == 4) | ra3Var.f(oy4VarN);
            Object objO2 = ra3Var.O();
            if (zF || objO2 == obj) {
                objO2 = new q60(f, oy4VarN, 2);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarB = pk6.b(lu4Var, false, (z83) objO2);
            boolean zF2 = ra3Var.f(oy4VarN) | ra3Var.f(oy4VarN2);
            Object objO3 = ra3Var.O();
            float f4 = 28.0f;
            if (zF2 || objO3 == obj) {
                objO3 = new sf1(oy4Var, oy4VarN2, 28.0f, oy4VarN);
                ra3Var.k0(objO3);
            }
            lu4 lu4VarA = h67.a(lu4VarB, mm7.a, (PointerInputEventHandler) objO3);
            boolean zF3 = ra3Var.f(qz6VarB) | (i4 == 4);
            Object objO4 = ra3Var.O();
            if (zF3 || objO4 == obj) {
                i2 = 0;
                objO4 = new nf1(f4, f, qz6VarB, i2);
                ra3Var.k0(objO4);
            } else {
                i2 = 0;
            }
            o70.a(d79.b(lu4VarA, (z83) objO4), ra3Var, i2);
            f3 = 28.0f;
        } else {
            ra3Var.U();
            f3 = f2;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(f, z83Var, lu4Var, f3, x83Var, i) { // from class: of1
                public final /* synthetic */ float U;
                public final /* synthetic */ z83 V;
                public final /* synthetic */ lu4 W;
                public final /* synthetic */ float X;
                public final /* synthetic */ x83 Y;

                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iJ = hv9.j(1);
                    vf1.a(this.U, this.V, this.W, this.X, this.Y, (ra3) obj2, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(final float f, final float f2, final float f3, final n93 n93Var, lu4 lu4Var, final x83 x83Var, ra3 ra3Var, final int i) {
        lu4 lu4Var2;
        ra3 ra3Var2;
        boolean z;
        n93Var.getClass();
        ra3Var.c0(-1526085638);
        int i2 = i | (ra3Var.c(f) ? 4 : 2) | (ra3Var.c(f2) ? 32 : 16) | (ra3Var.c(f3) ? 256 : 128) | (ra3Var.h(n93Var) ? 2048 : 1024) | (ra3Var.h(x83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        if (ra3Var.R(i2 & 1, (74899 & i2) != 74898)) {
            oy4 oy4VarN = a5a.n(n93Var, ra3Var);
            oy4 oy4VarN2 = a5a.n(x83Var, ra3Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO);
            }
            oy4 oy4Var = (oy4) objO;
            final qz6 qz6VarB = wj.b(((Boolean) oy4Var.getValue()).booleanValue() ? 1.35f : 1.0f, a, "svThumb", ra3Var, 3120, 20);
            int i3 = ef1.k;
            long jC = hu4.C(f, 1.0f, 1.0f);
            final long jC2 = hu4.C(f, f2, f3);
            boolean zF = ra3Var.f(oy4VarN) | ra3Var.f(oy4VarN2);
            Object objO2 = ra3Var.O();
            if (zF || objO2 == lo8Var) {
                z = true;
                objO2 = new ot0(oy4Var, oy4VarN2, oy4VarN, 1);
                ra3Var.k0(objO2);
            } else {
                z = true;
            }
            lu4Var2 = lu4Var;
            lu4 lu4VarA = h67.a(lu4Var2, mm7.a, (PointerInputEventHandler) objO2);
            boolean zE = ra3Var.e(jC);
            Object objO3 = ra3Var.O();
            if (zE || objO3 == lo8Var) {
                objO3 = new v5(15, jC);
                ra3Var.k0(objO3);
            }
            lu4 lu4VarB = d79.b(lu4VarA, (z83) objO3);
            boolean z2 = (i2 & 112) == 32 ? z : false;
            if ((i2 & 896) != 256) {
                z = false;
            }
            boolean zE2 = z2 | z | ra3Var.e(jC2) | ra3Var.f(qz6VarB);
            Object objO4 = ra3Var.O();
            if (zE2 || objO4 == lo8Var) {
                ra3Var2 = ra3Var;
                z83 z83Var = new z83() { // from class: pf1
                    @Override // defpackage.z83
                    public final Object n(Object obj) {
                        w64 w64Var = (w64) obj;
                        w64Var.getClass();
                        w64Var.a();
                        cm0 cm0Var = w64Var.U;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (cm0Var.d() >> 32)) * f2;
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cm0Var.d() & 4294967295L)) * (1.0f - f3);
                        vf1.c(w64Var, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), jC2, ((Number) qz6VarB.getValue()).floatValue());
                        return mm7.a;
                    }
                };
                ra3Var2.k0(z83Var);
                objO4 = z83Var;
            } else {
                ra3Var2 = ra3Var;
            }
            o70.a(d79.d(lu4VarB, (z83) objO4), ra3Var2, 0);
        } else {
            lu4Var2 = lu4Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final lu4 lu4Var3 = lu4Var2;
            m16VarT.d = new n93(f, f2, f3, n93Var, lu4Var3, x83Var, i) { // from class: qf1
                public final /* synthetic */ float U;
                public final /* synthetic */ float V;
                public final /* synthetic */ float W;
                public final /* synthetic */ n93 X;
                public final /* synthetic */ lu4 Y;
                public final /* synthetic */ x83 Z;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(24577);
                    vf1.b(this.U, this.V, this.W, this.X, this.Y, this.Z, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(lj2 lj2Var, long j, long j2, float f) {
        float fC = lj2Var.C(12.0f) * f;
        float fC2 = lj2Var.C(3.0f);
        lj2.x(lj2Var, ef1.b(0.18f, ef1.b), (fC2 / 2.0f) + fC + lj2Var.C(1.0f), j, null, 0, 120);
        lj2.x(lj2Var, j2, fC, j, null, 0, 120);
        lj2.x(lj2Var, ef1.e, fC, j, new a37(fC2, 0.0f, 0, 0, 30), 0, 104);
    }
}
