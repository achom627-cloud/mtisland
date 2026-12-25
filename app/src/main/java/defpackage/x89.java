package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x89 {
    public static kt3 a;

    public static final void a(lu4 lu4Var, a01 a01Var, Integer num, ef1 ef1Var, ra3 ra3Var, int i, int i2) {
        int i3;
        ef1 ef1Var2;
        int i4;
        Integer num2;
        ef1 ef1Var3;
        ra3 ra3Var2 = ra3Var;
        lu4Var.getClass();
        a01Var.getClass();
        ra3Var2.c0(199977447);
        int i5 = i | (ra3Var2.f(lu4Var) ? 4 : 2) | (ra3Var2.f(a01Var) ? 32 : 16);
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 = i5 | 384;
        } else {
            i3 = i5 | (ra3Var2.f(num) ? 256 : 128);
        }
        int i7 = i2 & 8;
        if (i7 != 0) {
            i4 = i3 | 3072;
            ef1Var2 = ef1Var;
        } else {
            ef1Var2 = ef1Var;
            i4 = i3 | (ra3Var2.f(ef1Var2) ? 2048 : 1024);
        }
        if (ra3Var2.R(i4 & 1, (i4 & 1171) != 1170)) {
            num2 = i6 != 0 ? null : num;
            int i8 = i4;
            ef1 ef1Var4 = i7 != 0 ? null : ef1Var2;
            long jC = a01Var.c(ef1Var4);
            int iIntValue = num2 != null ? num2.intValue() : a01Var.f;
            lu4 lu4VarB = c2a.b(lu4Var, a01Var, ef1Var4, ra3Var2, ((i8 >> 3) & 896) | (i8 & 126), 0);
            ef1 ef1Var5 = ef1Var4;
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarB);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, sn4VarD);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            uq3.b(r89.b(iIntValue, ra3Var2, 0), null, nt6.c, jC, ra3Var, 440, 0);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            ef1Var3 = ef1Var5;
        } else {
            ra3Var2.U();
            num2 = num;
            ef1Var3 = ef1Var2;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new k9(lu4Var, a01Var, num2, ef1Var3, i, i2);
        }
    }

    public static void b(StringBuilder sb, String str, Map map) {
        String strValueOf;
        if (map.isEmpty()) {
            sb.append(str.concat(": (None)\n"));
            return;
        }
        sb.append(str.concat("\n"));
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key instanceof CameraCharacteristics.Key) {
                strValueOf = ((CameraCharacteristics.Key) key).getName();
                strValueOf.getClass();
            } else if (key instanceof CaptureRequest.Key) {
                strValueOf = ((CaptureRequest.Key) key).getName();
                strValueOf.getClass();
            } else if (key instanceof CaptureResult.Key) {
                strValueOf = ((CaptureResult.Key) key).getName();
                strValueOf.getClass();
            } else {
                strValueOf = String.valueOf(key);
            }
            Object value = entry.getValue();
            arrayList.add(new ch5(strValueOf, value instanceof Object[] ? bt.D((Object[]) value, "[", "]", new ta1(24), 25) : String.valueOf(value)));
        }
        for (ch5 ch5Var : df1.g0(arrayList, new e53(19))) {
            sb.append("  " + r27.L((String) ch5Var.U, 50) + ' ' + ((String) ch5Var.V) + '\n');
        }
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Palette", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(12.0f, 2.0f);
        bj5VarI.d(6.49f, 2.0f, 2.0f, 6.49f, 2.0f, 12.0f);
        bj5VarI.m(4.49f, 10.0f, 10.0f, 10.0f);
        bj5VarI.e(1.38f, 0.0f, 2.5f, -1.12f, 2.5f, -2.5f);
        bj5VarI.e(0.0f, -0.61f, -0.23f, -1.2f, -0.64f, -1.67f);
        bj5VarI.e(-0.08f, -0.1f, -0.13f, -0.21f, -0.13f, -0.33f);
        bj5VarI.e(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        bj5VarI.f(16.0f);
        bj5VarI.e(3.31f, 0.0f, 6.0f, -2.69f, 6.0f, -6.0f);
        bj5VarI.d(22.0f, 6.04f, 17.51f, 2.0f, 12.0f, 2.0f);
        bj5VarI.c();
        bj5VarI.j(17.5f, 13.0f);
        bj5VarI.e(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        bj5VarI.e(0.0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
        bj5VarI.m(1.5f, 0.67f, 1.5f, 1.5f);
        bj5VarI.d(19.0f, 12.33f, 18.33f, 13.0f, 17.5f, 13.0f);
        bj5VarI.c();
        bj5VarI.j(14.5f, 9.0f);
        bj5VarI.d(13.67f, 9.0f, 13.0f, 8.33f, 13.0f, 7.5f);
        bj5VarI.d(13.0f, 6.67f, 13.67f, 6.0f, 14.5f, 6.0f);
        bj5VarI.l(16.0f, 6.67f, 16.0f, 7.5f);
        bj5VarI.d(16.0f, 8.33f, 15.33f, 9.0f, 14.5f, 9.0f);
        bj5VarI.c();
        bj5VarI.j(5.0f, 11.5f);
        bj5VarI.d(5.0f, 10.67f, 5.67f, 10.0f, 6.5f, 10.0f);
        bj5VarI.l(8.0f, 10.67f, 8.0f, 11.5f);
        bj5VarI.d(8.0f, 12.33f, 7.33f, 13.0f, 6.5f, 13.0f);
        bj5VarI.l(5.0f, 12.33f, 5.0f, 11.5f);
        bj5VarI.c();
        bj5VarI.j(11.0f, 7.5f);
        bj5VarI.d(11.0f, 8.33f, 10.33f, 9.0f, 9.5f, 9.0f);
        bj5VarI.l(8.0f, 8.33f, 8.0f, 7.5f);
        bj5VarI.d(8.0f, 6.67f, 8.67f, 6.0f, 9.5f, 6.0f);
        bj5VarI.l(11.0f, 6.67f, 11.0f, 7.5f);
        bj5VarI.c();
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public abstract void d(e09 e09Var, Thread thread);

    public abstract void e(e09 e09Var, e09 e09Var2);

    public abstract boolean f(h09 h09Var, e09 e09Var, e09 e09Var2);

    public abstract boolean g(h09 h09Var, xz8 xz8Var, xz8 xz8Var2);

    public abstract e09 h(o29 o29Var);

    public abstract xz8 i(o29 o29Var);

    public abstract boolean j(h09 h09Var, Object obj, Object obj2);
}
