package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zx5 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public Object a0;
    public Object b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx5(tw0 tw0Var, rp1 rp1Var, AtomicBoolean atomicBoolean) {
        super(2, rp1Var);
        this.Y = 24;
        this.b0 = tw0Var;
        this.c0 = atomicBoolean;
    }

    private final Object A(Object obj) throws qe8 {
        f26 f26Var;
        ng5 ng5Var = (ng5) this.c0;
        if (this.Z != 0) {
            f26Var = (f26) this.a0;
            fy9.e(obj);
        } else {
            fy9.e(obj);
            u13 u13Var = (u13) this.a0;
            f26 f26Var2 = new f26();
            tw0 tw0Var = (tw0) this.b0;
            hl hlVar = new hl(13, f26Var2, u13Var, ng5Var);
            this.a0 = f26Var2;
            this.Z = 1;
            Object objA = tw0Var.a(hlVar, this);
            hr1 hr1Var = hr1.U;
            if (objA == hr1Var) {
                return hr1Var;
            }
            f26Var = f26Var2;
        }
        if (f26Var.U) {
            return mm7.a;
        }
        pe8 pe8Var = pe8.m;
        StringBuilder sb = new StringBuilder(ng5Var.toString().length() + 43);
        sb.append("Expected one request for ");
        sb.append(ng5Var);
        sb.append(" but received none");
        throw new qe8(pe8Var.e(sb.toString()));
    }

    private final Object z(Object obj) throws Exception {
        sa8 sa8Var = (sa8) this.a0;
        try {
            if (this.Z != 0) {
                fy9.e(obj);
            } else {
                fy9.e(obj);
                eo8 eo8Var = (eo8) this.b0;
                i58 i58Var = (i58) this.c0;
                this.Z = 1;
                Object objA = eo8Var.a(sa8Var, i58Var, this);
                hr1 hr1Var = hr1.U;
                if (objA == hr1Var) {
                    return hr1Var;
                }
            }
            sa8Var.d();
            return mm7.a;
        } catch (Exception e) {
            sa8Var.c("Collection of requests completed exceptionally", e);
            throw e;
        }
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) throws Throwable {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 1:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 2:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 3:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 4:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 5:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 6:
                return ((zx5) v((rp1) obj2, (vf6) obj)).x(mm7Var);
            case 7:
                return ((zx5) v((rp1) obj2, (xe6) obj)).x(mm7Var);
            case 8:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 9:
                ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return hr1.U;
            case 10:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 11:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 12:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 13:
                return ((zx5) v((rp1) obj2, (bv5) obj)).x(mm7Var);
            case 14:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 15:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 16:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 17:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 18:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 19:
                return ((zx5) v((rp1) obj2, (mh7) obj)).x(mm7Var);
            case 20:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 21:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 22:
                return ((zx5) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 23:
                return ((zx5) v((rp1) obj2, (u13) obj)).x(mm7Var);
            case 24:
                return ((zx5) v((rp1) obj2, (u13) obj)).x(mm7Var);
            default:
                return ((zx5) v((rp1) obj2, (cv5) obj)).x(mm7Var);
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.c0;
        switch (i) {
            case 0:
                zx5 zx5Var = new zx5((xo) obj2, rp1Var, 0);
                zx5Var.a0 = obj;
                return zx5Var;
            case 1:
                zx5 zx5Var2 = new zx5((r43) this.b0, (bx6) obj2, rp1Var, 1);
                zx5Var2.a0 = obj;
                return zx5Var2;
            case 2:
                zx5 zx5Var3 = new zx5((w06) this.b0, (ct3) obj2, rp1Var, 2);
                zx5Var3.a0 = obj;
                return zx5Var3;
            case 3:
                zx5 zx5Var4 = new zx5((r16) this.b0, (fi) obj2, rp1Var, 3);
                zx5Var4.a0 = obj;
                return zx5Var4;
            case 4:
                return new zx5((p36) this.b0, (oy4) this.a0, (oy4) obj2, rp1Var, 4);
            case 5:
                zx5 zx5Var5 = new zx5((ei1) this.b0, (n93) obj2, rp1Var, 5);
                zx5Var5.a0 = obj;
                return zx5Var5;
            case 6:
                zx5 zx5Var6 = new zx5((mi2) this.b0, (wf6) obj2, rp1Var, 6);
                zx5Var6.a0 = obj;
                return zx5Var6;
            case 7:
                zx5 zx5Var7 = new zx5((wf6) this.b0, (n93) obj2, rp1Var, 7);
                zx5Var7.a0 = obj;
                return zx5Var7;
            case 8:
                zx5 zx5Var8 = new zx5((qz6) this.b0, (lj) obj2, rp1Var, 8);
                zx5Var8.a0 = obj;
                return zx5Var8;
            case 9:
                zx5 zx5Var9 = new zx5((u10) this.b0, (oy4) obj2, rp1Var, 9);
                zx5Var9.a0 = obj;
                return zx5Var9;
            case 10:
                return new zx5(this.a0, obj2, false, rp1Var, 10);
            case 11:
                zx5 zx5Var10 = new zx5((wn6) obj2, rp1Var, 11);
                zx5Var10.b0 = obj;
                return zx5Var10;
            case 12:
                return new zx5((pq5) this.b0, (nx4) this.a0, (bv6) obj2, rp1Var, 12);
            case 13:
                zx5 zx5Var11 = new zx5((xq1) this.b0, (t13) obj2, rp1Var, 13);
                zx5Var11.a0 = obj;
                return zx5Var11;
            case 14:
                return new zx5((h17) obj2, rp1Var, 14);
            case 15:
                return new zx5((gb7) this.b0, (ss5) this.a0, (lq5) obj2, rp1Var, 15);
            case 16:
                zx5 zx5Var12 = new zx5((t04) this.b0, (n93) obj2, rp1Var, 16);
                zx5Var12.a0 = obj;
                return zx5Var12;
            case 17:
                return new zx5(this.a0, obj2, false, rp1Var, 17);
            case 18:
                return new zx5((p00) obj2, rp1Var, 18);
            case 19:
                zx5 zx5Var13 = new zx5((gj7) obj2, rp1Var, 19);
                zx5Var13.a0 = obj;
                return zx5Var13;
            case 20:
                return new zx5((lj) this.b0, (ji4) this.a0, (x83) obj2, rp1Var, 20);
            case 21:
                return new zx5((t04) this.b0, (Exception) this.a0, (sa8) obj2, rp1Var, 21);
            case 22:
                return new zx5((eo8) this.b0, (sa8) this.a0, (i58) obj2, rp1Var, 22);
            case 23:
                zx5 zx5Var14 = new zx5((tw0) this.b0, (ng5) obj2, rp1Var, 23);
                zx5Var14.a0 = obj;
                return zx5Var14;
            case 24:
                zx5 zx5Var15 = new zx5((tw0) this.b0, rp1Var, (AtomicBoolean) obj2);
                zx5Var15.a0 = obj;
                return zx5Var15;
            default:
                zx5 zx5Var16 = new zx5((ky6) this.b0, (o83) obj2, rp1Var, 25);
                zx5Var16.a0 = obj;
                return zx5Var16;
        }
    }

    /* JADX WARN: Code duplicated, block: B:445:0x0975 A[Catch: all -> 0x0956, CancellationException -> 0x0a02, TRY_ENTER, TryCatch #15 {CancellationException -> 0x0a02, all -> 0x0956, blocks: (B:437:0x0951, B:445:0x0975, B:447:0x0997, B:448:0x09a5, B:450:0x09b2, B:451:0x09b7), top: B:495:0x0951 }] */
    /* JADX WARN: Code duplicated, block: B:447:0x0997 A[Catch: all -> 0x0956, CancellationException -> 0x0a02, TryCatch #15 {CancellationException -> 0x0a02, all -> 0x0956, blocks: (B:437:0x0951, B:445:0x0975, B:447:0x0997, B:448:0x09a5, B:450:0x09b2, B:451:0x09b7), top: B:495:0x0951 }] */
    /* JADX WARN: Code duplicated, block: B:450:0x09b2 A[Catch: all -> 0x0956, CancellationException -> 0x0a02, TryCatch #15 {CancellationException -> 0x0a02, all -> 0x0956, blocks: (B:437:0x0951, B:445:0x0975, B:447:0x0997, B:448:0x09a5, B:450:0x09b2, B:451:0x09b7), top: B:495:0x0951 }] */
    /* JADX WARN: Code duplicated, block: B:451:0x09b7 A[Catch: all -> 0x0956, CancellationException -> 0x0a02, TRY_LEAVE, TryCatch #15 {CancellationException -> 0x0a02, all -> 0x0956, blocks: (B:437:0x0951, B:445:0x0975, B:447:0x0997, B:448:0x09a5, B:450:0x09b2, B:451:0x09b7), top: B:495:0x0951 }] */
    /* JADX WARN: Code duplicated, block: B:453:0x09bd  */
    /* JADX WARN: Code duplicated, block: B:456:0x09c5  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.u00
    public final java.lang.Object x(java.lang.Object r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zx5.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zx5(Object obj, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.c0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zx5(Object obj, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = obj;
        this.c0 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zx5(Object obj, Object obj2, Object obj3, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.b0 = obj;
        this.a0 = obj2;
        this.c0 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zx5(Object obj, Object obj2, boolean z, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = obj;
        this.c0 = obj2;
    }
}
