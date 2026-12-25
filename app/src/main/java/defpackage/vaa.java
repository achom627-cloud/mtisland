package defpackage;

import android.content.Context;
import android.location.LocationManager;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vaa {
    public static final /* synthetic */ int a = 0;

    public static final void a(ij1 ij1Var, ra3 ra3Var, int i) {
        ra3Var.c0(-553296425);
        int i2 = 2;
        int i3 = 1;
        if (ra3Var.R(i & 1, (i & 3) != 2)) {
            i07 i07Var = ol1.h;
            e39.a(i07Var.a(new fc2(((dc2) ra3Var.j(i07Var)).b(), 1.0f)), i29.c(1764561175, new g60(ij1Var, i3), ra3Var), ra3Var, 56);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new g60(i, i2, ij1Var);
        }
    }

    public static final boolean b(Context context) {
        context.getClass();
        LocationManager locationManager = (LocationManager) context.getSystemService(LocationManager.class);
        int i = pf4.a;
        return locationManager.isLocationEnabled();
    }
}
