package defpackage;

import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class px7 extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public int Z;
    public final /* synthetic */ rx7 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ px7(rx7 rx7Var, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = rx7Var;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        gr1 gr1Var = (gr1) obj;
        rp1 rp1Var = (rp1) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((px7) v(rp1Var, gr1Var)).x(mm7Var);
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        rx7 rx7Var = this.a0;
        switch (i) {
            case 0:
                return new px7(rx7Var, rp1Var, 0);
            default:
                return new px7(rx7Var, rp1Var, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        Object g66Var;
        Object g66Var2;
        Object g66Var3;
        Object g66Var4;
        Drawable drawableLoadIcon;
        int i = this.Y;
        rx7 rx7Var = this.a0;
        hr1 hr1Var = hr1.U;
        boolean z = true;
        mm7 mm7Var = mm7.a;
        ApplicationInfo applicationInfo = null;
        switch (i) {
            case 0:
                int i2 = this.Z;
                if (i2 == 0) {
                    fy9.e(obj);
                    g23 g23Var = rx7Var.l;
                    ef efVar = new ef(13, rx7Var);
                    this.Z = 1;
                    if (g23Var.a(efVar, this) == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i2 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
            default:
                int i3 = this.Z;
                if (i3 == 0) {
                    fy9.e(obj);
                    tx7 tx7Var = rx7Var.c;
                    this.Z = 1;
                    Context context = tx7Var.a;
                    PackageManager packageManager = context.getPackageManager();
                    tz6 tz6Var = tx7Var.d;
                    List<AppWidgetProviderInfo> installedProviders = tx7Var.b.getInstalledProviders();
                    installedProviders.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj2 : installedProviders) {
                        String packageName = ((AppWidgetProviderInfo) obj2).provider.getPackageName();
                        Object arrayList = linkedHashMap.get(packageName);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(packageName, arrayList);
                        }
                        ((List) arrayList).add(obj2);
                    }
                    ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        Object key = entry.getKey();
                        key.getClass();
                        String str = (String) key;
                        List<AppWidgetProviderInfo> list = (List) entry.getValue();
                        int i4 = 0;
                        try {
                            g66Var = packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 0)).toString();
                        } catch (Throwable th) {
                            g66Var = new g66(th);
                        }
                        if (g66Var instanceof g66) {
                            g66Var = str;
                        }
                        String str2 = (String) g66Var;
                        try {
                            g66Var2 = packageManager.getApplicationIcon(str);
                        } catch (Throwable th2) {
                            g66Var2 = new g66(th2);
                        }
                        if (g66Var2 instanceof g66) {
                            g66Var2 = applicationInfo;
                        }
                        Drawable drawable = (Drawable) g66Var2;
                        ArrayList arrayList3 = new ArrayList(ye1.r(list, 10));
                        for (AppWidgetProviderInfo appWidgetProviderInfo : list) {
                            appWidgetProviderInfo.getClass();
                            ch5 ch5VarE = ki9.e(appWidgetProviderInfo, context);
                            boolean z2 = z;
                            int iIntValue = ((Number) ch5VarE.U).intValue();
                            int iIntValue2 = ((Number) ch5VarE.V).intValue();
                            ch5 ch5VarG = ki9.g(appWidgetProviderInfo, context);
                            int iIntValue3 = ((Number) ch5VarG.U).intValue();
                            int iIntValue4 = ((Number) ch5VarG.V).intValue();
                            ch5 ch5VarF = ki9.f(appWidgetProviderInfo, context);
                            int iIntValue5 = ((Number) ch5VarF.U).intValue();
                            int iIntValue6 = ((Number) ch5VarF.V).intValue();
                            try {
                                if (appWidgetProviderInfo.previewImage != 0) {
                                    drawableLoadIcon = appWidgetProviderInfo.loadPreviewImage(context, i4);
                                    if (drawableLoadIcon == null) {
                                        drawableLoadIcon = packageManager.getDrawable(str, appWidgetProviderInfo.previewImage, applicationInfo);
                                    }
                                } else {
                                    drawableLoadIcon = appWidgetProviderInfo.loadIcon(context, context.getResources().getDisplayMetrics().densityDpi);
                                }
                                if (drawableLoadIcon == null) {
                                    drawableLoadIcon = packageManager.getApplicationIcon(str);
                                    drawableLoadIcon.getClass();
                                }
                                Drawable drawableMutate = drawableLoadIcon.mutate();
                                Integer num = new Integer(drawableMutate.getIntrinsicWidth());
                                if (num.intValue() <= 0) {
                                    num = null;
                                }
                                int iIntValue7 = num != null ? num.intValue() : 400;
                                try {
                                    Integer num2 = new Integer(drawableMutate.getIntrinsicHeight());
                                    if (num2.intValue() <= 0) {
                                        num2 = null;
                                    }
                                    int iIntValue8 = num2 != null ? num2.intValue() : 240;
                                    i4 = 0;
                                    drawableMutate.setBounds(0, 0, iIntValue7, iIntValue8);
                                    g66Var3 = drawableMutate;
                                } catch (Throwable th3) {
                                    th = th3;
                                    i4 = 0;
                                    g66Var3 = new g66(th);
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                            boolean z3 = g66Var3 instanceof g66;
                            Object obj3 = g66Var3;
                            if (z3) {
                                obj3 = null;
                            }
                            Drawable drawable2 = (Drawable) obj3;
                            try {
                                g66Var4 = appWidgetProviderInfo.loadLabel(packageManager).toString();
                            } catch (Throwable th5) {
                                g66Var4 = new g66(th5);
                            }
                            if (g66Var4 instanceof g66) {
                                g66Var4 = null;
                            }
                            String str3 = (String) g66Var4;
                            ArrayList arrayList4 = arrayList3;
                            boolean z4 = (appWidgetProviderInfo.resizeMode & 1) != 0 ? z2 : i4;
                            boolean zB = ki9.b(appWidgetProviderInfo);
                            boolean z5 = appWidgetProviderInfo.configure != null ? z2 : i4;
                            ComponentName componentName = appWidgetProviderInfo.provider;
                            componentName.getClass();
                            arrayList4.add(new ex7(str2, str3, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue5, iIntValue6, z4, zB, drawable, drawable2, z5, componentName, appWidgetProviderInfo.configure));
                            arrayList3 = arrayList4;
                            z = z2;
                            applicationInfo = null;
                            break;
                        }
                        arrayList2.add(new sx7(str, str2, drawable, arrayList3));
                        z = z;
                        applicationInfo = null;
                        break;
                    }
                    List listG0 = df1.g0(arrayList2, new x06(9));
                    tz6Var.getClass();
                    tz6Var.l(null, listG0);
                    if (mm7Var == hr1Var) {
                        return hr1Var;
                    }
                } else {
                    if (i3 != 1) {
                        ev2.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fy9.e(obj);
                }
                return mm7Var;
        }
    }
}
