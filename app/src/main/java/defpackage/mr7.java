package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mr7 extends dr7 {
    public final zg3 b;
    public String c;
    public boolean d;
    public final jj2 e;
    public x83 f;
    public final ji5 g;
    public o40 h;
    public final ji5 i;
    public long j;
    public float k;
    public float l;
    public final lr7 m;

    public mr7(zg3 zg3Var) {
        this.b = zg3Var;
        zg3Var.i = new lr7(this, 0);
        this.c = "";
        this.d = true;
        this.e = new jj2();
        this.f = new gg1(2);
        this.g = a5a.k(null);
        this.i = a5a.k(new ht6(0L));
        this.j = 9205357640488583168L;
        this.k = 1.0f;
        this.l = 1.0f;
        this.m = new lr7(this, 1);
    }

    @Override // defpackage.dr7
    public final void a(lj2 lj2Var) {
        e(lj2Var, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:34:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:51:0x010b  */
    public final void e(lj2 lj2Var, float f, o40 o40Var) {
        int i;
        o40 o40Var2;
        ye yeVarB;
        char c;
        long j;
        long jB;
        o40 o40Var3;
        int i2;
        int i3;
        zg3 zg3Var = this.b;
        boolean z = zg3Var.d;
        ji5 ji5Var = this.g;
        if (!z || zg3Var.e == 16) {
            i = 0;
        } else {
            o40 o40Var4 = (o40) ji5Var.getValue();
            int i4 = as7.a;
            if (!(o40Var4 instanceof o40) ? o40Var4 == null : (i3 = o40Var4.c) == 5 || i3 == 3) {
                i = 0;
            } else if (!(o40Var instanceof o40) ? o40Var == null : (i2 = o40Var.c) == 5 || i2 == 3) {
                i = 0;
            } else {
                i = 1;
            }
        }
        boolean z2 = this.d;
        jj2 jj2Var = this.e;
        if (z2 || !ht6.a(this.j, lj2Var.d())) {
            if (i == 1) {
                jB = zg3Var.e;
                int i5 = as7.a;
                if (ef1.e(jB) != 1.0f) {
                    jB = ef1.b(1.0f, jB);
                }
                o40Var2 = new o40(5, jB);
            } else {
                o40Var2 = null;
            }
            this.h = o40Var2;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() >> 32));
            ji5 ji5Var2 = this.i;
            this.k = fIntBitsToFloat / Float.intBitsToFloat((int) (((ht6) ji5Var2.getValue()).a >> 32));
            this.l = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) / Float.intBitsToFloat((int) (((ht6) ji5Var2.getValue()).a & 4294967295L));
            long jCeil = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (lj2Var.d() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L))))) & 4294967295L);
            d64 layoutDirection = lj2Var.getLayoutDirection();
            yeVarB = jj2Var.a;
            yb ybVarA = jj2Var.b;
            if (yeVarB != null || ybVarA == null) {
                c = ' ';
                j = 4294967295L;
            } else {
                int i6 = (int) (jCeil >> 32);
                Bitmap bitmap = yeVarB.a;
                c = ' ';
                j = 4294967295L;
                if (i6 > bitmap.getWidth() || ((int) (jCeil & 4294967295L)) > bitmap.getHeight() || jj2Var.d != i) {
                }
                jj2Var.c = jCeil;
                cm0 cm0Var = jj2Var.e;
                long jF = m6a.f(jCeil);
                bm0 bm0Var = cm0Var.U;
                dc2 dc2Var = bm0Var.a;
                d64 d64Var = bm0Var.b;
                am0 am0Var = bm0Var.c;
                yb ybVar = ybVarA;
                long j2 = bm0Var.d;
                bm0Var.a = lj2Var;
                bm0Var.b = layoutDirection;
                bm0Var.c = ybVar;
                bm0Var.d = jF;
                ybVar.m();
                lj2.x0(cm0Var, ef1.b, 0L, 0L, 0.0f, null, 0, 62);
                this.m.n(cm0Var);
                ybVar.j();
                bm0 bm0Var2 = cm0Var.U;
                bm0Var2.a = dc2Var;
                bm0Var2.b = d64Var;
                bm0Var2.c = am0Var;
                bm0Var2.d = j2;
                yeVarB.a.prepareToDraw();
                this.d = false;
                this.j = lj2Var.d();
            }
            yeVarB = z4a.b((int) (jCeil >> c), (int) (jCeil & j), i);
            ybVarA = laa.a(yeVarB);
            jj2Var.a = yeVarB;
            jj2Var.b = ybVarA;
            jj2Var.d = i;
            jj2Var.c = jCeil;
            cm0 cm0Var2 = jj2Var.e;
            long jF2 = m6a.f(jCeil);
            bm0 bm0Var3 = cm0Var2.U;
            dc2 dc2Var2 = bm0Var3.a;
            d64 d64Var2 = bm0Var3.b;
            am0 am0Var2 = bm0Var3.c;
            yb ybVar2 = ybVarA;
            long j3 = bm0Var3.d;
            bm0Var3.a = lj2Var;
            bm0Var3.b = layoutDirection;
            bm0Var3.c = ybVar2;
            bm0Var3.d = jF2;
            ybVar2.m();
            lj2.x0(cm0Var2, ef1.b, 0L, 0L, 0.0f, null, 0, 62);
            this.m.n(cm0Var2);
            ybVar2.j();
            bm0 bm0Var4 = cm0Var2.U;
            bm0Var4.a = dc2Var2;
            bm0Var4.b = d64Var2;
            bm0Var4.c = am0Var2;
            bm0Var4.d = j3;
            yeVarB.a.prepareToDraw();
            this.d = false;
            this.j = lj2Var.d();
        } else {
            ye yeVar = jj2Var.a;
            if (i != (yeVar != null ? yeVar.a() : 0)) {
                if (i == 1) {
                    jB = zg3Var.e;
                    int i7 = as7.a;
                    if (ef1.e(jB) != 1.0f) {
                        jB = ef1.b(1.0f, jB);
                    }
                    o40Var2 = new o40(5, jB);
                } else {
                    o40Var2 = null;
                }
                this.h = o40Var2;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var.d() >> 32));
                ji5 ji5Var3 = this.i;
                this.k = fIntBitsToFloat2 / Float.intBitsToFloat((int) (((ht6) ji5Var3.getValue()).a >> 32));
                this.l = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) / Float.intBitsToFloat((int) (((ht6) ji5Var3.getValue()).a & 4294967295L));
                long jCeil2 = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (lj2Var.d() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L))))) & 4294967295L);
                d64 layoutDirection2 = lj2Var.getLayoutDirection();
                yeVarB = jj2Var.a;
                yb ybVarA2 = jj2Var.b;
                if (yeVarB != null) {
                    c = ' ';
                    j = 4294967295L;
                    yeVarB = z4a.b((int) (jCeil2 >> c), (int) (jCeil2 & j), i);
                    ybVarA2 = laa.a(yeVarB);
                    jj2Var.a = yeVarB;
                    jj2Var.b = ybVarA2;
                    jj2Var.d = i;
                } else {
                    c = ' ';
                    j = 4294967295L;
                    yeVarB = z4a.b((int) (jCeil2 >> c), (int) (jCeil2 & j), i);
                    ybVarA2 = laa.a(yeVarB);
                    jj2Var.a = yeVarB;
                    jj2Var.b = ybVarA2;
                    jj2Var.d = i;
                }
                jj2Var.c = jCeil2;
                cm0 cm0Var3 = jj2Var.e;
                long jF3 = m6a.f(jCeil2);
                bm0 bm0Var5 = cm0Var3.U;
                dc2 dc2Var3 = bm0Var5.a;
                d64 d64Var3 = bm0Var5.b;
                am0 am0Var3 = bm0Var5.c;
                yb ybVar3 = ybVarA2;
                long j4 = bm0Var5.d;
                bm0Var5.a = lj2Var;
                bm0Var5.b = layoutDirection2;
                bm0Var5.c = ybVar3;
                bm0Var5.d = jF3;
                ybVar3.m();
                lj2.x0(cm0Var3, ef1.b, 0L, 0L, 0.0f, null, 0, 62);
                this.m.n(cm0Var3);
                ybVar3.j();
                bm0 bm0Var6 = cm0Var3.U;
                bm0Var6.a = dc2Var3;
                bm0Var6.b = d64Var3;
                bm0Var6.c = am0Var3;
                bm0Var6.d = j4;
                yeVarB.a.prepareToDraw();
                this.d = false;
                this.j = lj2Var.d();
            }
        }
        if (o40Var != null) {
            o40Var3 = o40Var;
        } else {
            o40Var3 = ((o40) ji5Var.getValue()) != null ? (o40) ji5Var.getValue() : this.h;
        }
        ye yeVar2 = jj2Var.a;
        if (yeVar2 == null) {
            vv3.b("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        lj2.Y(lj2Var, yeVar2, jj2Var.c, 0L, f, o40Var3, 0, 858);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.c);
        sb.append("\n\tviewportWidth: ");
        ji5 ji5Var = this.i;
        sb.append(Float.intBitsToFloat((int) (((ht6) ji5Var.getValue()).a >> 32)));
        sb.append("\n\tviewportHeight: ");
        sb.append(Float.intBitsToFloat((int) (((ht6) ji5Var.getValue()).a & 4294967295L)));
        sb.append("\n");
        return sb.toString();
    }
}
