package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vj extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public Object Z;
    public int a0;
    public Object b0;
    public Object c0;
    public Object d0;
    public Object e0;
    public final /* synthetic */ Object f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj(lk lkVar, uz4 uz4Var, q05 q05Var, qz6 qz6Var, lj ljVar, ey eyVar, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 3;
        this.b0 = lkVar;
        this.Z = uz4Var;
        this.c0 = q05Var;
        this.e0 = qz6Var;
        this.d0 = ljVar;
        this.f0 = eyVar;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((vj) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 1:
                return ((vj) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 2:
                return ((vj) v((rp1) obj2, (k35) obj)).x(mm7Var);
            case 3:
                return ((vj) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 4:
                return ((vj) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 5:
                return ((vj) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 6:
                return ((vj) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 7:
                return ((vj) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 8:
                return ((vj) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 9:
                return ((vj) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((vj) v((rp1) obj2, (u13) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.f0;
        switch (i) {
            case 0:
                vj vjVar = new vj((q81) this.c0, (lj) this.d0, (oy4) this.e0, (oy4) obj2, rp1Var, 0);
                vjVar.Z = obj;
                return vjVar;
            case 1:
                vj vjVar2 = new vj((bz4) this.e0, (z83) obj2, rp1Var);
                vjVar2.d0 = obj;
                return vjVar2;
            case 2:
                vj vjVar3 = new vj((j26) this.c0, (g35) this.d0, (j26) this.e0, (j35) obj2, rp1Var, 2);
                vjVar3.Z = obj;
                return vjVar3;
            case 3:
                return new vj((lk) this.b0, (uz4) this.Z, (q05) this.c0, (qz6) this.e0, (lj) this.d0, (ey) obj2, rp1Var);
            case 4:
                return new vj((ug5) this.b0, (oy4) this.e0, (boolean[]) this.Z, (dt7) this.c0, (oy4) obj2, (oy4) this.d0, rp1Var);
            case 5:
                vj vjVar4 = new vj((Set) this.d0, (cn6) this.e0, (bn6) obj2, rp1Var);
                vjVar4.Z = obj;
                return vjVar4;
            case 6:
                return new vj((h17) this.e0, (bp7) obj2, (f17) null, rp1Var);
            case 7:
                return new vj((h17) obj2, rp1Var);
            case 8:
                vj vjVar5 = new vj((pq5) this.b0, (z83) this.c0, (z83) this.d0, (o93) this.e0, (z83) obj2, rp1Var, 8);
                vjVar5.Z = obj;
                return vjVar5;
            case 9:
                vj vjVar6 = new vj((lm6) this.b0, (bq7) this.c0, (List) this.d0, (Map) this.e0, (ci0) obj2, rp1Var, 9);
                vjVar6.Z = obj;
                return vjVar6;
            default:
                vj vjVar7 = new vj((ia8) this.b0, (oa8) this.c0, (ng5) this.d0, (od8) this.e0, (eo8) obj2, rp1Var, 10);
                vjVar7.Z = obj;
                return vjVar7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:389:0x0951  */
    /* JADX WARN: Code duplicated, block: B:392:0x095b  */
    /* JADX WARN: Code duplicated, block: B:394:0x0969  */
    /* JADX WARN: Code duplicated, block: B:395:0x096b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [cz4, int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:388:0x094f -> B:390:0x0953). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r26) {
        /*
            Method dump skipped, instruction units count: 2468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vj.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj(bz4 bz4Var, z83 z83Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 1;
        this.e0 = bz4Var;
        this.f0 = z83Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj(ug5 ug5Var, oy4 oy4Var, boolean[] zArr, dt7 dt7Var, oy4 oy4Var2, oy4 oy4Var3, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 4;
        this.b0 = ug5Var;
        this.e0 = oy4Var;
        this.Z = zArr;
        this.c0 = dt7Var;
        this.f0 = oy4Var2;
        this.d0 = oy4Var3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj(h17 h17Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 7;
        this.f0 = h17Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj(h17 h17Var, bp7 bp7Var, f17 f17Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 6;
        this.e0 = h17Var;
        this.f0 = bp7Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vj(Object obj, Object obj2, Object obj3, Object obj4, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.c0 = obj;
        this.d0 = obj2;
        this.e0 = obj3;
        this.f0 = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vj(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = obj;
        this.c0 = obj2;
        this.d0 = obj3;
        this.e0 = obj4;
        this.f0 = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj(Set set, cn6 cn6Var, bn6 bn6Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 5;
        this.d0 = set;
        this.e0 = cn6Var;
        this.f0 = bn6Var;
    }
}
