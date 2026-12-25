package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.util.Log;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nf implements h11 {
    public final /* synthetic */ int a;
    public final t17 b;
    public final uh0 c;

    public nf(he7 he7Var, t17 t17Var, uh0 uh0Var, int i) {
        this.a = i;
        he7Var.getClass();
        uh0Var.getClass();
        switch (i) {
            case 1:
                this.b = t17Var;
                this.c = uh0Var;
                break;
            default:
                this.b = t17Var;
                this.c = uh0Var;
                break;
        }
    }

    @Override // defpackage.h11
    public final g11 a(nh0 nh0Var, Map map, m11 m11Var) throws Exception {
        boolean zH;
        int i = this.a;
        lr2 lr2Var = lr2.U;
        t17 t17Var = this.b;
        uh0 uh0Var = this.c;
        switch (i) {
            case 0:
                tm9 tm9Var = tm9.W;
                nh0Var.getClass();
                map.getClass();
                m11Var.getClass();
                ArrayList arrayList = uh0Var.d;
                if (arrayList != null) {
                    re5 re5Var = (re5) df1.d0(((lw3) df1.d0(arrayList)).a.a);
                    InputConfiguration inputConfiguration = new InputConfiguration(re5Var.a.getWidth(), re5Var.a.getHeight(), re5Var.b);
                    ArrayList arrayList2 = new ArrayList(map.size());
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList2.add((Surface) ((Map.Entry) it.next()).getValue());
                    }
                    if (!nh0Var.E(inputConfiguration, arrayList2, m11Var)) {
                        Log.w("CXCP", "Failed to create reprocessable captures session from " + nh0Var + " for " + m11Var + '!');
                        m11Var.a();
                        return tm9Var;
                    }
                } else {
                    ArrayList arrayList3 = new ArrayList(map.size());
                    Iterator it2 = map.entrySet().iterator();
                    while (it2.hasNext()) {
                        arrayList3.add((Surface) ((Map.Entry) it2.next()).getValue());
                    }
                    if (!nh0Var.F(arrayList3, m11Var)) {
                        Log.w("CXCP", "Failed to create captures session from " + nh0Var + " for " + m11Var + '!');
                        m11Var.a();
                        return tm9Var;
                    }
                }
                return new f11(lr2Var, eba.a(map, t17Var));
            default:
                tm9 tm9Var2 = tm9.W;
                nh0Var.getClass();
                map.getClass();
                m11Var.getClass();
                fe5 fe5VarB = eba.b(uh0Var, t17Var, map);
                ArrayList arrayList4 = fe5VarB.a;
                if (arrayList4.isEmpty()) {
                    Log.w("CXCP", "Failed to create OutputConfigurations for " + uh0Var);
                    m11Var.a();
                    return tm9Var2;
                }
                ArrayList arrayList5 = uh0Var.d;
                if (arrayList5 == null) {
                    zH = nh0Var.m(arrayList4, m11Var);
                } else {
                    re5 re5Var2 = (re5) df1.d0(((lw3) df1.d0(arrayList5)).a.a);
                    zH = nh0Var.h(new dw3(re5Var2.a.getWidth(), re5Var2.a.getHeight(), re5Var2.b), arrayList4, m11Var);
                }
                if (zH) {
                    return new f11(lr2Var, fe5VarB.d);
                }
                Log.w("CXCP", "Failed to create capture session from " + nh0Var + " for " + m11Var + '!');
                m11Var.a();
                return tm9Var2;
        }
    }
}
