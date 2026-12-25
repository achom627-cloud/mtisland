package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.ArrayMap;
import android.util.Log;
import androidx.camera.camera2.compat.quirk.PreviewUnderExposureQuirk;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hl0 implements tp7 {
    public final cf2 b;

    public hl0(Context context) {
        context.getClass();
        this.b = cf2.g.r(context);
        if ((context instanceof Application) && cba.f("CXCP", 4)) {
            Log.i("CXCP", "The provided context (" + context + ") is application scoped and will be used to infer the default display for computing the default preview size, orientation, and default aspect ratio for UseCase outputs.");
        }
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "Created UseCaseConfigurationMap");
        }
    }

    @Override // defpackage.tp7
    public final zl1 a(sp7 sp7Var, int i) {
        int i2;
        int i3;
        sp7Var.getClass();
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "Creating config for " + sp7Var);
        }
        zx4 zx4VarE = zx4.e();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        HashSet hashSet = new HashSet();
        zx4 zx4VarE2 = zx4.e();
        ArrayList arrayList = new ArrayList();
        ArrayMap arrayMap = ry4.a().a;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int iOrdinal = sp7Var.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            i2 = 1;
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4 && iOrdinal != 5) {
                ev2.m();
                return null;
            }
            i2 = 1;
        } else {
            i2 = xc2.a().b(PreviewUnderExposureQuirk.class) != null ? 1 : 3;
        }
        fw fwVar = qp7.C;
        ArrayList arrayList5 = new ArrayList(linkedHashSet);
        ArrayList arrayList6 = new ArrayList(arrayList2);
        ArrayList arrayList7 = new ArrayList(arrayList3);
        ArrayList arrayList8 = new ArrayList(arrayList4);
        ArrayList arrayList9 = new ArrayList(hashSet);
        td5 td5VarD = td5.d(zx4VarE2);
        ArrayList arrayList10 = new ArrayList(arrayList);
        u77 u77Var = u77.b;
        ArrayMap arrayMap2 = new ArrayMap();
        for (String str : arrayMap.keySet()) {
            arrayMap2.put(str, arrayMap.get(str));
        }
        zx4VarE.r(fwVar, new jm6(arrayList5, arrayList6, arrayList7, arrayList8, new q01(arrayList9, td5VarD, i2, arrayList10, new u77(arrayMap2)), null, null, 0, null));
        HashSet hashSet2 = new HashSet();
        zx4 zx4VarE3 = zx4.e();
        ArrayList arrayList11 = new ArrayList();
        ArrayMap arrayMap3 = ry4.a().a;
        int iOrdinal2 = sp7Var.ordinal();
        if (iOrdinal2 == 0) {
            i3 = i == 2 ? 5 : 2;
        } else if (iOrdinal2 == 1 || iOrdinal2 == 2) {
            i3 = 1;
        } else if (iOrdinal2 != 3) {
            if (iOrdinal2 != 4 && iOrdinal2 != 5) {
                ev2.m();
                return null;
            }
            i3 = 1;
        } else {
            i3 = xc2.a().b(PreviewUnderExposureQuirk.class) != null ? 1 : 3;
        }
        fw fwVar2 = qp7.D;
        ArrayList arrayList12 = new ArrayList(hashSet2);
        td5 td5VarD2 = td5.d(zx4VarE3);
        ArrayList arrayList13 = new ArrayList(arrayList11);
        u77 u77Var2 = u77.b;
        ArrayMap arrayMap4 = new ArrayMap();
        for (String str2 : arrayMap3.keySet()) {
            arrayMap4.put(str2, arrayMap3.get(str2));
        }
        zx4VarE.r(fwVar2, new q01(arrayList12, td5VarD2, i3, arrayList13, new u77(arrayMap4)));
        zx4VarE.r(qp7.F, sp7Var == sp7.U ? fl0.b : dl0.a);
        zx4VarE.r(qp7.E, el0.a);
        sp7 sp7Var2 = sp7.V;
        cf2 cf2Var = this.b;
        if (sp7Var == sp7Var2) {
            zx4VarE.r(os3.t, cf2Var.c());
        }
        fw fwVar3 = os3.o;
        m7a m7aVar = cf2.g;
        zx4VarE.r(fwVar3, Integer.valueOf(cf2Var.b(true).getRotation()));
        return td5.d(zx4VarE);
    }
}
