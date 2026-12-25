package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k6a implements jr7, eu3, lq4, ks, ms, wq1, pn3, n08, bs1, kq6, d28, zi1, fm2, wh7 {
    public static k6a V;
    public static volatile Boolean d0;
    public final /* synthetic */ int U;
    public static final k6a W = new k6a(1);
    public static final k6a X = new k6a(2);
    public static final k6a Y = new k6a(3);
    public static final k6a Z = new k6a(4);
    public static final k6a a0 = new k6a(5);
    public static final k6a b0 = new k6a(6);
    public static final k6a c0 = new k6a(7);
    public static final b66 e0 = new b66(23);
    public static final /* synthetic */ k6a f0 = new k6a(27);

    public k6a(o8 o8Var) {
        this.U = 24;
    }

    public static Typeface p(String str, n63 n63Var, int i) {
        if (i == 0 && oz3.d(n63Var, n63.a0) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        if (i == 0 && oz3.d(n63Var, n63.d0) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT_BOLD;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), n63Var.U, i == 1);
    }

    public static ed4 q(List list, float f, float f2, int i) {
        return new ed4(list, null, (((long) Float.floatToRawIntBits((i & 2) != 0 ? 0.0f : f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits((i & 4) != 0 ? Float.POSITIVE_INFINITY : f2)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
    }

    public static ed4 r(ch5[] ch5VarArr, float f, float f2, int i) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = Float.POSITIVE_INFINITY;
        }
        return t((ch5[]) Arrays.copyOf(ch5VarArr, ch5VarArr.length), (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
    }

    public static ed4 t(ch5[] ch5VarArr, long j, long j2) {
        ArrayList arrayList = new ArrayList(ch5VarArr.length);
        for (ch5 ch5Var : ch5VarArr) {
            arrayList.add(new ef1(((ef1) ch5Var.V).a));
        }
        ArrayList arrayList2 = new ArrayList(ch5VarArr.length);
        for (ch5 ch5Var2 : ch5VarArr) {
            arrayList2.add(Float.valueOf(((Number) ch5Var2.U).floatValue()));
        }
        return new ed4(arrayList, arrayList2, j, j2);
    }

    public static lz5 u(List list, long j, float f) {
        return new lz5(list, null, j, f);
    }

    public static lz5 v(ch5[] ch5VarArr, long j, float f) {
        ArrayList arrayList = new ArrayList(ch5VarArr.length);
        for (ch5 ch5Var : ch5VarArr) {
            arrayList.add(new ef1(((ef1) ch5Var.V).a));
        }
        ArrayList arrayList2 = new ArrayList(ch5VarArr.length);
        for (ch5 ch5Var2 : ch5VarArr) {
            arrayList2.add(Float.valueOf(((Number) ch5Var2.U).floatValue()));
        }
        return new lz5(arrayList, arrayList2, j, f);
    }

    public static boolean w(Context context) throws CameraAccessException {
        if (Build.VERSION.SDK_INT >= 33) {
            Object systemService = context.getSystemService("camera");
            systemService.getClass();
            CameraManager cameraManager = (CameraManager) systemService;
            String[] cameraIdList = cameraManager.getCameraIdList();
            cameraIdList.getClass();
            for (String str : cameraIdList) {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                cameraCharacteristics.getClass();
                if (oz3.d(cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE), Boolean.TRUE)) {
                    Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_STRENGTH_MAXIMUM_LEVEL);
                    if ((num != null ? num.intValue() : 0) > 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static ed4 x(List list, float f, float f2, int i) {
        return new ed4(list, null, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((i & 2) != 0 ? 0.0f : f)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((i & 4) != 0 ? Float.POSITIVE_INFINITY : f2)) & 4294967295L));
    }

    public static ed4 y(ch5[] ch5VarArr, float f, float f2, int i) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = Float.POSITIVE_INFINITY;
        }
        return t((ch5[]) Arrays.copyOf(ch5VarArr, ch5VarArr.length), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32));
    }

    @Override // defpackage.lq4
    public boolean C(wp4 wp4Var) {
        return false;
    }

    @Override // defpackage.e28
    public /* synthetic */ Object a() {
        return new m28("IntegrityService");
    }

    @Override // defpackage.wh7, defpackage.v93
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // defpackage.ks, defpackage.ms
    public float b() {
        return 0.0f;
    }

    @Override // defpackage.kq6
    public t13 c(r37 r37Var) {
        return new tw0(7, iq6.U);
    }

    @Override // defpackage.fm2
    public em2 f(Context context, String str, dm2 dm2Var) {
        em2 em2Var = new em2();
        int iD = dm2Var.d(context, str, true);
        em2Var.b = iD;
        if (iD != 0) {
            em2Var.c = 1;
            return em2Var;
        }
        int iE = dm2Var.e(context, str);
        em2Var.a = iE;
        if (iE != 0) {
            em2Var.c = -1;
        }
        return em2Var;
    }

    @Override // defpackage.pn3
    public pu getKey() {
        return fp3.c;
    }

    @Override // defpackage.pn3
    public void h(Object obj, cn3 cn3Var) {
        fp3 fp3Var = (fp3) obj;
        fp3Var.getClass();
        cn3Var.getClass();
        cn3Var.X.f(ho3.n, new ep3(fp3Var, cn3Var, null));
    }

    @Override // defpackage.eu3
    public void i(int i, db2 db2Var, ci0 ci0Var) {
        db2Var.getClass();
    }

    @Override // defpackage.zi1
    public /* synthetic */ Object j(d66 d66Var) {
        return new i36(d66Var.e(h36.class));
    }

    @Override // defpackage.ks
    public void k(dc2 dc2Var, int i, int[] iArr, d64 d64Var, int[] iArr2) {
        if (d64Var == d64.U) {
            i18.c(i, iArr, iArr2, false);
        } else {
            i18.c(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.n08
    public c40 l(int i, int i2, uz uzVar, String str) {
        if (str.isEmpty()) {
            ev2.o("Found empty contents");
            return null;
        }
        if (uzVar != uz.e0) {
            e83.y(uzVar, "Can only encode QR_CODE, but got ");
            return null;
        }
        if (i < 0 || i2 < 0) {
            e83.c(i, i2, "Requested dimensions are too small: ");
            return null;
        }
        lb0 lb0Var = (lb0) ur2.b(str, rt2.V, null).f;
        if (lb0Var == null) {
            throw new IllegalStateException();
        }
        int i3 = lb0Var.b;
        int i4 = lb0Var.c;
        int i5 = 4 * 2;
        int i6 = i3 + i5;
        int i7 = i5 + i4;
        int iMax = Math.max(i, i6);
        int iMax2 = Math.max(i2, i7);
        int iMin = Math.min(iMax / i6, iMax2 / i7);
        int i8 = (iMax - (i3 * iMin)) / 2;
        int i9 = (iMax2 - (i4 * iMin)) / 2;
        c40 c40Var = new c40(iMax, iMax2);
        int i10 = 0;
        while (i10 < i4) {
            int i11 = 0;
            int i12 = i8;
            while (i11 < i3) {
                if (lb0Var.a(i11, i10) == 1) {
                    c40Var.c(i12, i9, iMin, iMin);
                }
                i11++;
                i12 += iMin;
            }
            i10++;
            i9 += iMin;
        }
        return c40Var;
    }

    @Override // defpackage.ms
    public void m(dc2 dc2Var, int i, int[] iArr, int[] iArr2) {
        i18.c(i, iArr, iArr2, false);
    }

    @Override // defpackage.jr7
    public Object n(u24 u24Var, float f) {
        boolean z;
        switch (this.U) {
            case 1:
                z = u24Var.I() == 1;
                if (z) {
                    u24Var.g();
                }
                double dE = u24Var.E();
                double dE2 = u24Var.E();
                double dE3 = u24Var.E();
                double dE4 = u24Var.I() == 7 ? u24Var.E() : 1.0d;
                if (z) {
                    u24Var.m();
                }
                if (dE <= 1.0d && dE2 <= 1.0d && dE3 <= 1.0d) {
                    dE *= 255.0d;
                    dE2 *= 255.0d;
                    dE3 *= 255.0d;
                    if (dE4 <= 1.0d) {
                        dE4 *= 255.0d;
                    }
                }
                return Integer.valueOf(Color.argb((int) dE4, (int) dE, (int) dE2, (int) dE3));
            case 2:
            case 4:
            default:
                z = u24Var.I() == 1;
                if (z) {
                    u24Var.g();
                }
                float fE = (float) u24Var.E();
                float fE2 = (float) u24Var.E();
                while (u24Var.y()) {
                    u24Var.U();
                }
                if (z) {
                    u24Var.m();
                }
                return new qb6((fE / 100.0f) * f, (fE2 / 100.0f) * f);
            case 3:
                return Integer.valueOf(Math.round(a34.d(u24Var) * f));
            case 5:
                int I = u24Var.I();
                if (I == 1) {
                    return a34.b(u24Var, f);
                }
                if (I == 3) {
                    return a34.b(u24Var, f);
                }
                if (I != 7) {
                    ev2.o("Cannot convert json to point. Next token is ".concat(j33.y(I)));
                    return null;
                }
                PointF pointF = new PointF(((float) u24Var.E()) * f, ((float) u24Var.E()) * f);
                while (u24Var.y()) {
                    u24Var.U();
                }
                return pointF;
        }
    }

    @Override // defpackage.pn3
    public Object o(z83 z83Var) {
        z83Var.n(new tm9(16));
        return new fp3();
    }

    public boolean s(Context context) {
        context.getClass();
        Boolean bool = d0;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (this) {
            Boolean bool2 = d0;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            boolean zW = w(applicationContext);
            d0 = Boolean.valueOf(zW);
            return zW;
        }
    }

    public String toString() {
        switch (this.U) {
            case 10:
                return "Arrangement#SpaceBetween";
            case 22:
                int iHashCode = hashCode();
                n58.b(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return j33.o("CreationExtras.Key@", string, "<", m26.a(ab6.class).d(), ">");
            case 23:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ k6a(int i) {
        this.U = i;
    }

    @Override // defpackage.eu3
    public void e(db2 db2Var) {
    }

    @Override // defpackage.lq4
    public void g(wp4 wp4Var, boolean z) {
    }

    @Override // defpackage.eu3
    public void d() {
    }
}
