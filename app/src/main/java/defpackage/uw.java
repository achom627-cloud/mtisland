package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uw {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;

    public uw(no7 no7Var, yn3 yn3Var, lj3 lj3Var, be5 be5Var, t04 t04Var, wl1 wl1Var) {
        Object objKeySet;
        this.a = 2;
        yn3Var.getClass();
        t04Var.getClass();
        wl1Var.getClass();
        this.c = no7Var;
        this.d = yn3Var;
        this.e = lj3Var;
        this.b = be5Var;
        this.f = t04Var;
        this.g = wl1Var;
        Map map = (Map) wl1Var.d(nn3.a);
        this.h = (map == null || (objKeySet = map.keySet()) == null) ? qr2.U : objKeySet;
    }

    public gx a() {
        String strConcat = ((Size) this.c) == null ? " resolution" : "";
        if (((Size) this.d) == null) {
            strConcat = strConcat.concat(" originalConfiguredResolution");
        }
        if (((ul2) this.e) == null) {
            strConcat = strConcat.concat(" dynamicRange");
        }
        if (((Integer) this.b) == null) {
            strConcat = strConcat.concat(" sessionType");
        }
        if (((Range) this.f) == null) {
            strConcat = strConcat.concat(" expectedFrameRateRange");
        }
        if (((Boolean) this.h) == null) {
            strConcat = strConcat.concat(" zslDisabled");
        }
        if (strConcat.isEmpty()) {
            return new gx((Size) this.c, (Size) this.d, (ul2) this.e, ((Integer) this.b).intValue(), (Range) this.f, (zl1) this.g, ((Boolean) this.h).booleanValue());
        }
        ev2.r("Missing required properties:".concat(strConcat));
        return null;
    }

    public Object b() {
        Map map = (Map) ((wl1) this.g).d(nn3.a);
        if (map != null) {
            return map.get(jp3.a);
        }
        return null;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return "HttpRequestData(url=" + ((no7) this.c) + ", method=" + ((yn3) this.d) + ')';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ uw(int i) {
        this.a = i;
    }
}
