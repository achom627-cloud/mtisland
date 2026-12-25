package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class my4 extends dw6 {
    public static final int[] n = new int[0];
    public final z83 e;
    public final z83 f;
    public int g;
    public iy4 h;
    public ArrayList i;
    public hw6 j;
    public int[] k;
    public int l;
    public boolean m;

    public my4(long j, hw6 hw6Var, z83 z83Var, z83 z83Var2) {
        super(j, hw6Var);
        this.e = z83Var;
        this.f = z83Var2;
        this.j = hw6.Y;
        this.k = n;
        this.l = 1;
    }

    public final void A(long j) {
        synchronized (iw6.c) {
            this.j = this.j.i(j);
        }
    }

    public void B(iy4 iy4Var) {
        this.h = iy4Var;
    }

    public my4 C(z83 z83Var, z83 z83Var2) {
        w15 w15Var;
        if (this.c) {
            wr5.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            wr5.b("Unsupported operation on a disposed or applied snapshot");
        }
        A(g());
        Object obj = iw6.c;
        synchronized (obj) {
            long j = iw6.e;
            iw6.e = j + 1;
            iw6.d = iw6.d.i(j);
            hw6 hw6VarD = d();
            r(hw6VarD.i(j));
            w15Var = new w15(j, iw6.d(hw6VarD, g() + 1, j), iw6.k(z83Var, e(), true), iw6.l(z83Var2, i()), this);
        }
        if (this.m || this.c) {
            return w15Var;
        }
        long jG = g();
        synchronized (obj) {
            long j2 = iw6.e;
            iw6.e = j2 + 1;
            s(j2);
            iw6.d = iw6.d.i(g());
        }
        r(iw6.d(d(), jG + 1, g()));
        return w15Var;
    }

    @Override // defpackage.dw6
    public final void b() {
        iw6.d = iw6.d.c(g()).b(this.j);
    }

    @Override // defpackage.dw6
    public void c() {
        if (this.c) {
            return;
        }
        this.c = true;
        synchronized (iw6.c) {
            o();
        }
        l();
    }

    @Override // defpackage.dw6
    public boolean f() {
        return false;
    }

    @Override // defpackage.dw6
    public int h() {
        return this.g;
    }

    @Override // defpackage.dw6
    public z83 i() {
        return this.f;
    }

    @Override // defpackage.dw6
    public void k() {
        this.l++;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x008e A[LOOP:0: B:18:0x0039->B:35:0x008e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x0091 A[EDGE_INSN: B:39:0x0091->B:36:0x0091 BREAK  A[LOOP:0: B:18:0x0039->B:35:0x008e], SYNTHETIC] */
    @Override // defpackage.dw6
    public void l() {
        if (this.l <= 0) {
            wr5.a("no pending nested snapshots");
        }
        int i = this.l - 1;
        this.l = i;
        if (i != 0 || this.m) {
            return;
        }
        iy4 iy4VarX = x();
        if (iy4VarX != null) {
            if (this.m) {
                wr5.b("Unsupported operation on a snapshot that has been applied");
            }
            B(null);
            long jG = g();
            Object[] objArr = iy4VarX.b;
            long[] jArr = iy4VarX.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i2 != length) {
                            break;
                            break;
                        }
                        i2++;
                    } else {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                for (c07 c07VarB = ((zz6) objArr[(i2 << 3) + i4]).b(); c07VarB != null; c07VarB = c07VarB.b) {
                                    long j2 = c07VarB.a;
                                    if (j2 == jG || df1.y(this.j, Long.valueOf(j2))) {
                                        ri6 ri6Var = iw6.a;
                                        c07VarB.a = 0L;
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i3 != 8) {
                            break;
                        } else if (i2 != length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        a();
    }

    @Override // defpackage.dw6
    public void m() {
        if (this.m || this.c) {
            return;
        }
        v();
    }

    @Override // defpackage.dw6
    public void n(zz6 zz6Var) {
        iy4 iy4VarX = x();
        if (iy4VarX == null) {
            iy4 iy4Var = sb6.a;
            iy4VarX = new iy4();
            B(iy4VarX);
        }
        iy4VarX.a(zz6Var);
    }

    @Override // defpackage.dw6
    public final void p() {
        int length = this.k.length;
        for (int i = 0; i < length; i++) {
            iw6.u(this.k[i]);
        }
        o();
    }

    @Override // defpackage.dw6
    public void t(int i) {
        this.g = i;
    }

    @Override // defpackage.dw6
    public dw6 u(z83 z83Var) {
        x15 x15Var;
        if (this.c) {
            wr5.a("Cannot use a disposed snapshot");
        }
        if (this.m && this.d < 0) {
            wr5.b("Unsupported operation on a disposed or applied snapshot");
        }
        long jG = g();
        A(g());
        Object obj = iw6.c;
        synchronized (obj) {
            long j = iw6.e;
            iw6.e = j + 1;
            iw6.d = iw6.d.i(j);
            x15Var = new x15(j, iw6.d(d(), jG + 1, j), iw6.k(z83Var, e(), true), this);
        }
        if (this.m || this.c) {
            return x15Var;
        }
        long jG2 = g();
        synchronized (obj) {
            long j2 = iw6.e;
            iw6.e = j2 + 1;
            s(j2);
            iw6.d = iw6.d.i(g());
        }
        r(iw6.d(d(), jG2 + 1, g()));
        return x15Var;
    }

    public final void v() {
        A(g());
        if (this.m || this.c) {
            return;
        }
        long jG = g();
        synchronized (iw6.c) {
            long j = iw6.e;
            iw6.e = j + 1;
            s(j);
            iw6.d = iw6.d.i(g());
        }
        r(iw6.d(d(), jG + 1, g()));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014a A[EDGE_INSN: B:101:0x014a->B:77:0x014a BREAK  A[LOOP:4: B:66:0x011b->B:76:0x0147], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0108 A[Catch: all -> 0x00fe, LOOP:2: B:48:0x00d6->B:60:0x0108, LOOP_END, TryCatch #1 {all -> 0x00fe, blocks: (B:43:0x00ba, B:45:0x00ca, B:48:0x00d6, B:50:0x00e2, B:52:0x00ec, B:54:0x00f2, B:57:0x0100, B:63:0x0111, B:66:0x011b, B:68:0x0125, B:70:0x012f, B:72:0x0135, B:73:0x013f, B:76:0x0147, B:77:0x014a, B:79:0x014e, B:81:0x0155, B:82:0x0161, B:60:0x0108), top: B:91:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:61:0x010b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0147 A[Catch: all -> 0x00fe, LOOP:4: B:66:0x011b->B:76:0x0147, LOOP_END, TryCatch #1 {all -> 0x00fe, blocks: (B:43:0x00ba, B:45:0x00ca, B:48:0x00d6, B:50:0x00e2, B:52:0x00ec, B:54:0x00f2, B:57:0x0100, B:63:0x0111, B:66:0x011b, B:68:0x0125, B:70:0x012f, B:72:0x0135, B:73:0x013f, B:76:0x0147, B:77:0x014a, B:79:0x014e, B:81:0x0155, B:82:0x0161, B:60:0x0108), top: B:91:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:96:0x010f A[EDGE_INSN: B:96:0x010f->B:62:0x010f BREAK  A[LOOP:2: B:48:0x00d6->B:60:0x0108], SYNTHETIC] */
    public y4a w() {
        HashMap mapB;
        List list;
        iy4 iy4Var;
        long j;
        long j2;
        iy4 iy4VarX = x();
        if (iy4VarX != null) {
            long j3 = iw6.j.b;
            mapB = iw6.b(j3, this, iw6.d.c(j3));
        } else {
            mapB = null;
        }
        kr2 kr2Var = kr2.U;
        synchronized (iw6.c) {
            try {
                iw6.c(this);
                if (iy4VarX == null || iy4VarX.d == 0) {
                    b();
                    oe3 oe3Var = iw6.j;
                    iy4 iy4Var2 = oe3Var.h;
                    iw6.v(oe3Var, iw6.a);
                    if (iy4Var2 == null || !iy4Var2.h()) {
                        list = kr2Var;
                        iy4Var = null;
                    } else {
                        list = iw6.h;
                        iy4Var = iy4Var2;
                    }
                } else {
                    oe3 oe3Var2 = iw6.j;
                    y4a y4aVarZ = z(iw6.e, iy4VarX, mapB, iw6.d.c(oe3Var2.b));
                    if (!y4aVarZ.equals(fw6.a)) {
                        return y4aVarZ;
                    }
                    b();
                    iy4Var = oe3Var2.h;
                    iw6.v(oe3Var2, iw6.a);
                    B(null);
                    oe3Var2.h = null;
                    list = iw6.h;
                }
                this.m = true;
                if (iy4Var != null) {
                    tb6 tb6Var = new tb6(iy4Var);
                    if (!iy4Var.g()) {
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            ((n93) list.get(i)).k(tb6Var, this);
                        }
                    }
                }
                if (iy4VarX != null && iy4VarX.h()) {
                    tb6 tb6Var2 = new tb6(iy4VarX);
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((n93) list.get(i2)).k(tb6Var2, this);
                    }
                }
                synchronized (iw6.c) {
                    try {
                        p();
                        iw6.f();
                        if (iy4Var != null) {
                            Object[] objArr = iy4Var.b;
                            long[] jArr = iy4Var.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i3 = 0;
                                j = 128;
                                while (true) {
                                    long j4 = jArr[i3];
                                    j2 = 255;
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i3 != length) {
                                            break;
                                            break;
                                        }
                                        i3++;
                                    } else {
                                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                                        for (int i5 = 0; i5 < i4; i5++) {
                                            if ((j4 & 255) < 128) {
                                                iw6.q((zz6) objArr[(i3 << 3) + i5]);
                                            }
                                            j4 >>= 8;
                                        }
                                        if (i4 != 8) {
                                            break;
                                        }
                                        if (i3 != length) {
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                            } else {
                                j = 128;
                                j2 = 255;
                            }
                        } else {
                            j = 128;
                            j2 = 255;
                        }
                        if (iy4VarX != null) {
                            Object[] objArr2 = iy4VarX.b;
                            long[] jArr2 = iy4VarX.a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i6 = 0;
                                while (true) {
                                    long j5 = jArr2[i6];
                                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i6 != length2) {
                                            break;
                                            break;
                                        }
                                        i6++;
                                    } else {
                                        int i7 = 8 - ((~(i6 - length2)) >>> 31);
                                        for (int i8 = 0; i8 < i7; i8++) {
                                            if ((j5 & j2) < j) {
                                                iw6.q((zz6) objArr2[(i6 << 3) + i8]);
                                            }
                                            j5 >>= 8;
                                        }
                                        if (i7 != 8) {
                                            break;
                                        }
                                        if (i6 != length2) {
                                            break;
                                        }
                                        i6++;
                                    }
                                }
                            }
                        }
                        ArrayList arrayList = this.i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i9 = 0; i9 < size3; i9++) {
                                iw6.q((zz6) arrayList.get(i9));
                            }
                        }
                        this.i = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return fw6.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public iy4 x() {
        return this.h;
    }

    @Override // defpackage.dw6
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public z83 e() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0171  */
    /* JADX WARN: Code duplicated, block: B:69:0x017b  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a7 A[LOOP:3: B:79:0x01a5->B:80:0x01a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:88:0x018e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final y4a z(long j, iy4 iy4Var, HashMap map, hw6 hw6Var) {
        ArrayList arrayList;
        ArrayList arrayListU;
        ArrayList arrayList2;
        int size;
        int i;
        ArrayList arrayList3;
        int size2;
        int i2;
        zz6 zz6Var;
        c07 c07Var;
        hw6 hw6Var2;
        Object[] objArr;
        long[] jArr;
        hw6 hw6Var3;
        Object[] objArr2;
        long[] jArr2;
        int i3;
        long j2;
        ArrayList arrayList4;
        c07 c07VarC;
        hw6 hw6VarH = d().i(g()).h(this.j);
        Object[] objArr3 = iy4Var.b;
        long[] jArr3 = iy4Var.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i4 = 0;
            arrayList2 = null;
            arrayListU = null;
            while (true) {
                long j3 = jArr3[i4];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((j3 & 255) < 128) {
                            objArr2 = objArr3;
                            zz6 zz6Var2 = (zz6) objArr3[(i4 << 3) + i6];
                            jArr2 = jArr3;
                            c07 c07VarB = zz6Var2.b();
                            i3 = i6;
                            ArrayList arrayList5 = arrayList2;
                            c07 c07VarS = iw6.s(c07VarB, j, hw6Var);
                            if (c07VarS == null) {
                                arrayList4 = arrayListU;
                                j2 = j3;
                            } else {
                                arrayList4 = arrayListU;
                                j2 = j3;
                                c07 c07VarS2 = iw6.s(c07VarB, g(), hw6VarH);
                                if (c07VarS2 != null && c07VarS2.a != 1 && !c07VarS.equals(c07VarS2)) {
                                    hw6Var3 = hw6VarH;
                                    c07 c07VarS3 = iw6.s(c07VarB, g(), d());
                                    if (c07VarS3 == null) {
                                        iw6.r();
                                        throw null;
                                    }
                                    if (map == null || (c07VarC = (c07) map.get(c07VarS)) == null) {
                                        c07VarC = zz6Var2.c(c07VarS2, c07VarS, c07VarS3);
                                    }
                                    if (c07VarC == null) {
                                        return new ew6(this);
                                    }
                                    if (!c07VarC.equals(c07VarS3)) {
                                        if (c07VarC.equals(c07VarS)) {
                                            ArrayList arrayList6 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayList6.add(new ch5(zz6Var2, c07VarS.b(g())));
                                            arrayListU = arrayList4 == null ? new ArrayList() : arrayList4;
                                            arrayListU.add(zz6Var2);
                                            arrayList2 = arrayList6;
                                        } else {
                                            arrayList2 = arrayList5 == null ? new ArrayList() : arrayList5;
                                            arrayList2.add(!c07VarC.equals(c07VarS2) ? new ch5(zz6Var2, c07VarC) : new ch5(zz6Var2, c07VarS2.b(g())));
                                        }
                                    }
                                    arrayListU = arrayList4;
                                }
                                arrayList2 = arrayList5;
                                arrayListU = arrayList4;
                            }
                            hw6Var3 = hw6VarH;
                            arrayList2 = arrayList5;
                            arrayListU = arrayList4;
                        } else {
                            hw6Var3 = hw6VarH;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i3 = i6;
                            j2 = j3;
                        }
                        j3 = j2 >> 8;
                        i6 = i3 + 1;
                        jArr3 = jArr2;
                        objArr3 = objArr2;
                        hw6VarH = hw6Var3;
                    }
                    hw6Var2 = hw6VarH;
                    objArr = objArr3;
                    jArr = jArr3;
                    if (i5 != 8) {
                        break;
                    }
                } else {
                    hw6Var2 = hw6VarH;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                if (i4 != length) {
                    i4++;
                    jArr3 = jArr;
                    objArr3 = objArr;
                    hw6VarH = hw6Var2;
                } else {
                    arrayList = arrayList2;
                }
            }
            if (arrayList2 != null) {
                v();
                size2 = arrayList2.size();
                for (i2 = 0; i2 < size2; i2++) {
                    ch5 ch5Var = (ch5) arrayList2.get(i2);
                    zz6Var = (zz6) ch5Var.U;
                    c07Var = (c07) ch5Var.V;
                    c07Var.a = j;
                    synchronized (iw6.c) {
                        c07Var.b = zz6Var.b();
                        zz6Var.e(c07Var);
                    }
                }
            }
            if (arrayListU != null) {
                size = arrayListU.size();
                for (i = 0; i < size; i++) {
                    iy4Var.l((zz6) arrayListU.get(i));
                }
                arrayList3 = this.i;
                if (arrayList3 != null) {
                    arrayListU = df1.U(arrayList3, arrayListU);
                }
                this.i = arrayListU;
            }
            return fw6.a;
        }
        arrayList = null;
        arrayListU = null;
        arrayList2 = arrayList;
        if (arrayList2 != null) {
            v();
            size2 = arrayList2.size();
            while (i2 < size2) {
                ch5 ch5Var2 = (ch5) arrayList2.get(i2);
                zz6Var = (zz6) ch5Var2.U;
                c07Var = (c07) ch5Var2.V;
                c07Var.a = j;
                synchronized (iw6.c) {
                    c07Var.b = zz6Var.b();
                    zz6Var.e(c07Var);
                }
            }
        }
        if (arrayListU != null) {
            size = arrayListU.size();
            while (i < size) {
                iy4Var.l((zz6) arrayListU.get(i));
            }
            arrayList3 = this.i;
            if (arrayList3 != null) {
                arrayListU = df1.U(arrayList3, arrayListU);
            }
            this.i = arrayListU;
        }
        return fw6.a;
    }
}
