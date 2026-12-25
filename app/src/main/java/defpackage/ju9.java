package defpackage;

import android.content.Context;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ju9 {
    public static kt3 a;

    public static final void a(hs4 hs4Var, gr0 gr0Var, ht0 ht0Var, ra3 ra3Var, int i) {
        gr0Var.getClass();
        ht0Var.getClass();
        ra3Var.c0(1114534401);
        int i2 = (ra3Var.f(hs4Var) ? 4 : 2) | i | (ra3Var.h(gr0Var) ? 32 : 16) | (ra3Var.f(ht0Var) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            boolean zD = j89.d(ra3Var);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            Context context = (Context) ra3Var.j(id.b);
            b(hs4Var, zD, gr0Var.b(context, zD, pg1Var), gr0Var.c(context, zD, pg1Var), ht0Var, null, ra3Var, (i2 & 14) | ((i2 << 6) & 57344), 32);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new e8(i, 22, hs4Var, gr0Var, ht0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void b(hs4 hs4Var, boolean z, a01 a01Var, a01 a01Var2, ht0 ht0Var, Integer num, ra3 ra3Var, int i, int i2) {
        int i3;
        Integer num2;
        int i4;
        boolean z2;
        Integer num3;
        m16 m16VarT;
        ht0Var.getClass();
        ra3Var.c0(-806172742);
        if ((i & 6) == 0) {
            i3 = (ra3Var.f(hs4Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? ra3Var.f(a01Var) : ra3Var.h(a01Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? ra3Var.f(a01Var2) : ra3Var.h(a01Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= (32768 & i) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 16384 : 8192;
        }
        int i5 = i2 & 32;
        if (i5 == 0) {
            if ((196608 & i) == 0) {
                num2 = num;
                i3 |= ra3Var.f(num2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
            }
            i4 = i3;
            if ((74899 & i4) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var.R(i4 & 1, z2)) {
                if (i5 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                r19.a(ht0Var, a01Var.e, a01Var2.e, i29.c(444870249, new g71(a01Var, hs4Var, ht0Var, z), ra3Var), i29.c(-113113814, new vq3(a01Var2, num3, hs4Var, ht0Var, 10), ra3Var), ra3Var, 27648 | ((i4 >> 12) & 14));
            } else {
                ra3Var.U();
                num3 = num2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new uv2(hs4Var, z, a01Var, a01Var2, ht0Var, num3, i, i2);
            }
        }
        i3 |= 196608;
        num2 = num;
        i4 = i3;
        if ((74899 & i4) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ra3Var.R(i4 & 1, z2)) {
            if (i5 != 0) {
                num3 = null;
            } else {
                num3 = num2;
            }
            r19.a(ht0Var, a01Var.e, a01Var2.e, i29.c(444870249, new g71(a01Var, hs4Var, ht0Var, z), ra3Var), i29.c(-113113814, new vq3(a01Var2, num3, hs4Var, ht0Var, 10), ra3Var), ra3Var, 27648 | ((i4 >> 12) & 14));
        } else {
            ra3Var.U();
            num3 = num2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new uv2(hs4Var, z, a01Var, a01Var2, ht0Var, num3, i, i2);
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.QueuePlayNext", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(21.0f, 3.0f, 3.0f, 3.0f);
        bj5VarK.e(-1.11f, 0.0f, -2.0f, 0.89f, -2.0f, 2.0f);
        bj5VarK.o(12.0f);
        bj5VarK.e(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(5.0f);
        bj5VarK.o(2.0f);
        bj5VarK.g(8.0f);
        bj5VarK.o(-2.0f);
        hi0.u(bj5VarK, 2.0f, -2.0f, 3.0f, 17.0f);
        uq1.B(bj5VarK, 3.0f, 5.0f, 18.0f, 8.0f);
        bj5VarK.g(2.0f);
        bj5VarK.h(23.0f, 5.0f);
        bj5VarK.e(0.0f, -1.11f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5VarK, 13.0f, 10.0f, 13.0f, 7.0f);
        hi0.u(bj5VarK, -2.0f, 3.0f, 8.0f, 10.0f);
        bj5VarK.o(2.0f);
        bj5VarK.g(3.0f);
        bj5VarK.o(3.0f);
        bj5VarK.g(2.0f);
        bj5VarK.o(-3.0f);
        bj5VarK.g(3.0f);
        bj5VarK.o(-2.0f);
        bj5VarK.g(-3.0f);
        bj5VarK.c();
        bj5VarK.j(24.0f, 18.0f);
        bj5VarK.i(-4.5f, 4.5f);
        bj5VarK.h(18.0f, 21.0f);
        bj5VarK.i(3.0f, -3.0f);
        bj5VarK.i(-3.0f, -3.0f);
        j33.x(bj5VarK, 1.5f, -1.5f, 24.0f, 18.0f);
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
