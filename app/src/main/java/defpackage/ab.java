package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ab extends e67 implements z83 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ab(Object obj, Object obj2, Object obj3, rp1 rp1Var, int i) {
        super(1, rp1Var);
        this.Y = i;
        this.c0 = obj;
        this.a0 = obj2;
        this.b0 = obj3;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        rp1 rp1Var = (rp1) obj;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
        }
        return ((ab) u(rp1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 u(rp1 rp1Var) {
        int i = this.Y;
        Object obj = this.a0;
        Object obj2 = this.b0;
        Object obj3 = this.c0;
        switch (i) {
            case 0:
                return new ab((fb) obj3, this.a0, (p93) obj2, rp1Var, 0);
            case 1:
                return new ab((gb) obj3, this.a0, (p93) obj2, rp1Var, 1);
            case 2:
                return new ab((vi5) obj3, (lh7) obj, (n93) obj2, rp1Var, 2);
            case 3:
                return new ab((xg7) obj3, (vy4) obj, (of0) obj2, rp1Var, 3);
            case 4:
                return new ab((ip7) obj3, (Map) obj, (yl1) obj2, rp1Var, 4);
            default:
                return new ab((ip7) obj3, (bg0) obj, (Map) obj2, rp1Var, 5);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c7, code lost:
    
        if (defpackage.i70.g(1500, r12, r11) == r7) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ab.x(java.lang.Object):java.lang.Object");
    }
}
