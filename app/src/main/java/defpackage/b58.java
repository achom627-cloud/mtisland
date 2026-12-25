package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b58 {
    public static kt3 a;

    public static final void a(j6 j6Var, ra3 ra3Var, int i) {
        j6 j6Var2 = j6Var;
        j6Var2.getClass();
        ra3Var.c0(-999453686);
        int i2 = (ra3Var.h(j6Var2) ? 4 : 2) | i;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(j6Var2.p, ra3Var);
            Context context = (Context) ra3Var.j(id.b);
            oy4 oy4VarC2 = a5a.c(j6Var2.l, ra3Var);
            oy4 oy4VarC3 = a5a.c(j6Var2.o, ra3Var);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = Boolean.valueOf(aa9.d(context));
                ra3Var.k0(objO);
            }
            boolean zBooleanValue = ((Boolean) objO).booleanValue();
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            int i3 = i2 & 14;
            boolean zH = (i3 == 4 || ra3Var.h(j6Var2)) | ra3Var.h(context) | ra3Var.f(oy4VarC);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == obj) {
                Object s7Var = new s7(context, zBooleanValue, j6Var2, oy4VarC, 1);
                j6Var2 = j6Var2;
                ra3Var.k0(s7Var);
                objO2 = s7Var;
            }
            xq7.c((x83) objO2, ra3Var, 0);
            xz2 xz2Var = nt6.c;
            float f = gn1.a;
            ij1 ij1VarC = i29.c(1235948464, new e8(6, j6Var2, oy4VarC3, oy4VarC), ra3Var);
            boolean zF = ra3Var.f(oy4VarC2) | ra3Var.f(oy4VarC) | ra3Var.h(pg1Var) | (i3 == 4 || ra3Var.h(j6Var2));
            Object objO3 = ra3Var.O();
            if (zF || objO3 == obj) {
                Object n7Var = new n7(pg1Var, (u10) j6Var2, oy4VarC2, oy4VarC, 4);
                ra3Var.k0(n7Var);
                objO3 = n7Var;
            }
            gf5.c(xz2Var, sj8.a, ij1VarC, (z83) objO3, false, null, null, null, ra3Var, 3462, 480);
        } else {
            j6Var2 = j6Var2;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new f6(j6Var2, i, 9);
        }
    }

    public static final void b(j6 j6Var, ra3 ra3Var, int i) {
        j6Var.getClass();
        ra3Var.c0(115927780);
        int i2 = 4;
        int i3 = (ra3Var.h(j6Var) ? 4 : 2) | i;
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(j6Var.l, ra3Var);
            oy4 oy4VarC2 = a5a.c(j6Var.p, ra3Var);
            oy4 oy4VarC3 = a5a.c(j6Var.o, ra3Var);
            xz2 xz2Var = nt6.c;
            float f = gn1.a;
            ij1 ij1VarC = i29.c(998089439, new ud0(28, j6Var, oy4VarC3), ra3Var);
            ij1 ij1VarC2 = i29.c(-1186186498, new f6(j6Var, 10), ra3Var);
            int i4 = i3 & 14;
            boolean z = i4 == 4 || ra3Var.h(j6Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z || objO == lo8Var) {
                objO = new zd0(j6Var, 8);
                ra3Var.k0(objO);
            }
            z83 z83Var = (z83) objO;
            boolean z2 = ((y31) oy4VarC2.getValue()).a.w0;
            boolean z3 = i4 == 4 || ra3Var.h(j6Var);
            Object objO2 = ra3Var.O();
            int i5 = 5;
            if (z3 || objO2 == lo8Var) {
                objO2 = new yd0(j6Var, i5);
                ra3Var.k0(objO2);
            }
            gf5.c(xz2Var, ij1VarC, ij1VarC2, z83Var, z2, (x83) objO2, i29.c(-1333355654, new f6(j6Var, 3), ra3Var), i29.c(777335705, new e8(i5, oy4VarC2, (Object) j6Var, (Object) oy4VarC), ra3Var), ra3Var, 113249670, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new f6(j6Var, i, i2);
        }
    }

    public static final void c(j6 j6Var, ra3 ra3Var, int i) {
        j6Var.getClass();
        ra3Var.c0(391572590);
        int i2 = i | (ra3Var.h(j6Var) ? 4 : 2);
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(j6Var.p, ra3Var);
            lu4 lu4VarE = x79.e(nt6.c, 22.0f, 0.0f, 0.0f, ra3Var, 14);
            int i3 = st6.a;
            wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var) + 98.0f, 7);
            boolean zF = ra3Var.f(oy4VarC) | ((i2 & 14) == 4 || ra3Var.h(j6Var));
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new n(19, j6Var, oy4VarC);
                ra3Var.k0(objO);
            }
            s8a.a(lu4VarE, null, wf5VarD, null, null, null, false, null, (z83) objO, ra3Var, 0, 506);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new f6(j6Var, i, 5);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    public static final void d(al7 al7Var, StringBuilder sb) {
        sb.append(al7Var.d().U);
        String str = al7Var.d().U;
        switch (str) {
            case "mailto":
                StringBuilder sb2 = new StringBuilder();
                String str2 = al7Var.e;
                String str3 = al7Var.f;
                if (str2 != null) {
                    sb2.append(str2);
                    if (str3 != null) {
                        sb2.append(':');
                        sb2.append(str3);
                    }
                    sb2.append("@");
                }
                CharSequence string = sb2.toString();
                CharSequence charSequence = al7Var.a;
                sb.append(":");
                sb.append(string);
                sb.append(charSequence);
                break;
            case "tel":
                CharSequence charSequence2 = al7Var.a;
                sb.append(":");
                sb.append(charSequence2);
                break;
            case "data":
                CharSequence charSequence3 = al7Var.a;
                sb.append(":");
                sb.append(charSequence3);
                break;
            case "file":
                CharSequence charSequence4 = al7Var.a;
                String strF = f(al7Var);
                sb.append("://");
                sb.append(charSequence4);
                strF.getClass();
                boolean z = false;
                if (strF.length() > 0 && n58.c(strF.charAt(0), '/', false)) {
                    z = true;
                }
                if (!z) {
                    sb.append('/');
                }
                sb.append((CharSequence) strF);
                d58.b(sb, "", al7Var.i, al7Var.b);
            case "about":
                CharSequence charSequence5 = al7Var.a;
                sb.append(":");
                sb.append(charSequence5);
                break;
            default:
                if (str.equals("mailto")) {
                    StringBuilder sb3 = new StringBuilder();
                    String str4 = al7Var.e;
                    String str5 = al7Var.f;
                    if (str4 != null) {
                        sb3.append(str4);
                        if (str5 != null) {
                            sb3.append(':');
                            sb3.append(str5);
                        }
                        sb3.append("@");
                    }
                    CharSequence string2 = sb3.toString();
                    CharSequence charSequence6 = al7Var.a;
                    sb.append(":");
                    sb.append(string2);
                    sb.append(charSequence6);
                    break;
                }
                sb.append("://");
                sb.append(e(al7Var));
                d58.b(sb, f(al7Var), al7Var.i, al7Var.b);
                if (al7Var.g.length() > 0) {
                    sb.append('#');
                    sb.append(al7Var.g);
                    break;
                }
                break;
        }
    }

    public static final String e(al7 al7Var) {
        al7Var.getClass();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        String str = al7Var.e;
        String str2 = al7Var.f;
        if (str != null) {
            sb2.append(str);
            if (str2 != null) {
                sb2.append(':');
                sb2.append(str2);
            }
            sb2.append("@");
        }
        sb.append(sb2.toString());
        sb.append(al7Var.a);
        int i = al7Var.c;
        if (i != 0 && i != al7Var.d().V) {
            sb.append(":");
            sb.append(String.valueOf(al7Var.c));
        }
        return sb.toString();
    }

    public static final String f(al7 al7Var) {
        List list = al7Var.h;
        if (list.isEmpty()) {
            return "";
        }
        if (list.size() == 1) {
            return ((CharSequence) df1.F(list)).length() == 0 ? "/" : (String) df1.F(list);
        }
        return df1.O(list, "/", null, null, null, 62);
    }

    public static final kt3 g() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Map", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarW = j33.w(14.65f, 4.98f, -5.0f, -1.75f);
        bj5VarW.e(-0.42f, -0.15f, -0.88f, -0.15f, -1.3f, -0.01f);
        bj5VarW.h(4.36f, 4.56f);
        bj5VarW.d(3.55f, 4.84f, 3.0f, 5.6f, 3.0f, 6.46f);
        bj5VarW.o(11.85f);
        bj5VarW.e(0.0f, 1.41f, 1.41f, 2.37f, 2.72f, 1.86f);
        bj5VarW.i(2.93f, -1.14f);
        bj5VarW.e(0.22f, -0.09f, 0.47f, -0.09f, 0.69f, -0.01f);
        bj5VarW.i(5.0f, 1.75f);
        bj5VarW.e(0.42f, 0.15f, 0.88f, 0.15f, 1.3f, 0.01f);
        bj5VarW.i(3.99f, -1.34f);
        bj5VarW.e(0.81f, -0.27f, 1.36f, -1.04f, 1.36f, -1.9f);
        bj5VarW.n(5.69f);
        bj5VarW.e(0.0f, -1.41f, -1.41f, -2.37f, -2.72f, -1.86f);
        bj5VarW.i(-2.93f, 1.14f);
        bj5VarW.e(-0.22f, 0.08f, -0.46f, 0.09f, -0.69f, 0.01f);
        kq5.C(bj5VarW, 15.0f, 18.89f, -6.0f, -2.11f);
        bj5VarW.n(5.11f);
        bj5VarW.i(6.0f, 2.11f);
        bj5VarW.o(11.67f);
        bj5VarW.c();
        jt3.a(jt3Var, bj5VarW.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final void h(al7 al7Var, String str) {
        List arrayList;
        al7Var.getClass();
        str.getClass();
        if (r27.G(str)) {
            arrayList = kr2.U;
        } else {
            arrayList = str.equals("/") ? bl7.a : new ArrayList(r27.Q(str, new char[]{'/'}));
        }
        al7Var.e(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object i(xq1 xq1Var, Object obj, Object obj2, n93 n93Var, rp1 rp1Var) throws Throwable {
        u81 u81Var;
        Object objE;
        Object objK;
        if (rp1Var instanceof u81) {
            u81Var = (u81) rp1Var;
            int i = u81Var.b0;
            if ((i & Integer.MIN_VALUE) != 0) {
                u81Var.b0 = i - Integer.MIN_VALUE;
            } else {
                u81Var = new u81(rp1Var);
            }
        } else {
            u81Var = new u81(rp1Var);
        }
        Object obj3 = u81Var.a0;
        int i2 = u81Var.b0;
        if (i2 != 0) {
            if (i2 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj4 = u81Var.Z;
            xq1 xq1Var2 = u81Var.Y;
            try {
                fy9.e(obj3);
                objE = obj4;
                xq1Var = xq1Var2;
                bu9.c(xq1Var, objE);
                return obj3;
            } catch (Throwable th) {
                objE = obj4;
                xq1Var = xq1Var2;
                th = th;
                bu9.c(xq1Var, objE);
                throw th;
            }
        }
        fy9.e(obj3);
        objE = bu9.e(xq1Var, obj2);
        try {
            u81Var.X = obj;
            u81Var.Y = xq1Var;
            u81Var.Z = objE;
            u81Var.b0 = 1;
            yy6 yy6Var = new yy6(u81Var, xq1Var);
            if (n93Var == null) {
                objK = o6a.e(n93Var, obj, yy6Var);
            } else {
                qj7.f(2, n93Var);
                objK = n93Var.k(obj, yy6Var);
            }
            obj3 = objK;
            Object obj5 = hr1.U;
            if (obj3 == obj5) {
                return obj5;
            }
            bu9.c(xq1Var, objE);
            return obj3;
        } catch (Throwable th2) {
            th = th2;
            bu9.c(xq1Var, objE);
            throw th;
        }
    }
}
