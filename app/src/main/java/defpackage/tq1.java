package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tq1 implements je0, a4, tb5, hb5, nr3, qt, v93, ws3, f77 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ tq1(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }

    @Override // defpackage.a4
    public void a(Object obj) {
        ((z83) ((oy4) this.V).getValue()).n(obj);
    }

    @Override // defpackage.qt
    /* JADX INFO: renamed from: apply */
    public le4 mo14apply(Object obj) {
        return (le4) ((h84) this.V).n(obj);
    }

    @Override // defpackage.hb5
    public void b(w5a w5aVar) throws Exception {
        xm6 xm6Var = (xm6) this.V;
        w5aVar.getClass();
        xm6Var.close();
    }

    @Override // defpackage.f77
    public Object c() {
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 14:
                r96 r96Var = ((io7) obj).i;
                SQLiteDatabase sQLiteDatabaseG = r96Var.g();
                sQLiteDatabaseG.beginTransaction();
                try {
                    sQLiteDatabaseG.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseG.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + r96Var.V.b()).execute();
                    sQLiteDatabaseG.setTransactionSuccessful();
                    return null;
                } finally {
                    sQLiteDatabaseG.endTransaction();
                }
            default:
                gh5 gh5Var = (gh5) obj;
                Iterator it = ((Iterable) ((r96) gh5Var.W).m(new b66(4))).iterator();
                while (it.hasNext()) {
                    ((ic1) gh5Var.X).C((nx) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // defpackage.ws3
    public void d(xs3 xs3Var) throws Exception {
        Object objY;
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 11:
                gr4 gr4Var = (gr4) obj;
                synchronized (gr4Var.U) {
                    gr4Var.W++;
                    break;
                }
                gr4Var.h(xs3Var);
                return;
            default:
                g18 g18Var = (g18) obj;
                xs3Var.getClass();
                try {
                    us3 us3VarF = xs3Var.f();
                    if (us3VarF != null) {
                        uu4 uu4Var = g18Var.c;
                        uu4Var.getClass();
                        js3 js3VarW = us3VarF.w();
                        wg0 wg0Var = js3VarW instanceof xg0 ? ((xg0) js3VarW).a : null;
                        if (wg0Var != null && ((wg0Var.f() == ug0.Z || wg0Var.f() == ug0.X) && wg0Var.d() == tg0.Y && wg0Var.e() == vg0.X)) {
                            synchronized (uu4Var.W) {
                                try {
                                    objY = ((ArrayDeque) uu4Var.V).size() >= 3 ? uu4Var.y() : null;
                                    ((ArrayDeque) uu4Var.V).addFirst(us3VarF);
                                } catch (Throwable th) {
                                    throw th;
                                }
                                break;
                            }
                            if (((b66) uu4Var.X) == null || objY == null) {
                                return;
                            }
                            ((us3) objY).close();
                            return;
                        }
                        ((b66) uu4Var.X).getClass();
                        us3VarF.close();
                        return;
                    }
                    return;
                } catch (IllegalStateException unused) {
                    if (cba.f("CXCP", 6)) {
                        Log.e("CXCP", "Failed to acquire latest image");
                        return;
                    }
                    return;
                }
        }
    }

    @Override // defpackage.tb5
    public void e(Object obj) {
        ((kz) this.V).n(obj);
    }

    public qj0 f(ic1 ic1Var) throws IOException {
        a61 a61Var = (a61) this.V;
        URL url = (URL) ic1Var.V;
        String strConcat = "TRuntime.".concat("CctTransportBackend");
        if (Log.isLoggable(strConcat, 4)) {
            Log.i(strConcat, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(a61Var.g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.1.8 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) ic1Var.X;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    i36 i36Var = a61Var.a;
                    zv zvVar = (zv) ic1Var.W;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    v14 v14Var = (v14) i36Var.V;
                    b34 b34Var = new b34(bufferedWriter, v14Var.U, v14Var.V, v14Var.W, v14Var.X);
                    b34Var.e(zvVar);
                    b34Var.g();
                    b34Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    String strConcat2 = "TRuntime.".concat("CctTransportBackend");
                    if (Log.isLoggable(strConcat2, 4)) {
                        Log.i(strConcat2, String.format("Status Code: %d", numValueOf));
                    }
                    eba.c("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    eba.c("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new qj0(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new qj0(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            qj0 qj0Var = new qj0(responseCode, null, xw.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return qj0Var;
                        } catch (Throwable th) {
                            if (gZIPInputStream == null) {
                                throw th;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        if (inputStream == null) {
                            throw th3;
                        }
                        try {
                            inputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                if (outputStream == null) {
                    throw th7;
                }
                try {
                    outputStream.close();
                    throw th7;
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                    throw th7;
                }
            }
        } catch (bs2 | IOException e) {
            eba.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new qj0(400, null, 0L);
        } catch (ConnectException | UnknownHostException e2) {
            eba.d("CctTransportBackend", "Couldn't open connection, returning with 500", e2);
            return new qj0(500, null, 0L);
        }
    }

    @Override // defpackage.nr3
    public void g(xm6 xm6Var) {
        ((nr3) this.V).g(xm6Var);
    }

    public void h() {
        n93 n93Var = (n93) this.V;
        synchronized (iw6.c) {
            iw6.h = df1.T(iw6.h, n93Var);
        }
    }

    @Override // defpackage.je0
    public Object w(ie0 ie0Var) {
        le4 le4VarC;
        int i = this.U;
        Object obj = this.V;
        switch (i) {
            case 0:
                ((f14) obj).b0(new ip1(1, ie0Var));
                return "Job.asListenableFuture";
            case 4:
                uj0 uj0Var = (uj0) obj;
                synchronized (uj0Var.a) {
                    uj0Var.e = ie0Var;
                    break;
                }
                return "CameraRepository-deinit";
            default:
                ml0 ml0Var = (ml0) obj;
                ml0Var.n.f();
                if (ml0Var.o.e()) {
                    o86 o86Var = (o86) ml0Var.o.getValue();
                    synchronized (o86Var.a) {
                        o86Var.b.disable();
                        o86Var.c.clear();
                        o86Var.d = -1;
                    }
                }
                uj0 uj0Var2 = ml0Var.a;
                synchronized (uj0Var2.a) {
                    try {
                        boolean zIsEmpty = uj0Var2.b.isEmpty();
                        le4VarC = uj0Var2.d;
                        if (!zIsEmpty) {
                            if (le4VarC == null) {
                                le4VarC = l9a.c(new tq1(4, uj0Var2));
                                uj0Var2.d = le4VarC;
                            }
                            uj0Var2.c.addAll(uj0Var2.b.values());
                            for (oi0 oi0Var : uj0Var2.b.values()) {
                                oi0Var.a().a(new kd(8, uj0Var2, oi0Var), faa.c());
                            }
                            uj0Var2.b.clear();
                        } else if (le4VarC == null) {
                            le4VarC = st3.W;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                le4VarC.a(new kd(10, ml0Var, ie0Var), ml0Var.d);
                return "CameraX shutdownInternal";
        }
    }

    @Override // defpackage.v93
    public Object apply(Object obj) {
        return (Void) ((ni) this.V).n(obj);
    }
}
