package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class pv9 {
    public static kt3 a;

    public static final void a(x83 x83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        x83 x83Var2 = x83Var;
        ra3 ra3Var3 = ra3Var;
        x83Var2.getClass();
        ra3Var3.c0(565928584);
        int i2 = i | (ra3Var3.h(x83Var2) ? 4 : 2);
        if (ra3Var3.R(i2 & 1, (i2 & 3) != 2)) {
            dc2 dc2Var = (dc2) ra3Var3.j(ol1.h);
            ns1 ns1Var = mn1.a;
            float fC = dc2Var.C(8.0f);
            Object objO = ra3Var3.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = pk4.a(0.0f);
                ra3Var3.k0(objO);
            }
            final lj ljVar = (lj) objO;
            Object objO2 = ra3Var3.O();
            Object obj = objO2;
            if (objO2 == lo8Var) {
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.FILL);
                ra3Var3.k0(paint);
                obj = paint;
            }
            Paint paint2 = (Paint) obj;
            Object objO3 = ra3Var3.O();
            Object obj2 = objO3;
            if (objO3 == lo8Var) {
                Paint paint3 = new Paint();
                paint3.setAntiAlias(true);
                paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                ra3Var3.k0(paint3);
                obj2 = paint3;
            }
            Paint paint4 = (Paint) obj2;
            Object objO4 = ra3Var3.O();
            if (objO4 == lo8Var) {
                a37 a37Var = new a37(2.0f, 0.0f, 0, 0, 30);
                ra3Var3.k0(a37Var);
                objO4 = a37Var;
            }
            a37 a37Var2 = (a37) objO4;
            Object objO5 = ra3Var3.O();
            if (objO5 == lo8Var) {
                objO5 = bg.a();
                ra3Var3.k0(objO5);
            }
            zf zfVar = (zf) objO5;
            Object objO6 = ra3Var3.O();
            if (objO6 == lo8Var) {
                objO6 = new Path();
                ra3Var3.k0(objO6);
            }
            Path path = (Path) objO6;
            float fI = ln4.i((1.0f - ((Number) ljVar.e()).floatValue()) * fC);
            boolean zC = ra3Var3.c(fI);
            Object objO7 = ra3Var3.O();
            if (zC || objO7 == lo8Var) {
                Float fValueOf = Float.valueOf(fI);
                if (fI <= 0.5f) {
                    fValueOf = null;
                }
                if (fValueOf != null) {
                    float fFloatValue = fValueOf.floatValue();
                    objO7 = new y40(fFloatValue, fFloatValue, 3);
                } else {
                    objO7 = null;
                }
                ra3Var3.k0(objO7);
            }
            final y40 y40Var = (y40) objO7;
            Object objO8 = ra3Var3.O();
            if (objO8 == lo8Var) {
                objO8 = new ns1(0.2f, 0.0f, 0.2f, 1.0f);
                ra3Var3.k0(objO8);
            }
            ns1 ns1Var2 = (ns1) objO8;
            Object objO9 = ra3Var3.O();
            if (objO9 == lo8Var) {
                objO9 = new ns1(0.26f, 0.0f, 0.34f, 1.12f);
                ra3Var3.k0(objO9);
            }
            ns1 ns1Var3 = (ns1) objO9;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = nt6.e(nt6.n(iu4Var, 300.0f), 150.0f);
            Object objO10 = ra3Var3.O();
            if (objO10 == lo8Var) {
                objO10 = new nr7(9);
                ra3Var3.k0(objO10);
            }
            lu4 lu4VarB = j89.b(lu4VarE, (z83) objO10);
            b30 b30Var = ro3.Z;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL = ra3Var3.l();
            lu4 lu4VarD = x29.d(ra3Var3, lu4VarB);
            qk1.h.getClass();
            ra3Var3.e0();
            boolean z = ra3Var3.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var3, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var3, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var3, numValueOf);
            t58.d(ra3Var3);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var3, lu4VarD);
            lu4 lu4VarK = nt6.k(iu4Var, q58.e(80.0f, 260.0f, ((Number) ljVar.e()).floatValue()), q58.e(30.0f, 160.0f, ((Number) ljVar.e()).floatValue()));
            boolean zH = ra3Var3.h(ljVar) | ra3Var3.f(y40Var);
            Object objO11 = ra3Var3.O();
            if (zH || objO11 == lo8Var) {
                final int i3 = 0;
                objO11 = new z83() { // from class: fw7
                    @Override // defpackage.z83
                    public final Object n(Object obj3) {
                        int i4 = i3;
                        mm7 mm7Var = mm7.a;
                        y40 y40Var2 = y40Var;
                        lj ljVar2 = ljVar;
                        v66 v66Var = (v66) obj3;
                        switch (i4) {
                            case 0:
                                v66Var.getClass();
                                v66Var.c(q58.e(0.3f, 1.0f, ((Number) ljVar2.e()).floatValue()));
                                v66Var.r(q58.e(0.8f, 1.0f, ((Number) ljVar2.e()).floatValue()));
                                v66Var.s(q58.e(0.8f, 1.0f, ((Number) ljVar2.e()).floatValue()));
                                v66Var.k(y40Var2);
                                v66Var.j(1);
                                break;
                            default:
                                v66Var.getClass();
                                v66Var.c(q58.e(0.0f, 1.0f, ((Number) ljVar2.e()).floatValue()));
                                v66Var.k(y40Var2);
                                v66Var.j(1);
                                break;
                        }
                        return mm7Var;
                    }
                };
                ra3Var3.k0(objO11);
            }
            lu4 lu4VarB2 = j89.b(lu4VarK, (z83) objO11);
            boolean zH2 = ra3Var3.h(ljVar) | ra3Var3.h(zfVar) | ra3Var3.h(path) | ra3Var3.h(paint2) | ra3Var3.h(paint4) | ra3Var3.h(a37Var2);
            Object objO12 = ra3Var3.O();
            if (zH2 || objO12 == lo8Var) {
                q70 q70Var = new q70(ljVar, zfVar, path, paint2, paint4, a37Var2, 7);
                ra3Var3.k0(q70Var);
                objO12 = q70Var;
            }
            lu4 lu4VarC = d79.c(lu4VarB2, (z83) objO12);
            sn4 sn4VarD2 = o70.d(ro3.V, false);
            int iHashCode2 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL2 = ra3Var3.l();
            lu4 lu4VarD2 = x29.d(ra3Var3, lu4VarC);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var, ra3Var3, sn4VarD2);
            t58.e(xj1Var2, ra3Var3, qk5VarL2);
            hi0.r(iHashCode2, ra3Var3, xj1Var3, ra3Var3);
            t58.e(xj1Var4, ra3Var3, lu4VarD2);
            xz2 xz2Var = nt6.c;
            boolean zH3 = ra3Var3.h(ljVar) | ra3Var3.f(y40Var);
            Object objO13 = ra3Var3.O();
            if (zH3 || objO13 == lo8Var) {
                final int i4 = 1;
                objO13 = new z83() { // from class: fw7
                    @Override // defpackage.z83
                    public final Object n(Object obj3) {
                        int i5 = i4;
                        mm7 mm7Var = mm7.a;
                        y40 y40Var2 = y40Var;
                        lj ljVar2 = ljVar;
                        v66 v66Var = (v66) obj3;
                        switch (i5) {
                            case 0:
                                v66Var.getClass();
                                v66Var.c(q58.e(0.3f, 1.0f, ((Number) ljVar2.e()).floatValue()));
                                v66Var.r(q58.e(0.8f, 1.0f, ((Number) ljVar2.e()).floatValue()));
                                v66Var.s(q58.e(0.8f, 1.0f, ((Number) ljVar2.e()).floatValue()));
                                v66Var.k(y40Var2);
                                v66Var.j(1);
                                break;
                            default:
                                v66Var.getClass();
                                v66Var.c(q58.e(0.0f, 1.0f, ((Number) ljVar2.e()).floatValue()));
                                v66Var.k(y40Var2);
                                v66Var.j(1);
                                break;
                        }
                        return mm7Var;
                    }
                };
                ra3Var3.k0(objO13);
            }
            lu4 lu4VarB3 = j89.b(xz2Var, (z83) objO13);
            sn4 sn4VarD3 = o70.d(b30Var, false);
            int iHashCode3 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL3 = ra3Var3.l();
            lu4 lu4VarD3 = x29.d(ra3Var3, lu4VarB3);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var, ra3Var3, sn4VarD3);
            t58.e(xj1Var2, ra3Var3, qk5VarL3);
            hi0.r(iHashCode3, ra3Var3, xj1Var3, ra3Var3);
            t58.e(xj1Var4, ra3Var3, lu4VarD3);
            nc7.b("", j89.c(iu4Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, y40Var, 1040383), ef1.e, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var3.j(jn4.a)).b.h, ra3Var, 390, 0, 131064);
            ra3 ra3Var4 = ra3Var;
            Object objO14 = ra3Var4.O();
            if (objO14 == lo8Var) {
                objO14 = new gg1(2);
                ra3Var4.k0(objO14);
            }
            x7a.a((x83) objO14, nt6.i(iu4Var, 50.0f), false, null, null, null, null, null, t59.a, ra3Var4, 805306422, 508);
            ra3Var4.p(true);
            ra3Var4.p(true);
            boolean zH4 = ra3Var4.h(ljVar) | ((i2 & 14) == 4);
            Object objO15 = ra3Var4.O();
            if (zH4 || objO15 == lo8Var) {
                x83Var2 = x83Var;
                ho0 ho0Var = new ho0(x83Var2, ljVar, ns1Var2, ns1Var3, null);
                ra3Var4.k0(ho0Var);
                objO15 = ho0Var;
            } else {
                x83Var2 = x83Var;
            }
            f79.c((n93) objO15, ra3Var4, mm7.a);
            ra3Var4.p(true);
            ra3Var2 = ra3Var4;
        } else {
            i = i;
            ra3Var3.U();
            ra3Var2 = ra3Var3;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new t1(i, 22, x83Var2);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.ExpandLess", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new lj5(12.0f, 8.0f));
        arrayList.add(new sj5(-6.0f, 6.0f));
        arrayList.add(new sj5(1.41f, 1.41f));
        arrayList.add(new kj5(12.0f, 10.83f));
        arrayList.add(new sj5(4.59f, 4.58f));
        arrayList.add(new kj5(18.0f, 14.0f));
        arrayList.add(new sj5(-6.0f, -6.0f));
        arrayList.add(hj5.c);
        jt3.a(jt3Var, arrayList, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static d26 c(Context context, AttributeSet attributeSet, int i, int i2) {
        d26 d26Var = new d26();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, gz5.a, i, i2);
        d26Var.a = typedArrayObtainStyledAttributes.getInt(0, 1);
        d26Var.b = typedArrayObtainStyledAttributes.getInt(10, 1);
        d26Var.c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        d26Var.d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return d26Var;
    }
}
