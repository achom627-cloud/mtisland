package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class h05 {
    public static final p26 m = new p26("^[a-zA-Z]+[+\\w\\-.]*:");
    public static final p26 n = new p26("\\{(.+?)\\}");
    public static final p26 o = new p26("http[s]?://");
    public static final p26 p = new p26(".*");
    public static final p26 q = new p26("([^/]*?|)");
    public static final p26 r = new p26("^[^?#]+\\?([^#]*).*");
    public final String a;
    public final ArrayList b;
    public final String c;
    public final g77 d;
    public final g77 e;
    public final m74 f;
    public boolean g;
    public final m74 h;
    public final m74 i;
    public final m74 j;
    public final g77 k;
    public final boolean l;

    public h05(String str) {
        this.a = str;
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        boolean z = false;
        z = false;
        final int i = z ? 1 : 0;
        this.d = new g77(new x83(this) { // from class: e05
            public final /* synthetic */ h05 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                List list;
                int i2 = i;
                h05 h05Var = this.V;
                switch (i2) {
                    case 0:
                        String str2 = h05Var.c;
                        if (str2 != null) {
                            return new p26(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(h05.r.c(h05Var.a));
                    case 2:
                        String str3 = h05Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) h05Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    ev2.g(j33.o("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) df1.H(queryParameters);
                                if (str5 == null) {
                                    h05Var.g = true;
                                    str5 = str4;
                                }
                                p26 p26Var = h05.n;
                                p26Var.getClass();
                                str5.getClass();
                                Matcher matcher = p26Var.U.matcher(str5);
                                matcher.getClass();
                                g05 g05Var = new g05();
                                int i3 = 0;
                                for (hm4 hm4VarA = hw9.a(matcher, 0, str5); hm4VarA != null; hm4VarA = hm4VarA.c()) {
                                    em4 em4VarC = hm4VarA.c.c(1);
                                    em4VarC.getClass();
                                    g05Var.b.add(em4VarC.a);
                                    if (hm4VarA.b().U > i3) {
                                        String strQuote = Pattern.quote(str5.substring(i3, hm4VarA.b().U));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i3 = hm4VarA.b().V + 1;
                                }
                                if (i3 < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i3));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                g05Var.a = h05.h(sb.toString());
                                linkedHashMap.put(str4, g05Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = h05Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        h05.a(fragment, arrayList2, sb2);
                        return new ch5(arrayList2, sb2.toString());
                    case 4:
                        ch5 ch5Var = (ch5) h05Var.h.getValue();
                        return (ch5Var == null || (list = (List) ch5Var.U) == null) ? new ArrayList() : list;
                    case 5:
                        ch5 ch5Var2 = (ch5) h05Var.h.getValue();
                        if (ch5Var2 != null) {
                            return (String) ch5Var2.V;
                        }
                        return null;
                    case 6:
                        String str7 = (String) h05Var.j.getValue();
                        if (str7 != null) {
                            return new p26(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final int i2 = 1;
        this.e = new g77(new x83(this) { // from class: e05
            public final /* synthetic */ h05 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                List list;
                int i3 = i2;
                h05 h05Var = this.V;
                switch (i3) {
                    case 0:
                        String str2 = h05Var.c;
                        if (str2 != null) {
                            return new p26(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(h05.r.c(h05Var.a));
                    case 2:
                        String str3 = h05Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) h05Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    ev2.g(j33.o("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) df1.H(queryParameters);
                                if (str5 == null) {
                                    h05Var.g = true;
                                    str5 = str4;
                                }
                                p26 p26Var = h05.n;
                                p26Var.getClass();
                                str5.getClass();
                                Matcher matcher = p26Var.U.matcher(str5);
                                matcher.getClass();
                                g05 g05Var = new g05();
                                int i4 = 0;
                                for (hm4 hm4VarA = hw9.a(matcher, 0, str5); hm4VarA != null; hm4VarA = hm4VarA.c()) {
                                    em4 em4VarC = hm4VarA.c.c(1);
                                    em4VarC.getClass();
                                    g05Var.b.add(em4VarC.a);
                                    if (hm4VarA.b().U > i4) {
                                        String strQuote = Pattern.quote(str5.substring(i4, hm4VarA.b().U));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i4 = hm4VarA.b().V + 1;
                                }
                                if (i4 < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i4));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                g05Var.a = h05.h(sb.toString());
                                linkedHashMap.put(str4, g05Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = h05Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        h05.a(fragment, arrayList2, sb2);
                        return new ch5(arrayList2, sb2.toString());
                    case 4:
                        ch5 ch5Var = (ch5) h05Var.h.getValue();
                        return (ch5Var == null || (list = (List) ch5Var.U) == null) ? new ArrayList() : list;
                    case 5:
                        ch5 ch5Var2 = (ch5) h05Var.h.getValue();
                        if (ch5Var2 != null) {
                            return (String) ch5Var2.V;
                        }
                        return null;
                    case 6:
                        String str7 = (String) h05Var.j.getValue();
                        if (str7 != null) {
                            return new p26(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final int i3 = 2;
        x83 x83Var = new x83(this) { // from class: e05
            public final /* synthetic */ h05 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                List list;
                int i4 = i3;
                h05 h05Var = this.V;
                switch (i4) {
                    case 0:
                        String str2 = h05Var.c;
                        if (str2 != null) {
                            return new p26(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(h05.r.c(h05Var.a));
                    case 2:
                        String str3 = h05Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) h05Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    ev2.g(j33.o("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) df1.H(queryParameters);
                                if (str5 == null) {
                                    h05Var.g = true;
                                    str5 = str4;
                                }
                                p26 p26Var = h05.n;
                                p26Var.getClass();
                                str5.getClass();
                                Matcher matcher = p26Var.U.matcher(str5);
                                matcher.getClass();
                                g05 g05Var = new g05();
                                int i5 = 0;
                                for (hm4 hm4VarA = hw9.a(matcher, 0, str5); hm4VarA != null; hm4VarA = hm4VarA.c()) {
                                    em4 em4VarC = hm4VarA.c.c(1);
                                    em4VarC.getClass();
                                    g05Var.b.add(em4VarC.a);
                                    if (hm4VarA.b().U > i5) {
                                        String strQuote = Pattern.quote(str5.substring(i5, hm4VarA.b().U));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i5 = hm4VarA.b().V + 1;
                                }
                                if (i5 < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i5));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                g05Var.a = h05.h(sb.toString());
                                linkedHashMap.put(str4, g05Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = h05Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        h05.a(fragment, arrayList2, sb2);
                        return new ch5(arrayList2, sb2.toString());
                    case 4:
                        ch5 ch5Var = (ch5) h05Var.h.getValue();
                        return (ch5Var == null || (list = (List) ch5Var.U) == null) ? new ArrayList() : list;
                    case 5:
                        ch5 ch5Var2 = (ch5) h05Var.h.getValue();
                        if (ch5Var2 != null) {
                            return (String) ch5Var2.V;
                        }
                        return null;
                    case 6:
                        String str7 = (String) h05Var.j.getValue();
                        if (str7 != null) {
                            return new p26(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        };
        ya4 ya4Var = ya4.V;
        this.f = u8a.d(ya4Var, x83Var);
        final int i4 = 3;
        this.h = u8a.d(ya4Var, new x83(this) { // from class: e05
            public final /* synthetic */ h05 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                List list;
                int i5 = i4;
                h05 h05Var = this.V;
                switch (i5) {
                    case 0:
                        String str2 = h05Var.c;
                        if (str2 != null) {
                            return new p26(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(h05.r.c(h05Var.a));
                    case 2:
                        String str3 = h05Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) h05Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    ev2.g(j33.o("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) df1.H(queryParameters);
                                if (str5 == null) {
                                    h05Var.g = true;
                                    str5 = str4;
                                }
                                p26 p26Var = h05.n;
                                p26Var.getClass();
                                str5.getClass();
                                Matcher matcher = p26Var.U.matcher(str5);
                                matcher.getClass();
                                g05 g05Var = new g05();
                                int i6 = 0;
                                for (hm4 hm4VarA = hw9.a(matcher, 0, str5); hm4VarA != null; hm4VarA = hm4VarA.c()) {
                                    em4 em4VarC = hm4VarA.c.c(1);
                                    em4VarC.getClass();
                                    g05Var.b.add(em4VarC.a);
                                    if (hm4VarA.b().U > i6) {
                                        String strQuote = Pattern.quote(str5.substring(i6, hm4VarA.b().U));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i6 = hm4VarA.b().V + 1;
                                }
                                if (i6 < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i6));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                g05Var.a = h05.h(sb.toString());
                                linkedHashMap.put(str4, g05Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = h05Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        h05.a(fragment, arrayList2, sb2);
                        return new ch5(arrayList2, sb2.toString());
                    case 4:
                        ch5 ch5Var = (ch5) h05Var.h.getValue();
                        return (ch5Var == null || (list = (List) ch5Var.U) == null) ? new ArrayList() : list;
                    case 5:
                        ch5 ch5Var2 = (ch5) h05Var.h.getValue();
                        if (ch5Var2 != null) {
                            return (String) ch5Var2.V;
                        }
                        return null;
                    case 6:
                        String str7 = (String) h05Var.j.getValue();
                        if (str7 != null) {
                            return new p26(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final int i5 = 4;
        this.i = u8a.d(ya4Var, new x83(this) { // from class: e05
            public final /* synthetic */ h05 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                List list;
                int i6 = i5;
                h05 h05Var = this.V;
                switch (i6) {
                    case 0:
                        String str2 = h05Var.c;
                        if (str2 != null) {
                            return new p26(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(h05.r.c(h05Var.a));
                    case 2:
                        String str3 = h05Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) h05Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    ev2.g(j33.o("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) df1.H(queryParameters);
                                if (str5 == null) {
                                    h05Var.g = true;
                                    str5 = str4;
                                }
                                p26 p26Var = h05.n;
                                p26Var.getClass();
                                str5.getClass();
                                Matcher matcher = p26Var.U.matcher(str5);
                                matcher.getClass();
                                g05 g05Var = new g05();
                                int i7 = 0;
                                for (hm4 hm4VarA = hw9.a(matcher, 0, str5); hm4VarA != null; hm4VarA = hm4VarA.c()) {
                                    em4 em4VarC = hm4VarA.c.c(1);
                                    em4VarC.getClass();
                                    g05Var.b.add(em4VarC.a);
                                    if (hm4VarA.b().U > i7) {
                                        String strQuote = Pattern.quote(str5.substring(i7, hm4VarA.b().U));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i7 = hm4VarA.b().V + 1;
                                }
                                if (i7 < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i7));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                g05Var.a = h05.h(sb.toString());
                                linkedHashMap.put(str4, g05Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = h05Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        h05.a(fragment, arrayList2, sb2);
                        return new ch5(arrayList2, sb2.toString());
                    case 4:
                        ch5 ch5Var = (ch5) h05Var.h.getValue();
                        return (ch5Var == null || (list = (List) ch5Var.U) == null) ? new ArrayList() : list;
                    case 5:
                        ch5 ch5Var2 = (ch5) h05Var.h.getValue();
                        if (ch5Var2 != null) {
                            return (String) ch5Var2.V;
                        }
                        return null;
                    case 6:
                        String str7 = (String) h05Var.j.getValue();
                        if (str7 != null) {
                            return new p26(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final int i6 = 5;
        this.j = u8a.d(ya4Var, new x83(this) { // from class: e05
            public final /* synthetic */ h05 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                List list;
                int i7 = i6;
                h05 h05Var = this.V;
                switch (i7) {
                    case 0:
                        String str2 = h05Var.c;
                        if (str2 != null) {
                            return new p26(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(h05.r.c(h05Var.a));
                    case 2:
                        String str3 = h05Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) h05Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    ev2.g(j33.o("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) df1.H(queryParameters);
                                if (str5 == null) {
                                    h05Var.g = true;
                                    str5 = str4;
                                }
                                p26 p26Var = h05.n;
                                p26Var.getClass();
                                str5.getClass();
                                Matcher matcher = p26Var.U.matcher(str5);
                                matcher.getClass();
                                g05 g05Var = new g05();
                                int i8 = 0;
                                for (hm4 hm4VarA = hw9.a(matcher, 0, str5); hm4VarA != null; hm4VarA = hm4VarA.c()) {
                                    em4 em4VarC = hm4VarA.c.c(1);
                                    em4VarC.getClass();
                                    g05Var.b.add(em4VarC.a);
                                    if (hm4VarA.b().U > i8) {
                                        String strQuote = Pattern.quote(str5.substring(i8, hm4VarA.b().U));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i8 = hm4VarA.b().V + 1;
                                }
                                if (i8 < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i8));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                g05Var.a = h05.h(sb.toString());
                                linkedHashMap.put(str4, g05Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = h05Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        h05.a(fragment, arrayList2, sb2);
                        return new ch5(arrayList2, sb2.toString());
                    case 4:
                        ch5 ch5Var = (ch5) h05Var.h.getValue();
                        return (ch5Var == null || (list = (List) ch5Var.U) == null) ? new ArrayList() : list;
                    case 5:
                        ch5 ch5Var2 = (ch5) h05Var.h.getValue();
                        if (ch5Var2 != null) {
                            return (String) ch5Var2.V;
                        }
                        return null;
                    case 6:
                        String str7 = (String) h05Var.j.getValue();
                        if (str7 != null) {
                            return new p26(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final int i7 = 6;
        this.k = new g77(new x83(this) { // from class: e05
            public final /* synthetic */ h05 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                List list;
                int i8 = i7;
                h05 h05Var = this.V;
                switch (i8) {
                    case 0:
                        String str2 = h05Var.c;
                        if (str2 != null) {
                            return new p26(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(h05.r.c(h05Var.a));
                    case 2:
                        String str3 = h05Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) h05Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    ev2.g(j33.o("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) df1.H(queryParameters);
                                if (str5 == null) {
                                    h05Var.g = true;
                                    str5 = str4;
                                }
                                p26 p26Var = h05.n;
                                p26Var.getClass();
                                str5.getClass();
                                Matcher matcher = p26Var.U.matcher(str5);
                                matcher.getClass();
                                g05 g05Var = new g05();
                                int i9 = 0;
                                for (hm4 hm4VarA = hw9.a(matcher, 0, str5); hm4VarA != null; hm4VarA = hm4VarA.c()) {
                                    em4 em4VarC = hm4VarA.c.c(1);
                                    em4VarC.getClass();
                                    g05Var.b.add(em4VarC.a);
                                    if (hm4VarA.b().U > i9) {
                                        String strQuote = Pattern.quote(str5.substring(i9, hm4VarA.b().U));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i9 = hm4VarA.b().V + 1;
                                }
                                if (i9 < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i9));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                g05Var.a = h05.h(sb.toString());
                                linkedHashMap.put(str4, g05Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = h05Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        h05.a(fragment, arrayList2, sb2);
                        return new ch5(arrayList2, sb2.toString());
                    case 4:
                        ch5 ch5Var = (ch5) h05Var.h.getValue();
                        return (ch5Var == null || (list = (List) ch5Var.U) == null) ? new ArrayList() : list;
                    case 5:
                        ch5 ch5Var2 = (ch5) h05Var.h.getValue();
                        if (ch5Var2 != null) {
                            return (String) ch5Var2.V;
                        }
                        return null;
                    case 6:
                        String str7 = (String) h05Var.j.getValue();
                        if (str7 != null) {
                            return new p26(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        final int i8 = 7;
        new g77(new x83(this) { // from class: e05
            public final /* synthetic */ h05 V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                List list;
                int i9 = i8;
                h05 h05Var = this.V;
                switch (i9) {
                    case 0:
                        String str2 = h05Var.c;
                        if (str2 != null) {
                            return new p26(str2, 0);
                        }
                        return null;
                    case 1:
                        return Boolean.valueOf(h05.r.c(h05Var.a));
                    case 2:
                        String str3 = h05Var.a;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (((Boolean) h05Var.e.getValue()).booleanValue()) {
                            Uri uri = Uri.parse(str3);
                            uri.getClass();
                            for (String str4 : uri.getQueryParameterNames()) {
                                StringBuilder sb = new StringBuilder();
                                List<String> queryParameters = uri.getQueryParameters(str4);
                                if (queryParameters.size() > 1) {
                                    ev2.g(j33.o("Query parameter ", str4, " must only be present once in ", str3, ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance."));
                                    return null;
                                }
                                String str5 = (String) df1.H(queryParameters);
                                if (str5 == null) {
                                    h05Var.g = true;
                                    str5 = str4;
                                }
                                p26 p26Var = h05.n;
                                p26Var.getClass();
                                str5.getClass();
                                Matcher matcher = p26Var.U.matcher(str5);
                                matcher.getClass();
                                g05 g05Var = new g05();
                                int i10 = 0;
                                for (hm4 hm4VarA = hw9.a(matcher, 0, str5); hm4VarA != null; hm4VarA = hm4VarA.c()) {
                                    em4 em4VarC = hm4VarA.c.c(1);
                                    em4VarC.getClass();
                                    g05Var.b.add(em4VarC.a);
                                    if (hm4VarA.b().U > i10) {
                                        String strQuote = Pattern.quote(str5.substring(i10, hm4VarA.b().U));
                                        strQuote.getClass();
                                        sb.append(strQuote);
                                    }
                                    sb.append("([\\s\\S]+?)?");
                                    i10 = hm4VarA.b().V + 1;
                                }
                                if (i10 < str5.length()) {
                                    String strQuote2 = Pattern.quote(str5.substring(i10));
                                    strQuote2.getClass();
                                    sb.append(strQuote2);
                                }
                                sb.append("$");
                                g05Var.a = h05.h(sb.toString());
                                linkedHashMap.put(str4, g05Var);
                            }
                        }
                        return linkedHashMap;
                    case 3:
                        String str6 = h05Var.a;
                        Uri uri2 = Uri.parse(str6);
                        uri2.getClass();
                        if (uri2.getFragment() == null) {
                            return null;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Uri uri3 = Uri.parse(str6);
                        uri3.getClass();
                        String fragment = uri3.getFragment();
                        StringBuilder sb2 = new StringBuilder();
                        fragment.getClass();
                        h05.a(fragment, arrayList2, sb2);
                        return new ch5(arrayList2, sb2.toString());
                    case 4:
                        ch5 ch5Var = (ch5) h05Var.h.getValue();
                        return (ch5Var == null || (list = (List) ch5Var.U) == null) ? new ArrayList() : list;
                    case 5:
                        ch5 ch5Var2 = (ch5) h05Var.h.getValue();
                        if (ch5Var2 != null) {
                            return (String) ch5Var2.V;
                        }
                        return null;
                    case 6:
                        String str7 = (String) h05Var.j.getValue();
                        if (str7 != null) {
                            return new p26(str7, 0);
                        }
                        return null;
                    default:
                        return null;
                }
            }
        });
        StringBuilder sb = new StringBuilder("^");
        if (!m.U.matcher(str).find()) {
            String strPattern = o.U.pattern();
            strPattern.getClass();
            sb.append(strPattern);
        }
        Pattern patternCompile = Pattern.compile("(\\?|#|$)");
        patternCompile.getClass();
        Matcher matcher = patternCompile.matcher(str);
        matcher.getClass();
        hm4 hm4VarA = hw9.a(matcher, 0, str);
        if (hm4VarA != null) {
            a(str.substring(0, hm4VarA.b().U), arrayList, sb);
            if (!p.U.matcher(sb).find() && !q.U.matcher(sb).find()) {
                z = true;
            }
            this.l = z;
            sb.append("($|(\\?(.)*)|(#(.)*))");
        }
        this.c = h(sb.toString());
    }

    public static void a(String str, ArrayList arrayList, StringBuilder sb) {
        p26 p26Var = n;
        p26Var.getClass();
        Matcher matcher = p26Var.U.matcher(str);
        matcher.getClass();
        int i = 0;
        for (hm4 hm4VarA = hw9.a(matcher, 0, str); hm4VarA != null; hm4VarA = hm4VarA.c()) {
            em4 em4VarC = hm4VarA.c.c(1);
            em4VarC.getClass();
            arrayList.add(em4VarC.a);
            if (hm4VarA.b().U > i) {
                String strQuote = Pattern.quote(str.substring(i, hm4VarA.b().U));
                strQuote.getClass();
                sb.append(strQuote);
            }
            String strPattern = q.U.pattern();
            strPattern.getClass();
            sb.append(strPattern);
            i = hm4VarA.b().V + 1;
        }
        if (i < str.length()) {
            String strQuote2 = Pattern.quote(str.substring(i));
            strQuote2.getClass();
            sb.append(strQuote2);
        }
    }

    public static void g(Bundle bundle, String str, String str2, sz4 sz4Var) {
        if (sz4Var == null) {
            str.getClass();
            bundle.putString(str, str2);
        } else {
            f15 f15Var = sz4Var.a;
            str.getClass();
            f15Var.e(bundle, str, f15Var.d(str2));
        }
    }

    public static String h(String str) {
        if (r27.w(str, "\\Q", false) && r27.w(str, "\\E", false)) {
            return y27.r(str, ".*", "\\E.*\\Q");
        }
        return r27.w(str, "\\.\\*", false) ? y27.r(str, "\\.\\*", ".*") : str;
    }

    public final int b(Uri uri) {
        if (uri == null) {
            return 0;
        }
        List<String> pathSegments = uri.getPathSegments();
        Uri uri2 = Uri.parse(this.a);
        uri2.getClass();
        return df1.L(pathSegments, uri2.getPathSegments()).size();
    }

    public final ArrayList c() {
        Collection collectionValues = ((Map) this.f.getValue()).values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            df1.w(arrayList, ((g05) it.next()).b);
        }
        return df1.U(df1.U(this.b, arrayList), (List) this.i.getValue());
    }

    public final Bundle d(Uri uri, LinkedHashMap linkedHashMap) {
        hm4 hm4VarB;
        hm4 hm4VarB2;
        String strDecode;
        uri.getClass();
        linkedHashMap.getClass();
        p26 p26Var = (p26) this.d.getValue();
        if (p26Var != null && (hm4VarB = p26Var.b(uri.toString())) != null) {
            Bundle bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
            if (e(hm4VarB, bundleA, linkedHashMap) && (!((Boolean) this.e.getValue()).booleanValue() || f(uri, bundleA, linkedHashMap))) {
                String fragment = uri.getFragment();
                p26 p26Var2 = (p26) this.k.getValue();
                if (p26Var2 != null && (hm4VarB2 = p26Var2.b(String.valueOf(fragment))) != null) {
                    List list = (List) this.i.getValue();
                    ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                    int i = 0;
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            qz8.q();
                            throw null;
                        }
                        String str = (String) obj;
                        em4 em4VarC = hm4VarB2.c.c(i2);
                        if (em4VarC != null) {
                            strDecode = Uri.decode(em4VarC.a);
                            strDecode.getClass();
                        } else {
                            strDecode = null;
                        }
                        if (strDecode == null) {
                            strDecode = "";
                        }
                        try {
                            g(bundleA, str, strDecode, (sz4) linkedHashMap.get(str));
                            arrayList.add(mm7.a);
                            i = i2;
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                }
                if (o19.c(linkedHashMap, new f05(0, bundleA)).isEmpty()) {
                    return bundleA;
                }
            }
        }
        return null;
    }

    public final boolean e(hm4 hm4Var, Bundle bundle, Map map) {
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int i3 = i + 1;
            String strDecode = null;
            if (i < 0) {
                qz8.q();
                throw null;
            }
            String str = (String) obj;
            em4 em4VarC = hm4Var.c.c(i3);
            if (em4VarC != null) {
                strDecode = Uri.decode(em4VarC.a);
                strDecode.getClass();
            }
            if (strDecode == null) {
                strDecode = "";
            }
            try {
                g(bundle, str, strDecode, (sz4) map.get(str));
                arrayList2.add(mm7.a);
                i = i3;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof h05)) {
            return false;
        }
        return this.a.equals(((h05) obj).a);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ce  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [int] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v8 */
    public final boolean f(Uri uri, Bundle bundle, Map map) {
        hm4 hm4Var;
        Object objValueOf;
        boolean z;
        Object obj;
        String query;
        h05 h05Var = this;
        for (Map.Entry entry : ((Map) h05Var.f.getValue()).entrySet()) {
            String str = (String) entry.getKey();
            g05 g05Var = (g05) entry.getValue();
            List<String> queryParameters = uri.getQueryParameters(str);
            if (h05Var.g && (query = uri.getQuery()) != null && !query.equals(uri.toString())) {
                queryParameters = qz8.k(query);
            }
            mm7 mm7Var = mm7.a;
            boolean z2 = false;
            Bundle bundleA = w7a.a((ch5[]) Arrays.copyOf(new ch5[0], 0));
            ArrayList arrayList = g05Var.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                String str2 = (String) obj2;
                sz4 sz4Var = (sz4) map.get(str2);
                f15 f15Var = sz4Var != null ? sz4Var.a : null;
                if ((f15Var instanceof k50) && !sz4Var.b) {
                    k50 k50Var = (k50) f15Var;
                    switch (k50Var.k) {
                        case 0:
                            obj = new boolean[0];
                            break;
                        case 1:
                            obj = new float[0];
                            break;
                        case 2:
                            obj = new int[0];
                            break;
                        case 3:
                            obj = new long[0];
                            break;
                        default:
                            obj = new String[0];
                            break;
                    }
                    k50Var.e(bundleA, str2, obj);
                }
            }
            for (String str3 : queryParameters) {
                String str4 = g05Var.a;
                if (str4 != null) {
                    Pattern patternCompile = Pattern.compile(str4);
                    patternCompile.getClass();
                    str3.getClass();
                    Matcher matcher = patternCompile.matcher(str3);
                    matcher.getClass();
                    if (matcher.matches()) {
                        hm4Var = new hm4(matcher, str3);
                    } else {
                        hm4Var = null;
                    }
                } else {
                    hm4Var = null;
                }
                if (hm4Var == null) {
                    return z2;
                }
                ArrayList arrayList2 = g05Var.b;
                ArrayList arrayList3 = new ArrayList(ye1.r(arrayList2, 10));
                int size2 = arrayList2.size();
                boolean z3 = z2;
                int i2 = z3 ? 1 : 0;
                ?? r14 = z3;
                while (i2 < size2) {
                    Object obj3 = arrayList2.get(i2);
                    i2++;
                    int i3 = r14 + 1;
                    if (r14 < 0) {
                        qz8.q();
                        throw null;
                    }
                    String str5 = (String) obj3;
                    em4 em4VarC = hm4Var.c.c(i3);
                    String str6 = em4VarC != null ? em4VarC.a : null;
                    if (str6 == null) {
                        str6 = "";
                    }
                    sz4 sz4Var2 = (sz4) map.get(str5);
                    try {
                        str5.getClass();
                        if (bundleA.containsKey(str5)) {
                            if (bundleA.containsKey(str5)) {
                                if (sz4Var2 != null) {
                                    f15 f15Var2 = sz4Var2.a;
                                    Object objA = f15Var2.a(str5, bundleA);
                                    if (!bundleA.containsKey(str5)) {
                                        throw new IllegalArgumentException("There is no previous value in this savedState.");
                                    }
                                    f15Var2.e(bundleA, str5, f15Var2.c(objA, str6));
                                    objValueOf = mm7Var;
                                }
                                z = false;
                            } else {
                                z = true;
                            }
                            objValueOf = Boolean.valueOf(z);
                        } else {
                            g(bundleA, str5, str6, sz4Var2);
                            objValueOf = mm7Var;
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                    arrayList3.add(objValueOf);
                    map = map;
                    r14 = i3;
                    z2 = false;
                }
                map = map;
            }
            bundle.putAll(bundleA);
            h05Var = this;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 961;
    }
}
