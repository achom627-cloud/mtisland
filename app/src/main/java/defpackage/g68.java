package defpackage;

import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import com.pryshedko.mtisland.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class g68 implements wq1, zf5, n76, wh7, jh7, n08, sc1, zi1, jb5 {
    public static g68 V;
    public static final g68 W = new g68(1);
    public static final /* synthetic */ g68 X = new g68(2);
    public static final g68 Y = new g68(3);
    public static final g68 Z = new g68(4);
    public static final g68 a0 = new g68(5);
    public static final g68 b0 = new g68(6);
    public static final g68 c0 = new g68(7);
    public static final g68 d0 = new g68(8);
    public static final /* synthetic */ g68 e0 = new g68(9);
    public static final /* synthetic */ g68 f0 = new g68(28);
    public static final /* synthetic */ g68 g0 = new g68(29);
    public final /* synthetic */ int U;

    public /* synthetic */ g68(int i) {
        this.U = i;
    }

    public static final xi d(String str, int i) {
        WeakHashMap weakHashMap = cz7.w;
        return new xi(str, i);
    }

    public static final ir7 e(String str, int i) {
        WeakHashMap weakHashMap = cz7.w;
        return new ir7(new vw3(0, 0, 0, 0), str);
    }

    public static cz7 f(ra3 ra3Var) {
        View view = (View) ra3Var.j(id.f);
        cz7 cz7VarH = h(view);
        boolean zH = ra3Var.h(cz7VarH) | ra3Var.h(view);
        Object objO = ra3Var.O();
        if (zH || objO == wk1.a) {
            objO = new yj7(11, cz7VarH, view);
            ra3Var.k0(objO);
        }
        f79.a(cz7VarH, (z83) objO, ra3Var);
        return cz7VarH;
    }

    public static ow5 g(long j) {
        ow5 ow5Var = (ow5) df1.I((int) j, ow5.a0);
        return ow5Var == null ? ow5.V : ow5Var;
    }

    public static cz7 h(View view) {
        cz7 cz7Var;
        WeakHashMap weakHashMap = cz7.w;
        synchronized (weakHashMap) {
            try {
                Object cz7Var2 = weakHashMap.get(view);
                if (cz7Var2 == null) {
                    cz7Var2 = new cz7(view);
                    weakHashMap.put(view, cz7Var2);
                }
                cz7Var = (cz7) cz7Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cz7Var;
    }

    public static synchronized void i() {
        if (V == null) {
            V = new g68(0);
        }
    }

    @Override // defpackage.wh7, defpackage.v93
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // defpackage.sc1
    public long b() {
        return SystemClock.elapsedRealtime();
    }

    public void c(lu4 lu4Var, float f, float f2, mo6 mo6Var, long j, ra3 ra3Var, int i) {
        lu4 lu4Var2;
        float f3;
        float f4;
        mo6 mo6Var2;
        long j2;
        lu4 lu4Var3;
        final float f5;
        long j3;
        mo6 mo6Var3;
        final float f6;
        ra3Var.c0(-1364277227);
        int i2 = i | 9366;
        if (ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                s86 s86Var = ((hn4) ra3Var.j(jn4.a)).c.e;
                long jE = hg1.e(18, ra3Var);
                lu4Var3 = iu4.b;
                f5 = 32.0f;
                j3 = jE;
                mo6Var3 = s86Var;
                f6 = 4.0f;
            } else {
                ra3Var.U();
                lu4Var3 = lu4Var;
                f5 = f;
                f6 = f2;
                mo6Var3 = mo6Var;
                j3 = j;
            }
            ra3Var.q();
            String strB = w6a.b(R.string.m3c_bottom_sheet_drag_handle_description, ra3Var);
            int i3 = pq6.a;
            lu4 lu4VarK = ze9.k(lu4Var3, 0.0f, 22.0f, 1);
            boolean zF = ra3Var.f(strB);
            Object objO = ra3Var.O();
            if (zF || objO == wk1.a) {
                objO = new m5(strB, 4);
                ra3Var.k0(objO);
            }
            long j4 = j3;
            l57.a(pk6.b(lu4VarK, false, (z83) objO), mo6Var3, j4, 0L, 0.0f, 0.0f, null, i29.c(-1039573072, new n93() { // from class: j60
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ra3 ra3Var2 = (ra3) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                        o70.a(nt6.k(iu4.b, f5, f6), ra3Var2, 0);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 12582912, 120);
            mo6Var2 = mo6Var3;
            j2 = j4;
            lu4Var2 = lu4Var3;
            f3 = f5;
            f4 = f6;
        } else {
            ra3Var.U();
            lu4Var2 = lu4Var;
            f3 = f;
            f4 = f2;
            mo6Var2 = mo6Var;
            j2 = j;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new k60(this, lu4Var2, f3, f4, mo6Var2, j2, i);
        }
    }

    @Override // defpackage.zi1
    public Object j(d66 d66Var) {
        return new wd1(0);
    }

    @Override // defpackage.n08
    public c40 l(int i, int i2, uz uzVar, String str) {
        int i3;
        c40 c40Var;
        int i4;
        int i5;
        if (str.isEmpty()) {
            ev2.o("Found empty contents");
            return null;
        }
        if (uzVar != uz.Z) {
            e83.y(uzVar, "Can only encode DATA_MATRIX, but got ");
            return null;
        }
        if (i < 0 || i2 < 0) {
            e83.c(i, i2, "Requested dimensions can't be negative: ");
            return null;
        }
        tr2[] tr2VarArr = {new tm9(9), new sv4(12), new la7(0), new la7(1), new cn2(15), new hu4(11)};
        xr2 xr2Var = new xr2(str);
        d77 d77Var = d77.U;
        xr2Var.b = d77Var;
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            xr2Var.d((char) 236);
            xr2Var.g = 2;
            xr2Var.d += 7;
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            xr2Var.d((char) 237);
            xr2Var.g = 2;
            xr2Var.d += 7;
        }
        int i6 = 0;
        while (xr2Var.b()) {
            tr2VarArr[i6].o(xr2Var);
            int i7 = xr2Var.e;
            if (i7 >= 0) {
                xr2Var.e = -1;
                i6 = i7;
            }
        }
        StringBuilder sb = xr2Var.c;
        int length = sb.length();
        xr2Var.c(sb.length());
        int i8 = xr2Var.f.b;
        if (length < i8 && i6 != 0 && i6 != 5 && i6 != 4) {
            xr2Var.d((char) 254);
        }
        if (sb.length() < i8) {
            sb.append((char) 129);
        }
        while (sb.length() < i8) {
            int length2 = ((sb.length() + 1) * 149) % 253;
            int i9 = length2 + 130;
            if (i9 > 254) {
                i9 = length2 - 124;
            }
            sb.append((char) i9);
        }
        String string = sb.toString();
        c77 c77VarE = c77.e(string.length(), d77Var);
        int i10 = c77VarE.e;
        int i11 = c77VarE.d;
        int[] iArr = qt2.a;
        int length3 = string.length();
        int i12 = c77VarE.b;
        int i13 = c77VarE.c;
        if (length3 != i12) {
            ev2.o("The number of codewords does not match the selected symbol");
            return null;
        }
        StringBuilder sb2 = new StringBuilder(i12 + i13);
        sb2.append(string);
        int iC = c77VarE.c();
        if (iC == 1) {
            sb2.append(qt2.a(string, i13));
        } else {
            sb2.setLength(sb2.capacity());
            int[] iArr2 = new int[iC];
            int[] iArr3 = new int[iC];
            int i14 = 0;
            while (i14 < iC) {
                int i15 = i14 + 1;
                iArr2[i14] = c77VarE.a(i15);
                iArr3[i14] = c77VarE.h;
                i14 = i15;
            }
            for (int i16 = 0; i16 < iC; i16++) {
                StringBuilder sb3 = new StringBuilder(iArr2[i16]);
                for (int i17 = i16; i17 < i12; i17 += iC) {
                    sb3.append(string.charAt(i17));
                }
                String strA = qt2.a(sb3.toString(), iArr3[i16]);
                int i18 = i16;
                int i19 = 0;
                while (i18 < iArr3[i16] * iC) {
                    sb2.setCharAt(i12 + i18, strA.charAt(i19));
                    i18 += iC;
                    i19++;
                }
            }
        }
        String string2 = sb2.toString();
        int iB = c77VarE.b() * i11;
        int iD = c77VarE.d() * i10;
        vp vpVar = new vp(iB, iD, string2);
        int i20 = vpVar.c;
        byte[] bArr = (byte[]) vpVar.e;
        int i21 = 0;
        int i22 = 4;
        int i23 = 0;
        while (true) {
            if (i22 == iD && i23 == 0) {
                int i24 = iD - 1;
                vpVar.j(i24, 0, i21, 1);
                vpVar.j(i24, 1, i21, 2);
                vpVar.j(i24, 2, i21, 3);
                vpVar.j(0, iB - 2, i21, 4);
                int i25 = iB - 1;
                vpVar.j(0, i25, i21, 5);
                vpVar.j(1, i25, i21, 6);
                vpVar.j(2, i25, i21, 7);
                vpVar.j(3, i25, i21, 8);
                i21++;
            }
            i3 = iD - 2;
            if (i22 == i3 && i23 == 0 && iB % 4 != 0) {
                vpVar.j(iD - 3, 0, i21, 1);
                vpVar.j(i3, 0, i21, 2);
                vpVar.j(iD - 1, 0, i21, 3);
                vpVar.j(0, iB - 4, i21, 4);
                vpVar.j(0, iB - 3, i21, 5);
                vpVar.j(0, iB - 2, i21, 6);
                int i26 = iB - 1;
                vpVar.j(0, i26, i21, 7);
                vpVar.j(1, i26, i21, 8);
                i21++;
            }
            if (i22 == i3 && i23 == 0 && iB % 8 == 4) {
                vpVar.j(iD - 3, 0, i21, 1);
                vpVar.j(i3, 0, i21, 2);
                vpVar.j(iD - 1, 0, i21, 3);
                vpVar.j(0, iB - 2, i21, 4);
                int i27 = iB - 1;
                vpVar.j(0, i27, i21, 5);
                vpVar.j(1, i27, i21, 6);
                vpVar.j(2, i27, i21, 7);
                vpVar.j(3, i27, i21, 8);
                i21++;
            }
            if (i22 == iD + 4 && i23 == 2 && iB % 8 == 0) {
                int i28 = iD - 1;
                vpVar.j(i28, 0, i21, 1);
                int i29 = iB - 1;
                vpVar.j(i28, i29, i21, 2);
                int i30 = iB - 3;
                vpVar.j(0, i30, i21, 3);
                int i31 = iB - 2;
                vpVar.j(0, i31, i21, 4);
                vpVar.j(0, i29, i21, 5);
                vpVar.j(1, i30, i21, 6);
                vpVar.j(1, i31, i21, 7);
                vpVar.j(1, i29, i21, 8);
                i21++;
            }
            while (true) {
                if (i22 < iD && i23 >= 0 && bArr[(i22 * i20) + i23] < 0) {
                    vpVar.p(i22, i23, i21);
                    i21++;
                }
                int i32 = i22 - 2;
                int i33 = i23 + 2;
                if (i32 < 0 || i33 >= iB) {
                    break;
                }
                i22 = i32;
                i23 = i33;
            }
            int i34 = i22 - 1;
            int i35 = i23 + 5;
            while (true) {
                if (i34 >= 0 && i35 < iB && bArr[(i34 * i20) + i35] < 0) {
                    vpVar.p(i34, i35, i21);
                    i21++;
                }
                int i36 = i34 + 2;
                int i37 = i35 - 2;
                if (i36 >= iD || i37 < 0) {
                    break;
                }
                i34 = i36;
                i35 = i37;
            }
            i22 = i34 + 5;
            i23 = i35 - 1;
            if (i22 >= iD && i23 >= iB) {
                break;
            }
            c77VarE = c77VarE;
            i20 = i20;
        }
        int i38 = iB - 1;
        int i39 = iD - 1;
        if (bArr[(i39 * i20) + i38] < 0) {
            bArr[(i39 * i20) + i38] = 1;
            bArr[(i3 * i20) + (iB - 2)] = 1;
        }
        int iB2 = c77VarE.b() * i11;
        int iD2 = c77VarE.d() * i10;
        lb0 lb0Var = new lb0((c77VarE.b() * 2) + (c77VarE.b() * i11), (c77VarE.d() * 2) + (c77VarE.d() * i10));
        int i40 = 0;
        for (int i41 = 0; i41 < iD2; i41++) {
            int i42 = i41 % i10;
            if (i42 == 0) {
                int i43 = 0;
                for (int i44 = 0; i44 < (c77VarE.b() * 2) + (c77VarE.b() * i11); i44++) {
                    lb0Var.c(i43, i40, i44 % 2 == 0);
                    i43++;
                }
                i40++;
            }
            int i45 = 0;
            for (int i46 = 0; i46 < iB2; i46++) {
                int i47 = i46 % i11;
                if (i47 == 0) {
                    lb0Var.c(i45, i40, true);
                    i45++;
                }
                lb0Var.c(i45, i40, bArr[(i41 * i20) + i46] == 1);
                int i48 = i45 + 1;
                if (i47 == i11 - 1) {
                    lb0Var.c(i48, i40, i41 % 2 == 0);
                    i45 += 2;
                } else {
                    i45 = i48;
                }
            }
            int i49 = i40 + 1;
            if (i42 == i10 - 1) {
                int i50 = 0;
                for (int i51 = 0; i51 < (c77VarE.b() * 2) + (c77VarE.b() * i11); i51++) {
                    lb0Var.c(i50, i49, true);
                    i50++;
                }
                i40 += 2;
            } else {
                i40 = i49;
            }
        }
        int i52 = lb0Var.b;
        int iMax = Math.max(i, i52);
        int i53 = lb0Var.c;
        int iMax2 = Math.max(i2, i53);
        int iMin = Math.min(iMax / i52, iMax2 / i53);
        int i54 = (iMax - (i52 * iMin)) / 2;
        int i55 = (iMax2 - (i53 * iMin)) / 2;
        if (i2 < i53 || i < i52) {
            c40Var = new c40(i52, i53);
            i4 = 0;
            i5 = 0;
        } else {
            c40Var = new c40(i, i2);
            i4 = i54;
            i5 = i55;
        }
        int[] iArr4 = c40Var.X;
        int length4 = iArr4.length;
        for (int i56 = 0; i56 < length4; i56++) {
            iArr4[i56] = 0;
        }
        int i57 = i5;
        int i58 = 0;
        while (i58 < i53) {
            int i59 = i4;
            int i60 = 0;
            while (i60 < i52) {
                if (lb0Var.a(i60, i58) == 1) {
                    c40Var.c(i59, i57, iMin, iMin);
                }
                i60++;
                i59 += iMin;
            }
            i58++;
            i57 += iMin;
        }
        return c40Var;
    }

    @Override // defpackage.jb5
    public /* synthetic */ void o(Exception exc) {
        my2[] my2VarArr = pd5.a;
        Log.e("OptionalModuleUtils", "Failed to check feature availability", exc);
    }

    public String toString() {
        switch (this.U) {
            case 7:
                return "Start";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.zf5
    public int a(n84 n84Var, int i) {
        return i;
    }
}
