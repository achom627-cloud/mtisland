package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.PersistableBundle;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.pryshedko.mtisland.R;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Adler32;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ic1 implements pn3, wr2, bw6, yw6, py2, je0, g95 {
    public static volatile ic1 Y;
    public static final Object Z = new Object();
    public static final Object a0 = new Object();
    public static final na8 b0 = new na8(5);
    public final /* synthetic */ int U;
    public Object V;
    public Object W;
    public Object X;

    public ic1(j30 j30Var, us7 us7Var, ps4 ps4Var) {
        gu4 gu4Var;
        int i;
        int i2;
        this.U = 29;
        this.X = j30Var;
        this.V = new ArrayList();
        ps4 ps4Var2 = ps4Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            gu4Var = gu4.ECI;
            i = 1;
            if (ps4Var2 == null) {
                break;
            }
            int i5 = ps4Var2.c;
            int i6 = i3 + ps4Var2.d;
            ps4 ps4Var3 = ps4Var2.e;
            int i7 = i4;
            gu4 gu4Var2 = ps4Var2.a;
            boolean z = (gu4Var2 == gu4.BYTE && ps4Var3 == null && i5 != 0) || !(ps4Var3 == null || i5 == ps4Var3.c);
            i = z ? 1 : i7;
            if (ps4Var3 == null || ps4Var3.a != gu4Var2 || z) {
                ((ArrayList) this.V).add(0, new qs4(this, gu4Var2, ps4Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.V).add(0, new qs4(this, gu4Var, ps4Var2.b, ps4Var2.c, 0));
            }
            i4 = i;
            ps4Var2 = ps4Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = j30Var.b;
        rt2 rt2Var = (rt2) j30Var.e;
        if (z2) {
            qs4 qs4Var = (qs4) ((ArrayList) this.V).get(0);
            if (qs4Var != null && qs4Var.a != gu4Var && i8 != 0) {
                ((ArrayList) this.V).add(0, new qs4(this, gu4Var, 0, 0, 0));
            }
            ((ArrayList) this.V).add(((qs4) ((ArrayList) this.V).get(0)).a == gu4Var ? 1 : 0, new qs4(this, gu4.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i9 = us7Var.a;
        int i10 = 26;
        int iD = uq1.D(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (iD == 0) {
            i10 = 9;
        } else if (iD != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int iV = v(us7Var);
        while (i9 < i10 && !ur2.d(iV, us7.a(i9), rt2Var)) {
            i9++;
        }
        while (i9 > i && ur2.d(iV, us7.a(i9 - 1), rt2Var)) {
            i9--;
        }
        this.W = us7.a(i9);
    }

    public static boolean l(Editable editable, KeyEvent keyEvent, boolean z) {
        wj7[] wj7VarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (wj7VarArr = (wj7[]) editable.getSpans(selectionStart, selectionEnd, wj7.class)) != null && wj7VarArr.length > 0) {
                for (wj7 wj7Var : wj7VarArr) {
                    int spanStart = editable.getSpanStart(wj7Var);
                    int spanEnd = editable.getSpanEnd(wj7Var);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static ic1 t(Context context) {
        if (Y == null) {
            synchronized (Z) {
                try {
                    if (Y == null) {
                        Y = new ic1(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Y;
    }

    public boolean A() {
        return !(((gx6) ((i86) this.V).V).isEmpty() && ((gx6) ((i86) this.X).V).isEmpty() && ((gx6) ((i86) this.W).V).isEmpty());
    }

    public Object B(CharSequence charSequence, int i, int i2, int i3, boolean z, tq2 tq2Var) {
        int i4;
        char c;
        vq2 vq2Var = new vq2((jr4) ((gh5) this.W).X);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean zN = true;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (true) {
                if (iCharCount < i2 && i5 < i3 && zN) {
                    SparseArray sparseArray = ((jr4) vq2Var.e).a;
                    jr4 jr4Var = sparseArray == null ? null : (jr4) sparseArray.get(iCodePointAt);
                    if (vq2Var.a == 2) {
                        if (jr4Var != null) {
                            vq2Var.e = jr4Var;
                            vq2Var.c++;
                        } else {
                            if (iCodePointAt == 65038) {
                                vq2Var.b();
                            } else if (iCodePointAt != 65039) {
                                jr4 jr4Var2 = (jr4) vq2Var.e;
                                if (jr4Var2.b != null) {
                                    if (vq2Var.c != 1) {
                                        vq2Var.f = jr4Var2;
                                        vq2Var.b();
                                    } else if (vq2Var.c()) {
                                        vq2Var.f = (jr4) vq2Var.e;
                                        vq2Var.b();
                                    } else {
                                        vq2Var.b();
                                    }
                                    c = 3;
                                } else {
                                    vq2Var.b();
                                }
                            }
                            c = 1;
                        }
                        c = 2;
                    } else if (jr4Var == null) {
                        vq2Var.b();
                        c = 1;
                    } else {
                        vq2Var.a = 2;
                        vq2Var.e = jr4Var;
                        vq2Var.c = 1;
                        c = 2;
                    }
                    vq2Var.b = iCodePointAt;
                    if (c == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                        if (iCharCount >= i2) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i2) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c == 3) {
                        if (!z && z(charSequence, i4, iCharCount, ((jr4) vq2Var.f).b)) {
                            break;
                        }
                        zN = tq2Var.n(charSequence, i4, iCharCount, ((jr4) vq2Var.f).b);
                        i5++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (vq2Var.a == 2 && ((jr4) vq2Var.e).b != null && ((vq2Var.c > 1 || vq2Var.c()) && i5 < i3 && zN && (z || !z(charSequence, i4, iCharCount, ((jr4) vq2Var.e).b)))) {
            tq2Var.n(charSequence, i4, iCharCount, ((jr4) vq2Var.e).b);
        }
        return tq2Var.b();
    }

    public void C(nx nxVar, int i, boolean z) {
        cx cxVar = (cx) this.X;
        Context context = (Context) this.V;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(nxVar.a.getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(nu5.a(nxVar.c)).array());
        byte[] bArr = nxVar.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i2 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i2 < i) {
                        break;
                    }
                    eba.c("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", nxVar);
                    return;
                }
            }
        }
        SQLiteDatabase sQLiteDatabaseG = ((r96) this.W).g();
        String str = nxVar.a;
        mu5 mu5Var = nxVar.c;
        Cursor cursorRawQuery = sQLiteDatabaseG.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(nu5.a(mu5Var))});
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(cxVar.a(mu5Var, jLongValue, i));
            Set set = ((dx) cxVar.b.get(mu5Var)).c;
            if (set.contains(ub6.U)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(ub6.W)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(ub6.V)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", nu5.a(mu5Var));
            byte[] bArr2 = nxVar.b;
            if (bArr2 != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr2, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {nxVar, Integer.valueOf(value), Long.valueOf(cxVar.a(mu5Var, jLongValue, i)), lValueOf, Integer.valueOf(i)};
            String strConcat = "TRuntime.".concat("JobInfoScheduler");
            if (Log.isLoggable(strConcat, 3)) {
                Log.d(strConcat, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    public void D(String str) {
        if (str != null) {
            this.V = str;
        } else {
            b66.d("Null backendName");
        }
    }

    public void E(am0 am0Var) {
        ((cm0) this.X).U.c = am0Var;
    }

    public void F(dc2 dc2Var) {
        ((cm0) this.X).U.a = dc2Var;
    }

    public void G(d64 d64Var) {
        ((cm0) this.X).U.b = d64Var;
    }

    public void H(long j) {
        ((cm0) this.X).U.d = j;
    }

    public void I() {
        synchronized (this) {
            ((AtomicInteger) this.V).decrementAndGet();
            if (((AtomicInteger) this.V).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    @Override // defpackage.py2
    public boolean a(jm6 jm6Var) {
        pg0 pg0Var = new pg0();
        yh1 yh1Var = new yh1();
        vi0 vi0Var = (vi0) this.V;
        v2 v2Var = new v2(((if0) vi0Var).U, 1);
        tj0 tj0Var = (tj0) this.X;
        zh0 zh0Var = new zh0(pg0Var, yh1Var, v2Var, tj0Var, new h18(), new h33(tj0Var.a()), vi0Var, null, null);
        lr2 lr2Var = lr2.U;
        return ((Boolean) t7a.f(gr2.U, new jn2(this, zh0Var.a(0, jm6Var, true, null, null, lr2Var, lr2Var), (rp1) null, 12))).booleanValue();
    }

    @Override // defpackage.wr2
    public /* bridge */ /* synthetic */ wr2 b(Class cls, w85 w85Var) {
        ((HashMap) this.V).put(cls, w85Var);
        ((HashMap) this.W).remove(cls);
        return this;
    }

    @Override // defpackage.g95
    public void c(Executor executor, f95 f95Var) {
        synchronized (((HashMap) this.W)) {
            boolean zIsEmpty = ((HashMap) this.W).isEmpty();
            ((HashMap) this.W).put(f95Var, executor);
            if (zIsEmpty) {
                faa.g().execute(new qe4(this, 1));
            } else {
                executor.execute(new kd(22, this, f95Var));
            }
        }
    }

    @Override // defpackage.yw6
    public void cancel() {
        switch (this.U) {
            case 8:
                ((yw6) this.V).cancel();
                break;
            default:
                ((fw2) this.X).c.cancel();
                break;
        }
    }

    @Override // defpackage.yw6
    public ft6 d() {
        switch (this.U) {
            case 8:
                return (i06) this.X;
            default:
                return (dw2) this.V;
        }
    }

    @Override // defpackage.yw6
    public ix6 e() {
        switch (this.U) {
            case 8:
                return (k06) this.W;
            default:
                return (ew2) this.W;
        }
    }

    @Override // defpackage.g95
    public void f(f95 f95Var) {
        synchronized (((HashMap) this.W)) {
            ((HashMap) this.W).remove(f95Var);
            if (((HashMap) this.W).isEmpty()) {
                faa.g().execute(new qe4(this, 0));
            }
        }
    }

    public void g(u64 u64Var, b04 b04Var) {
        i86 i86Var = (i86) this.V;
        i86 i86Var2 = (i86) this.W;
        i86 i86Var3 = (i86) this.X;
        int iOrdinal = b04Var.ordinal();
        if (iOrdinal == 0) {
            i86Var.d(u64Var);
            i86Var3.d(u64Var);
            return;
        }
        if (iOrdinal == 1) {
            i86Var2.d(u64Var);
            i86Var3.d(u64Var);
            return;
        }
        if (iOrdinal == 2) {
            if (u64Var.b0 != null) {
                i86Var3.d(u64Var);
                return;
            } else {
                i86Var.d(u64Var);
                return;
            }
        }
        if (iOrdinal != 3) {
            ev2.m();
        } else if (u64Var.b0 != null) {
            i86Var3.d(u64Var);
        } else {
            i86Var2.d(u64Var);
        }
    }

    @Override // defpackage.pn3
    public pu getKey() {
        return (pu) this.X;
    }

    @Override // defpackage.pn3
    public void h(Object obj, cn3 cn3Var) {
        jc1 jc1Var = (jc1) obj;
        jc1Var.getClass();
        cn3Var.getClass();
        hc1 hc1Var = new hc1(jc1Var.U, cn3Var, jc1Var.V);
        jc1Var.W.n(hc1Var);
        jc1Var.X = hc1Var.d;
        ArrayList arrayList = hc1Var.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            al3 al3Var = (al3) obj2;
            al3Var.getClass();
            al3Var.a.p(cn3Var, al3Var.b);
        }
    }

    public boolean i() {
        synchronized (this) {
            if (((AtomicBoolean) this.W).get()) {
                return false;
            }
            ((AtomicInteger) this.V).incrementAndGet();
            return true;
        }
    }

    public nx j() {
        String strConcat = ((String) this.V) == null ? " backendName" : "";
        if (((mu5) this.X) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new nx((String) this.V, (byte[]) this.W, (mu5) this.X);
        }
        ev2.r("Missing required properties:".concat(strConcat));
        return null;
    }

    public boolean k(u64 u64Var) {
        return !(u64Var.b0 == null) && (((gx6) ((i86) this.V).V).contains(u64Var) || ((gx6) ((i86) this.W).V).contains(u64Var));
    }

    public void m(Bundle bundle) {
        HashSet hashSet = (HashSet) this.W;
        String string = ((Context) this.X).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (pv3.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    p((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new ii1(e);
            }
        }
    }

    @Override // defpackage.bw6
    public float n(float f, float f2) {
        return 0.0f;
    }

    @Override // defpackage.pn3
    public Object o(z83 z83Var) {
        Object objC = ((x83) this.V).c();
        z83Var.n(objC);
        return new jc1((pu) this.X, objC, (z83) this.W);
    }

    public Object p(Class cls, HashSet hashSet) {
        Object objB;
        HashMap map = (HashMap) this.V;
        if (Trace.isEnabled()) {
            try {
                ln4.e(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                pv3 pv3Var = (pv3) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = pv3Var.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            p(cls2, hashSet);
                        }
                    }
                }
                objB = pv3Var.b((Context) this.X);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th2) {
                throw new ii1(th2);
            }
        }
        Trace.endSection();
        return objB;
    }

    public am0 q() {
        return ((cm0) this.X).U.c;
    }

    public kf4 r() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((lo8) this.X)) {
            try {
                kf4 kf4Var = (kf4) this.W;
                if (kf4Var != null && localeList == ((LocaleList) this.V)) {
                    return kf4Var;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(new jf4(localeList.get(i)));
                }
                kf4 kf4Var2 = new kf4(arrayList);
                this.V = localeList;
                this.W = kf4Var2;
                return kf4Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public dc2 s() {
        return ((cm0) this.X).U.a;
    }

    public String toString() {
        switch (this.U) {
            case 29:
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.V;
                int size = arrayList.size();
                qs4 qs4Var = null;
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    qs4 qs4Var2 = (qs4) obj;
                    if (qs4Var != null) {
                        sb.append(",");
                    }
                    sb.append(qs4Var2.toString());
                    qs4Var = qs4Var2;
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public d64 u() {
        return ((cm0) this.X).U.b;
    }

    public int v(us7 us7Var) {
        ArrayList arrayList = (ArrayList) this.V;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qs4 qs4Var = (qs4) obj;
            int i3 = qs4Var.d;
            gu4 gu4Var = qs4Var.a;
            int iA = gu4Var.a(us7Var);
            int iA2 = iA + 4;
            int iOrdinal = gu4Var.ordinal();
            int i4 = 4;
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    iA2 = ((i3 / 2) * 11) + iA2 + (i3 % 2 != 1 ? 0 : 6);
                } else if (iOrdinal == 4) {
                    iA2 += qs4Var.a() * 8;
                } else if (iOrdinal == 5) {
                    iA2 = iA + 12;
                } else if (iOrdinal == 6) {
                    iA2 += i3 * 13;
                }
            } else {
                int i5 = ((i3 / 3) * 10) + iA2;
                int i6 = i3 % 3;
                if (i6 != 1) {
                    i4 = i6 == 2 ? 7 : 0;
                }
                iA2 = i5 + i4;
            }
            i += iA2;
        }
        return i;
    }

    @Override // defpackage.je0
    public Object w(ie0 ie0Var) {
        rc rcVar = new rc(8, this);
        ke2 ke2VarC = faa.c();
        j56 j56Var = ie0Var.c;
        if (j56Var != null) {
            j56Var.a(rcVar, ke2VarC);
        }
        ((hi3) this.X).U.set(ie0Var);
        return "HandlerScheduledFuture-" + ((Callable) this.W).toString();
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009f  */
    @Override // defpackage.bw6
    public float x(float f) {
        Object objB;
        gb gbVar = (gb) this.V;
        float fM = gbVar.m();
        c92 c92VarG = gbVar.g();
        z83 z83Var = (z83) this.W;
        ea eaVar = (ea) this.X;
        if (Float.isNaN(fM)) {
            ev2.o("The offset provided to computeTarget must not be NaN.");
            return 0.0f;
        }
        boolean z = Math.abs(f) > 0.0f;
        boolean z2 = z && f > 0.0f;
        if (!z) {
            objB = c92VarG.a(fM);
            objB.getClass();
        } else if (Math.abs(f) >= Math.abs(((Number) eaVar.c()).floatValue())) {
            objB = c92VarG.b(fM, z2);
            objB.getClass();
        } else {
            objB = c92VarG.b(fM, false);
            objB.getClass();
            float f2 = c92VarG.f(objB);
            Object objB2 = c92VarG.b(fM, true);
            objB2.getClass();
            float f3 = c92VarG.f(objB2);
            float fAbs = Math.abs(((Number) z83Var.n(Float.valueOf(Math.abs(f2 - f3)))).floatValue());
            if (!z2) {
                f2 = f3;
            }
            boolean z3 = Math.abs(f2 - fM) >= fAbs;
            if (z3) {
                if (z2) {
                    objB = objB2;
                }
            } else {
                if (z3) {
                    ev2.m();
                    return 0.0f;
                }
                if (!z2) {
                    objB = objB2;
                }
            }
        }
        if (!((Boolean) ((z83) gbVar.b).n(objB)).booleanValue()) {
            objB = ((ji5) gbVar.e).getValue();
        }
        return gbVar.g().f(objB) - fM;
    }

    public long y() {
        return ((cm0) this.X).U.d;
    }

    public boolean z(CharSequence charSequence, int i, int i2, vj7 vj7Var) {
        if ((vj7Var.c & 3) == 0) {
            i92 i92Var = (i92) this.X;
            hr4 hr4VarB = vj7Var.b();
            int iA = hr4VarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) hr4VarB.X).getShort(iA + hr4VarB.U);
            }
            i92Var.getClass();
            ThreadLocal threadLocal = i92.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean zHasGlyph = i92Var.a.hasGlyph(sb.toString());
            int i3 = vj7Var.c & 4;
            vj7Var.c = zHasGlyph ? i3 | 2 : i3 | 1;
        }
        return (vj7Var.c & 3) == 2;
    }

    public /* synthetic */ ic1(int i, boolean z) {
        this.U = i;
    }

    public ic1(int i) {
        this.U = i;
        int i2 = 24;
        switch (i) {
            case 5:
                this.X = new lo8(i2);
                break;
            case 6:
                this.V = new ij4(16);
                long[] jArr = rb6.a;
                this.W = new hy4();
                this.X = new lo8(i2);
                break;
            case 17:
                this.V = new i86(22);
                this.W = new i86(22);
                this.X = new i86(22);
                break;
            case 20:
                this.V = new hy4();
                break;
            case 25:
                this.V = new ox4();
                this.W = new HashMap();
                break;
            default:
                this.V = new HashMap();
                this.W = new HashMap();
                this.X = b0;
                break;
        }
    }

    public ic1(List list) {
        this.U = 27;
        this.X = list;
        this.V = new ArrayList(list.size());
        this.W = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            ((ArrayList) this.V).add(new cp6((List) ((dm4) list.get(i)).b.b));
            ((ArrayList) this.W).add(((dm4) list.get(i)).c.e());
        }
    }

    public ic1(Drawable.Callback callback, Map map) {
        this.U = 2;
        if (TextUtils.isEmpty(null)) {
            this.W = null;
            this.X = map;
            if (!(callback instanceof View)) {
                this.V = null;
                return;
            } else {
                this.V = ((View) callback).getContext().getApplicationContext();
                return;
            }
        }
        throw null;
    }

    public ic1(yw6 yw6Var) {
        this.U = 8;
        this.V = yw6Var;
        this.W = f79.h(yw6Var.e());
        ft6 ft6VarD = yw6Var.d();
        ft6VarD.getClass();
        this.X = new i06(ft6VarD);
    }

    public ic1(pc pcVar) {
        this.U = 14;
        this.V = new AtomicInteger(0);
        this.W = new AtomicBoolean(false);
        this.X = new AtomicBoolean(false);
    }

    public ic1(View view) {
        this.U = 23;
        this.V = view;
        this.W = u8a.d(ya4.V, new nz2(10, this));
        zm4 zm4Var = new zm4();
        zm4Var.U = new e26(view);
        this.X = zm4Var;
    }

    public ic1(String str, x83 x83Var, z83 z83Var) {
        sj7 sj7VarD;
        this.U = 0;
        x83Var.getClass();
        this.V = x83Var;
        this.W = z83Var;
        pb1 pb1VarA = m26.a(jc1.class);
        try {
            s34 s34Var = s34.c;
            pb1 pb1VarA2 = m26.a(ic1.class);
            m26.a.getClass();
            rj7 rj7Var = new rj7(pb1VarA2);
            m26.b(rj7Var, m26.c(Object.class));
            List list = Collections.EMPTY_LIST;
            list.getClass();
            sj7VarD = m26.d(jc1.class, c7a.b(new sj7(rj7Var, list, 0)));
        } catch (Throwable unused) {
            sj7VarD = null;
        }
        this.X = new pu(str, new pj7(pb1VarA, false, sj7VarD));
    }

    public ic1(cm0 cm0Var) {
        this.U = 9;
        this.X = cm0Var;
        this.V = new i36(12, this);
    }

    public ic1(Runnable runnable) {
        this.U = 28;
        this.W = new CopyOnWriteArrayList();
        this.X = new HashMap();
        this.V = runnable;
    }

    public ic1(Context context) {
        this.U = 1;
        this.X = context.getApplicationContext();
        this.W = new HashSet();
        this.V = new HashMap();
    }

    public ic1(gh5 gh5Var, ro3 ro3Var, i92 i92Var, Set set) {
        this.U = 18;
        this.V = ro3Var;
        this.W = gh5Var;
        this.X = i92Var;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            B(str, 0, str.length(), 1, true, new nn1(str, 1));
        }
    }

    public ic1(fw2 fw2Var) {
        this.U = 19;
        this.X = fw2Var;
        hw2 hw2Var = fw2Var.c;
        this.V = new dw2(fw2Var, hw2Var.f().d(), -1L, true);
        this.W = new ew2(fw2Var, hw2Var.f().e(), -1L, true);
    }

    public ic1(hi3 hi3Var, Handler handler, Callable callable) {
        this.U = 22;
        this.X = hi3Var;
        this.V = handler;
        this.W = callable;
    }

    public /* synthetic */ ic1(int i, Object obj, Object obj2, Object obj3) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }

    public ic1(yu1 yu1Var, uu1 uu1Var) {
        this.U = 16;
        this.V = yu1Var;
        this.W = uu1Var;
    }

    public ic1(fy6 fy6Var, yp2 yp2Var, da0 da0Var) {
        this.U = 10;
        fy6Var.getClass();
        yp2Var.getClass();
        da0Var.getClass();
        this.V = fy6Var;
        this.W = yp2Var;
        this.X = da0Var;
    }
}
