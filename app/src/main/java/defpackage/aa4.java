package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aa4 implements ka6, ha6 {
    public final la6 U;
    public final ha6 V;
    public final iy4 W;

    public aa4(ka6 ka6Var, Map map, ha6 ha6Var) {
        h84 h84Var = new h84(4, ka6Var);
        i07 i07Var = ma6.a;
        this.U = new la6(map, h84Var);
        this.V = ha6Var;
        iy4 iy4Var = sb6.a;
        this.W = new iy4();
    }

    @Override // defpackage.ka6
    public final ja6 a(String str, x83 x83Var) {
        return this.U.a(str, x83Var);
    }

    @Override // defpackage.ha6
    public final void b(Object obj, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(-858296452);
        if ((i & 6) == 0) {
            i2 = (ra3Var.h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(this) ? 256 : 128;
        }
        int i3 = 0;
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            this.V.b(obj, ij1Var, ra3Var, i2 & 126);
            boolean zH = ra3Var.h(this) | ra3Var.h(obj);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new z94(i3, this, obj);
                ra3Var.k0(objO);
            }
            f79.a(obj, (z83) objO, ra3Var);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(i, 12, this, obj, ij1Var);
        }
    }

    @Override // defpackage.ha6
    public final void c(Object obj) {
        this.V.c(obj);
    }

    @Override // defpackage.ka6
    public final boolean d(Object obj) {
        return this.U.d(obj);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0044 A[LOOP:0: B:5:0x000d->B:15:0x0044, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0047 A[EDGE_INSN: B:19:0x0047->B:16:0x0047 BREAK  A[LOOP:0: B:5:0x000d->B:15:0x0044], SYNTHETIC] */
    @Override // defpackage.ka6
    public final Map e() {
        iy4 iy4Var = this.W;
        Object[] objArr = iy4Var.b;
        long[] jArr = iy4Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            this.V.c(objArr[(i << 3) + i3]);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return this.U.e();
    }

    @Override // defpackage.ka6
    public final Object f(String str) {
        return this.U.f(str);
    }
}
