package defpackage;

import android.content.ComponentName;
import android.content.Context;
import com.pryshedko.mtisland.service.NotificationService;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cz1 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public Object a0;
    public final /* synthetic */ Object b0;
    public Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz1(v22 v22Var, String str, int i, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 2;
        this.c0 = v22Var;
        this.b0 = str;
        this.Z = i;
    }

    private final Object z(Object obj) {
        cz1 cz1Var;
        oy4 oy4Var = (oy4) this.b0;
        int i = this.Z;
        if (i == 0) {
            fy9.e(obj);
            if (((Number) ((lj) this.c0).e()).floatValue() < 1.0f) {
                lj ljVar = (lj) this.c0;
                Float f = new Float(1.0f);
                xy6 xy6VarE = u2a.e(0.75f, 200.0f, null, 4);
                this.Z = 1;
                cz1Var = this;
                Object objC = lj.c(ljVar, f, xy6VarE, null, null, cz1Var, 12);
                hr1 hr1Var = hr1.U;
                if (objC == hr1Var) {
                    return hr1Var;
                }
            }
            return mm7.a;
        }
        if (i != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(obj);
        cz1Var = this;
        Integer num = (Integer) oy4Var.getValue();
        int i2 = ((bt2) cz1Var.a0).a;
        if (num != null && num.intValue() == i2) {
            oy4Var.setValue(null);
        }
        return mm7.a;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) throws Throwable {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((cz1) v((rp1) obj2, (u13) obj)).x(mm7Var);
            case 1:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 2:
                ((cz1) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 3:
                return ((cz1) v((rp1) obj2, (xe6) obj)).x(mm7Var);
            case 4:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 5:
                return ((cz1) v((rp1) obj2, (o08) obj)).x(mm7Var);
            case 6:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 7:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 8:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 9:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 10:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 11:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 12:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 13:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 14:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 15:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 16:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 17:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 18:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 19:
                return ((cz1) v((rp1) obj2, (Float) obj)).x(mm7Var);
            case 20:
                return ((cz1) v((rp1) obj2, (cv5) obj)).x(mm7Var);
            case 21:
                return ((cz1) v((rp1) obj2, (o08) obj)).x(mm7Var);
            case 22:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 23:
                return ((cz1) v((rp1) obj2, (bv5) obj)).x(mm7Var);
            case 24:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 25:
                return ((cz1) v((rp1) obj2, (us6) obj)).x(mm7Var);
            case 26:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return ((cz1) v((rp1) obj2, (List) obj)).x(mm7Var);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            default:
                return ((cz1) v((rp1) obj2, (gr1) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.b0;
        switch (i) {
            case 0:
                cz1 cz1Var = new cz1((nz1) obj2, rp1Var, 0);
                cz1Var.a0 = obj;
                return cz1Var;
            case 1:
                cz1 cz1Var2 = new cz1((nz1) obj2, (n93) this.c0, rp1Var);
                cz1Var2.a0 = obj;
                return cz1Var2;
            case 2:
                cz1 cz1Var3 = new cz1((v22) this.c0, (String) obj2, this.Z, rp1Var);
                cz1Var3.a0 = obj;
                return cz1Var3;
            case 3:
                cz1 cz1Var4 = new cz1((ha2) this.c0, (n93) obj2, rp1Var, 3);
                cz1Var4.a0 = obj;
                return cz1Var4;
            case 4:
                return new cz1((ha2) this.c0, (vy4) this.a0, (n93) obj2, rp1Var, 4);
            case 5:
                cz1 cz1Var5 = new cz1(this.c0, (k92) obj2, rp1Var, 5);
                cz1Var5.a0 = obj;
                return cz1Var5;
            case 6:
                return new cz1((lb2) this.c0, rp1Var, (Map) this.a0, (yl1) obj2, 6);
            case 7:
                return new cz1((lb2) this.c0, rp1Var, (bg0) this.a0, (Map) obj2, 7);
            case 8:
                return new cz1((yp2) this.c0, (lj) this.a0, (lj) obj2, rp1Var, 8);
            case 9:
                return new cz1((fi5) this.c0, (gi5) this.a0, (oy4) obj2, rp1Var, 9);
            case 10:
                cz1 cz1Var6 = new cz1((nx4) this.c0, (o13) obj2, rp1Var, 10);
                cz1Var6.a0 = obj;
                return cz1Var6;
            case 11:
                cz1 cz1Var7 = new cz1((b23) this.c0, (u13) obj2, rp1Var, 11);
                cz1Var7.a0 = obj;
                return cz1Var7;
            case 12:
                return new cz1((nx4) this.c0, (e43) this.a0, (mf2) obj2, rp1Var, 12);
            case 13:
                return new cz1((o90) obj2, rp1Var, 13);
            case 14:
                return new cz1((lj) this.c0, (float[]) this.a0, (Integer) obj2, rp1Var, 14);
            case 15:
                return new cz1((ec5) this.c0, (lj) this.a0, (oy4) obj2, rp1Var, 15);
            case 16:
                return new cz1((Long) this.c0, (no3) this.a0, (t04) obj2, rp1Var, 16);
            case 17:
                return new cz1((c84) this.c0, (d03) this.a0, (tg3) obj2, rp1Var, 17);
            case 18:
                return new cz1((xj4) this.c0, (String) this.a0, (uj6) obj2, rp1Var, 18);
            case 19:
                cz1 cz1Var8 = new cz1((cm4) obj2, rp1Var, 19);
                cz1Var8.a0 = obj;
                return cz1Var8;
            case 20:
                cz1 cz1Var9 = new cz1((Context) this.c0, (ComponentName) obj2, rp1Var, 20);
                cz1Var9.a0 = obj;
                return cz1Var9;
            case 21:
                cz1 cz1Var10 = new cz1((hc0) this.c0, (or1) obj2, rp1Var, 21);
                cz1Var10.a0 = obj;
                return cz1Var10;
            case 22:
                return new cz1((jg6) this.c0, (oy4) this.a0, (fi5) obj2, rp1Var, 22);
            case 23:
                cz1 cz1Var11 = new cz1((oy4) obj2, rp1Var, 23);
                cz1Var11.a0 = obj;
                return cz1Var11;
            case 24:
                return new cz1((q65) this.c0, (xc3) this.a0, (a55) obj2, rp1Var, 24);
            case 25:
                cz1 cz1Var12 = new cz1((i26) this.c0, (NotificationService) obj2, rp1Var, 25);
                cz1Var12.a0 = obj;
                return cz1Var12;
            case 26:
                cz1 cz1Var13 = new cz1((xq1) this.c0, (z56) obj2, rp1Var, 26);
                cz1Var13.a0 = obj;
                return cz1Var13;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                cz1 cz1Var14 = new cz1((jl5) this.c0, (f26) obj2, rp1Var, 27);
                cz1Var14.a0 = obj;
                return cz1Var14;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return new cz1((lj) this.c0, (bt2) this.a0, (oy4) obj2, rp1Var, 28);
            default:
                return new cz1((j26) this.a0, (cr5) obj2, rp1Var);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x05ee */
    /* JADX WARN: Code duplicated, block: B:262:0x0610  */
    /* JADX WARN: Code duplicated, block: B:265:0x061a A[Catch: all -> 0x05ee, TryCatch #10 {, blocks: (B:253:0x05e8, B:263:0x0612, B:265:0x061a, B:266:0x0627, B:273:0x0637, B:260:0x0604, B:275:0x063a, B:277:0x063f, B:278:0x0640, B:259:0x05ff, B:267:0x0628, B:269:0x062e), top: B:491:0x05dc, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x062e A[Catch: all -> 0x063e, TRY_LEAVE, TryCatch #9 {all -> 0x063e, blocks: (B:267:0x0628, B:269:0x062e), top: B:489:0x0628, outer: #10 }] */
    /* JADX WARN: Code duplicated, block: B:275:0x063a A[Catch: all -> 0x05ee, TryCatch #10 {, blocks: (B:253:0x05e8, B:263:0x0612, B:265:0x061a, B:266:0x0627, B:273:0x0637, B:260:0x0604, B:275:0x063a, B:277:0x063f, B:278:0x0640, B:259:0x05ff, B:267:0x0628, B:269:0x062e), top: B:491:0x05dc, inners: #9 }] */
    /* JADX WARN: Code duplicated, block: B:489:0x0628 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:269:0x062e, B:272:0x0636], limit reached: 541 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v107 */
    /* JADX WARN: Type inference failed for: r2v108 */
    /* JADX WARN: Type inference failed for: r2v49, types: [q81] */
    /* JADX WARN: Type inference failed for: r2v51, types: [o90] */
    /* JADX WARN: Type inference failed for: r2v52, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v53, types: [q81] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:261:0x060e -> B:263:0x0612). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cz1.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz1(nz1 nz1Var, n93 n93Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 1;
        this.b0 = nz1Var;
        this.c0 = n93Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cz1(lb2 lb2Var, rp1 rp1Var, Object obj, Object obj2, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.c0 = lb2Var;
        this.a0 = obj;
        this.b0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz1(j26 j26Var, cr5 cr5Var, rp1 rp1Var) {
        super(2, rp1Var);
        this.Y = 29;
        this.a0 = j26Var;
        this.b0 = cr5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cz1(Object obj, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cz1(Object obj, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.c0 = obj;
        this.b0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cz1(Object obj, Object obj2, Object obj3, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.c0 = obj;
        this.a0 = obj2;
        this.b0 = obj3;
    }
}
