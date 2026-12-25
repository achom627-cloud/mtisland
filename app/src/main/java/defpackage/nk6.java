package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nk6 implements zk6, Iterable, h34 {
    public final hy4 U;
    public wl4 V;
    public boolean W;
    public boolean X;

    public nk6() {
        long[] jArr = rb6.a;
        this.U = new hy4();
    }

    @Override // defpackage.zk6
    public final void b(yk6 yk6Var, Object obj) {
        boolean z = obj instanceof l1;
        hy4 hy4Var = this.U;
        if (z && hy4Var.c(yk6Var)) {
            Object objG = hy4Var.g(yk6Var);
            objG.getClass();
            l1 l1Var = (l1) objG;
            l1 l1Var2 = (l1) obj;
            String str = l1Var2.a;
            if (str == null) {
                str = l1Var.a;
            }
            j93 j93Var = l1Var2.b;
            if (j93Var == null) {
                j93Var = l1Var.b;
            }
            hy4Var.m(yk6Var, new l1(str, j93Var));
        } else {
            hy4Var.m(yk6Var, obj);
        }
        yk6Var.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005d A[LOOP:0: B:5:0x0026->B:15:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:18:0x0060 A[EDGE_INSN: B:18:0x0060->B:16:0x0060 BREAK  A[LOOP:0: B:5:0x0026->B:15:0x005d], SYNTHETIC] */
    public final nk6 c() {
        nk6 nk6Var = new nk6();
        nk6Var.W = this.W;
        nk6Var.X = this.X;
        hy4 hy4Var = nk6Var.U;
        hy4Var.getClass();
        hy4 hy4Var2 = this.U;
        hy4Var2.getClass();
        Object[] objArr = hy4Var2.b;
        Object[] objArr2 = hy4Var2.c;
        long[] jArr = hy4Var2.a;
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
                            int i4 = (i << 3) + i3;
                            hy4Var.m(objArr[i4], objArr2[i4]);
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
        return nk6Var;
    }

    public final Object e(yk6 yk6Var) {
        Object objG = this.U.g(yk6Var);
        if (objG != null) {
            return objG;
        }
        ev2.s("Key not present: ", yk6Var, " - consider getOrElse or getOrNull");
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nk6)) {
            return false;
        }
        nk6 nk6Var = (nk6) obj;
        return oz3.d(this.U, nk6Var.U) && this.W == nk6Var.W && this.X == nk6Var.X;
    }

    public final void h(nk6 nk6Var) {
        hy4 hy4Var = nk6Var.U;
        Object[] objArr = hy4Var.b;
        Object[] objArr2 = hy4Var.c;
        long[] jArr = hy4Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        yk6 yk6Var = (yk6) obj;
                        hy4 hy4Var2 = this.U;
                        Object objG = hy4Var2.g(yk6Var);
                        yk6Var.getClass();
                        Object objK = yk6Var.b.k(objG, obj2);
                        if (objK != null) {
                            hy4Var2.m(yk6Var, objK);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final int hashCode() {
        return Boolean.hashCode(this.X) + kq5.g(this.U.hashCode() * 31, 31, this.W);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        wl4 wl4Var = this.V;
        if (wl4Var == null) {
            hy4 hy4Var = this.U;
            hy4Var.getClass();
            wl4 wl4Var2 = new wl4(hy4Var);
            this.V = wl4Var2;
            wl4Var = wl4Var2;
        }
        return ((at2) wl4Var.entrySet()).iterator();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078 A[DONT_INVERT, PHI: r2
      0x0078: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String) binds: [B:13:0x003f, B:20:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x007a A[LOOP:0: B:12:0x0031->B:22:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x007d A[EDGE_INSN: B:26:0x007d->B:23:0x007d BREAK  A[LOOP:0: B:12:0x0031->B:22:0x007a], SYNTHETIC] */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.W) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.X) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        hy4 hy4Var = this.U;
        Object[] objArr = hy4Var.b;
        Object[] objArr2 = hy4Var.c;
        long[] jArr = hy4Var.a;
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
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            Object obj2 = objArr2[i4];
                            sb.append(str);
                            sb.append(((yk6) obj).a);
                            sb.append(" : ");
                            sb.append(obj2);
                            str = ", ";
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
        return z6a.f(this) + "{ " + ((Object) sb) + " }";
    }
}
