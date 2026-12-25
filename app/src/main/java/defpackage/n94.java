package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n94 implements m84 {
    public final /* synthetic */ v94 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ wf5 c;
    public final /* synthetic */ x83 d;
    public final /* synthetic */ ms e;
    public final /* synthetic */ ks f;
    public final /* synthetic */ gr1 g;
    public final /* synthetic */ rg3 h;
    public final /* synthetic */ wd1 i;
    public final /* synthetic */ z20 j;
    public final /* synthetic */ a30 k;

    public n94(v94 v94Var, boolean z, wf5 wf5Var, r84 r84Var, ms msVar, ks ksVar, gr1 gr1Var, rg3 rg3Var, wd1 wd1Var, z20 z20Var, a30 a30Var) {
        this.a = v94Var;
        this.b = z;
        this.c = wf5Var;
        this.d = r84Var;
        this.e = msVar;
        this.f = ksVar;
        this.g = gr1Var;
        this.h = rg3Var;
        this.i = wd1Var;
        this.j = z20Var;
        this.k = a30Var;
    }

    /* JADX WARN: Code duplicated, block: B:300:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:391:0x086f  */
    @Override // defpackage.m84
    public final un4 a(n84 n84Var, long j) {
        float fB;
        v94 v94Var;
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        p94 p94Var;
        int i6;
        int i7;
        p94 p94Var2;
        int i8;
        List arrayList;
        ArrayList arrayList2;
        int i9;
        p94 p94Var3;
        k94 k94Var;
        int i10;
        int i11;
        g84 g84Var;
        gr1 gr1Var;
        boolean z;
        int i12;
        ArrayList arrayList3;
        float f;
        int i13;
        int iG;
        int iF;
        rs rsVar;
        int i14;
        int i15;
        boolean z2;
        List list;
        Integer numValueOf;
        List list2;
        o94 o94Var;
        n37 n37Var;
        int i16;
        kx4 kx4Var;
        long j3;
        o84 o84VarH;
        int i17;
        Object obj;
        int i18;
        int i19;
        int iC;
        int[] iArr;
        int i20;
        int i21;
        n37 n37Var2 = n84Var.V;
        v94 v94Var2 = this.a;
        v94Var2.t.getValue();
        boolean z3 = v94Var2.b || n37Var2.v();
        vd5 vd5Var = vd5.V;
        vd5 vd5Var2 = vd5.U;
        boolean z4 = this.b;
        x58.a(j, z4 ? vd5Var2 : vd5Var);
        wf5 wf5Var = this.c;
        int iW = z4 ? n37Var2.W(wf5Var.b(n37Var2.getLayoutDirection())) : n37Var2.W(ze9.g(wf5Var, n37Var2.getLayoutDirection()));
        int iW2 = z4 ? n37Var2.W(wf5Var.c(n37Var2.getLayoutDirection())) : n37Var2.W(ze9.f(wf5Var, n37Var2.getLayoutDirection()));
        int iW3 = n37Var2.W(wf5Var.d());
        int iW4 = n37Var2.W(wf5Var.a()) + iW3;
        int i22 = iW + iW2;
        int i23 = z4 ? iW4 : i22;
        if (z4) {
            iW2 = iW3;
        } else if (!z4) {
            iW2 = iW;
        }
        int i24 = i23 - iW2;
        long jI = jn1.i(-i22, -iW4, j);
        k94 k94Var2 = (k94) this.d.c();
        q74 q74Var = k94Var2.c;
        int iH = in1.h(jI);
        int iG2 = in1.g(jI);
        q74Var.a.i(iH);
        q74Var.b.i(iG2);
        ks ksVar = this.f;
        ms msVar = this.e;
        if (z4) {
            if (msVar == null) {
                throw j33.d("null verticalArrangement when isVertical == true");
            }
            fB = msVar.b();
        } else {
            if (ksVar == null) {
                throw j33.d("null horizontalAlignment when isVertical == false");
            }
            fB = ksVar.b();
        }
        int iW5 = n37Var2.W(fB);
        int iA = k94Var2.a();
        int iG3 = z4 ? in1.g(j) - iW4 : in1.h(j) - i22;
        m94 m94Var = new m94(jI, this.b, k94Var2, n84Var, iA, iW5, this.j, this.k, iW2, i24, (((long) iW) << 32) | (((long) iW3) & 4294967295L), this.a);
        int i25 = iW2;
        dw6 dw6VarD = x4a.d();
        Integer numValueOf2 = null;
        z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
        dw6 dw6VarE = x4a.e(dw6VarD);
        try {
            int iH2 = v94Var2.h();
            jh jhVar = v94Var2.e;
            int iA2 = g9a.a(iH2, k94Var2, jhVar.d);
            if (iH2 != iA2) {
                ((gi5) jhVar.b).i(iA2);
                ((p84) jhVar.e).b(iH2);
            }
            int i26 = v94Var2.i();
            x4a.g(dw6VarD, dw6VarE, z83VarE);
            kx4 kx4VarF = w8a.f(k94Var2, v94Var2.s, v94Var2.p);
            float fFloatValue = (n37Var2.v() || !z3) ? v94Var2.h : ((Number) ((bm) v94Var2.x.W).V.getValue()).floatValue();
            g84 g84Var2 = v94Var2.o;
            boolean zV = n37Var2.v();
            oy4 oy4Var = v94Var2.w;
            boolean z5 = v94Var2.i;
            if (i25 < 0) {
                yv3.a("invalid beforeContentPadding");
            }
            if (r2 < 0) {
                yv3.a("invalid afterContentPadding");
            }
            lr2 lr2Var = lr2.U;
            float f2 = fFloatValue;
            k94 k94Var3 = m94Var.c;
            int i27 = iA2;
            boolean z6 = this.b;
            int i28 = i26;
            gr1 gr1Var2 = this.g;
            rg3 rg3Var = this.h;
            lr2 lr2Var2 = lr2Var;
            kr2 kr2Var = kr2.U;
            if (iA <= 0) {
                int iJ = in1.j(jI);
                int i29 = in1.i(jI);
                g84Var2.d(0, iJ, i29, new ArrayList(), k94Var3.d, m94Var, z6, zV, 1, z3, 0, 0, gr1Var2, rg3Var);
                if (!zV) {
                    long jB = g84Var2.b();
                    if (!tx3.a(jB, 0L)) {
                        iJ = jn1.g((int) (jB >> 32), jI);
                        i29 = jn1.f((int) (jB & 4294967295L), jI);
                    }
                }
                n37Var = n37Var2;
                v94Var = v94Var2;
                o94Var = new o94(null, 0, false, 0.0f, n37Var2.p0(jn1.g(iJ + i22, j), jn1.f(i29 + iW4, j), lr2Var2, new an3(14)), 0.0f, false, gr1Var2, n84Var, m94Var.e, 0, kr2Var, -i25, iG3 + r2, 0, z6 ? vd5Var2 : vd5Var, i24, iW5);
            } else {
                v94Var = v94Var2;
                if (i27 >= iA) {
                    i27 = iA - 1;
                    i28 = 0;
                }
                int iRound = Math.round(f2);
                int i30 = i28 - iRound;
                if (i27 == 0 && i30 < 0) {
                    iRound += i30;
                    i30 = 0;
                }
                rs rsVar2 = new rs();
                int i31 = -i25;
                int i32 = i31 + (iW5 < 0 ? iW5 : 0);
                int i33 = i30 + i32;
                int i34 = i31;
                int iM = i33;
                int iMax = 0;
                while (true) {
                    j2 = m94Var.e;
                    if (iM >= 0 || i27 <= 0) {
                        break;
                    }
                    i27--;
                    p94 p94VarH = m94Var.H(i27, j2);
                    rsVar2.add(0, p94VarH);
                    iMax = Math.max(iMax, p94VarH.u);
                    iM += p94VarH.m();
                }
                if (iM < i32) {
                    iRound -= i32 - iM;
                    iM = i32;
                }
                int i35 = iRound;
                int i36 = iM - i32;
                int i37 = iG3 + r2;
                int i38 = i37 >= 0 ? i37 : 0;
                int i39 = iMax;
                int iM2 = -i36;
                int iM3 = i36;
                int i40 = i27;
                int i41 = 0;
                boolean z7 = false;
                while (i41 < rsVar2.W) {
                    if (iM2 >= i38) {
                        rsVar2.c(i41);
                        z7 = true;
                    } else {
                        i40++;
                        int iM4 = ((p94) rsVar2.get(i41)).m() + iM2;
                        i41++;
                        iM2 = iM4;
                    }
                }
                int iMax2 = i39;
                int i42 = i40;
                while (i42 < iA && (iM2 < i38 || iM2 <= 0 || rsVar2.isEmpty())) {
                    int i43 = i38;
                    p94 p94VarH2 = m94Var.H(i42, j2);
                    iM2 = p94VarH2.m() + iM2;
                    if (iM2 <= i32) {
                        i21 = i32;
                        if (i42 != iA - 1) {
                            iM3 -= p94VarH2.m();
                            i27 = i42 + 1;
                            z7 = true;
                        }
                        i42++;
                        i38 = i43;
                        i32 = i21;
                    } else {
                        i21 = i32;
                    }
                    int iMax3 = Math.max(iMax2, p94VarH2.u);
                    rsVar2.addLast(p94VarH2);
                    iMax2 = iMax3;
                    i42++;
                    i38 = i43;
                    i32 = i21;
                }
                if (iM2 < iG3) {
                    int i44 = iG3 - iM2;
                    int i45 = iM2 + i44;
                    int iM5 = iM3 - i44;
                    while (iM5 < i25 && i27 > 0) {
                        i27--;
                        int i46 = i25;
                        p94 p94VarH3 = m94Var.H(i27, j2);
                        rsVar2.add(0, p94VarH3);
                        iMax2 = Math.max(iMax2, p94VarH3.u);
                        iM5 = p94VarH3.m() + iM5;
                        i25 = i46;
                    }
                    i = i25;
                    int i47 = iM5;
                    i2 = i35;
                    int i48 = i2 + i44;
                    if (i47 < 0) {
                        i48 += i47;
                        i45 += i47;
                        i3 = 0;
                    } else {
                        i3 = i47;
                    }
                    i4 = i45;
                    i5 = i48;
                } else {
                    i = i25;
                    i2 = i35;
                    iMax2 = iMax2;
                    i3 = iM3;
                    i4 = iM2;
                    i5 = i2;
                }
                int i49 = iMax2;
                int i50 = i42;
                float f3 = (Integer.signum(Math.round(f2)) != Integer.signum(i5) || Math.abs(Math.round(f2)) < Math.abs(i5)) ? f2 : i5;
                float f4 = f2 - f3;
                float f5 = 0.0f;
                if (zV && i5 > i2 && f4 <= 0.0f) {
                    f5 = (i5 - i2) + f4;
                }
                float f6 = f5;
                if (i3 < 0) {
                    yv3.a("negative currentFirstItemScrollOffset");
                }
                int i51 = -i3;
                p94 p94Var4 = (p94) rsVar2.first();
                if (i > 0 || iW5 < 0) {
                    int iB = rsVar2.b();
                    int i52 = 0;
                    while (true) {
                        if (i52 < iB) {
                            p94Var = p94Var4;
                            int iM6 = ((p94) rsVar2.get(i52)).m();
                            if (i3 != 0 && iM6 <= i3) {
                                i6 = iA;
                                i7 = 1;
                                if (i52 == rsVar2.b() - 1) {
                                    break;
                                }
                                i3 -= iM6;
                                i52++;
                                p94Var4 = (p94) rsVar2.get(i52);
                                iA = i6;
                            }
                        } else {
                            p94Var = p94Var4;
                        }
                        i6 = iA;
                        i7 = 1;
                        break;
                    }
                    p94Var2 = p94Var;
                } else {
                    p94Var2 = p94Var4;
                    i6 = iA;
                    i7 = 1;
                }
                int i53 = i3;
                int iMax4 = Math.max(0, i27);
                int i54 = i27 - 1;
                List arrayList4 = null;
                if (iMax4 <= i54) {
                    while (true) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(m94Var.H(i54, j2));
                        if (i54 == iMax4) {
                            break;
                        }
                        i54--;
                    }
                }
                int[] iArr2 = kx4VarF.a;
                for (int i55 = kx4VarF.b - 1; -1 < i55; i55--) {
                    int i56 = iArr2[i55];
                    if (i56 < iMax4) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(m94Var.H(i56, j2));
                    }
                }
                if (arrayList4 == null) {
                    arrayList4 = kr2Var;
                }
                int size = arrayList4.size();
                int iMax5 = i49;
                for (int i57 = 0; i57 < size; i57++) {
                    iMax5 = Math.max(iMax5, ((p94) arrayList4.get(i57)).u);
                }
                int iMin = Math.min(((p94) df1.P(rsVar2)).a, i6 - 1);
                int i58 = ((p94) df1.P(rsVar2)).a + 1;
                if (i58 <= iMin) {
                    arrayList = null;
                    while (true) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        i8 = iMax5;
                        arrayList.add(m94Var.H(i58, j2));
                        if (i58 == iMin) {
                            break;
                        }
                        i58++;
                        iMax5 = i8;
                    }
                } else {
                    i8 = iMax5;
                    arrayList = null;
                }
                if (arrayList != null && ((p94) df1.P(arrayList)).a > iMin) {
                    iMin = ((p94) df1.P(arrayList)).a;
                }
                int[] iArr3 = kx4VarF.a;
                int i59 = kx4VarF.b;
                int i60 = 0;
                while (i60 < i59) {
                    int[] iArr4 = iArr3;
                    int i61 = iArr4[i60];
                    if (i61 > iMin) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(m94Var.H(i61, j2));
                    }
                    i60++;
                    iArr3 = iArr4;
                }
                if (arrayList == null) {
                    arrayList = kr2Var;
                }
                int size2 = arrayList.size();
                int iMax6 = i8;
                for (int i62 = 0; i62 < size2; i62++) {
                    iMax6 = Math.max(iMax6, ((p94) arrayList.get(i62)).u);
                }
                int i63 = (oz3.d(p94Var2, rsVar2.first()) && arrayList4.isEmpty() && arrayList.isEmpty()) ? i7 : 0;
                long j4 = j2;
                p94 p94Var5 = p94Var2;
                int iG4 = jn1.g(z6 ? iMax6 : i4, jI);
                if (z6) {
                    iMax6 = i4;
                }
                int iF2 = jn1.f(iMax6, jI);
                int i64 = z6 ? iF2 : iG4;
                long j5 = jI;
                int i65 = i4 < Math.min(i64, iG3) ? i7 : 0;
                if (i65 != 0 && i51 != 0) {
                    yv3.c("non-zero itemsScrollOffset");
                }
                int i66 = i65;
                ArrayList arrayList5 = new ArrayList(arrayList.size() + arrayList4.size() + rsVar2.b());
                if (i66 != 0) {
                    if (!arrayList4.isEmpty() || !arrayList.isEmpty()) {
                        yv3.a("no extra items");
                    }
                    int iB2 = rsVar2.b();
                    int[] iArr5 = new int[iB2];
                    int i67 = 0;
                    while (i67 < iB2) {
                        iArr5[i67] = ((p94) rsVar2.get(i67)).p;
                        i67++;
                        arrayList5 = arrayList5;
                    }
                    ArrayList arrayList6 = arrayList5;
                    int[] iArr6 = new int[iB2];
                    if (z6) {
                        if (msVar == null) {
                            throw j33.d("null verticalArrangement when isVertical == true");
                        }
                        msVar.m(n84Var, i64, iArr5, iArr6);
                        p94Var3 = p94Var5;
                        i9 = iF2;
                        iArr = iArr6;
                        i20 = 0;
                    } else {
                        if (ksVar == null) {
                            throw j33.d("null horizontalArrangement when isVertical == false");
                        }
                        iArr = iArr6;
                        i9 = iF2;
                        p94Var3 = p94Var5;
                        i20 = 0;
                        ksVar.k(n84Var, i64, iArr5, d64.U, iArr);
                    }
                    ox3 ox3VarY = bt.y(iArr);
                    int i68 = ox3VarY.V;
                    int i69 = ox3VarY.W;
                    if ((i69 > 0 && i68 >= 0) || (i69 < 0 && i68 <= 0)) {
                        int i70 = i20;
                        while (true) {
                            int i71 = iArr[i70];
                            p94 p94Var6 = (p94) rsVar2.get(i70);
                            p94Var6.o(i71, iG4, i9);
                            arrayList6.add(p94Var6);
                            if (i70 == i68) {
                                break;
                            }
                            i70 += i69;
                        }
                    }
                    arrayList2 = arrayList6;
                } else {
                    arrayList2 = arrayList5;
                    i9 = iF2;
                    p94Var3 = p94Var5;
                    lr2Var2 = lr2Var2;
                    j5 = j5;
                    j4 = j4;
                    i63 = i63;
                    int size3 = arrayList4.size();
                    int iM7 = i51;
                    for (int i72 = 0; i72 < size3; i72++) {
                        p94 p94Var7 = (p94) arrayList4.get(i72);
                        iM7 -= p94Var7.m();
                        p94Var7.o(iM7, iG4, i9);
                        arrayList2.add(p94Var7);
                    }
                    int iB3 = rsVar2.b();
                    int iM8 = i51;
                    for (int i73 = 0; i73 < iB3; i73++) {
                        p94 p94Var8 = (p94) rsVar2.get(i73);
                        p94Var8.o(iM8, iG4, i9);
                        arrayList2.add(p94Var8);
                        iM8 += p94Var8.m();
                    }
                    int size4 = arrayList.size();
                    for (int i74 = 0; i74 < size4; i74++) {
                        p94 p94Var9 = (p94) arrayList.get(i74);
                        p94Var9.o(iM8, iG4, i9);
                        arrayList2.add(p94Var9);
                        iM8 += p94Var9.m();
                    }
                }
                if (z5) {
                    k94Var = k94Var3;
                    i10 = i4;
                    i11 = iG4;
                    g84Var = g84Var2;
                    gr1Var = gr1Var2;
                    z = z6;
                    i12 = i53;
                    arrayList3 = arrayList2;
                } else {
                    int i75 = (int) f3;
                    cf cfVar = k94Var3.d;
                    g84Var = g84Var2;
                    k94Var = k94Var3;
                    int i76 = i4;
                    i11 = iG4;
                    int i77 = i9;
                    gr1Var = gr1Var2;
                    i12 = i53;
                    arrayList3 = arrayList2;
                    g84Var.d(i75, i11, i77, arrayList3, cfVar, m94Var, z6, zV, 1, z3, i12, i76, gr1Var, rg3Var);
                    i9 = i77;
                    z = z6;
                    i10 = i76;
                }
                if (zV) {
                    f = f3;
                    i13 = i10;
                    iG = i11;
                    iF = i9;
                } else {
                    long jB2 = g84Var.b();
                    if (tx3.a(jB2, 0L)) {
                        f = f3;
                        i13 = i10;
                        iG = i11;
                        iF = i9;
                    } else {
                        int i78 = z ? i9 : i11;
                        long j6 = j5;
                        iG = jn1.g(Math.max(i11, (int) (jB2 >> 32)), j6);
                        f = f3;
                        i13 = i10;
                        iF = jn1.f(Math.max(i9, (int) (jB2 & 4294967295L)), j6);
                        int i79 = z ? iF : iG;
                        if (i79 != i78) {
                            int size5 = arrayList3.size();
                            for (int i80 = 0; i80 < size5; i80++) {
                                p94 p94Var10 = (p94) arrayList3.get(i80);
                                p94Var10.w = i79;
                                p94Var10.y = p94Var10.h + i79;
                            }
                        }
                    }
                }
                p94 p94Var11 = (p94) rsVar2.i();
                int i81 = p94Var11 != null ? p94Var11.a : 0;
                p94 p94Var12 = (p94) rsVar2.k();
                int i82 = p94Var12 != null ? p94Var12.a : 0;
                k94Var.b.getClass();
                kx4 kx4Var2 = ix3.a;
                if (this.i == null || arrayList3.isEmpty() || (i16 = kx4Var2.b) == 0) {
                    rsVar = rsVar2;
                    i14 = i34;
                    i15 = iG;
                    z2 = false;
                    list = kr2Var;
                } else {
                    if (i82 - i81 < 0 || i16 == 0) {
                        kx4Var = kx4Var2;
                    } else {
                        ox3 ox3VarI = xu9.i(0, i16);
                        int i83 = ox3VarI.U;
                        int i84 = ox3VarI.V;
                        if (i83 <= i84) {
                            iC = -1;
                            while (kx4Var2.c(i83) <= i81) {
                                iC = kx4Var2.c(i83);
                                if (i83 == i84) {
                                    break;
                                }
                                i83++;
                            }
                            i19 = -1;
                        } else {
                            i19 = -1;
                            iC = -1;
                        }
                        if (iC == i19) {
                            kx4Var = ix3.a;
                        } else {
                            kx4Var = new kx4(i7);
                            kx4Var.a(iC);
                        }
                    }
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList(arrayList3.size());
                    int size6 = arrayList3.size();
                    int i85 = 0;
                    while (i85 < size6) {
                        Object obj2 = arrayList3.get(i85);
                        rs rsVar3 = rsVar2;
                        int index = ((o84) obj2).getIndex();
                        int i86 = size6;
                        int[] iArr7 = kx4Var2.a;
                        int i87 = kx4Var2.b;
                        kx4 kx4Var3 = kx4Var2;
                        int i88 = 0;
                        while (i88 < i87) {
                            int i89 = i88;
                            if (iArr7[i89] == index) {
                                arrayList8.add(obj2);
                                break;
                            }
                            i88 = i89 + 1;
                        }
                        i85++;
                        size6 = i86;
                        rsVar2 = rsVar3;
                        kx4Var2 = kx4Var3;
                    }
                    rsVar = rsVar2;
                    int[] iArr8 = kx4Var.a;
                    int i90 = kx4Var.b;
                    int i91 = 0;
                    while (i91 < i90) {
                        int i92 = iArr8[i91];
                        int size7 = arrayList3.size();
                        int[] iArr9 = iArr8;
                        int i93 = 0;
                        int i94 = 0;
                        while (true) {
                            if (i93 >= size7) {
                                i94 = -1;
                                break;
                            }
                            Object obj3 = arrayList3.get(i93);
                            int i95 = i93 + 1;
                            if (((o84) obj3).getIndex() == i92) {
                                break;
                            }
                            i94++;
                            i93 = i95;
                        }
                        if (i94 == -1) {
                            j3 = j4;
                            o84VarH = m94Var.H(i92, j3);
                        } else {
                            j3 = j4;
                            o84VarH = (o84) arrayList3.remove(i94);
                        }
                        long j7 = j3;
                        o84 o84Var = o84VarH;
                        int iC2 = pa9.c(o84Var, z);
                        if (i94 == -1) {
                            iG = iG;
                            i17 = Integer.MIN_VALUE;
                        } else {
                            long jB3 = o84Var.b(0);
                            i17 = (int) (z ? jB3 & 4294967295L : jB3 >> 32);
                        }
                        int size8 = arrayList8.size();
                        int i96 = i90;
                        int i97 = 0;
                        while (true) {
                            if (i97 >= size8) {
                                obj = null;
                                break;
                            }
                            obj = arrayList8.get(i97);
                            int i98 = size8;
                            if (((o84) obj).getIndex() != i92) {
                                break;
                            }
                            i97++;
                            size8 = i98;
                        }
                        o84 o84Var2 = (o84) obj;
                        if (o84Var2 != null) {
                            long jB4 = o84Var2.b(0);
                            i18 = (int) (z ? jB4 & 4294967295L : jB4 >> 32);
                        } else {
                            i18 = Integer.MIN_VALUE;
                        }
                        int iMax7 = i17 == Integer.MIN_VALUE ? i34 : Math.max(i34, i17);
                        if (i18 != Integer.MIN_VALUE) {
                            iMax7 = Math.min(iMax7, i18 - iC2);
                        }
                        o84Var.g();
                        o84Var.j(iMax7, 0, iG, iF);
                        arrayList7.add(o84Var);
                        i91++;
                        i34 = i34;
                        iG = iG;
                        iArr8 = iArr9;
                        i90 = i96;
                        j4 = j7;
                    }
                    i14 = i34;
                    i15 = iG;
                    z2 = false;
                    list = arrayList7;
                }
                if (i63 != 0) {
                    p94 p94Var13 = (p94) df1.H(arrayList3);
                    if (p94Var13 != null) {
                        numValueOf = Integer.valueOf(p94Var13.a);
                    } else {
                        numValueOf = null;
                    }
                } else {
                    p94 p94Var14 = (p94) rsVar.i();
                    if (p94Var14 != null) {
                        numValueOf = Integer.valueOf(p94Var14.a);
                    } else {
                        numValueOf = null;
                    }
                }
                if (i63 != 0) {
                    p94 p94Var15 = (p94) df1.Q(arrayList3);
                    if (p94Var15 != null) {
                        numValueOf2 = Integer.valueOf(p94Var15.a);
                    }
                } else {
                    p94 p94Var16 = (p94) rsVar.k();
                    if (p94Var16 != null) {
                        numValueOf2 = Integer.valueOf(p94Var16.a);
                    }
                }
                int i99 = i6;
                List list3 = list;
                boolean z8 = (i50 < i99 || i13 > iG3) ? true : z2;
                un4 un4VarP0 = n37Var2.p0(jn1.g(i15 + i22, j), jn1.f(iF + iW4, j), lr2Var2, new wg(1, oy4Var, arrayList3, list, zV));
                int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
                if (arrayList3.isEmpty()) {
                    list2 = kr2Var;
                } else {
                    ArrayList arrayList9 = new ArrayList(list3);
                    int size9 = arrayList3.size();
                    for (int i100 = 0; i100 < size9; i100++) {
                        o84 o84Var3 = (o84) arrayList3.get(i100);
                        int index2 = o84Var3.getIndex();
                        if (iIntValue <= index2 && index2 <= iIntValue2) {
                            arrayList9.add(o84Var3);
                        }
                    }
                    bf1.t(arrayList9, pa9.a);
                    list2 = arrayList9;
                }
                if (z) {
                    vd5Var = vd5Var2;
                }
                int size10 = list3.size();
                int i101 = 0;
                for (int i102 = 0; i102 < size10; i102++) {
                    i101 += ((p94) list3.get(i102)).p;
                }
                n37Var = n37Var2;
                o94Var = new o94(p94Var3, i12, z8, f, un4VarP0, f6, z7, gr1Var, n84Var, m94Var.e, i101, list2, i14, i37, i99, vd5Var, r2, iW5);
            }
            v94 v94Var3 = v94Var;
            v94Var3.g(o94Var, n37Var.v(), false);
            q92 q92Var = v94Var3.a;
            return o94Var;
        } catch (Throwable th) {
            x4a.g(dw6VarD, dw6VarE, z83VarE);
            throw th;
        }
    }
}
