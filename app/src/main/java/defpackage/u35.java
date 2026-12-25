package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class u35 extends e45 {
    public final ku4 c;
    public final ts8 d;
    public final wg4 e;
    public z35 f;
    public dq5 g;
    public boolean h;
    public boolean i;
    public boolean j;

    public u35(ku4 ku4Var) {
        this.c = ku4Var;
        ts8 ts8Var = new ts8((char) 0, 8);
        ts8Var.c = new long[2];
        this.d = ts8Var;
        this.e = new wg4(2);
        this.i = true;
        this.j = true;
    }

    /* JADX WARN: Code duplicated, block: B:150:0x02ea  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [ku4] */
    /* JADX WARN: Type inference failed for: r5v1, types: [ku4] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40, types: [ku4] */
    /* JADX WARN: Type inference failed for: r5v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20, types: [ty4] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23, types: [ty4] */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    @Override // defpackage.e45
    public final boolean a(wg4 wg4Var, c64 c64Var, x8a x8aVar, boolean z) {
        ts8 ts8Var;
        wg4 wg4Var2;
        Object obj;
        boolean z2;
        boolean z3;
        dq5 dq5Var;
        int i;
        int i2;
        boolean z4;
        boolean zA = super.a(wg4Var, c64Var, x8aVar, z);
        ?? B = this.c;
        boolean z5 = true;
        if (B.h0) {
            ?? ty4Var = 0;
            while (B != 0) {
                if (B instanceof oq5) {
                    this.f = x99.f((oq5) B, 16);
                } else if ((B.W & 16) != 0 && (B instanceof qb2)) {
                    ku4 ku4Var = ((qb2) B).j0;
                    int i3 = 0;
                    B = B;
                    ty4Var = ty4Var;
                    while (ku4Var != null) {
                        if ((ku4Var.W & 16) != 0) {
                            i3++;
                            ty4Var = ty4Var;
                            if (i3 == 1) {
                                B = ku4Var;
                            } else {
                                if (ty4Var == 0) {
                                    ty4Var = new ty4(new ku4[16]);
                                }
                                if (B != 0) {
                                    ty4Var.c(B);
                                    B = 0;
                                }
                                ty4Var.c(ku4Var);
                            }
                        }
                        ku4Var = ku4Var.Z;
                        B = B;
                        ty4Var = ty4Var;
                    }
                    if (i3 == 1) {
                    }
                }
                B = x99.b(ty4Var);
            }
            if (this.f != null) {
                int iG = wg4Var.g();
                int i4 = 0;
                while (true) {
                    ts8Var = this.d;
                    wg4Var2 = this.e;
                    if (i4 >= iG) {
                        break;
                    }
                    long jD = wg4Var.d(i4);
                    lq5 lq5Var = (lq5) wg4Var.h(i4);
                    if (ts8Var.c(jD)) {
                        boolean z6 = z5;
                        long j = lq5Var.g;
                        long j2 = lq5Var.c;
                        if ((((j & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((j2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            z4 = z6;
                            ArrayList arrayList = new ArrayList(lq5Var.b().size());
                            List listB = lq5Var.b();
                            int size = listB.size();
                            int i5 = 0;
                            while (i5 < size) {
                                List list = listB;
                                fk3 fk3Var = (fk3) listB.get(i5);
                                wg4 wg4Var3 = wg4Var2;
                                long j3 = jD;
                                long j4 = fk3Var.b;
                                if ((((j4 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                                    long j5 = fk3Var.a;
                                    z35 z35Var = this.f;
                                    z35Var.getClass();
                                    arrayList.add(new fk3(j5, z35Var.L(c64Var, j4), fk3Var.c, fk3Var.d, fk3Var.e));
                                }
                                i5++;
                                size = size;
                                listB = list;
                                wg4Var2 = wg4Var3;
                                jD = j3;
                                lq5Var = lq5Var;
                            }
                            wg4 wg4Var4 = wg4Var2;
                            long j6 = jD;
                            z35 z35Var2 = this.f;
                            z35Var2.getClass();
                            long jL = z35Var2.L(c64Var, j);
                            z35 z35Var3 = this.f;
                            z35Var3.getClass();
                            lq5 lq5Var2 = new lq5(lq5Var.a, lq5Var.b, z35Var3.L(c64Var, j2), lq5Var.d, lq5Var.e, lq5Var.f, jL, lq5Var.h, lq5Var.i, arrayList, lq5Var.j, lq5Var.k, lq5Var.l, lq5Var.n);
                            lq5 lq5Var3 = lq5Var.q;
                            if (lq5Var3 == null) {
                                lq5Var3 = lq5Var;
                            }
                            lq5Var2.q = lq5Var3;
                            lq5 lq5Var4 = lq5Var.q;
                            if (lq5Var4 != null) {
                                lq5Var = lq5Var4;
                            }
                            lq5Var2.q = lq5Var;
                            wg4Var4.e(j6, lq5Var2);
                        } else {
                            z4 = z6;
                        }
                    } else {
                        z4 = z5;
                    }
                    i4++;
                    z5 = z4;
                    iG = iG;
                    zA = zA;
                }
                boolean z7 = zA;
                boolean z8 = z5;
                if (wg4Var2.g() == 0) {
                    ts8Var.b = 0;
                    this.a.j();
                    return z8;
                }
                int i6 = ts8Var.b;
                while (true) {
                    i6--;
                    if (-1 >= i6) {
                        break;
                    }
                    if (!wg4Var.b(((long[]) ts8Var.c)[i6]) && i6 < (i2 = ts8Var.b)) {
                        int i7 = i2 - 1;
                        int i8 = i6;
                        while (i8 < i7) {
                            long[] jArr = (long[]) ts8Var.c;
                            int i9 = i8 + 1;
                            jArr[i8] = jArr[i9];
                            i8 = i9;
                        }
                        ts8Var.b--;
                    }
                }
                ArrayList arrayList2 = new ArrayList(wg4Var2.g());
                int iG2 = wg4Var2.g();
                for (int i10 = 0; i10 < iG2; i10++) {
                    arrayList2.add(wg4Var2.h(i10));
                }
                dq5 dq5Var2 = new dq5(arrayList2, x8aVar);
                int size2 = arrayList2.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size2) {
                        obj = null;
                        break;
                    }
                    obj = arrayList2.get(i11);
                    if (x8aVar.a(((lq5) obj).a)) {
                        break;
                    }
                    i11++;
                }
                lq5 lq5Var5 = (lq5) obj;
                if (lq5Var5 != null) {
                    boolean z9 = lq5Var5.d;
                    if (z) {
                        z2 = false;
                        if (!this.i && (z9 || lq5Var5.h)) {
                            z35 z35Var4 = this.f;
                            z35Var4.getClass();
                            long j7 = z35Var4.W;
                            long j8 = lq5Var5.c;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j8 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j8 & 4294967295L));
                            int i12 = (int) (j7 >> 32);
                            this.i = !((fIntBitsToFloat2 > ((float) ((int) (j7 & 4294967295L))) ? z8 : false) | (fIntBitsToFloat > ((float) i12) ? z8 : false) | (fIntBitsToFloat < 0.0f ? z8 : false) | (fIntBitsToFloat2 < 0.0f ? z8 : false));
                        }
                    } else {
                        z2 = false;
                        this.i = false;
                    }
                    boolean z10 = this.i;
                    boolean z11 = this.h;
                    if (z10 == z11 || !((i = dq5Var2.f) == 3 || i == 4 || i == 5)) {
                        int i13 = dq5Var2.f;
                        if (i13 == 4 && z11 && !this.j) {
                            dq5Var2.f = 3;
                        } else if (i13 == 5 && z10 && z9) {
                            dq5Var2.f = 3;
                        }
                    } else {
                        dq5Var2.f = z10 ? 4 : 5;
                    }
                } else {
                    z2 = false;
                }
                if (!z7 && dq5Var2.f == 3 && (dq5Var = this.g) != null) {
                    ?? r1 = dq5Var.a;
                    int size3 = r1.size();
                    ?? r5 = dq5Var2.a;
                    if (size3 != r5.size()) {
                        z3 = z8;
                        break;
                    }
                    int size4 = r5.size();
                    ?? r6 = z2;
                    while (true) {
                        if (r6 >= size4) {
                            z3 = z2;
                            break;
                        }
                        if (!p95.c(((lq5) r1.get(r6)).c, ((lq5) r5.get(r6)).c)) {
                            z3 = z8;
                            break;
                        }
                        r6++;
                    }
                } else {
                    z3 = z8;
                    break;
                }
                this.g = dq5Var2;
                return z3;
            }
        }
        return true;
    }

    @Override // defpackage.e45
    public final void b(x8a x8aVar) {
        super.b(x8aVar);
        dq5 dq5Var = this.g;
        if (dq5Var == null) {
            return;
        }
        this.h = this.i;
        List list = dq5Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            lq5 lq5Var = (lq5) list.get(i);
            boolean z = lq5Var.d;
            long j = lq5Var.a;
            boolean zA = x8aVar.a(j);
            boolean z2 = this.i;
            if ((!z && !zA) || (!z && !z2)) {
                this.d.k(j);
            }
        }
        this.i = false;
        this.j = dq5Var.f == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [ty4] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [ty4] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r8v1, types: [ku4] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [ku4] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [ku4] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void c() {
        ty4 ty4Var = this.a;
        Object[] objArr = ty4Var.U;
        int i = ty4Var.W;
        for (int i2 = 0; i2 < i; i2++) {
            ((u35) objArr[i2]).c();
        }
        ?? B = this.c;
        ?? ty4Var2 = 0;
        while (B != 0) {
            if (B instanceof oq5) {
                ((oq5) B).n0();
            } else if ((B.W & 16) != 0 && (B instanceof qb2)) {
                ku4 ku4Var = ((qb2) B).j0;
                int i3 = 0;
                ty4Var2 = ty4Var2;
                B = B;
                while (ku4Var != null) {
                    if ((ku4Var.W & 16) != 0) {
                        i3++;
                        ty4Var2 = ty4Var2;
                        if (i3 == 1) {
                            B = ku4Var;
                        } else {
                            if (ty4Var2 == 0) {
                                ty4Var2 = new ty4(new ku4[16]);
                            }
                            if (B != 0) {
                                ty4Var2.c(B);
                                B = 0;
                            }
                            ty4Var2.c(ku4Var);
                        }
                    }
                    ku4Var = ku4Var.Z;
                    ty4Var2 = ty4Var2;
                    B = B;
                }
                if (i3 == 1) {
                }
            }
            B = x99.b(ty4Var2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [ku4] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [ku4] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [ty4] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean d(x8a x8aVar) {
        u64 u64Var;
        wg4 wg4Var = this.e;
        boolean z = false;
        z = false;
        z = false;
        if (wg4Var.g() != 0) {
            ku4 ku4Var = this.c;
            if (ku4Var.h0) {
                z35 z35Var = ku4Var.b0;
                if ((z35Var == null || (u64Var = z35Var.o0) == null) ? false : u64Var.J()) {
                    dq5 dq5Var = this.g;
                    dq5Var.getClass();
                    z35 z35Var2 = this.f;
                    z35Var2.getClass();
                    long j = z35Var2.W;
                    ?? B = ku4Var;
                    ?? ty4Var = 0;
                    while (B != 0) {
                        if (B instanceof oq5) {
                            ((oq5) B).O(dq5Var, eq5.W, j);
                        } else if ((B.W & 16) != 0 && (B instanceof qb2)) {
                            ku4 ku4Var2 = ((qb2) B).j0;
                            int i = 0;
                            B = B;
                            ty4Var = ty4Var;
                            while (ku4Var2 != null) {
                                if ((ku4Var2.W & 16) != 0) {
                                    i++;
                                    ty4Var = ty4Var;
                                    if (i == 1) {
                                        B = ku4Var2;
                                    } else {
                                        if (ty4Var == 0) {
                                            ty4Var = new ty4(new ku4[16]);
                                        }
                                        if (B != 0) {
                                            ty4Var.c(B);
                                            B = 0;
                                        }
                                        ty4Var.c(ku4Var2);
                                    }
                                }
                                ku4Var2 = ku4Var2.Z;
                                B = B;
                                ty4Var = ty4Var;
                            }
                            if (i == 1) {
                            }
                        }
                        B = x99.b(ty4Var);
                    }
                    if (ku4Var.h0) {
                        ty4 ty4Var2 = this.a;
                        Object[] objArr = ty4Var2.U;
                        int i2 = ty4Var2.W;
                        for (int i3 = 0; i3 < i2; i3++) {
                            ((u35) objArr[i3]).d(x8aVar);
                        }
                    }
                    z = true;
                }
            }
        }
        b(x8aVar);
        wg4Var.a();
        this.f = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [ku4] */
    /* JADX WARN: Type inference failed for: r0v3, types: [ku4] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [ku4] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [ty4] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [ty4] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [ku4] */
    /* JADX WARN: Type inference failed for: r6v10, types: [ku4] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [ty4] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [ty4] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean e(x8a x8aVar, boolean z) {
        u64 u64Var;
        if (this.e.g() == 0) {
            return false;
        }
        ?? B = this.c;
        if (B.h0) {
            z35 z35Var = B.b0;
            if ((z35Var == null || (u64Var = z35Var.o0) == null) ? false : u64Var.J()) {
                dq5 dq5Var = this.g;
                dq5Var.getClass();
                z35 z35Var2 = this.f;
                z35Var2.getClass();
                long j = z35Var2.W;
                ?? B2 = B;
                ?? ty4Var = 0;
                while (B2 != 0) {
                    if (B2 instanceof oq5) {
                        ((oq5) B2).O(dq5Var, eq5.U, j);
                    } else if ((B2.W & 16) != 0 && (B2 instanceof qb2)) {
                        ku4 ku4Var = ((qb2) B2).j0;
                        int i = 0;
                        B2 = B2;
                        ty4Var = ty4Var;
                        while (ku4Var != null) {
                            if ((ku4Var.W & 16) != 0) {
                                i++;
                                ty4Var = ty4Var;
                                if (i == 1) {
                                    B2 = ku4Var;
                                } else {
                                    if (ty4Var == 0) {
                                        ty4Var = new ty4(new ku4[16]);
                                    }
                                    if (B2 != 0) {
                                        ty4Var.c(B2);
                                        B2 = 0;
                                    }
                                    ty4Var.c(ku4Var);
                                }
                            }
                            ku4Var = ku4Var.Z;
                            B2 = B2;
                            ty4Var = ty4Var;
                        }
                        if (i == 1) {
                        }
                    }
                    B2 = x99.b(ty4Var);
                }
                if (B.h0) {
                    ty4 ty4Var2 = this.a;
                    Object[] objArr = ty4Var2.U;
                    int i2 = ty4Var2.W;
                    for (int i3 = 0; i3 < i2; i3++) {
                        u35 u35Var = (u35) objArr[i3];
                        this.f.getClass();
                        u35Var.e(x8aVar, z);
                    }
                }
                if (B.h0) {
                    ?? ty4Var3 = 0;
                    while (B != 0) {
                        if (B instanceof oq5) {
                            ((oq5) B).O(dq5Var, eq5.V, j);
                        } else if ((B.W & 16) != 0 && (B instanceof qb2)) {
                            ku4 ku4Var2 = ((qb2) B).j0;
                            int i4 = 0;
                            B = B;
                            ty4Var3 = ty4Var3;
                            while (ku4Var2 != null) {
                                if ((ku4Var2.W & 16) != 0) {
                                    i4++;
                                    ty4Var3 = ty4Var3;
                                    if (i4 == 1) {
                                        B = ku4Var2;
                                    } else {
                                        if (ty4Var3 == 0) {
                                            ty4Var3 = new ty4(new ku4[16]);
                                        }
                                        if (B != 0) {
                                            ty4Var3.c(B);
                                            B = 0;
                                        }
                                        ty4Var3.c(ku4Var2);
                                    }
                                }
                                ku4Var2 = ku4Var2.Z;
                                B = B;
                                ty4Var3 = ty4Var3;
                            }
                            if (i4 == 1) {
                            }
                        }
                        B = x99.b(ty4Var3);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(long j, yx4 yx4Var) {
        ts8 ts8Var = this.d;
        if (ts8Var.c(j) && !yx4Var.e(this)) {
            ts8Var.k(j);
            this.e.f(j);
        }
        ty4 ty4Var = this.a;
        Object[] objArr = ty4Var.U;
        int i = ty4Var.W;
        for (int i2 = 0; i2 < i; i2++) {
            ((u35) objArr[i2]).f(j, yx4Var);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.c + ", children=" + this.a + ", pointerIds=" + this.d + ")";
    }
}
