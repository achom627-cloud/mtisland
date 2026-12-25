package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class md implements r92, View.OnAttachStateChangeListener {
    public final uc U;
    public final pc V;
    public fw3 W;
    public final ArrayList X = new ArrayList();
    public final long Y = 100;
    public jd Z = jd.U;
    public boolean a0 = true;
    public final o90 b0 = d58.a(1, null, null, 6);
    public lx4 c0;
    public long d0;
    public final lx4 e0;
    public tk6 f0;
    public boolean g0;
    public final b0 h0;

    public md(uc ucVar, pc pcVar) {
        this.U = ucVar;
        this.V = pcVar;
        new Handler(Looper.getMainLooper());
        lx4 lx4Var = kx3.a;
        lx4Var.getClass();
        this.c0 = lx4Var;
        this.e0 = new lx4();
        this.f0 = new tk6(ucVar.getSemanticsOwner().a(), lx4Var);
        this.h0 = new b0(2, this);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046 A[PHI: r1
      0x0046: PHI (r1v3 g90) = (r1v1 g90), (r1v2 g90), (r1v5 g90) binds: [B:16:0x0039, B:30:0x0082, B:12:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0051 A[PHI: r1 r8
      0x0051: PHI (r1v2 g90) = (r1v3 g90), (r1v4 g90) binds: [B:18:0x004e, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x0051: PHI (r8v3 java.lang.Object) = (r8v10 java.lang.Object), (r8v1 java.lang.Object) binds: [B:18:0x004e, B:15:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0082 -> B:17:0x0046). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object a(defpackage.sp1 r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.ld
            if (r0 == 0) goto L13
            r0 = r8
            ld r0 = (defpackage.ld) r0
            int r1 = r0.a0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.a0 = r1
            goto L18
        L13:
            ld r0 = new ld
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.Y
            int r1 = r0.a0
            r2 = 2
            r3 = 1
            hr1 r4 = defpackage.hr1.U
            if (r1 == 0) goto L39
            if (r1 == r3) goto L33
            if (r1 != r2) goto L2c
            g90 r1 = r0.X
            defpackage.fy9.e(r8)
            goto L46
        L2c:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r7)
            r7 = 0
            return r7
        L33:
            g90 r1 = r0.X
            defpackage.fy9.e(r8)
            goto L51
        L39:
            defpackage.fy9.e(r8)
            o90 r8 = r7.b0
            r8.getClass()
            g90 r1 = new g90
            r1.<init>(r8)
        L46:
            r0.X = r1
            r0.a0 = r3
            java.lang.Object r8 = r1.a(r0)
            if (r8 != r4) goto L51
            goto L84
        L51:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L85
            r1.c()
            boolean r8 = r7.d()
            if (r8 == 0) goto L65
            r7.e()
        L65:
            uc r8 = r7.U
            android.os.Handler r8 = r8.getHandler()
            boolean r5 = r7.g0
            if (r5 != 0) goto L78
            if (r8 == 0) goto L78
            r7.g0 = r3
            b0 r5 = r7.h0
            r8.post(r5)
        L78:
            r0.X = r1
            r0.a0 = r2
            long r5 = r7.Y
            java.lang.Object r8 = defpackage.u99.b(r5, r0)
            if (r8 != r4) goto L46
        L84:
            return r4
        L85:
            mm7 r7 = defpackage.mm7.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.md.a(sp1):java.lang.Object");
    }

    public final void b(jx3 jx3Var) {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j;
        char c;
        long j2;
        int i;
        int i2;
        long[] jArr3;
        tk6 tk6Var;
        int i3;
        String str;
        long j3;
        String str2;
        jx3 jx3Var2 = jx3Var;
        int[] iArr3 = jx3Var2.b;
        long[] jArr4 = jx3Var2.a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            long j4 = jArr4[i4];
            char c2 = 7;
            long j5 = -9187201950435737472L;
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i5 = 8;
                int i6 = 8 - ((~(i4 - length)) >>> 31);
                int i7 = 0;
                while (i7 < i6) {
                    if ((j4 & 255) < 128) {
                        int i8 = iArr3[(i4 << 3) + i7];
                        c = c2;
                        tk6 tk6Var2 = (tk6) this.e0.b(i8);
                        uk6 uk6Var = (uk6) jx3Var2.b(i8);
                        sk6 sk6Var = uk6Var != null ? uk6Var.a : null;
                        if (sk6Var == null) {
                            throw uq1.f("no value for specified key");
                        }
                        j2 = j5;
                        int i9 = sk6Var.f;
                        hy4 hy4Var = sk6Var.d.U;
                        String str3 = "Invalid content capture ID";
                        if (tk6Var2 != null) {
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            j = j4;
                            i = i7;
                            Object[] objArr = hy4Var.b;
                            long[] jArr5 = hy4Var.a;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                int i10 = 0;
                                while (true) {
                                    long j6 = jArr5[i10];
                                    Object[] objArr2 = objArr;
                                    long[] jArr6 = jArr5;
                                    if ((((~j6) << c) & j6 & j2) != j2) {
                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                        int i12 = 0;
                                        while (i12 < i11) {
                                            if ((j6 & 255) < 128) {
                                                yk6 yk6Var = (yk6) objArr2[(i10 << 3) + i12];
                                                i3 = i12;
                                                yk6 yk6Var2 = wk6.C;
                                                if (oz3.d(yk6Var, yk6Var2)) {
                                                    Object objG = tk6Var2.a.U.g(yk6Var2);
                                                    if (objG == null) {
                                                        objG = null;
                                                    }
                                                    List list = (List) objG;
                                                    nm nmVar = list != null ? (nm) df1.H(list) : null;
                                                    Object objG2 = hy4Var.g(yk6Var2);
                                                    if (objG2 == null) {
                                                        objG2 = null;
                                                    }
                                                    List list2 = (List) objG2;
                                                    nm nmVar2 = list2 != null ? (nm) df1.H(list2) : null;
                                                    if (!oz3.d(nmVar, nmVar2)) {
                                                        String strValueOf = String.valueOf(nmVar2);
                                                        fw3 fw3Var = this.W;
                                                        if (fw3Var != null) {
                                                            AutofillId autofillIdP = fw3Var.p(i9);
                                                            if (autofillIdP == null) {
                                                                throw uq1.f("Invalid content capture ID");
                                                            }
                                                            ((ContentCaptureSession) fw3Var.W).notifyViewTextChanged(autofillIdP, strValueOf);
                                                        }
                                                    }
                                                }
                                                j6 >>= 8;
                                                i12 = i3 + 1;
                                                tk6Var2 = tk6Var2;
                                                jArr6 = jArr6;
                                            } else {
                                                i3 = i12;
                                            }
                                            j6 >>= 8;
                                            i12 = i3 + 1;
                                            tk6Var2 = tk6Var2;
                                            jArr6 = jArr6;
                                        }
                                        jArr3 = jArr6;
                                        tk6Var = tk6Var2;
                                        if (i11 != 8) {
                                            break;
                                        }
                                    } else {
                                        jArr3 = jArr6;
                                        tk6Var = tk6Var2;
                                    }
                                    if (i10 == length2) {
                                        break;
                                    }
                                    i10++;
                                    objArr = objArr2;
                                    tk6Var2 = tk6Var;
                                    jArr5 = jArr3;
                                }
                            }
                        } else {
                            Object[] objArr3 = hy4Var.b;
                            long[] jArr7 = hy4Var.a;
                            int i13 = i5;
                            int length3 = jArr7.length - 2;
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            if (length3 >= 0) {
                                int i14 = 0;
                                while (true) {
                                    long j7 = jArr7[i14];
                                    j = j4;
                                    if ((((~j7) << c) & j7 & j2) != j2) {
                                        int i15 = 8 - ((~(i14 - length3)) >>> 31);
                                        int i16 = 0;
                                        while (i16 < i15) {
                                            if ((j7 & 255) < 128) {
                                                j3 = j7;
                                                yk6 yk6Var3 = (yk6) objArr3[(i14 << 3) + i16];
                                                yk6 yk6Var4 = wk6.C;
                                                if (oz3.d(yk6Var3, yk6Var4)) {
                                                    Object objG3 = hy4Var.g(yk6Var4);
                                                    if (objG3 == null) {
                                                        objG3 = null;
                                                    }
                                                    List list3 = (List) objG3;
                                                    String strValueOf2 = String.valueOf(list3 != null ? (nm) df1.H(list3) : null);
                                                    fw3 fw3Var2 = this.W;
                                                    if (fw3Var2 != null) {
                                                        str2 = str3;
                                                        AutofillId autofillIdP2 = fw3Var2.p(i9);
                                                        if (autofillIdP2 == null) {
                                                            throw uq1.f(str2);
                                                        }
                                                        ((ContentCaptureSession) fw3Var2.W).notifyViewTextChanged(autofillIdP2, strValueOf2);
                                                    }
                                                }
                                                j7 = j3 >> i13;
                                                i16++;
                                                i7 = i7;
                                                str3 = str2;
                                            } else {
                                                j3 = j7;
                                            }
                                            str2 = str3;
                                            j7 = j3 >> i13;
                                            i16++;
                                            i7 = i7;
                                            str3 = str2;
                                        }
                                        str = str3;
                                        i = i7;
                                        if (i15 != i13) {
                                            break;
                                        }
                                    } else {
                                        str = str3;
                                        i = i7;
                                    }
                                    if (i14 == length3) {
                                        break;
                                    }
                                    i14++;
                                    j4 = j;
                                    i7 = i;
                                    str3 = str;
                                    i13 = 8;
                                }
                            } else {
                                j = j4;
                                i = i7;
                            }
                        }
                        i2 = 8;
                    } else {
                        iArr2 = iArr3;
                        jArr2 = jArr4;
                        j = j4;
                        c = c2;
                        j2 = j5;
                        i = i7;
                        i2 = i5;
                    }
                    j4 = j >> i2;
                    i7 = i + 1;
                    jx3Var2 = jx3Var;
                    i5 = i2;
                    c2 = c;
                    j5 = j2;
                    iArr3 = iArr2;
                    jArr4 = jArr2;
                }
                iArr = iArr3;
                jArr = jArr4;
                if (i6 != i5) {
                    return;
                }
            } else {
                iArr = iArr3;
                jArr = jArr4;
            }
            if (i4 == length) {
                return;
            }
            i4++;
            jx3Var2 = jx3Var;
            iArr3 = iArr;
            jArr4 = jArr;
        }
    }

    public final jx3 c() {
        if (this.a0) {
            this.a0 = false;
            this.c0 = wr9.c(this.U.getSemanticsOwner(), new g1(18));
            this.d0 = System.currentTimeMillis();
        }
        return this.c0;
    }

    public final boolean d() {
        return this.W != null;
    }

    public final void e() {
        fw3 fw3Var = this.W;
        if (fw3Var == null) {
            return;
        }
        ContentCaptureSession contentCaptureSession = (ContentCaptureSession) fw3Var.W;
        ArrayList arrayList = this.X;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            yn1 yn1Var = (yn1) arrayList.get(i);
            int iOrdinal = yn1Var.c.ordinal();
            if (iOrdinal == 0) {
                zm4 zm4Var = yn1Var.d;
                if (zm4Var != null) {
                    contentCaptureSession.notifyViewAppeared((ViewStructure) zm4Var.U);
                }
            } else if (iOrdinal != 1) {
                ev2.m();
                return;
            } else {
                AutofillId autofillIdP = fw3Var.p(yn1Var.a);
                if (autofillIdP != null) {
                    contentCaptureSession.notifyViewDisappeared(autofillIdP);
                }
            }
        }
        contentCaptureSession.notifyViewsDisappeared(((View) fw3Var.V).getAutofillId(), new long[]{Long.MIN_VALUE});
        arrayList.clear();
    }

    public final void f(sk6 sk6Var, tk6 tk6Var) {
        ud0 ud0Var = new ud0(20, tk6Var, this);
        sk6Var.getClass();
        List listI = sk6Var.i((4 & 1) != 0 ? !sk6Var.b : false, (4 & 2) == 0);
        int size = listI.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = listI.get(i2);
            if (c().a(((sk6) obj).f)) {
                ud0Var.k(Integer.valueOf(i), obj);
                i++;
            }
        }
        List listI2 = sk6Var.i((4 & 1) != 0 ? !sk6Var.b : false, (4 & 2) == 0);
        int size2 = listI2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            sk6 sk6Var2 = (sk6) listI2.get(i3);
            jx3 jx3VarC = c();
            int i4 = sk6Var2.f;
            if (jx3VarC.a(i4)) {
                lx4 lx4Var = this.e0;
                if (lx4Var.a(i4)) {
                    Object objB = lx4Var.b(i4);
                    if (objB == null) {
                        throw uq1.f("node not present in pruned tree before this change");
                    }
                    f(sk6Var2, (tk6) objB);
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0075  */
    /* JADX WARN: Code duplicated, block: B:94:0x0176  */
    public final void g(int i, sk6 sk6Var) {
        z83 z83Var;
        x16 x16VarA;
        zm4 zm4Var;
        String strD;
        z83 z83Var2;
        if (d()) {
            hy4 hy4Var = sk6Var.d.U;
            Object objG = hy4Var.g(wk6.E);
            if (objG == null) {
                objG = null;
            }
            Boolean bool = (Boolean) objG;
            if (this.Z == jd.U && oz3.d(bool, Boolean.TRUE)) {
                Object objG2 = hy4Var.g(mk6.m);
                if (objG2 == null) {
                    objG2 = null;
                }
                l1 l1Var = (l1) objG2;
                if (l1Var != null && (z83Var2 = (z83) l1Var.b) != null) {
                }
            } else if (this.Z == jd.V && oz3.d(bool, Boolean.FALSE)) {
                Object objG3 = hy4Var.g(mk6.m);
                if (objG3 == null) {
                    objG3 = null;
                }
                l1 l1Var2 = (l1) objG3;
                if (l1Var2 != null && (z83Var = (z83) l1Var2.b) != null) {
                }
            }
            int i2 = sk6Var.f;
            fw3 fw3Var = this.W;
            if (fw3Var == null) {
                zm4Var = null;
            } else {
                AutofillId autofillId = this.U.getAutofillId();
                sk6 sk6VarL = sk6Var.l();
                int i3 = sk6Var.f;
                if (sk6VarL == null || (autofillId = fw3Var.p(sk6VarL.f)) != null) {
                    ViewStructure viewStructureNewVirtualViewStructure = ((ContentCaptureSession) fw3Var.W).newVirtualViewStructure(autofillId, i3);
                    zm4 zm4Var2 = new zm4(viewStructureNewVirtualViewStructure);
                    nk6 nk6Var = sk6Var.d;
                    yk6 yk6Var = wk6.N;
                    hy4 hy4Var2 = nk6Var.U;
                    if (hy4Var2.c(yk6Var)) {
                        zm4Var = null;
                    } else {
                        Bundle extras = viewStructureNewVirtualViewStructure.getExtras();
                        if (extras != null) {
                            extras.putLong("android.view.contentcapture.EventTimestamp", this.d0);
                            extras.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i);
                        }
                        Object objG4 = hy4Var2.g(wk6.A);
                        if (objG4 == null) {
                            objG4 = null;
                        }
                        String str = (String) objG4;
                        if (str != null) {
                            viewStructureNewVirtualViewStructure.setId(i3, null, null, str);
                        }
                        Object objG5 = hy4Var2.g(wk6.n);
                        if (objG5 == null) {
                            objG5 = null;
                        }
                        if (((Boolean) objG5) != null) {
                            viewStructureNewVirtualViewStructure.setClassName("android.widget.ViewGroup");
                        }
                        Object objG6 = hy4Var2.g(wk6.C);
                        if (objG6 == null) {
                            objG6 = null;
                        }
                        List list = (List) objG6;
                        if (list != null) {
                            viewStructureNewVirtualViewStructure.setClassName("android.widget.TextView");
                            viewStructureNewVirtualViewStructure.setText(je4.a(list, "\n", null, 62));
                        }
                        Object objG7 = hy4Var2.g(wk6.G);
                        if (objG7 == null) {
                            objG7 = null;
                        }
                        nm nmVar = (nm) objG7;
                        if (nmVar != null) {
                            viewStructureNewVirtualViewStructure.setClassName("android.widget.EditText");
                            viewStructureNewVirtualViewStructure.setText(nmVar);
                        }
                        Object objG8 = hy4Var2.g(wk6.a);
                        if (objG8 == null) {
                            objG8 = null;
                        }
                        List list2 = (List) objG8;
                        if (list2 != null) {
                            viewStructureNewVirtualViewStructure.setContentDescription(je4.a(list2, "\n", null, 62));
                        }
                        Object objG9 = hy4Var2.g(wk6.z);
                        if (objG9 == null) {
                            objG9 = null;
                        }
                        y76 y76Var = (y76) objG9;
                        if (y76Var != null && (strD = r1a.d(y76Var.a)) != null) {
                            viewStructureNewVirtualViewStructure.setClassName(strD);
                        }
                        sc7 sc7VarB = r1a.b(nk6Var);
                        if (sc7VarB != null) {
                            rc7 rc7Var = sc7VarB.a;
                            hd7 hd7Var = rc7Var.b;
                            dc2 dc2Var = rc7Var.g;
                            viewStructureNewVirtualViewStructure.setTextStyle(dc2Var.o() * dc2Var.b() * kd7.c(hd7Var.a.b), 0, 0, 0);
                        }
                        z35 z35VarD = sk6Var.d();
                        if (z35VarD == null) {
                            x16VarA = x16.e;
                        } else {
                            z35 z35Var = z35VarD.f1().h0 ? z35VarD : null;
                            if (z35Var != null) {
                                x16VarA = sk6Var.a(z35Var);
                            } else {
                                x16VarA = x16.e;
                            }
                        }
                        float f = x16VarA.a;
                        float f2 = x16VarA.b;
                        viewStructureNewVirtualViewStructure.setDimens((int) f, (int) f2, 0, 0, (int) (x16VarA.c - f), (int) (x16VarA.d - f2));
                        zm4Var = zm4Var2;
                    }
                } else {
                    zm4Var = null;
                }
            }
            if (zm4Var != null) {
                this.X.add(new yn1(i2, this.d0, zn1.U, zm4Var));
            }
            List listI = sk6Var.i((4 & 1) != 0 ? !sk6Var.b : false, (4 & 2) == 0);
            int size = listI.size();
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                Object obj = listI.get(i5);
                if (c().a(((sk6) obj).f)) {
                    g(i4, (sk6) obj);
                    i4++;
                }
            }
        }
    }

    public final void h(sk6 sk6Var) {
        if (d()) {
            this.X.add(new yn1(sk6Var.f, this.d0, zn1.V, null));
            List listI = sk6Var.i((4 & 1) != 0 ? !sk6Var.b : false, (4 & 2) == 0);
            int size = listI.size();
            for (int i = 0; i < size; i++) {
                h((sk6) listI.get(i));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005b A[LOOP:0: B:5:0x0017->B:15:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x005e A[EDGE_INSN: B:19:0x005e->B:16:0x005e BREAK  A[LOOP:0: B:5:0x0017->B:15:0x005b], SYNTHETIC] */
    public final void i() {
        lx4 lx4Var = this.e0;
        lx4Var.c();
        jx3 jx3VarC = c();
        int[] iArr = jx3VarC.b;
        Object[] objArr = jx3VarC.c;
        long[] jArr = jx3VarC.a;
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
                            lx4Var.i(iArr[i4], new tk6(((uk6) objArr[i4]).a, c()));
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
        this.f0 = new tk6(this.U.getSemanticsOwner().a(), c());
    }

    @Override // defpackage.r92
    public final void onStart(fc4 fc4Var) {
        this.W = (fw3) this.V.c();
        g(-1, this.U.getSemanticsOwner().a());
        e();
    }

    @Override // defpackage.r92
    public final void onStop(fc4 fc4Var) {
        h(this.U.getSemanticsOwner().a());
        e();
        this.W = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.U.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.h0);
        this.W = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
