package br.foxextract;
import java.util.*;
import java.util.regex.*;
final class Parser {
 static final Pattern CODE=Pattern.compile("(?i)^\\s*(BR[A-Z0-9]{10,20})\\s*$");
 static final Pattern ADDRESS=Pattern.compile("(?iu)^\\s*[•·-]?\\s*((?:Rua|R\\.|Avenida|Av\\.|Travessa|Alameda|Estrada|Rodovia|Praça|Largo|Viela)\\s+.+?[, ]\\s*\\d+[A-Za-z]?(?:\\s*,.*)?)\\s*$");
 static String parse(Collection<String> pages,String city){
  Map<String,Set<String>> found=new LinkedHashMap<>();
  for(String page:pages){String code=null; List<String> addresses=new ArrayList<>();
   for(String line:page.split("\\r?\\n")){Matcher c=CODE.matcher(line),a=ADDRESS.matcher(line);if(c.matches()){add(found,code,addresses);code=c.group(1).toUpperCase(Locale.ROOT);addresses=new ArrayList<>();}else if(code!=null&&a.matches())addresses.add(a.group(1).trim());}add(found,code,addresses);
  }
  StringBuilder out=new StringBuilder();for(Map.Entry<String,Set<String>> e:found.entrySet()){String address=e.getValue().size()==1?e.getValue().iterator().next():"";out.append(e.getKey()).append(" | ").append(address).append(" | ").append(city.replace('|',' ')).append(" | |\n");}return out.toString();
 }
 static void add(Map<String,Set<String>> m,String c,List<String> a){if(c!=null)m.computeIfAbsent(c,k->new LinkedHashSet<>()).addAll(a);}
 static List<String[]> rows(String text){List<String[]> rows=new ArrayList<>();Set<String> seen=new HashSet<>();for(String l:text.split("\\r?\\n")){if(l.trim().isEmpty())continue;String[] a=l.split("\\|",-1);if(a.length<2||a.length>5||a[0].trim().isEmpty()||a[1].trim().isEmpty())throw new IllegalArgumentException("Revise os campos faltantes: "+l);if(!seen.add(a[0].trim().toUpperCase(Locale.ROOT)))throw new IllegalArgumentException("Código repetido: "+a[0]);rows.add(Arrays.copyOf(a,5));}if(rows.isEmpty())throw new IllegalArgumentException("Nenhuma entrega para exportar.");return rows;}
}
