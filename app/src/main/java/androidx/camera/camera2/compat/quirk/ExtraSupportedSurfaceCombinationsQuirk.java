package androidx.camera.camera2.compat.quirk;

import defpackage.b27;
import defpackage.bt;
import defpackage.hu4;
import defpackage.j33;
import defpackage.v47;
import defpackage.w47;
import defpackage.y47;
import defpackage.yy5;
import defpackage.z47;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ExtraSupportedSurfaceCombinationsQuirk implements yy5 {
    public static final v47 a;
    public static final v47 b;
    public static final Set c;
    public static final Set d;

    static {
        v47 v47Var = new v47();
        b27 b27Var = z47.e;
        w47 w47Var = w47.VGA;
        b27 b27Var2 = z47.e;
        y47 y47Var = y47.V;
        v47Var.a(hu4.f(y47Var, w47Var, b27Var2));
        w47 w47Var2 = w47.PREVIEW;
        y47 y47Var2 = y47.U;
        v47Var.a(hu4.f(y47Var2, w47Var2, b27Var2));
        w47 w47Var3 = w47.MAXIMUM;
        v47Var.a(hu4.f(y47Var, w47Var3, b27Var2));
        a = v47Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(hu4.f(y47Var, w47Var, b27Var2));
        arrayList.add(hu4.f(y47Var, w47Var2, b27Var2));
        arrayList.add(hu4.f(y47Var, w47Var3, b27Var2));
        v47 v47Var2 = new v47();
        j33.u(v47Var2, hu4.f(y47Var2, w47Var2, b27Var2), y47Var2, w47Var, b27Var2);
        v47Var2.a(hu4.f(y47Var, w47Var3, b27Var2));
        b = v47Var2;
        c = bt.K(new String[]{"PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO", "PIXEL 9", "PIXEL 9 PRO", "PIXEL 9 PRO XL", "PIXEL 9 PRO FOLD"});
        d = bt.K(new String[]{"SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26", "SM-S931", "SM-S936", "SM-S937", "SM-S938", "SCG31", "SCG32", "SC-51F", "SC-52F"});
    }
}
