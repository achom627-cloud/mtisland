package defpackage;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class pc7 extends a10 {
    public final StringBuilder C;
    public final StringBuilder D;
    public final StringBuilder E;
    public final StringBuilder F;
    public final RectF G;
    public final Matrix H;
    public final n54 I;
    public final n54 J;
    public final HashMap K;
    public final wg4 L;
    public final ArrayList M;
    public final ArrayList N;
    public final lf1 O;
    public final ti4 P;
    public final ji4 Q;
    public final int R;
    public final lf1 S;
    public er7 T;
    public final lf1 U;
    public er7 V;
    public final g13 W;
    public er7 X;
    public final g13 Y;
    public er7 Z;
    public final lf1 a0;
    public er7 b0;
    public er7 c0;
    public final lf1 d0;
    public final lf1 e0;
    public final lf1 f0;

    public pc7(ti4 ti4Var, w54 w54Var) {
        sf sfVar;
        sf sfVar2;
        mj mjVar;
        sf sfVar3;
        mj mjVar2;
        sf sfVar4;
        mj mjVar3;
        kf1 kf1Var;
        mj mjVar4;
        kf1 kf1Var2;
        nj njVar;
        kf1 kf1Var3;
        nj njVar2;
        kf1 kf1Var4;
        mj mjVar5;
        kf1 kf1Var5;
        mj mjVar6;
        super(ti4Var, w54Var);
        this.C = new StringBuilder(2);
        this.D = new StringBuilder(0);
        this.E = new StringBuilder(0);
        this.F = new StringBuilder(0);
        this.G = new RectF();
        this.H = new Matrix();
        n54 n54Var = new n54(1, 1);
        n54Var.setStyle(Paint.Style.FILL);
        this.I = n54Var;
        n54 n54Var2 = new n54(1, 2);
        n54Var2.setStyle(Paint.Style.STROKE);
        this.J = n54Var2;
        this.K = new HashMap();
        this.L = new wg4((Object) null);
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.R = 2;
        this.P = ti4Var;
        this.Q = w54Var.b;
        lf1 lf1Var = new lf1(2, (List) w54Var.q.b);
        this.O = lf1Var;
        lf1Var.a(this);
        d(lf1Var);
        fw3 fw3Var = w54Var.r;
        if (fw3Var != null && (kf1Var5 = (kf1) fw3Var.V) != null && (mjVar6 = (mj) kf1Var5.V) != null) {
            z00 z00VarE = mjVar6.e();
            this.S = (lf1) z00VarE;
            z00VarE.a(this);
            d(z00VarE);
        }
        if (fw3Var != null && (kf1Var4 = (kf1) fw3Var.V) != null && (mjVar5 = (mj) kf1Var4.W) != null) {
            z00 z00VarE2 = mjVar5.e();
            this.U = (lf1) z00VarE2;
            z00VarE2.a(this);
            d(z00VarE2);
        }
        if (fw3Var != null && (kf1Var3 = (kf1) fw3Var.V) != null && (njVar2 = (nj) kf1Var3.X) != null) {
            g13 g13VarE = njVar2.e();
            this.W = g13VarE;
            g13VarE.a(this);
            d(g13VarE);
        }
        if (fw3Var != null && (kf1Var2 = (kf1) fw3Var.V) != null && (njVar = (nj) kf1Var2.Y) != null) {
            g13 g13VarE2 = njVar.e();
            this.Y = g13VarE2;
            g13VarE2.a(this);
            d(g13VarE2);
        }
        if (fw3Var != null && (kf1Var = (kf1) fw3Var.V) != null && (mjVar4 = (mj) kf1Var.Z) != null) {
            z00 z00VarE3 = mjVar4.e();
            this.a0 = (lf1) z00VarE3;
            z00VarE3.a(this);
            d(z00VarE3);
        }
        if (fw3Var != null && (sfVar4 = (sf) fw3Var.W) != null && (mjVar3 = (mj) sfVar4.c) != null) {
            z00 z00VarE4 = mjVar3.e();
            this.d0 = (lf1) z00VarE4;
            z00VarE4.a(this);
            d(z00VarE4);
        }
        if (fw3Var != null && (sfVar3 = (sf) fw3Var.W) != null && (mjVar2 = (mj) sfVar3.d) != null) {
            z00 z00VarE5 = mjVar2.e();
            this.e0 = (lf1) z00VarE5;
            z00VarE5.a(this);
            d(z00VarE5);
        }
        if (fw3Var != null && (sfVar2 = (sf) fw3Var.W) != null && (mjVar = (mj) sfVar2.e) != null) {
            z00 z00VarE6 = mjVar.e();
            this.f0 = (lf1) z00VarE6;
            z00VarE6.a(this);
            d(z00VarE6);
        }
        if (fw3Var == null || (sfVar = (sf) fw3Var.W) == null) {
            return;
        }
        this.R = sfVar.b;
    }

    public static void t(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public static void u(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // defpackage.a10, defpackage.xj2
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        ji4 ji4Var = this.Q;
        rectF.set(0.0f, 0.0f, ji4Var.k.width(), ji4Var.k.height());
    }

    @Override // defpackage.a10, defpackage.e44
    public final void f(p00 p00Var, Object obj) {
        super.f(p00Var, obj);
        PointF pointF = bj4.a;
        if (obj == 1) {
            er7 er7Var = this.T;
            if (er7Var != null) {
                n(er7Var);
            }
            if (p00Var == null) {
                this.T = null;
                return;
            }
            er7 er7Var2 = new er7(p00Var, null);
            this.T = er7Var2;
            er7Var2.a(this);
            d(this.T);
            return;
        }
        if (obj == 2) {
            er7 er7Var3 = this.V;
            if (er7Var3 != null) {
                n(er7Var3);
            }
            if (p00Var == null) {
                this.V = null;
                return;
            }
            er7 er7Var4 = new er7(p00Var, null);
            this.V = er7Var4;
            er7Var4.a(this);
            d(this.V);
            return;
        }
        if (obj == bj4.q) {
            er7 er7Var5 = this.X;
            if (er7Var5 != null) {
                n(er7Var5);
            }
            if (p00Var == null) {
                this.X = null;
                return;
            }
            er7 er7Var6 = new er7(p00Var, null);
            this.X = er7Var6;
            er7Var6.a(this);
            d(this.X);
            return;
        }
        if (obj == bj4.r) {
            er7 er7Var7 = this.Z;
            if (er7Var7 != null) {
                n(er7Var7);
            }
            if (p00Var == null) {
                this.Z = null;
                return;
            }
            er7 er7Var8 = new er7(p00Var, null);
            this.Z = er7Var8;
            er7Var8.a(this);
            d(this.Z);
            return;
        }
        if (obj == bj4.D) {
            er7 er7Var9 = this.b0;
            if (er7Var9 != null) {
                n(er7Var9);
            }
            if (p00Var == null) {
                this.b0 = null;
                return;
            }
            er7 er7Var10 = new er7(p00Var, null);
            this.b0 = er7Var10;
            er7Var10.a(this);
            d(this.b0);
            return;
        }
        if (obj != bj4.K) {
            if (obj == bj4.M) {
                lf1 lf1Var = this.O;
                lf1Var.getClass();
                lf1Var.j(new lc7(new xi4(), p00Var, new eg2()));
                return;
            }
            return;
        }
        er7 er7Var11 = this.c0;
        if (er7Var11 != null) {
            n(er7Var11);
        }
        if (p00Var == null) {
            this.c0 = null;
            return;
        }
        er7 er7Var12 = new er7(p00Var, null);
        this.c0 = er7Var12;
        er7Var12.a(this);
        d(this.c0);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x035a  */
    /* JADX WARN: Code duplicated, block: B:101:0x035d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0365  */
    /* JADX WARN: Code duplicated, block: B:107:0x036d  */
    /* JADX WARN: Code duplicated, block: B:125:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:127:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:128:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:132:0x040e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0427  */
    /* JADX WARN: Code duplicated, block: B:136:0x043e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0453 A[LOOP:7: B:137:0x0451->B:138:0x0453, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x0475  */
    /* JADX WARN: Code duplicated, block: B:143:0x0493  */
    /* JADX WARN: Code duplicated, block: B:144:0x0499  */
    /* JADX WARN: Code duplicated, block: B:147:0x04a7 A[LOOP:9: B:145:0x04a1->B:147:0x04a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:151:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:155:0x04dc A[LOOP:10: B:153:0x04d6->B:155:0x04dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:159:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:162:0x0507  */
    /* JADX WARN: Code duplicated, block: B:165:0x0514  */
    /* JADX WARN: Code duplicated, block: B:168:0x052a A[LOOP:13: B:163:0x050e->B:168:0x052a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:171:0x0542  */
    /* JADX WARN: Code duplicated, block: B:172:0x0549  */
    /* JADX WARN: Code duplicated, block: B:175:0x0563  */
    /* JADX WARN: Code duplicated, block: B:201:0x0530 A[EDGE_INSN: B:201:0x0530->B:169:0x0530 BREAK  A[LOOP:12: B:160:0x0501->B:167:0x0521], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:24:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:25:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:29:0x0106  */
    /* JADX WARN: Code duplicated, block: B:31:0x0119  */
    /* JADX WARN: Code duplicated, block: B:34:0x0125  */
    /* JADX WARN: Code duplicated, block: B:36:0x0141  */
    /* JADX WARN: Code duplicated, block: B:37:0x0153  */
    /* JADX WARN: Code duplicated, block: B:39:0x015e  */
    /* JADX WARN: Code duplicated, block: B:40:0x016f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0186 A[LOOP:4: B:41:0x0184->B:42:0x0186, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:47:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:49:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:50:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:55:0x024f  */
    /* JADX WARN: Code duplicated, block: B:78:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:80:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:83:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:86:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:88:0x030c  */
    /* JADX WARN: Code duplicated, block: B:89:0x030f  */
    /* JADX WARN: Code duplicated, block: B:91:0x031d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0320  */
    /* JADX WARN: Code duplicated, block: B:97:0x0353 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0355  */
    /* JADX WARN: Code duplicated, block: B:99:0x0358 A[DONT_INVERT] */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x0320, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.a10
    public final void j(Canvas canvas, Matrix matrix, int i, gk2 gk2Var) {
        int i2;
        kf1 kf1Var;
        Typeface typefaceCreateFromAsset;
        ze3 ze3Var;
        HashMap map;
        Typeface typeface;
        HashMap map2;
        Typeface typeface2;
        boolean zContains;
        boolean zContains2;
        int i3;
        float fFloatValue;
        float fB;
        List listAsList;
        int size;
        int i4;
        int length;
        int i5;
        PointF pointF;
        float f;
        float f2;
        int i6;
        j53 j53Var;
        List listY;
        int i7;
        oc7 oc7Var;
        int i8;
        String string;
        ArrayList arrayList;
        int length2;
        int i9;
        StringBuilder sb;
        int i10;
        String string2;
        String str;
        int i11;
        ArrayList arrayList2;
        Bidi bidi;
        int runCount;
        byte[] bArr;
        Integer[] numArr;
        int i12;
        StringBuilder sb2;
        int i13;
        int runLevel;
        String strSubstring;
        StringBuilder sb3;
        int length3;
        Canvas canvas2;
        float fFloatValue2;
        float f3;
        int i14;
        int i15;
        PointF pointF2;
        float f4;
        float f5;
        List listY2;
        int i16;
        oc7 oc7Var2;
        String str2;
        int i17;
        float f6;
        ji4 ji4Var;
        k53 k53Var;
        HashMap map3;
        ArrayList arrayList3;
        int size2;
        ArrayList arrayList4;
        int i18;
        List list;
        int i19;
        n54 n54Var;
        n54 n54Var2;
        Path pathE;
        n54 n54Var3;
        n54 n54Var4;
        eg2 eg2Var = (eg2) this.O.e();
        ji4 ji4Var2 = this.Q;
        j53 j53Var2 = (j53) ji4Var2.f.get(eg2Var.b);
        if (j53Var2 == null) {
            return;
        }
        String str3 = j53Var2.c;
        String str4 = j53Var2.a;
        canvas.save();
        canvas.concat(matrix);
        s(eg2Var, i, 0);
        ti4 ti4Var = this.P;
        Map map4 = ti4Var.a0;
        g13 g13Var = this.Y;
        int i20 = 0;
        n54 n54Var5 = this.I;
        n54 n54Var6 = this.J;
        if (map4 == null) {
            i2 = 2;
            if (ti4Var.U.h.e() > 0) {
                er7 er7Var = this.b0;
                float fFloatValue3 = er7Var != null ? ((Float) er7Var.e()).floatValue() : eg2Var.c;
                float f7 = 0.0f;
                float[] fArr = (float[]) pq7.e.get();
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                float f8 = pq7.f;
                fArr[2] = f8;
                fArr[3] = f8;
                float f9 = fFloatValue3 / 100.0f;
                matrix.mapPoints(fArr);
                n54 n54Var7 = n54Var5;
                ti4 ti4Var2 = ti4Var;
                ji4 ji4Var3 = ji4Var2;
                String str5 = str3;
                Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
                List listAsList2 = Arrays.asList(eg2Var.a.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
                int size3 = listAsList2.size();
                float f10 = eg2Var.e / 10.0f;
                er7 er7Var2 = this.Z;
                if (er7Var2 != null) {
                    fFloatValue2 = ((Float) er7Var2.e()).floatValue();
                } else {
                    if (g13Var != null) {
                        fFloatValue2 = ((Float) g13Var.e()).floatValue();
                    }
                    f3 = f10;
                    i14 = 0;
                    i15 = -1;
                    while (i14 < size3) {
                        String str6 = (String) listAsList2.get(i14);
                        pointF2 = eg2Var.m;
                        if (pointF2 == null) {
                            f4 = f7;
                        } else {
                            f4 = pointF2.x;
                        }
                        f5 = f9;
                        i16 = i20;
                        for (listY2 = y(str6, f4, j53Var2, f5, f3, true); i16 < listY2.size(); listY2 = listY2) {
                            oc7Var2 = (oc7) listY2.get(i16);
                            i15++;
                            canvas.save();
                            if (x(canvas, eg2Var, i15, oc7Var2.b)) {
                                str2 = oc7Var2.a;
                                i17 = i20;
                                while (i17 < str2.length()) {
                                    List list2 = listAsList2;
                                    String str7 = str5;
                                    int i21 = i16;
                                    f6 = f3;
                                    ji4Var = ji4Var3;
                                    k53Var = (k53) ji4Var.h.b(k53.a(str2.charAt(i17), str4, str7));
                                    if (k53Var == null) {
                                        ji4Var3 = ji4Var;
                                        str2 = str2;
                                        size3 = size3;
                                        i14 = i14;
                                        i17 = i17;
                                        n54Var = n54Var6;
                                        ti4Var2 = ti4Var2;
                                        n54Var2 = n54Var7;
                                    } else {
                                        s(eg2Var, i, i17);
                                        map3 = this.K;
                                        if (map3.containsKey(k53Var)) {
                                            list = (List) map3.get(k53Var);
                                        } else {
                                            arrayList3 = k53Var.a;
                                            size2 = arrayList3.size();
                                            arrayList4 = new ArrayList(size2);
                                            i18 = i20;
                                            while (i18 < size2) {
                                                arrayList4.add(new fo1(ti4Var2, this, (ap6) arrayList3.get(i18), ji4Var));
                                                size2 = size2;
                                                i18++;
                                                arrayList3 = arrayList3;
                                            }
                                            map3.put(k53Var, arrayList4);
                                            list = arrayList4;
                                        }
                                        i19 = i20;
                                        while (i19 < list.size()) {
                                            pathE = ((fo1) list.get(i19)).e();
                                            ji4 ji4Var4 = ji4Var;
                                            pathE.computeBounds(this.G, i20);
                                            Matrix matrix2 = this.H;
                                            matrix2.reset();
                                            List list3 = list;
                                            matrix2.preTranslate(f7, (-eg2Var.g) * pq7.b());
                                            matrix2.preScale(f5, f5);
                                            pathE.transform(matrix2);
                                            if (eg2Var.k) {
                                                n54Var4 = n54Var7;
                                                u(pathE, n54Var4, canvas);
                                                n54Var3 = n54Var6;
                                                u(pathE, n54Var3, canvas);
                                            } else {
                                                n54Var3 = n54Var6;
                                                n54Var4 = n54Var7;
                                                u(pathE, n54Var3, canvas);
                                                u(pathE, n54Var4, canvas);
                                            }
                                            i19++;
                                            n54Var6 = n54Var3;
                                            n54Var7 = n54Var4;
                                            list = list3;
                                            ji4Var = ji4Var4;
                                            i20 = 0;
                                            f7 = 0.0f;
                                        }
                                        ji4Var3 = ji4Var;
                                        n54Var = n54Var6;
                                        n54Var2 = n54Var7;
                                        canvas.translate((pq7.b() * ((float) k53Var.c) * f5) + f6, 0.0f);
                                    }
                                    f3 = f6;
                                    n54Var6 = n54Var;
                                    str5 = str7;
                                    n54Var7 = n54Var2;
                                    ti4Var2 = ti4Var2;
                                    i16 = i21;
                                    listAsList2 = list2;
                                    str2 = str2;
                                    i14 = i14;
                                    size3 = size3;
                                    i20 = 0;
                                    f7 = 0.0f;
                                    i17++;
                                }
                            }
                            int i22 = i16;
                            float f11 = f3;
                            List list4 = listAsList2;
                            int i23 = size3;
                            int i24 = i14;
                            n54 n54Var8 = n54Var6;
                            ti4 ti4Var3 = ti4Var2;
                            n54 n54Var9 = n54Var7;
                            String str8 = str5;
                            canvas.restore();
                            f3 = f11;
                            n54Var6 = n54Var8;
                            str5 = str8;
                            n54Var7 = n54Var9;
                            ti4Var2 = ti4Var3;
                            listAsList2 = list4;
                            i14 = i24;
                            size3 = i23;
                            i20 = 0;
                            f7 = 0.0f;
                            i16 = i22 + 1;
                        }
                        f9 = f5;
                        listAsList2 = listAsList2;
                        i20 = 0;
                        f7 = 0.0f;
                        i14++;
                    }
                    canvas2 = canvas;
                }
                f10 += fFloatValue2;
                f3 = f10;
                i14 = 0;
                i15 = -1;
                while (i14 < size3) {
                    String str9 = (String) listAsList2.get(i14);
                    pointF2 = eg2Var.m;
                    if (pointF2 == null) {
                        f4 = f7;
                    } else {
                        f4 = pointF2.x;
                    }
                    f5 = f9;
                    i16 = i20;
                    while (i16 < listY2.size()) {
                        oc7Var2 = (oc7) listY2.get(i16);
                        i15++;
                        canvas.save();
                        if (x(canvas, eg2Var, i15, oc7Var2.b)) {
                            str2 = oc7Var2.a;
                            i17 = i20;
                            while (i17 < str2.length()) {
                                List list5 = listAsList2;
                                String str10 = str5;
                                int i25 = i16;
                                f6 = f3;
                                ji4Var = ji4Var3;
                                k53Var = (k53) ji4Var.h.b(k53.a(str2.charAt(i17), str4, str10));
                                if (k53Var == null) {
                                    ji4Var3 = ji4Var;
                                    str2 = str2;
                                    size3 = size3;
                                    i14 = i14;
                                    i17 = i17;
                                    n54Var = n54Var6;
                                    ti4Var2 = ti4Var2;
                                    n54Var2 = n54Var7;
                                } else {
                                    s(eg2Var, i, i17);
                                    map3 = this.K;
                                    if (map3.containsKey(k53Var)) {
                                        list = (List) map3.get(k53Var);
                                    } else {
                                        arrayList3 = k53Var.a;
                                        size2 = arrayList3.size();
                                        arrayList4 = new ArrayList(size2);
                                        i18 = i20;
                                        while (i18 < size2) {
                                            arrayList4.add(new fo1(ti4Var2, this, (ap6) arrayList3.get(i18), ji4Var));
                                            size2 = size2;
                                            i18++;
                                            arrayList3 = arrayList3;
                                        }
                                        map3.put(k53Var, arrayList4);
                                        list = arrayList4;
                                    }
                                    i19 = i20;
                                    while (i19 < list.size()) {
                                        pathE = ((fo1) list.get(i19)).e();
                                        ji4 ji4Var5 = ji4Var;
                                        pathE.computeBounds(this.G, i20);
                                        Matrix matrix3 = this.H;
                                        matrix3.reset();
                                        List list6 = list;
                                        matrix3.preTranslate(f7, (-eg2Var.g) * pq7.b());
                                        matrix3.preScale(f5, f5);
                                        pathE.transform(matrix3);
                                        if (eg2Var.k) {
                                            n54Var4 = n54Var7;
                                            u(pathE, n54Var4, canvas);
                                            n54Var3 = n54Var6;
                                            u(pathE, n54Var3, canvas);
                                        } else {
                                            n54Var3 = n54Var6;
                                            n54Var4 = n54Var7;
                                            u(pathE, n54Var3, canvas);
                                            u(pathE, n54Var4, canvas);
                                        }
                                        i19++;
                                        n54Var6 = n54Var3;
                                        n54Var7 = n54Var4;
                                        list = list6;
                                        ji4Var = ji4Var5;
                                        i20 = 0;
                                        f7 = 0.0f;
                                    }
                                    ji4Var3 = ji4Var;
                                    n54Var = n54Var6;
                                    n54Var2 = n54Var7;
                                    canvas.translate((pq7.b() * ((float) k53Var.c) * f5) + f6, 0.0f);
                                }
                                f3 = f6;
                                n54Var6 = n54Var;
                                str5 = str10;
                                n54Var7 = n54Var2;
                                ti4Var2 = ti4Var2;
                                i16 = i25;
                                listAsList2 = list5;
                                str2 = str2;
                                i14 = i14;
                                size3 = size3;
                                i20 = 0;
                                f7 = 0.0f;
                                i17++;
                            }
                        }
                        int i26 = i16;
                        float f12 = f3;
                        List list7 = listAsList2;
                        int i27 = size3;
                        int i28 = i14;
                        n54 n54Var10 = n54Var6;
                        ti4 ti4Var4 = ti4Var2;
                        n54 n54Var11 = n54Var7;
                        String str11 = str5;
                        canvas.restore();
                        f3 = f12;
                        n54Var6 = n54Var10;
                        str5 = str11;
                        n54Var7 = n54Var11;
                        ti4Var2 = ti4Var4;
                        listAsList2 = list7;
                        i14 = i28;
                        size3 = i27;
                        i20 = 0;
                        f7 = 0.0f;
                        i16 = i26 + 1;
                    }
                    f9 = f5;
                    listAsList2 = listAsList2;
                    i20 = 0;
                    f7 = 0.0f;
                    i14++;
                }
                canvas2 = canvas;
            }
            canvas2.restore();
        }
        i2 = 2;
        er7 er7Var3 = this.c0;
        if (er7Var3 == null || (typefaceCreateFromAsset = (Typeface) er7Var3.e()) == null) {
            Map map5 = ti4Var.a0;
            if (map5 == null) {
                if (ti4Var.getCallback() == null) {
                    kf1Var = null;
                } else {
                    if (ti4Var.Z == null) {
                        ti4Var.Z = new kf1(ti4Var.getCallback());
                    }
                    kf1Var = ti4Var.Z;
                }
                if (kf1Var != null) {
                    ze3Var = (ze3) kf1Var.V;
                    ze3Var.b = str4;
                    ze3Var.c = str3;
                    map = (HashMap) kf1Var.W;
                    typeface = (Typeface) map.get(ze3Var);
                    if (typeface != null) {
                        typefaceCreateFromAsset = typeface;
                    } else {
                        map2 = (HashMap) kf1Var.X;
                        typeface2 = (Typeface) map2.get(str4);
                        if (typeface2 != null) {
                            typefaceCreateFromAsset = typeface2;
                        } else {
                            typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) kf1Var.Y, "fonts/" + str4 + ((String) kf1Var.Z));
                            map2.put(str4, typefaceCreateFromAsset);
                        }
                        zContains = str3.contains("Italic");
                        zContains2 = str3.contains("Bold");
                        if (!zContains && zContains2) {
                            i3 = 3;
                        } else if (zContains) {
                            i3 = i2;
                        } else if (zContains2) {
                            i3 = 1;
                        } else {
                            i3 = 0;
                        }
                        if (typefaceCreateFromAsset.getStyle() != i3) {
                            typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i3);
                        }
                        map.put(ze3Var, typefaceCreateFromAsset);
                    }
                } else {
                    typefaceCreateFromAsset = null;
                }
            } else if (map5.containsKey(str4)) {
                typefaceCreateFromAsset = (Typeface) map5.get(str4);
            } else {
                String str12 = j53Var2.b;
                if (map5.containsKey(str12)) {
                    typefaceCreateFromAsset = (Typeface) map5.get(str12);
                } else {
                    String strL = hi0.l(str4, "-", str3);
                    if (map5.containsKey(strL)) {
                        typefaceCreateFromAsset = (Typeface) map5.get(strL);
                    } else {
                        if (ti4Var.getCallback() == null) {
                            kf1Var = null;
                        } else {
                            if (ti4Var.Z == null) {
                                ti4Var.Z = new kf1(ti4Var.getCallback());
                            }
                            kf1Var = ti4Var.Z;
                        }
                        if (kf1Var != null) {
                            ze3Var = (ze3) kf1Var.V;
                            ze3Var.b = str4;
                            ze3Var.c = str3;
                            map = (HashMap) kf1Var.W;
                            typeface = (Typeface) map.get(ze3Var);
                            if (typeface != null) {
                                typefaceCreateFromAsset = typeface;
                            } else {
                                map2 = (HashMap) kf1Var.X;
                                typeface2 = (Typeface) map2.get(str4);
                                if (typeface2 != null) {
                                    typefaceCreateFromAsset = typeface2;
                                } else {
                                    typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) kf1Var.Y, "fonts/" + str4 + ((String) kf1Var.Z));
                                    map2.put(str4, typefaceCreateFromAsset);
                                }
                                zContains = str3.contains("Italic");
                                zContains2 = str3.contains("Bold");
                                if (!zContains) {
                                    if (zContains) {
                                        i3 = i2;
                                    } else if (zContains2) {
                                        i3 = 1;
                                    } else {
                                        i3 = 0;
                                    }
                                } else if (zContains) {
                                    i3 = i2;
                                } else if (zContains2) {
                                    i3 = 1;
                                } else {
                                    i3 = 0;
                                }
                                if (typefaceCreateFromAsset.getStyle() != i3) {
                                    typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i3);
                                }
                                map.put(ze3Var, typefaceCreateFromAsset);
                            }
                        } else {
                            typefaceCreateFromAsset = null;
                        }
                    }
                }
            }
            if (typefaceCreateFromAsset == null) {
                typefaceCreateFromAsset = null;
            }
        } else {
            j53Var2 = j53Var2;
        }
        if (typefaceCreateFromAsset != null) {
            String str13 = eg2Var.a;
            n54Var5.setTypeface(typefaceCreateFromAsset);
            er7 er7Var4 = this.b0;
            float fFloatValue4 = er7Var4 != null ? ((Float) er7Var4.e()).floatValue() : eg2Var.c;
            n54Var5.setTextSize(pq7.b() * fFloatValue4);
            n54Var6.setTypeface(n54Var5.getTypeface());
            n54Var6.setTextSize(n54Var5.getTextSize());
            float f13 = eg2Var.e / 10.0f;
            er7 er7Var5 = this.Z;
            if (er7Var5 != null) {
                fFloatValue = ((Float) er7Var5.e()).floatValue();
            } else {
                if (g13Var != null) {
                    fFloatValue = ((Float) g13Var.e()).floatValue();
                }
                fB = ((pq7.b() * f13) * fFloatValue4) / 100.0f;
                listAsList = Arrays.asList(str13.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
                size = listAsList.size();
                i4 = 0;
                length = 0;
                i5 = -1;
                while (i4 < size) {
                    String str14 = (String) listAsList.get(i4);
                    pointF = eg2Var.m;
                    if (pointF == null) {
                        f = 0.0f;
                    } else {
                        f = pointF.x;
                    }
                    f2 = fB;
                    i6 = i2;
                    j53Var = j53Var2;
                    i7 = 0;
                    for (listY = y(str14, f, j53Var, 0.0f, f2, false); i7 < listY.size(); listY = listY) {
                        oc7Var = (oc7) listY.get(i7);
                        i5++;
                        canvas.save();
                        if (x(canvas, eg2Var, i5, n54Var5.measureText(oc7Var.a))) {
                            string = oc7Var.a;
                            if (Bidi.requiresBidi(string.toCharArray(), 0, string.length())) {
                                bidi = new Bidi(string, -2);
                                runCount = bidi.getRunCount();
                                bArr = new byte[runCount];
                                numArr = new Integer[runCount];
                                i12 = 0;
                                while (i12 < runCount) {
                                    bArr[i12] = (byte) bidi.getRunLevel(i12);
                                    numArr[i12] = Integer.valueOf(i12);
                                    i12++;
                                    size = size;
                                }
                                i8 = size;
                                Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
                                sb2 = this.E;
                                sb2.setLength(0);
                                i13 = 0;
                                while (i13 < runCount) {
                                    int iIntValue = numArr[i13].intValue();
                                    int i29 = runCount;
                                    int runStart = bidi.getRunStart(iIntValue);
                                    Integer[] numArr2 = numArr;
                                    int runLimit = bidi.getRunLimit(iIntValue);
                                    runLevel = bidi.getRunLevel(iIntValue);
                                    strSubstring = string.substring(runStart, runLimit);
                                    if ((runLevel & 1) == 0) {
                                        sb2.append(strSubstring);
                                    } else {
                                        sb3 = this.F;
                                        length3 = 0;
                                        sb3.setLength(0);
                                        while (length3 < strSubstring.length()) {
                                            String strR = r(strSubstring, length3);
                                            sb3.insert(0, strR);
                                            length3 += strR.length();
                                            strSubstring = strSubstring;
                                        }
                                        sb2.append((CharSequence) sb3);
                                    }
                                    i13++;
                                    runCount = i29;
                                    numArr = numArr2;
                                    bidi = bidi;
                                }
                                string = sb2.toString();
                            } else {
                                i8 = size;
                            }
                            arrayList = this.M;
                            arrayList.clear();
                            length2 = 0;
                            while (length2 < string.length()) {
                                String strR2 = r(string, length2);
                                arrayList.add(strR2);
                                length2 += strR2.length();
                            }
                            i9 = 0;
                            while (i9 < arrayList.size()) {
                                sb = this.D;
                                sb.setLength(0);
                                sb.append((String) arrayList.get(i9));
                                i10 = i9 + 1;
                                while (i10 < arrayList.size()) {
                                    str = (String) arrayList.get(i10);
                                    i11 = 0;
                                    while (true) {
                                        if (i11 < str.length()) {
                                            break;
                                        }
                                        arrayList2 = arrayList;
                                        if (Character.getDirectionality(str.codePointAt(i11)) == 2) {
                                            break;
                                        }
                                        i11++;
                                        arrayList = arrayList2;
                                    }
                                    sb.insert(0, str);
                                    i10++;
                                    arrayList = arrayList2;
                                }
                                ArrayList arrayList5 = arrayList;
                                string2 = sb.toString();
                                s(eg2Var, i, i9 + length);
                                if (eg2Var.k) {
                                    t(string2, n54Var5, canvas);
                                    t(string2, n54Var6, canvas);
                                } else {
                                    t(string2, n54Var6, canvas);
                                    t(string2, n54Var5, canvas);
                                }
                                canvas.translate(n54Var5.measureText(string2) + f2, 0.0f);
                                i9 = i10;
                                arrayList = arrayList5;
                            }
                        } else {
                            f2 = f2;
                            listAsList = listAsList;
                            i8 = size;
                        }
                        length += oc7Var.a.length();
                        canvas.restore();
                        i7++;
                        f2 = f2;
                        i6 = 2;
                        listAsList = listAsList;
                        size = i8;
                        j53Var = j53Var;
                    }
                    j53Var2 = j53Var;
                    int i30 = i6;
                    i4++;
                    fB = f2;
                    i2 = i30;
                    size = size;
                }
            }
            f13 += fFloatValue;
            fB = ((pq7.b() * f13) * fFloatValue4) / 100.0f;
            listAsList = Arrays.asList(str13.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
            size = listAsList.size();
            i4 = 0;
            length = 0;
            i5 = -1;
            while (i4 < size) {
                String str15 = (String) listAsList.get(i4);
                pointF = eg2Var.m;
                if (pointF == null) {
                    f = 0.0f;
                } else {
                    f = pointF.x;
                }
                f2 = fB;
                i6 = i2;
                j53Var = j53Var2;
                i7 = 0;
                while (i7 < listY.size()) {
                    oc7Var = (oc7) listY.get(i7);
                    i5++;
                    canvas.save();
                    if (x(canvas, eg2Var, i5, n54Var5.measureText(oc7Var.a))) {
                        string = oc7Var.a;
                        if (Bidi.requiresBidi(string.toCharArray(), 0, string.length())) {
                            bidi = new Bidi(string, -2);
                            runCount = bidi.getRunCount();
                            bArr = new byte[runCount];
                            numArr = new Integer[runCount];
                            i12 = 0;
                            while (i12 < runCount) {
                                bArr[i12] = (byte) bidi.getRunLevel(i12);
                                numArr[i12] = Integer.valueOf(i12);
                                i12++;
                                size = size;
                            }
                            i8 = size;
                            Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
                            sb2 = this.E;
                            sb2.setLength(0);
                            i13 = 0;
                            while (i13 < runCount) {
                                int iIntValue2 = numArr[i13].intValue();
                                int i210 = runCount;
                                int runStart2 = bidi.getRunStart(iIntValue2);
                                Integer[] numArr3 = numArr;
                                int runLimit2 = bidi.getRunLimit(iIntValue2);
                                runLevel = bidi.getRunLevel(iIntValue2);
                                strSubstring = string.substring(runStart2, runLimit2);
                                if ((runLevel & 1) == 0) {
                                    sb2.append(strSubstring);
                                } else {
                                    sb3 = this.F;
                                    length3 = 0;
                                    sb3.setLength(0);
                                    while (length3 < strSubstring.length()) {
                                        String strR3 = r(strSubstring, length3);
                                        sb3.insert(0, strR3);
                                        length3 += strR3.length();
                                        strSubstring = strSubstring;
                                    }
                                    sb2.append((CharSequence) sb3);
                                }
                                i13++;
                                runCount = i210;
                                numArr = numArr3;
                                bidi = bidi;
                            }
                            string = sb2.toString();
                        } else {
                            i8 = size;
                        }
                        arrayList = this.M;
                        arrayList.clear();
                        length2 = 0;
                        while (length2 < string.length()) {
                            String strR4 = r(string, length2);
                            arrayList.add(strR4);
                            length2 += strR4.length();
                        }
                        i9 = 0;
                        while (i9 < arrayList.size()) {
                            sb = this.D;
                            sb.setLength(0);
                            sb.append((String) arrayList.get(i9));
                            i10 = i9 + 1;
                            while (i10 < arrayList.size()) {
                                str = (String) arrayList.get(i10);
                                i11 = 0;
                                while (true) {
                                    if (i11 < str.length()) {
                                        break;
                                        break;
                                    }
                                    arrayList2 = arrayList;
                                    if (Character.getDirectionality(str.codePointAt(i11)) == 2) {
                                        break;
                                    }
                                    i11++;
                                    arrayList = arrayList2;
                                }
                                sb.insert(0, str);
                                i10++;
                                arrayList = arrayList2;
                            }
                            ArrayList arrayList6 = arrayList;
                            string2 = sb.toString();
                            s(eg2Var, i, i9 + length);
                            if (eg2Var.k) {
                                t(string2, n54Var5, canvas);
                                t(string2, n54Var6, canvas);
                            } else {
                                t(string2, n54Var6, canvas);
                                t(string2, n54Var5, canvas);
                            }
                            canvas.translate(n54Var5.measureText(string2) + f2, 0.0f);
                            i9 = i10;
                            arrayList = arrayList6;
                        }
                    } else {
                        f2 = f2;
                        listAsList = listAsList;
                        i8 = size;
                    }
                    length += oc7Var.a.length();
                    canvas.restore();
                    i7++;
                    f2 = f2;
                    i6 = 2;
                    listAsList = listAsList;
                    size = i8;
                    j53Var = j53Var;
                }
                j53Var2 = j53Var;
                int i31 = i6;
                i4++;
                fB = f2;
                i2 = i31;
                size = size;
            }
        }
        canvas2 = canvas;
        canvas2.restore();
    }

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
    public final String r(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (Character.getType(iCodePointAt2) != 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        wg4 wg4Var = this.L;
        if (wg4Var.b(j)) {
            return (String) wg4Var.c(j);
        }
        StringBuilder sb = this.C;
        sb.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            sb.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = sb.toString();
        wg4Var.e(j, string);
        return string;
    }

    public final void s(eg2 eg2Var, int i, int i2) {
        er7 er7Var = this.T;
        n54 n54Var = this.I;
        if (er7Var != null) {
            n54Var.setColor(((Integer) er7Var.e()).intValue());
        } else {
            lf1 lf1Var = this.S;
            if (lf1Var == null || !w(i2)) {
                n54Var.setColor(eg2Var.h);
            } else {
                n54Var.setColor(((Integer) lf1Var.e()).intValue());
            }
        }
        er7 er7Var2 = this.V;
        n54 n54Var2 = this.J;
        if (er7Var2 != null) {
            n54Var2.setColor(((Integer) er7Var2.e()).intValue());
        } else {
            lf1 lf1Var2 = this.U;
            if (lf1Var2 == null || !w(i2)) {
                n54Var2.setColor(eg2Var.i);
            } else {
                n54Var2.setColor(((Integer) lf1Var2.e()).intValue());
            }
        }
        z00 z00Var = this.w.p;
        int iIntValue = 100;
        int iIntValue2 = z00Var == null ? 100 : ((Integer) z00Var.e()).intValue();
        lf1 lf1Var3 = this.a0;
        if (lf1Var3 != null && w(i2)) {
            iIntValue = ((Integer) lf1Var3.e()).intValue();
        }
        int iRound = Math.round((((iIntValue / 100.0f) * ((iIntValue2 * 255.0f) / 100.0f)) * i) / 255.0f);
        n54Var.setAlpha(iRound);
        n54Var2.setAlpha(iRound);
        er7 er7Var3 = this.X;
        if (er7Var3 != null) {
            n54Var2.setStrokeWidth(((Float) er7Var3.e()).floatValue());
            return;
        }
        g13 g13Var = this.W;
        if (g13Var == null || !w(i2)) {
            n54Var2.setStrokeWidth(pq7.b() * eg2Var.j);
        } else {
            n54Var2.setStrokeWidth(((Float) g13Var.e()).floatValue());
        }
    }

    public final oc7 v(int i) {
        ArrayList arrayList = this.N;
        for (int size = arrayList.size(); size < i; size++) {
            oc7 oc7Var = new oc7();
            oc7Var.a = "";
            oc7Var.b = 0.0f;
            arrayList.add(oc7Var);
        }
        return (oc7) arrayList.get(i - 1);
    }

    public final boolean w(int i) {
        lf1 lf1Var;
        int length = ((eg2) this.O.e()).a.length();
        lf1 lf1Var2 = this.d0;
        if (lf1Var2 == null || (lf1Var = this.e0) == null) {
            return true;
        }
        int iMin = Math.min(((Integer) lf1Var2.e()).intValue(), ((Integer) lf1Var.e()).intValue());
        int iMax = Math.max(((Integer) lf1Var2.e()).intValue(), ((Integer) lf1Var.e()).intValue());
        lf1 lf1Var3 = this.f0;
        if (lf1Var3 != null) {
            int iIntValue = ((Integer) lf1Var3.e()).intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.R == 2) {
            return i >= iMin && i < iMax;
        }
        float f = (i / length) * 100.0f;
        return f >= ((float) iMin) && f < ((float) iMax);
    }

    public final boolean x(Canvas canvas, eg2 eg2Var, int i, float f) {
        PointF pointF = eg2Var.l;
        PointF pointF2 = eg2Var.m;
        float fB = pq7.b();
        float f2 = (i * eg2Var.f * fB) + (pointF == null ? 0.0f : (eg2Var.f * fB) + pointF.y);
        if (this.P.j0 && pointF2 != null && pointF != null && f2 >= pointF.y + pointF2.y + eg2Var.c) {
            return false;
        }
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int iD = uq1.D(eg2Var.d);
        if (iD == 0) {
            canvas.translate(f3, f2);
            return true;
        }
        if (iD == 1) {
            canvas.translate((f3 + f4) - f, f2);
            return true;
        }
        if (iD != 2) {
            return true;
        }
        canvas.translate(((f4 / 2.0f) + f3) - (f / 2.0f), f2);
        return true;
    }

    public final List y(String str, float f, j53 j53Var, float f2, float f3, boolean z) {
        float fMeasureText;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z) {
                k53 k53Var = (k53) this.Q.h.b(k53.a(cCharAt, j53Var.a, j53Var.c));
                if (k53Var != null) {
                    fMeasureText = (pq7.b() * ((float) k53Var.c) * f2) + f3;
                }
            } else {
                fMeasureText = this.I.measureText(str.substring(i4, i4 + 1)) + f3;
            }
            if (cCharAt == ' ') {
                z2 = true;
                f6 = fMeasureText;
            } else if (z2) {
                z2 = false;
                i3 = i4;
                f5 = fMeasureText;
            } else {
                f5 += fMeasureText;
            }
            f4 += fMeasureText;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                oc7 oc7VarV = v(i);
                if (i3 == i2) {
                    String strSubstring = str.substring(i2, i4);
                    String strTrim = strSubstring.trim();
                    float length = (f4 - fMeasureText) - ((strTrim.length() - strSubstring.length()) * f6);
                    oc7VarV.a = strTrim;
                    oc7VarV.b = length;
                    i2 = i4;
                    i3 = i2;
                    f4 = fMeasureText;
                    f5 = f4;
                } else {
                    String strSubstring2 = str.substring(i2, i3 - 1);
                    String strTrim2 = strSubstring2.trim();
                    float length2 = ((f4 - f5) - ((strSubstring2.length() - strTrim2.length()) * f6)) - f6;
                    oc7VarV.a = strTrim2;
                    oc7VarV.b = length2;
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            oc7 oc7VarV2 = v(i);
            oc7VarV2.a = str.substring(i2);
            oc7VarV2.b = f4;
        }
        return this.N.subList(0, i);
    }
}
