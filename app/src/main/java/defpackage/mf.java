package defpackage;

import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mf implements h11 {
    public final t17 a;

    public mf(t17 t17Var, he7 he7Var) {
        he7Var.getClass();
        this.a = t17Var;
    }

    @Override // defpackage.h11
    public final g11 a(nh0 nh0Var, Map map, m11 m11Var) throws Exception {
        nh0Var.getClass();
        map.getClass();
        m11Var.getClass();
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((Surface) ((Map.Entry) it.next()).getValue());
        }
        if (nh0Var.g0(arrayList, m11Var)) {
            return new f11(lr2.U, eba.a(map, this.a));
        }
        Log.w("CXCP", "Failed to create ConstrainedHighSpeedCaptureSession from " + nh0Var + " for " + m11Var + '!');
        m11Var.a();
        return tm9.W;
    }
}
