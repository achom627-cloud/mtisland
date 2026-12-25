package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kz implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ lz V;

    public /* synthetic */ kz(lz lzVar, int i) {
        this.U = i;
        this.V = lzVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0080  */
    /* JADX WARN: Code duplicated, block: B:37:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0085  */
    /* JADX WARN: Code duplicated, block: B:40:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x008f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0093  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x009b  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        g00 g00Var;
        String strG;
        int format;
        h00 h00Var;
        int i = this.U;
        lz lzVar = this.V;
        switch (i) {
            case 0:
                List list = (List) obj;
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z = lzVar.a0;
                int i2 = lzVar.Z;
                rs rsVar = lzVar.W;
                if (!z || jCurrentTimeMillis - lzVar.X >= lzVar.Y) {
                    list.getClass();
                    jz jzVar = (jz) df1.H(list);
                    if (jzVar != null && (strG = (g00Var = jzVar.a).g()) != null) {
                        rsVar.addLast(strG);
                        if (rsVar.W > i2) {
                            rsVar.removeFirst();
                        }
                        if (rsVar.W == i2) {
                            if (rsVar.isEmpty()) {
                                lzVar.a0 = true;
                                lzVar.X = jCurrentTimeMillis;
                                format = g00Var.getFormat();
                                if (format <= 4096 || format == 0) {
                                    format = -1;
                                }
                                if (format != 1) {
                                    h00Var = h00.Z;
                                } else if (format != 2) {
                                    h00Var = h00.X;
                                } else if (format != 4) {
                                    h00Var = h00.W;
                                    if (format != 8) {
                                        if (format != 32) {
                                            h00Var = h00.b0;
                                        } else if (format != 64) {
                                            h00Var = h00.a0;
                                        } else if (format != 128) {
                                            h00Var = h00.c0;
                                        } else if (format != 512) {
                                            h00Var = h00.d0;
                                        } else if (format == 1024) {
                                            h00Var = h00.e0;
                                        }
                                    }
                                } else {
                                    h00Var = h00.Y;
                                }
                                lzVar.U.n(new f00(strG, h00Var));
                            } else {
                                Iterator it = rsVar.iterator();
                                while (it.hasNext()) {
                                    if (!oz3.d((String) it.next(), strG)) {
                                    }
                                }
                                lzVar.a0 = true;
                                lzVar.X = jCurrentTimeMillis;
                                format = g00Var.getFormat();
                                if (format <= 4096) {
                                    format = -1;
                                } else {
                                    format = -1;
                                }
                                if (format != 1) {
                                    h00Var = h00.Z;
                                } else if (format != 2) {
                                    h00Var = h00.X;
                                } else if (format != 4) {
                                    h00Var = h00.W;
                                    if (format != 8) {
                                        if (format != 32) {
                                            h00Var = h00.b0;
                                        } else if (format != 64) {
                                            h00Var = h00.a0;
                                        } else if (format != 128) {
                                            h00Var = h00.c0;
                                        } else if (format != 512) {
                                            h00Var = h00.d0;
                                        } else if (format == 1024) {
                                            h00Var = h00.e0;
                                        }
                                    }
                                } else {
                                    h00Var = h00.Y;
                                }
                                lzVar.U.n(new f00(strG, h00Var));
                            }
                        }
                    }
                }
                return mm7.a;
            default:
                ((kf2) obj).getClass();
                return new j4(4, lzVar);
        }
    }
}
