package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kd3 implements PointerInputEventHandler {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ dt7 b;
    public final /* synthetic */ oy4 c;
    public final /* synthetic */ oy4 d;
    public final /* synthetic */ oy4 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public kd3(oy4 oy4Var, lj ljVar, dt7 dt7Var, oy4 oy4Var2, oy4 oy4Var3, gr1 gr1Var, xy6 xy6Var) {
        this.c = oy4Var;
        this.f = ljVar;
        this.b = dt7Var;
        this.d = oy4Var2;
        this.e = oy4Var3;
        this.g = gr1Var;
        this.h = xy6Var;
    }

    public static final Integer a(tw6 tw6Var, float f) {
        Object obj;
        ox3 ox3VarH = qz8.h(tw6Var);
        ArrayList arrayList = new ArrayList();
        Iterator it = ox3VarH.iterator();
        while (((nx3) it).hasNext()) {
            Object next = ((m91) it).next();
            x16 x16Var = (x16) tw6Var.get(((Number) next).intValue());
            if (x16Var.d - x16Var.b > 0.0f) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Object next2 = it2.next();
            if (it2.hasNext()) {
                float fAbs = Math.abs(Float.intBitsToFloat((int) (((x16) tw6Var.get(((Number) next2).intValue())).c() & 4294967295L)) - f);
                do {
                    Object next3 = it2.next();
                    float fAbs2 = Math.abs(Float.intBitsToFloat((int) (((x16) tw6Var.get(((Number) next3).intValue())).c() & 4294967295L)) - f);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        next2 = next3;
                        fAbs = fAbs2;
                    }
                } while (it2.hasNext());
            }
            obj = next2;
        } else {
            obj = null;
        }
        return (Integer) obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(pq5 pq5Var, rp1 rp1Var) {
        int i = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        switch (i) {
            case 0:
                l67 l67Var = (l67) pq5Var;
                float fB = l67Var.b() * 48.0f;
                oy4 oy4Var = this.c;
                lj ljVar = (lj) obj3;
                gr1 gr1Var = (gr1) obj2;
                xy6 xy6Var = (xy6) obj;
                return hi2.g(l67Var, new sh(oy4Var, 11), new hy0(ljVar, fB, this.b, this.d, this.e, gr1Var, oy4Var, xy6Var), new xd(gr1Var, oy4Var, ljVar, xy6Var, 7), new yn2(14, gr1Var, ljVar), rp1Var);
            default:
                oy4 oy4Var2 = this.e;
                return w0a.b(pq5Var, new he6(this.b, this.c, (tw6) obj3, this.d, (gi5) obj2, (fi5) obj, oy4Var2, null), rp1Var);
        }
    }

    public kd3(dt7 dt7Var, oy4 oy4Var, tw6 tw6Var, oy4 oy4Var2, gi5 gi5Var, fi5 fi5Var, oy4 oy4Var3) {
        this.b = dt7Var;
        this.c = oy4Var;
        this.f = tw6Var;
        this.d = oy4Var2;
        this.g = gi5Var;
        this.h = fi5Var;
        this.e = oy4Var3;
    }
}
