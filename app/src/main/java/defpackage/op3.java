package defpackage;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class op3 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final List f;
    public final String g;
    public final String h;

    public op3(String str, String str2, String str3, String str4, int i, ArrayList arrayList, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = arrayList;
        this.g = str5;
        this.h = str6;
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.h;
        return str.substring(r27.D(str, ':', length, 4) + 1, r27.D(str, '@', 0, 6));
    }

    public final String b() {
        int length = this.a.length() + 3;
        String str = this.h;
        int iD = r27.D(str, '/', length, 4);
        return str.substring(iD, l18.c(iD, str.length(), str, "?#"));
    }

    public final ArrayList c() {
        int length = this.a.length() + 3;
        String str = this.h;
        int iD = r27.D(str, '/', length, 4);
        int iC = l18.c(iD, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iD < iC) {
            int i = iD + 1;
            int iD2 = l18.d(str, '/', i, iC);
            arrayList.add(str.substring(i, iD2));
            iD = iD2;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f == null) {
            return null;
        }
        String str = this.h;
        int iD = r27.D(str, '?', 0, 6) + 1;
        return str.substring(iD, l18.d(str, '#', iD, str.length()));
    }

    public final String e() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.h;
        return str.substring(length, l18.c(length, str.length(), str, ":@"));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof op3) && ((op3) obj).h.equals(this.h);
    }

    public final String f() {
        np3 np3Var;
        try {
            np3Var = new np3();
            np3Var.c(this, "/...");
        } catch (IllegalArgumentException unused) {
            np3Var = null;
        }
        np3Var.getClass();
        np3Var.b = kw9.b("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 123);
        np3Var.c = kw9.b("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", 123);
        return np3Var.a().h;
    }

    public final URI g() {
        String strSubstring;
        String strReplaceAll;
        np3 np3Var = new np3();
        String str = this.a;
        np3Var.a = str;
        np3Var.b = e();
        np3Var.c = a();
        np3Var.d = this.d;
        str.getClass();
        int i = str.equals("http") ? 80 : str.equals("https") ? 443 : -1;
        int i2 = this.e;
        np3Var.e = i2 != i ? i2 : -1;
        ArrayList arrayList = np3Var.f;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        np3Var.g = strD != null ? np3.d(kw9.b(strD, 0, 0, " \"'<>#", 83)) : null;
        if (this.g == null) {
            strSubstring = null;
        } else {
            String str2 = this.h;
            strSubstring = str2.substring(r27.D(str2, '#', 0, 6) + 1);
        }
        np3Var.h = strSubstring;
        String str3 = np3Var.d;
        if (str3 != null) {
            Pattern patternCompile = Pattern.compile("[\"<>^`{|}]");
            patternCompile.getClass();
            strReplaceAll = patternCompile.matcher(str3).replaceAll("");
            strReplaceAll.getClass();
        } else {
            strReplaceAll = null;
        }
        np3Var.d = strReplaceAll;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.set(i3, kw9.b((String) arrayList.get(i3), 0, 0, "[]", 99));
        }
        ArrayList arrayList2 = np3Var.g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                String str4 = (String) arrayList2.get(i4);
                arrayList2.set(i4, str4 != null ? kw9.b(str4, 0, 0, "\\^`{|}", 67) : null);
            }
        }
        String str5 = np3Var.h;
        np3Var.h = str5 != null ? kw9.b(str5, 0, 0, " \"#<>\\^`{|}", 35) : null;
        String string = np3Var.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                Pattern patternCompile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                patternCompile2.getClass();
                String strReplaceAll2 = patternCompile2.matcher(string).replaceAll("");
                strReplaceAll2.getClass();
                URI uriCreate = URI.create(strReplaceAll2);
                uriCreate.getClass();
                return uriCreate;
            } catch (Exception unused) {
                e83.r(e);
                return null;
            }
        }
    }

    public final int hashCode() {
        return this.h.hashCode();
    }

    public final String toString() {
        return this.h;
    }
}
