package defpackage;

import android.R;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ts8 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;

    public ts8(int i, byte b) {
        this.a = i;
        switch (i) {
            case 6:
                this.b = 255;
                this.c = null;
                break;
            case 10:
                this.c = new LinkedHashMap();
                break;
            default:
                this.b = 1;
                this.c = Collections.singletonList(null);
                break;
        }
    }

    public static void e(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = oz3.e(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e) {
            Log.w("SupportSQLite", "delete failed: ", e);
        }
    }

    public void a(long j) {
        if (c(j)) {
            return;
        }
        int i = this.b;
        long[] jArrCopyOf = (long[]) this.c;
        if (i >= jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(i + 1, jArrCopyOf.length * 2));
            this.c = jArrCopyOf;
        }
        jArrCopyOf[i] = j;
        if (i >= this.b) {
            this.b = i + 1;
        }
    }

    public void b() {
        int i = this.b;
        this.b = i + 1;
        if (i >= 10) {
            this.b = 0;
            Iterator it = ((LinkedHashMap) this.c).values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = (ArrayList) it.next();
                if (arrayList.size() <= 1) {
                    j16 j16Var = (j16) df1.H(arrayList);
                    if ((j16Var != null ? (lr3) j16Var.a.get() : null) == null) {
                        it.remove();
                    }
                } else {
                    int size = arrayList.size();
                    int i2 = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        int i4 = i3 - i2;
                        if (((j16) arrayList.get(i4)).a.get() == null) {
                            arrayList.remove(i4);
                            i2++;
                        }
                    }
                    if (arrayList.isEmpty()) {
                        it.remove();
                    }
                }
            }
        }
    }

    public boolean c(long j) {
        int i = this.b;
        for (int i2 = 0; i2 < i; i2++) {
            if (((long[]) this.c)[i2] == j) {
                return true;
            }
        }
        return false;
    }

    public c9 d() {
        y8 y8Var = (y8) this.c;
        c9 c9Var = new c9(y8Var.a, this.b);
        View view = y8Var.e;
        b9 b9Var = c9Var.a0;
        if (view != null) {
            b9Var.n = view;
        } else {
            CharSequence charSequence = y8Var.d;
            if (charSequence != null) {
                b9Var.d = charSequence;
                TextView textView = b9Var.l;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = y8Var.c;
            if (drawable != null) {
                b9Var.j = drawable;
                ImageView imageView = b9Var.k;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    b9Var.k.setImageDrawable(drawable);
                }
            }
        }
        if (y8Var.g != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) y8Var.b.inflate(b9Var.r, (ViewGroup) null);
            int i = y8Var.i ? b9Var.s : b9Var.t;
            ListAdapter a9Var = y8Var.g;
            if (a9Var == null) {
                a9Var = new a9(y8Var.a, i, R.id.text1, null);
            }
            b9Var.o = a9Var;
            b9Var.p = y8Var.j;
            if (y8Var.h != null) {
                alertController$RecycleListView.setOnItemClickListener(new x8(y8Var, b9Var));
            }
            if (y8Var.i) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            b9Var.e = alertController$RecycleListView;
        }
        c9Var.setCancelable(true);
        c9Var.setCanceledOnTouchOutside(true);
        c9Var.setOnCancelListener(null);
        c9Var.setOnDismissListener(null);
        xp4 xp4Var = y8Var.f;
        if (xp4Var != null) {
            c9Var.setOnKeyListener(xp4Var);
        }
        return c9Var;
    }

    public void f(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.c;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            this.c = Arrays.copyOf(cArr, i3);
        }
    }

    public boolean g() {
        return ((gk2) this.c) != null;
    }

    public void h(int i, eu euVar) {
        while (true) {
            int i2 = i >> 1;
            if (i2 == 0) {
                break;
            }
            eu euVar2 = ((eu[]) this.c)[i2];
            euVar2.getClass();
            if (oz3.f(0L, euVar.g - euVar2.g) <= 0) {
                break;
            }
            euVar2.f = i;
            ((eu[]) this.c)[i] = euVar2;
            i = i2;
        }
        ((eu[]) this.c)[i] = euVar;
        euVar.f = i;
    }

    public void i(n83 n83Var, int i, int i2) {
        ((kz2) this.c).d(new h47(n83Var), i, i2);
    }

    public void j() {
        i91 i91Var = i91.c;
        char[] cArr = (char[]) this.c;
        i91Var.getClass();
        cArr.getClass();
        synchronized (i91Var) {
            int i = i91Var.b;
            if (cArr.length + i < zs.a) {
                i91Var.b = i + cArr.length;
                i91Var.a.addLast(cArr);
            }
        }
    }

    public void k(long j) {
        int i = this.b;
        int i2 = 0;
        while (i2 < i) {
            if (j == ((long[]) this.c)[i2]) {
                int i3 = this.b - 1;
                while (i2 < i3) {
                    long[] jArr = (long[]) this.c;
                    int i4 = i2 + 1;
                    jArr[i2] = jArr[i4];
                    i2 = i4;
                }
                this.b--;
                return;
            }
            i2++;
        }
    }

    public void l(eu euVar) {
        eu euVar2;
        int i = euVar.f;
        if (i == -1) {
            ev2.o("Failed requirement.");
            return;
        }
        int i2 = this.b;
        eu euVar3 = ((eu[]) this.c)[i2];
        euVar3.getClass();
        euVar.f = -1;
        ((eu[]) this.c)[i2] = null;
        this.b = i2 - 1;
        if (euVar == euVar3) {
            return;
        }
        int iF = oz3.f(0L, euVar3.g - euVar.g);
        if (iF == 0) {
            ((eu[]) this.c)[i] = euVar3;
            euVar3.f = i;
            return;
        }
        if (iF >= 0) {
            h(i, euVar3);
            return;
        }
        while (true) {
            int i3 = i << 1;
            int i4 = i3 + 1;
            int i5 = this.b;
            if (i4 > i5) {
                if (i3 > i5) {
                    break;
                }
                euVar2 = ((eu[]) this.c)[i3];
                euVar2.getClass();
            } else {
                euVar2 = ((eu[]) this.c)[i3];
                euVar2.getClass();
                eu euVar4 = ((eu[]) this.c)[i4];
                euVar4.getClass();
                if (oz3.f(0L, euVar4.g - euVar2.g) >= 0) {
                    euVar2 = euVar4;
                }
            }
            if (oz3.f(0L, euVar2.g - euVar3.g) <= 0) {
                break;
            }
            int i6 = euVar2.f;
            euVar2.f = i;
            ((eu[]) this.c)[i] = euVar2;
            i = i6;
        }
        ((eu[]) this.c)[i] = euVar3;
        euVar3.f = i;
    }

    public void m(rp4 rp4Var, lr3 lr3Var, Map map, long j) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.c;
        Object arrayList = linkedHashMap.get(rp4Var);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(rp4Var, arrayList);
        }
        ArrayList arrayList2 = (ArrayList) arrayList;
        j16 j16Var = new j16(new WeakReference(lr3Var), map, j);
        if (arrayList2.isEmpty()) {
            arrayList2.add(j16Var);
        } else {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                j16 j16Var2 = (j16) arrayList2.get(i);
                if (j >= j16Var2.c) {
                    if (j16Var2.a.get() == lr3Var) {
                        arrayList2.set(i, j16Var);
                        break;
                    } else {
                        arrayList2.add(i, j16Var);
                        break;
                    }
                }
            }
        }
        b();
    }

    public void n(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        f(this.b, length);
        str.getChars(0, str.length(), (char[]) this.c, this.b);
        this.b += length;
    }

    public String o(tr9 tr9Var) {
        String str;
        cu8 cu8Var = (cu8) this.c;
        int i = this.b;
        try {
            if (cu8Var.F == null) {
                throw null;
            }
            xm8 xm8Var = cu8Var.F;
            String packageName = cu8Var.D.getPackageName();
            if (i == 2) {
                str = "LAUNCH_BILLING_FLOW";
            } else if (i == 3) {
                str = "ACKNOWLEDGE_PURCHASE";
            } else if (i == 4) {
                str = "CONSUME_ASYNC";
            } else if (i != 5) {
                str = i != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION";
            } else {
                str = "IS_FEATURE_SUPPORTED";
            }
            rt8 rt8Var = new rt8(tr9Var);
            dl8 dl8Var = (dl8) xm8Var;
            Parcel parcelG = dl8Var.g();
            parcelG.writeString(packageName);
            parcelG.writeString(str);
            int i2 = tj8.a;
            parcelG.writeStrongBinder(rt8Var);
            try {
                dl8Var.e.transact(1, parcelG, null, 1);
                return "billingOverrideService.getBillingOverride";
            } finally {
                parcelG.recycle();
            }
        } catch (Exception e) {
            cu8Var.N(95, 28, pu8.s);
            uq8.i("BillingClientTesting", "An error occurred while retrieving billing override.", e);
            tr9Var.a(0);
            return "billingOverrideService.getBillingOverride";
        }
    }

    public String toString() {
        switch (this.a) {
            case 5:
                return new String((char[]) this.c, 0, this.b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ts8(Object obj, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }

    public ts8(nm1 nm1Var, int i) {
        this.a = 15;
        ni9.e(nm1Var);
        this.c = nm1Var;
        this.b = i;
    }

    public ts8(int i, int i2) {
        this.a = i2;
        switch (i2) {
            case 11:
                this.b = i;
                break;
            default:
                this.c = new byte[i];
                this.b = 0;
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ts8(kz2 kz2Var, int i) {
        this(i, 11);
        this.a = 11;
        this.c = kz2Var;
    }

    public ts8(int i, fy4[] fy4VarArr) {
        this.a = 14;
        this.b = i;
        this.c = fy4VarArr;
    }

    public ts8(Context context) {
        this.a = 1;
        int iJ = c9.j(context, 0);
        this.c = new y8(new ContextThemeWrapper(context, c9.j(context, iJ)));
        this.b = iJ;
    }

    public /* synthetic */ ts8(char c, int i) {
        this.a = i;
    }

    public ts8(int i, ArrayList arrayList) {
        this.a = i;
        switch (i) {
            case 12:
                this.c = arrayList;
                break;
            default:
                this.b = 0;
                this.c = arrayList;
                break;
        }
    }
}
