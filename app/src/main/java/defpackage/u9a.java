package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u9a {
    public static final void a(x83 x83Var, x83 x83Var2, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var.c0(1150035580);
        int i2 = 2;
        int i3 = (ra3Var.h(x83Var) ? 4 : 2) | i | (ra3Var.h(x83Var2) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            boolean z = (i3 & 112) == 32;
            Object objO = ra3Var.O();
            if (z || objO == wk1.a) {
                objO = new xs1(21, x83Var2);
                ra3Var.k0(objO);
            }
            ra3Var2 = ra3Var;
            gb9.a((x83) objO, 0.0f, false, i29.c(1990379601, new xb2(x83Var2, x83Var, i2), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new xb2(x83Var, x83Var2, i, 3);
        }
    }

    public static final nm b(ac7 ac7Var) {
        nm nmVar = ac7Var.a;
        long j = ac7Var.b;
        nmVar.getClass();
        return nmVar.subSequence(ad7.f(j), ad7.e(j));
    }

    public static final nm c(ac7 ac7Var, int i) {
        nm nmVar = ac7Var.a;
        nm nmVar2 = ac7Var.a;
        long j = ac7Var.b;
        int iE = ad7.e(j);
        int iE2 = ad7.e(j);
        int length = iE2 + i;
        if (((i ^ length) & (iE2 ^ length)) < 0) {
            length = nmVar2.V.length();
        }
        return nmVar.subSequence(iE, Math.min(length, nmVar2.V.length()));
    }

    public static final nm d(ac7 ac7Var, int i) {
        nm nmVar = ac7Var.a;
        long j = ac7Var.b;
        int iF = ad7.f(j);
        int i2 = iF - i;
        if (((iF ^ i2) & (i ^ iF)) < 0) {
            i2 = 0;
        }
        return nmVar.subSequence(Math.max(0, i2), ad7.f(j));
    }

    public static final boolean e(oh0 oh0Var, String str) throws nv3 {
        str.getClass();
        oh0Var.getClass();
        if (oz3.d(Build.FINGERPRINT, "robolectric")) {
            if (!cba.f("CXCP", 3)) {
                return true;
            }
            Log.d("CXCP", "isBackwardCompatible method returns true because robolectric build detected.");
            return true;
        }
        try {
            ii0.a(str);
            vi0 vi0VarB = oh0.b(oh0Var, str);
            CameraCharacteristics.Key key = CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES;
            key.getClass();
            int[] iArr = (int[]) ((if0) vi0VarB).c(key);
            if (iArr != null) {
                return bt.e(iArr, 0);
            }
            return false;
        } catch (CameraAccessException e) {
            if (cba.f("CXCP", 6)) {
                Log.e("CXCP", "Error while accessing metadata for cameraID: ".concat(str), e);
            }
            throw new nv3(e);
        }
    }
}
