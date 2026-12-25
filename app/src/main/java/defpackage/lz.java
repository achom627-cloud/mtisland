package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.Image;
import android.os.SystemClock;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class lz implements nr3, Closeable {
    public final x U;
    public final s39 V;
    public final rs W;
    public long X;
    public final long Y;
    public final int Z;
    public boolean a0;

    public lz(x xVar) {
        this.U = xVar;
        e00 e00Var = new e00(0);
        v09 v09Var = (v09) ht4.c().a(v09.class);
        this.V = new s39(e00Var, (ih9) v09Var.a.r(e00Var), (Executor) v09Var.b.a.get(), k7a.c(true != qm8.c() ? "play-services-mlkit-barcode-scanning" : "barcode-scanning"));
        this.W = new rs();
        this.Y = 3000L;
        this.Z = 5;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.V.close();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x014e  */
    /* JADX WARN: Code duplicated, block: B:56:0x015d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0161  */
    /* JADX WARN: Code duplicated, block: B:60:0x0166  */
    /* JADX WARN: Code duplicated, block: B:62:0x016a  */
    /* JADX WARN: Code duplicated, block: B:64:0x016e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0171  */
    /* JADX WARN: Code duplicated, block: B:66:0x0174  */
    /* JADX WARN: Code duplicated, block: B:67:0x0177  */
    /* JADX WARN: Code duplicated, block: B:68:0x017a  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:73:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f9 A[Catch: all -> 0x0208, TRY_LEAVE, TryCatch #1 {, blocks: (B:77:0x01f1, B:79:0x01f9, B:84:0x020a, B:86:0x0210, B:88:0x0214, B:91:0x0229), top: B:105:0x01f1 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x020a A[Catch: all -> 0x0208, TRY_ENTER, TryCatch #1 {, blocks: (B:77:0x01f1, B:79:0x01f9, B:84:0x020a, B:86:0x0210, B:88:0x0214, B:91:0x0229), top: B:105:0x01f1 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0229 A[Catch: all -> 0x0208, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:77:0x01f1, B:79:0x01f9, B:84:0x020a, B:86:0x0210, B:88:0x0214, B:91:0x0229), top: B:105:0x01f1 }] */
    @Override // defpackage.nr3
    public final void g(xm6 xm6Var) throws Exception {
        int i;
        final ew3 ew3Var;
        int iLimit;
        ol9 ol9Var;
        long jElapsedRealtime;
        n99 n99Var;
        w5a w5aVar;
        long jElapsedRealtime2;
        HashMap map;
        z79 z79Var;
        String strA;
        final s39 s39Var;
        w5a w5aVarB;
        Bitmap bitmapCreateBitmap;
        Image imageN = xm6Var.V.N();
        if (imageN == null) {
            xm6Var.close();
            return;
        }
        int iD = xm6Var.Y.d();
        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
        ew3.b(iD);
        int i2 = 0;
        int i3 = 1;
        ni9.a("Only JPEG and YUV_420_888 are supported now", imageN.getFormat() == 256 || imageN.getFormat() == 35);
        Image.Plane[] planes = imageN.getPlanes();
        int i4 = 3;
        if (imageN.getFormat() == 256) {
            iLimit = imageN.getPlanes()[0].getBuffer().limit();
            ni9.a("Only JPEG is supported now", imageN.getFormat() == 256);
            Image.Plane[] planes2 = imageN.getPlanes();
            if (planes2 == null || planes2.length != 1) {
                ev2.o("Unexpected image format, JPEG should have exactly 1 image plane");
                return;
            }
            ByteBuffer buffer = planes2[0].getBuffer();
            buffer.rewind();
            int iRemaining = buffer.remaining();
            byte[] bArr = new byte[iRemaining];
            buffer.get(bArr);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, iRemaining);
            int width = bitmapDecodeByteArray.getWidth();
            int height = bitmapDecodeByteArray.getHeight();
            if (iD == 0) {
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, width, height);
                i = 2;
            } else {
                i = 2;
                Matrix matrix = new Matrix();
                matrix.postRotate(iD);
                bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, width, height, matrix, true);
            }
            ew3Var = new ew3(bitmapCreateBitmap);
        } else {
            i2 = 0;
            i = 2;
            for (Image.Plane plane : planes) {
                if (plane.getBuffer() != null) {
                    plane.getBuffer().rewind();
                }
            }
            ew3Var = new ew3(imageN, imageN.getWidth(), imageN.getHeight(), iD);
            iLimit = (imageN.getPlanes()[0].getBuffer().limit() * 3) / 2;
        }
        int format = imageN.getFormat();
        int height2 = imageN.getHeight();
        int width2 = imageN.getWidth();
        synchronized (jm9.class) {
            tk9 tk9Var = new tk9();
            synchronized (jm9.class) {
                try {
                    if (jm9.a == null) {
                        jm9.a = new e68(i3);
                    }
                    ol9Var = (ol9) jm9.a.r(tk9Var);
                } catch (Throwable th) {
                    throw th;
                }
            }
            jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime3;
            n99Var = n99.V;
            w5aVar = ol9Var.e;
            jElapsedRealtime2 = SystemClock.elapsedRealtime();
            map = ol9Var.i;
            if (map.get(n99Var) != null || jElapsedRealtime2 - ((Long) map.get(n99Var)).longValue() > 30000) {
                map.put(n99Var, Long.valueOf(jElapsedRealtime2));
                uw uwVar = new uw(i4);
                if (format == -1) {
                    z79Var = z79.a0;
                } else if (format == 35) {
                    z79Var = z79.Z;
                } else if (format == 842094169) {
                    z79Var = z79.Y;
                } else if (format == 16) {
                    z79Var = z79.W;
                } else if (format != 17) {
                    z79Var = z79.V;
                } else {
                    z79Var = z79.X;
                }
                uwVar.e = z79Var;
                uwVar.d = q89.V;
                uwVar.b = Integer.valueOf(iLimit & Integer.MAX_VALUE);
                uwVar.g = Integer.valueOf(height2 & Integer.MAX_VALUE);
                uwVar.f = Integer.valueOf(width2 & Integer.MAX_VALUE);
                uwVar.c = Long.valueOf(Long.MAX_VALUE & jElapsedRealtime);
                uwVar.h = Integer.valueOf(iD & Integer.MAX_VALUE);
                w89 w89Var = new w89(uwVar);
                h49 h49Var = new h49();
                h49Var.W = w89Var;
                i58 i58Var = new i58();
                i58Var.V = new ev1();
                i58Var.U = h49Var;
                tm9.l();
                if (w5aVar.f()) {
                    strA = (String) w5aVar.d();
                } else {
                    strA = ob4.c.a(ol9Var.g);
                }
                u09.U.execute(new x46(ol9Var, i58Var, strA));
            }
            s39Var = this.V;
            synchronized (s39Var) {
                if (s39Var.U.get()) {
                    w5aVarB = u8a.b(new it4("This detector is already closed!", 14));
                } else if (ew3Var.c >= 32 || ew3Var.d < 32) {
                    w5aVarB = u8a.b(new it4("InputImage width and height should be at least 32!", 3));
                } else {
                    w5aVarB = s39Var.V.a(s39Var.X, new Callable() { // from class: f48
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            ik9 ik9Var;
                            ew3 ew3Var2 = ew3Var;
                            lt4 lt4Var = s39Var;
                            lt4Var.getClass();
                            HashMap map2 = ik9.Z;
                            tm9.l();
                            int i5 = qm9.a;
                            tm9.l();
                            if (Boolean.parseBoolean("")) {
                                HashMap map3 = ik9.Z;
                                if (map3.get("detectorTaskWithResource#run") == null) {
                                    map3.put("detectorTaskWithResource#run", new ik9("detectorTaskWithResource#run"));
                                }
                                ik9Var = (ik9) map3.get("detectorTaskWithResource#run");
                            } else {
                                ik9Var = dk9.a0;
                            }
                            ik9Var.g();
                            try {
                                List listB = lt4Var.V.b(ew3Var2);
                                ik9Var.close();
                                return listB;
                            } catch (Throwable th2) {
                                try {
                                    ik9Var.close();
                                } catch (Throwable th3) {
                                    try {
                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                    } catch (Exception unused) {
                                    }
                                }
                                throw th2;
                            }
                        }
                    }, (zw7) s39Var.W.V);
                }
            }
            zw7 zw7Var = new zw7(s39Var, ew3Var.c, ew3Var.d);
            w5aVarB.getClass();
            xj3 xj3Var = q87.a;
            w5a w5aVar2 = new w5a();
            w5aVarB.b.w(new v39(xj3Var, zw7Var, w5aVar2));
            w5aVarB.l();
            w5aVar2.b(xj3Var, new tq1(i, new kz(this, i2)));
            w5aVar2.b.w(new v39((Executor) xj3Var, (hb5) new tq1(i4, xm6Var)));
            w5aVar2.l();
        }
        jElapsedRealtime = SystemClock.elapsedRealtime() - jElapsedRealtime3;
        n99Var = n99.V;
        w5aVar = ol9Var.e;
        jElapsedRealtime2 = SystemClock.elapsedRealtime();
        map = ol9Var.i;
        if (map.get(n99Var) != null) {
            map.put(n99Var, Long.valueOf(jElapsedRealtime2));
            uw uwVar2 = new uw(i4);
            if (format == -1) {
                z79Var = z79.a0;
            } else if (format == 35) {
                z79Var = z79.Z;
            } else if (format == 842094169) {
                z79Var = z79.Y;
            } else if (format == 16) {
                z79Var = z79.W;
            } else if (format != 17) {
                z79Var = z79.V;
            } else {
                z79Var = z79.X;
            }
            uwVar2.e = z79Var;
            uwVar2.d = q89.V;
            uwVar2.b = Integer.valueOf(iLimit & Integer.MAX_VALUE);
            uwVar2.g = Integer.valueOf(height2 & Integer.MAX_VALUE);
            uwVar2.f = Integer.valueOf(width2 & Integer.MAX_VALUE);
            uwVar2.c = Long.valueOf(Long.MAX_VALUE & jElapsedRealtime);
            uwVar2.h = Integer.valueOf(iD & Integer.MAX_VALUE);
            w89 w89Var2 = new w89(uwVar2);
            h49 h49Var2 = new h49();
            h49Var2.W = w89Var2;
            i58 i58Var2 = new i58();
            i58Var2.V = new ev1();
            i58Var2.U = h49Var2;
            tm9.l();
            if (w5aVar.f()) {
                strA = (String) w5aVar.d();
            } else {
                strA = ob4.c.a(ol9Var.g);
            }
            u09.U.execute(new x46(ol9Var, i58Var2, strA));
        } else {
            map.put(n99Var, Long.valueOf(jElapsedRealtime2));
            uw uwVar3 = new uw(i4);
            if (format == -1) {
                z79Var = z79.a0;
            } else if (format == 35) {
                z79Var = z79.Z;
            } else if (format == 842094169) {
                z79Var = z79.Y;
            } else if (format == 16) {
                z79Var = z79.W;
            } else if (format != 17) {
                z79Var = z79.V;
            } else {
                z79Var = z79.X;
            }
            uwVar3.e = z79Var;
            uwVar3.d = q89.V;
            uwVar3.b = Integer.valueOf(iLimit & Integer.MAX_VALUE);
            uwVar3.g = Integer.valueOf(height2 & Integer.MAX_VALUE);
            uwVar3.f = Integer.valueOf(width2 & Integer.MAX_VALUE);
            uwVar3.c = Long.valueOf(Long.MAX_VALUE & jElapsedRealtime);
            uwVar3.h = Integer.valueOf(iD & Integer.MAX_VALUE);
            w89 w89Var3 = new w89(uwVar3);
            h49 h49Var3 = new h49();
            h49Var3.W = w89Var3;
            i58 i58Var3 = new i58();
            i58Var3.V = new ev1();
            i58Var3.U = h49Var3;
            tm9.l();
            if (w5aVar.f()) {
                strA = (String) w5aVar.d();
            } else {
                strA = ob4.c.a(ol9Var.g);
            }
            u09.U.execute(new x46(ol9Var, i58Var3, strA));
        }
        s39Var = this.V;
        synchronized (s39Var) {
            if (s39Var.U.get()) {
                w5aVarB = u8a.b(new it4("This detector is already closed!", 14));
            } else if (ew3Var.c >= 32) {
                w5aVarB = u8a.b(new it4("InputImage width and height should be at least 32!", 3));
            } else {
                w5aVarB = u8a.b(new it4("InputImage width and height should be at least 32!", 3));
            }
            zw7 zw7Var2 = new zw7(s39Var, ew3Var.c, ew3Var.d);
            w5aVarB.getClass();
            xj3 xj3Var2 = q87.a;
            w5a w5aVar3 = new w5a();
            w5aVarB.b.w(new v39(xj3Var2, zw7Var2, w5aVar3));
            w5aVarB.l();
            w5aVar3.b(xj3Var2, new tq1(i, new kz(this, i2)));
            w5aVar3.b.w(new v39((Executor) xj3Var2, (hb5) new tq1(i4, xm6Var)));
            w5aVar3.l();
        }
    }
}
