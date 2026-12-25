package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q9a {
    public static kt3 a;

    public static final void a(va4 va4Var, final ta4 ta4Var, final lu4 lu4Var, final wf5 wf5Var, final v03 v03Var, final boolean z, final ie ieVar, final float f, final z83 z83Var, ra3 ra3Var, final int i, final int i2) {
        int i3;
        int i4;
        va4 va4Var2;
        r84 r84Var;
        lu4 lu4VarC;
        ra3Var.c0(-1904835166);
        if ((i & 6) == 0) {
            i3 = (ra3Var.f(va4Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.d(0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? ra3Var.f(ta4Var) : ra3Var.h(ta4Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ra3Var.f(lu4Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= ra3Var.f(wf5Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= ra3Var.g(false) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((i & 1572864) == 0) {
            i3 |= ra3Var.f(v03Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= ra3Var.g(z) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= ra3Var.f(ieVar) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= ra3Var.c(0.0f) ? 536870912 : 268435456;
        }
        int i5 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (ra3Var.c(f) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var.h(z83Var) ? 32 : 16;
        }
        boolean z2 = true;
        if (ra3Var.R(i5 & 1, ((i5 & 306783379) == 306783378 && (i4 & 19) == 18) ? false : true)) {
            ra3Var.W();
            if ((i & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            int i6 = i5 & 14;
            int i7 = (i4 & 112) | i6;
            oy4 oy4VarN = a5a.n(z83Var, ra3Var);
            int i8 = i4;
            boolean z3 = (((i7 & 14) ^ 6) > 4 && ra3Var.f(va4Var)) || (i7 & 6) == 4;
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (z3 || objO == obj) {
                hu4 hu4Var = hu4.a0;
                objO = new r84(0, 2, qz6.class, a5a.f(new zy2(16, a5a.f(new l84(oy4VarN, 2), hu4Var), va4Var), hu4Var), "value", "getValue()Ljava/lang/Object;");
                ra3Var.k0(objO);
            }
            r84 r84Var2 = (r84) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = f79.j(ra3Var);
                ra3Var.k0(objO2);
            }
            gr1 gr1Var = (gr1) objO2;
            rg3 rg3Var = (rg3) ra3Var.j(ol1.g);
            int i9 = i5 >> 6;
            int i10 = i5 >> 12;
            int i11 = (i9 & 7168) | (i9 & 896) | i6 | ((i5 << 9) & 57344) | (i10 & 458752) | ((i8 << 18) & 3670016) | ((i5 << 18) & 234881024);
            boolean zF = ((((i11 & 896) ^ 384) > 256 && ra3Var.f(wf5Var)) || (i11 & 384) == 256) | ((((i11 & 14) ^ 6) > 4 && ra3Var.f(va4Var)) || (i11 & 6) == 4) | ra3Var.f(r84Var2) | ((((i11 & 7168) ^ 3072) > 2048 && ra3Var.g(false)) || (i11 & 3072) == 2048) | ((((i11 & 57344) ^ 24576) > 16384 && ra3Var.d(0)) || (i11 & 24576) == 16384) | ((((i11 & 458752) ^ 196608) > 131072 && ra3Var.c(0.0f)) || (i11 & 196608) == 131072) | ((((i11 & 3670016) ^ 1572864) > 1048576 && ra3Var.c(f)) || (i11 & 1572864) == 1048576) | ((((i11 & 234881024) ^ 100663296) > 67108864 && ra3Var.f(ta4Var)) || (i11 & 100663296) == 67108864) | ra3Var.f(rg3Var);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == obj) {
                Object na4Var = new na4(va4Var, ta4Var, r84Var2, wf5Var, gr1Var, rg3Var);
                r84Var = r84Var2;
                ra3Var.k0(na4Var);
                objO3 = na4Var;
            } else {
                r84Var = r84Var2;
            }
            m84 m84Var = (m84) objO3;
            int i12 = (i10 & 112) | i6;
            boolean z4 = ((((i12 & 112) ^ 48) > 32 && ra3Var.g(false)) || (i12 & 48) == 32) | ((((i12 & 14) ^ 6) > 4 && ra3Var.f(va4Var)) || (i12 & 6) == 4);
            Object objO4 = ra3Var.O();
            if (z4 || objO4 == obj) {
                objO4 = new sa4(va4Var);
                ra3Var.k0(objO4);
            }
            sa4 sa4Var = (sa4) objO4;
            vd5 vd5Var = vd5.U;
            if (z) {
                ra3Var.a0(-1834596342);
                if (((i6 ^ 6) <= 4 || !ra3Var.f(va4Var)) && (i5 & 6) != 4) {
                    z2 = false;
                }
                Object objO5 = ra3Var.O();
                if (z2 || objO5 == obj) {
                    objO5 = new ca4(va4Var);
                    ra3Var.k0(objO5);
                }
                lu4VarC = ja9.c((ca4) objO5, va4Var.k, vd5Var);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-1834291488);
                ra3Var.p(false);
                lu4VarC = iu4.b;
            }
            va4Var2 = va4Var;
            h9a.a(r84Var, jm9.c(na9.c(ra9.c(lu4Var.c(va4Var.i).c(va4Var.j), r84Var, sa4Var, vd5Var, z).c(lu4VarC), va4Var.t), va4Var, vd5Var, ieVar, z, v03Var, va4Var.r, null), va4Var2.m, m84Var, ra3Var, 0);
        } else {
            va4Var2 = va4Var;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            final va4 va4Var3 = va4Var2;
            m16VarT.d = new n93() { // from class: ha4
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    q9a.a(va4Var3, ta4Var, lu4Var, wf5Var, v03Var, z, ieVar, f, z83Var, (ra3) obj2, hv9.j(i | 1), hv9.j(i2));
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(boolean z, k56 k56Var, rb7 rb7Var, ra3 ra3Var, int i) {
        int i2;
        tc7 tc7VarD;
        ra3Var.c0(-1344558920);
        if ((i & 6) == 0) {
            i2 = (ra3Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.d(k56Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(rb7Var) ? 256 : 128;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            int i3 = i2 & 14;
            boolean zF = (i3 == 4) | ra3Var.f(rb7Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (zF || objO == lo8Var) {
                objO = new ob7(rb7Var, z);
                ra3Var.k0(objO);
            }
            ka7 ka7Var = (ka7) objO;
            boolean zH = (i3 == 4) | ra3Var.h(rb7Var);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new sb7(rb7Var, z);
                ra3Var.k0(objO2);
            }
            u95 u95Var = (u95) objO2;
            boolean zG = ad7.g(rb7Var.n().b);
            int i4 = (int) (z ? rb7Var.n().b >> 32 : rb7Var.n().b & 4294967295L);
            hb4 hb4Var = rb7Var.d;
            float fH = 0.0f;
            if (hb4Var != null && (tc7VarD = hb4Var.d()) != null) {
                sc7 sc7Var = tc7VarD.a;
                if (i4 >= 0) {
                    rc7 rc7Var = sc7Var.a;
                    vv4 vv4Var = sc7Var.b;
                    if (rc7Var.a.V.length() != 0) {
                        int iMin = Math.min(vv4Var.d(i4), Math.min(vv4Var.b - 1, vv4Var.f - 1));
                        if (i4 <= vv4Var.c(iMin, false)) {
                            vv4Var.n(iMin);
                            ArrayList arrayList = vv4Var.h;
                            uh5 uh5Var = (uh5) arrayList.get(n09.b(iMin, arrayList));
                            fH = uh5Var.a.d.h(iMin - uh5Var.d);
                        }
                    }
                }
            }
            float f = fH;
            boolean zH2 = ra3Var.h(ka7Var);
            Object objO3 = ra3Var.O();
            if (zH2 || objO3 == lo8Var) {
                objO3 = new he(10, ka7Var);
                ra3Var.k0(objO3);
            }
            l2a.b(u95Var, z, k56Var, zG, 0L, f, h67.a(iu4.b, ka7Var, (PointerInputEventHandler) objO3), ra3Var, (i2 << 3) & 1008);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fl(z, k56Var, rb7Var, i, 9);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.CameraAlt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 4.0f);
        bj5Var.g(-3.17f);
        bj5Var.h(15.0f, 2.0f);
        bj5Var.h(9.0f, 2.0f);
        bj5Var.h(7.17f, 4.0f);
        bj5Var.h(4.0f, 4.0f);
        bj5Var.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5Var.o(12.0f);
        bj5Var.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5Var.g(16.0f);
        bj5Var.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5Var.h(22.0f, 6.0f);
        bj5Var.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5Var, 20.0f, 18.0f, 4.0f, 18.0f);
        bj5Var.h(4.0f, 6.0f);
        bj5Var.g(4.05f);
        bj5Var.i(1.83f, -2.0f);
        bj5Var.g(4.24f);
        bj5Var.i(1.83f, 2.0f);
        j33.s(bj5Var, 20.0f, 6.0f, 12.0f);
        bj5Var.j(12.0f, 7.0f);
        bj5Var.e(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        bj5Var.m(2.24f, 5.0f, 5.0f, 5.0f);
        bj5Var.m(5.0f, -2.24f, 5.0f, -5.0f);
        bj5Var.m(-2.24f, -5.0f, -5.0f, -5.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 15.0f);
        bj5Var.e(-1.65f, 0.0f, -3.0f, -1.35f, -3.0f, -3.0f);
        bj5Var.m(1.35f, -3.0f, 3.0f, -3.0f);
        bj5Var.m(3.0f, 1.35f, 3.0f, 3.0f);
        bj5Var.m(-1.35f, 3.0f, -3.0f, 3.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
