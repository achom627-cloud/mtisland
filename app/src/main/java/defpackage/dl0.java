package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class dl0 {
    public static final dl0 a = new dl0();

    public void a(qp7 qp7Var, p01 p01Var) {
        qp7Var.getClass();
        q01 q01Var = (q01) qp7Var.c(qp7.D, null);
        td5 td5Var = td5.W;
        td5Var.getClass();
        fw fwVar = q01.f;
        HashSet hashSet = new HashSet();
        zx4 zx4VarE = zx4.e();
        ArrayList arrayList = new ArrayList();
        ry4 ry4VarA = ry4.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        td5 td5VarD = td5.d(zx4VarE);
        ArrayList arrayList3 = new ArrayList(arrayList);
        u77 u77Var = u77.b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = ry4VarA.a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        int i = -1;
        new q01(arrayList2, td5VarD, -1, arrayList3, new u77(arrayMap));
        if (q01Var != null) {
            i = q01Var.c;
            p01Var.c(q01Var.d);
            td5Var = q01Var.b;
            ((ry4) p01Var.f).a.putAll((Map) q01Var.e.a);
            List listUnmodifiableList = Collections.unmodifiableList(q01Var.a);
            listUnmodifiableList.getClass();
            Iterator it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                ((HashSet) p01Var.b).add((db2) it.next());
            }
        }
        p01Var.d = zx4.g(td5Var);
        new bg0(qp7Var);
        Object objC = qp7Var.c(bg0.Z, Integer.valueOf(i));
        objC.getClass();
        p01Var.c = ((Number) objC).intValue();
        CameraCaptureSession.CaptureCallback captureCallback = (CameraCaptureSession.CaptureCallback) qp7Var.c(bg0.c0, null);
        if (captureCallback != null) {
            p01Var.d(new bl0(captureCallback));
        }
        e11 e11Var = new e11(0);
        qp7Var.k(new d11(0, e11Var, qp7Var));
        p01Var.e(new i36(td5.d(e11Var.V)));
    }
}
