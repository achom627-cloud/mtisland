package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class q65 extends cu7 {
    public final Context b;
    public final j55 c;
    public final h72 d;
    public final SharedPreferences e;
    public final tz6 f;
    public final g06 g;
    public final g06 h;
    public final g06 i;
    public final g06 j;
    public final tz6 k;
    public final g06 l;
    public dz6 m;
    public final g06 n;
    public final tz6 o;
    public final g06 p;
    public MediaPlayer q;
    public dz6 r;
    public final tz6 s;
    public final tz6 t;
    public final g06 u;
    public final g06 v;
    public final g06 w;
    public final tz6 x;
    public final g06 y;
    public dz6 z;

    public q65(Context context, j55 j55Var, h72 h72Var, sy1 sy1Var) {
        rp1 rp1Var;
        Object next;
        j55Var.getClass();
        h72Var.getClass();
        sy1Var.getClass();
        this.b = context;
        this.c = j55Var;
        this.d = h72Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("capsule_notes_screen", 0);
        this.e = sharedPreferences;
        m7a m7aVar = g65.V;
        int i = sharedPreferences.getInt("view_mode", -1);
        m7aVar.getClass();
        Iterator it = g65.a0.iterator();
        do {
            rp1Var = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((g65) next).U != i);
        g65 g65Var = (g65) next;
        tz6 tz6VarA = ws9.a(g65Var == null ? this.e.getBoolean("group_by_type", false) ? g65.X : g65.W : g65Var);
        this.f = tz6VarA;
        this.g = pz9.b(tz6VarA);
        this.h = pz9.s(sy1Var.d(), lv9.b(this), jq6.a(), null);
        this.i = pz9.s(new xv0(this.d.a.v(), 13), lv9.b(this), jq6.a(), kr2.U);
        this.j = pz9.s(new pd3(new xv0(this.d.a.v(), 13), 1), lv9.b(this), jq6.a(), null);
        tz6 tz6VarA2 = ws9.a(null);
        this.k = tz6VarA2;
        this.l = pz9.b(tz6VarA2);
        this.n = pz9.s(new x72(f0a.a(this.c.b.n().a, false, new String[]{"note"}, new i35(15)), tz6VarA2, new n5(3, 6, rp1Var), 2), lv9.b(this), jq6.a(), null);
        tz6 tz6VarA3 = ws9.a(null);
        this.o = tz6VarA3;
        this.p = pz9.b(tz6VarA3);
        this.s = this.c.e;
        rv7 rv7Var = rv7.a;
        rv7.c = this.e.getString("transcribe_language", null);
        tz6 tz6VarA4 = ws9.a(0);
        this.t = tz6VarA4;
        su0 su0Var = new su0(12, tz6VarA4, this);
        zd1 zd1VarB = lv9.b(this);
        k6a k6aVar = jq6.a;
        g06 g06VarS = pz9.s(su0Var, zd1VarB, k6aVar, null);
        this.u = g06VarS;
        ww0 ww0Var = new ww0(g06VarS, 5);
        zd1 zd1VarB2 = lv9.b(this);
        Boolean bool = Boolean.FALSE;
        this.v = pz9.s(ww0Var, zd1VarB2, k6aVar, bool);
        this.w = pz9.s(new tw0(9, new p65(2, rp1Var)), lv9.b(this), jq6.b, null);
        tz6 tz6VarA5 = ws9.a(bool);
        this.x = tz6VarA5;
        this.y = pz9.b(tz6VarA5);
    }

    @Override // defpackage.cu7
    public final void d() {
        e();
        g();
    }

    public final void e() {
        tz6 tz6Var = this.k;
        r45 r45Var = (r45) tz6Var.getValue();
        if (r45Var == null) {
            return;
        }
        dz6 dz6Var = this.m;
        rp1 rp1Var = null;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        this.m = null;
        tz6Var.k(null);
        j55 j55Var = this.c;
        j55Var.getClass();
        t7a.e(j55Var.c, null, null, new wc3(j55Var, r45Var, rp1Var, 6), 3);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0105  */
    /* JADX WARN: Code duplicated, block: B:35:0x012f  */
    /* JADX WARN: Code duplicated, block: B:52:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0129 A[SYNTHETIC] */
    public final Intent f(r45 r45Var, String str, boolean z) {
        ArrayList arrayList;
        Intent intentPutExtra;
        r45Var.getClass();
        String str2 = r45Var.d;
        if (str2 == null) {
            Intent intentPutExtra2 = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.SUBJECT", str);
            List listL = qz8.l(r45Var.b, r45Var.c);
            arrayList = new ArrayList();
            for (Object obj : listL) {
                if (!r27.G((String) obj)) {
                    arrayList.add(obj);
                }
            }
            intentPutExtra = intentPutExtra2.putExtra("android.intent.extra.TEXT", df1.O(arrayList, "\n\n", null, null, null, 62));
            intentPutExtra.getClass();
        } else {
            if (z) {
                str2 = null;
            }
            if (str2 != null) {
                Context context = this.b;
                String strK = uq1.k(context.getPackageName(), ".notes");
                File file = new File(str2);
                lz2 lz2VarC = FileProvider.c(0, context, strK);
                try {
                    String canonicalPath = file.getCanonicalPath();
                    Map.Entry entry = null;
                    for (Map.Entry entry2 : lz2VarC.b.entrySet()) {
                        String path = ((File) entry2.getValue()).getPath();
                        if (FileProvider.a(canonicalPath).startsWith(FileProvider.a(path).concat("/")) && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                            entry = entry2;
                        }
                    }
                    if (entry == null) {
                        ev2.o(hi0.k("Failed to find configured root that contains ", canonicalPath));
                        return null;
                    }
                    String path2 = ((File) entry.getValue()).getPath();
                    intentPutExtra = new Intent("android.intent.action.SEND").setType("audio/mp4").putExtra("android.intent.extra.STREAM", new Uri.Builder().scheme("content").authority(lz2VarC.a).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build()).putExtra("android.intent.extra.SUBJECT", str).addFlags(1);
                    if (intentPutExtra == null) {
                        Intent intentPutExtra3 = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.SUBJECT", str);
                        List listL2 = qz8.l(r45Var.b, r45Var.c);
                        arrayList = new ArrayList();
                        while (r11.hasNext()) {
                            if (!r27.G((String) obj)) {
                                arrayList.add(obj);
                            }
                        }
                        intentPutExtra = intentPutExtra3.putExtra("android.intent.extra.TEXT", df1.O(arrayList, "\n\n", null, null, null, 62));
                        intentPutExtra.getClass();
                    }
                } catch (IOException unused) {
                    e83.y(file, "Failed to resolve canonical path for ");
                    return null;
                }
            } else {
                Intent intentPutExtra4 = new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.SUBJECT", str);
                List listL3 = qz8.l(r45Var.b, r45Var.c);
                arrayList = new ArrayList();
                while (r11.hasNext()) {
                    if (!r27.G((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                intentPutExtra = intentPutExtra4.putExtra("android.intent.extra.TEXT", df1.O(arrayList, "\n\n", null, null, null, 62));
                intentPutExtra.getClass();
            }
        }
        Intent intentCreateChooser = Intent.createChooser(intentPutExtra, str);
        intentCreateChooser.getClass();
        return intentCreateChooser;
    }

    public final void g() {
        dz6 dz6Var = this.r;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        MediaPlayer mediaPlayer = this.q;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
            } catch (Throwable unused) {
            }
            mediaPlayer.release();
        }
        this.q = null;
        this.o.k(null);
    }

    public final void h(long j) {
        dz6 dz6Var = this.r;
        rp1 rp1Var = null;
        if (dz6Var != null) {
            dz6Var.m(null);
        }
        this.r = t7a.e(lv9.b(this), null, null, new nt0(this, j, rp1Var, 3), 3);
    }
}
