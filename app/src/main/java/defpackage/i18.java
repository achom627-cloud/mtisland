package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i18 {
    public static final is a = new is(3);
    public static final is b = new is(2);
    public static final js c = new js();
    public static final tm9 d;
    public static final m7a e;
    public static final k6a f;
    public static final /* synthetic */ int g = 0;

    static {
        int i = 10;
        d = new tm9(i);
        e = new m7a(i);
        f = new k6a(i);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    public static Object a(zh4 zh4Var, ji4 ji4Var, float f2, ii4 ii4Var, float f3, fi4 fi4Var, sp1 sp1Var, int i) {
        float fB;
        int i2 = (i & 2) != 0 ? zh4Var.i() : 1;
        int iIntValue = (i & 4) != 0 ? ((Number) zh4Var.W.getValue()).intValue() : Integer.MAX_VALUE;
        boolean zBooleanValue = (i & 8) != 0 ? ((Boolean) zh4Var.X.getValue()).booleanValue() : false;
        float fK = (i & 16) != 0 ? zh4Var.k() : f2;
        ii4 ii4VarE = (i & 32) != 0 ? zh4Var.e() : ii4Var;
        if ((i & 64) != 0) {
            fB = 0.0f;
            if (fK < 0.0f && ji4Var == null) {
                fB = 1.0f;
            } else if (ji4Var != null) {
                if (fK < 0.0f) {
                    if (ii4VarE != null) {
                        fB = ii4VarE.a(ji4Var);
                    } else {
                        fB = 1.0f;
                    }
                } else if (ii4VarE != null) {
                    fB = ii4VarE.b(ji4Var);
                }
            }
        } else {
            fB = f3;
        }
        Object objB = az4.b(zh4Var.h0, new vh4(zh4Var, i2, iIntValue, zBooleanValue, fK, ii4VarE, ji4Var, fB, false, false, (i & 256) != 0 ? fi4.U : fi4Var, null), sp1Var);
        return objB == hr1.U ? objB : mm7.a;
    }

    public static void b(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float f2 = (i - i3) / 2.0f;
        if (!z) {
            int length = iArr.length;
            int i5 = 0;
            while (i2 < length) {
                int i6 = iArr[i2];
                iArr2[i5] = Math.round(f2);
                f2 += i6;
                i2++;
                i5++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i7 = iArr[length2];
            iArr2[length2] = Math.round(f2);
            f2 += i7;
        }
    }

    public static void c(int i, int[] iArr, int[] iArr2, boolean z) {
        if (iArr.length == 0) {
            return;
        }
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float fMax = (i - i3) / Math.max(iArr.length - 1, 1);
        float f2 = (z && iArr.length == 1) ? fMax : 0.0f;
        if (z) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i5 = iArr[length];
                iArr2[length] = Math.round(f2);
                f2 += i5 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i6 = 0;
        while (i2 < length2) {
            int i7 = iArr[i2];
            iArr2[i6] = Math.round(f2);
            f2 += i7 + fMax;
            i2++;
            i6++;
        }
    }

    public static void d(int i, int[] iArr, int[] iArr2, boolean z) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        float length = (i - i3) / (iArr.length + 1);
        if (z) {
            float f2 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i5 = iArr[length2];
                iArr2[length2] = Math.round(f2);
                f2 += i5 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f3 = length;
        int i6 = 0;
        while (i2 < length3) {
            int i7 = iArr[i2];
            iArr2[i6] = Math.round(f3);
            f3 += i7 + length;
            i2++;
            i6++;
        }
    }

    public static Object e(zh4 zh4Var, ji4 ji4Var, float f2, e67 e67Var, int i) {
        if ((i & 1) != 0) {
            ji4Var = zh4Var.g();
        }
        Object objB = az4.b(zh4Var.h0, new yh4(zh4Var, ji4Var, f2, (i & 4) != 0 ? zh4Var.i() : 1, !(f2 == zh4Var.j()), null), e67Var);
        return objB == hr1.U ? objB : mm7.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [z83] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [ku4] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [ku4] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [ty4] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static final void f(ob2 ob2Var, Object obj, z83 z83Var) {
        gb gbVar;
        if (!((ku4) ob2Var).U.h0) {
            vv3.b("visitAncestors called on an unattached node");
        }
        ku4 ku4Var = ((ku4) ob2Var).U.Y;
        u64 u64VarH = x99.h(ob2Var);
        while (u64VarH != null) {
            if ((((ku4) u64VarH.z0.g).X & 262144) != 0) {
                while (ku4Var != null) {
                    if ((ku4Var.W & 262144) != 0) {
                        ?? B = ku4Var;
                        ?? ty4Var = 0;
                        while (B != 0) {
                            if (B instanceof oi7) {
                                oi7 oi7Var = (oi7) B;
                                if (!(obj.equals(oi7Var.t()) ? ((Boolean) z83Var.n(oi7Var)).booleanValue() : true)) {
                                    return;
                                }
                            } else if ((B.W & 262144) != 0 && (B instanceof qb2)) {
                                ku4 ku4Var2 = ((qb2) B).j0;
                                int i = 0;
                                B = B;
                                ty4Var = ty4Var;
                                while (ku4Var2 != null) {
                                    if ((ku4Var2.W & 262144) != 0) {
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
                    }
                    ku4Var = ku4Var.Y;
                }
            }
            u64VarH = u64VarH.u();
            ku4Var = (u64VarH == null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, ob2, oi7] */
    /* JADX WARN: Type inference failed for: r11v0, types: [z83] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [ku4] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [ku4] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [ty4] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final void g(oi7 oi7Var, z83 z83Var) {
        gb gbVar;
        ku4 ku4Var = (ku4) oi7Var;
        if (!ku4Var.U.h0) {
            vv3.b("visitAncestors called on an unattached node");
        }
        ku4 ku4Var2 = ku4Var.U.Y;
        u64 u64VarH = x99.h(oi7Var);
        while (u64VarH != null) {
            if ((((ku4) u64VarH.z0.g).X & 262144) != 0) {
                while (ku4Var2 != null) {
                    if ((ku4Var2.W & 262144) != 0) {
                        ?? B = ku4Var2;
                        ?? ty4Var = 0;
                        while (B != 0) {
                            boolean zBooleanValue = true;
                            if (B instanceof oi7) {
                                oi7 oi7Var2 = (oi7) B;
                                if (oz3.d(oi7Var.t(), oi7Var2.t()) && oi7Var.getClass() == oi7Var2.getClass()) {
                                    zBooleanValue = ((Boolean) z83Var.n(oi7Var2)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else if ((B.W & 262144) != 0 && (B instanceof qb2)) {
                                ku4 ku4Var3 = ((qb2) B).j0;
                                int i = 0;
                                B = B;
                                ty4Var = ty4Var;
                                while (ku4Var3 != null) {
                                    if ((ku4Var3.W & 262144) != 0) {
                                        i++;
                                        ty4Var = ty4Var;
                                        if (i == 1) {
                                            B = ku4Var3;
                                        } else {
                                            if (ty4Var == 0) {
                                                ty4Var = new ty4(new ku4[16]);
                                            }
                                            if (B != 0) {
                                                ty4Var.c(B);
                                                B = 0;
                                            }
                                            ty4Var.c(ku4Var3);
                                        }
                                    }
                                    ku4Var3 = ku4Var3.Z;
                                    B = B;
                                    ty4Var = ty4Var;
                                }
                                if (i == 1) {
                                }
                            }
                            B = x99.b(ty4Var);
                        }
                    }
                    ku4Var2 = ku4Var2.Y;
                }
            }
            u64VarH = u64VarH.u();
            ku4Var2 = (u64VarH == null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [z83] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [ku4] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [ku4] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [ty4] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public static final void h(ku4 ku4Var, String str, z83 z83Var) {
        if (!ku4Var.U.h0) {
            vv3.b("visitSubtreeIf called on an unattached node");
        }
        ty4 ty4Var = new ty4(new ku4[16]);
        ku4 ku4Var2 = ku4Var.U;
        ku4 ku4Var3 = ku4Var2.Z;
        if (ku4Var3 == null) {
            x99.a(ty4Var, ku4Var2);
        } else {
            ty4Var.c(ku4Var3);
        }
        while (true) {
            int i = ty4Var.W;
            if (i == 0) {
                return;
            }
            ku4 ku4Var4 = (ku4) ty4Var.n(i - 1);
            if ((ku4Var4.X & 262144) != 0) {
                ku4 ku4Var5 = ku4Var4;
                while (true) {
                    if (ku4Var5 != null && ku4Var5.h0) {
                        if ((ku4Var5.W & 262144) != 0) {
                            ?? B = ku4Var5;
                            ?? ty4Var2 = 0;
                            while (B != 0) {
                                if (B instanceof oi7) {
                                    oi7 oi7Var = (oi7) B;
                                    ni7 ni7Var = str.equals(oi7Var.t()) ? (ni7) z83Var.n(oi7Var) : ni7.U;
                                    if (ni7Var != ni7.W) {
                                        if (ni7Var == ni7.V) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((B.W & 262144) != 0 && (B instanceof qb2)) {
                                    ku4 ku4Var6 = ((qb2) B).j0;
                                    int i2 = 0;
                                    B = B;
                                    ty4Var2 = ty4Var2;
                                    while (ku4Var6 != null) {
                                        if ((ku4Var6.W & 262144) != 0) {
                                            i2++;
                                            ty4Var2 = ty4Var2;
                                            if (i2 == 1) {
                                                B = ku4Var6;
                                            } else {
                                                if (ty4Var2 == 0) {
                                                    ty4Var2 = new ty4(new ku4[16]);
                                                }
                                                if (B != 0) {
                                                    ty4Var2.c(B);
                                                    B = 0;
                                                }
                                                ty4Var2.c(ku4Var6);
                                            }
                                        }
                                        ku4Var6 = ku4Var6.Z;
                                        B = B;
                                        ty4Var2 = ty4Var2;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                B = x99.b(ty4Var2);
                            }
                        }
                        ku4Var5 = ku4Var5.Z;
                    }
                }
            }
            x99.a(ty4Var, ku4Var4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, oi7] */
    /* JADX WARN: Type inference failed for: r13v0, types: [z83] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [ku4] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [ku4] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [ty4] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static final void i(oi7 oi7Var, z83 z83Var) {
        ku4 ku4Var = (ku4) oi7Var;
        if (!ku4Var.U.h0) {
            vv3.b("visitSubtreeIf called on an unattached node");
        }
        ty4 ty4Var = new ty4(new ku4[16]);
        ku4 ku4Var2 = ku4Var.U;
        ku4 ku4Var3 = ku4Var2.Z;
        if (ku4Var3 == null) {
            x99.a(ty4Var, ku4Var2);
        } else {
            ty4Var.c(ku4Var3);
        }
        while (true) {
            int i = ty4Var.W;
            if (i == 0) {
                return;
            }
            ku4 ku4Var4 = (ku4) ty4Var.n(i - 1);
            if ((ku4Var4.X & 262144) != 0) {
                ku4 ku4Var5 = ku4Var4;
                while (true) {
                    if (ku4Var5 != null && ku4Var5.h0) {
                        if ((ku4Var5.W & 262144) != 0) {
                            ?? B = ku4Var5;
                            ?? ty4Var2 = 0;
                            while (B != 0) {
                                if (B instanceof oi7) {
                                    oi7 oi7Var2 = (oi7) B;
                                    ni7 ni7Var = (oz3.d(oi7Var.t(), oi7Var2.t()) && oi7Var.getClass() == oi7Var2.getClass()) ? (ni7) z83Var.n(oi7Var2) : ni7.U;
                                    if (ni7Var != ni7.W) {
                                        if (ni7Var == ni7.V) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((B.W & 262144) != 0 && (B instanceof qb2)) {
                                    ku4 ku4Var6 = ((qb2) B).j0;
                                    int i2 = 0;
                                    B = B;
                                    ty4Var2 = ty4Var2;
                                    while (ku4Var6 != null) {
                                        if ((ku4Var6.W & 262144) != 0) {
                                            i2++;
                                            ty4Var2 = ty4Var2;
                                            if (i2 == 1) {
                                                B = ku4Var6;
                                            } else {
                                                if (ty4Var2 == 0) {
                                                    ty4Var2 = new ty4(new ku4[16]);
                                                }
                                                if (B != 0) {
                                                    ty4Var2.c(B);
                                                    B = 0;
                                                }
                                                ty4Var2.c(ku4Var6);
                                            }
                                        }
                                        ku4Var6 = ku4Var6.Z;
                                        B = B;
                                        ty4Var2 = ty4Var2;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                B = x99.b(ty4Var2);
                            }
                        }
                        ku4Var5 = ku4Var5.Z;
                    }
                }
            }
            x99.a(ty4Var, ku4Var4);
        }
    }
}
