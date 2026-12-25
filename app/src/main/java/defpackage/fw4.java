package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fw4 {
    public final hy4 a;

    public /* synthetic */ fw4(hy4 hy4Var) {
        this.a = hy4Var;
    }

    public static final Object a(hy4 hy4Var) {
        Object objG = hy4Var.g(null);
        if (objG == null) {
            return null;
        }
        if (!(objG instanceof yx4)) {
            hy4Var.k(null);
            return objG;
        }
        yx4 yx4Var = (yx4) objG;
        if (yx4Var.i()) {
            b66.l("List is empty.");
            return null;
        }
        int i = yx4Var.b - 1;
        Object objG2 = yx4Var.g(i);
        yx4Var.l(i);
        objG2.getClass();
        if (yx4Var.i()) {
            hy4Var.k(null);
        }
        if (yx4Var.b == 1) {
            hy4Var.m(null, yx4Var.f());
        }
        return objG2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005e A[LOOP:0: B:9:0x001c->B:22:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[EDGE_INSN: B:25:0x0061->B:23:0x0061 BREAK  A[LOOP:0: B:9:0x001c->B:22:0x005e], SYNTHETIC] */
    public static final yx4 b(hy4 hy4Var) {
        if (hy4Var.i()) {
            yx4 yx4Var = a95.b;
            yx4Var.getClass();
            return yx4Var;
        }
        yx4 yx4Var2 = new yx4();
        Object[] objArr = hy4Var.c;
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
                            Object obj = objArr[(i << 3) + i3];
                            if (obj instanceof yx4) {
                                yx4Var2.b((yx4) obj);
                            } else {
                                obj.getClass();
                                yx4Var2.a(obj);
                            }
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
        return yx4Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fw4) {
            return this.a.equals(((fw4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.a + ")";
    }
}
