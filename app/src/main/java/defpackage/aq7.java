package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class aq7 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aq7(Object obj, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = obj;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((aq7) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.a0;
        switch (i) {
            case 0:
                return new aq7((List) obj2, rp1Var, 0);
            case 1:
                return new aq7((s16) obj2, rp1Var, 1);
            default:
                return new aq7((qy4) obj2, rp1Var, 2);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        mm7 mm7Var;
        switch (this.Y) {
            case 0:
                hr1 hr1Var = hr1.U;
                int i = this.Z;
                if (i != 0) {
                    if (i == 1) {
                        fy9.e(obj);
                        return obj;
                    }
                    ev2.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                fy9.e(obj);
                List list = (List) this.a0;
                ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(d89.g(((db2) it.next()).c()));
                }
                vd4 vd4Var = new vd4(new ArrayList(arrayList), false, faa.c());
                this.Z = 1;
                Object objA = uaa.a(vd4Var, this);
                return objA == hr1Var ? hr1Var : objA;
            case 1:
                hr1 hr1Var2 = hr1.U;
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    s16 s16Var = (s16) this.a0;
                    this.Z = 1;
                    if (s16Var.M(this) == hr1Var2) {
                        return hr1Var2;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7.a;
            default:
                hr1 hr1Var3 = hr1.U;
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    this.Z = 1;
                    if (u99.b(1000L, this) == hr1Var3) {
                        return hr1Var3;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                qy4 qy4Var = (qy4) this.a0;
                synchronized (qy4Var.W) {
                    if (qy4Var.V || qy4Var.U != 0) {
                        mm7Var = mm7.a;
                    } else {
                        qy4Var.Z = null;
                        qy4Var.V = true;
                        ((p3) ((qy4) this.a0).Y).c();
                        mm7Var = mm7.a;
                    }
                }
                return mm7Var;
        }
    }
}
