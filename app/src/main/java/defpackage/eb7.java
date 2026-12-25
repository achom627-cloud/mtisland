package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class eb7 implements sn4 {
    public final boolean a;
    public final ab7 b;
    public final va7 c;
    public final va7 d;
    public final va7 e;
    public final wf5 f;
    public final float g;

    public eb7(boolean z, ab7 ab7Var, va7 va7Var, va7 va7Var2, va7 va7Var3, wf5 wf5Var, float f) {
        this.a = z;
        this.b = ab7Var;
        this.c = va7Var;
        this.d = va7Var2;
        this.e = va7Var3;
        this.f = wf5Var;
        this.g = f;
    }

    public static int e(List list, int i, n93 n93Var) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj7 = list.get(i2);
            if (oz3.d(o8a.b((nn4) obj7), "TextField")) {
                int iIntValue = ((Number) n93Var.k(obj7, Integer.valueOf(i))).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    obj = null;
                    if (i3 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i3);
                    if (oz3.d(o8a.b((nn4) obj2), "Label")) {
                        break;
                    }
                    i3++;
                }
                nn4 nn4Var = (nn4) obj2;
                int iIntValue2 = nn4Var != null ? ((Number) n93Var.k(nn4Var, Integer.valueOf(i))).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i4);
                    if (oz3.d(o8a.b((nn4) obj3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                nn4 nn4Var2 = (nn4) obj3;
                int iIntValue3 = nn4Var2 != null ? ((Number) n93Var.k(nn4Var2, Integer.valueOf(i))).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i5);
                    if (oz3.d(o8a.b((nn4) obj4), "Prefix")) {
                        break;
                    }
                    i5++;
                }
                nn4 nn4Var3 = (nn4) obj4;
                int iIntValue4 = nn4Var3 != null ? ((Number) n93Var.k(nn4Var3, Integer.valueOf(i))).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i6);
                    if (oz3.d(o8a.b((nn4) obj5), "Suffix")) {
                        break;
                    }
                    i6++;
                }
                nn4 nn4Var4 = (nn4) obj5;
                int iIntValue5 = nn4Var4 != null ? ((Number) n93Var.k(nn4Var4, Integer.valueOf(i))).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i7);
                    if (oz3.d(o8a.b((nn4) obj6), "Leading")) {
                        break;
                    }
                    i7++;
                }
                nn4 nn4Var5 = (nn4) obj6;
                int iIntValue6 = nn4Var5 != null ? ((Number) n93Var.k(nn4Var5, Integer.valueOf(i))).intValue() : 0;
                int size7 = list.size();
                for (int i8 = 0; i8 < size7; i8++) {
                    Object obj8 = list.get(i8);
                    if (oz3.d(o8a.b((nn4) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                nn4 nn4Var6 = (nn4) obj;
                int i9 = iIntValue4 + iIntValue5;
                return jn1.g(Math.max(iIntValue + i9, Math.max((nn4Var6 != null ? ((Number) n93Var.k(nn4Var6, Integer.valueOf(i))).intValue() : 0) + i9, iIntValue2)) + iIntValue6 + iIntValue3, jn1.b(0, 0, 0, 0, 15));
            }
        }
        je4.b("Collection contains no element matching the predicate.");
        ev2.q();
        return 0;
    }

    public static final int h(eb7 eb7Var, int i, int i2, tl5 tl5Var) {
        return eb7Var.a ? Math.round(((i - tl5Var.V) / 2.0f) * 1.0f) : i2;
    }

    @Override // defpackage.sn4
    public final int a(fz3 fz3Var, List list, int i) {
        return d(fz3Var, list, i, new nj6(27));
    }

    @Override // defpackage.sn4
    public final int b(fz3 fz3Var, List list, int i) {
        return e(list, i, new db7(0, (byte) 0));
    }

    public final int c(fz3 fz3Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, float f) {
        wf5 wf5Var = this.f;
        int iW = fz3Var.W(wf5Var.a() + wf5Var.d());
        int[] iArr = {i7, i5, i6, q58.f(f, i2, 0)};
        for (int i9 = 0; i9 < 4; i9++) {
            i = Math.max(i, iArr[i9]);
        }
        return jn1.f(Math.max(i3, Math.max(i4, iW + (i2 > 0 ? Math.max(fz3Var.W(this.g * 2.0f), q58.f(new ns1(0.3f, 0.0f, 0.8f, 0.15f).a(f), 0, i2)) : 0) + i)) + i8, j);
    }

    public final int d(fz3 fz3Var, List list, int i, n93 n93Var) {
        Object obj;
        int i2;
        int iIntValue;
        int iC;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int i3;
        Object obj5;
        int i4;
        Object obj6;
        Object obj7;
        int size = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i5);
            if (oz3.d(o8a.b((nn4) obj), "Leading")) {
                break;
            }
            i5++;
        }
        nn4 nn4Var = (nn4) obj;
        if (nn4Var != null) {
            i2 = i;
            iC = o8a.c(i2, nn4Var.c0(Integer.MAX_VALUE));
            iIntValue = ((Number) n93Var.k(nn4Var, Integer.valueOf(i2))).intValue();
        } else {
            i2 = i;
            iIntValue = 0;
            iC = i2;
        }
        int size2 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i6);
            if (oz3.d(o8a.b((nn4) obj2), "Trailing")) {
                break;
            }
            i6++;
        }
        nn4 nn4Var2 = (nn4) obj2;
        if (nn4Var2 != null) {
            iC = o8a.c(iC, nn4Var2.c0(Integer.MAX_VALUE));
            iIntValue2 = ((Number) n93Var.k(nn4Var2, Integer.valueOf(i2))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i7);
            if (oz3.d(o8a.b((nn4) obj3), "Label")) {
                break;
            }
            i7++;
        }
        Object obj8 = (nn4) obj3;
        int iIntValue3 = obj8 != null ? ((Number) n93Var.k(obj8, Integer.valueOf(iC))).intValue() : 0;
        int size4 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i8);
            if (oz3.d(o8a.b((nn4) obj4), "Prefix")) {
                break;
            }
            i8++;
        }
        nn4 nn4Var3 = (nn4) obj4;
        if (nn4Var3 != null) {
            int iIntValue4 = ((Number) n93Var.k(nn4Var3, Integer.valueOf(iC))).intValue();
            iC = o8a.c(iC, nn4Var3.c0(Integer.MAX_VALUE));
            i3 = iIntValue4;
        } else {
            i3 = 0;
        }
        int size5 = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i9);
            if (oz3.d(o8a.b((nn4) obj5), "Suffix")) {
                break;
            }
            i9++;
        }
        nn4 nn4Var4 = (nn4) obj5;
        if (nn4Var4 != null) {
            int iIntValue5 = ((Number) n93Var.k(nn4Var4, Integer.valueOf(iC))).intValue();
            iC = o8a.c(iC, nn4Var4.c0(Integer.MAX_VALUE));
            i4 = iIntValue5;
        } else {
            i4 = 0;
        }
        int size6 = list.size();
        for (int i10 = 0; i10 < size6; i10++) {
            Object obj9 = list.get(i10);
            if (oz3.d(o8a.b((nn4) obj9), "TextField")) {
                int iIntValue6 = ((Number) n93Var.k(obj9, Integer.valueOf(iC))).intValue();
                int size7 = list.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i11);
                    if (oz3.d(o8a.b((nn4) obj6), "Hint")) {
                        break;
                    }
                    i11++;
                }
                Object obj10 = (nn4) obj6;
                int iIntValue7 = obj10 != null ? ((Number) n93Var.k(obj10, Integer.valueOf(iC))).intValue() : 0;
                int size8 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i12);
                    if (oz3.d(o8a.b((nn4) obj7), "Supporting")) {
                        break;
                    }
                    i12++;
                }
                Object obj11 = (nn4) obj7;
                return c(fz3Var, iIntValue6, iIntValue3, iIntValue, iIntValue2, i3, i4, iIntValue7, obj11 != null ? ((Number) n93Var.k(obj11, Integer.valueOf(i2))).intValue() : 0, jn1.b(0, 0, 0, 0, 15), this.c.a());
            }
        }
        je4.b("Collection contains no element matching the predicate.");
        ev2.q();
        return 0;
    }

    @Override // defpackage.sn4
    public final un4 f(final vn4 vn4Var, List list, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i;
        Object obj6;
        Object obj7;
        tl5 tl5Var;
        int i2;
        tl5 tl5Var2;
        int i3;
        float f;
        int i4;
        int i5;
        float fA = this.c.a();
        wf5 wf5Var = this.f;
        final int iW = vn4Var.W(wf5Var.d());
        int iW2 = vn4Var.W(wf5Var.a());
        long jA = in1.a(j, 0, 0, 0, 0, 10);
        int size = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i6);
            if (oz3.d(z99.b((nn4) obj), "Leading")) {
                break;
            }
            i6++;
        }
        nn4 nn4Var = (nn4) obj;
        tl5 tl5VarE = nn4Var != null ? nn4Var.e(jA) : null;
        int i7 = tl5VarE != null ? tl5VarE.U : 0;
        int iMax = Math.max(0, tl5VarE != null ? tl5VarE.V : 0);
        int size2 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i8);
            if (oz3.d(z99.b((nn4) obj2), "Trailing")) {
                break;
            }
            i8++;
        }
        nn4 nn4Var2 = (nn4) obj2;
        tl5 tl5VarE2 = nn4Var2 != null ? nn4Var2.e(jn1.j(-i7, 0, 2, jA)) : null;
        int i9 = i7 + (tl5VarE2 != null ? tl5VarE2.U : 0);
        int iMax2 = Math.max(iMax, tl5VarE2 != null ? tl5VarE2.V : 0);
        int size3 = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i10);
            if (oz3.d(z99.b((nn4) obj3), "Prefix")) {
                break;
            }
            i10++;
        }
        nn4 nn4Var3 = (nn4) obj3;
        tl5 tl5VarE3 = nn4Var3 != null ? nn4Var3.e(jn1.j(-i9, 0, 2, jA)) : null;
        int i11 = (tl5VarE3 != null ? tl5VarE3.U : 0) + i9;
        int iMax3 = Math.max(iMax2, tl5VarE3 != null ? tl5VarE3.V : 0);
        int size4 = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i12);
            if (oz3.d(z99.b((nn4) obj4), "Suffix")) {
                break;
            }
            i12++;
        }
        nn4 nn4Var4 = (nn4) obj4;
        tl5 tl5VarE4 = nn4Var4 != null ? nn4Var4.e(jn1.j(-i11, 0, 2, jA)) : null;
        int i13 = i11 + (tl5VarE4 != null ? tl5VarE4.U : 0);
        int iMax4 = Math.max(iMax3, tl5VarE4 != null ? tl5VarE4.V : 0);
        int size5 = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i14);
            int i15 = size5;
            if (oz3.d(z99.b((nn4) obj5), "Label")) {
                break;
            }
            i14++;
            size5 = i15;
        }
        nn4 nn4Var5 = (nn4) obj5;
        final j26 j26Var = new j26();
        int i16 = -i13;
        j26Var.U = nn4Var5 != null ? nn4Var5.e(jn1.i(i16, -iW2, jA)) : null;
        int size6 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size6) {
                i = iW2;
                obj6 = null;
                break;
            }
            obj6 = list.get(i17);
            i = iW2;
            if (oz3.d(z99.b((nn4) obj6), "Supporting")) {
                break;
            }
            i17++;
            iW2 = i;
        }
        nn4 nn4Var6 = (nn4) obj6;
        int iE0 = nn4Var6 != null ? nn4Var6.e0(in1.j(j)) : 0;
        tl5 tl5Var3 = (tl5) j26Var.U;
        int i18 = iW + (tl5Var3 != null ? tl5Var3.V : 0);
        long jI = jn1.i(i16, ((-i18) - i) - iE0, in1.a(j, 0, 0, 0, 0, 11));
        int size7 = list.size();
        int i19 = 0;
        while (i19 < size7) {
            int i20 = i18;
            nn4 nn4Var7 = (nn4) list.get(i19);
            int i21 = size7;
            float f2 = fA;
            if (oz3.d(z99.b(nn4Var7), "TextField")) {
                final tl5 tl5VarE5 = nn4Var7.e(jI);
                long jA2 = in1.a(jI, 0, 0, 0, 0, 14);
                int size8 = list.size();
                int i22 = 0;
                while (true) {
                    if (i22 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i22);
                    int i23 = size8;
                    int i24 = i22;
                    if (oz3.d(z99.b((nn4) obj7), "Hint")) {
                        break;
                    }
                    i22 = i24 + 1;
                    size8 = i23;
                }
                nn4 nn4Var8 = (nn4) obj7;
                tl5 tl5VarE6 = nn4Var8 != null ? nn4Var8.e(jA2) : null;
                int iMax5 = Math.max(iMax4, Math.max(tl5VarE5.V, tl5VarE6 != null ? tl5VarE6.V : 0) + i20 + i);
                int i25 = tl5VarE != null ? tl5VarE.U : 0;
                int i26 = tl5VarE2 != null ? tl5VarE2.U : 0;
                int i27 = tl5VarE3 != null ? tl5VarE3.U : 0;
                int i28 = tl5VarE4 != null ? tl5VarE4.U : 0;
                int i29 = i26;
                int i30 = tl5VarE5.U;
                tl5 tl5Var4 = (tl5) j26Var.U;
                int i31 = i27 + i28;
                final int iG = jn1.g(Math.max(i30 + i31, Math.max((tl5VarE6 != null ? tl5VarE6.U : 0) + i31, tl5Var4 != null ? tl5Var4.U : 0)) + i25 + i29, j);
                tl5 tl5VarE7 = nn4Var6 != null ? nn4Var6.e(in1.a(jn1.j(0, -iMax5, 1, jA), 0, iG, 0, 0, 9)) : null;
                int i32 = tl5VarE7 != null ? tl5VarE7.V : 0;
                int i33 = tl5VarE5.V;
                tl5 tl5Var5 = (tl5) j26Var.U;
                int i34 = tl5Var5 != null ? tl5Var5.V : 0;
                int i35 = tl5VarE != null ? tl5VarE.V : 0;
                int i36 = tl5VarE2 != null ? tl5VarE2.V : 0;
                int i37 = tl5VarE3 != null ? tl5VarE3.V : 0;
                final tl5 tl5Var6 = tl5VarE2;
                if (tl5VarE4 != null) {
                    tl5 tl5Var7 = tl5VarE3;
                    i2 = tl5VarE4.V;
                    tl5Var = tl5Var7;
                } else {
                    tl5Var = tl5VarE3;
                    i2 = 0;
                }
                final tl5 tl5Var8 = tl5Var;
                if (tl5VarE6 != null) {
                    i3 = tl5VarE6.V;
                    tl5Var2 = tl5VarE;
                } else {
                    tl5Var2 = tl5VarE;
                    i3 = 0;
                }
                if (tl5VarE7 != null) {
                    f = f2;
                    i4 = tl5VarE7.V;
                    i5 = 0;
                } else {
                    f = f2;
                    i4 = 0;
                    i5 = 0;
                }
                final int iC = c(vn4Var, i33, i34, i35, i36, i37, i2, i3, i4, j, f);
                final int i38 = iC - i32;
                int size9 = list.size();
                int i39 = i5;
                while (i39 < size9) {
                    nn4 nn4Var9 = (nn4) list.get(i39);
                    if (oz3.d(z99.b(nn4Var9), "Container")) {
                        final tl5 tl5VarE8 = nn4Var9.e(jn1.a(iG != 2147483647 ? iG : i5, iG, i38 != Integer.MAX_VALUE ? i38 : i5, i38));
                        final tl5 tl5Var9 = tl5Var2;
                        final tl5 tl5Var10 = tl5VarE6;
                        final tl5 tl5Var11 = tl5VarE7;
                        final float f3 = f;
                        final tl5 tl5Var12 = tl5VarE4;
                        return vn4Var.p0(iG, iC, lr2.U, new z83() { // from class: cb7
                            /* JADX WARN: Code duplicated, block: B:20:0x009a  */
                            @Override // defpackage.z83
                            public final Object n(Object obj8) {
                                int i40;
                                int iW3;
                                int i41;
                                z20 z20Var;
                                tl5 tl5Var13;
                                int i42;
                                eb7 eb7Var = this;
                                final va7 va7Var = eb7Var.e;
                                final va7 va7Var2 = eb7Var.d;
                                sl5 sl5Var = (sl5) obj8;
                                j26 j26Var2 = j26Var;
                                Object obj9 = j26Var2.U;
                                int i43 = iG;
                                int i44 = iC;
                                tl5 tl5Var14 = tl5VarE5;
                                tl5 tl5Var15 = tl5Var10;
                                tl5 tl5Var16 = tl5Var9;
                                tl5 tl5Var17 = tl5Var6;
                                tl5 tl5Var18 = tl5Var8;
                                tl5 tl5Var19 = tl5Var12;
                                tl5 tl5Var20 = tl5VarE8;
                                tl5 tl5Var21 = tl5Var11;
                                if (obj9 != null) {
                                    boolean z = eb7Var.a;
                                    int i45 = iW;
                                    if (z) {
                                        iW3 = Math.round(((i38 - ((tl5) obj9).V) / 2.0f) * 1.0f);
                                    } else {
                                        iW3 = sl5Var.W(eb7Var.g) + i45;
                                    }
                                    tl5 tl5Var22 = (tl5) j26Var2.U;
                                    int i46 = tl5Var22.V + i45;
                                    d64 layoutDirection = vn4Var.getLayoutDirection();
                                    ab7 ab7Var = eb7Var.b;
                                    sl5Var.i(tl5Var20, 0, 0, 0.0f);
                                    int i47 = i44 - (tl5Var21 != null ? tl5Var21.V : 0);
                                    if (tl5Var16 != null) {
                                        sl5.l(sl5Var, tl5Var16, 0, Math.round(((i47 - tl5Var16.V) / 2.0f) * 1.0f));
                                    }
                                    float f4 = f3;
                                    int iF = q58.f(f4, iW3, i45);
                                    if (layoutDirection == d64.U) {
                                        if (tl5Var16 != null) {
                                            i41 = tl5Var16.U;
                                        } else {
                                            i41 = 0;
                                        }
                                    } else if (tl5Var17 != null) {
                                        i41 = tl5Var17.U;
                                    } else {
                                        i41 = 0;
                                    }
                                    int i48 = i41;
                                    int iA = ab7Var.b.a(tl5Var22.U, (i43 - (tl5Var16 != null ? tl5Var16.U : 0)) - (tl5Var17 != null ? tl5Var17.U : 0), layoutDirection) + i48;
                                    if (ab7Var instanceof ab7) {
                                        z20Var = ab7Var.a;
                                    } else {
                                        e83.y(ab7Var, "Unknown position: ");
                                        z20Var = null;
                                    }
                                    sl5Var.i(tl5Var22, q58.f(f4, iA, z20Var.a(tl5Var22.U, (i43 - (tl5Var16 != null ? tl5Var16.U : 0)) - (tl5Var17 != null ? tl5Var17.U : 0), layoutDirection) + i48), iF, 0.0f);
                                    if (tl5Var18 != null) {
                                        final int i49 = 4;
                                        tl5Var13 = tl5Var18;
                                        i42 = i46;
                                        sl5.m(sl5Var, tl5Var13, tl5Var16 != null ? tl5Var16.U : 0, i42, new z83() { // from class: bb7
                                            @Override // defpackage.z83
                                            public final Object n(Object obj10) {
                                                int i50 = i49;
                                                mm7 mm7Var = mm7.a;
                                                va7 va7Var3 = va7Var;
                                                v66 v66Var = (v66) obj10;
                                                switch (i50) {
                                                    case 0:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 1:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 2:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 3:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 4:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    default:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                }
                                                return mm7Var;
                                            }
                                        }, 4);
                                    } else {
                                        tl5Var13 = tl5Var18;
                                        i42 = i46;
                                    }
                                    int i50 = (tl5Var16 != null ? tl5Var16.U : 0) + (tl5Var13 != null ? tl5Var13.U : 0);
                                    sl5.l(sl5Var, tl5Var14, i50, i42);
                                    if (tl5Var15 != null) {
                                        final int i51 = 5;
                                        sl5.m(sl5Var, tl5Var15, i50, i42, new z83() { // from class: bb7
                                            @Override // defpackage.z83
                                            public final Object n(Object obj10) {
                                                int i52 = i51;
                                                mm7 mm7Var = mm7.a;
                                                va7 va7Var3 = va7Var2;
                                                v66 v66Var = (v66) obj10;
                                                switch (i52) {
                                                    case 0:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 1:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 2:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 3:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 4:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    default:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                }
                                                return mm7Var;
                                            }
                                        }, 4);
                                    }
                                    if (tl5Var19 != null) {
                                        int i52 = (i43 - (tl5Var17 != null ? tl5Var17.U : 0)) - tl5Var19.U;
                                        final int i53 = 0;
                                        sl5.m(sl5Var, tl5Var19, i52, i42, new z83() { // from class: bb7
                                            @Override // defpackage.z83
                                            public final Object n(Object obj10) {
                                                int i54 = i53;
                                                mm7 mm7Var = mm7.a;
                                                va7 va7Var3 = va7Var;
                                                v66 v66Var = (v66) obj10;
                                                switch (i54) {
                                                    case 0:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 1:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 2:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 3:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 4:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    default:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                }
                                                return mm7Var;
                                            }
                                        }, 4);
                                    }
                                    if (tl5Var17 != null) {
                                        sl5.l(sl5Var, tl5Var17, i43 - tl5Var17.U, Math.round(((i47 - tl5Var17.V) / 2.0f) * 1.0f));
                                    }
                                    if (tl5Var21 != 0) {
                                        sl5.l(sl5Var, tl5Var21, 0, i47);
                                    }
                                } else {
                                    float fB = sl5Var.b();
                                    sl5.k(sl5Var, tl5Var20, 0L);
                                    int i54 = i44 - (tl5Var21 != null ? tl5Var21.V : 0);
                                    int i55 = ln4.i(eb7Var.f.d() * fB);
                                    if (tl5Var16 != null) {
                                        sl5.l(sl5Var, tl5Var16, 0, Math.round(((i54 - tl5Var16.V) / 2.0f) * 1.0f));
                                    }
                                    if (tl5Var18 != null) {
                                        int i56 = tl5Var16 != null ? tl5Var16.U : 0;
                                        int iH = eb7.h(eb7Var, i54, i55, tl5Var18);
                                        final int i57 = 1;
                                        z83 z83Var = new z83() { // from class: bb7
                                            @Override // defpackage.z83
                                            public final Object n(Object obj10) {
                                                int i58 = i57;
                                                mm7 mm7Var = mm7.a;
                                                va7 va7Var3 = va7Var;
                                                v66 v66Var = (v66) obj10;
                                                switch (i58) {
                                                    case 0:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 1:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 2:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 3:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 4:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    default:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                }
                                                return mm7Var;
                                            }
                                        };
                                        i40 = i55;
                                        sl5Var = sl5Var;
                                        sl5.m(sl5Var, tl5Var18, i56, iH, z83Var, 4);
                                    } else {
                                        i40 = i55;
                                    }
                                    int i58 = (tl5Var16 != null ? tl5Var16.U : 0) + (tl5Var18 != null ? tl5Var18.U : 0);
                                    sl5.l(sl5Var, tl5Var14, i58, eb7.h(eb7Var, i54, i40, tl5Var14));
                                    if (tl5Var15 != null) {
                                        final int i59 = 2;
                                        sl5.m(sl5Var, tl5Var15, i58, eb7.h(eb7Var, i54, i40, tl5Var15), new z83() { // from class: bb7
                                            @Override // defpackage.z83
                                            public final Object n(Object obj10) {
                                                int i510 = i59;
                                                mm7 mm7Var = mm7.a;
                                                va7 va7Var3 = va7Var2;
                                                v66 v66Var = (v66) obj10;
                                                switch (i510) {
                                                    case 0:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 1:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 2:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 3:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 4:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    default:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                }
                                                return mm7Var;
                                            }
                                        }, 4);
                                    }
                                    if (tl5Var19 != null) {
                                        int i60 = (i43 - (tl5Var17 != null ? tl5Var17.U : 0)) - tl5Var19.U;
                                        int iH2 = eb7.h(eb7Var, i54, i40, tl5Var19);
                                        final int i61 = 3;
                                        sl5.m(sl5Var, tl5Var19, i60, iH2, new z83() { // from class: bb7
                                            @Override // defpackage.z83
                                            public final Object n(Object obj10) {
                                                int i510 = i61;
                                                mm7 mm7Var = mm7.a;
                                                va7 va7Var3 = va7Var;
                                                v66 v66Var = (v66) obj10;
                                                switch (i510) {
                                                    case 0:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 1:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 2:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 3:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    case 4:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                    default:
                                                        v66Var.c(va7Var3.a());
                                                        break;
                                                }
                                                return mm7Var;
                                            }
                                        }, 4);
                                    }
                                    if (tl5Var17 != null) {
                                        sl5.l(sl5Var, tl5Var17, i43 - tl5Var17.U, Math.round(((i54 - tl5Var17.V) / 2.0f) * 1.0f));
                                    }
                                    if (r0 != 0) {
                                        sl5.l(sl5Var, tl5Var21, 0, i54);
                                    }
                                }
                                return mm7.a;
                            }
                        });
                    }
                    i39++;
                    i38 = i38;
                }
                je4.b("Collection contains no element matching the predicate.");
                ev2.q();
                return null;
            }
            fA = f2;
            i19++;
            size7 = i21;
            i18 = i20;
            tl5VarE = tl5VarE;
            jI = jI;
        }
        je4.b("Collection contains no element matching the predicate.");
        ev2.q();
        return null;
    }

    @Override // defpackage.sn4
    public final int g(fz3 fz3Var, List list, int i) {
        return d(fz3Var, list, i, new nj6(28));
    }

    @Override // defpackage.sn4
    public final int i(fz3 fz3Var, List list, int i) {
        return e(list, i, new nj6(29));
    }
}
