package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ma4 implements z83 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ long V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ List X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ ma4(ArrayList arrayList, boolean z, long j, n84 n84Var) {
        this.X = arrayList;
        this.W = z;
        this.V = j;
        this.Y = n84Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [tg3] */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [jr1, rp1, xq1] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r27v4 */
    /* JADX WARN: Type inference failed for: r27v5 */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        ?? r0;
        ?? r12;
        ?? r13;
        ?? r14;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.Y;
        boolean z = this.W;
        long j = this.V;
        List list = this.X;
        switch (i) {
            case 0:
                ?? r27 = 0;
                ArrayList arrayList = (ArrayList) list;
                n84 n84Var = (n84) obj2;
                sl5 sl5Var = (sl5) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    qa4 qa4Var = (qa4) arrayList.get(i2);
                    boolean zV = n84Var.V.v();
                    boolean z2 = qa4Var.d;
                    if (qa4Var.r == Integer.MIN_VALUE) {
                        yv3.a("position() should be called first");
                    }
                    List list2 = qa4Var.c;
                    int size2 = list2.size();
                    int i3 = 0;
                    ?? r28 = r27;
                    while (i3 < size2) {
                        tl5 tl5Var = (tl5) list2.get(i3);
                        ArrayList arrayList2 = arrayList;
                        int i4 = qa4Var.s - (z2 ? tl5Var.V : tl5Var.U);
                        mm7 mm7Var2 = mm7Var;
                        int i5 = qa4Var.t;
                        int i6 = size;
                        int i7 = i2;
                        long j2 = qa4Var.w;
                        boolean z3 = zV;
                        boolean z4 = z2;
                        c84 c84VarA = qa4Var.j.a(i3, qa4Var.b);
                        if (c84VarA != null) {
                            if (z3) {
                                c84VarA.n = j2;
                                r14 = r28;
                            } else {
                                long jD = lx3.d(!lx3.b(c84VarA.n, 9223372034707292159L) ? c84VarA.n : j2, ((lx3) c84VarA.r.getValue()).a);
                                if (((qa4Var.l(j2) > i4 || qa4Var.l(jD) > i4) && (qa4Var.l(j2) < i5 || qa4Var.l(jD) < i5)) || !((Boolean) c84VarA.h.getValue()).booleanValue()) {
                                    r13 = r28;
                                } else {
                                    ?? r15 = r28;
                                    t7a.e(c84VarA.a, r15, r15, new a84(c84VarA, r15, 1), 3);
                                    r13 = r15;
                                }
                                j2 = jD;
                                r14 = r13;
                            }
                            r0 = c84VarA.o;
                            r12 = r14;
                        } else {
                            n84Var = n84Var;
                            list2 = list2;
                            size2 = size2;
                            ?? r16 = r28;
                            r0 = r16;
                            r12 = r16;
                        }
                        if (z) {
                            j2 = (((long) (z4 ? (int) (j2 >> 32) : (qa4Var.r - ((int) (j2 >> 32))) - (z4 ? tl5Var.V : tl5Var.U))) << 32) | (((long) (z4 ? (qa4Var.r - ((int) (j2 & 4294967295L))) - (z4 ? tl5Var.V : tl5Var.U) : (int) (j2 & 4294967295L))) & 4294967295L);
                        }
                        long jD2 = lx3.d(j2, j);
                        if (!z3 && c84VarA != null) {
                            c84VarA.m = jD2;
                        }
                        if (r0 != 0) {
                            sl5.r(sl5Var, tl5Var, jD2, r0);
                        } else {
                            sl5.p(sl5Var, tl5Var, jD2);
                        }
                        i3++;
                        arrayList = arrayList2;
                        size = i6;
                        r28 = r12;
                        mm7Var = mm7Var2;
                        i2 = i7;
                        zV = z3;
                        z2 = z4;
                        n84Var = n84Var;
                        list2 = list2;
                        size2 = size2;
                    }
                    i2++;
                    r27 = r28;
                }
                return mm7Var;
            default:
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                float fB = 1.0f - xu9.b(((Number) ((x83) obj2).c()).floatValue(), 0.0f, 1.0f);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() >> 32)) / 48.0f;
                float f = 0.55f * fIntBitsToFloat;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) * 0.5f;
                float fC = lj2Var.C(2.0f);
                int size3 = 48 - list.size();
                int i8 = size3 < 0 ? 0 : size3;
                ArrayList arrayList3 = new ArrayList(i8);
                float f2 = 0.0f;
                for (int i9 = 0; i9 < i8; i9++) {
                    arrayList3.add(Float.valueOf(0.0f));
                }
                ArrayList arrayListU = df1.U(arrayList3, df1.i0(48, list));
                int size4 = arrayListU.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size4) {
                    Object obj3 = arrayListU.get(i11);
                    i11++;
                    int i12 = i10 + 1;
                    if (i10 < 0) {
                        qz8.q();
                        throw null;
                    }
                    ArrayList arrayList4 = arrayListU;
                    float fB2 = xu9.b(((Number) obj3).floatValue(), f2, 1.0f) * fIntBitsToFloat2;
                    if (fB2 < fC) {
                        fB2 = fC;
                    }
                    float fX = uq1.x(fIntBitsToFloat, f, 2.0f, (i10 + fB) * fIntBitsToFloat);
                    if (z) {
                        fX = (Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - fX) - f;
                    }
                    long jB = ef1.b(0.35f, j);
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fX)) << 32) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) - fB2) - lj2Var.C(6.0f))) & 4294967295L);
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(fB2)) & 4294967295L);
                    float f3 = f / 2.0f;
                    lj2.K(lj2Var, jB, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), null, 0.0f, 240);
                    fIntBitsToFloat = fIntBitsToFloat;
                    f = f;
                    i10 = i12;
                    fB = fB;
                    arrayListU = arrayList4;
                    f2 = 0.0f;
                }
                return mm7Var;
        }
    }

    public /* synthetic */ ma4(List list, long j, boolean z, x83 x83Var) {
        this.X = list;
        this.V = j;
        this.W = z;
        this.Y = x83Var;
    }
}
