package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g84 {
    public final /* synthetic */ int a = 0;
    public int b;
    public final Object c;
    public Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public Object k;

    public g84(td8 td8Var) {
        Integer num = td8Var.a;
        c89.n(num, "defaultPort not set");
        this.b = num.intValue();
        bm8 bm8Var = td8Var.b;
        c89.n(bm8Var, "proxyDetector not set");
        this.c = bm8Var;
        we8 we8Var = td8Var.c;
        c89.n(we8Var, "syncContext not set");
        this.d = we8Var;
        hn8 hn8Var = td8Var.d;
        c89.n(hn8Var, "serviceConfigParser not set");
        this.e = hn8Var;
        this.f = td8Var.e;
        this.g = td8Var.f;
        this.h = td8Var.g;
        Object obj = td8Var.h;
        this.i = obj == null ? new lo8(27) : obj;
        this.j = td8Var.i;
        IdentityHashMap identityHashMap = td8Var.j;
        this.k = identityHashMap != null ? new IdentityHashMap(identityHashMap) : null;
    }

    public static void c(o84 o84Var, int i, e84 e84Var, boolean z) {
        int i2 = 0;
        long jB = o84Var.b(0);
        long jA = z ? lx3.a(0, i, 1, jB) : lx3.a(i, 0, 2, jB);
        c84[] c84VarArr = e84Var.a;
        int length = c84VarArr.length;
        int i3 = 0;
        while (i2 < length) {
            c84 c84Var = c84VarArr[i2];
            int i4 = i3 + 1;
            if (c84Var != null) {
                c84Var.l = lx3.d(jA, lx3.c(o84Var.b(i3), jB));
            }
            i2++;
            i3 = i4;
        }
    }

    public static int h(int[] iArr, o84 o84Var, boolean z) {
        int iD = o84Var.d();
        int iC = o84Var.c() + iD;
        int iMax = 0;
        while (iD < iC) {
            int iC2 = pa9.c(o84Var, z) + iArr[iD];
            iArr[iD] = iC2;
            iMax = Math.max(iMax, iC2);
            iD++;
        }
        return iMax;
    }

    public c84 a(int i, Object obj) {
        e84 e84Var = (e84) ((hy4) this.c).g(obj);
        if (e84Var != null) {
            return e84Var.a[i];
        }
        return null;
    }

    public long b() {
        ArrayList arrayList = (ArrayList) this.j;
        int size = arrayList.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            c84 c84Var = (c84) arrayList.get(i);
            tg3 tg3Var = c84Var.o;
            if (tg3Var != null) {
                int iMax = Math.max((int) (jMax >> 32), ((int) (c84Var.l >> 32)) + ((int) (tg3Var.u >> 32)));
                jMax = (((long) Math.max((int) (jMax & 4294967295L), ((int) (c84Var.l & 4294967295L)) + ((int) (tg3Var.u & 4294967295L)))) & 4294967295L) | (((long) iMax) << 32);
            }
        }
        return jMax;
    }

    /* JADX WARN: Code duplicated, block: B:179:0x0456  */
    /* JADX WARN: Code duplicated, block: B:214:0x0552  */
    /* JADX WARN: Code duplicated, block: B:261:0x010f A[EDGE_INSN: B:261:0x010f->B:49:0x010f BREAK  A[LOOP:2: B:35:0x00c9->B:47:0x0104], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0104 A[LOOP:2: B:35:0x00c9->B:47:0x0104, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26, types: [jr1, xq1] */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r20v3 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5, types: [rp1] */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r3v40, types: [c84[]] */
    /* JADX WARN: Type inference failed for: r4v31, types: [c84[]] */
    public void d(int i, int i2, int i3, ArrayList arrayList, cf cfVar, p00 p00Var, boolean z, boolean z2, int i4, boolean z3, int i5, int i6, gr1 gr1Var, rg3 rg3Var) {
        boolean z4;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        cf cfVar2;
        ArrayList arrayList6;
        iy4 iy4Var;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        int i7;
        int i8;
        cf cfVar3;
        Object[] objArr;
        long[] jArr;
        int i9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        int i10;
        Object[] objArr2;
        long[] jArr2;
        int i11;
        ArrayList arrayList12;
        o84 o84Var;
        c84[] c84VarArr;
        ?? r13;
        int i12;
        int i13;
        hy4 hy4Var;
        ArrayList arrayList13;
        ArrayList arrayList14;
        long j;
        int i14;
        ArrayList arrayList15;
        ArrayList arrayList16;
        ArrayList arrayList17;
        hy4 hy4Var2;
        c84[] c84VarArr2;
        int i15;
        int i16;
        ArrayList arrayList18 = arrayList;
        ArrayList arrayList19 = (ArrayList) this.j;
        iy4 iy4Var2 = (iy4) this.e;
        ArrayList arrayList20 = (ArrayList) this.g;
        ArrayList arrayList21 = (ArrayList) this.f;
        ArrayList arrayList22 = (ArrayList) this.i;
        ArrayList arrayList23 = (ArrayList) this.h;
        hy4 hy4Var3 = (hy4) this.c;
        cf cfVar4 = (cf) this.d;
        this.d = cfVar;
        int size = arrayList18.size();
        int i17 = 0;
        loop0: while (true) {
            z4 = false;
            if (i17 >= size) {
                arrayList2 = arrayList20;
                if (!hy4Var3.i()) {
                    break;
                }
                e();
                return;
            }
            o84 o84Var2 = (o84) arrayList18.get(i17);
            int i18 = i17;
            int size2 = o84Var2.i().size();
            arrayList2 = arrayList20;
            int i19 = 0;
            while (i19 < size2) {
                int i20 = size2;
                Object objL = ((tl5) o84Var2.i().get(i19)).l();
                int i21 = i19;
                if ((objL instanceof s74 ? (s74) objL : null) != null) {
                    break loop0;
                }
                i19 = i21 + 1;
                size2 = i20;
            }
            i17 = i18 + 1;
            arrayList20 = arrayList2;
        }
        int i22 = this.b;
        o84 o84Var3 = (o84) df1.H(arrayList18);
        this.b = o84Var3 != null ? o84Var3.getIndex() : 0;
        long j2 = z ? ((long) i) & 4294967295L : ((long) i) << 32;
        boolean z5 = z2 || !z3;
        Object[] objArr3 = hy4Var3.b;
        long[] jArr3 = hy4Var3.a;
        long j3 = j2;
        int length = jArr3.length - 2;
        int i23 = i22;
        if (length >= 0) {
            int i24 = 0;
            while (true) {
                long j4 = jArr3[i24];
                arrayList3 = arrayList22;
                arrayList4 = arrayList23;
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i25 = 8 - ((~(i24 - length)) >>> 31);
                    for (int i26 = 0; i26 < i25; i26++) {
                        if ((j4 & 255) < 128) {
                            iy4Var2.a(objArr3[(i24 << 3) + i26]);
                        }
                        j4 >>= 8;
                    }
                    if (i25 != 8) {
                        break;
                    }
                    if (i24 != length) {
                        break;
                    }
                    i24++;
                    arrayList22 = arrayList3;
                    arrayList23 = arrayList4;
                } else if (i24 != length) {
                    break;
                    break;
                } else {
                    i24++;
                    arrayList22 = arrayList3;
                    arrayList23 = arrayList4;
                }
            }
        } else {
            arrayList3 = arrayList22;
            arrayList4 = arrayList23;
        }
        int size3 = arrayList18.size();
        int i27 = 0;
        while (i27 < size3) {
            o84 o84Var4 = (o84) arrayList18.get(i27);
            iy4Var2.l(o84Var4.getKey());
            int size4 = o84Var4.i().size();
            int i28 = 0;
            while (true) {
                if (i28 >= size4) {
                    i13 = size3;
                    hy4Var = hy4Var3;
                    arrayList13 = arrayList21;
                    arrayList14 = arrayList19;
                    j = j3;
                    i14 = i23;
                    arrayList15 = arrayList2;
                    f(o84Var4.getKey());
                    break;
                }
                Object objL2 = ((tl5) o84Var4.i().get(i28)).l();
                i13 = size3;
                if ((objL2 instanceof s74 ? (s74) objL2 : null) != null) {
                    e84 e84Var = (e84) hy4Var3.g(o84Var4.getKey());
                    int iL = cfVar4 != null ? cfVar4.l(o84Var4.getKey()) : -1;
                    boolean z6 = iL == -1 && cfVar4 != null;
                    if (e84Var != null) {
                        hy4 hy4Var4 = hy4Var3;
                        arrayList13 = arrayList21;
                        ArrayList arrayList24 = arrayList19;
                        ArrayList arrayList25 = arrayList2;
                        j = j3;
                        int i29 = i23;
                        if (z5) {
                            e84.b(e84Var, o84Var4, gr1Var, rg3Var, i5, i6, z);
                            c84[] c84VarArr3 = e84Var.a;
                            int length2 = c84VarArr3.length;
                            int i30 = 0;
                            while (i30 < length2) {
                                c84 c84Var = c84VarArr3[i30];
                                if (c84Var != null) {
                                    c84VarArr2 = c84VarArr3;
                                    i15 = length2;
                                    arrayList17 = arrayList25;
                                    hy4Var2 = hy4Var4;
                                    if (!lx3.b(c84Var.l, 9223372034707292159L)) {
                                        c84Var.l = lx3.d(c84Var.l, j);
                                    }
                                } else {
                                    arrayList17 = arrayList25;
                                    hy4Var2 = hy4Var4;
                                    c84VarArr2 = c84VarArr3;
                                    i15 = length2;
                                }
                                i30++;
                                c84VarArr3 = c84VarArr2;
                                length2 = i15;
                                arrayList25 = arrayList17;
                                hy4Var4 = hy4Var2;
                            }
                            arrayList15 = arrayList25;
                            hy4Var = hy4Var4;
                            if (z6) {
                                c84[] c84VarArr4 = e84Var.a;
                                int length3 = c84VarArr4.length;
                                int i31 = 0;
                                while (i31 < length3) {
                                    c84 c84Var2 = c84VarArr4[i31];
                                    if (c84Var2 != null) {
                                        arrayList16 = arrayList24;
                                        if (c84Var2.b()) {
                                            arrayList16.remove(c84Var2);
                                            gf2 gf2Var = (gf2) this.k;
                                            if (gf2Var != null) {
                                                df9.h(gf2Var);
                                            }
                                        }
                                        c84Var2.a();
                                    } else {
                                        arrayList16 = arrayList24;
                                    }
                                    i31++;
                                    arrayList24 = arrayList16;
                                }
                            }
                            arrayList14 = arrayList24;
                            g(o84Var4, false);
                        } else {
                            arrayList15 = arrayList25;
                            hy4Var = hy4Var4;
                            arrayList14 = arrayList24;
                        }
                        i14 = i29;
                        break;
                    }
                    e84 e84Var2 = new e84(this);
                    hy4 hy4Var5 = hy4Var3;
                    arrayList13 = arrayList21;
                    ArrayList arrayList26 = arrayList19;
                    ArrayList arrayList27 = arrayList2;
                    j = j3;
                    e84.b(e84Var2, o84Var4, gr1Var, rg3Var, i5, i6, z);
                    hy4Var5.m(o84Var4.getKey(), e84Var2);
                    if (o84Var4.getIndex() == iL || iL == -1) {
                        i16 = i23;
                        long jB = o84Var4.b(0);
                        c(o84Var4, (int) (z ? jB & 4294967295L : jB >> 32), e84Var2, z);
                        if (z6) {
                            for (c84 c84Var3 : e84Var2.a) {
                                if (c84Var3 != null) {
                                    c84Var3.a();
                                }
                            }
                        }
                    } else {
                        i16 = i23;
                        if (iL < i16) {
                            arrayList13.add(o84Var4);
                        } else {
                            arrayList27.add(o84Var4);
                        }
                    }
                    arrayList15 = arrayList27;
                    hy4Var = hy4Var5;
                    i14 = i16;
                    arrayList14 = arrayList26;
                    break;
                }
                i28++;
                size3 = i13;
                iy4Var2 = iy4Var2;
                i23 = i23;
                arrayList19 = arrayList19;
                i27 = i27;
                hy4Var3 = hy4Var3;
            }
            arrayList21 = arrayList13;
            cfVar4 = cfVar4;
            j3 = j;
            size3 = i13;
            arrayList2 = arrayList15;
            iy4Var2 = iy4Var2;
            arrayList18 = arrayList;
            i23 = i14;
            i27++;
            arrayList19 = arrayList14;
            hy4Var3 = hy4Var;
        }
        int i32 = i4;
        hy4 hy4Var6 = hy4Var3;
        cf cfVar5 = cfVar4;
        ArrayList arrayList28 = arrayList21;
        ArrayList arrayList29 = arrayList19;
        iy4 iy4Var3 = iy4Var2;
        ArrayList arrayList30 = arrayList2;
        int[] iArr = new int[i32];
        if (!z5 || cfVar5 == null) {
            arrayList5 = arrayList30;
            hy4Var6 = hy4Var6;
        } else {
            if (arrayList28.isEmpty()) {
                i12 = 0;
            } else {
                if (arrayList28.size() > 1) {
                    bf1.t(arrayList28, new f84(cfVar5, 2));
                }
                int size5 = arrayList28.size();
                for (int i33 = 0; i33 < size5; i33++) {
                    o84 o84Var5 = (o84) arrayList28.get(i33);
                    int iH = i5 - h(iArr, o84Var5, z);
                    Object objG = hy4Var6.g(o84Var5.getKey());
                    objG.getClass();
                    c(o84Var5, iH, (e84) objG, z);
                    g(o84Var5, false);
                }
                i12 = 0;
                bt.t(0, 0, 6, iArr);
            }
            if (arrayList30.isEmpty()) {
                arrayList5 = arrayList30;
            } else {
                if (arrayList30.size() > 1) {
                    arrayList5 = arrayList30;
                    bf1.t(arrayList5, new f84(cfVar5, i12));
                } else {
                    arrayList5 = arrayList30;
                }
                int size6 = arrayList5.size();
                for (int i34 = 0; i34 < size6; i34++) {
                    o84 o84Var6 = (o84) arrayList5.get(i34);
                    int iH2 = (h(iArr, o84Var6, z) + i6) - pa9.c(o84Var6, z);
                    Object objG2 = hy4Var6.g(o84Var6.getKey());
                    objG2.getClass();
                    c(o84Var6, iH2, (e84) objG2, z);
                    g(o84Var6, false);
                }
                bt.t(0, 0, 6, iArr);
            }
        }
        iy4 iy4Var4 = iy4Var3;
        Object[] objArr4 = iy4Var4.b;
        long[] jArr4 = iy4Var4.a;
        int length4 = jArr4.length - 2;
        if (length4 >= 0) {
            int i35 = 0;
            while (true) {
                long j5 = jArr4[i35];
                iy4Var = iy4Var4;
                ArrayList arrayList31 = arrayList5;
                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i36 = 8 - ((~(i35 - length4)) >>> 31);
                    long j6 = j5;
                    int i37 = 0;
                    ?? r20 = z4;
                    while (i37 < i36) {
                        if ((j6 & 255) < 128) {
                            Object obj = objArr4[(i35 << 3) + i37];
                            e84 e84Var3 = (e84) hy4Var6.g(obj);
                            if (e84Var3 == null) {
                                arrayList11 = arrayList28;
                                cfVar5 = cfVar5;
                                i10 = i36;
                                objArr2 = objArr4;
                                jArr2 = jArr4;
                                i11 = i37;
                                arrayList3 = arrayList3;
                                arrayList4 = arrayList4;
                                arrayList31 = arrayList31;
                                arrayList12 = arrayList29;
                                length4 = length4;
                            } else {
                                arrayList11 = arrayList28;
                                int iL2 = cfVar.l(obj);
                                i10 = i36;
                                int iMin = Math.min(i32, e84Var3.e);
                                e84Var3.e = iMin;
                                e84Var3.d = Math.min(i32 - iMin, e84Var3.d);
                                if (iL2 == -1) {
                                    c84[] c84VarArr5 = e84Var3.a;
                                    int length5 = c84VarArr5.length;
                                    int i38 = 0;
                                    boolean z7 = false;
                                    int i39 = 0;
                                    ?? r21 = r20;
                                    while (i38 < length5) {
                                        int i40 = i38;
                                        c84 c84Var4 = c84VarArr5[i40];
                                        int i41 = i39 + 1;
                                        if (c84Var4 != null) {
                                            if (c84Var4.b()) {
                                                c84VarArr = c84VarArr5;
                                                length5 = length5;
                                                objArr4 = objArr4;
                                                i37 = i37;
                                                r13 = r21;
                                            } else {
                                                c84VarArr = c84VarArr5;
                                                if (((Boolean) c84Var4.k.getValue()).booleanValue()) {
                                                    c84Var4.c();
                                                    e84Var3.a[i39] = r21;
                                                    arrayList29.remove(c84Var4);
                                                    gf2 gf2Var2 = (gf2) this.k;
                                                    if (gf2Var2 != null) {
                                                        df9.h(gf2Var2);
                                                    }
                                                } else {
                                                    tg3 tg3Var = c84Var4.o;
                                                    if (tg3Var != null) {
                                                        d03 d03Var = c84Var4.f;
                                                        if (c84Var4.b() || d03Var == null) {
                                                            r13 = r21;
                                                        } else {
                                                            c84Var4.e(true);
                                                            gr1 gr1Var2 = c84Var4.a;
                                                            cz1 cz1Var = new cz1(c84Var4, d03Var, tg3Var, (rp1) r21, 17);
                                                            c84Var4 = c84Var4;
                                                            ?? r14 = r21;
                                                            t7a.e(gr1Var2, r14, r14, cz1Var, 3);
                                                            r13 = r14;
                                                        }
                                                    } else {
                                                        r13 = r21;
                                                    }
                                                    if (c84Var4.b()) {
                                                        arrayList29.add(c84Var4);
                                                        gf2 gf2Var3 = (gf2) this.k;
                                                        r13 = r13;
                                                        if (gf2Var3 != null) {
                                                            df9.h(gf2Var3);
                                                            r13 = r13;
                                                        }
                                                    } else {
                                                        c84Var4.c();
                                                        e84Var3.a[i39] = r13;
                                                    }
                                                }
                                                i38 = i40 + 1;
                                                r21 = r13;
                                                length5 = length5;
                                                objArr4 = objArr4;
                                                i37 = i37;
                                                i39 = i41;
                                                c84VarArr5 = c84VarArr;
                                            }
                                            z7 = true;
                                            i38 = i40 + 1;
                                            r21 = r13;
                                            length5 = length5;
                                            objArr4 = objArr4;
                                            i37 = i37;
                                            i39 = i41;
                                            c84VarArr5 = c84VarArr;
                                        } else {
                                            c84VarArr = c84VarArr5;
                                        }
                                        length5 = length5;
                                        objArr4 = objArr4;
                                        i37 = i37;
                                        r13 = r21;
                                        i38 = i40 + 1;
                                        r21 = r13;
                                        length5 = length5;
                                        objArr4 = objArr4;
                                        i37 = i37;
                                        i39 = i41;
                                        c84VarArr5 = c84VarArr;
                                    }
                                    Object[] objArr5 = objArr4;
                                    i11 = i37;
                                    if (!z7) {
                                        f(obj);
                                    }
                                    jArr2 = jArr4;
                                    objArr2 = objArr5;
                                } else {
                                    Object[] objArr6 = objArr4;
                                    i11 = i37;
                                    in1 in1Var = e84Var3.b;
                                    in1Var.getClass();
                                    long[] jArr5 = jArr4;
                                    o84 o84VarT = p00Var.t(iL2, e84Var3.d, e84Var3.e, in1Var.a);
                                    o84VarT.g();
                                    c84[] c84VarArr6 = e84Var3.a;
                                    int length6 = c84VarArr6.length;
                                    int i42 = 0;
                                    while (true) {
                                        if (i42 < length6) {
                                            o84Var = o84VarT;
                                            c84 c84Var5 = c84VarArr6[i42];
                                            if (c84Var5 != null) {
                                                jArr2 = jArr5;
                                                if (((Boolean) c84Var5.h.getValue()).booleanValue()) {
                                                }
                                            } else {
                                                jArr2 = jArr5;
                                            }
                                            i42++;
                                            o84VarT = o84Var;
                                            jArr5 = jArr2;
                                        } else {
                                            o84Var = o84VarT;
                                            jArr2 = jArr5;
                                            if (cfVar5 != null && iL2 == cfVar5.l(obj)) {
                                                f(obj);
                                                objArr2 = objArr6;
                                            }
                                        }
                                        cfVar5 = cfVar5;
                                        length4 = length4;
                                        o84 o84Var7 = o84Var;
                                        objArr2 = objArr6;
                                        arrayList31 = arrayList31;
                                        i10 = i10;
                                        arrayList12 = arrayList29;
                                        e84Var3.a(o84Var7, gr1Var, rg3Var, i5, i6, e84Var3.c);
                                        if (iL2 < this.b) {
                                            arrayList4 = arrayList4;
                                            arrayList4.add(o84Var7);
                                            arrayList3 = arrayList3;
                                        } else {
                                            arrayList3 = arrayList3;
                                            arrayList4 = arrayList4;
                                            arrayList3.add(o84Var7);
                                        }
                                    }
                                }
                                arrayList12 = arrayList29;
                            }
                        } else {
                            arrayList11 = arrayList28;
                            cfVar5 = cfVar5;
                            i10 = i36;
                            objArr2 = objArr4;
                            jArr2 = jArr4;
                            i11 = i37;
                            arrayList3 = arrayList3;
                            arrayList4 = arrayList4;
                            arrayList31 = arrayList31;
                            arrayList12 = arrayList29;
                            length4 = length4;
                        }
                        j6 >>= 8;
                        arrayList3 = arrayList3;
                        arrayList4 = arrayList4;
                        length4 = length4;
                        objArr4 = objArr2;
                        jArr4 = jArr2;
                        cfVar5 = cfVar5;
                        arrayList29 = arrayList12;
                        arrayList28 = arrayList11;
                        r20 = 0;
                        i37 = i11 + 1;
                        arrayList31 = arrayList31;
                        i36 = i10;
                        i32 = i4;
                    }
                    cfVar2 = cfVar;
                    arrayList6 = arrayList28;
                    cfVar3 = cfVar5;
                    objArr = objArr4;
                    jArr = jArr4;
                    i9 = length4;
                    arrayList8 = arrayList3;
                    arrayList9 = arrayList4;
                    arrayList7 = arrayList31;
                    i7 = 3;
                    arrayList10 = arrayList29;
                    if (i36 != 8) {
                        break;
                    }
                } else {
                    cfVar2 = cfVar;
                    arrayList6 = arrayList28;
                    cfVar3 = cfVar5;
                    objArr = objArr4;
                    jArr = jArr4;
                    i9 = length4;
                    arrayList8 = arrayList3;
                    arrayList9 = arrayList4;
                    arrayList7 = arrayList31;
                    i7 = 3;
                    arrayList10 = arrayList29;
                }
                int i43 = i35;
                if (i43 == i9) {
                    break;
                }
                i35 = i43 + 1;
                i32 = i4;
                arrayList3 = arrayList8;
                arrayList4 = arrayList9;
                length4 = i9;
                objArr4 = objArr;
                arrayList5 = arrayList7;
                jArr4 = jArr;
                cfVar5 = cfVar3;
                arrayList29 = arrayList10;
                iy4Var4 = iy4Var;
                arrayList28 = arrayList6;
                z4 = false;
            }
        } else {
            cfVar2 = cfVar;
            arrayList6 = arrayList28;
            iy4Var = iy4Var4;
            arrayList7 = arrayList5;
            arrayList8 = arrayList3;
            arrayList9 = arrayList4;
            i7 = 3;
        }
        if (!arrayList9.isEmpty()) {
            if (arrayList9.size() > 1) {
                bf1.t(arrayList9, new f84(cfVar2, i7));
            }
            int size7 = arrayList9.size();
            for (int i44 = 0; i44 < size7; i44++) {
                o84 o84Var8 = (o84) arrayList9.get(i44);
                Object objG3 = hy4Var6.g(o84Var8.getKey());
                objG3.getClass();
                e84 e84Var4 = (e84) objG3;
                int iH3 = h(iArr, o84Var8, z);
                if (z2) {
                    long jB2 = ((o84) df1.F(arrayList)).b(0);
                    i8 = (int) (z ? jB2 & 4294967295L : jB2 >> 32);
                } else {
                    i8 = e84Var4.f;
                }
                o84Var8.j(i8 - iH3, e84Var4.c, i2, i3);
                if (z5) {
                    g(o84Var8, true);
                }
            }
            bt.t(0, 0, 6, iArr);
        }
        if (!arrayList8.isEmpty()) {
            int i45 = 1;
            if (arrayList8.size() > 1) {
                bf1.t(arrayList8, new f84(cfVar2, i45));
            }
            int size8 = arrayList8.size();
            for (int i46 = 0; i46 < size8; i46++) {
                o84 o84Var9 = (o84) arrayList8.get(i46);
                Object objG4 = hy4Var6.g(o84Var9.getKey());
                objG4.getClass();
                e84 e84Var5 = (e84) objG4;
                o84Var9.j((e84Var5.g - pa9.c(o84Var9, z)) + h(iArr, o84Var9, z), e84Var5.c, i2, i3);
                if (z5) {
                    g(o84Var9, true);
                }
            }
        }
        Collections.reverse(arrayList9);
        arrayList.addAll(0, arrayList9);
        arrayList.addAll(arrayList8);
        arrayList6.clear();
        arrayList7.clear();
        arrayList9.clear();
        arrayList8.clear();
        iy4Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0059 A[LOOP:0: B:7:0x0015->B:22:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005c A[EDGE_INSN: B:26:0x005c->B:23:0x005c BREAK  A[LOOP:0: B:7:0x0015->B:22:0x0059], SYNTHETIC] */
    public void e() {
        hy4 hy4Var = (hy4) this.c;
        if (hy4Var.j()) {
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
                                for (c84 c84Var : ((e84) objArr[(i << 3) + i3]).a) {
                                    if (c84Var != null) {
                                        c84Var.c();
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            hy4Var.a();
        }
    }

    public void f(Object obj) {
        e84 e84Var = (e84) ((hy4) this.c).k(obj);
        if (e84Var != null) {
            for (c84 c84Var : e84Var.a) {
                if (c84Var != null) {
                    c84Var.c();
                }
            }
        }
    }

    public void g(o84 o84Var, boolean z) {
        Object objG = ((hy4) this.c).g(o84Var.getKey());
        objG.getClass();
        c84[] c84VarArr = ((e84) objG).a;
        int length = c84VarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            c84 c84Var = c84VarArr[i];
            int i3 = i2 + 1;
            if (c84Var != null) {
                long jB = o84Var.b(i2);
                long j = c84Var.l;
                if (!lx3.b(j, 9223372034707292159L) && !lx3.b(j, jB)) {
                    long jC = lx3.c(jB, j);
                    d03 d03Var = c84Var.e;
                    if (d03Var != null) {
                        long jC2 = lx3.c(((lx3) c84Var.r.getValue()).a, jC);
                        c84Var.g(jC2);
                        c84Var.f(true);
                        c84Var.g = z;
                        t7a.e(c84Var.a, null, null, new r(c84Var, d03Var, jC2, (rp1) null, 1), 3);
                    }
                }
                c84Var.l = jB;
            }
            i++;
            i2 = i3;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                j30 j30VarC = wd5.c(this);
                j30VarC.n("defaultPort", String.valueOf(this.b));
                j30VarC.i((bm8) this.c, "proxyDetector");
                j30VarC.i((we8) this.d, "syncContext");
                j30VarC.i((hn8) this.e, "serviceConfigParser");
                j30VarC.i((IdentityHashMap) this.k, "customArgs");
                j30VarC.i((ScheduledExecutorService) this.f, "scheduledExecutorService");
                j30VarC.i((gh8) this.g, "channelLogger");
                j30VarC.i((Executor) this.h, "executor");
                j30VarC.i(null, "overrideAuthority");
                j30VarC.i((sd8) this.i, "metricRecorder");
                j30VarC.i((he8) this.j, "nameResolverRegistry");
                return j30VarC.toString();
            default:
                return super.toString();
        }
    }

    public g84() {
        long[] jArr = rb6.a;
        this.c = new hy4();
        iy4 iy4Var = sb6.a;
        this.e = new iy4();
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
    }
}
