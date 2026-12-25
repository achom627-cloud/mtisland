package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sm3 implements Closeable {
    public static final Logger Z = Logger.getLogger(em3.class.getName());
    public final r90 U;
    public final c90 V;
    public int W;
    public boolean X;
    public final wl3 Y;

    public sm3(i06 i06Var) {
        i06Var.getClass();
        this.U = i06Var;
        c90 c90Var = new c90();
        this.V = c90Var;
        this.W = 16384;
        this.Y = new wl3(c90Var);
    }

    public final void E(int i, long j) {
        synchronized (this) {
            try {
                if (this.X) {
                    throw new IOException("closed");
                }
                if (j == 0 || j > 2147483647L) {
                    throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
                }
                Logger logger = Z;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(em3.c(i, 4, j, false));
                }
                m(i, 4, 8, 0);
                this.U.writeInt((int) j);
                this.U.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            this.X = true;
            this.U.close();
        }
    }

    public final void flush() {
        synchronized (this) {
            if (this.X) {
                throw new IOException("closed");
            }
            this.U.flush();
        }
    }

    public final void g(ym6 ym6Var) {
        ym6Var.getClass();
        synchronized (this) {
            try {
                if (this.X) {
                    throw new IOException("closed");
                }
                int i = this.W;
                int i2 = ym6Var.a;
                if ((i2 & 32) != 0) {
                    i = ym6Var.b[5];
                }
                this.W = i;
                if (((i2 & 2) != 0 ? ym6Var.b[1] : -1) != -1) {
                    wl3 wl3Var = this.Y;
                    int i3 = (i2 & 2) != 0 ? ym6Var.b[1] : -1;
                    wl3Var.getClass();
                    int iMin = Math.min(i3, 16384);
                    int i4 = wl3Var.d;
                    if (i4 != iMin) {
                        if (iMin < i4) {
                            wl3Var.b = Math.min(wl3Var.b, iMin);
                        }
                        wl3Var.c = true;
                        wl3Var.d = iMin;
                        int i5 = wl3Var.h;
                        if (iMin < i5) {
                            if (iMin == 0) {
                                bj3[] bj3VarArr = wl3Var.e;
                                bt.s(0, bj3VarArr.length, null, bj3VarArr);
                                wl3Var.f = wl3Var.e.length - 1;
                                wl3Var.g = 0;
                                wl3Var.h = 0;
                            } else {
                                wl3Var.a(i5 - iMin);
                            }
                        }
                    }
                }
                m(0, 0, 4, 1);
                this.U.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(boolean z, int i, c90 c90Var, int i2) {
        synchronized (this) {
            if (this.X) {
                throw new IOException("closed");
            }
            m(i, i2, 0, z ? 1 : 0);
            if (i2 > 0) {
                r90 r90Var = this.U;
                c90Var.getClass();
                r90Var.a0(i2, c90Var);
            }
        }
    }

    public final void m(int i, int i2, int i3, int i4) {
        if (i3 != 8) {
            Level level = Level.FINE;
            Logger logger = Z;
            if (logger.isLoggable(level)) {
                logger.fine(em3.b(false, i, i2, i3, i4));
            }
        }
        if (i2 > this.W) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.W + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            ev2.g(kq5.n("reserved bit set: ", i));
            return;
        }
        byte[] bArr = l18.a;
        r90 r90Var = this.U;
        r90Var.getClass();
        r90Var.writeByte((i2 >>> 16) & 255);
        r90Var.writeByte((i2 >>> 8) & 255);
        r90Var.writeByte(i2 & 255);
        r90Var.writeByte(i3 & 255);
        r90Var.writeByte(i4 & 255);
        r90Var.writeInt(i & Integer.MAX_VALUE);
    }

    public final void r(int i, pt2 pt2Var, byte[] bArr) {
        synchronized (this) {
            if (this.X) {
                throw new IOException("closed");
            }
            if (pt2Var.U == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            m(0, bArr.length + 8, 7, 0);
            this.U.writeInt(i);
            this.U.writeInt(pt2Var.U);
            if (bArr.length != 0) {
                this.U.write(bArr);
            }
            this.U.flush();
        }
    }

    public final void v(boolean z, int i, ArrayList arrayList) {
        synchronized (this) {
            if (this.X) {
                throw new IOException("closed");
            }
            this.Y.d(arrayList);
            long j = this.V.V;
            long jMin = Math.min(this.W, j);
            int i2 = j == jMin ? 4 : 0;
            if (z) {
                i2 |= 1;
            }
            m(i, (int) jMin, 1, i2);
            this.U.a0(jMin, this.V);
            if (j > jMin) {
                long j2 = j - jMin;
                while (j2 > 0) {
                    long jMin2 = Math.min(this.W, j2);
                    j2 -= jMin2;
                    m(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                    this.U.a0(jMin2, this.V);
                }
            }
        }
    }

    public final void y(int i, int i2, boolean z) {
        synchronized (this) {
            if (this.X) {
                throw new IOException("closed");
            }
            m(0, 8, 6, z ? 1 : 0);
            this.U.writeInt(i);
            this.U.writeInt(i2);
            this.U.flush();
        }
    }

    public final void z(int i, pt2 pt2Var) {
        synchronized (this) {
            if (this.X) {
                throw new IOException("closed");
            }
            if (pt2Var.U == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            m(i, 4, 3, 0);
            this.U.writeInt(pt2Var.U);
            this.U.flush();
        }
    }
}
