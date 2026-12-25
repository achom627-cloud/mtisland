package defpackage;

import android.app.RemoteAction;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.LocaleList;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class hm5 {
    public final xq1 a;
    public final Context b;
    public final yj6 c;
    public final kf4 d;
    public TextClassifier f;
    public final ez4 e = new ez4();
    public final ji5 g = a5a.k(null);
    public final Object h = new Object();

    public hm5(xq1 xq1Var, Context context, yj6 yj6Var, kf4 kf4Var) {
        this.a = xq1Var;
        this.b = context;
        this.c = yj6Var;
        this.d = kf4Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final Object a(hm5 hm5Var, CharSequence charSequence, long j, TextClassifier textClassifier, sp1 sp1Var) throws Throwable {
        fm5 fm5Var;
        long j2;
        CharSequence charSequence2;
        TextClassifier textClassifier2;
        ez4 ez4Var;
        Object obj;
        Object obj2;
        l97 l97VarB;
        Object obj3;
        cz4 cz4Var;
        ez4 ez4Var2 = hm5Var.e;
        ji5 ji5Var = hm5Var.g;
        if (sp1Var instanceof fm5) {
            fm5Var = (fm5) sp1Var;
            int i = fm5Var.d0;
            if ((i & Integer.MIN_VALUE) != 0) {
                fm5Var.d0 = i - Integer.MIN_VALUE;
            } else {
                fm5Var = new fm5(hm5Var, sp1Var);
            }
        } else {
            fm5Var = new fm5(hm5Var, sp1Var);
        }
        Object obj4 = fm5Var.b0;
        int i2 = fm5Var.d0;
        mm7 mm7Var = mm7.a;
        hr1 hr1Var = hr1.U;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        j2 = fm5Var.a0;
                        ez4 ez4Var3 = fm5Var.Z;
                        textClassifier2 = (TextClassifier) fm5Var.Y;
                        charSequence2 = (CharSequence) fm5Var.X;
                        fy9.e(obj4);
                        ez4Var = ez4Var3;
                    } else {
                        if (i2 != 2) {
                            ev2.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        cz4 cz4Var2 = (cz4) fm5Var.Y;
                        l97VarB = (l97) fm5Var.X;
                        fy9.e(obj4);
                        obj3 = null;
                        cz4Var = cz4Var2;
                    }
                    ji5Var.setValue(l97VarB);
                    return mm7Var;
                }
                fy9.e(obj4);
                fm5Var.X = charSequence;
                fm5Var.Y = textClassifier;
                fm5Var.Z = ez4Var2;
                j2 = j;
                fm5Var.a0 = j2;
                fm5Var.d0 = 1;
                if (ez4Var2.h(fm5Var) == hr1Var) {
                    return hr1Var;
                }
                charSequence2 = charSequence;
                textClassifier2 = textClassifier;
                ez4Var = ez4Var2;
                ji5Var.setValue(l97VarB);
                return mm7Var;
            } finally {
                cz4Var.g(obj3);
            }
            l97 l97Var = (l97) ji5Var.getValue();
            if (l97Var != null) {
                try {
                    i07 i07Var = im5.a;
                    if (ad7.b(j2, l97Var.b) && oz3.d(charSequence2, l97Var.a)) {
                        ez4Var.g(null);
                        return mm7Var;
                    }
                    obj2 = null;
                } catch (Throwable th) {
                    th = th;
                    obj = null;
                    ez4Var.g(obj);
                    throw th;
                }
            } else {
                obj2 = null;
            }
            ez4Var.g(obj2);
            l97VarB = hm5Var.b(charSequence2, j2, textClassifier2.classifyText(new TextClassification.Request.Builder(charSequence2, ad7.f(j2), ad7.e(j2)).setDefaultLocales(hm5Var.c()).build()));
            fm5Var.X = l97VarB;
            fm5Var.Y = ez4Var2;
            obj3 = null;
            fm5Var.Z = null;
            fm5Var.d0 = 2;
            Object objH = ez4Var2.h(fm5Var);
            cz4Var = ez4Var2;
            if (objH == hr1Var) {
                return hr1Var;
            }
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
    }

    public final l97 b(CharSequence charSequence, long j, TextClassification textClassification) {
        Icon icon;
        int size = textClassification.getActions().size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            RemoteAction remoteAction = textClassification.getActions().get(i);
            RemoteAction remoteAction2 = remoteAction;
            Drawable drawableLoadDrawable = null;
            if (i != 0 && !remoteAction2.shouldShowIcon()) {
                remoteAction = null;
            }
            RemoteAction remoteAction3 = remoteAction;
            if (remoteAction3 != null && (icon = remoteAction3.getIcon()) != null) {
                drawableLoadDrawable = icon.loadDrawable(this.b);
            }
            arrayList.add(drawableLoadDrawable);
        }
        return new l97(charSequence, j, textClassification, arrayList);
    }

    public final LocaleList c() {
        kf4 kf4Var = this.d;
        if (kf4Var == null) {
            return new LocaleList(((jf4) am5.a.r().U.get(0)).a);
        }
        ArrayList arrayList = new ArrayList(ye1.r(kf4Var, 10));
        Iterator it = kf4Var.U.iterator();
        while (it.hasNext()) {
            arrayList.add(((jf4) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
