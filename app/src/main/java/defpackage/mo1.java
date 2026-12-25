package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mo1 {
    public static final ds1 a = ds1.R("ty", "d");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:124:0x01de  */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:445:0x076e A[LOOP:1: B:443:0x0768->B:445:0x076e, LOOP_END] */
    public static lo1 a(z24 z24Var, ji4 ji4Var) {
        String strG;
        lo1 hb1Var;
        lo1 yo6Var;
        lo1 ap6Var;
        lo1 pf3Var;
        int i;
        int i2;
        z24Var.h();
        int iF = 2;
        while (true) {
            if (!z24Var.y()) {
                strG = null;
                break;
            }
            int iR = z24Var.R(a);
            if (iR == 0) {
                strG = z24Var.G();
                break;
            }
            if (iR != 1) {
                z24Var.T();
                z24Var.U();
            } else {
                iF = z24Var.F();
            }
        }
        if (strG == null) {
            return null;
        }
        boolean z = false;
        boolean z2 = false;
        int i3 = 0;
        int i4 = 3;
        switch (strG) {
            case "el":
                ds1 ds1Var = ib1.a;
                boolean z3 = iF == 3;
                boolean z4 = false;
                String strG2 = null;
                uj ujVarB = null;
                mj mjVarG = null;
                while (z24Var.y()) {
                    int iR2 = z24Var.R(ib1.a);
                    if (iR2 == 0) {
                        strG2 = z24Var.G();
                    } else if (iR2 == 1) {
                        ujVarB = pj.b(z24Var, ji4Var);
                    } else if (iR2 == 2) {
                        mjVarG = r2a.g(z24Var, ji4Var);
                    } else if (iR2 == 3) {
                        z4 = z24Var.z();
                    } else if (iR2 != 4) {
                        z24Var.T();
                        z24Var.U();
                    } else {
                        z3 = z24Var.F() == 3;
                    }
                }
                hb1Var = new hb1(strG2, ujVarB, mjVarG, z3, z4);
                yo6Var = hb1Var;
                while (z24Var.y()) {
                    z24Var.U();
                }
                z24Var.r();
                return yo6Var;
            case "fl":
                ds1 ds1Var2 = zo6.a;
                int iF2 = 1;
                boolean z5 = false;
                boolean z6 = false;
                mj mjVar = null;
                String strG3 = null;
                mj mjVarC = null;
                while (z24Var.y()) {
                    int iR3 = z24Var.R(zo6.a);
                    if (iR3 == 0) {
                        strG3 = z24Var.G();
                    } else if (iR3 == 1) {
                        mjVarC = r2a.c(z24Var, ji4Var);
                    } else if (iR3 == 2) {
                        mjVar = r2a.f(z24Var, ji4Var);
                    } else if (iR3 == 3) {
                        z5 = z24Var.z();
                    } else if (iR3 == 4) {
                        iF2 = z24Var.F();
                    } else if (iR3 != 5) {
                        z24Var.T();
                        z24Var.U();
                    } else {
                        z6 = z24Var.z();
                    }
                }
                if (mjVar == null) {
                    mjVar = new mj(2, Collections.singletonList(new l44(100)));
                }
                yo6Var = new yo6(strG3, z5, iF2 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, mjVarC, mjVar, z6);
                while (z24Var.y()) {
                    z24Var.U();
                }
                z24Var.r();
                return yo6Var;
            case "gf":
                ds1 ds1Var3 = nf3.a;
                Path.FillType fillType = Path.FillType.WINDING;
                int i5 = 0;
                boolean z7 = false;
                mj mjVar2 = null;
                String strG4 = null;
                mj mjVarE = null;
                mj mjVarG2 = null;
                mj mjVarG3 = null;
                while (z24Var.y()) {
                    switch (z24Var.R(nf3.a)) {
                        case 0:
                            strG4 = z24Var.G();
                            break;
                        case 1:
                            z24Var.h();
                            int iF3 = -1;
                            while (z24Var.y()) {
                                int iR4 = z24Var.R(nf3.b);
                                if (iR4 == 0) {
                                    iF3 = z24Var.F();
                                } else if (iR4 != 1) {
                                    z24Var.T();
                                    z24Var.U();
                                } else {
                                    mjVarE = r2a.e(z24Var, ji4Var, iF3);
                                }
                            }
                            z24Var.r();
                            break;
                        case 2:
                            mjVar2 = r2a.f(z24Var, ji4Var);
                            break;
                        case 3:
                            i5 = z24Var.F() != 1 ? 2 : 1;
                            break;
                        case 4:
                            mjVarG2 = r2a.g(z24Var, ji4Var);
                            break;
                        case 5:
                            mjVarG3 = r2a.g(z24Var, ji4Var);
                            break;
                        case 6:
                            fillType = z24Var.F() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        case 7:
                            z7 = z24Var.z();
                            break;
                        default:
                            z24Var.T();
                            z24Var.U();
                            break;
                    }
                }
                if (mjVar2 == null) {
                    mjVar2 = new mj(2, Collections.singletonList(new l44(100)));
                }
                yo6Var = new lf3(strG4, i5, fillType, mjVarE, mjVar2, mjVarG2, mjVarG3, z7);
                while (z24Var.y()) {
                    z24Var.U();
                }
                z24Var.r();
                return yo6Var;
            case "gr":
                ds1 ds1Var4 = bp6.a;
                ArrayList arrayList = new ArrayList();
                String strG5 = null;
                while (z24Var.y()) {
                    int iR5 = z24Var.R(bp6.a);
                    if (iR5 == 0) {
                        strG5 = z24Var.G();
                    } else if (iR5 == 1) {
                        z = z24Var.z();
                    } else if (iR5 != 2) {
                        z24Var.U();
                    } else {
                        z24Var.g();
                        while (z24Var.y()) {
                            lo1 lo1VarA = a(z24Var, ji4Var);
                            if (lo1VarA != null) {
                                arrayList.add(lo1VarA);
                            }
                        }
                        z24Var.m();
                    }
                }
                ap6Var = new ap6(strG5, arrayList, z);
                yo6Var = ap6Var;
                while (z24Var.y()) {
                    z24Var.U();
                }
                z24Var.r();
                return yo6Var;
            case "gs":
                ds1 ds1Var5 = rf3.a;
                ArrayList arrayList2 = new ArrayList();
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                boolean z8 = false;
                mj mjVar3 = null;
                String strG6 = null;
                mj mjVarE2 = null;
                mj mjVarG4 = null;
                mj mjVarG5 = null;
                nj njVarD = null;
                nj njVar = null;
                float fE = 0.0f;
                while (z24Var.y()) {
                    switch (z24Var.R(rf3.a)) {
                        case 0:
                            strG6 = z24Var.G();
                            break;
                        case 1:
                            z24Var.h();
                            int iF4 = -1;
                            while (z24Var.y()) {
                                int iR6 = z24Var.R(rf3.b);
                                if (iR6 == 0) {
                                    iF4 = z24Var.F();
                                } else if (iR6 != 1) {
                                    z24Var.T();
                                    z24Var.U();
                                } else {
                                    mjVarE2 = r2a.e(z24Var, ji4Var, iF4);
                                }
                            }
                            z24Var.r();
                            break;
                        case 2:
                            mjVar3 = r2a.f(z24Var, ji4Var);
                            break;
                        case 3:
                            i6 = z24Var.F() != 1 ? 2 : 1;
                            break;
                        case 4:
                            mjVarG4 = r2a.g(z24Var, ji4Var);
                            break;
                        case 5:
                            mjVarG5 = r2a.g(z24Var, ji4Var);
                            break;
                        case 6:
                            njVarD = r2a.d(z24Var, ji4Var, true);
                            break;
                        case 7:
                            i7 = uq1.E(3)[z24Var.F() - 1];
                            break;
                        case 8:
                            i8 = uq1.E(3)[z24Var.F() - 1];
                            break;
                        case 9:
                            fE = (float) z24Var.E();
                            break;
                        case 10:
                            z8 = z24Var.z();
                            break;
                        case 11:
                            z24Var.g();
                            while (z24Var.y()) {
                                z24Var.h();
                                String strG7 = null;
                                nj njVarD2 = null;
                                while (z24Var.y()) {
                                    int iR7 = z24Var.R(rf3.c);
                                    if (iR7 == 0) {
                                        strG7 = z24Var.G();
                                    } else if (iR7 != 1) {
                                        z24Var.T();
                                        z24Var.U();
                                    } else {
                                        njVarD2 = r2a.d(z24Var, ji4Var, true);
                                    }
                                }
                                z24Var.r();
                                if (strG7.equals("o")) {
                                    njVar = njVarD2;
                                } else if (strG7.equals("d") || strG7.equals("g")) {
                                    arrayList2.add(njVarD2);
                                }
                            }
                            z24Var.m();
                            if (arrayList2.size() == 1) {
                                arrayList2.add((nj) arrayList2.get(0));
                            }
                            break;
                        default:
                            z24Var.T();
                            z24Var.U();
                            break;
                    }
                }
                if (mjVar3 == null) {
                    mjVar3 = new mj(2, Collections.singletonList(new l44(100)));
                }
                pf3Var = new pf3(strG6, i6, mjVarE2, mjVar3, mjVarG4, mjVarG5, njVarD, i7, i8, fE, arrayList2, njVar, z8);
                yo6Var = pf3Var;
                while (z24Var.y()) {
                    z24Var.U();
                }
                z24Var.r();
                return yo6Var;
            case "mm":
                ds1 ds1Var6 = sq4.a;
                boolean z9 = false;
                String strG8 = null;
                while (z24Var.y()) {
                    int iR8 = z24Var.R(sq4.a);
                    if (iR8 == 0) {
                        strG8 = z24Var.G();
                    } else if (iR8 == 1) {
                        int iF5 = z24Var.F();
                        if (iF5 != 1) {
                            if (iF5 == 2) {
                                i3 = 2;
                            } else if (iF5 == 3) {
                                i3 = 3;
                            } else if (iF5 == 4) {
                                i3 = 4;
                            } else if (iF5 == 5) {
                                i3 = 5;
                            }
                        }
                        i3 = 1;
                    } else if (iR8 != 2) {
                        z24Var.T();
                        z24Var.U();
                    } else {
                        z9 = z24Var.z();
                    }
                }
                qq4 qq4Var = new qq4(i3, strG8, z9);
                ji4Var.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                yo6Var = qq4Var;
                while (z24Var.y()) {
                    z24Var.U();
                }
                z24Var.r();
                return yo6Var;
            case "rc":
                ds1 ds1Var7 = c26.a;
                boolean z10 = false;
                String strG9 = null;
                uj ujVarB2 = null;
                mj mjVarG6 = null;
                nj njVarD3 = null;
                while (z24Var.y()) {
                    int iR9 = z24Var.R(c26.a);
                    if (iR9 == 0) {
                        strG9 = z24Var.G();
                    } else if (iR9 == 1) {
                        ujVarB2 = pj.b(z24Var, ji4Var);
                    } else if (iR9 == 2) {
                        mjVarG6 = r2a.g(z24Var, ji4Var);
                    } else if (iR9 == 3) {
                        njVarD3 = r2a.d(z24Var, ji4Var, true);
                    } else if (iR9 != 4) {
                        z24Var.U();
                    } else {
                        z10 = z24Var.z();
                    }
                }
                pf3Var = new b26(strG9, ujVarB2, mjVarG6, njVarD3, z10);
                yo6Var = pf3Var;
                while (z24Var.y()) {
                    z24Var.U();
                }
                z24Var.r();
                return yo6Var;
            case "rd":
                ds1 ds1Var8 = x86.a;
                String strG10 = null;
                nj njVarD4 = null;
                while (z24Var.y()) {
                    int iR10 = z24Var.R(x86.a);
                    if (iR10 == 0) {
                        strG10 = z24Var.G();
                    } else if (iR10 == 1) {
                        njVarD4 = r2a.d(z24Var, ji4Var, true);
                    } else if (iR10 != 2) {
                        z24Var.U();
                    } else {
                        z2 = z24Var.z();
                    }
                }
                yo6Var = z2 ? null : new v86(strG10, njVarD4);
                while (z24Var.y()) {
                    z24Var.U();
                }
                z24Var.r();
                return yo6Var;
            case "rp":
                ds1 ds1Var9 = f46.a;
                boolean z11 = false;
                String strG11 = null;
                nj njVarD5 = null;
                nj njVarD6 = null;
                sj sjVarC = null;
                while (z24Var.y()) {
                    int iR11 = z24Var.R(f46.a);
                    if (iR11 == 0) {
                        strG11 = z24Var.G();
                    } else if (iR11 == 1) {
                        njVarD5 = r2a.d(z24Var, ji4Var, false);
                    } else if (iR11 == 2) {
                        njVarD6 = r2a.d(z24Var, ji4Var, false);
                    } else if (iR11 == 3) {
                        sjVarC = tj.c(z24Var, ji4Var);
                    } else if (iR11 != 4) {
                        z24Var.U();
                    } else {
                        z11 = z24Var.z();
                    }
                }
                pf3Var = new b26(strG11, njVarD5, njVarD6, sjVarC, z11);
                yo6Var = pf3Var;
                while (z24Var.y()) {
                    z24Var.U();
                }
                z24Var.r();
                return yo6Var;
            case "sh":
                ds1 ds1Var10 = mp6.a;
                int iF6 = 0;
                boolean z12 = false;
                mj mjVar4 = null;
                String strG12 = null;
                while (z24Var.y()) {
                    int iR12 = z24Var.R(mp6.a);
                    if (iR12 == 0) {
                        strG12 = z24Var.G();
                    } else if (iR12 == 1) {
                        iF6 = z24Var.F();
                    } else if (iR12 == 2) {
                        mjVar4 = new mj(5, o44.a(z24Var, ji4Var, pq7.b(), wo6.U, false));
                    } else if (iR12 != 3) {
                        z24Var.U();
                    } else {
                        z12 = z24Var.z();
                    }
                }
                ap6Var = new lp6(strG12, iF6, mjVar4, z12);
                yo6Var = ap6Var;
                while (z24Var.y()) {
                    z24Var.U();
                }
                z24Var.r();
                return yo6Var;
            case "sr":
                ds1 ds1Var11 = zq5.a;
                boolean z13 = iF == 3;
                int i9 = 0;
                boolean z14 = false;
                String strG13 = null;
                nj njVarD7 = null;
                uj ujVarB3 = null;
                nj njVarD8 = null;
                nj njVarD9 = null;
                nj njVarD10 = null;
                nj njVarD11 = null;
                nj njVarD12 = null;
                while (z24Var.y()) {
                    switch (z24Var.R(zq5.a)) {
                        case 0:
                            strG13 = z24Var.G();
                            break;
                        case 1:
                            int iF7 = z24Var.F();
                            int[] iArrE = uq1.E(2);
                            int length = iArrE.length;
                            int i10 = 0;
                            while (true) {
                                if (i10 >= length) {
                                    i9 = 0;
                                }
                                int i11 = iArrE[i10];
                                if (i11 == 1) {
                                    i = 1;
                                } else {
                                    if (i11 != 2) {
                                        throw null;
                                    }
                                    i = 2;
                                }
                                if (i == iF7) {
                                    i9 = i11;
                                }
                                i10++;
                                break;
                                break;
                            }
                            break;
                        case 2:
                            njVarD7 = r2a.d(z24Var, ji4Var, false);
                            break;
                        case 3:
                            ujVarB3 = pj.b(z24Var, ji4Var);
                            break;
                        case 4:
                            njVarD8 = r2a.d(z24Var, ji4Var, false);
                            break;
                        case 5:
                            njVarD10 = r2a.d(z24Var, ji4Var, true);
                            break;
                        case 6:
                            njVarD12 = r2a.d(z24Var, ji4Var, false);
                            break;
                        case 7:
                            njVarD9 = r2a.d(z24Var, ji4Var, true);
                            break;
                        case 8:
                            njVarD11 = r2a.d(z24Var, ji4Var, false);
                            break;
                        case 9:
                            z14 = z24Var.z();
                            break;
                        case 10:
                            z13 = z24Var.F() == 3;
                            break;
                        default:
                            z24Var.T();
                            z24Var.U();
                            break;
                    }
                }
                pf3Var = new yq5(strG13, i9, njVarD7, ujVarB3, njVarD8, njVarD9, njVarD10, njVarD11, njVarD12, z14, z13);
                yo6Var = pf3Var;
                while (z24Var.y()) {
                    z24Var.U();
                }
                z24Var.r();
                return yo6Var;
            case "st":
                ds1 ds1Var12 = op6.a;
                ArrayList arrayList3 = new ArrayList();
                int i12 = 0;
                int i13 = 0;
                boolean z15 = false;
                mj mjVar5 = null;
                String strG14 = null;
                nj njVar2 = null;
                mj mjVarC2 = null;
                nj njVarD13 = null;
                float fE2 = 0.0f;
                while (z24Var.y()) {
                    switch (z24Var.R(op6.a)) {
                        case 0:
                            strG14 = z24Var.G();
                            continue;
                        case 1:
                            mjVarC2 = r2a.c(z24Var, ji4Var);
                            continue;
                        case 2:
                            njVarD13 = r2a.d(z24Var, ji4Var, true);
                            continue;
                        case 3:
                            mjVar5 = r2a.f(z24Var, ji4Var);
                            continue;
                        case 4:
                            i12 = uq1.E(i4)[z24Var.F() - 1];
                            continue;
                        case 5:
                            i13 = uq1.E(i4)[z24Var.F() - 1];
                            continue;
                        case 6:
                            i2 = i4;
                            fE2 = (float) z24Var.E();
                            break;
                        case 7:
                            z15 = z24Var.z();
                            continue;
                        case 8:
                            z24Var.g();
                            while (z24Var.y()) {
                                z24Var.h();
                                nj njVarD14 = null;
                                String strG15 = null;
                                while (z24Var.y()) {
                                    int i14 = i4;
                                    int iR13 = z24Var.R(op6.b);
                                    if (iR13 == 0) {
                                        strG15 = z24Var.G();
                                    } else if (iR13 != 1) {
                                        z24Var.T();
                                        z24Var.U();
                                    } else {
                                        njVarD14 = r2a.d(z24Var, ji4Var, true);
                                    }
                                    i4 = i14;
                                }
                                int i15 = i4;
                                z24Var.r();
                                strG15.getClass();
                                switch (strG15) {
                                    case "d":
                                    case "g":
                                        arrayList3.add(njVarD14);
                                        break;
                                    case "o":
                                        njVar2 = njVarD14;
                                        break;
                                }
                                i4 = i15;
                            }
                            i2 = i4;
                            z24Var.m();
                            if (arrayList3.size() == 1) {
                                arrayList3.add((nj) arrayList3.get(0));
                            }
                            break;
                        default:
                            z24Var.U();
                            continue;
                    }
                    i4 = i2;
                }
                if (mjVar5 == null) {
                    mjVar5 = new mj(2, Collections.singletonList(new l44(100)));
                }
                yo6Var = new np6(strG14, njVar2, arrayList3, mjVarC2, mjVar5, njVarD13, i12 == 0 ? 1 : i12, i13 == 0 ? 1 : i13, fE2, z15);
                while (z24Var.y()) {
                    z24Var.U();
                }
                z24Var.r();
                return yo6Var;
            case "tm":
                ds1 ds1Var13 = rp6.a;
                int i16 = 0;
                boolean z16 = false;
                String strG16 = null;
                nj njVarD15 = null;
                nj njVarD16 = null;
                nj njVarD17 = null;
                while (z24Var.y()) {
                    int iR14 = z24Var.R(rp6.a);
                    if (iR14 == 0) {
                        njVarD15 = r2a.d(z24Var, ji4Var, false);
                    } else if (iR14 == 1) {
                        njVarD16 = r2a.d(z24Var, ji4Var, false);
                    } else if (iR14 == 2) {
                        njVarD17 = r2a.d(z24Var, ji4Var, false);
                    } else if (iR14 == 3) {
                        strG16 = z24Var.G();
                    } else if (iR14 == 4) {
                        int iF8 = z24Var.F();
                        if (iF8 == 1) {
                            i16 = 1;
                        } else {
                            if (iF8 != 2) {
                                ev2.o(kq5.n("Unknown trim path type ", iF8));
                                return null;
                            }
                            i16 = 2;
                        }
                    } else if (iR14 != 5) {
                        z24Var.U();
                    } else {
                        z16 = z24Var.z();
                    }
                }
                hb1Var = new qp6(strG16, i16, njVarD15, njVarD16, njVarD17, z16);
                yo6Var = hb1Var;
                while (z24Var.y()) {
                    z24Var.U();
                }
                z24Var.r();
                return yo6Var;
            case "tr":
                yo6Var = tj.c(z24Var, ji4Var);
                while (z24Var.y()) {
                    z24Var.U();
                }
                z24Var.r();
                return yo6Var;
            default:
                dg4.a("Unknown shape type ".concat(strG));
                while (z24Var.y()) {
                    z24Var.U();
                }
                z24Var.r();
                return yo6Var;
        }
    }
}
