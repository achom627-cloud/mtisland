package defpackage;

import android.view.View;
import android.view.contentcapture.ContentCaptureSession;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pc extends y93 implements x83 {
    public final /* synthetic */ int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pc(int i, Object obj, Class cls, String str, String str2, int i2, int i3, int i4) {
        super(i, obj, cls, str, str2, i2, i3);
        this.b0 = i4;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x015a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x009f A[LOOP:0: B:23:0x0067->B:33:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0157 A[LOOP:4: B:71:0x0129->B:81:0x0157, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x015a A[SYNTHETIC] */
    @Override // defpackage.x83
    public final Object c() throws Exception {
        gb gbVar;
        int i = this.b0;
        mm7 mm7Var = mm7.a;
        Object obj = this.V;
        switch (i) {
            case 0:
                View view = (View) obj;
                view.setImportantForContentCapture(1);
                ContentCaptureSession contentCaptureSession = view.getContentCaptureSession();
                if (contentCaptureSession == null) {
                    return null;
                }
                return new fw3(contentCaptureSession, view, false, 28);
            case 1:
                return ((q97) obj).B0();
            case 2:
                i43 i43Var = (i43) obj;
                iy4 iy4Var = i43Var.c;
                iy4 iy4Var2 = i43Var.d;
                n43 n43Var = i43Var.a;
                b53 b53VarF = n43Var.f();
                x43 x43Var = x43.W;
                if (b53VarF == null) {
                    Object[] objArr = iy4Var2.b;
                    long[] jArr = iy4Var2.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j = jArr[i2];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i3 = 8 - ((~(i2 - length)) >>> 31);
                                for (int i4 = 0; i4 < i3; i4++) {
                                    if ((j & 255) < 128) {
                                        ((x33) objArr[(i2 << 3) + i4]).c0(x43Var);
                                    }
                                    j >>= 8;
                                }
                                if (i3 == 8) {
                                    if (i2 != length) {
                                        i2++;
                                    }
                                }
                            } else if (i2 != length) {
                                i2++;
                            }
                        }
                    }
                } else if (b53VarF.h0) {
                    if (iy4Var.c(b53VarF)) {
                        b53VarF.d1();
                    }
                    x43 x43VarC1 = b53VarF.c1();
                    if (!b53VarF.U.h0) {
                        vv3.b("visitAncestors called on an unattached node");
                    }
                    ku4 ku4Var = b53VarF.U;
                    u64 u64VarH = x99.h(b53VarF);
                    int i5 = 0;
                    while (u64VarH != null) {
                        if ((((ku4) u64VarH.z0.g).X & 5120) != 0) {
                            while (ku4Var != null) {
                                int i6 = ku4Var.W;
                                if ((i6 & 5120) != 0) {
                                    if ((i6 & 1024) != 0) {
                                        i5++;
                                    }
                                    if ((ku4Var instanceof x33) && iy4Var2.c(ku4Var)) {
                                        if (i5 <= 1) {
                                            ((x33) ku4Var).c0(x43VarC1);
                                        } else {
                                            ((x33) ku4Var).c0(x43.V);
                                        }
                                        iy4Var2.l(ku4Var);
                                    }
                                }
                                ku4Var = ku4Var.Y;
                            }
                        }
                        u64VarH = u64VarH.u();
                        ku4Var = (u64VarH == null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
                    }
                    Object[] objArr2 = iy4Var2.b;
                    long[] jArr2 = iy4Var2.a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i7 = 0;
                        while (true) {
                            long j2 = jArr2[i7];
                            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i8 = 8 - ((~(i7 - length2)) >>> 31);
                                for (int i9 = 0; i9 < i8; i9++) {
                                    if ((j2 & 255) < 128) {
                                        ((x33) objArr2[(i7 << 3) + i9]).c0(x43Var);
                                    }
                                    j2 >>= 8;
                                }
                                if (i8 == 8) {
                                    if (i7 != length2) {
                                        i7++;
                                    }
                                }
                            } else if (i7 != length2) {
                                i7++;
                            }
                        }
                    }
                }
                if (n43Var.f() == null || n43Var.c.c1() == x43Var) {
                    n43Var.c();
                }
                iy4Var.b();
                iy4Var2.b();
                i43Var.e = false;
                return mm7Var;
            case 3:
                return Boolean.valueOf(((g53) obj).p0.f1(7));
            default:
                c86 c86Var = (c86) obj;
                lc0 lc0Var = c86Var.a;
                if (lc0Var == null) {
                    oz3.i("coroutineScope");
                    throw null;
                }
                l69.c(lc0Var, null);
                c86Var.d();
                kz2 kz2Var = c86Var.e;
                if (kz2Var == null) {
                    oz3.i("connectionManager");
                    throw null;
                }
                ((jm1) kz2Var.g).close();
                i47 i47Var = (i47) kz2Var.h;
                if (i47Var != null) {
                    i47Var.close();
                }
                return mm7Var;
        }
    }
}
