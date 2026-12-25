package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s9a {
    public static qg0 a(qg0... qg0VarArr) {
        List listAsList = Arrays.asList(qg0VarArr);
        if (listAsList.isEmpty()) {
            return new sg0();
        }
        return listAsList.size() == 1 ? (qg0) listAsList.get(0) : new rg0(listAsList);
    }

    public static final int b(int[] iArr) {
        int length = iArr.length;
        int i = -1;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i2 < i4) {
                i = i3;
                i2 = i4;
            }
        }
        return i;
    }

    public static int c(int[] iArr) {
        int length = iArr.length;
        int i = -1;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (-2147483647 <= i4 && i4 < i2) {
                i = i3;
                i2 = i4;
            }
        }
        return i;
    }

    public static final boolean d(rb7 rb7Var, boolean z) {
        c64 c64VarC;
        hb4 hb4Var = rb7Var.d;
        if (hb4Var == null || (c64VarC = hb4Var.c()) == null) {
            return false;
        }
        x16 x16VarC = m1a.c(c64VarC);
        long jL = rb7Var.l(z);
        float f = x16VarC.a;
        float f2 = x16VarC.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jL >> 32));
        if (f > fIntBitsToFloat || fIntBitsToFloat > f2) {
            return false;
        }
        float f3 = x16VarC.b;
        float f4 = x16VarC.d;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jL & 4294967295L));
        return f3 <= fIntBitsToFloat2 && fIntBitsToFloat2 <= f4;
    }

    public static final int e(int[] iArr, long j) {
        int i = (int) (j & 4294967295L);
        int iMax = Integer.MIN_VALUE;
        for (int i2 = (int) (j >> 32); i2 < i; i2++) {
            iMax = Math.max(iMax, iArr[i2]);
        }
        return iMax;
    }

    /* JADX WARN: Code duplicated, block: B:271:0x053b  */
    /* JADX WARN: Code duplicated, block: B:280:0x0557 A[LOOP:22: B:279:0x0555->B:280:0x0557, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:283:0x0565  */
    /* JADX WARN: Code duplicated, block: B:285:0x0568  */
    /* JADX WARN: Code duplicated, block: B:287:0x0573  */
    /* JADX WARN: Code duplicated, block: B:289:0x058b  */
    /* JADX WARN: Code duplicated, block: B:290:0x058d  */
    /* JADX WARN: Code duplicated, block: B:301:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:303:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:305:0x05de  */
    /* JADX WARN: Code duplicated, block: B:307:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:309:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:311:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:315:0x061d  */
    /* JADX WARN: Code duplicated, block: B:325:0x0643  */
    /* JADX WARN: Code duplicated, block: B:327:0x0646  */
    /* JADX WARN: Code duplicated, block: B:329:0x0650  */
    /* JADX WARN: Code duplicated, block: B:330:0x0653  */
    /* JADX WARN: Code duplicated, block: B:332:0x0656 A[LOOP:26: B:326:0x0644->B:332:0x0656, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:336:0x0664  */
    /* JADX WARN: Code duplicated, block: B:341:0x0693  */
    /* JADX WARN: Code duplicated, block: B:342:0x0696  */
    /* JADX WARN: Code duplicated, block: B:345:0x069c A[LOOP:27: B:344:0x069a->B:345:0x069c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:349:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:353:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:355:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:356:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:358:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:365:0x070d  */
    /* JADX WARN: Code duplicated, block: B:367:0x0711  */
    /* JADX WARN: Code duplicated, block: B:371:0x0723 A[LOOP:31: B:370:0x0721->B:371:0x0723, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:373:0x0739 A[LOOP:29: B:348:0x06aa->B:373:0x0739, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:376:0x075f  */
    /* JADX WARN: Code duplicated, block: B:377:0x0762  */
    /* JADX WARN: Code duplicated, block: B:427:0x0834 A[LOOP:33: B:399:0x07bc->B:427:0x0834, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:428:0x083e  */
    /* JADX WARN: Code duplicated, block: B:431:0x084d  */
    /* JADX WARN: Code duplicated, block: B:433:0x0853  */
    /* JADX WARN: Code duplicated, block: B:434:0x0856 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:435:0x0858  */
    /* JADX WARN: Code duplicated, block: B:437:0x085f  */
    /* JADX WARN: Code duplicated, block: B:440:0x086e A[LOOP:36: B:436:0x085d->B:440:0x086e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:441:0x0873 A[PHI: r3
      0x0873: PHI (r3v50 int[]) = (r3v40 int[]), (r3v59 int[]) binds: [B:434:0x0856, B:634:0x0873] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:443:0x087e  */
    /* JADX WARN: Code duplicated, block: B:449:0x088e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:452:0x0893  */
    /* JADX WARN: Code duplicated, block: B:454:0x0899 A[LOOP:37: B:451:0x0891->B:454:0x0899, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:458:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:463:0x08c8  */
    /* JADX WARN: Code duplicated, block: B:466:0x08d9  */
    /* JADX WARN: Code duplicated, block: B:469:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:471:0x090d  */
    /* JADX WARN: Code duplicated, block: B:474:0x0918  */
    /* JADX WARN: Code duplicated, block: B:476:0x091b A[LOOP:38: B:472:0x0914->B:476:0x091b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:478:0x0921  */
    /* JADX WARN: Code duplicated, block: B:481:0x094e  */
    /* JADX WARN: Code duplicated, block: B:483:0x095c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:484:0x095e  */
    /* JADX WARN: Code duplicated, block: B:485:0x0960  */
    /* JADX WARN: Code duplicated, block: B:488:0x097b  */
    /* JADX WARN: Code duplicated, block: B:489:0x097e  */
    /* JADX WARN: Code duplicated, block: B:491:0x0982  */
    /* JADX WARN: Code duplicated, block: B:493:0x0989 A[LOOP:39: B:492:0x0987->B:493:0x0989, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:495:0x099e  */
    /* JADX WARN: Code duplicated, block: B:498:0x09a5  */
    /* JADX WARN: Code duplicated, block: B:501:0x09ac A[LOOP:40: B:497:0x09a3->B:501:0x09ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:504:0x09b5  */
    /* JADX WARN: Code duplicated, block: B:506:0x09bb A[LOOP:41: B:503:0x09b3->B:506:0x09bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:512:0x0a1b  */
    /* JADX WARN: Code duplicated, block: B:605:0x05b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x063d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x0659 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:612:0x06e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x0749 A[EDGE_INSN: B:613:0x0749->B:374:0x0749 BREAK  A[LOOP:28: B:347:0x06a9->B:615:0x06a9, LOOP_LABEL: LOOP:28: B:347:0x06a9->B:615:0x06a9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:0x06e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:621:0x06d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x0844 A[EDGE_INSN: B:628:0x0844->B:429:0x0844 BREAK  A[LOOP:33: B:399:0x07bc->B:427:0x0834], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:634:0x0873 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:635:0x089e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:636:0x0885 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x089e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x091e A[EDGE_INSN: B:638:0x091e->B:477:0x091e BREAK  A[LOOP:38: B:472:0x0914->B:476:0x091b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x09b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x09c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x09c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x09be A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final oa4 f(ka4 ka4Var, int i, int[] iArr, int[] iArr2, boolean z) {
        lr2 lr2Var;
        rs[] rsVarArr;
        boolean z2;
        int iB;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int[] iArr3;
        int i8;
        int i9;
        boolean z3;
        int[] iArr4;
        int i10;
        int i11;
        va4 va4Var;
        float fFloatValue;
        float f;
        float f2;
        float f3;
        int[] iArrCopyOf;
        int length;
        int i12;
        int i13;
        int[] iArr5;
        float f4;
        int i14;
        long j;
        int iG;
        int i15;
        int iG2;
        int i16;
        int i17;
        int i18;
        int iMin;
        int[] iArr6;
        int i19;
        int i20;
        int[] iArr7;
        List arrayList;
        int i21;
        long j2;
        fa4 fa4Var;
        List list;
        int i22;
        int i23;
        ArrayList arrayList2;
        int i24;
        va4 va4Var2;
        int[] iArr8;
        int iN;
        qa4 qa4Var;
        int i25;
        float f5;
        ArrayList arrayList3;
        int[] iArr9;
        int i26;
        List arrayList4;
        int i27;
        int i28;
        ArrayList arrayList5;
        g84 g84Var;
        float f6;
        int i29;
        ja4 ja4Var;
        cf cfVar;
        boolean z4;
        int i30;
        boolean zV;
        boolean z5;
        int i31;
        int length2;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int length3;
        int i37;
        boolean z6;
        int i38;
        long jB;
        int i39;
        int iG3;
        int iF;
        int i40;
        int size;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        int[] iArr10;
        cf cfVar2;
        int iN2;
        int length4;
        int i47;
        int size2;
        int i48;
        List list2;
        qa4 qa4Var2;
        int i49;
        int iMin2;
        List list3;
        Object obj;
        int i50;
        int i51;
        int i52;
        qa4 qa4Var3;
        int i53;
        int iE;
        int[] iArr11;
        int i54;
        int i55;
        int i56;
        int i57;
        int i58;
        int i59;
        qa4 qa4Var4;
        int i60;
        int i61;
        int iN3;
        int i62;
        qa4 qa4Var5;
        int i63;
        fa4 fa4Var2;
        int i64;
        rs rsVar;
        int iB2;
        int[] iArr12;
        int i65;
        int i66;
        float f7;
        int[] iArrK;
        int i67;
        int i68;
        int i69;
        int[] iArrK2;
        int[] iArrK3;
        ds1 ds1Var = ka4Var.d;
        kx4 kx4Var = ka4Var.b;
        int i70 = ka4Var.k;
        List list4 = ka4Var.o;
        int i71 = ka4Var.l;
        boolean z7 = ka4Var.f;
        va4 va4Var3 = ka4Var.a;
        int i72 = ka4Var.s;
        int i73 = ka4Var.h;
        ja4 ja4Var2 = ka4Var.q;
        int i74 = ka4Var.j;
        List list5 = list4;
        long j3 = ka4Var.e;
        cf cfVar3 = ka4Var.r;
        n84 n84Var = ka4Var.g;
        ds1 ds1Var2 = ds1Var;
        n37 n37Var = n84Var.V;
        n84 n84Var2 = n84Var;
        fa4 fa4Var3 = ka4Var.c;
        int iA = fa4Var3.a();
        long j4 = j3;
        lr2 lr2Var2 = lr2.U;
        List list6 = kr2.U;
        if (iA <= 0 || i72 == 0) {
            int iJ = in1.j(j4);
            int i75 = in1.i(j4);
            g84 g84Var2 = va4Var3.t;
            ArrayList arrayList6 = new ArrayList();
            ja4 ja4Var3 = ka4Var.q;
            g84Var2.d(0, iJ, i75, arrayList6, ja4Var3.d.c, ja4Var3, ka4Var.f, n37Var.v(), ka4Var.s, ka4Var.n, 0, 0, ka4Var.m, ka4Var.p);
            if (!n37Var.v()) {
                long jB2 = va4Var3.t.b();
                if (!tx3.a(jB2, 0L)) {
                    iJ = jn1.g((int) (jB2 >> 32), j4);
                    i75 = jn1.f((int) (jB2 & 4294967295L), j4);
                }
            }
            un4 un4VarP0 = n84Var2.p0(iJ, i75, lr2Var2, new an3(14));
            boolean z8 = ka4Var.f;
            long j5 = (((long) in1.j(j4)) << 32) | (((long) in1.i(j4)) & 4294967295L);
            int i76 = ka4Var.j;
            int i77 = ka4Var.k;
            return new oa4(iArr, iArr2, 0.0f, un4VarP0, 0.0f, false, z8, false, ka4Var.d, fa4Var3.b.b, n84Var2, iA, list6, j5, -i76, i77 + i73, i76, i77, ka4Var.l, ka4Var.m, false);
        }
        int[] iArrCopyOf2 = Arrays.copyOf(iArr, iArr.length);
        int[] iArrCopyOf3 = Arrays.copyOf(iArr2, iArr2.length);
        int length5 = iArrCopyOf2.length - 1;
        if (length5 >= 0) {
            while (true) {
                int i78 = length5 - 1;
                while (true) {
                    int i79 = iArrCopyOf2[length5];
                    if (i79 < iA && cfVar3.c(i79, length5)) {
                        break;
                    }
                    lr2 lr2Var3 = lr2Var2;
                    va4 va4Var4 = va4Var3;
                    iArrCopyOf2[length5] = cfVar3.h(iArrCopyOf2[length5], length5);
                    lr2Var2 = lr2Var3;
                    va4Var3 = va4Var4;
                }
                int i80 = iArrCopyOf2[length5];
                lr2Var = lr2Var2;
                if (i80 >= 0 && !fa4Var3.b.b.P(i80)) {
                    if (cfVar3.n(i80) == -2) {
                        int length6 = iArrCopyOf2.length;
                        int i81 = 0;
                        while (true) {
                            if (i81 >= length6) {
                                i81 = -1;
                                break;
                            }
                            int i82 = length6;
                            if (iArrCopyOf2[i81] == i80) {
                                break;
                            }
                            i81++;
                            length6 = i82;
                        }
                        int i83 = i81 + 1;
                        int i84 = i81;
                        if (i83 <= length5) {
                            while (true) {
                                if (iArrCopyOf2[i83] == i80) {
                                    iArrCopyOf2[i83] = cfVar3.h(i80, i83);
                                }
                                if (i83 == length5) {
                                    break;
                                }
                                i83++;
                            }
                        }
                        length5 = i84;
                    }
                    cfVar3.v(i80, length5);
                }
                if (i78 < 0) {
                    break;
                }
                length5 = i78;
                lr2Var2 = lr2Var;
                va4Var3 = va4Var3;
            }
        } else {
            lr2Var = lr2Var2;
            va4Var3 = va4Var3;
        }
        h(iArrCopyOf3, -i);
        rs[] rsVarArr2 = new rs[i72];
        for (int i85 = 0; i85 < i72; i85++) {
            rsVarArr2[i85] = new rs(16);
        }
        h(iArrCopyOf3, -i74);
        boolean z9 = false;
        loop5: while (true) {
            int length7 = iArrCopyOf2.length;
            int i86 = 0;
            while (true) {
                if (i86 >= length7) {
                    rsVarArr = rsVarArr2;
                    z2 = z9;
                    iB = -1;
                    break loop5;
                }
                int i87 = iArrCopyOf2[i86];
                rsVarArr = rsVarArr2;
                z2 = z9;
                if (iArrCopyOf3[i86] >= Math.max(-i71, 0) || i87 <= 0) {
                    i86++;
                    z9 = z2;
                    i72 = i72;
                    i73 = i73;
                    rsVarArr2 = rsVarArr;
                }
            }
            iB = b(iArrCopyOf2);
            int i88 = iArrCopyOf2[iB];
            int length8 = iArrCopyOf3.length;
            int i89 = 0;
            while (i89 < length8) {
                int i90 = length8;
                if (iArrCopyOf2[i89] != iArrCopyOf2[iB]) {
                    int i91 = iArrCopyOf3[i89];
                    int i92 = iArrCopyOf3[iB];
                    if (i91 < i92) {
                        iArrCopyOf3[i89] = i92;
                    }
                }
                i89++;
                length8 = i90;
            }
            int iH = cfVar3.h(i88, iB);
            if (iH < 0) {
                break;
            }
            long jA = ka4Var.a(fa4Var3, iH, iB);
            int i93 = i72;
            int i94 = (int) (jA & 4294967295L);
            int i95 = i73;
            int i96 = (int) (jA >> 32);
            int i97 = i94 - i96;
            cfVar3.v(iH, i97 != 1 ? -2 : i96);
            qa4 qa4VarH = ja4Var2.H(iH, jA);
            int iE2 = e(iArrCopyOf3, jA);
            int[] iArrK4 = i97 != 1 ? cfVar3.k(iH) : null;
            boolean z10 = z2;
            while (i96 < i94) {
                iArrCopyOf2[i96] = iH;
                int iN4 = qa4VarH.n() + iE2 + (iArrK4 == null ? 0 : iArrK4[i96]);
                iArrCopyOf3[i96] = iN4;
                if (i95 + iN4 <= 0) {
                    z10 = true;
                }
                i96++;
            }
            i72 = i93;
            z9 = z10;
            i73 = i95;
            rsVarArr2 = rsVarArr;
        }
        int i98 = i72;
        int i99 = i73;
        int i100 = -i74;
        int i101 = iArrCopyOf3[0];
        if (i101 < i100) {
            int i102 = i100 - i101;
            h(iArrCopyOf3, i102);
            i2 = i - i102;
        } else {
            i2 = i;
        }
        h(iArrCopyOf3, i74);
        int i103 = -1;
        if (iB == -1) {
            iB = bt.B(iArrCopyOf2, 0);
        }
        if (iB != -1 && g(iArrCopyOf2, ka4Var, iArrCopyOf3, iB) && z) {
            cfVar3.s();
            int length9 = iArrCopyOf2.length;
            int[] iArr13 = new int[length9];
            int i104 = 0;
            while (i104 < length9) {
                iArr13[i104] = i103;
                i104++;
                i103 = -1;
            }
            int length10 = iArrCopyOf3.length;
            int[] iArr14 = new int[length10];
            for (int i105 = 0; i105 < length10; i105++) {
                iArr14[i105] = iArrCopyOf3[iB];
            }
            return f(ka4Var, i2, iArr13, iArr14, false);
        }
        int[] iArrCopyOf4 = Arrays.copyOf(iArrCopyOf2, iArrCopyOf2.length);
        int length11 = iArrCopyOf3.length;
        int[] iArr15 = new int[length11];
        for (int i106 = 0; i106 < length11; i106++) {
            iArr15[i106] = -iArrCopyOf3[i106];
        }
        int i107 = i71 + i100;
        int i108 = i70 + i99;
        if (i108 < 0) {
            i108 = 0;
        }
        int i109 = i2;
        int iC = c(iArrCopyOf4);
        boolean z11 = z2;
        int i110 = i100;
        int i111 = 0;
        while (true) {
            iArrCopyOf2 = iArrCopyOf2;
            if (iC == -1) {
                i3 = i98;
                break;
            }
            i3 = i98;
            if (i111 >= i3) {
                break;
            }
            int i112 = i111;
            int i113 = iArrCopyOf4[iC];
            i74 = i74;
            int length12 = iArrCopyOf4.length;
            iArrCopyOf3 = iArrCopyOf3;
            i71 = i71;
            int i114 = Integer.MAX_VALUE;
            int i115 = 0;
            iC = -1;
            while (i115 < length12) {
                int i116 = i115;
                int i117 = i113 + 1;
                int i118 = length12;
                int i119 = iArrCopyOf4[i116];
                if (i117 <= i119 && i119 < i114) {
                    i114 = i119;
                    iC = i116;
                }
                i115 = i116 + 1;
                length12 = i118;
            }
            int i120 = i112 + 1;
            if (i113 >= 0) {
                int i121 = iA;
                long jA2 = ka4Var.a(fa4Var3, i113, iC);
                qa4 qa4VarH2 = ja4Var2.H(i113, jA2);
                ja4 ja4Var4 = ja4Var2;
                int i122 = (int) (jA2 & 4294967295L);
                fa4 fa4Var4 = fa4Var3;
                int i123 = (int) (jA2 >> 32);
                int i124 = i122 - i123;
                cfVar3.v(i113, i124 != 1 ? -2 : i123);
                int iE3 = e(iArr15, jA2);
                if (i124 != 1) {
                    iArrK3 = cfVar3.k(i113);
                    if (iArrK3 == null) {
                        iArrK3 = new int[i3];
                    }
                } else {
                    iArrK3 = null;
                }
                int i125 = i123;
                while (i125 < i122) {
                    if (iArrK3 != null) {
                        iArrK3[i125] = iE3 - iArr15[i125];
                    }
                    iArr15[i125] = qa4VarH2.n() + iE3;
                    iArrCopyOf4[i125] = i113;
                    int i126 = i125;
                    rsVarArr[i126].addLast(qa4VarH2);
                    i125 = i126 + 1;
                }
                if (iE3 < i107 && iArr15[i123] <= i107) {
                    qa4VarH2.l = false;
                    z11 = true;
                }
                if (i124 != 1) {
                    cfVar3.u(iArrK3, i113);
                    i98 = i3;
                    i111 = i98;
                } else {
                    i111 = i120;
                    i98 = i3;
                }
                ja4Var2 = ja4Var4;
                fa4Var3 = fa4Var4;
                iA = i121;
            } else {
                i111 = i120;
                i98 = i3;
            }
        }
        int[] iArr16 = iArrCopyOf3;
        int i127 = iA;
        int i128 = i71;
        ja4 ja4Var5 = ja4Var2;
        int i129 = i74;
        fa4 fa4Var5 = fa4Var3;
        loop15: while (true) {
            int i130 = 0;
            while (true) {
                if (i130 >= length11) {
                    for (int i131 = 0; i131 < i3; i131++) {
                        if (!rsVarArr[i131].isEmpty()) {
                            i4 = i127;
                            i5 = 1;
                            break loop15;
                        }
                    }
                    break;
                }
                int i132 = iArr15[i130];
                if (i132 < i108 || i132 <= 0) {
                    break;
                }
                i130++;
            }
            int iC2 = c(iArr15);
            i5 = 1;
            int iF2 = bt.F(iArrCopyOf4) + 1;
            i4 = i127;
            if (iF2 >= i4) {
                break;
            }
            int[] iArr17 = iArrCopyOf2;
            int i133 = length11;
            va4 va4Var5 = va4Var3;
            i127 = i4;
            int i134 = i108;
            long j6 = j4;
            ja4 ja4Var6 = ja4Var5;
            int i135 = i110;
            int[] iArr18 = iArr15;
            n84 n84Var3 = n84Var2;
            int i136 = i109;
            int[] iArr19 = iArrCopyOf4;
            lr2 lr2Var4 = lr2Var;
            ds1 ds1Var3 = ds1Var2;
            List list7 = list5;
            int[] iArr20 = iArr16;
            int i137 = i99;
            long jA3 = ka4Var.a(fa4Var5, iF2, iC2);
            int i138 = (int) (jA3 & 4294967295L);
            int i139 = (int) (jA3 >> 32);
            int i140 = i138 - i139;
            cfVar3.v(iF2, i140 != 1 ? -2 : i139);
            qa4 qa4VarH3 = ja4Var6.H(iF2, jA3);
            ja4Var5 = ja4Var6;
            int iE4 = e(iArr18, jA3);
            if (i140 != 1) {
                iArrK2 = cfVar3.k(iF2);
                if (iArrK2 == null) {
                    iArrK2 = new int[i3];
                }
            } else {
                iArrK2 = null;
            }
            int i141 = i139;
            while (i141 < i138) {
                if (iArrK2 != null) {
                    iArrK2[i141] = iE4 - iArr18[i141];
                }
                iArr19[i141] = iF2;
                iArr18[i141] = qa4VarH3.n() + iE4;
                rsVarArr[i141].addLast(qa4VarH3);
                i141++;
                i3 = i3;
            }
            int i142 = i3;
            cfVar3.u(iArrK2, iF2);
            if (iE4 < i107 && iArr18[i139] <= i107) {
                qa4VarH3.l = false;
            }
            va4Var3 = va4Var5;
            length11 = i133;
            iArrCopyOf2 = iArr17;
            i3 = i142;
            i110 = i135;
            i99 = i137;
            i108 = i134;
            j4 = j6;
            iArr16 = iArr20;
            list5 = list7;
            ds1Var2 = ds1Var3;
            lr2Var = lr2Var4;
            iArrCopyOf4 = iArr19;
            i109 = i136;
            n84Var2 = n84Var3;
            iArr15 = iArr18;
        }
        int i143 = 0;
        while (i143 < i3) {
            rs rsVar2 = rsVarArr[i143];
            while (rsVar2.b() > i5 && !((qa4) rsVar2.first()).l) {
                qa4 qa4Var6 = (qa4) rsVar2.removeFirst();
                int[] iArrK5 = qa4Var6.f != i5 ? cfVar3.k(qa4Var6.a) : null;
                iArr16[i143] = iArr16[i143] - (qa4Var6.n() + (iArrK5 == null ? 0 : iArrK5[i143]));
                i5 = 1;
            }
            qa4 qa4Var7 = (qa4) rsVar2.i();
            iArrCopyOf2[i143] = qa4Var7 != null ? qa4Var7.a : -1;
            i143++;
            i5 = 1;
        }
        int length13 = iArrCopyOf4.length;
        int i144 = 0;
        while (true) {
            if (i144 >= length13) {
                i6 = i128;
                break;
            }
            if (iArrCopyOf4[i144] == i4 - 1) {
                i6 = i128;
                h(iArr15, -i6);
                break;
            }
            i144++;
        }
        int i145 = 0;
        while (true) {
            if (i145 >= length11) {
                i7 = i99;
                int i146 = i7 - iArr15[b(iArr15)];
                iArr3 = iArr16;
                h(iArr3, -i146);
                h(iArr15, i146);
                boolean z12 = false;
                loop43: while (true) {
                    int length14 = iArr3.length;
                    int i147 = 0;
                    while (true) {
                        if (i147 >= length14) {
                            i8 = i146;
                            i9 = i129;
                            z3 = z12;
                            iArr4 = iArrCopyOf2;
                            break loop43;
                        }
                        int i148 = length14;
                        i11 = i129;
                        if (iArr3[i147] < i11) {
                            break;
                        }
                        i147++;
                        length14 = i148;
                        i4 = i4;
                        iArrCopyOf2 = iArrCopyOf2;
                        z12 = z12;
                        i129 = i11;
                        i109 = i109;
                    }
                    int iC3 = c(iArr3);
                    int iB3 = b(iArrCopyOf2);
                    i8 = i146;
                    if (iC3 != iB3) {
                        z3 = z12;
                        if (iArr3[iC3] == iArr3[iB3]) {
                            iC3 = iB3;
                        } else {
                            z3 = true;
                        }
                    } else {
                        z3 = z12;
                    }
                    int i149 = iArrCopyOf2[iC3];
                    if (i149 == -1) {
                        i149 = i4;
                    }
                    int iH2 = cfVar3.h(i149, iC3);
                    if (iH2 < 0) {
                        iArr4 = iArrCopyOf2;
                        if ((!z3 && !g(iArr4, ka4Var, iArr3, iC3)) || !z) {
                            i9 = i11;
                            break;
                        }
                        cfVar3.s();
                        int length15 = iArr4.length;
                        int[] iArr21 = new int[length15];
                        for (int i150 = 0; i150 < length15; i150++) {
                            iArr21[i150] = -1;
                        }
                        int length16 = iArr3.length;
                        int[] iArr22 = new int[length16];
                        for (int i151 = 0; i151 < length16; i151++) {
                            iArr22[i151] = iArr3[iC3];
                        }
                        return f(ka4Var, i109, iArr21, iArr22, false);
                    }
                    int i152 = i109;
                    int i153 = i6;
                    int i154 = i7;
                    int[] iArr23 = iArrCopyOf2;
                    int i155 = length11;
                    long jA4 = ka4Var.a(fa4Var5, iH2, iC3);
                    int i156 = i4;
                    int i157 = (int) (jA4 & 4294967295L);
                    int i158 = i108;
                    int i159 = (int) (jA4 >> 32);
                    int i160 = i157 - i159;
                    cfVar3.v(iH2, i160 != 1 ? -2 : i159);
                    ja4 ja4Var7 = ja4Var5;
                    qa4 qa4VarH4 = ja4Var7.H(iH2, jA4);
                    int iE5 = e(iArr3, jA4);
                    int[] iArrK6 = i160 != 1 ? cfVar3.k(iH2) : null;
                    while (i159 < i157) {
                        if (iArr3[i159] != iE5) {
                            z3 = true;
                        }
                        rsVarArr[i159].addFirst(qa4VarH4);
                        iArr23[i159] = iH2;
                        iArr3[i159] = qa4VarH4.n() + iE5 + (iArrK6 == null ? 0 : iArrK6[i159]);
                        i159++;
                    }
                    i146 = i8;
                    ja4Var5 = ja4Var7;
                    length11 = i155;
                    i7 = i154;
                    i6 = i153;
                    i4 = i156;
                    i108 = i158;
                    iArrCopyOf2 = iArr23;
                    z12 = z3;
                    i129 = i11;
                    i109 = i152;
                }
                if (!z3 || !z) {
                    i10 = i109 + i8;
                    int i161 = iArr3[c(iArr3)];
                    if (i161 >= 0) {
                        break;
                    }
                    i10 += i161;
                    h(iArr15, i161);
                    h(iArr3, -i161);
                    break;
                }
                cfVar3.s();
                return f(ka4Var, i109, iArr4, iArr3, false);
            }
            int i162 = i99;
            if (iArr15[i145] >= i162) {
                i10 = i109;
                i109 = i10;
                i4 = i4;
                i6 = i6;
                i108 = i108;
                iArr4 = iArrCopyOf2;
                i9 = i129;
                iArr3 = iArr16;
                ja4Var5 = ja4Var5;
                length11 = length11;
                i7 = i162;
                break;
            }
            i145++;
            i99 = i162;
        }
        if (!n37Var.v()) {
            va4Var = va4Var3;
            if (va4Var.a) {
                fFloatValue = ((Number) ((bm) va4Var.w.W).V.getValue()).floatValue();
            }
            if (Integer.signum(Math.round(fFloatValue)) == Integer.signum(i10) || Math.abs(Math.round(fFloatValue)) < Math.abs(i10)) {
                f = fFloatValue;
            } else {
                f = i10;
            }
            f2 = fFloatValue - f;
            f3 = 0.0f;
            if (n37Var.v() && i10 > i109 && f2 <= 0.0f) {
                f3 = (i10 - i109) + f2;
            }
            iArrCopyOf = Arrays.copyOf(iArr3, iArr3.length);
            length = iArrCopyOf.length;
            for (i12 = 0; i12 < length; i12++) {
                iArrCopyOf[i12] = -iArrCopyOf[i12];
            }
            i13 = i9;
            if (i13 > i6) {
                i64 = 0;
                while (i64 < i3) {
                    rsVar = rsVarArr[i64];
                    iB2 = rsVar.b();
                    iArr12 = iArr4;
                    i65 = 0;
                    while (true) {
                        if (i65 < iB2) {
                            i66 = i64;
                            f7 = f3;
                            break;
                        }
                        i66 = i64;
                        qa4 qa4Var8 = (qa4) rsVar.get(i65);
                        f7 = f3;
                        iArrK = cfVar3.k(qa4Var8.a);
                        int iN5 = qa4Var8.n();
                        if (iArrK == null) {
                            i67 = 0;
                        } else {
                            i67 = iArrK[i66];
                        }
                        i68 = iN5 + i67;
                        if (i65 == rsVar.size() - 1 || (i69 = iArr3[i66]) == 0 || i69 < i68) {
                            break;
                        }
                        iArr3[i66] = i69 - i68;
                        i65++;
                        iArr12[i66] = ((qa4) rsVar.get(i65)).a;
                        f3 = f7;
                        i64 = i66;
                    }
                    i64 = i66 + 1;
                    f3 = f7;
                    iArr4 = iArr12;
                }
            }
            iArr5 = iArr4;
            f4 = f3;
            i14 = i70 + i13;
            if (z7) {
                iG = in1.h(j4);
                j = j4;
            } else {
                j = j4;
                iG = jn1.g(bt.F(iArr15) + i14, j);
            }
            i15 = iG;
            if (z7) {
                iG2 = jn1.f(bt.F(iArr15) + i14, j);
            } else {
                iG2 = in1.g(j);
            }
            i16 = iG2;
            if (z7) {
                i17 = i16;
            } else {
                i17 = i15;
            }
            i18 = i7;
            iMin = i70 + (Math.min(i17, i18) - i13);
            int i163 = iArrCopyOf[0];
            iArr6 = kx4Var.a;
            i19 = kx4Var.b - 1;
            i20 = i163;
            iArr7 = iArr15;
            arrayList = null;
            while (-1 < i19) {
                i61 = iArr6[i19];
                int i164 = i19;
                iN3 = cfVar3.n(i61);
                int i165 = i18;
                if (iN3 != -2 || iN3 == -1) {
                    i62 = 0;
                    while (true) {
                        if (i62 >= i3) {
                            fa4Var2 = fa4Var5;
                            long jA5 = ka4Var.a(fa4Var2, i61, 0);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            List list8 = arrayList;
                            qa4 qa4VarH5 = ja4Var5.H(i61, jA5);
                            int iN6 = i20 - qa4VarH5.n();
                            qa4VarH5.o(iN6, 0, iMin);
                            list8.add(qa4VarH5);
                            arrayList = list8;
                            i20 = iN6;
                        } else {
                            qa4Var5 = (qa4) rsVarArr[i62].i();
                            if (qa4Var5 != null) {
                                i63 = qa4Var5.a;
                            } else {
                                i63 = -1;
                            }
                            if (i63 > i61) {
                                i62++;
                            } else {
                                fa4Var2 = fa4Var5;
                            }
                        }
                    }
                } else {
                    qa4 qa4Var9 = (qa4) rsVarArr[iN3].i();
                    if ((qa4Var9 != null ? qa4Var9.a : -1) > i61) {
                        fa4Var2 = fa4Var5;
                        long jA6 = ka4Var.a(fa4Var2, i61, 0);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        List list9 = arrayList;
                        qa4 qa4VarH6 = ja4Var5.H(i61, jA6);
                        int iN7 = i20 - qa4VarH6.n();
                        qa4VarH6.o(iN7, 0, iMin);
                        list9.add(qa4VarH6);
                        arrayList = list9;
                        i20 = iN7;
                    } else {
                        fa4Var2 = fa4Var5;
                    }
                }
                fa4Var5 = fa4Var2;
                i19 = i164 - 1;
                i18 = i165;
                j = j;
            }
            i21 = i18;
            j2 = j;
            fa4Var = fa4Var5;
            if (arrayList == null) {
                list = list6;
            } else {
                list = arrayList;
            }
            i23 = 0;
            for (i22 = 0; i22 < i3; i22++) {
                i23 += rsVarArr[i22].W;
            }
            arrayList2 = new ArrayList(i23);
            loop28: while (true) {
                i24 = 0;
                while (true) {
                    if (i24 < i3) {
                        break loop28;
                    }
                    if (!rsVarArr[i24].isEmpty()) {
                        break;
                    }
                    i24++;
                    ds1Var2 = ds1Var2;
                }
                iArr3 = iArr3;
                i50 = Integer.MAX_VALUE;
                i51 = -1;
                i52 = 0;
                while (i52 < i3) {
                    i59 = i52;
                    qa4Var4 = (qa4) rsVarArr[i52].i();
                    if (qa4Var4 != null) {
                        i60 = qa4Var4.a;
                    } else {
                        i60 = Integer.MAX_VALUE;
                    }
                    if (i50 > i60) {
                        i50 = i60;
                        i51 = i59;
                    }
                    i52 = i59 + 1;
                }
                qa4Var3 = (qa4) rsVarArr[i51].removeFirst();
                i53 = qa4Var3.e;
                if (i53 != i51) {
                    int i166 = i51;
                    va4 va4Var6 = va4Var;
                    List list10 = list;
                    long j7 = (((long) i53) << 32) | (((long) (qa4Var3.f + i53)) & 4294967295L);
                    iE = e(iArrCopyOf, j7);
                    ds1 ds1Var4 = ds1Var2;
                    iArr11 = iArrCopyOf;
                    i54 = ((int[]) ds1Var4.V)[i166];
                    i55 = i110;
                    if (qa4Var3.m + iE >= i55) {
                        i58 = i108;
                        if (iE <= i58) {
                            qa4Var3.o(iE, i54, iMin);
                            arrayList2.add(qa4Var3);
                        }
                        i108 = i58;
                    }
                    i110 = i55;
                    i57 = (int) (j7 & 4294967295L);
                    for (i56 = (int) (j7 >> 32); i56 < i57; i56++) {
                        iArr11[i56] = qa4Var3.n() + iE;
                    }
                    list = list10;
                    iArrCopyOf = iArr11;
                    va4Var = va4Var6;
                    ds1Var2 = ds1Var4;
                }
            }
            va4Var2 = va4Var;
            List list11 = list;
            iArr8 = iArr3;
            ds1 ds1Var5 = ds1Var2;
            iN = iArrCopyOf[0];
            qa4Var = (qa4) df1.Q(arrayList2);
            if (qa4Var != null) {
                i25 = qa4Var.a;
            } else {
                i25 = -1;
            }
            if (n37Var.v() || list5 == null || list5.isEmpty()) {
                f5 = f;
                cfVar3 = cfVar3;
                arrayList3 = null;
            } else {
                int size3 = list5.size() - 1;
                while (true) {
                    if (-1 >= size3) {
                        list2 = list5;
                        qa4Var2 = null;
                        break;
                    }
                    list2 = list5;
                    if (((qa4) list2.get(size3)).a > i25 && (size3 == 0 || ((qa4) list2.get(size3 - 1)).a <= i25)) {
                        qa4Var2 = (qa4) list2.get(size3);
                        break;
                    }
                    size3--;
                    list5 = list2;
                }
                qa4 qa4Var10 = (qa4) df1.P(list2);
                if (qa4Var2 != null && (i49 = qa4Var2.a) <= (iMin2 = Math.min(qa4Var10.a, i4 - 1))) {
                    arrayList3 = null;
                    while (true) {
                        if (arrayList3 != null) {
                            int size4 = arrayList3.size();
                            f5 = f;
                            int i167 = 0;
                            while (true) {
                                if (i167 < size4) {
                                    int i168 = i167;
                                    if (((qa4) arrayList3.get(i167)).a == i49) {
                                        list3 = list2;
                                    } else {
                                        i167 = i168 + 1;
                                    }
                                }
                                if (i49 != iMin2) {
                                    break;
                                }
                                i49++;
                                f = f5;
                                cfVar3 = cfVar3;
                                list2 = list3;
                            }
                        } else {
                            f5 = f;
                        }
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                        }
                        int size5 = list2.size();
                        int i169 = 0;
                        while (true) {
                            if (i169 >= size5) {
                                list3 = list2;
                                obj = null;
                                break;
                            }
                            obj = list2.get(i169);
                            list3 = list2;
                            if (((qa4) obj).a == i49) {
                                break;
                            }
                            i169++;
                            list2 = list3;
                        }
                        qa4 qa4Var11 = (qa4) obj;
                        int i170 = qa4Var11 != null ? qa4Var11.e : 0;
                        qa4 qa4VarH7 = ja4Var5.H(i49, ka4Var.a(fa4Var, i49, i170));
                        arrayList3.add(qa4VarH7);
                        int[] iArr24 = (int[]) ds1Var5.V;
                        qa4VarH7.o(iN, iArr24.length > i170 ? iArr24[i170] : 0, iMin);
                        iN = qa4VarH7.n() + iN;
                        if (i49 != iMin2) {
                            break;
                            break;
                        }
                        i49++;
                        f = f5;
                        cfVar3 = cfVar3;
                        list2 = list3;
                    }
                } else {
                    f5 = f;
                    cfVar3 = cfVar3;
                    arrayList3 = null;
                }
            }
            iArr9 = kx4Var.a;
            i26 = kx4Var.b;
            arrayList4 = null;
            i27 = 0;
            while (i27 < i26) {
                i45 = iArr9[i27];
                i46 = i4;
                if (i45 >= i46) {
                    iArr10 = iArr9;
                } else {
                    if (arrayList3 != null) {
                        size2 = arrayList3.size();
                        i48 = 0;
                        while (true) {
                            if (i48 < size2) {
                                iArr10 = iArr9;
                                if (((qa4) arrayList3.get(i48)).a == i45) {
                                    i48++;
                                    iArr9 = iArr10;
                                }
                            } else {
                                iArr10 = iArr9;
                                cfVar2 = cfVar3;
                                iN2 = cfVar2.n(i45);
                                if (iN2 != -2 || iN2 == -1) {
                                    length4 = iArrCopyOf4.length;
                                    i47 = 0;
                                    while (true) {
                                        if (i47 < length4) {
                                            cfVar3 = cfVar2;
                                            if (iArrCopyOf4[i47] < i45) {
                                                i47++;
                                                cfVar2 = cfVar3;
                                            }
                                        } else {
                                            cfVar3 = cfVar2;
                                            long jA7 = ka4Var.a(fa4Var, i45, 0);
                                            if (arrayList4 == null) {
                                                arrayList4 = new ArrayList();
                                            }
                                            qa4 qa4VarH8 = ja4Var5.H(i45, jA7);
                                            qa4VarH8.o(iN, 0, iMin);
                                            int iN8 = qa4VarH8.n() + iN;
                                            arrayList4.add(qa4VarH8);
                                            iN = iN8;
                                        }
                                    }
                                } else if (iArrCopyOf4[iN2] < i45) {
                                    cfVar3 = cfVar2;
                                    long jA8 = ka4Var.a(fa4Var, i45, 0);
                                    if (arrayList4 == null) {
                                        arrayList4 = new ArrayList();
                                    }
                                    qa4 qa4VarH9 = ja4Var5.H(i45, jA8);
                                    qa4VarH9.o(iN, 0, iMin);
                                    int iN9 = qa4VarH9.n() + iN;
                                    arrayList4.add(qa4VarH9);
                                    iN = iN9;
                                } else {
                                    cfVar3 = cfVar2;
                                }
                            }
                        }
                    } else {
                        iArr10 = iArr9;
                        cfVar2 = cfVar3;
                        iN2 = cfVar2.n(i45);
                        if (iN2 != -2) {
                        }
                        length4 = iArrCopyOf4.length;
                        i47 = 0;
                        while (true) {
                            if (i47 < length4) {
                                cfVar3 = cfVar2;
                                if (iArrCopyOf4[i47] < i45) {
                                    i47++;
                                    cfVar2 = cfVar3;
                                }
                            } else {
                                cfVar3 = cfVar2;
                                long jA9 = ka4Var.a(fa4Var, i45, 0);
                                if (arrayList4 == null) {
                                    arrayList4 = new ArrayList();
                                }
                                qa4 qa4VarH10 = ja4Var5.H(i45, jA9);
                                qa4VarH10.o(iN, 0, iMin);
                                int iN10 = qa4VarH10.n() + iN;
                                arrayList4.add(qa4VarH10);
                                iN = iN10;
                            }
                        }
                    }
                    i27++;
                    i4 = i46;
                    i26 = i26;
                    iArr9 = iArr10;
                }
                i27++;
                i4 = i46;
                i26 = i26;
                iArr9 = iArr10;
            }
            i28 = i4;
            if (arrayList4 == null) {
                arrayList4 = list6;
            }
            arrayList5 = new ArrayList();
            arrayList5.addAll(list11);
            arrayList5.addAll(arrayList2);
            if (arrayList3 != null) {
                arrayList5.addAll(arrayList3);
            }
            arrayList5.addAll(arrayList4);
            g84Var = va4Var2.t;
            f6 = f5;
            i29 = (int) f6;
            ja4Var = ka4Var.q;
            cfVar = ja4Var.d.c;
            z4 = ka4Var.f;
            i30 = ka4Var.s;
            zV = n37Var.v();
            z5 = ka4Var.n;
            if (iArr8.length != 0) {
                e83.b();
                return null;
            }
            i31 = iArr8[0];
            length2 = iArr8.length - 1;
            if (1 <= length2) {
                i42 = 1;
                i43 = i31;
                while (true) {
                    i44 = iArr8[i42];
                    if (i43 > i44) {
                        i43 = i44;
                    }
                    if (i42 != length2) {
                        break;
                    }
                    i42++;
                }
                i32 = i43;
            } else {
                i32 = i31;
            }
            g84Var.d(i29, i15, i16, arrayList5, cfVar, ja4Var, z4, zV, i30, z5, i32, bt.F(iArr7) + i14, ka4Var.m, ka4Var.p);
            if (n37Var.v()) {
                i33 = i15;
                i34 = i16;
            } else {
                jB = va4Var2.t.b();
                if (tx3.a(jB, 0L)) {
                    i33 = i15;
                    i34 = i16;
                } else {
                    if (z7) {
                        i39 = i16;
                    } else {
                        i39 = i15;
                    }
                    iG3 = jn1.g(Math.max(i15, (int) (jB >> 32)), j2);
                    iF = jn1.f(Math.max(i16, (int) (jB & 4294967295L)), j2);
                    if (z7) {
                        i40 = iF;
                    } else {
                        i40 = iG3;
                    }
                    if (i40 != i39) {
                        size = arrayList5.size();
                        for (i41 = 0; i41 < size; i41++) {
                            qa4 qa4Var12 = (qa4) arrayList5.get(i41);
                            qa4Var12.r = i40;
                            qa4Var12.t = qa4Var12.h + i40;
                        }
                    }
                    i33 = iG3;
                    i34 = iF;
                }
            }
            i35 = length11;
            i36 = 0;
            while (true) {
                if (i36 >= i35) {
                    length3 = iArrCopyOf4.length;
                    i37 = 0;
                    while (true) {
                        if (i37 < length3) {
                            if (iArrCopyOf4[i37] < i28 - 1) {
                                z6 = false;
                                break;
                            }
                            i37++;
                        }
                    }
                } else {
                    i38 = i21;
                    if (iArr7[i36] > i38) {
                        i36++;
                        i21 = i38;
                    }
                }
                z6 = true;
                break;
            }
            n84 n84Var4 = n84Var2;
            return new oa4(iArr5, iArr8, f6, n84Var4.p0(i33, i34, lr2Var, new la4(ka4Var, arrayList5, false, ka4Var.i, n84Var4)), f4, z6, ka4Var.f, z11, ka4Var.d, fa4Var.b.b, n84Var2, i28, arrayList2, (((long) i33) << 32) | (((long) i34) & 4294967295L), i110, i108, ka4Var.j, ka4Var.k, ka4Var.l, ka4Var.m, false);
        }
        va4Var = va4Var3;
        fFloatValue = va4Var.o;
        if (Integer.signum(Math.round(fFloatValue)) == Integer.signum(i10)) {
            f = fFloatValue;
        } else {
            f = fFloatValue;
        }
        f2 = fFloatValue - f;
        f3 = 0.0f;
        if (n37Var.v()) {
            f3 = (i10 - i109) + f2;
        }
        iArrCopyOf = Arrays.copyOf(iArr3, iArr3.length);
        length = iArrCopyOf.length;
        while (i12 < length) {
            iArrCopyOf[i12] = -iArrCopyOf[i12];
        }
        i13 = i9;
        if (i13 > i6) {
            i64 = 0;
            while (i64 < i3) {
                rsVar = rsVarArr[i64];
                iB2 = rsVar.b();
                iArr12 = iArr4;
                i65 = 0;
                while (true) {
                    if (i65 < iB2) {
                        i66 = i64;
                        f7 = f3;
                        break;
                        break;
                    }
                    i66 = i64;
                    qa4 qa4Var13 = (qa4) rsVar.get(i65);
                    f7 = f3;
                    iArrK = cfVar3.k(qa4Var13.a);
                    int iN11 = qa4Var13.n();
                    if (iArrK == null) {
                        i67 = 0;
                    } else {
                        i67 = iArrK[i66];
                    }
                    i68 = iN11 + i67;
                    if (i65 == rsVar.size() - 1) {
                        break;
                    }
                    break;
                    iArr3[i66] = i69 - i68;
                    i65++;
                    iArr12[i66] = ((qa4) rsVar.get(i65)).a;
                    f3 = f7;
                    i64 = i66;
                }
                i64 = i66 + 1;
                f3 = f7;
                iArr4 = iArr12;
            }
        }
        iArr5 = iArr4;
        f4 = f3;
        i14 = i70 + i13;
        if (z7) {
            iG = in1.h(j4);
            j = j4;
        } else {
            j = j4;
            iG = jn1.g(bt.F(iArr15) + i14, j);
        }
        i15 = iG;
        if (z7) {
            iG2 = jn1.f(bt.F(iArr15) + i14, j);
        } else {
            iG2 = in1.g(j);
        }
        i16 = iG2;
        if (z7) {
            i17 = i16;
        } else {
            i17 = i15;
        }
        i18 = i7;
        iMin = i70 + (Math.min(i17, i18) - i13);
        int i1610 = iArrCopyOf[0];
        iArr6 = kx4Var.a;
        i19 = kx4Var.b - 1;
        i20 = i1610;
        iArr7 = iArr15;
        arrayList = null;
        while (-1 < i19) {
            i61 = iArr6[i19];
            int i1611 = i19;
            iN3 = cfVar3.n(i61);
            int i1612 = i18;
            if (iN3 != -2) {
                i62 = 0;
                while (true) {
                    if (i62 >= i3) {
                        fa4Var2 = fa4Var5;
                        long jA10 = ka4Var.a(fa4Var2, i61, 0);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        List list12 = arrayList;
                        qa4 qa4VarH11 = ja4Var5.H(i61, jA10);
                        int iN12 = i20 - qa4VarH11.n();
                        qa4VarH11.o(iN12, 0, iMin);
                        list12.add(qa4VarH11);
                        arrayList = list12;
                        i20 = iN12;
                    } else {
                        qa4Var5 = (qa4) rsVarArr[i62].i();
                        if (qa4Var5 != null) {
                            i63 = qa4Var5.a;
                        } else {
                            i63 = -1;
                        }
                        if (i63 > i61) {
                            i62++;
                        } else {
                            fa4Var2 = fa4Var5;
                        }
                    }
                }
            } else {
                i62 = 0;
                while (true) {
                    if (i62 >= i3) {
                        fa4Var2 = fa4Var5;
                        long jA11 = ka4Var.a(fa4Var2, i61, 0);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        List list13 = arrayList;
                        qa4 qa4VarH12 = ja4Var5.H(i61, jA11);
                        int iN13 = i20 - qa4VarH12.n();
                        qa4VarH12.o(iN13, 0, iMin);
                        list13.add(qa4VarH12);
                        arrayList = list13;
                        i20 = iN13;
                    } else {
                        qa4Var5 = (qa4) rsVarArr[i62].i();
                        if (qa4Var5 != null) {
                            i63 = qa4Var5.a;
                        } else {
                            i63 = -1;
                        }
                        if (i63 > i61) {
                            i62++;
                        } else {
                            fa4Var2 = fa4Var5;
                        }
                    }
                }
            }
            fa4Var5 = fa4Var2;
            i19 = i1611 - 1;
            i18 = i1612;
            j = j;
        }
        i21 = i18;
        j2 = j;
        fa4Var = fa4Var5;
        if (arrayList == null) {
            list = list6;
        } else {
            list = arrayList;
        }
        i23 = 0;
        while (i22 < i3) {
            i23 += rsVarArr[i22].W;
        }
        arrayList2 = new ArrayList(i23);
        loop28: while (true) {
            i24 = 0;
            while (true) {
                if (i24 < i3) {
                    break loop28;
                    break loop28;
                }
                if (!rsVarArr[i24].isEmpty()) {
                    break;
                }
                i24++;
                ds1Var2 = ds1Var2;
            }
            iArr3 = iArr3;
            i50 = Integer.MAX_VALUE;
            i51 = -1;
            i52 = 0;
            while (i52 < i3) {
                i59 = i52;
                qa4Var4 = (qa4) rsVarArr[i52].i();
                if (qa4Var4 != null) {
                    i60 = qa4Var4.a;
                } else {
                    i60 = Integer.MAX_VALUE;
                }
                if (i50 > i60) {
                    i50 = i60;
                    i51 = i59;
                }
                i52 = i59 + 1;
            }
            qa4Var3 = (qa4) rsVarArr[i51].removeFirst();
            i53 = qa4Var3.e;
            if (i53 != i51) {
                int i1613 = i51;
                va4 va4Var7 = va4Var;
                List list14 = list;
                long j8 = (((long) i53) << 32) | (((long) (qa4Var3.f + i53)) & 4294967295L);
                iE = e(iArrCopyOf, j8);
                ds1 ds1Var6 = ds1Var2;
                iArr11 = iArrCopyOf;
                i54 = ((int[]) ds1Var6.V)[i1613];
                i55 = i110;
                if (qa4Var3.m + iE >= i55) {
                    i58 = i108;
                    if (iE <= i58) {
                        qa4Var3.o(iE, i54, iMin);
                        arrayList2.add(qa4Var3);
                    }
                    i108 = i58;
                }
                i110 = i55;
                i57 = (int) (j8 & 4294967295L);
                while (i56 < i57) {
                    iArr11[i56] = qa4Var3.n() + iE;
                }
                list = list14;
                iArrCopyOf = iArr11;
                va4Var = va4Var7;
                ds1Var2 = ds1Var6;
            }
        }
        va4Var2 = va4Var;
        List list15 = list;
        iArr8 = iArr3;
        ds1 ds1Var7 = ds1Var2;
        iN = iArrCopyOf[0];
        qa4Var = (qa4) df1.Q(arrayList2);
        if (qa4Var != null) {
            i25 = qa4Var.a;
        } else {
            i25 = -1;
        }
        if (n37Var.v()) {
            f5 = f;
            cfVar3 = cfVar3;
            arrayList3 = null;
        } else {
            f5 = f;
            cfVar3 = cfVar3;
            arrayList3 = null;
        }
        iArr9 = kx4Var.a;
        i26 = kx4Var.b;
        arrayList4 = null;
        i27 = 0;
        while (i27 < i26) {
            i45 = iArr9[i27];
            i46 = i4;
            if (i45 >= i46) {
                iArr10 = iArr9;
            } else {
                if (arrayList3 != null) {
                    size2 = arrayList3.size();
                    i48 = 0;
                    while (true) {
                        if (i48 < size2) {
                            iArr10 = iArr9;
                            if (((qa4) arrayList3.get(i48)).a == i45) {
                                i48++;
                                iArr9 = iArr10;
                            }
                        } else {
                            iArr10 = iArr9;
                            cfVar2 = cfVar3;
                            iN2 = cfVar2.n(i45);
                            if (iN2 != -2) {
                            }
                            length4 = iArrCopyOf4.length;
                            i47 = 0;
                            while (true) {
                                if (i47 < length4) {
                                    cfVar3 = cfVar2;
                                    if (iArrCopyOf4[i47] < i45) {
                                        i47++;
                                        cfVar2 = cfVar3;
                                    }
                                } else {
                                    cfVar3 = cfVar2;
                                    long jA12 = ka4Var.a(fa4Var, i45, 0);
                                    if (arrayList4 == null) {
                                        arrayList4 = new ArrayList();
                                    }
                                    qa4 qa4VarH13 = ja4Var5.H(i45, jA12);
                                    qa4VarH13.o(iN, 0, iMin);
                                    int iN14 = qa4VarH13.n() + iN;
                                    arrayList4.add(qa4VarH13);
                                    iN = iN14;
                                }
                            }
                        }
                    }
                } else {
                    iArr10 = iArr9;
                    cfVar2 = cfVar3;
                    iN2 = cfVar2.n(i45);
                    if (iN2 != -2) {
                    }
                    length4 = iArrCopyOf4.length;
                    i47 = 0;
                    while (true) {
                        if (i47 < length4) {
                            cfVar3 = cfVar2;
                            if (iArrCopyOf4[i47] < i45) {
                                i47++;
                                cfVar2 = cfVar3;
                            }
                        } else {
                            cfVar3 = cfVar2;
                            long jA13 = ka4Var.a(fa4Var, i45, 0);
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            qa4 qa4VarH14 = ja4Var5.H(i45, jA13);
                            qa4VarH14.o(iN, 0, iMin);
                            int iN15 = qa4VarH14.n() + iN;
                            arrayList4.add(qa4VarH14);
                            iN = iN15;
                        }
                    }
                }
                i27++;
                i4 = i46;
                i26 = i26;
                iArr9 = iArr10;
            }
            i27++;
            i4 = i46;
            i26 = i26;
            iArr9 = iArr10;
        }
        i28 = i4;
        if (arrayList4 == null) {
            arrayList4 = list6;
        }
        arrayList5 = new ArrayList();
        arrayList5.addAll(list15);
        arrayList5.addAll(arrayList2);
        if (arrayList3 != null) {
            arrayList5.addAll(arrayList3);
        }
        arrayList5.addAll(arrayList4);
        g84Var = va4Var2.t;
        f6 = f5;
        i29 = (int) f6;
        ja4Var = ka4Var.q;
        cfVar = ja4Var.d.c;
        z4 = ka4Var.f;
        i30 = ka4Var.s;
        zV = n37Var.v();
        z5 = ka4Var.n;
        if (iArr8.length != 0) {
            e83.b();
            return null;
        }
        i31 = iArr8[0];
        length2 = iArr8.length - 1;
        if (1 <= length2) {
            i42 = 1;
            i43 = i31;
            while (true) {
                i44 = iArr8[i42];
                if (i43 > i44) {
                    i43 = i44;
                }
                if (i42 != length2) {
                    break;
                    break;
                }
                i42++;
            }
            i32 = i43;
        } else {
            i32 = i31;
        }
        g84Var.d(i29, i15, i16, arrayList5, cfVar, ja4Var, z4, zV, i30, z5, i32, bt.F(iArr7) + i14, ka4Var.m, ka4Var.p);
        if (n37Var.v()) {
            jB = va4Var2.t.b();
            if (tx3.a(jB, 0L)) {
                if (z7) {
                    i39 = i16;
                } else {
                    i39 = i15;
                }
                iG3 = jn1.g(Math.max(i15, (int) (jB >> 32)), j2);
                iF = jn1.f(Math.max(i16, (int) (jB & 4294967295L)), j2);
                if (z7) {
                    i40 = iF;
                } else {
                    i40 = iG3;
                }
                if (i40 != i39) {
                    size = arrayList5.size();
                    while (i41 < size) {
                        qa4 qa4Var14 = (qa4) arrayList5.get(i41);
                        qa4Var14.r = i40;
                        qa4Var14.t = qa4Var14.h + i40;
                    }
                }
                i33 = iG3;
                i34 = iF;
            } else {
                i33 = i15;
                i34 = i16;
            }
        } else {
            i33 = i15;
            i34 = i16;
        }
        i35 = length11;
        i36 = 0;
        while (true) {
            if (i36 >= i35) {
                length3 = iArrCopyOf4.length;
                i37 = 0;
                while (true) {
                    if (i37 < length3) {
                        if (iArrCopyOf4[i37] < i28 - 1) {
                            z6 = false;
                            break;
                        }
                        i37++;
                    }
                }
            } else {
                i38 = i21;
                if (iArr7[i36] > i38) {
                    i36++;
                    i21 = i38;
                }
            }
            z6 = true;
            break;
        }
        n84 n84Var5 = n84Var2;
        return new oa4(iArr5, iArr8, f6, n84Var5.p0(i33, i34, lr2Var, new la4(ka4Var, arrayList5, false, ka4Var.i, n84Var5)), f4, z6, ka4Var.f, z11, ka4Var.d, fa4Var.b.b, n84Var2, i28, arrayList2, (((long) i33) << 32) | (((long) i34) & 4294967295L), i110, i108, ka4Var.j, ka4Var.k, ka4Var.l, ka4Var.m, false);
    }

    public static final boolean g(int[] iArr, ka4 ka4Var, int[] iArr2, int i) {
        cf cfVar = ka4Var.r;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (cfVar.h(iArr[i2], i2) == -1 && iArr2[i2] != iArr2[i]) {
                return true;
            }
        }
        int length2 = iArr.length;
        for (int i3 = 0; i3 < length2; i3++) {
            if (cfVar.h(iArr[i3], i3) != -1 && iArr2[i3] >= iArr2[i]) {
                return true;
            }
        }
        int iN = cfVar.n(0);
        return (iN == 0 || iN == -1 || iN == -2) ? false : true;
    }

    public static final void h(int[] iArr, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = iArr[i2] + i;
        }
    }
}
