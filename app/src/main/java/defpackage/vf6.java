package defpackage;

import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vf6 {
    public final /* synthetic */ wf6 a;

    public vf6(wf6 wf6Var) {
        this.a = wf6Var;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:104:0x0209  */
    /* JADX WARN: Code duplicated, block: B:106:0x020e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0216  */
    /* JADX WARN: Code duplicated, block: B:109:0x021a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0226  */
    /* JADX WARN: Code duplicated, block: B:114:0x022b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0233  */
    /* JADX WARN: Code duplicated, block: B:117:0x0237  */
    /* JADX WARN: Code duplicated, block: B:119:0x023a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x0240  */
    /* JADX WARN: Code duplicated, block: B:125:0x0248  */
    /* JADX WARN: Code duplicated, block: B:130:0x0269  */
    /* JADX WARN: Code duplicated, block: B:141:0x0291  */
    /* JADX WARN: Code duplicated, block: B:152:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:163:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:168:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:171:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:56:0x0107  */
    /* JADX WARN: Code duplicated, block: B:57:0x010a  */
    /* JADX WARN: Code duplicated, block: B:67:0x013c A[PHI: r8
      0x013c: PHI (r8v9 float) = (r8v8 float), (r8v12 float) binds: [B:76:0x016a, B:65:0x0135] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x013f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0147  */
    /* JADX WARN: Code duplicated, block: B:80:0x0188  */
    public final long a(int i, long j) {
        long j2;
        float fIntBitsToFloat;
        int i2;
        float fH;
        float fIntBitsToFloat2;
        long jFloatToRawIntBits;
        long jG;
        long jG2;
        boolean z;
        boolean zF;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        wf6 wf6Var = this.a;
        wf6Var.j = i;
        ie ieVar = wf6Var.b;
        if (ieVar == null || !wf6Var.b()) {
            return wf6Var.d(wf6Var.k, j, i);
        }
        int i5 = wf6Var.j;
        wv5 wv5Var = wf6Var.m;
        tm2 tm2Var = ieVar.c;
        if (ht6.f(ieVar.g)) {
            return ((p95) wv5Var.n(new p95(j))).a;
        }
        if (!ieVar.f) {
            if (tm2.g(tm2Var.f)) {
                ieVar.g(0L);
            }
            if (tm2.g(tm2Var.g)) {
                ieVar.h(0L);
            }
            if (tm2.g(tm2Var.d)) {
                ieVar.i(0L);
            }
            if (tm2.g(tm2Var.e)) {
                ieVar.f(0L);
            }
            ieVar.f = true;
        }
        int i6 = qf.a;
        float f = i5 == 2 ? 4.0f : 1.0f;
        long jI = p95.i(f, j);
        int i7 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i7) != 0.0f) {
            if (!tm2.g(tm2Var.d) || Float.intBitsToFloat(i7) >= 0.0f) {
                j2 = 4294967295L;
                if (tm2.g(tm2Var.e) && Float.intBitsToFloat(i7) > 0.0f) {
                    float f2 = ieVar.f(jI);
                    if (!tm2.g(tm2Var.e)) {
                        tm2Var.b().finish();
                    }
                    fIntBitsToFloat = f2 == Float.intBitsToFloat((int) (jI & 4294967295L)) ? Float.intBitsToFloat(i7) : f2 / f;
                }
            } else {
                float fI = ieVar.i(jI);
                j2 = 4294967295L;
                if (!tm2.g(tm2Var.d)) {
                    tm2Var.e().finish();
                }
                fIntBitsToFloat = fI == Float.intBitsToFloat((int) (jI & 4294967295L)) ? Float.intBitsToFloat(i7) : fI / f;
            }
            i2 = (int) (j >> 32);
            if (Float.intBitsToFloat(i2) != 0.0f) {
                fIntBitsToFloat2 = 0.0f;
            } else if (!tm2.g(tm2Var.f) && Float.intBitsToFloat(i2) < 0.0f) {
                fH = ieVar.g(jI);
                if (!tm2.g(tm2Var.f)) {
                    tm2Var.c().finish();
                }
                if (fH == Float.intBitsToFloat((int) (jI >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                } else {
                    fIntBitsToFloat2 = fH / f;
                }
            } else if (tm2.g(tm2Var.g) || Float.intBitsToFloat(i2) <= 0.0f) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fH = ieVar.h(jI);
                if (!tm2.g(tm2Var.g)) {
                    tm2Var.d().finish();
                }
                if (fH == Float.intBitsToFloat((int) (jI >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                } else {
                    fIntBitsToFloat2 = fH / f;
                }
            }
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2);
            if (!p95.c(jFloatToRawIntBits, 0L)) {
                ieVar.d();
            }
            jG = p95.g(j, jFloatToRawIntBits);
            long j3 = ((p95) wv5Var.n(new p95(jG))).a;
            jG2 = p95.g(jG, j3);
            if ((Float.intBitsToFloat((int) (jG >> 32)) == 0.0f || Float.intBitsToFloat((int) (jG & j2)) != 0.0f) && ((Float.intBitsToFloat((int) (j3 >> 32)) != 0.0f || Float.intBitsToFloat((int) (j3 & j2)) != 0.0f) && (tm2.g(tm2Var.f) || tm2.g(tm2Var.d) || tm2.g(tm2Var.g) || tm2.g(tm2Var.e)))) {
                ieVar.a();
            }
            if (i5 == 1) {
                i3 = (int) (jG2 >> 32);
                if (Float.intBitsToFloat(i3) > 0.5f) {
                    ieVar.g(jG2);
                } else {
                    if (Float.intBitsToFloat(i3) < -0.5f) {
                        ieVar.h(jG2);
                    } else {
                        z3 = false;
                    }
                    i4 = (int) (jG2 & j2);
                    if (Float.intBitsToFloat(i4) > 0.5f) {
                        ieVar.i(jG2);
                    } else {
                        if (Float.intBitsToFloat(i4) < -0.5f) {
                            ieVar.f(jG2);
                        } else {
                            z4 = false;
                        }
                        if (!z3 || z4) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    z4 = true;
                    if (z3) {
                    }
                    z = true;
                }
                z3 = true;
                i4 = (int) (jG2 & j2);
                if (Float.intBitsToFloat(i4) > 0.5f) {
                    ieVar.i(jG2);
                } else {
                    if (Float.intBitsToFloat(i4) < -0.5f) {
                        ieVar.f(jG2);
                    } else {
                        z4 = false;
                    }
                    if (z3) {
                    }
                    z = true;
                }
                z4 = true;
                if (z3) {
                }
                z = true;
            } else {
                z = false;
            }
            if (!p95.c(jG, 0L)) {
                if (tm2.f(tm2Var.f) || Float.intBitsToFloat(i2) >= 0.0f) {
                    zF = false;
                } else {
                    EdgeEffect edgeEffectC = tm2Var.c();
                    Float.intBitsToFloat(i2);
                    edgeEffectC.onRelease();
                    zF = tm2.f(tm2Var.f);
                }
                if (tm2.f(tm2Var.g) && Float.intBitsToFloat(i2) > 0.0f) {
                    EdgeEffect edgeEffectD = tm2Var.d();
                    Float.intBitsToFloat(i2);
                    edgeEffectD.onRelease();
                    if (!zF || tm2.f(tm2Var.g)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (tm2.f(tm2Var.d) && Float.intBitsToFloat(i7) < 0.0f) {
                    EdgeEffect edgeEffectE = tm2Var.e();
                    Float.intBitsToFloat(i7);
                    edgeEffectE.onRelease();
                    if (!zF || tm2.f(tm2Var.d)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (tm2.f(tm2Var.e) && Float.intBitsToFloat(i7) > 0.0f) {
                    EdgeEffect edgeEffectB = tm2Var.b();
                    Float.intBitsToFloat(i7);
                    edgeEffectB.onRelease();
                    if (!zF || tm2.f(tm2Var.e)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (!zF || z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z = z2;
            }
            if (z) {
                ieVar.d();
            }
            return p95.h(jFloatToRawIntBits, j3);
        }
        j2 = 4294967295L;
        fIntBitsToFloat = 0.0f;
        i2 = (int) (j >> 32);
        if (Float.intBitsToFloat(i2) != 0.0f) {
            fIntBitsToFloat2 = 0.0f;
        } else if (!tm2.g(tm2Var.f)) {
            if (tm2.g(tm2Var.g)) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fIntBitsToFloat2 = 0.0f;
            }
        } else if (tm2.g(tm2Var.g)) {
            fIntBitsToFloat2 = 0.0f;
        } else {
            fIntBitsToFloat2 = 0.0f;
        }
        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2);
        if (!p95.c(jFloatToRawIntBits, 0L)) {
            ieVar.d();
        }
        jG = p95.g(j, jFloatToRawIntBits);
        long j4 = ((p95) wv5Var.n(new p95(jG))).a;
        jG2 = p95.g(jG, j4);
        if (Float.intBitsToFloat((int) (jG >> 32)) == 0.0f) {
            ieVar.a();
        } else {
            ieVar.a();
        }
        if (i5 == 1) {
            i3 = (int) (jG2 >> 32);
            if (Float.intBitsToFloat(i3) > 0.5f) {
                ieVar.g(jG2);
            } else {
                if (Float.intBitsToFloat(i3) < -0.5f) {
                    ieVar.h(jG2);
                } else {
                    z3 = false;
                }
                i4 = (int) (jG2 & j2);
                if (Float.intBitsToFloat(i4) > 0.5f) {
                    ieVar.i(jG2);
                } else {
                    if (Float.intBitsToFloat(i4) < -0.5f) {
                        ieVar.f(jG2);
                    } else {
                        z4 = false;
                    }
                    if (z3) {
                    }
                    z = true;
                }
                z4 = true;
                if (z3) {
                }
                z = true;
            }
            z3 = true;
            i4 = (int) (jG2 & j2);
            if (Float.intBitsToFloat(i4) > 0.5f) {
                ieVar.i(jG2);
            } else {
                if (Float.intBitsToFloat(i4) < -0.5f) {
                    ieVar.f(jG2);
                } else {
                    z4 = false;
                }
                if (z3) {
                }
                z = true;
            }
            z4 = true;
            if (z3) {
            }
            z = true;
        } else {
            z = false;
        }
        if (!p95.c(jG, 0L)) {
            if (tm2.f(tm2Var.f)) {
                zF = false;
            } else {
                zF = false;
            }
            if (tm2.f(tm2Var.g)) {
                EdgeEffect edgeEffectD2 = tm2Var.d();
                Float.intBitsToFloat(i2);
                edgeEffectD2.onRelease();
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (tm2.f(tm2Var.d)) {
                EdgeEffect edgeEffectE2 = tm2Var.e();
                Float.intBitsToFloat(i7);
                edgeEffectE2.onRelease();
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (tm2.f(tm2Var.e)) {
                EdgeEffect edgeEffectB2 = tm2Var.b();
                Float.intBitsToFloat(i7);
                edgeEffectB2.onRelease();
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (zF) {
                z2 = true;
            } else {
                z2 = true;
            }
            z = z2;
        }
        if (z) {
            ieVar.d();
        }
        return p95.h(jFloatToRawIntBits, j4);
    }
}
