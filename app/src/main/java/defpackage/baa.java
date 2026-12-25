package defpackage;

import android.graphics.RectF;
import android.hardware.camera2.CameraCharacteristics;
import android.text.Layout;
import java.text.Bidi;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class baa {
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(ic4 ic4Var, sp1 sp1Var) throws Throwable {
        oc4 oc4Var;
        ic4 ic4Var2;
        j26 j26Var;
        Throwable th;
        ec4 ec4Var;
        ec4 ec4Var2;
        if (sp1Var instanceof oc4) {
            oc4Var = (oc4) sp1Var;
            int i = oc4Var.a0;
            if ((i & Integer.MIN_VALUE) != 0) {
                oc4Var.a0 = i - Integer.MIN_VALUE;
            } else {
                oc4Var = new oc4(sp1Var);
            }
        } else {
            oc4Var = new oc4(sp1Var);
        }
        Object obj = oc4Var.Z;
        int i2 = oc4Var.a0;
        mm7 mm7Var = mm7.a;
        if (i2 != 0) {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j26Var = oc4Var.Y;
            ic4Var2 = oc4Var.X;
            try {
                fy9.e(obj);
                ec4Var2 = (ec4) j26Var.U;
                if (ec4Var2 != null) {
                    ic4Var2.f(ec4Var2);
                }
                return mm7Var;
            } catch (Throwable th2) {
                th = th2;
                ec4Var = (ec4) j26Var.U;
                if (ec4Var != null) {
                    ic4Var2.f(ec4Var);
                }
                throw th;
            }
        }
        fy9.e(obj);
        if (ic4Var.h.compareTo(sb4.X) >= 0) {
            return mm7Var;
        }
        j26 j26Var2 = new j26();
        try {
            oc4Var.X = ic4Var;
            oc4Var.Y = j26Var2;
            oc4Var.a0 = 1;
            wl0 wl0Var = new wl0(1, o6a.c(oc4Var));
            wl0Var.x();
            pc4 pc4Var = new pc4(wl0Var);
            j26Var2.U = pc4Var;
            ic4Var.a(pc4Var);
            Object objV = wl0Var.v();
            hr1 hr1Var = hr1.U;
            if (objV == hr1Var) {
                return hr1Var;
            }
            ic4Var2 = ic4Var;
            j26Var = j26Var2;
            ec4Var2 = (ec4) j26Var.U;
            if (ec4Var2 != null) {
                ic4Var2.f(ec4Var2);
            }
            return mm7Var;
        } catch (Throwable th3) {
            ic4Var2 = ic4Var;
            j26Var = j26Var2;
            th = th3;
            ec4Var = (ec4) j26Var.U;
            if (ec4Var != null) {
                ic4Var2.f(ec4Var);
            }
            throw th;
        }
    }

    public static final ct b(vi0 vi0Var) {
        vi0Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES;
        key.getClass();
        Object objC = ((if0) vi0Var).c(key);
        Object obj = {0};
        if (objC != null) {
            obj = objC;
        }
        return new ct((int[]) obj);
    }

    public static final ct c(vi0 vi0Var) {
        vi0Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES;
        key.getClass();
        Object objC = ((if0) vi0Var).c(key);
        Object obj = {0};
        if (objC != null) {
            obj = objC;
        }
        return new ct((int[]) obj);
    }

    public static final ct d(vi0 vi0Var) {
        vi0Var.getClass();
        CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES;
        key.getClass();
        Object objC = ((if0) vi0Var).c(key);
        Object obj = {0};
        if (objC != null) {
            obj = objC;
        }
        return new ct((int[]) obj);
    }

    public static final float e(int i, int i2, float[] fArr) {
        return fArr[((i - i2) * 2) + 1];
    }

    /* JADX WARN: Code duplicated, block: B:144:0x025e A[EDGE_INSN: B:144:0x025e->B:171:0x02ba BREAK  A[LOOP:5: B:154:0x027a->B:206:0x027a]] */
    /* JADX WARN: Code duplicated, block: B:86:0x01a6  */
    public static final int f(qc7 qc7Var, Layout layout, kf1 kf1Var, int i, RectF rectF, pg6 pg6Var, a0 a0Var, boolean z) {
        f64[] f64VarArr;
        f64[] f64VarArr2;
        int i2;
        int iG;
        int i3;
        int i4;
        int iF;
        Bidi bidiCreateLineBidi;
        float fA;
        float fA2;
        float fA3;
        int lineTop = layout.getLineTop(i);
        int lineBottom = layout.getLineBottom(i);
        int lineStart = layout.getLineStart(i);
        int lineEnd = layout.getLineEnd(i);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i5 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i5];
        Layout layout2 = qc7Var.f;
        int lineStart2 = layout2.getLineStart(i);
        int iF2 = qc7Var.f(i);
        if (i5 < (iF2 - lineStart2) * 2) {
            wv3.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        el3 el3Var = new el3(qc7Var);
        boolean z2 = false;
        boolean z3 = layout2.getParagraphDirection(i) == 1;
        int i6 = 0;
        while (lineStart2 < iF2) {
            boolean zIsRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z3 && !zIsRtlCharAt) {
                fA = el3Var.a(lineStart2, z2, z2, true);
                fA3 = el3Var.a(lineStart2 + 1, true, true, true);
            } else if (z3 && zIsRtlCharAt) {
                fA3 = el3Var.a(lineStart2, false, false, false);
                fA = el3Var.a(lineStart2 + 1, true, true, false);
            } else {
                if (zIsRtlCharAt) {
                    fA2 = el3Var.a(lineStart2, false, false, true);
                    fA = el3Var.a(lineStart2 + 1, true, true, true);
                } else {
                    fA = el3Var.a(lineStart2, false, false, false);
                    fA2 = el3Var.a(lineStart2 + 1, true, true, false);
                }
                fA3 = fA2;
            }
            fArr[i6] = fA;
            fArr[i6 + 1] = fA3;
            i6 += 2;
            lineStart2++;
            z3 = z3;
            z2 = false;
        }
        Layout layout3 = (Layout) kf1Var.V;
        int lineStart3 = layout3.getLineStart(i);
        int lineEnd2 = layout3.getLineEnd(i);
        int iD = kf1Var.D(lineStart3, false);
        int iE = kf1Var.E(iD);
        int i7 = lineStart3 - iE;
        int i8 = lineEnd2 - iE;
        Bidi bidiW = kf1Var.w(iD);
        if (bidiW == null || (bidiCreateLineBidi = bidiW.createLineBidi(i7, i8)) == null) {
            f64VarArr = new f64[]{new f64(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        } else {
            int runCount = bidiCreateLineBidi.getRunCount();
            f64VarArr = new f64[runCount];
            int i9 = 0;
            while (i9 < runCount) {
                int i10 = runCount;
                f64VarArr[i9] = new f64(bidiCreateLineBidi.getRunStart(i9) + lineStart3, bidiCreateLineBidi.getRunLimit(i9) + lineStart3, bidiCreateLineBidi.getRunLevel(i9) % 2 == 1);
                i9++;
                runCount = i10;
            }
        }
        mx3 ox3Var = z ? new ox3(0, f64VarArr.length - 1, 1) : new mx3(f64VarArr.length - 1, 0, -1);
        int i11 = ox3Var.U;
        int i12 = ox3Var.V;
        int i13 = ox3Var.W;
        if ((i13 <= 0 || i11 > i12) && (i13 >= 0 || i12 > i11)) {
            return -1;
        }
        while (true) {
            f64 f64Var = f64VarArr[i11];
            boolean z4 = f64Var.c;
            int iP = f64Var.a;
            int iQ = f64Var.b;
            float f = z4 ? fArr[((iQ - 1) - lineStart) * 2] : fArr[(iP - lineStart) * 2];
            float fE = z4 ? e(iP, lineStart, fArr) : e(iQ - 1, lineStart, fArr);
            float f2 = rectF.left;
            int i14 = i13;
            if (!z) {
                f64VarArr2 = f64VarArr;
                if (fE < f2) {
                    iQ = -1;
                    break;
                }
                float f3 = rectF.right;
                if (f <= f3) {
                    if ((z4 || f3 < fE) && (!z4 || f2 > f)) {
                        int i15 = iQ;
                        int i16 = iP;
                        while (i15 - i16 > 1) {
                            int i17 = (i15 + i16) / 2;
                            float f4 = fArr[(i17 - lineStart) * 2];
                            int i18 = i15;
                            if ((z4 || f4 <= rectF.right) && (!z4 || f4 >= rectF.left)) {
                                i15 = i18;
                                i16 = i17;
                            } else {
                                i15 = i17;
                            }
                        }
                        i2 = z4 ? i15 : i16;
                    } else {
                        i2 = iQ - 1;
                    }
                    int iF3 = pg6Var.f(i2 + 1);
                    if (iF3 == -1 || (iG = pg6Var.g(iF3)) <= iP) {
                        iQ = -1;
                        break;
                    }
                    if (iF3 < iP) {
                        iF3 = iP;
                    }
                    if (iG <= iQ) {
                        iQ = iG;
                    }
                    RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                    int iF4 = iF3;
                    while (true) {
                        rectF2.left = z4 ? fArr[((iQ - 1) - lineStart) * 2] : fArr[(iF4 - lineStart) * 2];
                        rectF2.right = z4 ? e(iF4, lineStart, fArr) : e(iQ - 1, lineStart, fArr);
                        if (((Boolean) a0Var.k(rectF2, rectF)).booleanValue()) {
                            break;
                        }
                        iQ = pg6Var.q(iQ);
                        if (iQ == -1 || iQ <= iP) {
                            iQ = -1;
                            break;
                        }
                        iF4 = pg6Var.f(iQ);
                        if (iF4 < iP) {
                            iF4 = iP;
                        }
                    }
                } else {
                    iQ = -1;
                    break;
                }
                iP = iQ;
            } else {
                if (fE < f2) {
                    f64VarArr2 = f64VarArr;
                    iP = -1;
                    break;
                }
                float f5 = rectF.right;
                if (f <= f5) {
                    if ((z4 || f2 > f) && (!z4 || f5 < fE)) {
                        int i19 = iQ;
                        int i20 = iP;
                        while (true) {
                            i3 = i19;
                            if (i19 - i20 <= 1) {
                                break;
                            }
                            int i21 = (i3 + i20) / 2;
                            float f6 = fArr[(i21 - lineStart) * 2];
                            if ((z4 || f6 <= rectF.left) && (!z4 || f6 >= rectF.right)) {
                                i19 = i3;
                                i20 = i21;
                            } else {
                                i19 = i21;
                            }
                        }
                        i4 = z4 ? i3 : i20;
                    } else {
                        i4 = iP;
                    }
                    int iG2 = pg6Var.g(i4);
                    if (iG2 != -1 && (iF = pg6Var.f(iG2)) < iQ) {
                        if (iF >= iP) {
                            iP = iF;
                        }
                        if (iG2 > iQ) {
                            iG2 = iQ;
                        }
                        f64VarArr2 = f64VarArr;
                        RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                        int iG3 = iG2;
                        while (true) {
                            rectF3.left = z4 ? fArr[((iG3 - 1) - lineStart) * 2] : fArr[(iP - lineStart) * 2];
                            rectF3.right = z4 ? e(iP, lineStart, fArr) : e(iG3 - 1, lineStart, fArr);
                            if (((Boolean) a0Var.k(rectF3, rectF)).booleanValue()) {
                                break;
                            }
                            iP = pg6Var.p(iP);
                            if (iP != -1 && iP < iQ) {
                                iG3 = pg6Var.g(iP);
                                if (iG3 > iQ) {
                                    iG3 = iQ;
                                }
                            }
                        }
                    } else {
                        f64VarArr2 = f64VarArr;
                    }
                    iP = -1;
                    break;
                } else {
                    f64VarArr2 = f64VarArr;
                    iP = -1;
                    break;
                }
            }
            if (iP >= 0) {
                return iP;
            }
            if (i11 == i12) {
                return -1;
            }
            i11 += i14;
            i13 = i14;
            f64VarArr = f64VarArr2;
        }
    }

    public static final int g(vi0 vi0Var, int i) {
        vi0Var.getClass();
        if (b(vi0Var).contains(Integer.valueOf(i))) {
            return i;
        }
        return b(vi0Var).contains(1) ? 1 : 0;
    }
}
