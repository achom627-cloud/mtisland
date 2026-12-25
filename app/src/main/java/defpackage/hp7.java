package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hp7 extends e67 implements z83 {
    public int Y;
    public final /* synthetic */ LinkedHashSet Z;
    public final /* synthetic */ boolean a0;
    public final /* synthetic */ ip7 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp7(LinkedHashSet linkedHashSet, boolean z, ip7 ip7Var, rp1 rp1Var) {
        super(1, rp1Var);
        this.Z = linkedHashSet;
        this.a0 = z;
        this.b0 = ip7Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        return ((hp7) u((rp1) obj)).x(mm7.a);
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        return new hp7(this.Z, this.a0, this.b0, rp1Var);
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        ip7 ip7Var = this.b0;
        LinkedHashMap linkedHashMap = ip7Var.k;
        int i = this.Y;
        int i2 = 1;
        if (i != 0) {
            if (i == 1) {
                fy9.e(obj);
                return obj;
            }
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "UseCaseCameraRequestControlImpl: Building SessionConfig...");
        }
        lm6 lm6Var = new lm6(this.Z, this.a0);
        jm6 jm6Var = ((im6) lm6Var.e.getValue()).c() ? (jm6) lm6Var.f.getValue() : null;
        if (jm6Var == null) {
            if (cba.f("CXCP", 3)) {
                Log.d("CXCP", "Using default SessionConfig");
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            HashSet hashSet = new HashSet();
            zx4 zx4VarE = zx4.e();
            ArrayList arrayList = new ArrayList();
            ArrayMap arrayMap = ry4.a().a;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList(linkedHashSet);
            ArrayList arrayList6 = new ArrayList(arrayList2);
            ArrayList arrayList7 = new ArrayList(arrayList3);
            ArrayList arrayList8 = new ArrayList(arrayList4);
            ArrayList arrayList9 = new ArrayList(hashSet);
            td5 td5VarD = td5.d(zx4VarE);
            ArrayList arrayList10 = new ArrayList(arrayList);
            u77 u77Var = u77.b;
            ArrayMap arrayMap2 = new ArrayMap();
            for (String str : arrayMap.keySet()) {
                arrayMap2.put(str, arrayMap.get(str));
            }
            i2 = 1;
            jm6Var = new jm6(arrayList5, arrayList6, arrayList7, arrayList8, new q01(arrayList9, td5VarD, 1, arrayList10, new u77(arrayMap2)), null, null, 0, null);
        }
        q01 q01Var = jm6Var.g;
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "UseCaseCameraRequestControlImpl: SessionConfig built. Updating state...");
        }
        ei1 ei1Var = ip7.l;
        ic icVar = ip7Var.e.d;
        ag0 ag0Var = new ag0(0);
        if (!q01Var.a().equals(gx.h)) {
            CaptureRequest.Key key = CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE;
            key.getClass();
            ag0Var.V.r(n9a.c(key), q01Var.a());
        }
        ag0Var.b(q01Var.b);
        u77 u77Var2 = q01Var.e;
        u77Var2.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayMap arrayMap3 = u77Var2.a;
        Set<String> setKeySet = arrayMap3.keySet();
        setKeySet.getClass();
        for (String str2 : setKeySet) {
            Object obj2 = arrayMap3.get(str2);
            obj2.getClass();
            linkedHashMap2.put(str2, obj2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap2);
        icVar.getClass();
        List list = q01Var.d;
        list.getClass();
        pg0 pg0Var = new pg0();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            pg0Var.a((qg0) it.next(), icVar);
        }
        k46[] k46VarArr = {pg0Var};
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(xl4.d(1));
        linkedHashSet2.add(k46VarArr[0]);
        linkedHashMap.put(ap7.U, new dp7(ag0Var, linkedHashMap3, linkedHashSet2, new c56(q01Var.c)));
        vp7 vp7Var = ip7Var.c;
        List listUnmodifiableList = Collections.unmodifiableList(q01Var.a);
        listUnmodifiableList.getClass();
        LinkedHashSet linkedHashSetB = vp7Var.b(listUnmodifiableList);
        if (cba.f("CXCP", 3)) {
            Log.d("CXCP", "UseCaseCameraRequestControlImpl: State update processing.");
        }
        dp7 dp7VarK = ip7.k(linkedHashMap);
        this.Y = i2;
        Object objM = ip7Var.m(dp7VarK, linkedHashSetB, this);
        hr1 hr1Var = hr1.U;
        return objM == hr1Var ? hr1Var : objM;
    }
}
