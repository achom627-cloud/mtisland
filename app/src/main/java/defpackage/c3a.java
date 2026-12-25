package defpackage;

import android.app.LocaleManager;
import android.content.Context;
import android.os.Build;
import android.os.LocaleList;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c3a {
    public static kt3 a;

    public static final rq a(Context context) {
        context.getClass();
        return new rq(context, new v1(context, 2));
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Headphones", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = kq5.i(3.0f, 12.0f, 7.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(2.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.o(-4.0f);
        bj5VarI.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        bj5VarI.f(5.0f);
        bj5VarI.o(-1.0f);
        bj5VarI.e(0.0f, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
        bj5VarI.m(7.0f, 3.13f, 7.0f, 7.0f);
        bj5VarI.o(1.0f);
        bj5VarI.g(-2.0f);
        bj5VarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarI.o(4.0f);
        bj5VarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarI.g(2.0f);
        bj5VarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        bj5VarI.o(-7.0f);
        bj5VarI.e(0.0f, -4.97f, -4.03f, -9.0f, -9.0f, -9.0f);
        bj5VarI.l(3.0f, 7.03f, 3.0f, 12.0f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final void c(zf zfVar, int i, boolean z, pd4 pd4Var, float f, float f2) {
        boolean z2;
        ms1 ms1Var;
        boolean z3;
        zfVar.l();
        int iB = pd4Var.b();
        ms1 ms1Var2 = null;
        boolean z4 = true;
        int i2 = 0;
        while (i2 < iB) {
            ms1 ms1Var3 = (ms1) pd4Var.get(i2);
            if (z4) {
                float[] fArr = ms1Var3.a;
                zfVar.i(fArr[0], fArr[1]);
                if (i != 0) {
                    ms1Var2 = ms1Var3;
                }
                ms1Var = ms1Var2;
                z3 = false;
            } else {
                ms1Var = ms1Var2;
                z3 = z4;
            }
            float[] fArr2 = ms1Var3.a;
            zfVar.f(fArr2[2], fArr2[3], fArr2[4], fArr2[5], ms1Var3.a(), ms1Var3.b());
            i2++;
            z4 = z3;
            ms1Var2 = ms1Var;
        }
        if (z) {
            int iB2 = pd4Var.b();
            boolean z5 = true;
            int i3 = 0;
            while (i3 < iB2) {
                ms1 ms1Var4 = (ms1) pd4Var.get(i3);
                if (z5) {
                    float[] fArr3 = ms1Var4.a;
                    zfVar.h(fArr3[0], fArr3[1]);
                    z2 = false;
                } else {
                    z2 = z5;
                }
                float[] fArr4 = ms1Var4.a;
                zfVar.f(fArr4[2], fArr4[3], fArr4[4], fArr4[5], ms1Var4.a(), ms1Var4.b());
                i3++;
                z5 = z2;
            }
        }
        zfVar.e();
        if (i == 0 || ms1Var2 == null) {
            return;
        }
        float fAtan2 = (float) ((((double) ((float) Math.atan2(((ms1) pd4Var.get(0)).a[1] - f2, ((ms1) pd4Var.get(0)).a[0] - f))) * 180.0d) / 3.141592653589793d);
        float[] fArrA = mn4.a();
        mn4.e(fArrA, (-fAtan2) + i);
        zfVar.m(fArrA);
    }

    public static final LocaleList d(Context context) {
        Object g66Var;
        context.getClass();
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                LocaleManager localeManagerB = d2.b(context.getSystemService(d2.l()));
                if (localeManagerB == null || (g66Var = localeManagerB.getApplicationLocales()) == null) {
                    g66Var = LocaleList.getEmptyLocaleList();
                    g66Var.getClass();
                }
            } else {
                g66Var = LocaleList.forLanguageTags(io.b().d());
                g66Var.getClass();
            }
        } catch (Throwable th) {
            g66Var = new g66(th);
        }
        LocaleList emptyLocaleList = LocaleList.getEmptyLocaleList();
        if (g66Var instanceof g66) {
            g66Var = emptyLocaleList;
        }
        return (LocaleList) g66Var;
    }

    public static zf e(xu4 xu4Var, float f, zf zfVar, boolean z, int i) {
        int i2 = (i & 4) != 0 ? 270 : 0;
        boolean z2 = (i & 8) != 0 ? false : z;
        float f2 = (i & 32) != 0 ? 0.0f : 0.5f;
        float f3 = (i & 64) != 0 ? 0.0f : 0.5f;
        xu4Var.getClass();
        pd4 pd4VarG = qz8.g();
        ArrayList arrayList = xu4Var.a;
        int size = arrayList.size();
        ms1 ms1Var = null;
        ms1 ms1Var2 = null;
        int i3 = 0;
        while (i3 < size) {
            float[] fArr = new float[8];
            for (int i4 = 0; i4 < 8; i4++) {
                fArr[i4] = qq7.b(((ms1) ((ch5) arrayList.get(i3)).U).a[i4], ((ms1) ((ch5) arrayList.get(i3)).V).a[i4], f);
            }
            ms1 ms1Var3 = new ms1(fArr);
            if (ms1Var2 == null) {
                ms1Var2 = ms1Var3;
            }
            if (ms1Var != null) {
                pd4VarG.add(ms1Var);
            }
            i3++;
            ms1Var = ms1Var3;
        }
        if (ms1Var != null && ms1Var2 != null) {
            float[] fArr2 = ms1Var.a;
            float f4 = fArr2[0];
            float f5 = fArr2[1];
            float f6 = fArr2[2];
            float f7 = fArr2[3];
            float f8 = fArr2[4];
            float f9 = fArr2[5];
            float[] fArr3 = ms1Var2.a;
            pd4VarG.add(m79.a(f4, f5, f6, f7, f8, f9, fArr3[0], fArr3[1]));
        }
        c(zfVar, i2, z2, qz8.f(pd4VarG), f2, f3);
        return zfVar;
    }

    public static zf f(y86 y86Var, zf zfVar, boolean z, int i) {
        if ((i & 1) != 0) {
            zfVar = bg.a();
        }
        zf zfVar2 = zfVar;
        int i2 = (i & 2) != 0 ? 270 : 0;
        boolean z2 = (i & 4) != 0 ? false : z;
        pd4 pd4Var = y86Var.c;
        long j = y86Var.b;
        c(zfVar2, i2, z2, pd4Var, xf9.e(j), xf9.f(j));
        return zfVar2;
    }

    public static final y86 g(y86 y86Var, float[] fArr) {
        bk5 bk5Var = new bk5();
        bk5Var.a = fArr;
        return y86Var.c(bk5Var);
    }
}
