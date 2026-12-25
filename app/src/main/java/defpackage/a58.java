package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.RuntimeShader;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a58 {
    public static final gi1 a = new gi1(2);
    public static final /* synthetic */ int b = 0;

    public static final void a(ed0 ed0Var, qx0 qx0Var, ra3 ra3Var, int i) {
        long j;
        ra3Var.c0(-851100671);
        int i2 = i | (ra3Var.h(ed0Var) ? 4 : 2) | (ra3Var.h(qx0Var) ? 32 : 16);
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            j89.d(ra3Var);
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            long j2 = ((hn4) ra3Var.j(jn4.a)).a.A;
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = j33.b(ef1.b, ra3Var);
            }
            long j3 = ((ef1) objO).a;
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = j33.h(0, ra3Var);
            }
            gi5 gi5Var = (gi5) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == obj) {
                objO3 = j33.g(ed0Var.k.e, ra3Var);
            }
            fi5 fi5Var = (fi5) objO3;
            Object objO4 = ra3Var.O();
            if (objO4 == obj) {
                objO4 = j33.g(ed0Var.k.f, ra3Var);
            }
            fi5 fi5Var2 = (fi5) objO4;
            Object objO5 = ra3Var.O();
            if (objO5 == obj) {
                objO5 = j33.g(ed0Var.k.i, ra3Var);
            }
            fi5 fi5Var3 = (fi5) objO5;
            Object objO6 = ra3Var.O();
            if (objO6 == obj) {
                objO6 = j33.g(ed0Var.k.j, ra3Var);
            }
            fi5 fi5Var4 = (fi5) objO6;
            Object objO7 = ra3Var.O();
            if (objO7 == obj) {
                objO7 = j33.g(ed0Var.k.g, ra3Var);
            }
            fi5 fi5Var5 = (fi5) objO7;
            Object objO8 = ra3Var.O();
            if (objO8 == obj) {
                objO8 = j33.g(ed0Var.k.g, ra3Var);
            }
            fi5 fi5Var6 = (fi5) objO8;
            Object objO9 = ra3Var.O();
            if (objO9 == obj) {
                objO9 = j33.g(ed0Var.k.b, ra3Var);
            }
            fi5 fi5Var7 = (fi5) objO9;
            final rs1 rs1VarB = o79.b(new rs1(fi5Var.getValue().floatValue(), fi5Var2.getValue().floatValue(), fi5Var3.getValue().floatValue(), fi5Var4.getValue().floatValue(), fi5Var5.getValue().floatValue(), fi5Var6.getValue().floatValue(), fi5Var7.getValue().floatValue(), false), ra3Var);
            final rs1 rs1VarB2 = o79.b(new rs1(fi5Var.getValue().floatValue(), fi5Var2.getValue().floatValue(), fi5Var3.getValue().floatValue(), fi5Var4.getValue().floatValue(), fi5Var5.getValue().floatValue(), fi5Var6.getValue().floatValue(), fi5Var7.getValue().floatValue(), false), ra3Var);
            float fI = fi5Var7.i() + dc2Var.F0(fi5Var4.i() + fi5Var2.i());
            boolean z = ((i2 & 112) == 32 || ra3Var.h(qx0Var)) | ((i2 & 14) == 4 || ra3Var.h(ed0Var));
            Object objO10 = ra3Var.O();
            if (z || objO10 == obj) {
                j = j2;
                Object qn0Var = new qn0(qx0Var, ed0Var, gi5Var, fi5Var, fi5Var2, fi5Var3, fi5Var4, fi5Var5, fi5Var7, (rp1) null);
                ra3Var.k0(qn0Var);
                objO10 = qn0Var;
            } else {
                j = j2;
            }
            f79.c((n93) objO10, ra3Var, mm7.a);
            lu4 lu4VarE = nt6.e(nt6.c(iu4.b, 1.0f), fI);
            final long jB = ef1.b(0.2f, j3);
            final int iJ = hw4.j(ef1.i);
            String str = yy.a;
            lu4VarE.getClass();
            rs1VarB.getClass();
            rs1VarB2.getClass();
            Object objO11 = ra3Var.O();
            if (objO11 == obj) {
                if (Build.VERSION.SDK_INT >= 33) {
                    vl2.g();
                    objO11 = vl2.b(yy.a);
                } else {
                    objO11 = null;
                }
                ra3Var.k0(objO11);
            }
            final RuntimeShader runtimeShaderA = vl2.a(objO11);
            final long j4 = j;
            boolean zH = ra3Var.h(rs1VarB) | ra3Var.h(rs1VarB2) | ra3Var.h(runtimeShaderA) | ra3Var.e(j4);
            Object objO12 = ra3Var.O();
            if (zH || objO12 == obj) {
                Object obj2 = new z83(rs1VarB2, jB, runtimeShaderA, iJ, j4) { // from class: wy
                    public final /* synthetic */ rs1 V;
                    public final /* synthetic */ long W;
                    public final /* synthetic */ int X;
                    public final /* synthetic */ long Y;

                    {
                        this.X = iJ;
                        this.Y = j4;
                    }

                    @Override // defpackage.z83
                    public final Object n(Object obj3) {
                        float fB;
                        final Paint paint;
                        final Paint paint2;
                        oc0 oc0Var = (oc0) obj3;
                        oc0Var.getClass();
                        rs1 rs1Var = this.U;
                        if (rs1Var.c <= 0.0f || rs1Var.d <= 0.0f) {
                            return oc0Var.a(new zl(11));
                        }
                        final zf zfVarA = rs1Var.a();
                        if (!(zfVarA instanceof zf)) {
                            b66.o("Unable to obtain android.graphics.Path");
                            return null;
                        }
                        final Path path = zfVarA.a;
                        if (rs1Var.h) {
                            fB = 0.0f;
                        } else {
                            fB = oc0Var.b() * rs1Var.g;
                        }
                        if (fB > 0.0f) {
                            Paint paint3 = new Paint();
                            paint3.setAntiAlias(true);
                            paint3.setStyle(Paint.Style.FILL);
                            paint3.setShadowLayer(fB, 0.0f, 0.0f, this.X);
                            paint = paint3;
                        } else {
                            paint = null;
                        }
                        final long j5 = this.W;
                        if (paint == null || ef1.e(j5) >= 1.0f) {
                            paint2 = null;
                        } else {
                            Paint paint4 = new Paint();
                            paint4.setAntiAlias(true);
                            paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                            paint2 = paint4;
                        }
                        float f = gn1.a;
                        final a37 a37Var = new a37(oc0Var.b() * 1.1f, 0.0f, 0, 0, 30);
                        float fB2 = oc0Var.b() * 210.0f;
                        float fB3 = oc0Var.b() * 150.0f;
                        rs1 rs1Var2 = this.V;
                        float f2 = rs1Var2.a;
                        float f3 = rs1Var2.b;
                        float f4 = f2 - (fB3 / 2.0f);
                        final Paint paint5 = null;
                        float f5 = 0.8f * fB2;
                        final RectF rectF = new RectF(f4 - fB2, f3 - f5, f4 + rs1Var2.c + fB3 + fB2, f3 + rs1Var2.d + f5);
                        final long j6 = this.Y;
                        return oc0Var.a(new z83() { // from class: xy
                            @Override // defpackage.z83
                            public final Object n(Object obj4) {
                                Paint paint6;
                                w64 w64Var = (w64) obj4;
                                w64Var.getClass();
                                cm0 cm0Var = w64Var.U;
                                Canvas canvasA = zb.a(cm0Var.V.q());
                                Paint paint7 = paint;
                                Path path2 = path;
                                if (paint7 != null) {
                                    Paint paint8 = paint2;
                                    if (paint8 != null) {
                                        int iSaveLayer = canvasA.saveLayer(null, null);
                                        canvasA.drawPath(path2, paint7);
                                        canvasA.drawPath(path2, paint8);
                                        canvasA.restoreToCount(iSaveLayer);
                                    } else {
                                        canvasA.drawPath(path2, paint7);
                                    }
                                }
                                zf zfVar = zfVarA;
                                lj2.G0(w64Var, zfVar, j5, 0.0f, null, 60);
                                Paint paint9 = paint5;
                                if (paint9 != null && (paint6 = paint5) != null && canvasA.isHardwareAccelerated()) {
                                    canvasA.save();
                                    canvasA.clipPath(path2);
                                    canvasA.drawPath(path2, paint6);
                                    canvasA.drawRect(rectF, paint9);
                                    canvasA.restore();
                                }
                                a37 a37Var2 = a37Var;
                                if (a37Var2 != null) {
                                    lj2.G0(w64Var, zfVar, j6, 0.0f, a37Var2, 52);
                                }
                                ic1 ic1Var = cm0Var.V;
                                long jY = ic1Var.y();
                                ic1Var.q().m();
                                try {
                                    ((i36) ic1Var.V).E(zfVar, 1);
                                    w64Var.a();
                                    return mm7.a;
                                } finally {
                                    uq1.r(ic1Var, jY);
                                }
                            }
                        });
                    }
                };
                ra3Var.k0(obj2);
                objO12 = obj2;
            }
            lu4 lu4VarC = d79.c(lu4VarE, (z83) objO12);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new m81(ed0Var, qx0Var, i, 0);
        }
    }

    public static final void b(jc0 jc0Var, Throwable th) {
        jc0Var.getClass();
        if (th != null) {
            jc0Var.a(th);
            return;
        }
        p pVar = new p(1, jc0Var, jc0.class, "flushAndClose", "flushAndClose(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 0, 1);
        gi1 gi1Var = a;
        try {
            s69.c(o6a.c(new pz3(pVar)), mm7.a);
        } catch (Throwable th2) {
            kaa.b(gi1Var, th2);
            throw null;
        }
    }

    public static MappedByteBuffer c(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    public static Object d(jc0 jc0Var, byte[] bArr, sp1 sp1Var) throws Throwable {
        jc0Var.c().F(bArr.length, bArr);
        Object objA = e8a.a(jc0Var, sp1Var);
        return objA == hr1.U ? objA : mm7.a;
    }

    public static final e26 e(gr1 gr1Var, xq1 xq1Var, eb0 eb0Var, n93 n93Var) {
        gr1Var.getClass();
        xq1Var.getClass();
        dz6 dz6VarE = t7a.e(gr1Var, xq1Var, null, new gf(n93Var, eb0Var, (rp1) null, 1), 2);
        dz6VarE.b0(new x(18, eb0Var));
        return new e26(22, eb0Var, dz6VarE);
    }

    public static e26 f(gr1 gr1Var, xq1 xq1Var, n93 n93Var, int i) {
        if ((i & 1) != 0) {
            xq1Var = gr2.U;
        }
        gr1Var.getClass();
        xq1Var.getClass();
        return e(gr1Var, xq1Var, new eb0(false), n93Var);
    }
}
