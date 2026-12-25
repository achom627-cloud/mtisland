package defpackage;

import android.media.MediaPlayer;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qp2 implements z83 {
    public final /* synthetic */ int U = 2;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ qp2(x83 x83Var, lj ljVar, lj ljVar2, lj ljVar3, boolean z) {
        this.W = x83Var;
        this.X = ljVar;
        this.Y = ljVar2;
        this.Z = ljVar3;
        this.V = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [ec4, mh4] */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        float f;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z = this.V;
        Object obj2 = this.Z;
        Object obj3 = this.Y;
        Object obj4 = this.X;
        Object obj5 = this.W;
        switch (i) {
            case 0:
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                rs1 rs1Var = (rs1) ((x83) obj5).c();
                long jFloatToRawIntBits = ((p95) ((lj) obj4).e()).a;
                long jFloatToRawIntBits2 = ((p95) ((lj) obj3).e()).a;
                float fFloatValue = ((Number) ((lj) obj2).e()).floatValue();
                if (!pt0.e(rs1Var) || Float.intBitsToFloat((int) (v66Var.l0 >> 32)) <= 0.0f || Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L)) <= 0.0f || (p95.c(jFloatToRawIntBits, 0L) && p95.c(jFloatToRawIntBits2, 0L) && fFloatValue == 0.0f)) {
                    v66Var.r(1.0f);
                    v66Var.s(1.0f);
                    v66Var.F(0.0f);
                    v66Var.I(0.0f);
                    v66Var.c(1.0f);
                } else {
                    if (z) {
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
                        if (fIntBitsToFloat2 < 0.0f) {
                            fIntBitsToFloat2 = 0.0f;
                        }
                        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32));
                        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L));
                        if (fIntBitsToFloat4 < 0.0f) {
                            fIntBitsToFloat4 = 0.0f;
                        }
                        jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat3) << 32);
                    }
                    if (z) {
                        jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
                    }
                    x16 x16VarA = pt0.a(rs1Var);
                    float f2 = x16VarA.a;
                    float f3 = x16VarA.c;
                    float f4 = x16VarA.b;
                    float f5 = x16VarA.d;
                    float fB = xu9.b(0.4f, 0.0f, 1.0f);
                    float f6 = 1.0f - (0.03f * fFloatValue);
                    long jC = x16VarA.c();
                    long j = jFloatToRawIntBits;
                    v66Var.D(hz4.b(Float.intBitsToFloat((int) (jC >> 32)) / Float.intBitsToFloat((int) (v66Var.l0 >> 32)), Float.intBitsToFloat((int) (jC & 4294967295L)) / Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L))));
                    if (z) {
                        float fB2 = xu9.b(0.15f, 0.0f, 1.0f);
                        int i2 = (int) (j >> 32);
                        float f7 = 1.0f - fB2;
                        float fAbs = Math.abs(Float.intBitsToFloat(i2)) * f7;
                        float fAbs2 = Math.abs(Float.intBitsToFloat((int) (j & 4294967295L))) * f7;
                        float f8 = (((fAbs - (fAbs2 * fB)) / (f3 - f2)) + 1.0f) * f6;
                        float f9 = f5 - f4;
                        float f10 = (((fAbs2 - (fAbs * fB)) / f9) + 1.0f) * f6;
                        v66Var.r(f8);
                        v66Var.s(f10);
                        v66Var.F(Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)) + ((fB2 + 1.0f) * Float.intBitsToFloat(i2) * 0.5f));
                        v66Var.I((f10 - 1.0f) * f9 * 0.5f);
                        f = 1.0f;
                    } else {
                        float fB3 = xu9.b(0.15f, 0.0f, 1.0f);
                        int i3 = (int) (j >> 32);
                        float f11 = 1.0f - fB3;
                        float fAbs3 = Math.abs(Float.intBitsToFloat(i3)) * f11;
                        f = 1.0f;
                        int i4 = (int) (j & 4294967295L);
                        float fAbs4 = Math.abs(Float.intBitsToFloat(i4)) * f11;
                        v66Var.r((((fAbs3 - (fAbs4 * fB)) / (f3 - f2)) + 1.0f) * f6);
                        float f12 = f5 - f4;
                        v66Var.s((((fAbs4 - (fAbs3 * fB)) / f12) + 1.0f) * f6);
                        float f13 = fB3 + 1.0f;
                        v66Var.F(Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)) + (Float.intBitsToFloat(i3) * f13 * 0.5f));
                        v66Var.I((Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)) + ((Float.intBitsToFloat(i4) * f13) * 0.5f)) - (((1.0f - f6) * f12) * 0.5f));
                    }
                    v66Var.c(f);
                }
                return mm7Var;
            case 1:
                fc4 fc4Var = (fc4) obj5;
                final oy4 oy4Var = (oy4) obj4;
                final oy4 oy4Var2 = (oy4) obj3;
                final oy4 oy4Var3 = (oy4) obj2;
                final kf2 kf2Var = (kf2) obj;
                kf2Var.getClass();
                final boolean z2 = this.V;
                ?? r11 = new cc4(kf2Var, z2, oy4Var, oy4Var2, oy4Var3) { // from class: mh4
                    public final /* synthetic */ boolean U;
                    public final /* synthetic */ oy4 V;
                    public final /* synthetic */ oy4 W;
                    public final /* synthetic */ oy4 X;

                    {
                        this.U = z2;
                        this.V = oy4Var;
                        this.W = oy4Var2;
                        this.X = oy4Var3;
                    }

                    @Override // defpackage.cc4
                    public final void r(fc4 fc4Var2, rb4 rb4Var) {
                        MediaPlayer mediaPlayer;
                        int i5 = th4.a[rb4Var.ordinal()];
                        oy4 oy4Var4 = this.V;
                        try {
                            if (i5 == 1) {
                                MediaPlayer mediaPlayer2 = (MediaPlayer) oy4Var4.getValue();
                                if (mediaPlayer2 != null) {
                                    mediaPlayer2.pause();
                                    return;
                                }
                                return;
                            }
                            oy4 oy4Var5 = this.W;
                            if (i5 != 2) {
                                if (i5 != 3) {
                                    return;
                                }
                                qj7.c(oy4Var4, this.X, oy4Var5);
                            } else if (this.U && ((Boolean) oy4Var5.getValue()).booleanValue() && (mediaPlayer = (MediaPlayer) oy4Var4.getValue()) != null) {
                                mediaPlayer.start();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                };
                fc4Var.i().a(r11);
                return new sh4(fc4Var, r11, oy4Var, oy4Var3, oy4Var2);
            case 2:
                uz4 uz4Var = (uz4) obj;
                uz4Var.getClass();
                ((f26) obj5).U = true;
                ((f26) obj4).U = true;
                ((b05) obj3).q(uz4Var, z, (rs) obj2);
                return mm7Var;
            default:
                hb4 hb4Var = (hb4) obj5;
                r43 r43Var = (r43) obj4;
                rb7 rb7Var = (rb7) obj3;
                s95 s95Var = (s95) obj2;
                p95 p95Var = (p95) obj;
                if (hb4Var.b()) {
                    bx6 bx6Var = hb4Var.c;
                    if (bx6Var != null) {
                        ((sb2) bx6Var).b();
                    }
                } else {
                    r43.a(r43Var);
                }
                if (hb4Var.b() && z) {
                    if (hb4Var.a() != ci3.V) {
                        tc7 tc7VarD = hb4Var.d();
                        if (tc7VarD != null) {
                            long j2 = p95Var.a;
                            ds1 ds1Var = hb4Var.d;
                            bq1 bq1Var = hb4Var.v;
                            int iK = s95Var.k(tc7VarD.b(j2, true));
                            bq1Var.n(ac7.a((ac7) ds1Var.V, null, faa.a(iK, iK), 5));
                            if (hb4Var.a.a.V.length() > 0) {
                                hb4Var.k.setValue(ci3.W);
                            }
                        }
                    } else {
                        rb7Var.g(p95Var);
                    }
                }
                return mm7Var;
        }
    }

    public /* synthetic */ qp2(hb4 hb4Var, r43 r43Var, boolean z, rb7 rb7Var, s95 s95Var) {
        this.W = hb4Var;
        this.X = r43Var;
        this.V = z;
        this.Y = rb7Var;
        this.Z = s95Var;
    }

    public /* synthetic */ qp2(fc4 fc4Var, boolean z, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3) {
        this.W = fc4Var;
        this.V = z;
        this.X = oy4Var;
        this.Y = oy4Var2;
        this.Z = oy4Var3;
    }

    public /* synthetic */ qp2(f26 f26Var, f26 f26Var2, b05 b05Var, boolean z, rs rsVar) {
        this.W = f26Var;
        this.X = f26Var2;
        this.Y = b05Var;
        this.V = z;
        this.Z = rsVar;
    }
}
