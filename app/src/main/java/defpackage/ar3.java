package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ar3 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public final /* synthetic */ oy4 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ar3(oy4 oy4Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = oy4Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                ((ar3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 1:
                return ((ar3) v(rp1Var, gr1Var)).x(mm7Var);
            case 2:
                ((ar3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 3:
                ((ar3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 4:
                ((ar3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 5:
                ((ar3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            case 6:
                ((ar3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
            default:
                ((ar3) v(rp1Var, gr1Var)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        oy4 oy4Var = this.Z;
        switch (i) {
            case 0:
                return new ar3(oy4Var, rp1Var, 0);
            case 1:
                return new ar3(oy4Var, rp1Var, 1);
            case 2:
                return new ar3(oy4Var, rp1Var, 2);
            case 3:
                return new ar3(oy4Var, rp1Var, 3);
            case 4:
                return new ar3(oy4Var, rp1Var, 4);
            case 5:
                return new ar3(oy4Var, rp1Var, 5);
            case 6:
                return new ar3(oy4Var, rp1Var, 6);
            default:
                return new ar3(oy4Var, rp1Var, 7);
        }
    }

    @Override // defpackage.u00
    public final Object x(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.Z;
        switch (i) {
            case 0:
                fy9.e(obj);
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 1:
                fy9.e(obj);
                Collection<r45> collection = (List) oy4Var.getValue();
                if (collection == null) {
                    collection = kr2.U;
                }
                boolean z = false;
                if (!collection.isEmpty()) {
                    for (r45 r45Var : collection) {
                        String str = r45Var.d;
                        if (r45Var.a() && str != null) {
                            rv7 rv7Var = rv7.a;
                            if (!rv7.d(str).exists()) {
                                z = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 2:
                fy9.e(obj);
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 3:
                fy9.e(obj);
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 4:
                fy9.e(obj);
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 5:
                fy9.e(obj);
                oy4Var.setValue(null);
                return mm7Var;
            case 6:
                fy9.e(obj);
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            default:
                fy9.e(obj);
                oy4Var.setValue(new Float(1.0f));
                return mm7Var;
        }
    }
}
