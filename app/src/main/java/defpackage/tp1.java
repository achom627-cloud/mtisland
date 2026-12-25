package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.util.Log;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tp1 {
    public static final Map f;
    public static final ei1 g;
    public static final List h;
    public static final List i;
    public static final List j;
    public final gg3 a;
    public final vi0 b;
    public final og3 c;
    public final me4 d;
    public ei1 e;

    static {
        qz8.l(2, 4, 3);
        qz8.l(2, 3);
        qz8.l(2, 6, 4, 5);
        qz8.k(3);
        qz8.k(3);
        qz8.l(4, 5);
        qz8.l(2, 4, 3);
        qz8.l(2, 3);
        CaptureRequest.Key key = CaptureRequest.CONTROL_AF_TRIGGER;
        Collections.singletonMap(key, 1).getClass();
        Map mapSingletonMap = Collections.singletonMap(key, 2);
        mapSingletonMap.getClass();
        f = mapSingletonMap;
        CaptureRequest.Key key2 = CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER;
        Collections.singletonMap(key2, 1).getClass();
        xl4.e(new ch5(key, 1), new ch5(key2, 1));
        g = z19.a(new h66(4, null));
        h = qz8.l(0, 1, 2, 4);
        List listL = qz8.l(0, 3, 1, 2, 6);
        i = listL;
        j = qz8.l(0, 1, 2);
        CaptureRequest.Key key3 = CaptureRequest.CONTROL_AE_LOCK;
        Boolean bool = Boolean.TRUE;
        Collections.singletonMap(key3, bool).getClass();
        xl4.e(new ch5(key, 2), new ch5(key3, bool));
        Collections.singletonMap(key3, Boolean.FALSE).getClass();
        Collections.singletonMap(key2, 2).getClass();
        xl4.e(new ch5(key, 2), new ch5(key2, 2));
        Map mapSingletonMap2 = Collections.singletonMap(CaptureResult.CONTROL_AF_STATE, listL);
        mapSingletonMap2.getClass();
        new wv5(11, mapSingletonMap2);
    }

    public tp1(gg3 gg3Var, vi0 vi0Var, og3 og3Var, me4 me4Var) {
        gg3Var.getClass();
        vi0Var.getClass();
        og3Var.getClass();
        me4Var.getClass();
        this.a = gg3Var;
        this.b = vi0Var;
        this.c = og3Var;
        this.d = me4Var;
    }

    public static ei1 a(tp1 tp1Var, p8 p8Var, q8 q8Var, cy cyVar, o03 o03Var, List list, List list2, List list3, int i2) {
        q8 q8Var2 = (i2 & 2) != 0 ? null : q8Var;
        cy cyVar2 = (i2 & 4) != 0 ? null : cyVar;
        o03 o03Var2 = (i2 & 8) != 0 ? null : o03Var;
        List list4 = (i2 & 16) != 0 ? null : list;
        List list5 = (i2 & 32) != 0 ? null : list2;
        List list6 = (i2 & 64) != 0 ? null : list3;
        if (tp1Var.a.b.m() == null) {
            og3.b(tp1Var.c, p8Var, q8Var2, cyVar2, o03Var2, list4, list5, list6, null, null, null, 896);
            tp1Var.a.e(tp1Var.c.a());
            return g;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (p8Var != null) {
            int i3 = p8Var.a;
            CaptureResult.Key key = CaptureResult.CONTROL_AE_MODE;
            key.getClass();
        }
        if (q8Var2 != null) {
            int i4 = q8Var2.a;
            CaptureResult.Key key2 = CaptureResult.CONTROL_AF_MODE;
            key2.getClass();
        }
        if (cyVar2 != null) {
            int i5 = cyVar2.a;
            CaptureResult.Key key3 = CaptureResult.CONTROL_AWB_MODE;
            key3.getClass();
        }
        if (o03Var2 != null) {
            int i6 = o03Var2.a;
            CaptureResult.Key key4 = CaptureResult.FLASH_MODE;
            key4.getClass();
        }
        i66 i66Var = new i66(new wv5(11, xl4.j(linkedHashMap)), null, null);
        me4 me4Var = tp1Var.d;
        me4Var.getClass();
        me4Var.U.add(i66Var);
        og3.b(tp1Var.c, p8Var, q8Var2, cyVar2, o03Var2, list4, list5, list6, null, null, null, 896);
        tp1Var.a.e(tp1Var.c.a());
        ei1 ei1Var = i66Var.X;
        synchronized (tp1Var) {
            try {
                Log.d("CXCP", "Controller3A#update3A: cancelling previous request " + tp1Var.e);
                ei1 ei1Var2 = tp1Var.e;
                if (ei1Var2 != null) {
                    ei1Var2.m(dv9.b("A newer call for 3A state update initiated.", null));
                }
                tp1Var.e = ei1Var;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ei1Var;
    }
}
